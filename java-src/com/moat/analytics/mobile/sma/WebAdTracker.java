package com.moat.analytics.mobile.sma;

import android.app.Activity;
import android.support.annotation.UiThread;

/* JADX INFO: loaded from: classes.dex */
@UiThread
public interface WebAdTracker {
    @Deprecated
    void setActivity(Activity activity);

    void startTracking();

    void stopTracking();
}
