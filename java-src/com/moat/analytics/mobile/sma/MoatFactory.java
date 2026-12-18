package com.moat.analytics.mobile.sma;

import android.support.annotation.UiThread;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MoatFactory {
    public static MoatFactory create() {
        try {
            return new n();
        } catch (Exception e) {
            m.a(e);
            return new v.b();
        }
    }

    @UiThread
    public abstract <T> T createCustomTracker(MoatPlugin<T> moatPlugin);

    @UiThread
    public abstract NativeDisplayTracker createNativeDisplayTracker(View view, Map<String, String> map);

    @UiThread
    public abstract NativeVideoTracker createNativeVideoTracker(String str);

    @UiThread
    public abstract WebAdTracker createWebAdTracker(ViewGroup viewGroup);

    @UiThread
    public abstract WebAdTracker createWebAdTracker(WebView webView);
}
