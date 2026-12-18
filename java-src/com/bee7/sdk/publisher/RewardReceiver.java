package com.bee7.sdk.publisher;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class RewardReceiver extends BroadcastReceiver implements NonObfuscatable {
    public static final String PREF_PENDING_REWARDS = "pendingRewards";

    /* JADX WARN: Illegal instructions before constructor call */
    public RewardReceiver() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/RewardReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/RewardReceiver;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/RewardReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/RewardReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_RewardReceiver_onReceive_50252040bf9ecba8d2a534a595b50c8e(context, intent);
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/RewardReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private RewardReceiver(StartTimeStats p1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/RewardReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/sdk/publisher/RewardReceiver;-><init>()V")) {
        }
    }

    public void safedk_RewardReceiver_onReceive_50252040bf9ecba8d2a534a595b50c8e(Context p0, Intent p1) {
        com.bee7.sdk.common.util.Logger.debug("RewardReceiver", "Received broadcast", new Object[0]);
        if (safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1).equals(ReengageNotificationManager.ACTION_REENGAGE_NOTIFICATION)) {
            ReengageNotificationManager.getIt().createAndFireNotification(p0, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1));
            return;
        }
        String claimData = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, "claimData");
        if (claimData != null) {
            p0.getSharedPreferences(PREF_PENDING_REWARDS, 0).edit().putBoolean(claimData, true).commit();
        }
        String promoData = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, "promoData");
        if (Utils.hasText(promoData)) {
            try {
                JSONObject promoDataJ = new JSONObject(promoData);
                String sender = promoDataJ.optString("sender");
                if (Utils.hasText(sender) && !sender.equals(p0.getPackageName())) {
                    com.bee7.sdk.common.util.Logger.debug("RewardReceiver", "Received promo data from {0} {1}", sender, promoData);
                    PromoHelper.updatePromoData(p0, promoDataJ);
                }
            } catch (JSONException e) {
                com.bee7.sdk.common.util.Logger.debug("RewardReceiver", e, "Failed to parse promo data", new Object[0]);
            }
        }
    }
}
