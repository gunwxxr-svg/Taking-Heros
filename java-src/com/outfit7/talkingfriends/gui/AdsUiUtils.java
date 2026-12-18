package com.outfit7.talkingfriends.gui;

import android.preference.PreferenceActivity;

/* JADX INFO: loaded from: classes4.dex */
public class AdsUiUtils extends AdsDebugUiUtils {
    public static void addProductionPreferences(PreferenceActivity preferenceActivity, String categoryKey) {
        addPreferenceEntry(preferenceActivity, categoryKey, AdsDebugUiUtils.PreferenceEntry.AD_TRACKING);
    }
}
