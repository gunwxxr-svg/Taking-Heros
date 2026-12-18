package com.applovin.adview;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AppLovinConfirmationActivity extends Activity {
    /* JADX WARN: Illegal instructions before constructor call */
    public AppLovinConfirmationActivity() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinConfirmationActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinConfirmationActivity;-><init>()V");
    }

    private AppLovinConfirmationActivity(StartTimeStats p1) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinConfirmationActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/adview/AppLovinConfirmationActivity;-><init>()V")) {
        }
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.g);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinConfirmationActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinConfirmationActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AppLovinConfirmationActivity_onCreate_4cdda9256f9181d5d4e7c7cc03ad7b17(bundle);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinConfirmationActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    public void safedk_AppLovinConfirmationActivity_onCreate_4cdda9256f9181d5d4e7c7cc03ad7b17(Bundle p0) {
        super.onCreate(p0);
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        Intent intent = getIntent();
        builder.setTitle(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "dialog_title"));
        builder.setMessage(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "dialog_body"));
        builder.setCancelable(false);
        builder.setPositiveButton(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "dialog_button_text"), new a(this));
        builder.show();
    }
}
