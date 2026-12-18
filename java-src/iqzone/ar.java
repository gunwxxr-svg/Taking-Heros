package iqzone;

import com.adcolony.sdk.AdColonyInterstitial;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdColonyRefreshedAd.java */
/* JADX INFO: loaded from: classes3.dex */
public class ar implements ab {
    private static final Logger a = null;
    private final long b;
    private final kw<Void, fi> c;
    private final fo d;
    private final y e;
    private final Map<String, String> f;
    private final go g;
    private final AdColonyInterstitial h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ar;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ar;-><clinit>()V");
            safedk_ar_clinit_88d33754e25ead15d029379862136c0f();
            startTimeStats.stopMeasure("Liqzone/ar;-><clinit>()V");
        }
    }

    public static boolean safedk_AdColonyInterstitial_show_9a57ee9a0b9936f171641c9e140e7bea(AdColonyInterstitial p0) {
        com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColonyInterstitial;->show()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyInterstitial;->show()Z");
        boolean zShow = p0.show();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyInterstitial;->show()Z");
        return zShow;
    }

    static void safedk_ar_clinit_88d33754e25ead15d029379862136c0f() {
        a = LoggerFactory.getLogger(ar.class);
    }

    public ar(long loadedTime, kw<Void, fi> onStart, fo createdView, Map<String, String> properties, go listener, AdColonyInterstitial ad) {
        this.h = ad;
        this.g = listener;
        this.e = new y(new HashMap(properties));
        this.d = createdView;
        this.b = loadedTime;
        this.c = onStart;
        this.f = new HashMap(properties);
    }

    @Override // iqzone.ab
    public go getListener() {
        return this.g;
    }

    @Override // iqzone.ab
    public w getLoadedParams() {
        return new w(this.b, new t() { // from class: iqzone.ar.1
            @Override // iqzone.t
            public void a(fi launchType) {
            }

            @Override // iqzone.t
            public void b(fi launchType) {
                ar.a.debug("post impresssion");
                ar.this.c.a(launchType);
            }

            @Override // iqzone.t
            public void c(fi launchType) {
            }
        });
    }

    @Override // iqzone.ab
    public boolean expires() {
        return !this.f.containsKey("NOT_EXPIRING_AD");
    }

    @Override // iqzone.ab
    public fo adView() {
        return this.d;
    }

    @Override // iqzone.ab
    public y getPropertyStates() {
        return this.e;
    }

    public void a() {
        safedk_AdColonyInterstitial_show_9a57ee9a0b9936f171641c9e140e7bea(this.h);
    }

    public AdColonyInterstitial b() {
        return this.h;
    }
}
