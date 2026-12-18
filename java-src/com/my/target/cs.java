package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.LruCache;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NativeAdSection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cs extends ak {

    @NonNull
    private static final LruCache<String, String> O = null;

    @NonNull
    private final ArrayList<com.my.target.core.models.banners.a> P = new ArrayList<>();

    @NonNull
    private final am Q = am.W();

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cs;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cs;-><clinit>()V");
            safedk_cs_clinit_a5d202d36ddf2a40c70ad5ac635067d8();
            startTimeStats.stopMeasure("Lcom/my/target/cs;-><clinit>()V");
        }
    }

    static void safedk_cs_clinit_a5d202d36ddf2a40c70ad5ac635067d8() {
        O = new LruCache<>(10);
    }

    @NonNull
    public static LruCache<String, String> u() {
        return O;
    }

    @NonNull
    public static cs v() {
        return new cs();
    }

    private cs() {
    }

    @Nullable
    public final com.my.target.core.models.banners.a w() {
        if (this.P.size() > 0) {
            return this.P.get(0);
        }
        return null;
    }

    @NonNull
    public final am getVideoSettings() {
        return this.Q;
    }

    public final void a(@NonNull com.my.target.core.models.banners.a aVar) {
        this.P.add(aVar);
        O.put(aVar.getId(), aVar.getId());
    }

    @NonNull
    public final List<com.my.target.core.models.banners.a> R() {
        return new ArrayList(this.P);
    }

    @Override // com.my.target.ak
    public final int getBannersCount() {
        return this.P.size();
    }
}
