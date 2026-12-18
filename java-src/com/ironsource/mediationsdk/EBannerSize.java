package com.ironsource.mediationsdk;

import com.my.target.ah;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class EBannerSize {
    private static final /* synthetic */ EBannerSize[] $VALUES = null;
    public static final EBannerSize BANNER = null;
    public static final EBannerSize LARGE = null;
    public static final EBannerSize RECTANGLE = null;
    public static final EBannerSize SMART = null;

    @Deprecated
    public static final EBannerSize TABLET = null;
    private String mValue;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/mediationsdk/EBannerSize;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/EBannerSize;-><clinit>()V");
        safedk_EBannerSize_clinit_e0be1aee46ff93fa1a518cd80fed26ac();
        startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/EBannerSize;-><clinit>()V");
    }

    public static EBannerSize valueOf(String name) {
        return (EBannerSize) Enum.valueOf(EBannerSize.class, name);
    }

    public static EBannerSize[] values() {
        return (EBannerSize[]) $VALUES.clone();
    }

    static void safedk_EBannerSize_clinit_e0be1aee46ff93fa1a518cd80fed26ac() {
        BANNER = new EBannerSize("BANNER", 0, ah.a.cH);
        LARGE = new EBannerSize("LARGE", 1, "large");
        RECTANGLE = new EBannerSize("RECTANGLE", 2, "rectangle");
        TABLET = new EBannerSize("TABLET", 3, "tablet");
        SMART = new EBannerSize("SMART", 4, "smart");
        $VALUES = new EBannerSize[]{BANNER, LARGE, RECTANGLE, TABLET, SMART};
    }

    private EBannerSize(String str, int i, String value) {
        super(str, i);
        this.mValue = value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mValue;
    }

    public int getValue() {
        return ordinal() + 1;
    }
}
