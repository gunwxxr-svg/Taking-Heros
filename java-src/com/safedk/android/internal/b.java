package com.safedk.android.internal;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.SystemClock;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.Logger;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b implements Application.ActivityLifecycleCallbacks {
    private static final String a = "LifecycleManager";
    private static final long b = 500;
    private static b c = null;
    private Set<Activity> d = Collections.newSetFromMap(new ConcurrentHashMap());
    private long e = 0;
    private boolean f = true;
    private Set<a> g = Collections.newSetFromMap(new ConcurrentHashMap());

    private b() {
    }

    public static synchronized b getInstance() {
        if (c == null) {
            c = new b();
        }
        return c;
    }

    public synchronized Activity getForegroundActivity() {
        Activity activity;
        Throwable th;
        try {
            Logger.d(a, "Number of live activities " + this.d.size());
            if (this.d.size() > 0) {
                activity = (Activity) this.d.toArray()[0];
                try {
                    Logger.d(a, "Foreground activity is " + activity.toString());
                } catch (Throwable th2) {
                    th = th2;
                    new com.safedk.android.analytics.a.c().b(th);
                }
            } else {
                activity = null;
            }
        } catch (Throwable th3) {
            activity = null;
            th = th3;
        }
        return activity;
    }

    public boolean isInBackground() {
        return this.f;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Logger.d(a, "onActivityCreated " + activity.toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        try {
            Logger.d(a, "onActivityStarted " + activity.toString());
            this.d.add(activity);
            if (this.d.size() == 1) {
                b();
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityStarted failed", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        try {
            Logger.d(a, "onActivityResumed " + activity.toString());
            DetectTouchUtils.b();
            if (BrandSafetyUtils.c(activity.getClass())) {
                SafeDK.getInstance().a(activity);
            } else {
                SafeDK.getInstance().c(activity);
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityResumed failed", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        try {
            Logger.d(a, "onActivityPaused " + activity.toString());
            if (BrandSafetyUtils.c(activity.getClass())) {
                SafeDK.getInstance().b(activity);
            } else {
                SafeDK.getInstance().d(activity);
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityPaused failed", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
        try {
            Logger.d(a, "onActivityStopped " + activity.toString());
            this.d.remove(activity);
            if (this.d.size() == 0) {
                a();
            }
        } catch (Throwable th) {
            Logger.e(a, "onActivityStopped failed", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Logger.d(a, "onActivitySaveInstanceState " + activity.toString());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Logger.d(a, "onActivityDestroyed " + activity.toString());
        if (BrandSafetyUtils.c(activity.getClass())) {
            SafeDK.getInstance().b(activity.toString());
        }
    }

    private void a(boolean z) {
        this.f = z;
        this.e = z ? SystemClock.elapsedRealtime() : 0L;
    }

    private void a() {
        Logger.d(a, "Identified background");
        a(true);
        Iterator<a> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().y();
        }
    }

    private void b() {
        Logger.d(a, "Identified foreground");
        a(false);
        Iterator<a> it = this.g.iterator();
        while (it.hasNext()) {
            it.next().z();
        }
    }

    public synchronized void registerBackgroundForegroundListener(a listener) {
        try {
            if (!this.g.contains(listener)) {
                Logger.d(a, "Adding " + listener.getClass() + " to listen to BG FG events");
                this.g.add(listener);
                if (isInBackground()) {
                    listener.y();
                } else {
                    listener.z();
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "Failed to add listener to BG/FG events", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }
}
