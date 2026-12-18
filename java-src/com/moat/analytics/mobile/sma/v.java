package com.moat.analytics.mobile.sma;

import android.app.Activity;
import android.app.Application;
import android.media.MediaPlayer;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
abstract class v {

    public static class a extends MoatAnalytics {
        @Override // com.moat.analytics.mobile.sma.MoatAnalytics
        public void prepareNativeDisplayTracking(String str) {
        }

        @Override // com.moat.analytics.mobile.sma.MoatAnalytics
        public void start(Application application) {
        }

        @Override // com.moat.analytics.mobile.sma.MoatAnalytics
        public void start(MoatOptions moatOptions, Application application) {
        }
    }

    public static class b extends MoatFactory {
        @Override // com.moat.analytics.mobile.sma.MoatFactory
        public <T> T createCustomTracker(MoatPlugin<T> moatPlugin) {
            return moatPlugin.b();
        }

        @Override // com.moat.analytics.mobile.sma.MoatFactory
        public NativeDisplayTracker createNativeDisplayTracker(View view, Map<String, String> map) {
            return new c();
        }

        @Override // com.moat.analytics.mobile.sma.MoatFactory
        public NativeVideoTracker createNativeVideoTracker(String str) {
            return new d();
        }

        @Override // com.moat.analytics.mobile.sma.MoatFactory
        public WebAdTracker createWebAdTracker(ViewGroup viewGroup) {
            return new e();
        }

        @Override // com.moat.analytics.mobile.sma.MoatFactory
        public WebAdTracker createWebAdTracker(WebView webView) {
            return new e();
        }
    }

    static class c implements NativeDisplayTracker {
        c() {
        }

        @Override // com.moat.analytics.mobile.sma.NativeDisplayTracker
        public void reportUserInteractionEvent(NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType) {
        }

        @Override // com.moat.analytics.mobile.sma.NativeDisplayTracker
        public void setActivity(Activity activity) {
        }

        @Override // com.moat.analytics.mobile.sma.NativeDisplayTracker
        public void startTracking() {
        }

        @Override // com.moat.analytics.mobile.sma.NativeDisplayTracker
        public void stopTracking() {
        }
    }

    static class d implements NativeVideoTracker {
        d() {
        }

        @Override // com.moat.analytics.mobile.sma.NativeVideoTracker
        public void changeTargetView(View view) {
        }

        @Override // com.moat.analytics.mobile.sma.NativeVideoTracker
        public void dispatchEvent(MoatAdEvent moatAdEvent) {
        }

        @Override // com.moat.analytics.mobile.sma.NativeVideoTracker
        public void setActivity(Activity activity) {
        }

        @Override // com.moat.analytics.mobile.sma.NativeVideoTracker
        public void setPlayerVolume(Double d) {
        }

        @Override // com.moat.analytics.mobile.sma.NativeVideoTracker
        public void stopTracking() {
        }

        @Override // com.moat.analytics.mobile.sma.NativeVideoTracker
        public boolean trackVideoAd(Map<String, String> map, MediaPlayer mediaPlayer, View view) {
            return false;
        }
    }

    static class e implements WebAdTracker {
        e() {
        }

        @Override // com.moat.analytics.mobile.sma.WebAdTracker
        public void setActivity(Activity activity) {
        }

        @Override // com.moat.analytics.mobile.sma.WebAdTracker
        public void startTracking() {
        }

        @Override // com.moat.analytics.mobile.sma.WebAdTracker
        public void stopTracking() {
        }
    }

    v() {
    }
}
