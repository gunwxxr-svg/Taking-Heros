package com.IQzone.postitial;

import android.content.Context;
import com.IQzone.postitial.launcher.AdLoadedListener;
import com.IQzone.postitial.launcher.OnAdImpressionListener;
import com.IQzone.postitial.launcher.OnAdRequestedListener;
import com.IQzone.postitial.launcher.OnAdRetrievedListener;
import com.IQzone.postitial.launcher.OnAdSuitableListener;
import com.IQzone.postitial.launcher.OnAdTimeoutListener;
import com.IQzone.postitial.launcher.OnAppDoneListener;

/* JADX INFO: loaded from: classes4.dex */
public class Postitial {
    public static Postitial initialize(Context ctx) {
        return new Postitial();
    }

    public void addOnAdLoadedListener(AdLoadedListener l) {
    }

    public void addOnAdImpressionListener(OnAdImpressionListener l) {
    }

    public void addOnAdRequestedListener(OnAdRequestedListener l) {
    }

    public void addOnAdRetrievedListener(OnAdRetrievedListener l) {
    }

    public void addOnAdSuitableListener(OnAdSuitableListener l) {
    }

    public void addOnAdTimeoutListener(OnAdTimeoutListener l) {
    }

    public void addOnAppDoneListener(OnAppDoneListener l) {
    }

    public void onResumed(Context ctx) {
    }

    public void onPaused(Context ctx) {
    }
}
