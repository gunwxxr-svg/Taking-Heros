package com.inmobi.ads;

import com.inmobi.commons.core.network.NetworkError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: AdNetworkResponse.java */
/* JADX INFO: loaded from: classes2.dex */
final class f {
    com.inmobi.commons.core.network.d a;
    InMobiAdRequestStatus b;
    e c;

    public f(e eVar, com.inmobi.commons.core.network.d dVar) {
        this.c = eVar;
        this.a = dVar;
        if (this.a.b != null) {
            switch (AnonymousClass1.a[this.a.b.a.ordinal()]) {
                case 1:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
                    break;
                case 2:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
                    if (this.a.b.b != null) {
                        this.b.setCustomMessage(this.a.b.b);
                    }
                    break;
                case 3:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
                    break;
                case 9:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
                    break;
                default:
                    this.b = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.inmobi.ads.f$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdNetworkResponse.java */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/f$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/f$1;-><clinit>()V");
                safedk_f$1_clinit_90afd5f42f8a5b35e5ada7c0fe3a420c();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/f$1;-><clinit>()V");
            }
        }

        static void safedk_f$1_clinit_90afd5f42f8a5b35e5ada7c0fe3a420c() {
            a = new int[NetworkError.ErrorCode.values().length];
            try {
                a[NetworkError.ErrorCode.NETWORK_UNAVAILABLE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[NetworkError.ErrorCode.BAD_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[NetworkError.ErrorCode.HTTP_GATEWAY_TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[NetworkError.ErrorCode.HTTP_INTERNAL_SERVER_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[NetworkError.ErrorCode.HTTP_NOT_IMPLEMENTED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[NetworkError.ErrorCode.HTTP_BAD_GATEWAY.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[NetworkError.ErrorCode.HTTP_SERVER_NOT_AVAILABLE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[NetworkError.ErrorCode.HTTP_VERSION_NOT_SUPPORTED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[NetworkError.ErrorCode.GDPR_COMPLIANCE_ENFORCED.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
        }
    }
}
