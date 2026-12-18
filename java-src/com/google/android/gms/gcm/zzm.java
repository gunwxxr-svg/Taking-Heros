package com.google.android.gms.gcm;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
final class zzm implements zzn {
    private final PendingIntent zzat;
    private final Context zzk;

    zzm(Context context) {
        this.zzk = context;
        this.zzat = PendingIntent.getBroadcast(context, 0, new Intent().setPackage("com.google.example.invalidpackage"), 0);
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    private final Intent zzh(String str) {
        Intent intent = new Intent("com.google.android.gms.gcm.ACTION_SCHEDULE");
        intent.setPackage("com.google.android.gms");
        intent.putExtra("app", this.zzat);
        intent.putExtra("source", 4);
        intent.putExtra("source_version", 12451000);
        intent.putExtra("scheduler_action", str);
        return intent;
    }

    @Override // com.google.android.gms.gcm.zzn
    public final boolean zzd(ComponentName componentName) {
        Intent intentZzh = zzh("CANCEL_ALL");
        intentZzh.putExtra("component", componentName);
        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intentZzh);
        return true;
    }

    @Override // com.google.android.gms.gcm.zzn
    public final boolean zzd(ComponentName componentName, String str) {
        Intent intentZzh = zzh("CANCEL_TASK");
        intentZzh.putExtra("component", componentName);
        intentZzh.putExtra("tag", str);
        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intentZzh);
        return true;
    }

    @Override // com.google.android.gms.gcm.zzn
    public final boolean zzd(Task task) {
        Intent intentZzh = zzh("SCHEDULE_TASK");
        Bundle bundle = new Bundle();
        task.toBundle(bundle);
        intentZzh.putExtras(bundle);
        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.zzk, intentZzh);
        return true;
    }
}
