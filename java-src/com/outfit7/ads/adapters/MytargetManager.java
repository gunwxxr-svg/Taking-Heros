package com.outfit7.ads.adapters;

import com.my.target.common.MyTargetPrivacy;
import com.outfit7.ads.interfaces.Adapter;
import com.outfit7.ads.utils.AgeGateInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class MytargetManager {
    public static void safedk_MyTargetPrivacy_setUserAgeRestricted_ba85d1674079338d4935721f89ba47ba(boolean p0) {
        Logger.d("myTarget|SafeDK: Call> Lcom/my/target/common/MyTargetPrivacy;->setUserAgeRestricted(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/common/MyTargetPrivacy;->setUserAgeRestricted(Z)V");
            MyTargetPrivacy.setUserAgeRestricted(p0);
            startTimeStats.stopMeasure("Lcom/my/target/common/MyTargetPrivacy;->setUserAgeRestricted(Z)V");
        }
    }

    public static void safedk_MyTargetPrivacy_setUserConsent_023a1eb57a38935b2ab8fe3df0ca2f71(boolean p0) {
        Logger.d("myTarget|SafeDK: Call> Lcom/my/target/common/MyTargetPrivacy;->setUserConsent(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/common/MyTargetPrivacy;->setUserConsent(Z)V");
            MyTargetPrivacy.setUserConsent(p0);
            startTimeStats.stopMeasure("Lcom/my/target/common/MyTargetPrivacy;->setUserConsent(Z)V");
        }
    }

    static synchronized void updateGDPR(Adapter adapter) {
        if (adapter.isIBAMode()) {
            AgeGateInfo ageGateInfo = adapter.getAgeGateInfo();
            if (ageGateInfo.isGdprCountry()) {
                safedk_MyTargetPrivacy_setUserConsent_023a1eb57a38935b2ab8fe3df0ca2f71(ageGateInfo.haveConsentForProvider(adapter.getNetworkName().toString()));
            }
            safedk_MyTargetPrivacy_setUserAgeRestricted_ba85d1674079338d4935721f89ba47ba(ageGateInfo.canPassAge());
        }
    }
}
