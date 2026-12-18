package com.integralads.avid.library.inmobi.activity;

import android.app.Activity;
import android.os.Build;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.view.Window;
import com.integralads.avid.library.inmobi.weakreference.AvidActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class AvidActivityStack {
    private static AvidActivityStack avidActivityStackInstance;
    private final ArrayList<AvidActivity> activities = new ArrayList<>();

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/inmobi/activity/AvidActivityStack;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/inmobi/activity/AvidActivityStack;-><clinit>()V");
            safedk_AvidActivityStack_clinit_9441da6a65d5e0d6f1b29dc097995e7b();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/inmobi/activity/AvidActivityStack;-><clinit>()V");
        }
    }

    static void safedk_AvidActivityStack_clinit_9441da6a65d5e0d6f1b29dc097995e7b() {
        avidActivityStackInstance = new AvidActivityStack();
    }

    public static AvidActivityStack getInstance() {
        return avidActivityStackInstance;
    }

    public void addActivity(Activity activity) {
        if (find(activity) == null) {
            this.activities.add(new AvidActivity(activity));
        }
    }

    public List<View> getRootViews() {
        ArrayList arrayList = new ArrayList();
        View view = null;
        Iterator<AvidActivity> it = this.activities.iterator();
        while (it.hasNext()) {
            AvidActivity next = it.next();
            if (isFinished(next)) {
                it.remove();
            } else {
                View rootView = getRootView(next);
                if (rootView == null) {
                    rootView = view;
                }
                view = rootView;
            }
        }
        if (view != null) {
            arrayList.add(view);
        }
        return arrayList;
    }

    public void cleanup() {
        this.activities.clear();
    }

    @VisibleForTesting
    AvidActivity find(Activity activity) {
        for (AvidActivity avidActivity : this.activities) {
            if (avidActivity.contains(activity)) {
                return avidActivity;
            }
        }
        return null;
    }

    @VisibleForTesting
    List<AvidActivity> getActivities() {
        return this.activities;
    }

    @VisibleForTesting
    boolean isFinished(AvidActivity avidActivity) {
        Activity activity = avidActivity.get();
        if (activity == null) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            return activity.isDestroyed();
        }
        return activity.isFinishing();
    }

    @VisibleForTesting
    private View getRootView(AvidActivity avidActivity) {
        Activity activity = avidActivity.get();
        if (activity == null) {
            return null;
        }
        Window window = activity.getWindow();
        if (window == null || !activity.hasWindowFocus()) {
            return null;
        }
        View decorView = window.getDecorView();
        if (decorView == null || !decorView.isShown()) {
            return null;
        }
        return decorView;
    }

    @VisibleForTesting
    static void setAvidActivityStackInstance(AvidActivityStack avidActivityStack) {
        avidActivityStackInstance = avidActivityStack;
    }
}
