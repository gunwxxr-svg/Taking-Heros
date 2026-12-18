package com.outfit7.talkingtom;

import android.content.Context;
import android.support.multidex.MultiDex;
import com.outfit7.funnetworks.AppConfig;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class TalkingTomApplication extends TalkingFriendsApplication {
    public static boolean isTablet = false;

    @Override // android.support.multidex.MultiDexApplication, android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
        MultiDex.install(this);
    }

    @Override // com.outfit7.talkingfriends.TalkingFriendsApplication, android.app.Application
    public void onCreate() {
        Logger.d("SafeDK|SafeDK: App> Lcom/outfit7/talkingtom/TalkingTomApplication;->onCreate()V");
        DexBridge.appClassOnCreateBefore(this);
        safedk_TalkingTomApplication_onCreate_572d0c965de36b07b0b2acd80393dc79(this);
        StartTimeStats.getInstance().setLaunching(false, StartTimeStats.LaunchStatus.Application);
    }

    static {
        youtubeKeywords = "talking tom, talking tom cat, talking hippo, talking cat, cat, tom, tomcat, funny animation, funny cartoon, Outfit7, Outfit7TalkingTom";
    }

    public static void safedk_TalkingTomApplication_onCreate_572d0c965de36b07b0b2acd80393dc79(TalkingTomApplication p0) {
        super.onCreate();
        AppConfig.BUILD_TYPE = BuildConfig.BUILD_TYPE;
        AppConfig.BUILD_VENDOR = "google";
        AppConfig.DEVEL = false;
        AppConfig.RC = true;
        TalkingFriendsApplication.RC = true;
        flurryApiKey = AppVersion.FLURRY_API_KEY;
    }
}
