package com.applovin.impl.sdk;

import android.content.Context;
import android.content.Intent;
import com.applovin.adview.AppLovinConfirmationActivity;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppLovinCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
class bj implements Runnable {
    final /* synthetic */ bi a;

    bj(bi biVar) {
        this.a = biVar;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.g);
        AppLovinCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = (String) this.a.a.get(ee.Z);
        String strB = this.a.b();
        String str2 = (String) this.a.a.get(ee.ae);
        if (!ae.a((Class<?>) AppLovinConfirmationActivity.class, this.a.c)) {
            this.a.a(strB, null);
            return;
        }
        try {
            Intent intent = new Intent(this.a.c, (Class<?>) AppLovinConfirmationActivity.class);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "dialog_title", str);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "dialog_body", strB);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "dialog_button_text", str2);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.a.c, intent);
        } catch (Throwable th) {
            this.a.a(strB, th);
        }
    }
}
