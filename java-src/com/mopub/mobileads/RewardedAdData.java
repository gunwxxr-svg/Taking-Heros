package com.mopub.mobileads;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Pair;
import com.mopub.common.MoPubReward;
import com.mopub.common.Preconditions;
import com.mopub.common.VisibleForTesting;
import com.mopub.common.logging.MoPubLog;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class RewardedAdData {

    @Nullable
    private String mCurrentlyShowingAdUnitId;

    @Nullable
    private String mCustomerId;

    @NonNull
    private final Map<String, CustomEventRewardedAd> mAdUnitToCustomEventMap = new TreeMap();

    @NonNull
    private final Map<String, MoPubReward> mAdUnitToRewardMap = new TreeMap();

    @NonNull
    private final Map<String, Set<MoPubReward>> mAdUnitToAvailableRewardsMap = new TreeMap();

    @NonNull
    private final Map<String, String> mAdUnitToServerCompletionUrlMap = new TreeMap();

    @NonNull
    private final Map<Class<? extends CustomEventRewardedAd>, MoPubReward> mCustomEventToRewardMap = new HashMap();

    @NonNull
    private final Map<TwoPartKey, Set<String>> mCustomEventToMoPubIdMap = new HashMap();

    RewardedAdData() {
    }

    @Nullable
    CustomEventRewardedAd getCustomEvent(@NonNull String moPubId) {
        return this.mAdUnitToCustomEventMap.get(moPubId);
    }

    @Nullable
    MoPubReward getMoPubReward(@Nullable String moPubId) {
        return this.mAdUnitToRewardMap.get(moPubId);
    }

    void addAvailableReward(@NonNull String moPubId, @Nullable String currencyName, @Nullable String currencyAmount) {
        Preconditions.checkNotNull(moPubId);
        if (currencyName != null && currencyAmount != null) {
            try {
                int intCurrencyAmount = Integer.parseInt(currencyAmount);
                if (intCurrencyAmount >= 0) {
                    if (this.mAdUnitToAvailableRewardsMap.containsKey(moPubId)) {
                        this.mAdUnitToAvailableRewardsMap.get(moPubId).add(MoPubReward.success(currencyName, intCurrencyAmount));
                        return;
                    }
                    HashSet<MoPubReward> availableRewards = new HashSet<>();
                    availableRewards.add(MoPubReward.success(currencyName, intCurrencyAmount));
                    this.mAdUnitToAvailableRewardsMap.put(moPubId, availableRewards);
                    return;
                }
                MoPubLog.e(String.format(Locale.US, "Currency amount cannot be negative: %s", currencyAmount));
                return;
            } catch (NumberFormatException e) {
                MoPubLog.e(String.format(Locale.US, "Currency amount must be an integer: %s", currencyAmount));
                return;
            }
        }
        MoPubLog.e(String.format(Locale.US, "Currency name and amount cannot be null: name = %s, amount = %s", currencyName, currencyAmount));
    }

    @NonNull
    Set<MoPubReward> getAvailableRewards(@NonNull String moPubId) {
        Preconditions.checkNotNull(moPubId);
        Set<MoPubReward> availableRewards = this.mAdUnitToAvailableRewardsMap.get(moPubId);
        return availableRewards == null ? Collections.emptySet() : availableRewards;
    }

    void selectReward(@NonNull String moPubId, @NonNull MoPubReward selectedReward) {
        Preconditions.checkNotNull(moPubId);
        Preconditions.checkNotNull(selectedReward);
        Set<MoPubReward> availableRewards = this.mAdUnitToAvailableRewardsMap.get(moPubId);
        if (availableRewards != null && !availableRewards.isEmpty()) {
            if (availableRewards.contains(selectedReward)) {
                updateAdUnitRewardMapping(moPubId, selectedReward.getLabel(), Integer.toString(selectedReward.getAmount()));
                return;
            } else {
                MoPubLog.e(String.format(Locale.US, "Selected reward is invalid for AdUnit %s.", moPubId));
                return;
            }
        }
        MoPubLog.e(String.format(Locale.US, "AdUnit %s does not have any rewards.", moPubId));
    }

    void resetAvailableRewards(@NonNull String moPubId) {
        Preconditions.checkNotNull(moPubId);
        Set<MoPubReward> availableRewards = this.mAdUnitToAvailableRewardsMap.get(moPubId);
        if (availableRewards != null && !availableRewards.isEmpty()) {
            availableRewards.clear();
        }
    }

    @Nullable
    String getServerCompletionUrl(@Nullable String moPubId) {
        if (TextUtils.isEmpty(moPubId)) {
            return null;
        }
        return this.mAdUnitToServerCompletionUrlMap.get(moPubId);
    }

    @Nullable
    MoPubReward getLastShownMoPubReward(@NonNull Class<? extends CustomEventRewardedAd> customEventClass) {
        return this.mCustomEventToRewardMap.get(customEventClass);
    }

    @NonNull
    Set<String> getMoPubIdsForAdNetwork(@NonNull Class<? extends CustomEventRewardedAd> customEventClass, @Nullable String adNetworkId) {
        Set<String> setEmptySet;
        if (adNetworkId == null) {
            Set<String> allIds = new HashSet<>();
            for (Map.Entry<TwoPartKey, Set<String>> entry : this.mCustomEventToMoPubIdMap.entrySet()) {
                Class<?> clazz = entry.getKey().customEventClass;
                if (customEventClass == clazz) {
                    allIds.addAll(entry.getValue());
                }
            }
            return allIds;
        }
        TwoPartKey key = new TwoPartKey(customEventClass, adNetworkId);
        if (this.mCustomEventToMoPubIdMap.containsKey(key)) {
            setEmptySet = this.mCustomEventToMoPubIdMap.get(key);
        } else {
            setEmptySet = Collections.emptySet();
        }
        return setEmptySet;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void updateAdUnitCustomEventMapping(@NonNull String moPubId, @NonNull CustomEventRewardedAd customEvent, @NonNull String adNetworkId) {
        this.mAdUnitToCustomEventMap.put(moPubId, customEvent);
        associateCustomEventWithMoPubId(customEvent.getClass(), adNetworkId, moPubId);
    }

    void updateAdUnitRewardMapping(@NonNull String moPubId, @Nullable String currencyName, @Nullable String currencyAmount) {
        Preconditions.checkNotNull(moPubId);
        if (currencyName == null || currencyAmount == null) {
            this.mAdUnitToRewardMap.remove(moPubId);
            return;
        }
        try {
            int intCurrencyAmount = Integer.parseInt(currencyAmount);
            if (intCurrencyAmount >= 0) {
                this.mAdUnitToRewardMap.put(moPubId, MoPubReward.success(currencyName, intCurrencyAmount));
            } else {
                MoPubLog.e(String.format(Locale.US, "Currency amount cannot be negative: %s", currencyAmount));
            }
        } catch (NumberFormatException e) {
            MoPubLog.e(String.format(Locale.US, "Currency amount must be an integer: %s", currencyAmount));
        }
    }

    void updateAdUnitToServerCompletionUrlMapping(@NonNull String moPubId, @Nullable String serverCompletionUrl) {
        Preconditions.checkNotNull(moPubId);
        this.mAdUnitToServerCompletionUrlMap.put(moPubId, serverCompletionUrl);
    }

    void updateCustomEventLastShownRewardMapping(@NonNull Class<? extends CustomEventRewardedAd> customEventClass, @Nullable MoPubReward moPubReward) {
        Preconditions.checkNotNull(customEventClass);
        this.mCustomEventToRewardMap.put(customEventClass, moPubReward);
    }

    void associateCustomEventWithMoPubId(@NonNull Class<? extends CustomEventRewardedAd> customEventClass, @NonNull String adNetworkId, @NonNull String moPubId) {
        TwoPartKey newCustomEventMapping = new TwoPartKey(customEventClass, adNetworkId);
        Iterator<Map.Entry<TwoPartKey, Set<String>>> entryIterator = this.mCustomEventToMoPubIdMap.entrySet().iterator();
        while (entryIterator.hasNext()) {
            Map.Entry<TwoPartKey, Set<String>> entry = entryIterator.next();
            if (!entry.getKey().equals(newCustomEventMapping) && entry.getValue().contains(moPubId)) {
                entry.getValue().remove(moPubId);
                if (!entry.getValue().isEmpty()) {
                    break;
                }
                entryIterator.remove();
                break;
            }
        }
        Set<String> moPubIds = this.mCustomEventToMoPubIdMap.get(newCustomEventMapping);
        if (moPubIds == null) {
            moPubIds = new HashSet<>();
            this.mCustomEventToMoPubIdMap.put(newCustomEventMapping, moPubIds);
        }
        moPubIds.add(moPubId);
    }

    void setCurrentlyShowingAdUnitId(@Nullable String currentAdUnitId) {
        this.mCurrentlyShowingAdUnitId = currentAdUnitId;
    }

    @Nullable
    String getCurrentlyShowingAdUnitId() {
        return this.mCurrentlyShowingAdUnitId;
    }

    void setCustomerId(@Nullable String customerId) {
        this.mCustomerId = customerId;
    }

    @Nullable
    String getCustomerId() {
        return this.mCustomerId;
    }

    @VisibleForTesting
    @Deprecated
    void clear() {
        this.mAdUnitToCustomEventMap.clear();
        this.mAdUnitToRewardMap.clear();
        this.mAdUnitToAvailableRewardsMap.clear();
        this.mAdUnitToServerCompletionUrlMap.clear();
        this.mCustomEventToRewardMap.clear();
        this.mCustomEventToMoPubIdMap.clear();
        this.mCurrentlyShowingAdUnitId = null;
        this.mCustomerId = null;
    }

    @VisibleForTesting
    @Deprecated
    boolean existsInAvailableRewards(@NonNull String moPubId, @NonNull String currencyName, int currencyAmount) {
        Preconditions.checkNotNull(moPubId);
        Preconditions.checkNotNull(currencyName);
        for (MoPubReward reward : getAvailableRewards(moPubId)) {
            if (reward.getLabel().equals(currencyName) && reward.getAmount() == currencyAmount) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class TwoPartKey extends Pair<Class<? extends CustomEventRewardedAd>, String> {

        @NonNull
        final String adNetworkId;

        @NonNull
        final Class<? extends CustomEventRewardedAd> customEventClass;

        public TwoPartKey(@NonNull Class<? extends CustomEventRewardedAd> customEventClass, @NonNull String adNetworkId) {
            super(customEventClass, adNetworkId);
            this.customEventClass = customEventClass;
            this.adNetworkId = adNetworkId;
        }
    }
}
