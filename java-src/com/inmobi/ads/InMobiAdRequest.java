package com.inmobi.ads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class InMobiAdRequest {
    private final Map<String, String> mExtras;
    private final int mHeightInDp;
    private final String mKeywords;
    private final MonetizationContext mMonetizationContext;
    private final long mPlacementId;
    private final int mWidthInDp;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class MonetizationContext {
        private static final /* synthetic */ MonetizationContext[] $VALUES = null;
        public static final MonetizationContext MONETIZATION_CONTEXT_ACTIVITY = null;
        public static final MonetizationContext MONETIZATION_CONTEXT_OTHER = null;
        private final String mValue;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/InMobiAdRequest$MonetizationContext;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiAdRequest$MonetizationContext;-><clinit>()V");
            safedk_InMobiAdRequest$MonetizationContext_clinit_6c9444ab7799ba98c837935e0ea551e4();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiAdRequest$MonetizationContext;-><clinit>()V");
        }

        public static MonetizationContext valueOf(String str) {
            return (MonetizationContext) Enum.valueOf(MonetizationContext.class, str);
        }

        public static MonetizationContext[] values() {
            return (MonetizationContext[]) $VALUES.clone();
        }

        static void safedk_InMobiAdRequest$MonetizationContext_clinit_6c9444ab7799ba98c837935e0ea551e4() {
            MONETIZATION_CONTEXT_ACTIVITY = new MonetizationContext("MONETIZATION_CONTEXT_ACTIVITY", 0, "activity");
            MONETIZATION_CONTEXT_OTHER = new MonetizationContext("MONETIZATION_CONTEXT_OTHER", 1, "others");
            $VALUES = new MonetizationContext[]{MONETIZATION_CONTEXT_ACTIVITY, MONETIZATION_CONTEXT_OTHER};
        }

        private MonetizationContext(String str, int i, String str2) {
            super(str, i);
            this.mValue = str2;
        }

        final String getValue() {
            return this.mValue;
        }

        static MonetizationContext fromValue(String str) {
            for (MonetizationContext monetizationContext : values()) {
                if (monetizationContext.getValue().equalsIgnoreCase(str)) {
                    return monetizationContext;
                }
            }
            return null;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.mValue;
        }
    }

    private InMobiAdRequest(long j, MonetizationContext monetizationContext, int i, int i2, String str, Map<String, String> map) {
        this.mPlacementId = j;
        this.mMonetizationContext = monetizationContext;
        this.mWidthInDp = i;
        this.mHeightInDp = i2;
        this.mKeywords = str;
        this.mExtras = map;
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class Builder {
        Map<String, String> mExtras;
        int mHeightInDp;
        String mKeywords;
        private MonetizationContext mMonetizationContext;
        private long mPlacementId;
        int mWidthInDp;

        public Builder(long j) {
            this.mPlacementId = j;
        }

        public Builder setMonetizationContext(MonetizationContext monetizationContext) {
            this.mMonetizationContext = monetizationContext;
            return this;
        }

        public Builder setSlotSize(int i, int i2) {
            this.mWidthInDp = i;
            this.mHeightInDp = i2;
            return this;
        }

        public Builder setKeywords(String str) {
            this.mKeywords = str;
            return this;
        }

        public Builder setExtras(Map<String, String> map) {
            this.mExtras = map;
            return this;
        }

        public InMobiAdRequest build() {
            return new InMobiAdRequest(this.mPlacementId, this.mMonetizationContext, this.mWidthInDp, this.mHeightInDp, this.mKeywords, this.mExtras);
        }
    }

    long getPlacementId() {
        return this.mPlacementId;
    }

    @NonNull
    MonetizationContext getMonetizationContext() {
        return this.mMonetizationContext;
    }

    int getWidth() {
        return this.mWidthInDp;
    }

    int getHeight() {
        return this.mHeightInDp;
    }

    @Nullable
    String getKeywords() {
        return this.mKeywords;
    }

    @Nullable
    Map<String, String> getExtras() {
        return this.mExtras;
    }
}
