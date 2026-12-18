package com.outfit7.funnetworks;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class InstallReferrer extends BroadcastReceiver {
    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            Util.storeReferrer(context, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent).getString(TapjoyConstants.TJC_REFERRER));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            ActivityInfo ai = context.getPackageManager().getReceiverInfo(new ComponentName(context, "com.outfit7.funnetworks.InstallReferrer"), 128);
            Bundle bundle = ai.metaData;
            Set<String> keys = bundle.keySet();
            for (String k : keys) {
                String v = bundle.getString(k);
                try {
                    ((BroadcastReceiver) Class.forName(v).newInstance()).onReceive(context, intent);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
