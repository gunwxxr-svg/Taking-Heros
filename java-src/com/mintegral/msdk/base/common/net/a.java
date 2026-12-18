package com.mintegral.msdk.base.common.net;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: CommonAsyncHttpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends b {
    private static WeakHashMap<Context, com.mintegral.msdk.base.common.e.b> c;
    public com.mintegral.msdk.base.common.e.b a;
    private com.mintegral.msdk.base.common.e.b d;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/common/net/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/common/net/a;-><clinit>()V");
            safedk_a_clinit_fabdb868d8a4d2c1f11674dcb14fc765();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/common/net/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_fabdb868d8a4d2c1f11674dcb14fc765() {
        c = new WeakHashMap<>();
    }

    public a(Context context) {
        super(context);
    }

    public a(Context context, int i) {
        super(context, i);
    }

    @Override // com.mintegral.msdk.base.common.net.c
    protected void a(l lVar) {
        super.a(lVar);
    }

    @Override // com.mintegral.msdk.base.common.net.b
    public final void a() {
        if (c.get(this.b) != null) {
            this.d = c.get(this.b);
        } else {
            this.d = this.a == null ? new com.mintegral.msdk.base.common.e.b(this.b, 5) : this.a;
            c.put(this.b, this.d);
        }
    }

    @Override // com.mintegral.msdk.base.common.net.c
    protected final void a(f fVar) {
        this.d.b(fVar);
    }

    public static void b() {
        if (c != null) {
            c.clear();
        }
    }
}
