package com.moat.analytics.mobile.sup;

import android.app.Activity;
import android.view.View;
import com.moat.analytics.mobile.sup.base.functional.Optional;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ReactiveVideoTrackerPlugin implements o<ReactiveVideoTracker> {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final String f458;

    public ReactiveVideoTrackerPlugin(String str) {
        this.f458 = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.moat.analytics.mobile.sup.o
    public ReactiveVideoTracker create() throws l {
        return (ReactiveVideoTracker) r.m537(new r.b<ReactiveVideoTracker>() { // from class: com.moat.analytics.mobile.sup.ReactiveVideoTrackerPlugin.3
            @Override // com.moat.analytics.mobile.sup.r.b
            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            public final Optional<ReactiveVideoTracker> mo393() {
                com.moat.analytics.mobile.sup.a.AnonymousClass5.m407("[INFO] ", "Attempting to create ReactiveVideoTracker");
                return Optional.of(new v(ReactiveVideoTrackerPlugin.this.f458));
            }
        }, ReactiveVideoTracker.class);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.moat.analytics.mobile.sup.o
    public ReactiveVideoTracker createNoOp() {
        return new a();
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class a implements ReactiveVideoTracker {
        a() {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void setActivity(Activity activity) {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void setListener(TrackerListener trackerListener) {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void removeListener() {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void setVideoListener(VideoTrackerListener videoTrackerListener) {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void removeVideoListener() {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final boolean trackVideoAd(Map<String, String> map, Integer num, View view) {
            return false;
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void setPlayerVolume(Double d) {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void changeTargetView(View view) {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void dispatchEvent(MoatAdEvent moatAdEvent) {
        }

        @Override // com.moat.analytics.mobile.sup.ReactiveVideoTracker
        public final void stopTracking() {
        }
    }
}
