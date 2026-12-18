package iqzone;

import android.app.Activity;
import android.content.Intent;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.p002iqzone.activities.InterstitialActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: HyperMXListenerWrapper.java */
/* JADX INFO: loaded from: classes5.dex */
public class l {
    private static final Logger a = null;
    private final HyprMXHelper.HyprMXListener b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/l;-><clinit>()V");
            safedk_l_clinit_d3b8ad81094791deff84c5bccf77df93();
            startTimeStats.stopMeasure("Liqzone/l;-><clinit>()V");
        }
    }

    public static void safedk_HyprMXHelper_processActivityResult_883e9cbf759adf8a71eb2b06e4f1dc85(Activity p0, int p1, int p2, Intent p3, HyprMXHelper.HyprMXListener p4) {
        com.safedk.android.utils.Logger.d("HyprMX|SafeDK: Call> Lcom/hyprmx/android/sdk/HyprMXHelper;->processActivityResult(Landroid/app/Activity;IILandroid/content/Intent;Lcom/hyprmx/android/sdk/HyprMXHelper$HyprMXListener;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/HyprMXHelper;->processActivityResult(Landroid/app/Activity;IILandroid/content/Intent;Lcom/hyprmx/android/sdk/HyprMXHelper$HyprMXListener;)V");
            HyprMXHelper.processActivityResult(p0, p1, p2, p3, p4);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/HyprMXHelper;->processActivityResult(Landroid/app/Activity;IILandroid/content/Intent;Lcom/hyprmx/android/sdk/HyprMXHelper$HyprMXListener;)V");
        }
    }

    static void safedk_l_clinit_d3b8ad81094791deff84c5bccf77df93() {
        a = LoggerFactory.getLogger(l.class);
    }

    public l(HyprMXHelper.HyprMXListener listener) {
        this.b = listener;
    }

    public static void a(InterstitialActivity interstitialActivity, int requestCode, int resultCode, Intent data, l hyperMXListener) {
        try {
            safedk_HyprMXHelper_processActivityResult_883e9cbf759adf8a71eb2b06e4f1dc85(interstitialActivity, requestCode, resultCode, data, hyperMXListener.b);
        } catch (Exception e) {
            a.error("ERROR", (Throwable) e);
        }
    }
}
