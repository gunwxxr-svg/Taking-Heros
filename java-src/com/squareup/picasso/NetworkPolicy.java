package com.squareup.picasso;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkPolicy {
    private static final /* synthetic */ NetworkPolicy[] $VALUES = null;
    public static final NetworkPolicy NO_CACHE = null;
    public static final NetworkPolicy NO_STORE = null;
    public static final NetworkPolicy OFFLINE = null;
    final int index;

    static {
        Logger.d("Picasso|SafeDK: Execution> Lcom/squareup/picasso/NetworkPolicy;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/NetworkPolicy;-><clinit>()V");
        safedk_NetworkPolicy_clinit_1cb3d67bd38e029c8db28684228579e3();
        startTimeStats.stopMeasure("Lcom/squareup/picasso/NetworkPolicy;-><clinit>()V");
    }

    public static NetworkPolicy valueOf(String name) {
        return (NetworkPolicy) Enum.valueOf(NetworkPolicy.class, name);
    }

    public static NetworkPolicy[] values() {
        return (NetworkPolicy[]) $VALUES.clone();
    }

    static void safedk_NetworkPolicy_clinit_1cb3d67bd38e029c8db28684228579e3() {
        NO_CACHE = new NetworkPolicy("NO_CACHE", 0, 1);
        NO_STORE = new NetworkPolicy("NO_STORE", 1, 2);
        OFFLINE = new NetworkPolicy("OFFLINE", 2, 4);
        $VALUES = new NetworkPolicy[]{NO_CACHE, NO_STORE, OFFLINE};
    }

    public static boolean shouldReadFromDiskCache(int networkPolicy) {
        return (NO_CACHE.index & networkPolicy) == 0;
    }

    public static boolean shouldWriteToDiskCache(int networkPolicy) {
        return (NO_STORE.index & networkPolicy) == 0;
    }

    public static boolean isOfflineOnly(int networkPolicy) {
        return (OFFLINE.index & networkPolicy) != 0;
    }

    private NetworkPolicy(String str, int i, int index) {
        super(str, i);
        this.index = index;
    }
}
