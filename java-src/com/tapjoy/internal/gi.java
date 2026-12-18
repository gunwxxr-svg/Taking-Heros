package com.tapjoy.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.partials.TapJoyCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class gi {
    long c;
    boolean d;
    public fu e;
    public String f;
    et g;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, com.safedk.android.utils.b.m);
        TapJoyCameraBridge.activityStartActivity(p0, p1);
    }

    public abstract void a(gc gcVar, ez ezVar);

    public abstract void b();

    public boolean c() {
        return true;
    }

    static void a(Context context, String str) {
        if (!ct.c(str)) {
            try {
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception e) {
            }
        }
    }
}
