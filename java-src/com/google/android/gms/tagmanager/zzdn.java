package com.google.android.gms.tagmanager;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class zzdn extends BroadcastReceiver {

    @VisibleForTesting
    private static final String zzabi = zzdn.class.getName();
    private final zzfm zzbdd;

    zzdn(zzfm zzfmVar) {
        this.zzbdd = zzfmVar;
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            Bundle extras = intent.getExtras();
            Boolean boolValueOf = Boolean.FALSE;
            if (extras != null) {
                boolValueOf = Boolean.valueOf(intent.getExtras().getBoolean("noConnectivity"));
            }
            this.zzbdd.zzr(!boolValueOf.booleanValue());
            return;
        }
        if ("com.google.analytics.RADIO_POWERED".equals(action) && !intent.hasExtra(zzabi)) {
            this.zzbdd.zzpt();
        }
    }

    public static void zzv(Context context) {
        Intent intent = new Intent("com.google.analytics.RADIO_POWERED");
        intent.addCategory(context.getPackageName());
        intent.putExtra(zzabi, true);
        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, intent);
    }
}
