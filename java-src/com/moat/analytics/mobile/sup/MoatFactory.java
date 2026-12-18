package com.moat.analytics.mobile.sup;

import android.support.annotation.NonNull;
import android.support.annotation.UiThread;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class MoatFactory {
    @UiThread
    public abstract <T> T createCustomTracker(o<T> oVar);

    @UiThread
    public abstract NativeDisplayTracker createNativeDisplayTracker(@NonNull View view, @NonNull Map<String, String> map);

    @UiThread
    public abstract NativeVideoTracker createNativeVideoTracker(String str);

    @UiThread
    public abstract WebAdTracker createWebAdTracker(@NonNull ViewGroup viewGroup);

    @UiThread
    public abstract WebAdTracker createWebAdTracker(@NonNull WebView webView);

    public static MoatFactory create() {
        try {
            return new k();
        } catch (Exception e) {
            l.m495(e);
            return new NoOp.MoatFactory();
        }
    }
}
