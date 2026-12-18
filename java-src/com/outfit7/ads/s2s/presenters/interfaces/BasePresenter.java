package com.outfit7.ads.s2s.presenters.interfaces;

import android.app.Activity;

/* JADX INFO: loaded from: classes4.dex */
public interface BasePresenter {
    void fail();

    boolean loadAd(Activity activity);

    boolean showAd(Activity activity);
}
