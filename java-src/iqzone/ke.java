package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: MemoryPolicy.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ke {
    public static final ke a = null;
    public static final ke b = null;
    private static final /* synthetic */ ke[] d = null;
    final int c;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ke;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/ke;-><clinit>()V");
        safedk_ke_clinit_1d2e80e0eb19b5e64c18410175a4b8c4();
        startTimeStats.stopMeasure("Liqzone/ke;-><clinit>()V");
    }

    public static ke valueOf(String name) {
        return (ke) Enum.valueOf(ke.class, name);
    }

    public static ke[] values() {
        return (ke[]) d.clone();
    }

    static void safedk_ke_clinit_1d2e80e0eb19b5e64c18410175a4b8c4() {
        a = new ke("NO_CACHE", 0, 1);
        b = new ke("NO_STORE", 1, 2);
        d = new ke[]{a, b};
    }

    static boolean a(int memoryPolicy) {
        return (a.c & memoryPolicy) == 0;
    }

    static boolean b(int memoryPolicy) {
        return (b.c & memoryPolicy) == 0;
    }

    private ke(String str, int i, int index) {
        super(str, i);
        this.c = index;
    }
}
