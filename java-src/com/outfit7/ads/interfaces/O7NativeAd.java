package com.outfit7.ads.interfaces;

import android.app.Activity;
import android.support.annotation.UiThread;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface O7NativeAd extends O7Ad {
    void closeNativeAd();

    @UiThread
    void fetch(Activity activity);

    boolean isLoaded();

    boolean showNativeAd(Activity activity, Map<String, View> map, Map<String, Object> map2);
}
