package com.outfit7.funnetworks.util.agegate;

import android.content.Context;
import android.content.SharedPreferences;
import com.outfit7.funnetworks.Analytics;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.funnetworks.tracker.EventTrackerCommonEvents;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AgeGateUtil {
    public static final int AGE_SCREEN_AGE_ADULT = 13;
    public static final String FLURRY_SHARING_ENABLED_EVENT_ID = "SharingEnabled";
    public static final String FLURRY_SHARING_ENABLED_PARAM_ID = "enabled";
    public static final String PREF_AGE_SCREEN_OLD_ENOUGH_KEY = "ageScreenOldEnough";
    public static final String PREF_AGE_SCREEN_YEAR_OF_BIRTH = "ageScreenYearOfBirth";
    public static final String PREF_DEBUG_AGE_GATE_KEY = "debugAgeGate";
    public static AgeCheckDebug ageCheckDebug = AgeCheckDebug.SET_BY_GRID;
    private static EventTracker eventTracker;

    /* JADX INFO: loaded from: classes2.dex */
    public enum AgeCheckDebug {
        SET_BY_GRID,
        ONCE,
        NEVER
    }

    /* JADX INFO: loaded from: classes.dex */
    public enum AgeCheckResult {
        ASK_FOR_AGE,
        DONT_ASK_FOR_AGE,
        IS_OLD_ENOUGH,
        NOT_OLD_ENOUGH
    }

    public static void setEventTracker(EventTracker eventTracker2) {
        eventTracker = eventTracker2;
    }

    public static AgeCheckResult checkAge(Context context) {
        return checkAge(Util.getAppSharedPreferences(context), Util.getGridSharedPreferences(context));
    }

    public static AgeCheckResult checkAge(SharedPreferences appSharedPreferences, SharedPreferences gridSharedPreferences) {
        if (ageCheckDebug == AgeCheckDebug.NEVER) {
            return AgeCheckResult.DONT_ASK_FOR_AGE;
        }
        AgeCheckResult result = null;
        if (appSharedPreferences.contains(PREF_AGE_SCREEN_OLD_ENOUGH_KEY)) {
            if (appSharedPreferences.getBoolean(PREF_AGE_SCREEN_OLD_ENOUGH_KEY, false)) {
                result = AgeCheckResult.IS_OLD_ENOUGH;
            } else {
                result = AgeCheckResult.NOT_OLD_ENOUGH;
            }
        }
        if (result == null) {
            if (ageCheckDebug == AgeCheckDebug.ONCE) {
                AgeCheckResult result2 = AgeCheckResult.ASK_FOR_AGE;
                return result2;
            }
            AgeCheckResult result3 = AgeCheckResult.ASK_FOR_AGE;
            return result3;
        }
        return result;
    }

    public static void setUserOldEnough(Context context, int year) {
        Logger.debug("==077==", "yob = %s", (Object) Integer.valueOf(year));
        boolean oldEnough = isUserOldEnough(year);
        SharedPreferences sharedPreferences = Util.getAppSharedPreferences(context);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        if (!sharedPreferences.contains(PREF_AGE_SCREEN_OLD_ENOUGH_KEY)) {
            SharedPreferences gridPreferences = Util.getGridSharedPreferences(context);
            boolean log = gridPreferences.getBoolean(GridManager.JSON_AGE_SCREEN_RECORDING, false);
            if (log) {
                Object[] objArr = new Object[2];
                objArr[0] = "enabled";
                objArr[1] = oldEnough ? "yes" : "no";
                Analytics.logEvent(FLURRY_SHARING_ENABLED_EVENT_ID, objArr);
            }
            EventTracker eventTracker2 = eventTracker;
            String[] strArr = EventTrackerCommonEvents.eventSharingEnabled;
            String[] strArr2 = new String[2];
            strArr2[0] = "p1";
            strArr2[1] = oldEnough ? "yes" : "no";
            eventTracker2.logEvent(strArr, strArr2);
        }
        editor.putBoolean(PREF_AGE_SCREEN_OLD_ENOUGH_KEY, oldEnough);
        if (!oldEnough) {
            year = -1;
        }
        editor.putInt(PREF_AGE_SCREEN_YEAR_OF_BIRTH, year);
        editor.apply();
    }

    public static int getYearOfBirth(Context context) {
        SharedPreferences sharedPreferences = Util.getAppSharedPreferences(context);
        return sharedPreferences.getInt(PREF_AGE_SCREEN_YEAR_OF_BIRTH, -1);
    }

    private static boolean isUserOldEnough(int year) {
        return Calendar.getInstance().get(1) - year > 13;
    }
}
