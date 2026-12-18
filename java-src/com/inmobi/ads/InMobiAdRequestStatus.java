package com.inmobi.ads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class InMobiAdRequestStatus {
    private static final String AD_ACTIVE_MESSAGE = "The Ad Request could not be submitted as the user is viewing another Ad.";
    private static final String AD_AVAILABILITY_CHANGED_MESSAGE = "An ad is no longer available. Please call load() to fetch a fresh ad.";
    private static final String AD_EARLY_REFRESH_MESSAGE = "The Ad Request cannot be done so frequently. Please wait for some time before loading another ad.";
    private static final String GDPR_COMPLIANCE_ENFORCED = "Network Request dropped as current request is not GDPR compliant.";
    private static final String INTERNAL_ERROR_MESSAGE = "The InMobi SDK encountered an internal error.";
    private static final String MISSING_REQUIRED_DEPENDENCIES_MESSAGE = "The SDK rejected the ad request as one or more required dependencies could not be found. Please ensure you have included the required dependencies.";
    private static final String NETWORK_UNREACHABLE_MESSAGE = "The Internet is unreachable. Please check your Internet connection.";
    private static final String NO_FILL_MESSAGE = "Ad request successful but no ad served.";
    private static final String REPETITIVE_LOAD_MESSAGE = "The SDK rejected the ad load request. Multiple load() call on the same object is not allowed if the previous ad request was successful.";
    private static final String REQUEST_INVALID_MESSAGE = "An invalid ad request was sent and was rejected by the Ad Network. Please validate the ad request and try again";
    private static final String REQUEST_PENDING_MESSAGE = "The SDK is pending response to a previous ad request. Please wait for the previous ad request to complete before requesting for another ad.";
    private static final String REQUEST_TIMED_OUT_MESSAGE = "The Ad Request timed out waiting for a response from the network. This can be caused due to a bad network connection. Please try again after a few minutes.";
    private static final String SERVER_ERROR_MESSAGE = "The Ad Server encountered an error when processing the ad request. This may be a transient issue. Please try again in a few minutes";
    private String mMessage;
    private StatusCode mStatusCode;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class StatusCode {
        private static final /* synthetic */ StatusCode[] $VALUES = null;
        public static final StatusCode AD_ACTIVE = null;
        public static final StatusCode AD_NO_LONGER_AVAILABLE = null;
        public static final StatusCode EARLY_REFRESH_REQUEST = null;
        public static final StatusCode GDPR_COMPLIANCE_ENFORCED = null;
        public static final StatusCode INTERNAL_ERROR = null;
        public static final StatusCode MISSING_REQUIRED_DEPENDENCIES = null;
        public static final StatusCode NETWORK_UNREACHABLE = null;
        public static final StatusCode NO_ERROR = null;
        public static final StatusCode NO_FILL = null;
        public static final StatusCode REPETITIVE_LOAD = null;
        public static final StatusCode REQUEST_INVALID = null;
        public static final StatusCode REQUEST_PENDING = null;
        public static final StatusCode REQUEST_TIMED_OUT = null;
        public static final StatusCode SERVER_ERROR = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;-><clinit>()V");
            safedk_InMobiAdRequestStatus$StatusCode_clinit_3de71215a70cd641b0286974afb3b679();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus$StatusCode;-><clinit>()V");
        }

        private StatusCode(String str, int i) {
            super(str, i);
        }

        public static StatusCode valueOf(String str) {
            return (StatusCode) Enum.valueOf(StatusCode.class, str);
        }

        public static StatusCode[] values() {
            return (StatusCode[]) $VALUES.clone();
        }

        static void safedk_InMobiAdRequestStatus$StatusCode_clinit_3de71215a70cd641b0286974afb3b679() {
            NO_ERROR = new StatusCode("NO_ERROR", 0);
            NETWORK_UNREACHABLE = new StatusCode("NETWORK_UNREACHABLE", 1);
            NO_FILL = new StatusCode("NO_FILL", 2);
            REQUEST_INVALID = new StatusCode("REQUEST_INVALID", 3);
            REQUEST_PENDING = new StatusCode("REQUEST_PENDING", 4);
            REQUEST_TIMED_OUT = new StatusCode("REQUEST_TIMED_OUT", 5);
            INTERNAL_ERROR = new StatusCode("INTERNAL_ERROR", 6);
            SERVER_ERROR = new StatusCode("SERVER_ERROR", 7);
            AD_ACTIVE = new StatusCode("AD_ACTIVE", 8);
            EARLY_REFRESH_REQUEST = new StatusCode("EARLY_REFRESH_REQUEST", 9);
            AD_NO_LONGER_AVAILABLE = new StatusCode("AD_NO_LONGER_AVAILABLE", 10);
            MISSING_REQUIRED_DEPENDENCIES = new StatusCode("MISSING_REQUIRED_DEPENDENCIES", 11);
            REPETITIVE_LOAD = new StatusCode("REPETITIVE_LOAD", 12);
            GDPR_COMPLIANCE_ENFORCED = new StatusCode("GDPR_COMPLIANCE_ENFORCED", 13);
            $VALUES = new StatusCode[]{NO_ERROR, NETWORK_UNREACHABLE, NO_FILL, REQUEST_INVALID, REQUEST_PENDING, REQUEST_TIMED_OUT, INTERNAL_ERROR, SERVER_ERROR, AD_ACTIVE, EARLY_REFRESH_REQUEST, AD_NO_LONGER_AVAILABLE, MISSING_REQUIRED_DEPENDENCIES, REPETITIVE_LOAD, GDPR_COMPLIANCE_ENFORCED};
        }
    }

    public InMobiAdRequestStatus(StatusCode statusCode) {
        this.mStatusCode = statusCode;
        setMessage();
    }

    public final InMobiAdRequestStatus setCustomMessage(String str) {
        if (str != null) {
            this.mMessage = str;
        }
        return this;
    }

    /* JADX INFO: renamed from: com.inmobi.ads.InMobiAdRequestStatus$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/InMobiAdRequestStatus$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequestStatus$1;-><clinit>()V");
                safedk_InMobiAdRequestStatus$1_clinit_22e89cfaa56ac37d1ce9f9248823b17c();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequestStatus$1;-><clinit>()V");
            }
        }

        static void safedk_InMobiAdRequestStatus$1_clinit_22e89cfaa56ac37d1ce9f9248823b17c() {
            a = new int[StatusCode.values().length];
            try {
                a[StatusCode.INTERNAL_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[StatusCode.NETWORK_UNREACHABLE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[StatusCode.REQUEST_INVALID.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[StatusCode.REQUEST_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[StatusCode.REQUEST_TIMED_OUT.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[StatusCode.SERVER_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[StatusCode.NO_FILL.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[StatusCode.AD_ACTIVE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[StatusCode.EARLY_REFRESH_REQUEST.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                a[StatusCode.AD_NO_LONGER_AVAILABLE.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                a[StatusCode.MISSING_REQUIRED_DEPENDENCIES.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                a[StatusCode.REPETITIVE_LOAD.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                a[StatusCode.GDPR_COMPLIANCE_ENFORCED.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
        }
    }

    private void setMessage() {
        switch (AnonymousClass1.a[this.mStatusCode.ordinal()]) {
            case 1:
                this.mMessage = INTERNAL_ERROR_MESSAGE;
                break;
            case 2:
                this.mMessage = NETWORK_UNREACHABLE_MESSAGE;
                break;
            case 3:
                this.mMessage = REQUEST_INVALID_MESSAGE;
                break;
            case 4:
                this.mMessage = REQUEST_PENDING_MESSAGE;
                break;
            case 5:
                this.mMessage = REQUEST_TIMED_OUT_MESSAGE;
                break;
            case 6:
                this.mMessage = SERVER_ERROR_MESSAGE;
                break;
            case 7:
                this.mMessage = NO_FILL_MESSAGE;
                break;
            case 8:
                this.mMessage = AD_ACTIVE_MESSAGE;
                break;
            case 9:
                this.mMessage = AD_EARLY_REFRESH_MESSAGE;
                break;
            case 10:
                this.mMessage = AD_AVAILABILITY_CHANGED_MESSAGE;
                break;
            case 11:
                this.mMessage = MISSING_REQUIRED_DEPENDENCIES_MESSAGE;
                break;
            case 12:
                this.mMessage = REPETITIVE_LOAD_MESSAGE;
                break;
            case 13:
                this.mMessage = GDPR_COMPLIANCE_ENFORCED;
                break;
        }
    }

    public final StatusCode getStatusCode() {
        return this.mStatusCode;
    }

    public final String getMessage() {
        return this.mMessage;
    }
}
