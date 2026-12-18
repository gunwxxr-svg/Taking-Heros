package com.integralads.avid.library.inmobi;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class AvidContext {
    private static final AvidContext instance = null;
    private String bundleId;

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/AvidContext;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/AvidContext;-><clinit>()V");
            safedk_AvidContext_clinit_37de896793628d0de77dcfb5d7ae67ef();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/AvidContext;-><clinit>()V");
        }
    }

    static void safedk_AvidContext_clinit_37de896793628d0de77dcfb5d7ae67ef() {
        instance = new AvidContext();
    }

    public static AvidContext getInstance() {
        return instance;
    }

    public void init(Context context) {
        if (this.bundleId == null) {
            this.bundleId = context.getApplicationContext().getPackageName();
        }
    }

    public String getBundleId() {
        return this.bundleId;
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
