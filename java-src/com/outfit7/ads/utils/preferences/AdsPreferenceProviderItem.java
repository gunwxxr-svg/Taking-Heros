package com.outfit7.ads.utils.preferences;

import com.outfit7.ads.models.AdProviderGridDetails;
import com.outfit7.ads.models.AdProviderGridPayload;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AdsPreferenceProviderItem {
    private int compareIndex;
    private boolean isS2S;
    public String providerName;
    private String providerPayload;
    private static Comparator<AdsPreferenceProviderItem> AdsPrefProviderItemNameComparator = new Comparator<AdsPreferenceProviderItem>() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceProviderItem.1
        @Override // java.util.Comparator
        public int compare(AdsPreferenceProviderItem lhs, AdsPreferenceProviderItem rhs) {
            return lhs.providerName.compareToIgnoreCase(rhs.providerName);
        }
    };
    private static Comparator<AdsPreferenceProviderItem> AdsPrefProviderItemComparator = new Comparator<AdsPreferenceProviderItem>() { // from class: com.outfit7.ads.utils.preferences.AdsPreferenceProviderItem.2
        @Override // java.util.Comparator
        public int compare(AdsPreferenceProviderItem lhs, AdsPreferenceProviderItem rhs) {
            return Integer.compare(lhs.compareIndex, rhs.compareIndex);
        }
    };

    AdsPreferenceProviderItem(String gridPayload) {
        this.providerName = "Grid defined";
        this.providerPayload = "Grid defined";
        AdProviderGridPayload payload = AdProviderGridPayload.getAdProviderGridPayload(gridPayload);
        if (payload != null) {
            this.providerPayload = payload.providerBackendId + ":" + payload.providerPayloadJson;
            this.isS2S = payload.details.integrationType == AdProviderGridDetails.IntegrationType.s2s;
            this.providerName = payload.providerBackendId;
        }
    }

    public String getProviderName() {
        return this.isS2S ? "(S2S) - " + this.providerName : this.providerName;
    }

    String getProviderPayload() {
        return this.providerPayload;
    }

    static void sortArray(List<AdsPreferenceProviderItem> array) {
        Collections.sort(array, AdsPrefProviderItemNameComparator);
        for (int i = 0; i < array.size(); i++) {
            array.get(i).compareIndex = i;
            if (array.get(i).isS2S) {
                array.get(i).compareIndex += 1000;
            }
            if (array.get(i).providerName.equals("Grid defined")) {
                array.get(i).compareIndex = -1000;
            }
        }
        Collections.sort(array, AdsPrefProviderItemComparator);
    }
}
