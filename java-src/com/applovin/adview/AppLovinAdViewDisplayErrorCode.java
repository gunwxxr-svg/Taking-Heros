package com.applovin.adview;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class AppLovinAdViewDisplayErrorCode {
    public static final AppLovinAdViewDisplayErrorCode UNSPECIFIED = null;
    private static final /* synthetic */ AppLovinAdViewDisplayErrorCode[] a = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/adview/AppLovinAdViewDisplayErrorCode;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdViewDisplayErrorCode;-><clinit>()V");
        safedk_AppLovinAdViewDisplayErrorCode_clinit_a9f7f3f05ff72b43441e3e1b5ed31415();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdViewDisplayErrorCode;-><clinit>()V");
    }

    private AppLovinAdViewDisplayErrorCode(String str, int i) {
        super(str, i);
    }

    static void safedk_AppLovinAdViewDisplayErrorCode_clinit_a9f7f3f05ff72b43441e3e1b5ed31415() {
        UNSPECIFIED = new AppLovinAdViewDisplayErrorCode("UNSPECIFIED", 0);
        a = new AppLovinAdViewDisplayErrorCode[]{UNSPECIFIED};
    }

    public static AppLovinAdViewDisplayErrorCode valueOf(String str) {
        return (AppLovinAdViewDisplayErrorCode) Enum.valueOf(AppLovinAdViewDisplayErrorCode.class, str);
    }

    public static AppLovinAdViewDisplayErrorCode[] values() {
        return (AppLovinAdViewDisplayErrorCode[]) a.clone();
    }
}
