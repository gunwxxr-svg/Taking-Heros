package com.soomla.traceback;

import android.content.Context;
import android.content.Intent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.i.ax;
import com.soomla.traceback.i.bb;
import com.soomla.traceback.i.bt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class LocalEventManager {
    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static void post(Context context, String str, JSONObject jSONObject, Object... objArr) {
        Intent intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0 = safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(new Intent(str), bb.f1223, jSONObject.toString());
        if (objArr != null) {
            for (int i = 0; i < objArr.length; i++) {
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0, new StringBuilder().append(bb.f1157).append(i).toString(), bt.m1052(objArr[i], str));
            }
        }
        ax.m872(context).m876(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0);
    }

    public static void register(Context context, String str, LocalEvent localEvent) {
        bt.m1042(context, str, localEvent);
    }

    public static void unregister(Context context, LocalEvent localEvent) {
        bt.m1055(context, localEvent);
    }
}
