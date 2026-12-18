package com.smaato.soma.internal.utilities;

import android.util.Log;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;

/* JADX INFO: loaded from: classes3.dex */
public class Controller {
    private static int ATTEMPT;
    private static Controller instance;
    private static boolean shouldInit;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/utilities/Controller;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/utilities/Controller;-><clinit>()V");
            safedk_Controller_clinit_1f607e8d5649c27375b5754742afcde8();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/utilities/Controller;-><clinit>()V");
        }
    }

    static void safedk_Controller_clinit_1f607e8d5649c27375b5754742afcde8() {
        ATTEMPT = 0;
        shouldInit = false;
    }

    private Controller() {
    }

    public static Controller getInstance() {
        if (instance == null) {
            instance = new Controller();
        }
        return instance;
    }

    public void registerProblem() {
        ATTEMPT++;
        Debugger.showLog(new LogMessage("" + getClass().getCanonicalName(), "Something went wrong !!", 1, DebugCategory.DEBUG));
        if (ATTEMPT >= 10) {
            setShouldInit(true);
        }
    }

    public void sdkInitSuccess() {
        Log.e("", "INIT SUCCESS");
        ATTEMPT = 0;
        setShouldInit(false);
    }

    public boolean isShouldInit() {
        return shouldInit;
    }

    private void setShouldInit(boolean shouldInit2) {
        shouldInit = shouldInit2;
    }

    public boolean isClickInsideView(final View view, final float x, final float y) {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.internal.utilities.Controller.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                return Boolean.valueOf(x >= 0.0f && x <= ((float) view.getWidth()) && y >= 0.0f && y <= ((float) view.getHeight()));
            }
        }.execute().booleanValue();
    }
}
