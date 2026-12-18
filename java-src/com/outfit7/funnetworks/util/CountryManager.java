package com.outfit7.funnetworks.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.ListPreference;
import android.preference.Preference;
import android.preference.PreferenceCategory;
import android.text.TextUtils;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.grid.GridManager;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class CountryManager {
    public static void countryChangeListener(ListPreference listPreference, final Context context, PreferenceCategory settingsPreference, final GridManager gridManager) {
        if (!isCountryCodeOverrideEnabled(context)) {
            settingsPreference.removePreference(listPreference);
            return;
        }
        setValueToCountriesList(context, listPreference);
        listPreference.setSummary(listPreference.getEntry());
        listPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.outfit7.funnetworks.util.CountryManager.1
            @Override // android.preference.Preference.OnPreferenceChangeListener
            public boolean onPreferenceChange(Preference preference, Object newValue) {
                preference.setSummary(CountryManager.getCountryNames(context)[Arrays.asList(CountryManager.getCountryCodes(context)).indexOf(newValue.toString())]);
                CountryManager.setCountryCode(context, newValue.toString());
                CountryManager.sendEvent(newValue.toString(), true, context);
                gridManager.gridCheck(true);
                return true;
            }
        });
    }

    public static boolean isCountryCodeOverrideEnabled(Context context) {
        SharedPreferences settings = context.getSharedPreferences("prefs", 0);
        return settings.getBoolean(GridManager.COUTRY_CODE_OVERRIDE, true);
    }

    private static void setValueToCountriesList(Context context, ListPreference listPreference) {
        try {
            if (!TextUtils.isEmpty(getCountryCode(context))) {
                listPreference.setValue(getCountryCode(context));
            } else if (!TextUtils.isEmpty(getBackendCountryCode(context))) {
                listPreference.setValue(getBackendCountryCode(context));
            }
        } catch (Exception e) {
        }
    }

    public static String getBackendCountryCode(Context context) {
        return context.getSharedPreferences("prefs", 0).getString(GridManager.USER_COUNTRY_CODE, null);
    }

    public static String getCountryCodeOverride(Context context) {
        return context.getSharedPreferences("prefs", 0).getString(GridManager.COUNTRY_CODE_USER_OVERRIDE, null);
    }

    public static String getCountryCode(Context context) {
        String country = context.getSharedPreferences("prefs", 0).getString(GridManager.COUNTRY_CODE_USER_OVERRIDE, null);
        if (TextUtils.isEmpty(country)) {
            if (TextUtils.isEmpty(getBackendCountryCode(context))) {
                return null;
            }
            return getBackendCountryCode(context);
        }
        return country;
    }

    public static void setCountryCode(Context context, String cc) {
        context.getSharedPreferences("prefs", 0).edit().putString(GridManager.COUNTRY_CODE_USER_OVERRIDE, cc).apply();
    }

    public static String[] getCountryCodes(Context context) {
        return context.getResources().getStringArray(R.array.county_codes);
    }

    public static String[] getCountryNames(Context context) {
        return context.getResources().getStringArray(R.array.countries);
    }

    public static void sendEvent(String p1, boolean forceActive, Context context) {
        BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder("settings", "country-select");
        bqEvent.setP1(p1);
        GridManager.getBigQueryTracker().addEvent(bqEvent.build(context), forceActive);
    }
}
