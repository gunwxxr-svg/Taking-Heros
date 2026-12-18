package com.outfit7.ads.adproviders;

import android.app.Activity;
import com.outfit7.ads.adapters.BaseAdapter;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.utils.HandlerFactory;
import com.outfit7.ads.utils.O7AdInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

/* JADX INFO: loaded from: classes4.dex */
public class AdProvidersRegistry {
    private final Map<O7AdType, Map<String, BaseAdapter>> mAdProvidersRegistry = new HashMap();
    private O7AdInfo o7AdInfo = new O7AdInfo(HandlerFactory.createHandler(O7AdInfo.class));

    public AdProvidersRegistry() {
        this.mAdProvidersRegistry.put(O7AdType.INTERSTITIAL, new ConcurrentSkipListMap(String.CASE_INSENSITIVE_ORDER));
        this.mAdProvidersRegistry.put(O7AdType.REWARDED, new ConcurrentSkipListMap(String.CASE_INSENSITIVE_ORDER));
        this.mAdProvidersRegistry.put(O7AdType.BANNER, new ConcurrentSkipListMap(String.CASE_INSENSITIVE_ORDER));
        this.mAdProvidersRegistry.put(O7AdType.FLOATER, new ConcurrentSkipListMap(String.CASE_INSENSITIVE_ORDER));
        this.mAdProvidersRegistry.put(O7AdType.NATIVE_AD, new ConcurrentSkipListMap(String.CASE_INSENSITIVE_ORDER));
        this.mAdProvidersRegistry.put(O7AdType.GAME_AD_INLINE_BANNER, new ConcurrentSkipListMap(String.CASE_INSENSITIVE_ORDER));
    }

    public Map<String, BaseAdapter> getAdProvidersMap(O7AdType type) {
        return this.mAdProvidersRegistry.get(type);
    }

    public O7AdInfo getO7AdInfo() {
        return this.o7AdInfo;
    }

    public void onResume(Activity activity) {
        this.o7AdInfo.refreshO7AdsInfo(activity.getApplicationContext());
        for (Map<String, BaseAdapter> adaptersMap : this.mAdProvidersRegistry.values()) {
            for (BaseAdapter adapter : adaptersMap.values()) {
                if (adapter.isSetupDone()) {
                    adapter.onResume(activity);
                }
            }
        }
    }

    public void onPause(Activity activity) {
        for (Map<String, BaseAdapter> adaptersMap : this.mAdProvidersRegistry.values()) {
            for (BaseAdapter adapter : adaptersMap.values()) {
                if (adapter.isSetupDone()) {
                    adapter.onPause(activity);
                }
            }
        }
    }
}
