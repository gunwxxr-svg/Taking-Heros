package com.tapjoy;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.be;
import com.tapjoy.internal.fn;
import com.tapjoy.internal.fo;
import com.tapjoy.internal.fq;
import com.tapjoy.internal.gb;
import com.tapjoy.internal.gc;

/* JADX INFO: loaded from: classes4.dex */
public class FiveRocksIntegration {
    private static be a;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/FiveRocksIntegration;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/FiveRocksIntegration;-><clinit>()V");
            safedk_FiveRocksIntegration_clinit_eec9e9eb62142ca2e64f7079d056eaf1();
            startTimeStats.stopMeasure("Lcom/tapjoy/FiveRocksIntegration;-><clinit>()V");
        }
    }

    static void safedk_FiveRocksIntegration_clinit_eec9e9eb62142ca2e64f7079d056eaf1() {
        a = new be();
    }

    public static void addPlacementCallback(String placement, TJPlacement p) {
        synchronized (a) {
            a.put(placement, p);
        }
    }

    public static void a() {
        gb gbVarA = gb.a();
        if (!gbVarA.c) {
            gbVarA.c = true;
        }
        fq fqVar = new fq() { // from class: com.tapjoy.FiveRocksIntegration.1
            @Override // com.tapjoy.internal.fq
            public final void a(String str) {
            }

            @Override // com.tapjoy.internal.fq
            public final void b(String str) {
                TJPlacement tJPlacement;
                synchronized (FiveRocksIntegration.a) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                }
                if (tJPlacement != null && tJPlacement.a != null) {
                    tJPlacement.a.onContentReady(tJPlacement);
                }
            }

            @Override // com.tapjoy.internal.fq
            public final void c(String str) {
                TJPlacement tJPlacement;
                synchronized (FiveRocksIntegration.a) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                }
                if (tJPlacement != null && tJPlacement.a != null) {
                    tJPlacement.a.onContentShow(tJPlacement);
                }
            }

            @Override // com.tapjoy.internal.fq
            public final void d(String str) {
            }

            @Override // com.tapjoy.internal.fq
            public final void a(String str, fn fnVar) {
                if (fnVar != null) {
                    fnVar.a(e(str));
                }
            }

            @Override // com.tapjoy.internal.fq
            public final void a(String str, String str2, fn fnVar) {
                TJPlacement tJPlacement;
                if (fnVar != null) {
                    fnVar.a(e(str));
                }
                synchronized (FiveRocksIntegration.a) {
                    tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                }
                if (tJPlacement != null) {
                    TapjoyConnectCore.viewDidClose(str2);
                    if (tJPlacement.a != null) {
                        tJPlacement.a.onContentDismiss(tJPlacement);
                    }
                }
            }

            private fo e(final String str) {
                return new fo() { // from class: com.tapjoy.FiveRocksIntegration.1.1
                    @Override // com.tapjoy.internal.fo
                    public final void a(final String str2, String str3) {
                        TJPlacement tJPlacement;
                        synchronized (FiveRocksIntegration.a) {
                            tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                        }
                        if (tJPlacement != null && tJPlacement.a != null) {
                            tJPlacement.a.onPurchaseRequest(tJPlacement, new TJActionRequest() { // from class: com.tapjoy.FiveRocksIntegration.1.1.1
                                @Override // com.tapjoy.TJActionRequest
                                public final String getRequestId() {
                                    return str2;
                                }

                                @Override // com.tapjoy.TJActionRequest
                                public final String getToken() {
                                    return null;
                                }

                                @Override // com.tapjoy.TJActionRequest
                                public final void completed() {
                                }

                                @Override // com.tapjoy.TJActionRequest
                                public final void cancelled() {
                                }
                            }, str3);
                        }
                    }

                    @Override // com.tapjoy.internal.fo
                    public final void a(final String str2, String str3, int i, final String str4) {
                        TJPlacement tJPlacement;
                        synchronized (FiveRocksIntegration.a) {
                            tJPlacement = (TJPlacement) FiveRocksIntegration.a.get(str);
                        }
                        if (tJPlacement != null && tJPlacement.a != null) {
                            tJPlacement.a.onRewardRequest(tJPlacement, new TJActionRequest() { // from class: com.tapjoy.FiveRocksIntegration.1.1.2
                                @Override // com.tapjoy.TJActionRequest
                                public final String getRequestId() {
                                    return str2;
                                }

                                @Override // com.tapjoy.TJActionRequest
                                public final String getToken() {
                                    return str4;
                                }

                                @Override // com.tapjoy.TJActionRequest
                                public final void completed() {
                                }

                                @Override // com.tapjoy.TJActionRequest
                                public final void cancelled() {
                                }
                            }, str3, i);
                        }
                    }
                };
            }
        };
        gb.a().p = gc.a(fqVar);
    }
}
