package com.mopub.common;

import android.net.Uri;
import android.os.AsyncTask;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.mopub.common.util.AsyncTasks;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public class UrlResolutionTask extends AsyncTask<String, Void, String> {
    private static final int REDIRECT_LIMIT = 10;

    @NonNull
    private final UrlResolutionListener mListener;

    /* JADX INFO: loaded from: classes3.dex */
    interface UrlResolutionListener {
        void onFailure(@NonNull String str, @Nullable Throwable th);

        void onSuccess(@NonNull String str);
    }

    public static void getResolvedUrl(@NonNull String urlString, @NonNull UrlResolutionListener listener) {
        UrlResolutionTask urlResolutionTask = new UrlResolutionTask(listener);
        try {
            AsyncTasks.safeExecuteOnExecutor(urlResolutionTask, urlString);
        } catch (Exception e) {
            listener.onFailure("Failed to resolve url", e);
        }
    }

    UrlResolutionTask(@NonNull UrlResolutionListener listener) {
        this.mListener = listener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    @Nullable
    public String doInBackground(@Nullable String... urls) {
        if (urls == null || urls.length == 0) {
            return null;
        }
        String previousUrl = null;
        try {
            String locationUrl = urls[0];
            for (int redirectCount = 0; locationUrl != null && redirectCount < 10; redirectCount++) {
                if (UrlAction.OPEN_IN_APP_BROWSER.shouldTryHandlingUrl(Uri.parse(locationUrl))) {
                    previousUrl = locationUrl;
                    locationUrl = getRedirectLocation(locationUrl);
                } else {
                    return locationUrl;
                }
            }
            String locationUrl2 = previousUrl;
            return locationUrl2;
        } catch (IOException e) {
            return null;
        } catch (URISyntaxException e2) {
            return null;
        }
    }

    @Nullable
    private String getRedirectLocation(@NonNull String urlString) throws URISyntaxException, IOException {
        URL url = new URL(urlString);
        HttpURLConnection httpUrlConnection = null;
        try {
            httpUrlConnection = (HttpURLConnection) MoPubNetworkBridge.urlOpenConnection(url);
            httpUrlConnection.setInstanceFollowRedirects(false);
            return resolveRedirectLocation(urlString, httpUrlConnection);
        } finally {
            if (httpUrlConnection != null) {
                MoPubNetworkBridge.httpUrlConnectionDisconnect(httpUrlConnection);
            }
        }
    }

    @Nullable
    @VisibleForTesting
    static String resolveRedirectLocation(@NonNull String baseUrl, @NonNull HttpURLConnection httpUrlConnection) throws URISyntaxException, IOException {
        URI baseUri = new URI(baseUrl);
        int responseCode = MoPubNetworkBridge.httpUrlConnectionGetResponseCode(httpUrlConnection);
        String redirectUrl = httpUrlConnection.getHeaderField("Location");
        if (responseCode < 300 || responseCode >= 400) {
            return null;
        }
        try {
            String result = baseUri.resolve(redirectUrl).toString();
            return result;
        } catch (IllegalArgumentException e) {
            throw new URISyntaxException(redirectUrl, "Unable to parse invalid URL");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public void onPostExecute(@Nullable String resolvedUrl) {
        super.onPostExecute(resolvedUrl);
        if (isCancelled() || resolvedUrl == null) {
            onCancelled();
        } else {
            this.mListener.onSuccess(resolvedUrl);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        this.mListener.onFailure("Task for resolving url was cancelled", null);
    }
}
