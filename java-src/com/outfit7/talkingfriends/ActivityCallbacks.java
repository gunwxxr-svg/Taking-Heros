package com.outfit7.talkingfriends;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.outfit7.funnetworks.util.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCallbacks implements Application.ActivityLifecycleCallbacks {
    public static final String ON_ACTIVITY_CREATED = "onActivityCreated";
    public static final String ON_ACTIVITY_PAUSED = "onActivityPaused";
    public static final String ON_ACTIVITY_STARTED = "onActivityStarted";
    public static final String TAG = Logger.createTag(ActivityCallbacks.class);
    List<String> mCallbacksList = new ArrayList();

    private ActivityCallbacks() {
    }

    public static ActivityCallbacks create() {
        return new ActivityCallbacks();
    }

    public static void register(Activity activity, ActivityCallbacks callback) {
        Application application = activity.getApplication();
        if (callback != null) {
            application.registerActivityLifecycleCallbacks(callback);
        }
    }

    public static void unregister(Activity activity, ActivityCallbacks callback) {
        activity.getApplication().unregisterActivityLifecycleCallbacks(callback);
    }

    public boolean isNewActivityStarted() {
        return this.mCallbacksList.contains("onActivityCreated");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityCreated: %s", (Object) activity.getLocalClassName());
        }
        this.mCallbacksList.add("onActivityCreated");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityDestroyed: %s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityPaused: %s", (Object) activity.getLocalClassName());
        }
        this.mCallbacksList.add("onActivityPaused");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityResumed: %s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivitySaveInstanceState: %s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityStarted: %s", (Object) activity.getLocalClassName());
        }
        this.mCallbacksList.add("onActivityStarted");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityStopped: %s", (Object) activity.getLocalClassName());
        }
    }
}
