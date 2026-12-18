package com.mintegral.msdk.base.common.d.b;

import android.content.Context;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.q;
import com.mintegral.msdk.base.entity.l;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: LogFileController.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final String a = null;
    private static a b;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/d/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/d/b/a;-><clinit>()V");
            safedk_a_clinit_919e8fcab14891f3eabb2771b576602e();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/d/b/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_919e8fcab14891f3eabb2771b576602e() {
        a = a.class.getSimpleName();
        b = null;
    }

    private a() {
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    public static List<l> a(Context context) {
        if (context != null && q.a(i.a(context)).c() > 0) {
            return q.a(i.a(context)).e();
        }
        return null;
    }
}
