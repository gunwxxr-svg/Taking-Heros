package com.applovin.impl.sdk;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public class ej<T> {
    static final ej<String> a = null;
    static final ej<HashSet> b = null;
    static final ej<Integer> c = null;
    static final ej<String> d = null;
    static final ej<String> e = null;
    static final ej<Boolean> f = null;
    static final ej<Boolean> g = null;
    static final ej<String> h = null;
    static final ej<HashSet> i = null;
    public static final ej<Integer> j = null;
    public static final ej<Boolean> k = null;
    private final String l;
    private final Class<T> m;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/ej;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/ej;-><clinit>()V");
            safedk_ej_clinit_e83f2056db160042e0c501b0bf8e2a0b();
            startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/ej;-><clinit>()V");
        }
    }

    ej(String str, Class<T> cls) {
        this.l = str;
        this.m = cls;
    }

    static void safedk_ej_clinit_e83f2056db160042e0c501b0bf8e2a0b() {
        a = new ej<>("com.applovin.sdk.impl.isFirstRun", String.class);
        b = new ej<>("com.applovin.sdk.impl.postbackQueue.key", HashSet.class);
        c = new ej<>("com.applovin.sdk.last_version_code", Integer.class);
        d = new ej<>("com.applovin.sdk.zones", String.class);
        e = new ej<>("com.applovin.sdk.loaded_mediation_adapters", String.class);
        f = new ej<>("com.applovin.sdk.compliance.has_user_consent", Boolean.class);
        g = new ej<>("com.applovin.sdk.compliance.is_age_restricted_user", Boolean.class);
        h = new ej<>("com.applovin.sdk.stats", String.class);
        i = new ej<>("com.applovin.sdk.ad.stats", HashSet.class);
        j = new ej<>("com.applovin.sdk.last_video_position", Integer.class);
        k = new ej<>("com.applovin.sdk.should_resume_video", Boolean.class);
    }

    String a() {
        return this.l;
    }

    Class<T> b() {
        return this.m;
    }

    public String toString() {
        return "Key{name='" + this.l + "'type='" + this.m + "'}";
    }
}
