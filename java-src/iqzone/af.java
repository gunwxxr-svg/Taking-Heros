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
/* JADX INFO: loaded from: classes3.dex */
public class af extends Handler {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/af;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/af;-><clinit>()V");
            safedk_af_clinit_2c1a66c7b718cc68af4b2b42a8e2212b();
            startTimeStats.stopMeasure("Liqzone/af;-><clinit>()V");
        }
    }

    static void safedk_af_clinit_2c1a66c7b718cc68af4b2b42a8e2212b() {
        a = LoggerFactory.getLogger(af.class);
    }

    public af(Looper looper) {
        super(looper);
    }

    public af() {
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
