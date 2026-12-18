package com.integralads.avid.library.adcolony;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AvidContext {
    private static final AvidContext a = null;
    private String b;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/AvidContext;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/AvidContext;-><clinit>()V");
            safedk_AvidContext_clinit_1dc1adf9c3f962e664c40bb1ddfe594c();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/AvidContext;-><clinit>()V");
        }
    }

    static void safedk_AvidContext_clinit_1dc1adf9c3f962e664c40bb1ddfe594c() {
        a = new AvidContext();
    }

    public static AvidContext getInstance() {
        return a;
    }

    public void init(Context context) {
        if (this.b == null) {
            this.b = context.getApplicationContext().getPackageName();
        }
    }

    public String getBundleId() {
        return this.b;
    }

    public String getAvidVersion() {
        return BuildConfig.VERSION_NAME;
    }

    public String getAvidReleaseDate() {
        return BuildConfig.RELEASE_DATE;
    }

    public String getPartnerName() {
        return BuildConfig.SDK_NAME;
    }
}
