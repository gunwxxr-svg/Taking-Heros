package com.mintegral.msdk.videocommon.download;

import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.t;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.entity.m;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ResDownloadCheckManager.java */
/* JADX INFO: loaded from: classes5.dex */
public final class i {
    private static Map<String, Boolean> b;
    private Map<String, Boolean> a;
    private Map<String, Boolean> c;
    private Map<String, Boolean> d;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/i;-><clinit>()V");
            safedk_i_clinit_4a62d170b3368ab94b22fabca4ab67b5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/i;-><clinit>()V");
        }
    }

    /* synthetic */ i(byte b2) {
        this();
    }

    static void safedk_i_clinit_4a62d170b3368ab94b22fabca4ab67b5() {
        b = new HashMap();
    }

    private i() {
        this.a = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    /* JADX INFO: compiled from: ResDownloadCheckManager.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class a {
        public static i a;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/i$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/i$a;-><clinit>()V");
                safedk_i$a_clinit_84b7c1f6fd0f3d9cd4e174613aa05249();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/i$a;-><clinit>()V");
            }
        }

        static void safedk_i$a_clinit_84b7c1f6fd0f3d9cd4e174613aa05249() {
            a = new i((byte) 0);
        }
    }

    public static i a() {
        return a.a;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0171  */
    /* JADX WARN: Code duplicated, block: B:86:0x019d  */
    public final void a(List<CampaignEx> list, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        int iQ;
        boolean z4;
        boolean z5;
        List<CampaignEx.b.a> listE;
        List<String> list2;
        for (CampaignEx campaignEx : list) {
            if (campaignEx != null) {
                String videoUrlEncode = campaignEx.getVideoUrlEncode();
                String str2 = campaignEx.getendcard_url();
                if (this.a != null && !this.a.containsKey(videoUrlEncode)) {
                    this.a.put(videoUrlEncode, false);
                }
                if (this.c != null && !this.c.containsKey(str2)) {
                    this.c.put(str2, false);
                }
                CampaignEx.b rewardTemplateMode = campaignEx.getRewardTemplateMode();
                if (rewardTemplateMode != null && (listE = rewardTemplateMode.e()) != null) {
                    for (CampaignEx.b.a aVar : listE) {
                        if (aVar != null && (list2 = aVar.b) != null) {
                            for (String str3 : list2) {
                                if (!TextUtils.isEmpty(str3) && b != null && !b.containsKey(str3)) {
                                    b.put(str3, Boolean.valueOf(com.mintegral.msdk.base.common.c.b.a(com.mintegral.msdk.base.controller.a.d().i()).b(str3)));
                                }
                            }
                        }
                    }
                }
            }
            String id = campaignEx.getId();
            if (campaignEx != null) {
                String videoUrlEncode2 = campaignEx.getVideoUrlEncode();
                String str4 = campaignEx.getendcard_url();
                CampaignEx.b rewardTemplateMode2 = campaignEx.getRewardTemplateMode();
                if (!TextUtils.isEmpty(videoUrlEncode2) || !TextUtils.isEmpty(str4)) {
                    if (TextUtils.isEmpty(videoUrlEncode2)) {
                        z3 = true;
                    } else {
                        boolean zA = a(this.a, videoUrlEncode2);
                        if (zA) {
                            z2 = zA;
                        } else {
                            m mVarA = t.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).a(videoUrlEncode2);
                            Long lValueOf = Long.valueOf(mVarA.b());
                            int iC = mVarA.c();
                            com.mintegral.msdk.videocommon.e.b.a();
                            com.mintegral.msdk.videocommon.e.c cVarA = com.mintegral.msdk.videocommon.e.b.a(com.mintegral.msdk.base.controller.a.d().k(), str);
                            if (cVarA == null) {
                                iQ = 80;
                            } else {
                                iQ = cVarA.q();
                            }
                            boolean z6 = false;
                            if (iC != 0) {
                                z6 = lValueOf.longValue() * 100 > ((long) (iQ * iC));
                            }
                            if ((mVarA.d() == 5 || z6) && d(videoUrlEncode2)) {
                                this.a.put(videoUrlEncode2, true);
                                z2 = true;
                            } else {
                                z2 = zA;
                            }
                        }
                        if (!z2) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                    }
                    if (TextUtils.isEmpty(str4)) {
                        z4 = true;
                    } else {
                        boolean zA2 = a(this.c, str4);
                        if (!zA2 && !TextUtils.isEmpty(g.a().a(str4))) {
                            this.c.put(str4, true);
                            zA2 = true;
                        }
                        if (!zA2) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                    }
                    if (!a(rewardTemplateMode2)) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z3 && z4 && z5) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (z) {
                a(id, true);
            } else {
                a(id, false);
            }
        }
    }

    private void a(String str, boolean z) {
        if (this.d == null) {
            this.d = new HashMap();
        }
        this.d.put(str, Boolean.valueOf(z));
    }

    public final void a(String str) {
        if (this.a != null) {
            this.a = new HashMap();
        }
        this.a.put(str, true);
    }

    public final void b(String str) {
        if (this.c != null) {
            this.c = new HashMap();
        }
        this.c.put(str, true);
    }

    public static void c(String str) {
        if (b != null) {
            b = new HashMap();
        }
        b.put(str, true);
    }

    private static boolean a(Map<String, Boolean> map, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (map != null) {
            if (map.containsKey(str)) {
                return map.get(str).booleanValue();
            }
            map.put(str, false);
            return false;
        }
        new HashMap().put(str, false);
        return false;
    }

    public static boolean a(CampaignEx.b bVar) {
        boolean z;
        if (bVar == null) {
            return true;
        }
        List<CampaignEx.b.a> listE = bVar.e();
        if (listE != null) {
            for (CampaignEx.b.a aVar : listE) {
                if (aVar != null && aVar.b != null) {
                    for (String str : aVar.b) {
                        boolean zA = a(b, str);
                        if (zA) {
                            z = true;
                        } else {
                            z = com.mintegral.msdk.base.common.c.b.a(com.mintegral.msdk.base.controller.a.d().i()).b(str) ? true : zA;
                        }
                        if (!z) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    private static boolean d(String str) {
        File file = new File(com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.c) + File.separator + com.mintegral.msdk.base.utils.e.d(str));
        try {
            if (!MintegralFilesBridge.fileExists(file) || !file.isFile() || !MintegralFilesBridge.fileCanRead(file)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            if (!MIntegralConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }
}
