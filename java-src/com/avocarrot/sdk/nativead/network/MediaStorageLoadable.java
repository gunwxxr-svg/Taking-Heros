package com.avocarrot.sdk.nativead.network;

import android.net.Uri;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.annotation.WorkerThread;
import com.avocarrot.sdk.nativead.utils.MediaStorage;
import com.avocarrot.sdk.network.Loader;
import com.avocarrot.sdk.network.http.HttpClient;
import com.avocarrot.sdk.network.http.HttpRequest;
import com.avocarrot.sdk.network.http.ResponseContent;
import com.avocarrot.sdk.network.http.ResponseContentFactory;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class MediaStorageLoadable implements Loader.Loadable {
    private volatile boolean isCanceled;

    @NonNull
    private final MediaStorage mediaStorage;

    @Nullable
    private volatile String result;

    @NonNull
    private final String url;

    public MediaStorageLoadable(@NonNull MediaStorage mediaStorage, @NonNull String url) {
        this.mediaStorage = mediaStorage;
        this.url = url;
    }

    @Nullable
    public String getResult() {
        return this.result;
    }

    public void cancelLoad() {
        this.isCanceled = true;
    }

    public boolean isLoadCanceled() {
        return this.isCanceled;
    }

    @WorkerThread
    public void load() throws InterruptedException, IOException {
        Uri uri = Uri.parse(this.url);
        if (NetworkUriStreamHandler.canHandle(uri)) {
            this.result = NetworkUriStreamHandler.getMediaUrl(this.mediaStorage, uri);
        }
        if (this.result == null) {
            throw new IOException("Failed to decode stream.");
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @VisibleForTesting
    static final class NetworkUriStreamHandler {
        private static final String SCHEME_HTTP = "http";
        private static final String SCHEME_HTTPS = "https";

        private NetworkUriStreamHandler() {
        }

        @VisibleForTesting
        static boolean canHandle(@NonNull Uri uri) {
            String scheme = uri.getScheme();
            return "http".equals(scheme) || "https".equals(scheme);
        }

        @VisibleForTesting
        @Nullable
        static String getMediaUrl(@NonNull MediaStorage mediaStorage, @NonNull Uri uri) throws IOException {
            HttpClient httpClient = new HttpClient(false);
            String url = uri.toString();
            return (String) httpClient.execute(new HttpRequest.Builder().setUrl(url).build(), new MediaUrlResponseContentFactory(mediaStorage, url)).getContent();
        }
    }

    @VisibleForTesting
    static final class MediaUrlResponseContentFactory implements ResponseContentFactory<String> {

        @NonNull
        private final MediaStorage mediaStorage;

        @NonNull
        private final String url;

        @VisibleForTesting
        MediaUrlResponseContentFactory(@NonNull MediaStorage mediaStorage, @NonNull String url) {
            this.mediaStorage = mediaStorage;
            this.url = url;
        }

        @NonNull
        public ResponseContent<String> create(int statusCode, @NonNull InputStream stream) throws IOException {
            return new MediaUrlResponseContent(this.mediaStorage, this.url, statusCode, stream);
        }

        /* JADX INFO: loaded from: classes4.dex */
        private static final class MediaUrlResponseContent implements ResponseContent<String> {

            @Nullable
            private final String path;

            private MediaUrlResponseContent(@NonNull MediaStorage mediaStorage, @NonNull String url, int statusCode, @NonNull InputStream stream) throws IOException {
                if (statusCode < 200 || statusCode >= 300) {
                    this.path = null;
                } else {
                    this.path = mediaStorage.save(stream, url);
                }
            }

            @Nullable
            public String getContent() {
                return this.path;
            }
        }
    }
}
