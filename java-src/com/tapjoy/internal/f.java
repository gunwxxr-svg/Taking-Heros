package com.tapjoy.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyFilesBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends BroadcastReceiver {
    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/f;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/f;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            safedk_f_onReceive_b6d3f79970cf9507a605b1209c1d1c34(context, intent);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/f;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
        }
    }

    public void safedk_f_onReceive_b6d3f79970cf9507a605b1209c1d1c34(Context p0, Intent p1) {
        String strA = a(p1);
        if (strA != null) {
            a(p0, "install_referrer", strA);
        }
    }

    public static String a(Intent intent) {
        if ("com.android.vending.INSTALL_REFERRER".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent))) {
            return safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, TapjoyConstants.TJC_REFERRER);
        }
        return null;
    }

    private static boolean a(Context context, String str, String str2) {
        FileOutputStream fileOutputStreamContextOpenFileOutput = null;
        try {
            fileOutputStreamContextOpenFileOutput = TapJoyFilesBridge.contextOpenFileOutput(context, str, 0);
            bl.a(fileOutputStreamContextOpenFileOutput, str2);
            fileOutputStreamContextOpenFileOutput.close();
            return true;
        } catch (FileNotFoundException e) {
            return false;
        } catch (IOException e2) {
            dc.a(fileOutputStreamContextOpenFileOutput);
            TapJoyFilesBridge.contextDeleteFile(context, "install_referrer");
            return false;
        }
    }
}
