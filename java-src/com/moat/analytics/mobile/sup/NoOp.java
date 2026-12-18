package com.moat.analytics.mobile.sup;

import android.app.Activity;
import android.app.Application;
import android.media.MediaPlayer;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
abstract class NoOp {
    NoOp() {
    }

    static class a implements WebAdTracker {
        a() {
        }

        @Override // com.moat.analytics.mobile.sup.WebAdTracker
        public final void startTracking() {
        }

        @Override // com.moat.analytics.mobile.sup.WebAdTracker
        public final void setListener(TrackerListener trackerListener) {
        }

        @Override // com.moat.analytics.mobile.sup.WebAdTracker
        public final void removeListener() {
        }

        @Override // com.moat.analytics.mobile.sup.WebAdTracker
        public final void setActivity(Activity activity) {
        }

        @Override // com.moat.analytics.mobile.sup.WebAdTracker
        public final void stopTracking() {
        }
    }

    static class e implements NativeDisplayTracker {
        e() {
        }

        @Override // com.moat.analytics.mobile.sup.NativeDisplayTracker
        public final void startTracking() {
        }

        @Override // com.moat.analytics.mobile.sup.NativeDisplayTracker
        public final void setListener(TrackerListener trackerListener) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeDisplayTracker
        public final void removeListener() {
        }

        @Override // com.moat.analytics.mobile.sup.NativeDisplayTracker
        public final void setActivity(Activity activity) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeDisplayTracker
        public final void stopTracking() {
        }

        @Override // com.moat.analytics.mobile.sup.NativeDisplayTracker
        public final void reportUserInteractionEvent(NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType) {
        }
    }

    static class b implements NativeVideoTracker {
        b() {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void setActivity(Activity activity) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void setListener(TrackerListener trackerListener) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void removeListener() {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void setVideoListener(VideoTrackerListener videoTrackerListener) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void removeVideoListener() {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void dispatchEvent(MoatAdEvent moatAdEvent) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final boolean trackVideoAd(Map<String, String> map, MediaPlayer mediaPlayer, View view) {
            return false;
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void setPlayerVolume(Double d) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void changeTargetView(View view) {
        }

        @Override // com.moat.analytics.mobile.sup.NativeVideoTracker
        public final void stopTracking() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class MoatAnalytics extends com.moat.analytics.mobile.sup.MoatAnalytics {
        @Override // com.moat.analytics.mobile.sup.MoatAnalytics
        public void start(MoatOptions moatOptions, Application application) {
        }

        @Override // com.moat.analytics.mobile.sup.MoatAnalytics
        public void start(Application application) {
        }

        @Override // com.moat.analytics.mobile.sup.MoatAnalytics
        public void prepareNativeDisplayTracking(String str) {
        }
    }

    public static class MoatFactory extends com.moat.analytics.mobile.sup.MoatFactory {
        @Override // com.moat.analytics.mobile.sup.MoatFactory
        public WebAdTracker createWebAdTracker(@NonNull WebView webView) {
            return new a();
        }

        @Override // com.moat.analytics.mobile.sup.MoatFactory
        public WebAdTracker createWebAdTracker(@NonNull ViewGroup viewGroup) {
            return new a();
        }

        @Override // com.moat.analytics.mobile.sup.MoatFactory
        public NativeDisplayTracker createNativeDisplayTracker(@NonNull View view, @NonNull Map<String, String> map) {
            return new e();
        }

        @Override // com.moat.analytics.mobile.sup.MoatFactory
        public NativeVideoTracker createNativeVideoTracker(@NonNull String str) {
            return new b();
        }

        @Override // com.moat.analytics.mobile.sup.MoatFactory
        public <T> T createCustomTracker(o<T> oVar) {
            return oVar.createNoOp();
        }
    }
}
