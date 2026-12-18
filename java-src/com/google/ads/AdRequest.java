package com.google.ads;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class AdRequest {
    public static final String LOGTAG = "Ads";
    public static final String TEST_EMULATOR = "B3EEABB8EE11C2BE770B684D95219ECB";
    public static final String VERSION = "0.0.0";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class ErrorCode {
        public static final ErrorCode INTERNAL_ERROR = null;
        public static final ErrorCode INVALID_REQUEST = null;
        public static final ErrorCode NETWORK_ERROR = null;
        public static final ErrorCode NO_FILL = null;
        private static final /* synthetic */ ErrorCode[] zzcl = null;
        private final String description;

        static {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/AdRequest$ErrorCode;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/AdRequest$ErrorCode;-><clinit>()V");
            safedk_AdRequest$ErrorCode_clinit_a2a2aa8ef3e7df162759d2c5ed105b75();
            startTimeStats.stopMeasure("Lcom/google/ads/AdRequest$ErrorCode;-><clinit>()V");
        }

        private ErrorCode(String str, int i, String str2) {
            super(str, i);
            this.description = str2;
        }

        static void safedk_AdRequest$ErrorCode_clinit_a2a2aa8ef3e7df162759d2c5ed105b75() {
            INVALID_REQUEST = new ErrorCode("INVALID_REQUEST", 0, "Invalid Ad request.");
            NO_FILL = new ErrorCode("NO_FILL", 1, "Ad request successful, but no ad returned due to lack of ad inventory.");
            NETWORK_ERROR = new ErrorCode("NETWORK_ERROR", 2, "A network error occurred.");
            INTERNAL_ERROR = new ErrorCode("INTERNAL_ERROR", 3, "There was an internal error.");
            zzcl = new ErrorCode[]{INVALID_REQUEST, NO_FILL, NETWORK_ERROR, INTERNAL_ERROR};
        }

        public static ErrorCode valueOf(String str) {
            return (ErrorCode) Enum.valueOf(ErrorCode.class, str);
        }

        public static ErrorCode[] values() {
            return (ErrorCode[]) zzcl.clone();
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.description;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class Gender {
        public static final Gender FEMALE = null;
        public static final Gender MALE = null;
        public static final Gender UNKNOWN = null;
        private static final /* synthetic */ Gender[] zzcm = null;

        static {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Execution> Lcom/google/ads/AdRequest$Gender;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.j, "Lcom/google/ads/AdRequest$Gender;-><clinit>()V");
            safedk_AdRequest$Gender_clinit_0e2caffc18d3f4a25dd164af676413ac();
            startTimeStats.stopMeasure("Lcom/google/ads/AdRequest$Gender;-><clinit>()V");
        }

        private Gender(String str, int i) {
            super(str, i);
        }

        static void safedk_AdRequest$Gender_clinit_0e2caffc18d3f4a25dd164af676413ac() {
            UNKNOWN = new Gender("UNKNOWN", 0);
            MALE = new Gender("MALE", 1);
            FEMALE = new Gender("FEMALE", 2);
            zzcm = new Gender[]{UNKNOWN, MALE, FEMALE};
        }

        public static Gender valueOf(String str) {
            return (Gender) Enum.valueOf(Gender.class, str);
        }

        public static Gender[] values() {
            return (Gender[]) zzcm.clone();
        }
    }

    private AdRequest() {
    }
}
