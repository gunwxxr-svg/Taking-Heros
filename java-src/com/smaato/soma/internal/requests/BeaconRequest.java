package com.smaato.soma.internal.requests;

import android.os.AsyncTask;
import com.mopub.common.Constants;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.smaato.soma.AdSettings;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.exception.LoadingBeaconFailed;
import com.smaato.soma.internal.requests.reports.FullReporterTask;
import com.smaato.soma.measurements.FraudesType;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class BeaconRequest extends AsyncTask<String, Void, Void> {
    private final String TAG = "BeaconRequest##";
    private ReceivedBannerInterface banner;
    private AdSettings settings;

    public BeaconRequest() {
    }

    public BeaconRequest(AdSettings settings, ReceivedBannerInterface banner) {
        this.settings = settings;
        this.banner = banner;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(String... params) {
        for (String url : params) {
            loadBeacon(url);
        }
        return null;
    }

    void loadBeacon(String urlString) {
        try {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.BeaconRequest.1
            });
            if (urlString != null) {
                URL url = new URL(urlString);
                if (urlViolatesSecurityPolicy(url)) {
                    reportHttpsViolation(url, FraudesType.SOMAAdViolationSSLBeacon);
                    throw new LoadingBeaconFailed("Beacon URL must be secure");
                }
                Debugger.showLog(new LogMessage("BeaconRequest##", " firingUrl" + url, 1, DebugCategory.VERVOSE));
                HttpURLConnection connection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url);
                connection.setRequestMethod(Values.GET);
                connection.setConnectTimeout(5000);
                connection.setRequestProperty(Values.USER_AGENT, RequestsBuilder.getInstance().getUserAgent());
                SmaatoSOMASDKNetworkBridge.urlConnectionConnect(connection);
                InputStream is = openConnectionCheckRedirects(connection);
                if (is != null) {
                    is.close();
                }
                SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(connection);
            }
        } catch (Exception e) {
            Debugger.showLog(new LogMessage("BeaconRequest##", String.format("Error requesting beacon URL \"%s\".", urlString), 1, DebugCategory.EXCEPTION, e));
        }
    }

    static boolean statusCodeIsRedirect(int statusCode) {
        return statusCode >= 300 && statusCode <= 307 && statusCode != 304 && statusCode != 306;
    }

    InputStream openConnectionCheckRedirects(URLConnection c) throws IOException, LoadingBeaconFailed {
        InputStream in;
        boolean redir;
        int redirects = 0;
        do {
            if (c instanceof HttpURLConnection) {
                ((HttpURLConnection) c).setInstanceFollowRedirects(false);
            }
            in = SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(c);
            redir = false;
            if (c instanceof HttpURLConnection) {
                HttpURLConnection http = (HttpURLConnection) c;
                int stat = SmaatoSOMASDKNetworkBridge.httpUrlConnectionGetResponseCode(http);
                if (statusCodeIsRedirect(stat)) {
                    URL base = http.getURL();
                    String loc = http.getHeaderField("Location");
                    URL target = null;
                    if (loc != null) {
                        target = new URL(base, loc);
                    }
                    SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(http);
                    if (urlViolatesSecurityPolicy(target)) {
                        reportHttpsViolation(target, FraudesType.SOMAAdViolationSSLBeaconHTTPRedirect);
                        throw new LoadingBeaconFailed("Beacon redirecting to insecure URL");
                    }
                    if (target == null) {
                        throw new LoadingBeaconFailed("Beacon trying to redirect without supplying a target URL");
                    }
                    if (!Constants.HTTP.equalsIgnoreCase(target.getProtocol()) && !"https".equalsIgnoreCase(target.getProtocol())) {
                        throw new LoadingBeaconFailed("Beacon trying to redirect to non-HTTP(S) URL");
                    }
                    if (redirects >= 5) {
                        throw new LoadingBeaconFailed("Beacon performing too many redirects (max. 5 allowed)");
                    }
                    redir = true;
                    c = SmaatoSOMASDKNetworkBridge.urlOpenConnection(target);
                    redirects++;
                }
            }
        } while (redir);
        return in;
    }

    private boolean urlViolatesSecurityPolicy(URL url) {
        return (this.settings == null || !this.settings.isHttpsOnly() || url == null || "https".equalsIgnoreCase(url.getProtocol())) ? false : true;
    }

    private void reportHttpsViolation(URL url, FraudesType fraudType) {
        if (url != null && this.settings != null && this.banner != null) {
            HashMap<String, Object> reportData = new HashMap<>();
            reportData.put(Values.ADSPACE, String.valueOf(this.settings.getAdspaceId()));
            reportData.put(Values.PUB, String.valueOf(this.settings.getPublisherId()));
            reportData.put(Values.VIOLATED_URL, url.toString());
            reportData.put("type", fraudType.toString());
            reportData.put(Values.SCI, this.banner.getSci() != null ? this.banner.getSci() : "");
            SmaatoSOMASDKThreadBridge.asyncTaskExecute(new FullReporterTask(this.banner.getSessionId()).withReportUrl(Values.PINGBACK_REPORTING_URL), reportData);
        }
    }
}
