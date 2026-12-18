package com.bee7.sdk.publisher.appoffer;

import com.bee7.sdk.common.NonObfuscatable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public interface AppOfferV2 extends AppOffer, NonObfuscatable {
    FlagType getFlag();

    IconEffectType getIconEffect();

    int getOrPriority();

    boolean isHidden();

    boolean isShowAdLabel();

    boolean isValid(long j);

    void setOrPriority(int i);

    boolean update(AppOffer.State state);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class FlagType {
        private static final /* synthetic */ FlagType[] $VALUES = null;
        public static final FlagType HOT = null;
        public static final FlagType NEW = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOfferV2$FlagType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOfferV2$FlagType;-><clinit>()V");
            safedk_AppOfferV2$FlagType_clinit_4774c01b4fd9e531a5a395c7457299ca();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOfferV2$FlagType;-><clinit>()V");
        }

        private FlagType(String str, int i) {
            super(str, i);
        }

        public static FlagType valueOf(String name) {
            return (FlagType) Enum.valueOf(FlagType.class, name);
        }

        public static FlagType[] values() {
            return (FlagType[]) $VALUES.clone();
        }

        static void safedk_AppOfferV2$FlagType_clinit_4774c01b4fd9e531a5a395c7457299ca() {
            NEW = new FlagType("NEW", 0);
            HOT = new FlagType("HOT", 1);
            $VALUES = new FlagType[]{NEW, HOT};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class IconEffectType {
        private static final /* synthetic */ IconEffectType[] $VALUES = null;
        public static final IconEffectType WOBBLE = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/appoffer/AppOfferV2$IconEffectType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/appoffer/AppOfferV2$IconEffectType;-><clinit>()V");
            safedk_AppOfferV2$IconEffectType_clinit_624abddd2dee2ae8d2a6f2ee6d42a258();
            startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/appoffer/AppOfferV2$IconEffectType;-><clinit>()V");
        }

        private IconEffectType(String str, int i) {
            super(str, i);
        }

        public static IconEffectType valueOf(String name) {
            return (IconEffectType) Enum.valueOf(IconEffectType.class, name);
        }

        public static IconEffectType[] values() {
            return (IconEffectType[]) $VALUES.clone();
        }

        static void safedk_AppOfferV2$IconEffectType_clinit_624abddd2dee2ae8d2a6f2ee6d42a258() {
            WOBBLE = new IconEffectType("WOBBLE", 0);
            $VALUES = new IconEffectType[]{WOBBLE};
        }
    }
}
