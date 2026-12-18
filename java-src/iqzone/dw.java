package iqzone;

import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: JavaScriptTools.java */
/* JADX INFO: loaded from: classes3.dex */
public class dw {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dw;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dw;-><clinit>()V");
            safedk_dw_clinit_8feb090efa2a83b3a9809097ac6c8a7e();
            startTimeStats.stopMeasure("Liqzone/dw;-><clinit>()V");
        }
    }

    static void safedk_dw_clinit_8feb090efa2a83b3a9809097ac6c8a7e() {
        a = LoggerFactory.getLogger(dv.class);
    }

    public static void a(final String javascript, final WebView webview) {
        webview.post(new Runnable() { // from class: iqzone.dw.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (webview == null) {
                        dw.a.error("Attempted to inject Javascript into WebView while was not attached:\n\t" + javascript);
                    } else {
                        int firstHalf = javascript.length() / 2;
                        dw.a.debug("Injecting Javascript into WebView:\n\t" + javascript.substring(0, firstHalf));
                        dw.a.debug(javascript.substring(firstHalf, javascript.length()));
                        IQzoneNetworkBridge.webviewLoadUrl(webview, "javascript:" + javascript);
                    }
                } catch (Exception e) {
                    dw.a.debug("injectJavaScript blew up with error: " + e);
                }
            }
        });
    }
}
