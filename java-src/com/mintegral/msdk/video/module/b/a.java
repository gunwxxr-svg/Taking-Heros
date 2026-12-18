package com.mintegral.msdk.video.module.b;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.common.d.b;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.videocommon.b.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: VideoViewReport.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static boolean a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/b/a;-><clinit>()V");
            safedk_a_clinit_ff5e9acb0e9f47f30abbafd02fa4de73();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/b/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_ff5e9acb0e9f47f30abbafd02fa4de73() {
        a = false;
    }

    public static void a() {
        a = false;
    }

    public static void a(String str, String str2) {
        try {
            if (com.mintegral.msdk.base.controller.a.d().i() != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(com.mintegral.msdk.base.controller.a.d().i());
                aVar.c();
                aVar.b(com.mintegral.msdk.base.common.a.f, b.a(str, com.mintegral.msdk.base.controller.a.d().i(), str2), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.video.module.b.a.1
                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void a(String str3) {
                        h.d("VideoViewReport", str3);
                    }

                    @Override // com.mintegral.msdk.base.common.d.c.b
                    public final void b(String str3) {
                        h.d("VideoViewReport", str3);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            h.d("VideoViewReport", e.getMessage());
        }
    }

    public static void a(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().l() != null) {
            com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().l(), false);
        }
    }

    public static void b(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().f() != null) {
            com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().f(), false);
        }
    }

    public static void c(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().g() != null) {
            com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().g(), false);
        }
    }

    public static void d(Context context, CampaignEx campaignEx) {
        if (!a && campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().h() != null) {
            com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().h(), false);
            a = true;
        }
    }

    public static void a(Context context, CampaignEx campaignEx, int i) {
        try {
            String[] strArrM = campaignEx.getNativeVideoTracking().m();
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && strArrM != null) {
                String[] strArr = new String[strArrM.length];
                for (int i2 = 0; i2 < strArrM.length; i2++) {
                    String str = strArrM[i2];
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("endscreen_type", i);
                    strArr[i2] = str + "&value=" + URLEncoder.encode(com.mintegral.msdk.base.utils.a.b(jSONObject.toString()));
                }
                com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), strArr, true);
            }
        } catch (Throwable th) {
            h.d("", "reportEndcardshowData error");
        }
    }

    public static void e(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().n() != null) {
            com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().n(), false);
        }
    }

    public static void f(Context context, CampaignEx campaignEx) {
        if (campaignEx != null && campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().i() != null) {
            com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().i(), false);
        }
    }

    public static void a(Context context, CampaignEx campaignEx, int i, int i2) {
        int i3;
        int i4 = 0;
        if (i2 != 0 && context != null && campaignEx != null) {
            try {
                List<Map<Integer, String>> listE = campaignEx.getNativeVideoTracking().e();
                int i5 = ((i + 1) * 100) / i2;
                if (listE != null) {
                    while (i4 < listE.size()) {
                        Map<Integer, String> map = listE.get(i4);
                        if (map != null && map.size() > 0) {
                            Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry<Integer, String> next = it.next();
                                int iIntValue = next.getKey().intValue();
                                String value = next.getValue();
                                if (iIntValue > i5 || TextUtils.isEmpty(value)) {
                                    i3 = i4;
                                } else {
                                    com.mintegral.msdk.click.a.a(context, campaignEx, campaignEx.getCampaignUnitId(), new String[]{value}, true);
                                    it.remove();
                                    listE.remove(i4);
                                    i3 = i4 - 1;
                                }
                                i4 = i3;
                            }
                        }
                        i4++;
                    }
                }
            } catch (Throwable th) {
                h.d("", "reportPlayPercentageData error");
            }
        }
    }

    public static void a(CampaignEx campaignEx, Map<Integer, String> map, String str, int i) {
        if (campaignEx != null && map != null) {
            try {
                if (map.size() > 0) {
                    Iterator<Map.Entry<Integer, String>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<Integer, String> next = it.next();
                        Integer key = next.getKey();
                        String value = next.getValue();
                        if (i == key.intValue() && !TextUtils.isEmpty(value)) {
                            com.mintegral.msdk.click.a.a(com.mintegral.msdk.base.controller.a.d().i(), campaignEx, str, value, false, false);
                            it.remove();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (campaignEx.getAdUrlList() != null && campaignEx.getAdUrlList().size() > 0) {
                    for (String str2 : campaignEx.getAdUrlList()) {
                        if (!TextUtils.isEmpty(str2)) {
                            com.mintegral.msdk.click.a.a(com.mintegral.msdk.base.controller.a.d().i(), campaignEx, str, str2, false, false);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void a(CampaignEx campaignEx, c cVar, String str, String str2) {
        if (campaignEx != null) {
            try {
                com.mintegral.msdk.video.module.c.a aVar = new com.mintegral.msdk.video.module.c.a(com.mintegral.msdk.base.controller.a.d().i());
                l lVar = new l();
                lVar.a("user_id", com.mintegral.msdk.base.utils.a.b(str2));
                lVar.a("cb_type", "1");
                lVar.a(CampaignEx.JSON_KEY_REWARD_NAME, cVar.a());
                lVar.a(CampaignEx.JSON_KEY_REWARD_AMOUNT, new StringBuilder().append(cVar.b()).toString());
                lVar.a(MIntegralConstans.PROPERTIES_UNIT_ID, str);
                lVar.a("click_id", campaignEx.getRequestIdNotice());
                h.d("VideoViewReport", lVar.b());
                aVar.a(campaignEx.getHost() + "/addReward?", lVar, new C0130a(campaignEx, lVar, str));
            } catch (Throwable th) {
                h.c("VideoViewReport", th.getMessage(), th);
            }
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.video.module.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoViewReport.java */
    /* JADX INFO: loaded from: classes.dex */
    private static final class C0130a extends com.mintegral.msdk.base.common.d.c.b {
        private WeakReference<CampaignEx> a;
        private WeakReference<l> b;
        private WeakReference<String> c;

        public C0130a(CampaignEx campaignEx, l lVar, String str) {
            this.a = new WeakReference<>(campaignEx);
            this.b = new WeakReference<>(lVar);
            this.c = new WeakReference<>(str);
        }

        @Override // com.mintegral.msdk.base.common.d.c.b
        public final void a(String str) {
            h.b("VideoViewReport", "addReward Success");
        }

        @Override // com.mintegral.msdk.base.common.d.c.b
        public final void b(String str) {
            h.d("VideoViewReport", "addReward onFailed");
        }
    }
}
