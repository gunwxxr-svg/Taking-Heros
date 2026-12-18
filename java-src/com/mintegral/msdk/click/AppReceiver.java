package com.mintegral.msdk.click;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AppReceiver extends BroadcastReceiver {
    /* JADX WARN: Illegal instructions before constructor call */
    public AppReceiver() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/click/AppReceiver;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/AppReceiver;-><init>()V");
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws Throwable {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/click/AppReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/AppReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_AppReceiver_onReceive_46639a5b2ee81ef375d43905855e6d59(context, intent);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/AppReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    private AppReceiver(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/click/AppReceiver;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/click/AppReceiver;-><init>()V")) {
        }
    }

    public void safedk_AppReceiver_onReceive_46639a5b2ee81ef375d43905855e6d59(Context p0, Intent p1) throws Throwable {
        if (TextUtils.equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1), "android.intent.action.PACKAGE_ADDED")) {
            CampaignEx campaignExH = com.mintegral.msdk.base.b.g.b(i.a(p0)).h(safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(p1).getSchemeSpecificPart());
            if (campaignExH != null) {
                a.a(campaignExH, p0, "install");
            }
        }
    }
}
