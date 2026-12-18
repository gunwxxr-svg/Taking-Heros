package com.mintegral.msdk.video.module.a.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralCameraBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: CommonContainerNotifyListener.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends f {
    private Activity a;
    private CampaignEx b;

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.mintegral.msdk");
        MintegralCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public a(Activity activity, CampaignEx campaignEx) {
        this.a = activity;
        this.b = campaignEx;
    }

    @Override // com.mintegral.msdk.video.module.a.a.f, com.mintegral.msdk.video.module.a.a
    public void a(int i, Object obj) {
        super.a(i, obj);
        switch (i) {
            case 103:
            case 104:
                if (this.a != null) {
                    this.a.finish();
                }
                break;
            case 106:
                if (this.a != null && this.b != null) {
                    try {
                        Intent intent = new Intent();
                        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "android.intent.action.VIEW");
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(this.b.getClickURL()));
                        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.a, intent);
                    } catch (Throwable th) {
                        com.mintegral.msdk.base.utils.h.c("NotifyListener", th.getMessage(), th);
                    }
                    this.a.finish();
                    break;
                }
                break;
        }
    }
}
