package com.bee7.sdk.publisher;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class StartAppOfferReceiver extends Activity implements NonObfuscatable {
    /* JADX WARN: Illegal instructions before constructor call */
    public StartAppOfferReceiver() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/StartAppOfferReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/StartAppOfferReceiver;-><init>()V");
    }

    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.bee7");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/StartAppOfferReceiver;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/StartAppOfferReceiver;->onCreate(Landroid/os/Bundle;)V");
            safedk_StartAppOfferReceiver_onCreate_c50125fcaf652d886ab7fe50ac3c1e9c(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/StartAppOfferReceiver;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private StartAppOfferReceiver(StartTimeStats p1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/StartAppOfferReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/publisher/StartAppOfferReceiver;-><init>()V")) {
        }
    }

    protected void safedk_StartAppOfferReceiver_onCreate_c50125fcaf652d886ab7fe50ac3c1e9c(Bundle p0) {
        super.onCreate(p0);
        Uri data = null;
        if (getIntent() != null) {
            data = safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(getIntent());
        }
        if (data == null) {
            com.bee7.sdk.common.util.Logger.debug("StartAppOfferReceiver", "Failed to start AppOffer from Ad GW: No AppOffer data", new Object[0]);
            return;
        }
        DefaultPublisher publisher = DefaultPublisher.getInstance();
        if (publisher != null && publisher.isEnabled()) {
            try {
                String appData = data.getQueryParameter("appOfferData");
                if (Utils.hasText(appData)) {
                    String appJ = Utils.decodeFromBase64(appData);
                    new JSONObject(appJ);
                } else {
                    com.bee7.sdk.common.util.Logger.debug("StartAppOfferReceiver", "Failed to start AppOffer from Ad GW: No AppOffer id", new Object[0]);
                }
            } catch (Exception ex) {
                com.bee7.sdk.common.util.Logger.debug("StartAppOfferReceiver", ex, "Failed to start app", new Object[0]);
            }
        } else {
            com.bee7.sdk.common.util.Logger.debug("StartAppOfferReceiver", "Failed to start AppOffer from Ad GW: Publisher not initialized", new Object[0]);
        }
        finish();
    }
}
