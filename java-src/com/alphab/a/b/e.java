package com.alphab.a.b;

import android.content.Context;
import com.mintegral.msdk.base.common.net.l;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: SCReq.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.mintegral.msdk.base.common.net.a {
    public static void safedk_putField_b_a_431d333456baeadbd0b3f1ff332efe22(com.mintegral.msdk.base.common.net.a pObj, com.mintegral.msdk.base.common.e.b pField) {
        Logger.d("Mintegral|SafeDK: Field> Lcom/mintegral/msdk/base/common/net/a;->a:Lcom/mintegral/msdk/base/common/e/b;");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/a;->a:Lcom/mintegral/msdk/base/common/e/b;");
            pObj.a = pField;
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/a;->a:Lcom/mintegral/msdk/base/common/e/b;");
        }
    }

    public e(Context context, com.mintegral.msdk.base.common.e.b bVar) {
        super(context);
        safedk_putField_b_a_431d333456baeadbd0b3f1ff332efe22(this, bVar);
    }

    @Override // com.mintegral.msdk.base.common.net.a, com.mintegral.msdk.base.common.net.c
    protected final void a(l lVar) {
    }
}
