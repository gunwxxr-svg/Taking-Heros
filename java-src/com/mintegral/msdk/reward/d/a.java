package com.mintegral.msdk.reward.d;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.common.d.b;
import com.mintegral.msdk.base.entity.n;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: RewardReport.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/reward/d/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/reward/d/a;-><clinit>()V");
            safedk_a_clinit_703faf327d59a5c1d670f9cfcec3ca30();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/reward/d/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_703faf327d59a5c1d670f9cfcec3ca30() {
        a = a.class.getName();
    }

    public static void a(Context context, String str) {
        if (context != null) {
            try {
                u uVarA = u.a(i.a(context));
                if (!TextUtils.isEmpty(str) && uVarA != null && uVarA.c() > 30) {
                    List<n> listA = uVarA.a("2000022");
                    List<n> listA2 = uVarA.a("2000021");
                    List<n> listA3 = uVarA.a("2000039");
                    List<n> listA4 = uVarA.a("2000043");
                    List<n> listA5 = uVarA.a("2000045");
                    List<n> listA6 = uVarA.a("2000044");
                    String strA = n.a(listA2);
                    String strB = n.b(listA);
                    String strF = n.f(listA3);
                    String strC = n.c(listA4);
                    String strD = n.d(listA5);
                    String strE = n.e(listA6);
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(strA)) {
                        sb.append(strA);
                    }
                    if (!TextUtils.isEmpty(strB)) {
                        sb.append(strB);
                    }
                    if (!TextUtils.isEmpty(strF)) {
                        sb.append(strF);
                    }
                    if (!TextUtils.isEmpty(strC)) {
                        sb.append(strC);
                    }
                    if (!TextUtils.isEmpty(strD)) {
                        sb.append(strD);
                    }
                    if (!TextUtils.isEmpty(strE)) {
                        sb.append(strE);
                    }
                    h.b(a, "reward 批量上报：" + ((Object) sb));
                    if (!TextUtils.isEmpty(sb.toString())) {
                        String string = sb.toString();
                        if (context != null && !TextUtils.isEmpty(string) && !TextUtils.isEmpty(str)) {
                            try {
                                com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(context);
                                aVar.c();
                                aVar.b(com.mintegral.msdk.base.common.a.f, b.a(string, context, str), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.reward.d.a.1
                                    @Override // com.mintegral.msdk.base.common.d.c.b
                                    public final void a(String str2) {
                                        h.d(a.a, str2);
                                    }

                                    @Override // com.mintegral.msdk.base.common.d.c.b
                                    public final void b(String str2) {
                                        h.d(a.a, str2);
                                    }
                                });
                            } catch (Exception e) {
                                e.printStackTrace();
                                h.d(a, e.getMessage());
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
