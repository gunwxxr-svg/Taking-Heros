package iqzone;

import com.appnext.appnextsdk.API.AppnextAPI;
import com.appnext.appnextsdk.API.AppnextAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AppNextRefreshedAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class bh implements ab {
    private static final Logger a = null;
    private final long b;
    private final fo c;
    private final y d;
    private final Map<String, String> e;
    private final go f;
    private final boolean g;
    private final boolean h;
    private bi i;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bh;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bh;-><clinit>()V");
            safedk_bh_clinit_725f71c0308e1dc2372b4d92e4a5858c();
            startTimeStats.stopMeasure("Liqzone/bh;-><clinit>()V");
        }
    }

    static void safedk_bh_clinit_725f71c0308e1dc2372b4d92e4a5858c() {
        a = LoggerFactory.getLogger(bh.class);
    }

    public bh(long loadedTime, fo createdView, Map<String, String> properties, go listener, bi session, boolean isVideo, boolean useWide) {
        this.h = useWide;
        this.g = isVideo;
        this.i = session;
        this.f = listener;
        this.d = new y(new HashMap(properties));
        this.c = createdView;
        this.b = loadedTime;
        this.e = new HashMap(properties);
    }

    public boolean a() {
        return this.g;
    }

    @Override // iqzone.ab
    public go getListener() {
        return this.f;
    }

    @Override // iqzone.ab
    public w getLoadedParams() {
        return new w(this.b, new t() { // from class: iqzone.bh.1
            public static void safedk_AppnextAPI_adImpression_4de032e53fa26bb73a9d0eaa42912c79(AppnextAPI p0, AppnextAd p1) {
                com.safedk.android.utils.Logger.d("AppNext|SafeDK: Call> Lcom/appnext/appnextsdk/API/AppnextAPI;->adImpression(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                if (DexBridge.isSDKEnabled("com.appnext")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.appnext", "Lcom/appnext/appnextsdk/API/AppnextAPI;->adImpression(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                    p0.adImpression(p1);
                    startTimeStats.stopMeasure("Lcom/appnext/appnextsdk/API/AppnextAPI;->adImpression(Lcom/appnext/appnextsdk/API/AppnextAd;)V");
                }
            }

            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                AppnextAPI api = bh.this.i.d();
                safedk_AppnextAPI_adImpression_4de032e53fa26bb73a9d0eaa42912c79(api, bh.this.i.c());
            }

            @Override // iqzone.t
            public void c(fi launchType) {
                bh.this.i.a(null);
            }
        });
    }

    @Override // iqzone.ab
    public boolean expires() {
        return !this.e.containsKey("NOT_EXPIRING_AD");
    }

    @Override // iqzone.ab
    public fo adView() {
        return this.c;
    }

    @Override // iqzone.ab
    public y getPropertyStates() {
        return this.d;
    }

    public bi b() {
        return this.i;
    }

    public boolean c() {
        return this.h;
    }
}
