package com.outfit7.talkingfriends.ad;

import com.outfit7.funnetworks.util.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UCB {
    public static List<AdProvider> reorderAdProvidersList(List<AdProvider> adProviderList, BaseAdManager.JSONResponse jsonResponse) {
        double uCa;
        double lCa;
        if (!jsonResponse.ad.UCB_personalizedWaterfallActive) {
            Logger.debug("==UCB==", "Personalized waterfall not active");
            return adProviderList;
        }
        List<AdProvider> orderedList = new ArrayList<>(adProviderList);
        for (AdProvider adProvider : orderedList) {
            AdProviderUCB ucbData = adProvider.getAdProviderUCB();
            if (jsonResponse.ad.u.averageConfidenceBoundResetFactor != 0.0f && ucbData.getNumberOfRequests() != 0) {
                double caImpressions = jsonResponse.ad.u.priorPowerCa + ((double) ucbData.getNumberOfImpressions());
                double caRequests = (jsonResponse.ad.u.priorPowerCa / jsonResponse.ad.u.priorCa) + ((double) ucbData.getNumberOfRequests());
                double caFill = caImpressions / caRequests;
                double caUcb = caFill + (((double) (jsonResponse.ad.u.averageConfidenceBoundResetFactor * jsonResponse.ad.u.z)) * Math.sqrt(((1.0d - caFill) * caFill) / caRequests));
                double caLcb = caFill - (((double) (jsonResponse.ad.u.averageConfidenceBoundResetFactor * jsonResponse.ad.u.z)) * Math.sqrt(((1.0d - caFill) * caFill) / caRequests));
                if (ucbData.getNumberOfRequests() == 1) {
                    uCa = caUcb;
                    lCa = caLcb;
                } else {
                    uCa = ucbData.getUpperCumulativeAverage() + ((caUcb - ucbData.getUpperCumulativeAverage()) / caRequests);
                    lCa = ucbData.getLowerCumulativeAverage() + ((caLcb - ucbData.getLowerCumulativeAverage()) / caRequests);
                }
                ucbData.setUpperCumulativeAverage(uCa);
                ucbData.setLowerCumulativeAverage(lCa);
                if (ucbData.getNumberOfRequests() > jsonResponse.ad.u.noResetIterations && (caFill > ucbData.getUpperCumulativeAverage() || caFill < ucbData.getLowerCumulativeAverage())) {
                    if (Logger.isDebugEnabled()) {
                        Logger.debug("==UCB==", "%s\t\tlca: %s\tfill: %s\tuca: %s", adProvider.getName(), Double.valueOf(ucbData.getLowerCumulativeAverage()), Double.valueOf(caFill), Double.valueOf(ucbData.getUpperCumulativeAverage()));
                    }
                    ucbData.resetStats(caUcb, caLcb);
                }
            }
            double sImpressions = ucbData.getPriorPower() + ((double) ucbData.getNumberOfImpressions());
            double sRequests = (ucbData.getPriorPower() / ucbData.getPrior()) + ((double) ucbData.getNumberOfRequests());
            double personalFillRate = sImpressions / sRequests;
            double fillRateVariance = personalFillRate * (1.0d - personalFillRate);
            double ucb = personalFillRate + (((double) jsonResponse.ad.u.z) * Math.sqrt(fillRateVariance / sRequests));
            double tRoot = Math.pow(ucb, 1.0d / ((double) jsonResponse.ad.u.root));
            double ucbScore = tRoot * ucbData.getUcbEcpm();
            ucbData.setUcbScore(ucbScore);
        }
        Collections.sort(orderedList, new Comparator<AdProvider>() { // from class: com.outfit7.talkingfriends.ad.UCB.1
            @Override // java.util.Comparator
            public int compare(AdProvider p1, AdProvider p2) {
                return p1.getAdProviderUCB().compareScoreTo(p2.getAdProviderUCB());
            }
        });
        Logger.debug("==UCB==", "Sorted Ad Providers list:");
        for (AdProvider adProvider2 : orderedList) {
            AdProviderUCB ucbData2 = adProvider2.getAdProviderUCB();
            String name = String.format("%1$25s", adProvider2.getName());
            Logger.debug("==UCB==", name + "\treq: " + ucbData2.getNumberOfRequests() + "   \timp: " + ucbData2.getNumberOfImpressions() + "   \tscr: " + String.format("%.5f", Double.valueOf(ucbData2.getUcbScore())));
        }
        Logger.debug("==UCB==", "-----------------------------------------------------------------------");
        return orderedList;
    }
}
