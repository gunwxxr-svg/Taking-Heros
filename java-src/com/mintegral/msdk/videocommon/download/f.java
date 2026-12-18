package com.mintegral.msdk.videocommon.download;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: DownloadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f {
    private com.mintegral.msdk.base.common.e.b a;

    /* synthetic */ f(byte b) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DownloadTask.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a {
        public static f a;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/videocommon/download/f$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/videocommon/download/f$a;-><clinit>()V");
                safedk_f$a_clinit_c02ea72128b32fb8ff6f06e80c0b2aea();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/videocommon/download/f$a;-><clinit>()V");
            }
        }

        static void safedk_f$a_clinit_c02ea72128b32fb8ff6f06e80c0b2aea() {
            a = new f((byte) 0);
        }
    }

    private f() {
        if (com.mintegral.msdk.base.controller.a.d().i() == null) {
            return;
        }
        this.a = new com.mintegral.msdk.base.common.e.b(com.mintegral.msdk.base.controller.a.d().i());
    }

    public final void a(com.mintegral.msdk.base.common.e.a aVar) {
        if (this.a != null) {
            this.a.b(aVar);
        }
    }
}
