package com.safedk.android.analytics;

import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.events.StartTimeStatsEvent;
import com.safedk.android.analytics.events.ThreadStatsEvent;
import com.safedk.android.analytics.events.base.StatsEvent;
import com.safedk.android.analytics.events.base.StatsEventWithNetworkTechnology;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.g;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class StartTimeStats {
    private static final String a = "StartTimeStats";
    private static final StartTimeStats b = new StartTimeStats();
    private long k;
    private Set<StatsEvent> c = Collections.newSetFromMap(new ConcurrentHashMap());
    private Set<StatsEvent> d = Collections.newSetFromMap(new ConcurrentHashMap());
    private final Set<StatsEvent> e = Collections.newSetFromMap(new ConcurrentHashMap());
    private LaunchStatus launchStatus = LaunchStatus.NotLaunching;
    private long f = 0;
    private String g = null;
    private String h = null;
    private AtomicBoolean i = new AtomicBoolean(false);
    private AtomicBoolean j = new AtomicBoolean(false);

    public enum LaunchStatus {
        Application,
        LauncherActivity,
        ContentProvider,
        NotLaunching;

        private long a = 0;
        private long b = 0;
        private NetworkStateManager.NetworkTechnologyType c = NetworkStateManager.NetworkTechnologyType.Unknown;
        private boolean d = false;
        private boolean e = false;

        LaunchStatus() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.a = 0L;
            this.b = 0L;
            this.c = NetworkStateManager.NetworkTechnologyType.Unknown;
            this.d = false;
            this.e = false;
        }
    }

    private StartTimeStats() {
        this.k = -1L;
        this.k = Looper.getMainLooper().getThread().getId();
        Logger.d(a, "UI Thread ID " + this.k);
    }

    public static StartTimeStats getInstance() {
        return b;
    }

    public void startMeasure(String sdkPackageName, String methodSignature) {
        try {
            if (!this.i.get()) {
                long id = Thread.currentThread().getId();
                if (a() && StatsReporter.m) {
                    if (id != this.k || this.f != 0) {
                        Logger.d(a, "Skipping measurement in thread " + id);
                    } else {
                        this.g = methodSignature;
                        this.h = sdkPackageName;
                        this.f = System.currentTimeMillis();
                    }
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public void stopMeasure(String methodSignature) {
        try {
            if (!this.i.get() && this.g != null && methodSignature.equals(this.g)) {
                a(this.h, this.f, this.g);
                this.f = 0L;
                this.g = null;
                this.h = null;
            }
        } catch (Throwable th) {
            Logger.e(a, "caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private void a(String str, long j, String str2) {
        try {
            if (a() && StatsReporter.b()) {
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                Logger.d(a, "Call to " + str2 + " took " + jCurrentTimeMillis + " ms");
                if (this.launchStatus == LaunchStatus.Application) {
                    this.d.add(new StartTimeStatsEvent(str, jCurrentTimeMillis));
                } else {
                    this.c.add(new StartTimeStatsEvent(str, jCurrentTimeMillis));
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public void a(String str) {
        try {
            if (a() && StatsReporter.b()) {
                synchronized (this.e) {
                    this.e.add(new ThreadStatsEvent(str));
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    public void setLaunchingDelayed(final boolean launching, final LaunchStatus status, int delayMillis) {
        new Handler().postDelayed(new Runnable() { // from class: com.safedk.android.analytics.StartTimeStats.1
            @Override // java.lang.Runnable
            public void run() {
                StartTimeStats.this.setLaunching(launching, status);
            }
        }, delayMillis);
    }

    public synchronized void setLaunching(boolean launching, LaunchStatus status) {
        if (!this.i.get()) {
            Logger.d(a, status.name() + " during launch = " + launching);
            switch (status) {
                case Application:
                    b(launching);
                    break;
                case LauncherActivity:
                    c(launching);
                    break;
                case ContentProvider:
                    a(launching);
                    break;
            }
        }
    }

    private void a(boolean z) {
        try {
            if (!this.i.get()) {
                if (z && this.launchStatus == LaunchStatus.NotLaunching) {
                    this.launchStatus = LaunchStatus.ContentProvider;
                    LaunchStatus.ContentProvider.a = System.currentTimeMillis();
                    this.j.set(true);
                    return;
                }
                if (!z && this.j.get()) {
                    a(LaunchStatus.ContentProvider);
                    if (this.launchStatus == LaunchStatus.ContentProvider) {
                        this.launchStatus = LaunchStatus.NotLaunching;
                    }
                    Logger.d(a, "ContentProvider launch duration = " + LaunchStatus.ContentProvider.b);
                }
            }
        } catch (Throwable th) {
            Logger.e(a, "caught exception in onContentProviderLaunchEvent()", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private void b(boolean z) {
        try {
            if (z) {
                this.launchStatus = LaunchStatus.Application;
                LaunchStatus.Application.a = System.currentTimeMillis();
            } else {
                a(LaunchStatus.Application);
                this.launchStatus = LaunchStatus.NotLaunching;
                Logger.d(a, "Application launch duration = " + LaunchStatus.Application.b);
            }
        } catch (Throwable th) {
            Logger.e(a, "caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private void c(boolean z) {
        try {
            if (z) {
                this.launchStatus = LaunchStatus.LauncherActivity;
                LaunchStatus.LauncherActivity.a = System.currentTimeMillis();
            } else if (this.launchStatus == LaunchStatus.LauncherActivity) {
                a(LaunchStatus.LauncherActivity);
                this.launchStatus = LaunchStatus.NotLaunching;
                Logger.d(a, "Launcher loading duration = " + LaunchStatus.LauncherActivity.b);
                b();
            }
        } catch (Throwable th) {
            Logger.e(a, "caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private boolean a() {
        return this.launchStatus != LaunchStatus.NotLaunching;
    }

    private void b() {
        try {
            if (d()) {
                e();
                Logger.d(a, "Sending " + (this.d.size() + this.c.size()) + " launch/thread events");
                f();
                this.i.set(true);
            }
            c();
        } catch (Throwable th) {
            Logger.e(a, "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private void a(LaunchStatus launchStatus) {
        launchStatus.b = System.currentTimeMillis() - launchStatus.a;
        launchStatus.c = NetworkStateManager.a();
        launchStatus.d = NetworkStateManager.b();
        launchStatus.e = true;
    }

    private void c() {
        synchronized (this.e) {
            this.e.clear();
        }
        this.d.clear();
        this.c.clear();
        LaunchStatus.Application.a();
        LaunchStatus.LauncherActivity.a();
        LaunchStatus.ContentProvider.a();
        this.i.set(false);
        this.j.set(false);
    }

    private boolean d() {
        return LaunchStatus.Application.e && LaunchStatus.LauncherActivity.e;
    }

    private void e() {
        try {
            long j = LaunchStatus.Application.b + LaunchStatus.LauncherActivity.b + LaunchStatus.ContentProvider.b;
            Logger.d(a, "Added StartTimeEvent. Total launch duration = " + j);
            this.c.add(new StartTimeStatsEvent("application", j));
        } catch (Throwable th) {
            Logger.e(a, "Caught exception", th);
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    private void f() {
        long jB = g.b(System.currentTimeMillis());
        this.c.addAll(this.e);
        this.c.addAll(this.d);
        LaunchStatus launchStatus = LaunchStatus.LauncherActivity;
        LaunchStatus[] launchStatusArr = {LaunchStatus.Application, LaunchStatus.ContentProvider};
        int length = launchStatusArr.length;
        int i = 0;
        while (i < length) {
            LaunchStatus launchStatus2 = launchStatusArr[i];
            if (launchStatus.b >= launchStatus2.b) {
                launchStatus2 = launchStatus;
            }
            i++;
            launchStatus = launchStatus2;
        }
        for (StatsEvent statsEvent : this.c) {
            statsEvent.b(jB);
            ((StatsEventWithNetworkTechnology) statsEvent).a(launchStatus.c);
            ((StatsEventWithNetworkTechnology) statsEvent).a(launchStatus.d);
        }
        StatsCollector.b().a(this.c);
    }
}
