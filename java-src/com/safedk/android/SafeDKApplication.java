package com.safedk.android;

import android.app.Application;
import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class SafeDKApplication extends Application {
    private static Context context;

    @Override // android.app.Application
    public void onCreate() {
        StartTimeStats.getInstance().setLaunching(true, StartTimeStats.LaunchStatus.Application);
        super.onCreate();
        Logger.d("SafeDKApplication", "onCreate");
        context = getApplicationContext();
        SafeDK.a(getApplicationContext());
        SafeDK.a((Application) this);
        StartTimeStats.getInstance().setLaunching(false, StartTimeStats.LaunchStatus.Application);
    }

    public static Context getAppContext() {
        return context;
    }
}
