package com.smaato.soma.internal.requests;

import android.os.AsyncTask;
import com.mopub.common.AdType;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.exception.BannerHttpRequestFailed;
import com.smaato.soma.exception.LoadingNewBannerFailedException;
import com.smaato.soma.exception.ParserException;
import com.smaato.soma.internal.ReceivedBanner;
import com.smaato.soma.internal.utilities.ConnectionListenerInterface;
import com.smaato.soma.internal.utilities.ReceivedBannerJSONParser;
import com.smaato.soma.internal.utilities.ReceivedBannerXMLParser;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class HttpConnector implements HttpConnectorInterface {
    private static String TAG;
    private ConnectionListenerInterface mConnectionInterface = null;
    private ReceivedBannerInterface mCurrentBanner;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/requests/HttpConnector;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/HttpConnector;-><clinit>()V");
            safedk_HttpConnector_clinit_ed4864898faf3ce86be8f0f39a958b80();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/HttpConnector;-><clinit>()V");
        }
    }

    static void safedk_HttpConnector_clinit_ed4864898faf3ce86be8f0f39a958b80() {
        TAG = "HTTPConnector";
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00f6 A[PHI: r2
      0x00f6: PHI (r2v1 'banner' com.smaato.soma.ReceivedBannerInterface) = 
      (r2v0 'banner' com.smaato.soma.ReceivedBannerInterface)
      (r2v0 'banner' com.smaato.soma.ReceivedBannerInterface)
      (r2v2 'banner' com.smaato.soma.ReceivedBannerInterface)
      (r2v2 'banner' com.smaato.soma.ReceivedBannerInterface)
     binds: [B:30:0x00ce, B:31:0x00d0, B:23:0x00a8, B:24:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00f4: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY] A[D('banner' com.smaato.soma.ReceivedBannerInterface)]), block:B:44:0x00f4 */
    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    public ReceivedBannerInterface loadNewBanner(URL url) throws Throwable {
        ReceivedBannerInterface banner;
        ReceivedBannerInterface banner2;
        try {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.HttpConnector.1
            });
            InputStream responseBody = null;
            try {
                try {
                    try {
                        try {
                            HttpURLConnection connection = RequestsBuilder.getInstance().getProxy() == null ? (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url) : (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url, RequestsBuilder.getInstance().getProxy());
                            connection.setRequestMethod(Values.GET);
                            connection.setConnectTimeout(5000);
                            connection.setReadTimeout(5000);
                            connection.setRequestProperty(Values.USER_AGENT, RequestsBuilder.getInstance().getUserAgent());
                            SmaatoSOMASDKNetworkBridge.urlConnectionConnect(connection);
                            InputStream responseBody2 = SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(connection);
                            String sci = connection.getHeaderField(Values.SCI_HEAD);
                            banner2 = (connection.getContentType() == null || !connection.getContentType().toLowerCase().contains(AdType.STATIC_NATIVE)) ? new ReceivedBannerXMLParser().doParsing(responseBody2, sci) : new ReceivedBannerJSONParser().doParsing(responseBody2, sci);
                            if (responseBody2 != null && connection != null) {
                                responseBody2.close();
                                SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(connection);
                            }
                        } catch (ParserException err) {
                            banner = new ReceivedBanner();
                            ((ReceivedBanner) banner).setErrorCode(err.code);
                            ((ReceivedBanner) banner).setErrorMessage(err.message);
                            if (0 == 0 || 0 == 0) {
                                banner2 = banner;
                            } else {
                                responseBody.close();
                                SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(null);
                                banner2 = banner;
                            }
                        }
                    } catch (Exception e) {
                        banner = new ReceivedBanner();
                        ((ReceivedBanner) banner).setErrorCode(ErrorCode.NO_CONNECTION_ERROR);
                        ((ReceivedBanner) banner).setErrorMessage("Can't connect to the Server for ad fetching.");
                        if (0 == 0 || 0 == 0) {
                            banner2 = banner;
                        } else {
                            responseBody.close();
                            SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(null);
                            banner2 = banner;
                        }
                    }
                    this.mCurrentBanner = banner2;
                    return banner2;
                } catch (Throwable th) {
                    th = th;
                    if (0 != 0 && 0 != 0) {
                        responseBody.close();
                        SmaatoSOMASDKNetworkBridge.httpUrlConnectionDisconnect(null);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception e3) {
            throw new LoadingNewBannerFailedException(e3);
        }
    }

    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    public final boolean asyncLoadNewBanner(URL url) throws BannerHttpRequestFailed {
        try {
            Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.requests.HttpConnector.2
            });
            Debugger.showLog(new LogMessage(TAG, "Load async: " + url, 1, DebugCategory.DEBUG));
            if (url != null) {
                SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadTask(), url);
            }
            return true;
        } catch (RuntimeException e) {
            Debugger.showLog(new LogMessage(TAG, "Ex@asyncLoadNewBanner: " + e.getMessage() + "Url: " + url, 1, DebugCategory.ERROR));
            throw new BannerHttpRequestFailed(url + (e.getMessage() != null ? e.getMessage() : ""), e);
        } catch (Exception e2) {
            throw new BannerHttpRequestFailed(url + (e2.getMessage() != null ? e2.getMessage() : ""), e2);
        }
    }

    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    public void setConnectionListener(ConnectionListenerInterface connectionListener) {
        this.mConnectionInterface = connectionListener;
    }

    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    @Deprecated
    public void asyncLoadBeacons() {
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class DownloadTask extends AsyncTask<URL, Void, ReceivedBannerInterface> {
        private DownloadTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public ReceivedBannerInterface doInBackground(final URL... params) {
            return new CrashReportTemplate<ReceivedBannerInterface>() { // from class: com.smaato.soma.internal.requests.HttpConnector.DownloadTask.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.smaato.soma.CrashReportTemplate
                public ReceivedBannerInterface process() throws Exception {
                    return HttpConnector.this.loadNewBanner(params[0]);
                }
            }.execute();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(final ReceivedBannerInterface result) {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.requests.HttpConnector.DownloadTask.2
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    Debugger.showLog(new LogMessage(HttpConnector.TAG, "Load async finished!", 1, DebugCategory.DEBUG));
                    if (HttpConnector.this.mConnectionInterface != null) {
                        HttpConnector.this.mConnectionInterface.bannerDownloadComplete(result);
                        return null;
                    }
                    return null;
                }
            }.execute();
            super.onPostExecute(result);
        }
    }
}
