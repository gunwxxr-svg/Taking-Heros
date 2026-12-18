package iqzone;

import android.app.Activity;
import android.content.Context;
import com.p002iqzone.android.context.module.avocarrot.AvoCarrotSession;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AvoCarrotSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class bn {
    private static final Logger b = null;
    public AvoCarrotSession a;
    private final Context c;
    private final String d;
    private final Map<String, String> e;
    private final String f;
    private Activity g;

    /* JADX INFO: compiled from: AvoCarrotSessionizer.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bn;-><clinit>()V");
            safedk_bn_clinit_a737f86dbec334413f627b46c8935c64();
            startTimeStats.stopMeasure("Liqzone/bn;-><clinit>()V");
        }
    }

    static void safedk_bn_clinit_a737f86dbec334413f627b46c8935c64() {
        b = LoggerFactory.getLogger(bn.class);
    }

    public boolean a() {
        if (this.a != null) {
            return this.a.adFailed();
        }
        return false;
    }

    public bn(Context appContext, String appID, String adType, Map<String, String> properties) {
        this.c = appContext;
        this.d = appID;
        this.f = adType;
        this.e = properties;
    }

    public synchronized void b() {
        if (this.a == null) {
            this.a = new AvoCarrotSession(this.c, this.d, this.f, this.e);
            if (this.g != null) {
                this.a.setActivityContext(this.g);
            }
        }
    }

    public synchronized void c() {
        if (this.a != null) {
            this.a = null;
        }
    }

    public synchronized void a(Activity activity) {
        this.g = activity;
        if (this.a != null) {
            this.a.setActivityContext(activity);
        }
    }

    public synchronized void d() {
        this.g = null;
        if (this.a != null) {
            this.a.setActivityContext(null);
        }
    }

    public synchronized boolean e() {
        return this.a != null ? this.a.sdkIsAdAvailable() : false;
    }
}
