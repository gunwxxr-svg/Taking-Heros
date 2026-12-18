package com.integralads.avid.library.adcolony.activity;

import android.app.Activity;
import android.os.Build;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.view.Window;
import com.integralads.avid.library.adcolony.weakreference.AvidActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AvidActivityStack {
    private static AvidActivityStack a;
    private final ArrayList<AvidActivity> b = new ArrayList<>();

    static {
        Logger.d("IntegralAdScience|SafeDK: Execution> Lcom/integralads/avid/library/adcolony/activity/AvidActivityStack;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/activity/AvidActivityStack;-><clinit>()V");
            safedk_AvidActivityStack_clinit_a4bc6cee0d5c4267f60b9d590b62e5c2();
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/activity/AvidActivityStack;-><clinit>()V");
        }
    }

    static void safedk_AvidActivityStack_clinit_a4bc6cee0d5c4267f60b9d590b62e5c2() {
        a = new AvidActivityStack();
    }

    public static AvidActivityStack getInstance() {
        return a;
    }

    public void addActivity(Activity activity) {
        if (a(activity) == null) {
            this.b.add(new AvidActivity(activity));
        }
    }

    public List<View> getRootViews() {
        ArrayList arrayList = new ArrayList();
        View view = null;
        Iterator<AvidActivity> it = this.b.iterator();
        while (it.hasNext()) {
            AvidActivity next = it.next();
            if (a(next)) {
                it.remove();
            } else {
                View viewB = b(next);
                if (viewB == null) {
                    viewB = view;
                }
                view = viewB;
            }
        }
        if (view != null) {
            arrayList.add(view);
        }
        return arrayList;
    }

    public void cleanup() {
        this.b.clear();
    }

    @VisibleForTesting
    AvidActivity a(Activity activity) {
        for (AvidActivity avidActivity : this.b) {
            if (avidActivity.contains(activity)) {
                return avidActivity;
            }
        }
        return null;
    }

    @VisibleForTesting
    List<AvidActivity> a() {
        return this.b;
    }

    @VisibleForTesting
    boolean a(AvidActivity avidActivity) {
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
    private View b(AvidActivity avidActivity) {
        Window window;
        Activity activity = avidActivity.get();
        if (activity == null || (window = activity.getWindow()) == null || !activity.hasWindowFocus()) {
            return null;
        }
        View decorView = window.getDecorView();
        if (decorView == null || !decorView.isShown()) {
            decorView = null;
        }
        return decorView;
    }

    @VisibleForTesting
    static void a(AvidActivityStack avidActivityStack) {
        a = avidActivityStack;
    }
}
