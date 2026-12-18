package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AdSessionDetection.java */
/* JADX INFO: loaded from: classes3.dex */
public class iz {
    private final fj a;
    private final iv b;

    /* JADX INFO: compiled from: AdSessionDetection.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a extends b {
    }

    /* JADX INFO: compiled from: AdSessionDetection.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class b {
    }

    /* JADX INFO: compiled from: AdSessionDetection.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class c extends b {
    }

    public iz(fj context, iv adStatesMachine) {
        this.b = adStatesMachine;
        this.a = context;
    }

    public b a(fi launchType) {
        boolean canShow = true;
        boolean isConnected = this.a.f();
        if (isConnected) {
            switch (AnonymousClass1.a[launchType.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    if (this.b.a() != 0) {
                        canShow = false;
                    }
                    break;
                case 4:
                    if (this.b.a() != 0) {
                        canShow = false;
                    }
                    break;
                default:
                    canShow = false;
                    break;
            }
            if (canShow) {
                return new a();
            }
            return new c();
        }
        return new c();
    }

    /* JADX INFO: renamed from: iqzone.iz$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdSessionDetection.java */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/iz$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/iz$1;-><clinit>()V");
                safedk_iz$1_clinit_ae36753e4e7df248ce0a58d77e065c92();
                startTimeStats.stopMeasure("Liqzone/iz$1;-><clinit>()V");
            }
        }

        static void safedk_iz$1_clinit_ae36753e4e7df248ce0a58d77e065c92() {
            a = new int[fi.values().length];
            try {
                a[fi.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[fi.b.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[fi.c.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[fi.d.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }
}
