package iqzone;

import android.content.Context;
import android.net.ConnectivityManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AndroidCheckNetworkCallback.java */
/* JADX INFO: loaded from: classes3.dex */
public class dq implements kw<Boolean, Void> {
    private static final Logger a = null;
    private final Context b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dq;-><clinit>()V");
            safedk_dq_clinit_0db660914d6306ee830a4678cb176ef7();
            startTimeStats.stopMeasure("Liqzone/dq;-><clinit>()V");
        }
    }

    static void safedk_dq_clinit_0db660914d6306ee830a4678cb176ef7() {
        a = LoggerFactory.getLogger(dq.class);
    }

    public dq(Context context) {
        this.b = context;
    }

    @Override // iqzone.kw
    public Boolean a(Void aVoid) {
        try {
            return Boolean.valueOf(a());
        } catch (Throwable t) {
            a.error("ERROR", t);
            return true;
        }
    }

    private boolean a() {
        ConnectivityManager cm = (ConnectivityManager) this.b.getSystemService("connectivity");
        return IQzoneNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm) != null;
    }
}
