package com.soomla.traceback;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.soomla.traceback.i.s;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SoomlaTraceback {
    public static final String VERSION = "3.1.0";

    public abstract void addTags(List<String> list);

    public abstract void getGAIDWithFallbackAsync(Context context, UidReadyCallback uidReadyCallback);

    public abstract void getUserAdActions(UserAdActionsCallback userAdActionsCallback);

    public abstract void initialize(Activity activity, String str, String str2);

    public abstract void initialize(Activity activity, String str, String str2, boolean z);

    public abstract void initialize(Application application, String str, String str2);

    public abstract void initialize(Application application, String str, String str2, boolean z);

    public abstract void initializeWithAutoUserId(Activity activity, String str);

    public abstract void initializeWithAutoUserId(Activity activity, String str, boolean z);

    public abstract void initializeWithAutoUserId(Application application, String str);

    public abstract void initializeWithAutoUserId(Application application, String str, boolean z);

    public abstract void initializeWithoutGAIDCollection(Activity activity, String str, String str2);

    public abstract void initializeWithoutGAIDCollection(Activity activity, String str, String str2, boolean z);

    public abstract void initializeWithoutGAIDCollection(Application application, String str, String str2);

    public abstract void initializeWithoutGAIDCollection(Application application, String str, String str2, boolean z);

    public abstract void onCrossPromotionAdClicked(Object obj, Advertising.AdType adType, String str);

    public abstract void onCrossPromotionAdClosed(Object obj, Advertising.AdType adType, String str);

    public abstract void onCrossPromotionAdDisplayed(Object obj, Advertising.AdType adType, String str);

    public abstract void onInAppPurchaseCompleted(String str, double d, String str2);

    public abstract void overrideCountryCode(String str);

    public abstract void removeTags(List<String> list);

    public abstract void setAdListener(AdListener adListener);

    public abstract void setUserConsent(boolean z);

    public abstract void setUserId(String str);

    public abstract void shutdown();

    public static SoomlaTraceback getInstance() {
        return s.m1210();
    }
}
