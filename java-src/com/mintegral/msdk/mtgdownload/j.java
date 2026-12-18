package com.mintegral.msdk.mtgdownload;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: NotificationUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static String a(int i, String str) {
        if (i == 0) {
            return null;
        }
        return new StringBuilder().append(i).toString() + ":" + str;
    }

    public static PendingIntent a(Context context, String str) {
        Intent intent = new Intent();
        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "com.mintegral.msdk.download.action");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.mintegral.msdk.broadcast.download.msg", str);
        return PendingIntent.getService(context, str.hashCode(), intent, C.SAMPLE_FLAG_DECODE_ONLY);
    }
}
