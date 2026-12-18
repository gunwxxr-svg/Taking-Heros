package com.applovin.impl.sdk;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class q {
    public static final q a = null;
    public static final q b = null;
    public static final q c = null;
    private static final /* synthetic */ q[] e = null;
    private final String d;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/sdk/q;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/q;-><clinit>()V");
        safedk_q_clinit_d9570d06c3255949edb8b644d7b33e30();
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/q;-><clinit>()V");
    }

    private q(String str, int i, String str2) {
        super(str, i);
        this.d = str2;
    }

    public static q a(String str) {
        if (b.toString().equalsIgnoreCase(str)) {
            return b;
        }
        return c.toString().equalsIgnoreCase(str) ? c : a;
    }

    static void safedk_q_clinit_d9570d06c3255949edb8b644d7b33e30() {
        a = new q(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0, HlsMediaPlaylist.ENCRYPTION_METHOD_NONE);
        b = new q("DIRECT", 1, "DIRECT");
        c = new q("INDIRECT", 2, "INDIRECT");
        e = new q[]{a, b, c};
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.d;
    }
}
