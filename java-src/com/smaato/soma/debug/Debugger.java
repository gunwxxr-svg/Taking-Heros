package com.smaato.soma.debug;

import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.CrashReportTemplate;

/* JADX INFO: loaded from: classes4.dex */
public class Debugger {
    public static int DEBUG_LEVEL = 0;
    public static final int Level_0 = 0;
    public static final int Level_1 = 1;
    public static final int Level_2 = 2;
    public static final int Level_3 = 3;
    private static String SDK_TAG;
    private static boolean enableCrashReporting;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/debug/Debugger;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/debug/Debugger;-><clinit>()V");
            safedk_Debugger_clinit_5450b63e3bbda80f458bc41535772ae1();
            startTimeStats.stopMeasure("Lcom/smaato/soma/debug/Debugger;-><clinit>()V");
        }
    }

    static void safedk_Debugger_clinit_5450b63e3bbda80f458bc41535772ae1() {
        DEBUG_LEVEL = 1;
        SDK_TAG = "SOMA_";
        enableCrashReporting = true;
    }

    public static boolean isCrashReportingEnabled() {
        return enableCrashReporting;
    }

    public static void enableCrashReporting(boolean enableCrashReporting2) {
        enableCrashReporting = enableCrashReporting2;
    }

    public static final void setDebugMode(int level) {
        if (level <= 3 && level >= 0) {
            DEBUG_LEVEL = level;
        } else {
            showLog(new LogMessage("DEBUGGER", "Value out of range, ignoring value", DEBUG_LEVEL, DebugCategory.WARNING));
        }
    }

    public static final void showLog(LogMessage message) {
        if (message.getLevel() <= DEBUG_LEVEL) {
            viewLog(message);
        }
    }

    /* JADX INFO: renamed from: com.smaato.soma.debug.Debugger$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$smaato$soma$debug$DebugCategory = null;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/debug/Debugger$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/debug/Debugger$2;-><clinit>()V");
                safedk_Debugger$2_clinit_23893b1b6f79bb9cee6818ac397ec51f();
                startTimeStats.stopMeasure("Lcom/smaato/soma/debug/Debugger$2;-><clinit>()V");
            }
        }

        static void safedk_Debugger$2_clinit_23893b1b6f79bb9cee6818ac397ec51f() {
            $SwitchMap$com$smaato$soma$debug$DebugCategory = new int[DebugCategory.values().length];
            try {
                $SwitchMap$com$smaato$soma$debug$DebugCategory[DebugCategory.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$smaato$soma$debug$DebugCategory[DebugCategory.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$smaato$soma$debug$DebugCategory[DebugCategory.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$smaato$soma$debug$DebugCategory[DebugCategory.VERVOSE.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$smaato$soma$debug$DebugCategory[DebugCategory.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$smaato$soma$debug$DebugCategory[DebugCategory.EXCEPTION.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private static void viewLog(LogMessage message) {
        switch (AnonymousClass2.$SwitchMap$com$smaato$soma$debug$DebugCategory[message.getCategory().ordinal()]) {
            case 1:
                Log.d(SDK_TAG + message.getTag(), message.getMsg());
                break;
            case 2:
                Log.e(SDK_TAG + message.getTag(), message.getMsg());
                break;
            case 3:
                Log.i(SDK_TAG + message.getTag(), message.getMsg());
                break;
            case 4:
                Log.v(SDK_TAG + message.getTag(), message.getMsg());
                break;
            case 5:
                Log.w(SDK_TAG + message.getTag(), message.getMsg());
                break;
            case 6:
                Log.e(SDK_TAG + message.getTag(), "", message.getException());
                break;
            default:
                Log.w(SDK_TAG + "DEBUG", "Should not happen !!");
                break;
        }
    }

    public static void methodStart(final Object o) {
        if (DEBUG_LEVEL == 3) {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.debug.Debugger.1
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    Log.d(Debugger.SDK_TAG + o.getClass(), "" + o.getClass().getEnclosingMethod().getName());
                    return null;
                }
            }.execute();
        }
    }
}
