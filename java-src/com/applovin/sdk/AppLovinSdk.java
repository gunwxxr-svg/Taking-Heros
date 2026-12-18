package com.applovin.sdk;

import android.content.Context;
import android.util.Log;
import com.applovin.impl.sdk.AppLovinInternalSdkSettings;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.nativeAds.AppLovinNativeAdService;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AppLovinSdk {
    public static final String URI_HOST = "com.applovin.sdk";
    public static final String URI_SCHEME = "applovin";
    public static final String VERSION = "8.1.2";
    public static final int VERSION_CODE = 812;
    protected static AppLovinSdkImpl[] sdkInstances;
    protected static final Object sdkInstancesLock = null;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/sdk/AppLovinSdk;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.g, "Lcom/applovin/sdk/AppLovinSdk;-><clinit>()V");
            safedk_AppLovinSdk_clinit_e939ed4a160920be5c50c761a50055dc();
            startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinSdk;-><clinit>()V");
        }
    }

    public static AppLovinSdk getInstance(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        return getInstance(AppLovinSdkUtils.retrieveSdkKey(context), new AppLovinInternalSdkSettings(context), context);
    }

    public static AppLovinSdk getInstance(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        return getInstance(AppLovinSdkUtils.retrieveSdkKey(context), appLovinSdkSettings, context);
    }

    public static AppLovinSdk getInstance(String str, AppLovinSdkSettings appLovinSdkSettings, Context context) {
        AppLovinSdkImpl appLovinSdkImpl;
        if (appLovinSdkSettings == null) {
            throw new IllegalArgumentException("No userSettings specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        synchronized (sdkInstancesLock) {
            if (sdkInstances.length == 1 && sdkInstances[0].getSdkKey().equals(str)) {
                appLovinSdkImpl = sdkInstances[0];
            } else {
                AppLovinSdkImpl[] appLovinSdkImplArr = sdkInstances;
                int length = appLovinSdkImplArr.length;
                for (int i = 0; i < length; i++) {
                    appLovinSdkImpl = appLovinSdkImplArr[i];
                    if (!appLovinSdkImpl.getSdkKey().equals(str)) {
                    }
                }
                try {
                    appLovinSdkImpl = new AppLovinSdkImpl();
                    appLovinSdkImpl.initialize(str, appLovinSdkSettings, context);
                    appLovinSdkImpl.setInitializedInMainActivity(appLovinSdkImpl.checkCorrectInitialization(context));
                    AppLovinSdkImpl[] appLovinSdkImplArr2 = new AppLovinSdkImpl[sdkInstances.length + 1];
                    System.arraycopy(sdkInstances, 0, appLovinSdkImplArr2, 0, sdkInstances.length);
                    appLovinSdkImplArr2[sdkInstances.length] = appLovinSdkImpl;
                    sdkInstances = appLovinSdkImplArr2;
                } catch (Throwable th) {
                    Log.e(AppLovinLogger.SDK_TAG, "Failed to build AppLovin SDK. Try cleaning application data and starting the application again.", th);
                    throw new RuntimeException("Unable to build AppLovin SDK");
                }
            }
        }
        return appLovinSdkImpl;
    }

    public static void initializeSdk(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        AppLovinSdk appLovinSdk = getInstance(context);
        if (appLovinSdk != null) {
            appLovinSdk.initializeSdk();
        } else {
            Log.e(AppLovinLogger.SDK_TAG, "Unable to initialize AppLovin SDK: SDK object not created");
        }
    }

    static void safedk_AppLovinSdk_clinit_e939ed4a160920be5c50c761a50055dc() {
        sdkInstances = new AppLovinSdkImpl[0];
        sdkInstancesLock = new Object();
    }

    public abstract AppLovinAdService getAdService();

    public abstract Context getApplicationContext();

    public abstract AppLovinEventService getEventService();

    public abstract AppLovinLogger getLogger();

    public abstract String getMediationProvider();

    public abstract AppLovinMediationService getMediationService();

    public abstract AppLovinNativeAdService getNativeAdService();

    public abstract AppLovinPostbackService getPostbackService();

    public abstract String getSdkKey();

    public abstract AppLovinSdkSettings getSettings();

    public abstract String getUserIdentifier();

    public abstract boolean hasCriticalErrors();

    public abstract void initialize(String str, AppLovinSdkSettings appLovinSdkSettings, Context context);

    public abstract void initializeSdk();

    public abstract boolean isEnabled();

    public abstract void setMediationProvider(String str);

    public abstract void setPluginVersion(String str);

    public abstract void setUserIdentifier(String str);
}
