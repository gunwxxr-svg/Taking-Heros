package com.outfit7.ads.utils.preferences;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AdsPreferenceProviderArray {
    private List<AdsPreferenceProviderItem> mItems = new ArrayList();

    public void add(AdsPreferenceProviderItem item) {
        this.mItems.add(item);
    }

    public void sort() {
        AdsPreferenceProviderItem.sortArray(this.mItems);
    }

    public String[] getNames() {
        String[] result = new String[this.mItems.size()];
        for (int i = 0; i < this.mItems.size(); i++) {
            result[i] = this.mItems.get(i).getProviderName();
        }
        return result;
    }

    public String[] getPayloads() {
        String[] result = new String[this.mItems.size()];
        for (int i = 0; i < this.mItems.size(); i++) {
            result[i] = this.mItems.get(i).getProviderPayload();
        }
        return result;
    }

    public AdsPreferenceProviderItem getItemByName(String name) {
        for (AdsPreferenceProviderItem item : this.mItems) {
            if (item.providerName.equals(name)) {
                return item;
            }
        }
        return null;
    }
}
