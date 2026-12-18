package com.mintegral.msdk.interstitial.b;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.base.b.f;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: InterstitialCamapignCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String a = null;
    private static a c;
    private f b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/interstitial/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/interstitial/b/a;-><clinit>()V");
            safedk_a_clinit_1416eb7d252cd2f069ddb8463c58ca42();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/interstitial/b/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_1416eb7d252cd2f069ddb8463c58ca42() {
        a = a.class.getName();
        c = null;
    }

    private a() {
        try {
            Context contextI = com.mintegral.msdk.base.controller.a.d().i();
            if (contextI != null) {
                this.b = f.a(i.a(contextI));
            } else {
                h.d(a, "InterstitialCamapignCache get Context is null");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static a a() {
        if (c == null) {
            try {
                synchronized (a.class) {
                    if (c == null) {
                        c = new a();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return c;
    }

    public final List<CampaignEx> a(String str) {
        Exception e;
        List<CampaignEx> listA;
        ArrayList arrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (listA = this.b.a(str, 1, 0, 1)) == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                Iterator<CampaignEx> it = listA.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
            }
        } catch (Exception e3) {
            e = e3;
        }
        e.printStackTrace();
        return arrayList;
    }

    public final void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    this.b.a(campaignEx.getId(), str);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void a(List<CampaignEx> list, String str) {
        if (list != null && list.size() > 0 && !TextUtils.isEmpty(str)) {
            Iterator<CampaignEx> it = list.iterator();
            while (it.hasNext()) {
                a(it.next(), str);
            }
        }
    }

    public final void b(CampaignEx campaignEx, String str) {
        try {
            if (this.b != null && campaignEx != null && !TextUtils.isEmpty(str)) {
                this.b.a(campaignEx, str, 0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final synchronized void a(long j, String str) {
        try {
            if (this.b != null && j != 0 && !TextUtils.isEmpty(str)) {
                this.b.a(j, str);
            }
        } catch (Exception e) {
            e.printStackTrace();
            h.d(a, e.getMessage());
        }
    }
}
