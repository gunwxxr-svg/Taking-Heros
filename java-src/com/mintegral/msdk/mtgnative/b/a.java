package com.mintegral.msdk.mtgnative.b;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.StringWriter;

/* JADX INFO: compiled from: NativeConst.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final String a = null;
    public static final String b = null;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgnative/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgnative/b/a;-><clinit>()V");
            safedk_a_clinit_7281677e58616d3f22378beaadd47b8b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgnative/b/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_7281677e58616d3f22378beaadd47b8b() {
        a = com.mintegral.msdk.base.common.a.h;
        b = com.mintegral.msdk.base.common.a.i;
    }

    public static String a(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(MintegralFilesBridge.printWriterCtor(stringWriter));
        return stringWriter.toString();
    }
}
