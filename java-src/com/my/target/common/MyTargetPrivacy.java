package com.my.target.common;

import android.support.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class MyTargetPrivacy {
    private static boolean userAgeRestricted;

    @Nullable
    private static Boolean userConsent;

    public static boolean isUserConsent() {
        return userConsent == null || userConsent.booleanValue();
    }

    public static boolean isConsentSpecified() {
        return userConsent != null;
    }

    public static void setUserConsent(boolean userConsent2) {
        userConsent = Boolean.valueOf(userConsent2);
    }

    public static boolean isUserAgeRestricted() {
        return userAgeRestricted;
    }

    public static void setUserAgeRestricted(boolean userAgeRestricted2) {
        userAgeRestricted = userAgeRestricted2;
    }
}
