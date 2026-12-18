package com.mintegral.msdk.videocommon.d;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.common.d.b;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.n;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: VideoReport.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/d/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/d/a;-><clinit>()V");
            safedk_a_clinit_3aa24ac14c9202bdec6df9a2c6b37735();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/d/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_3aa24ac14c9202bdec6df9a2c6b37735() {
        a = a.class.getName();
    }

    private static void a(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(context);
                aVar.c();
                aVar.b(com.mintegral.msdk.base.common.a.f, b.a(str, context, str2), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.videocommon.d.a.1
                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void a(String str3) {
                    }

                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void b(String str3) {
                        h.d(a.a, str3);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                h.d(a, e.getMessage());
            }
        }
    }

    public static void a(Context context, CampaignEx campaignEx, int i, String str) {
        if (context != null && campaignEx != null && !TextUtils.isEmpty(str)) {
            int iN = c.n(context);
            a(context, n.a(new n("2000023", iN, campaignEx.getVideoLength(), campaignEx.getNoticeUrl() != null ? campaignEx.getNoticeUrl() : campaignEx.getClickURL(), i, campaignEx.getBty(), c.a(context, iN))), str);
        }
    }

    public static void a(Context context, String str) {
        if (context != null) {
            try {
                u uVarA = u.a(i.a(context));
                if (uVarA != null && uVarA.c() > 30 && !TextUtils.isEmpty(str)) {
                    List<n> listA = uVarA.a("2000025");
                    List<n> listA2 = uVarA.a("2000024");
                    List<n> listA3 = uVarA.a("2000044");
                    String strA = n.a(listA2);
                    String strB = n.b(listA);
                    String strB2 = n.b(listA3);
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(strA)) {
                        sb.append(strA);
                    }
                    if (!TextUtils.isEmpty(strB)) {
                        sb.append(strB);
                    }
                    if (!TextUtils.isEmpty(strB2)) {
                        sb.append(strB2);
                    }
                    if (!TextUtils.isEmpty(sb.toString())) {
                        a(context, sb.toString(), str);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
