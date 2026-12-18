package com.squareup.picasso;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public final class MemoryPolicy {
    private static final /* synthetic */ MemoryPolicy[] $VALUES = null;
    public static final MemoryPolicy NO_CACHE = null;
    public static final MemoryPolicy NO_STORE = null;
    final int index;

    static {
        Logger.d("Picasso|SafeDK: Execution> Lcom/squareup/picasso/MemoryPolicy;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.squareup.picasso", "Lcom/squareup/picasso/MemoryPolicy;-><clinit>()V");
        safedk_MemoryPolicy_clinit_8fac134f2e127996d67109a871469f63();
        startTimeStats.stopMeasure("Lcom/squareup/picasso/MemoryPolicy;-><clinit>()V");
    }

    public static MemoryPolicy valueOf(String name) {
        return (MemoryPolicy) Enum.valueOf(MemoryPolicy.class, name);
    }

    public static MemoryPolicy[] values() {
        return (MemoryPolicy[]) $VALUES.clone();
    }

    static void safedk_MemoryPolicy_clinit_8fac134f2e127996d67109a871469f63() {
        NO_CACHE = new MemoryPolicy("NO_CACHE", 0, 1);
        NO_STORE = new MemoryPolicy("NO_STORE", 1, 2);
        $VALUES = new MemoryPolicy[]{NO_CACHE, NO_STORE};
    }

    static boolean shouldReadFromMemoryCache(int memoryPolicy) {
        return (NO_CACHE.index & memoryPolicy) == 0;
    }

    static boolean shouldWriteToMemoryCache(int memoryPolicy) {
        return (NO_STORE.index & memoryPolicy) == 0;
    }

    private MemoryPolicy(String str, int i, int index) {
        super(str, i);
        this.index = index;
    }
}
