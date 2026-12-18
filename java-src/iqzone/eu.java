package iqzone;

import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: OrientationLock.java */
/* JADX INFO: loaded from: classes3.dex */
public final class eu {
    public static final eu a = null;
    public static final eu b = null;
    public static final eu c = null;
    private static final /* synthetic */ eu[] d = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/eu;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/eu;-><clinit>()V");
        safedk_eu_clinit_a3adfd25b0d044e1728091d9654fda63();
        startTimeStats.stopMeasure("Liqzone/eu;-><clinit>()V");
    }

    private eu(String str, int i) {
        super(str, i);
    }

    public static eu valueOf(String name) {
        return (eu) Enum.valueOf(eu.class, name);
    }

    public static eu[] values() {
        return (eu[]) d.clone();
    }

    static void safedk_eu_clinit_a3adfd25b0d044e1728091d9654fda63() {
        a = new eu("PORTRAIT", 0);
        b = new eu("LANDSCAPE", 1);
        c = new eu(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 2);
        d = new eu[]{a, b, c};
    }
}
