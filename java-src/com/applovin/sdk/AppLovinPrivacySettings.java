package com.applovin.sdk;

import android.content.Context;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.af;

/* JADX INFO: loaded from: classes4.dex */
public class AppLovinPrivacySettings {
    public static boolean hasUserConsent(Context context) {
        Boolean boolA = af.a(context);
        if (boolA != null) {
            return boolA.booleanValue();
        }
        return false;
    }

    public static boolean isAgeRestrictedUser(Context context) {
        Boolean boolB = af.b(context);
        if (boolB != null) {
            return boolB.booleanValue();
        }
        return false;
    }

    public static void setHasUserConsent(boolean z, Context context) {
        if (af.a(z, context)) {
            AppLovinSdkImpl.reinitializeAll();
        }
    }

    public static void setIsAgeRestrictedUser(boolean z, Context context) {
        if (af.b(z, context)) {
            AppLovinSdkImpl.reinitializeAll();
        }
    }
}
