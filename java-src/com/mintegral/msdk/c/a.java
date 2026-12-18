package com.mintegral.msdk.c;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.f;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.mintegral.msdk.base.utils.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ShortCutsDataManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static int a;
    public static int b;
    public static int c;
    public static int d;
    private static String e;
    private com.mintegral.msdk.click.a f;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/c/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/c/a;-><clinit>()V");
            safedk_a_clinit_31ddc07a0242978904c916bee7ac0a4c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/c/a;-><clinit>()V");
        }
    }

    /* synthetic */ a(byte b2) {
        this();
    }

    static void safedk_a_clinit_31ddc07a0242978904c916bee7ac0a4c() {
        e = "ShortCutsDataManager";
        a = 3;
        b = 1;
        c = 4;
        d = 5;
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ShortCutsDataManager.java */
    private static class C0115a {
        private static a a;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/c/a$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/c/a$a;-><clinit>()V");
                safedk_a$a_clinit_d7a07e094a78f833f2e5cf281ea6b25a();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/c/a$a;-><clinit>()V");
            }
        }

        static void safedk_a$a_clinit_d7a07e094a78f833f2e5cf281ea6b25a() {
            a = new a((byte) 0);
        }
    }

    private a() {
    }

    public static a a() {
        return C0115a.a;
    }

    public final void a(final Context context, final int i, final com.mintegral.msdk.c.a.a aVar) {
        new com.mintegral.msdk.base.common.e.b(context).b(new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.c.a.1
            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                com.mintegral.msdk.c.b.a aVar2 = new com.mintegral.msdk.c.b.a(context);
                l lVar = new l();
                com.mintegral.msdk.b.b.a();
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (aVarB == null) {
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b();
                }
                String strE = aVarB.e();
                if (TextUtils.isEmpty(strE)) {
                    aVar.a();
                    return;
                }
                lVar.a("app_id", com.mintegral.msdk.base.controller.a.d().k());
                lVar.a("sign", CommonMD5.getMD5(com.mintegral.msdk.base.controller.a.d().k() + com.mintegral.msdk.base.controller.a.d().l()));
                lVar.a("jm_a", b.a(context).c());
                lVar.a("jm_n", new StringBuilder().append(b.a(context).a()).toString());
                lVar.a("jm_l", b.a(context).b());
                lVar.a(MIntegralConstans.PROPERTIES_UNIT_ID, strE);
                lVar.a("jm_dp_ads", f.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).d(strE));
                lVar.a("req_type", new StringBuilder().append(i).toString());
                lVar.a("ad_type", "289");
                Looper.prepare();
                aVar2.a(com.mintegral.msdk.base.common.a.h, lVar, new com.mintegral.msdk.c.b.b() { // from class: com.mintegral.msdk.c.a.1.1
                    @Override // com.mintegral.msdk.c.b.b
                    public final void a(CampaignUnit campaignUnit) {
                        if (aVar != null) {
                            if (campaignUnit.getJmDo() == a.a) {
                                aVar.b();
                            } else {
                                aVar.a(a.a(a.this, context, campaignUnit.getAds()));
                            }
                        }
                    }

                    @Override // com.mintegral.msdk.c.b.b
                    public final void b(CampaignUnit campaignUnit) {
                        if (aVar != null) {
                            if (campaignUnit != null && campaignUnit.getJmDo() == a.a) {
                                aVar.b();
                            } else {
                                aVar.a();
                            }
                        }
                    }
                });
                Looper.loop();
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        });
    }

    public final void a(Context context, CampaignEx campaignEx, com.mintegral.msdk.c.a.a aVar) {
        a(context, d, aVar);
        a(context, campaignEx, 1);
    }

    public final void a(Context context, CampaignEx campaignEx, int i) {
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB == null) {
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b();
        }
        if (this.f == null) {
            this.f = new com.mintegral.msdk.click.a(context, aVarB.e());
        }
        if (i == 1) {
            this.f.b(campaignEx);
        } else if (i == 2) {
            this.f.a(campaignEx);
        }
    }

    static /* synthetic */ List a(a aVar, Context context, List list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list.size()) {
                return arrayList;
            }
            CampaignEx campaignEx = (CampaignEx) list.get(i2);
            if (campaignEx != null && !com.mintegral.msdk.base.utils.l.a(context, campaignEx.getPackageName())) {
                arrayList.add(campaignEx);
                if (campaignEx != null && campaignEx.getLinkType() == 3) {
                    switch (campaignEx.getJmPd()) {
                        case 0:
                            break;
                        case 1:
                            aVar.a(context, campaignEx, 2);
                            break;
                        default:
                            if (c.n(context) == 9) {
                                aVar.a(context, campaignEx, 2);
                            }
                            break;
                    }
                }
            }
            i = i2 + 1;
        }
    }
}
