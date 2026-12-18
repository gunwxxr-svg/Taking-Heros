package com.outfit7.funnetworks.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public class ActivityLifecycleLogger implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "ActivityLifecycle";

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityCreated:%s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityDestroyed:%s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityPaused:%s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityResumed:%s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivitySaveInstanceState:%s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityStarted:%s", (Object) activity.getLocalClassName());
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (Logger.isDebugEnabled()) {
            Logger.debug(TAG, "onActivityStopped:%s", (Object) activity.getLocalClassName());
        }
    }
}
