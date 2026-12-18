package com.mintegral.msdk.mtgnative.c;

import android.content.Context;
import android.text.TextUtils;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.u;
import com.mintegral.msdk.base.entity.n;
import com.mintegral.msdk.base.utils.h;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: NativeVideoTrackingReport.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private static final String a = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgnative/c/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgnative/c/d;-><clinit>()V");
            safedk_d_clinit_09e80339e20ed5ea6cd62c650192631e();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgnative/c/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_09e80339e20ed5ea6cd62c650192631e() {
        a = d.class.getName();
    }

    public static void a(Context context, String str) {
        if (context != null) {
            try {
                u uVarA = u.a(i.a(context));
                if (!TextUtils.isEmpty(str) && uVarA != null && uVarA.c() > 30) {
                    List<n> listA = uVarA.a("2000022");
                    List<n> listA2 = uVarA.a("2000021");
                    List<n> listA3 = uVarA.a("2000043");
                    String strA = n.a(listA2);
                    String strB = n.b(listA);
                    String strC = n.c(listA3);
                    StringBuilder sb = new StringBuilder();
                    if (!TextUtils.isEmpty(strA)) {
                        sb.append(strA);
                    }
                    if (!TextUtils.isEmpty(strB)) {
                        sb.append(strB);
                    }
                    if (!TextUtils.isEmpty(strC)) {
                        sb.append(strC);
                    }
                    if (!TextUtils.isEmpty(sb.toString())) {
                        String string = sb.toString();
                        if (context != null && !TextUtils.isEmpty(string) && !TextUtils.isEmpty(str)) {
                            try {
                                com.mintegral.msdk.base.common.d.c.a aVar = new com.mintegral.msdk.base.common.d.c.a(context);
                                aVar.c();
                                aVar.b(com.mintegral.msdk.base.common.a.f, com.mintegral.msdk.base.common.d.b.a(string, context, str), new com.mintegral.msdk.base.common.d.c.b() { // from class: com.mintegral.msdk.mtgnative.c.d.1
                                    @Override // com.mintegral.msdk.base.common.d.c.b
                                    public final void a(String str2) {
                                        h.d(d.a, str2);
                                    }

                                    @Override // com.mintegral.msdk.base.common.d.c.b
                                    public final void b(String str2) {
                                        h.d(d.a, str2);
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
