package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.IllegalFormatException;

/* JADX INFO: compiled from: Preconditions.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ee {
    public static void a(boolean expression) {
        b(expression, true, "Illegal argument.", "");
    }

    public static void a(Object reference) {
        a(reference, true, "Object can not be null.", "");
    }

    /* JADX INFO: compiled from: Preconditions.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        private static volatile boolean a;

        static {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/ee$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/ee$a;-><clinit>()V");
                a = false;
                startTimeStats.stopMeasure("Liqzone/ee$a;-><clinit>()V");
            }
        }

        public static boolean a(boolean expression) {
            return ee.b(expression, a, "Illegal argument", "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(boolean expression, boolean allowThrow, String errorMessageTemplate, Object... errorMessageArgs) {
        if (expression) {
            return true;
        }
        a(errorMessageTemplate, errorMessageArgs);
        if (allowThrow) {
        }
        return false;
    }

    private static boolean a(Object reference, boolean allowThrow, String errorMessageTemplate, Object... errorMessageArgs) {
        if (reference != null) {
            return true;
        }
        a(errorMessageTemplate, errorMessageArgs);
        if (allowThrow) {
        }
        return false;
    }

    private static String a(String template, Object... args) {
        String template2 = String.valueOf(template);
        try {
            return String.format(template2, args);
        } catch (IllegalFormatException e) {
            return template2;
        }
    }
}
