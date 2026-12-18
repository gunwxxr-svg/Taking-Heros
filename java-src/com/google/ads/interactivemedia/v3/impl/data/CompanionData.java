package com.google.ads.interactivemedia.v3.impl.data;

import com.google.obf.is;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
@is(a = f.class)
public abstract class CompanionData {
    private String companionId;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES = null;
        public static final a Html = null;
        public static final a IFrame = null;
        public static final a Static = null;

        static {
            Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;-><clinit>()V");
            safedk_CompanionData$a_clinit_17fdc2f8f949fa51de4ddd50254ba8bf();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/CompanionData$a;-><clinit>()V");
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_CompanionData$a_clinit_17fdc2f8f949fa51de4ddd50254ba8bf() {
            Html = new a("Html", 0);
            Static = new a("Static", 1);
            IFrame = new a("IFrame", 2);
            $VALUES = new a[]{Html, Static, IFrame};
        }
    }

    public abstract String clickThroughUrl();

    public abstract String size();

    public abstract String src();

    public abstract a type();

    public static CompanionData create(String str, String str2, String str3, String str4, a aVar) {
        CompanionData companionDataCreate = create(str2, str3, str4, aVar);
        companionDataCreate.companionId = str;
        return companionDataCreate;
    }

    private static CompanionData create(String str, String str2, String str3, a aVar) {
        return new f(str, str2, str3, aVar);
    }

    public String companionId() {
        return this.companionId;
    }

    public String toString() {
        String strCompanionId = companionId();
        String size = size();
        String strSrc = src();
        String strClickThroughUrl = clickThroughUrl();
        String strValueOf = String.valueOf(type());
        return new StringBuilder(String.valueOf(strCompanionId).length() + 66 + String.valueOf(size).length() + String.valueOf(strSrc).length() + String.valueOf(strClickThroughUrl).length() + String.valueOf(strValueOf).length()).append("CompanionData [companionId=").append(strCompanionId).append(", size=").append(size).append(", src=").append(strSrc).append(", clickThroughUrl=").append(strClickThroughUrl).append(", type=").append(strValueOf).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }
}
