package iqzone;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AlwaysCatchingHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class ku extends Handler {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ku;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ku;-><clinit>()V");
            safedk_ku_clinit_d8d6460f045dc4da54685faae9d8ab7b();
            startTimeStats.stopMeasure("Liqzone/ku;-><clinit>()V");
        }
    }

    static void safedk_ku_clinit_d8d6460f045dc4da54685faae9d8ab7b() {
        a = LoggerFactory.getLogger(ku.class);
    }

    public ku(Looper looper) {
        super(looper);
    }

    public ku() {
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        try {
            super.handleMessage(msg);
        } catch (Throwable t) {
            a.error(HttpFunctions.ERROR_PREFIX, t);
        }
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message msg) {
        try {
            super.dispatchMessage(msg);
        } catch (Throwable t) {
            a.error(HttpFunctions.ERROR_PREFIX, t);
        }
    }
}
