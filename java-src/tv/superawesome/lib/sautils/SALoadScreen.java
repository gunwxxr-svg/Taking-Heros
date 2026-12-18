package tv.superawesome.lib.sautils;

import android.app.ProgressDialog;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class SALoadScreen {
    private static SALoadScreen instance;
    private ProgressDialog progress;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sautils/SALoadScreen;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sautils/SALoadScreen;-><clinit>()V");
            safedk_SALoadScreen_clinit_b6c5ec705500b85aba5db0f2611a9792();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sautils/SALoadScreen;-><clinit>()V");
        }
    }

    static void safedk_SALoadScreen_clinit_b6c5ec705500b85aba5db0f2611a9792() {
        instance = new SALoadScreen();
    }

    private SALoadScreen() {
    }

    public static SALoadScreen getInstance() {
        return instance;
    }

    public void show(Context c) {
        this.progress = new ProgressDialog(c);
        this.progress.setTitle("Loading");
        this.progress.setMessage("Wait while loading...");
        this.progress.show();
    }

    public void hide() {
        this.progress.dismiss();
    }
}
