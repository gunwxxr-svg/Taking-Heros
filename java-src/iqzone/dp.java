package iqzone;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.yume.android.sdk.YuMeException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: YuMeSessionizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class dp {
    private static final Logger a = null;
    private final Context b;
    private final String c;
    private final String d;
    private Cdo e;
    private boolean f;
    private Activity g;

    /* JADX INFO: compiled from: YuMeSessionizer.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a();

        void a(boolean z);

        void b();
    }

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dp;-><clinit>()V");
            safedk_dp_clinit_d0529e360f6d1740068945255a2c53ac();
            startTimeStats.stopMeasure("Liqzone/dp;-><clinit>()V");
        }
    }

    static void safedk_dp_clinit_d0529e360f6d1740068945255a2c53ac() {
        a = LoggerFactory.getLogger(dp.class);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.yume.android.sdk.YuMeException */
    public void a() {
        if (this.e != null) {
            try {
                this.e.b();
            } catch (YuMeException e) {
                a.error(HttpFunctions.ERROR_PREFIX, e);
            }
        }
    }

    public dp(Context appContext, String configID, String domain) {
        this.b = appContext;
        this.c = configID;
        this.d = domain;
    }

    public synchronized void b() {
        if (this.e == null && !this.f) {
            try {
                try {
                    this.e = new Cdo(this.b, this.c, this.d, new kw<Void, Void>() { // from class: iqzone.dp.1
                        @Override // iqzone.kw
                        public Void a(Void aVoid) {
                            dp.a.debug("INIT FAILED DISABLING");
                            dp.this.c();
                            return null;
                        }
                    });
                    if (this.g != null) {
                        this.e.a(this.g);
                    }
                } catch (YuMeException e) {
                    a.error(HttpFunctions.ERROR_PREFIX, e);
                }
            } catch (dj e2) {
                a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            } catch (dk e3) {
                a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                this.f = true;
            }
        }
    }

    public synchronized void c() {
        if (this.e != null) {
            try {
                this.e.a((Activity) null);
                this.e.a();
            } catch (YuMeException e) {
                a.error(HttpFunctions.ERROR_PREFIX, e);
            }
        }
    }

    public synchronized void a(Activity activity) {
        this.g = activity;
        if (this.e != null) {
            this.e.a(activity);
        }
    }

    public synchronized void d() {
        this.g = null;
        if (this.e != null) {
            this.e.a((Activity) null);
        }
    }

    public synchronized void a(a listener) {
        if (this.e != null) {
            this.e.a(listener);
        }
    }

    public synchronized void a(FrameLayout frame) throws YuMeException {
        if (this.e != null) {
            this.e.a(frame);
        }
    }

    public synchronized boolean a(boolean realEvent) {
        boolean zA = false;
        synchronized (this) {
            if (this.e != null) {
                try {
                    zA = this.e.a(realEvent);
                } catch (YuMeException e) {
                    a.error(HttpFunctions.ERROR_PREFIX, e);
                }
            }
        }
        return zA;
    }
}
