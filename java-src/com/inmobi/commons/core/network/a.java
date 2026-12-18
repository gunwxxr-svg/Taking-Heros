package com.inmobi.commons.core.network;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AsyncNetworkTask.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {
    private static final String a = null;
    private c b;
    private InterfaceC0097a c;

    /* JADX INFO: renamed from: com.inmobi.commons.core.network.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncNetworkTask.java */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC0097a {
        void a(d dVar);

        void b(d dVar);
    }

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/network/a;-><clinit>()V");
            safedk_a_clinit_0156431abf5a3922ffae2fd46551a366();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_0156431abf5a3922ffae2fd46551a366() {
        a = a.class.getSimpleName();
    }

    public a(c cVar, InterfaceC0097a interfaceC0097a) {
        this.b = cVar;
        this.c = interfaceC0097a;
    }

    public final void a() {
        inMobiThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.inmobi.commons.core.network.a.1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                try {
                    d dVarA = new b(a.this.b).a();
                    if (dVarA.a()) {
                        a.this.c.b(dVarA);
                    } else {
                        a.this.c.a(dVarA);
                    }
                } catch (Exception e) {
                    String unused = a.a;
                    new StringBuilder("Network request failed with unexpected error: ").append(e.getMessage());
                    NetworkError networkError = new NetworkError(NetworkError.ErrorCode.UNKNOWN_ERROR, "Network request failed with unknown error");
                    d dVar = new d(a.this.b);
                    dVar.b = networkError;
                    a.this.c.b(dVar);
                }
            }
        }));
    }
}
