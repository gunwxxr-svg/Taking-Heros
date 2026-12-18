package com.outfit7.ads.utils.s2s;

import android.content.Context;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.preferences.AdsPreferenceUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class S2SDebugSettings {
    public boolean shouldAddHardcodedS2SProviders(Context context, boolean isDebugMode) {
        return isDebugMode && AdsPreferenceUtil.isAdsPreferenceChecked(context, AdsPreferenceUtil.KEY_HARDCODED_S2S_PROVIDERS);
    }

    public List<String> addHardcodedS2SProvider(List<String> gridProviders, O7AdType adType) {
        List<String> hardcodedProviders = new ArrayList<>();
        switch (adType) {
            case BANNER:
                hardcodedProviders.add(convertS2SToFullJson("s2s:smaato", "s2s:smaato", "setup.banner-smaato.27.html", "", "\"adSpace\":0,\"pub\":\"0\""));
                break;
            case INTERSTITIAL:
                hardcodedProviders.add(convertS2SToFullJson("s2s:superawesome", "s2s:superawesome", "setup.interstitial-superawesome.5.html", "", ""));
                hardcodedProviders.add(convertS2SToFullJson("s2s:smaato", "s2s:smaato", "setup.interstitial-smaato.27.html", "", "\"adSpace\":0,\"pub\":\"0\""));
                break;
            case REWARDED:
                hardcodedProviders.add(convertS2SToFullJson("s2s:smartstream_13plus", "s2s:smartstream_13plus", "setup.clip-smartstream_13plus.9.html", "", "\"DE\":\"prec0-0%3D4621\",\"CH\":\"prec0-0%3D4631\",\"AT\":\"prec0-0%3D4627\",\"category\":\"13plus\""));
                hardcodedProviders.add(convertS2SToFullJson("s2s:smaato", "s2s:smaato", "setup.clip-smaato.27.html", "", "\"adSpace\":0,\"pub\":\"0\""));
                break;
        }
        hardcodedProviders.add(convertS2SToFullJson("NoFill", "nofill", "nofill", "", ""));
        for (String hardcodedProvider : hardcodedProviders) {
            if (!gridProviders.contains(hardcodedProvider)) {
                gridProviders.add(hardcodedProvider);
            }
        }
        return gridProviders;
    }

    private String convertS2SToFullJson(String providerName, String oldProviderName, String templateName, String escapedSpecialParameters, String escapedParameters) {
        return "hardcoded-" + providerName + ":{\"d\":{\"iT\":\"s2s\", \"sP\":[" + escapedSpecialParameters + "], \"iD\":{\"pI\":\"" + oldProviderName + "\",\"tN\":\"" + templateName + "\"}}, \"p\":{" + escapedParameters + "}}";
    }
}
