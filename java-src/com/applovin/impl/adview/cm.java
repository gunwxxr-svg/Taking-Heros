package com.applovin.impl.adview;

import android.net.Uri;
import android.os.Bundle;
import android.view.MotionEvent;
import com.applovin.impl.sdk.gh;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class cm extends az {
    private final Set<com.applovin.impl.a.l> a;

    /* JADX WARN: Illegal instructions before constructor call */
    public cm() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cm;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cm;-><init>()V");
    }

    private cm(StartTimeStats p1) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cm;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/cm;-><init>()V")) {
            this.a = new HashSet();
        }
    }

    private void a() {
        if (!isFullyWatched() || this.a.isEmpty()) {
            return;
        }
        this.logger.w("InterstitialActivity", "Firing " + this.a.size() + " un-fired video progress trackers when video was completed.");
        a(this.a);
    }

    private void a(com.applovin.impl.a.e eVar) {
        a(eVar, com.applovin.impl.a.h.a);
    }

    private void a(com.applovin.impl.a.e eVar, com.applovin.impl.a.h hVar) {
        a(eVar, "", hVar);
    }

    private void a(com.applovin.impl.a.e eVar, String str) {
        a(eVar, str, com.applovin.impl.a.h.a);
    }

    private void a(com.applovin.impl.a.e eVar, String str, com.applovin.impl.a.h hVar) {
        if (isVastAd()) {
            a(((com.applovin.impl.a.a) this.currentAd).a(eVar, str), hVar);
        }
    }

    private void a(Set<com.applovin.impl.a.l> set) {
        a(set, com.applovin.impl.a.h.a);
    }

    private void a(Set<com.applovin.impl.a.l> set, com.applovin.impl.a.h hVar) {
        if (!isVastAd() || set == null || set.isEmpty()) {
            return;
        }
        long seconds = TimeUnit.MILLISECONDS.toSeconds(this.videoView.getCurrentPosition());
        com.applovin.impl.a.r rVarC = b().c();
        Uri uriA = rVarC != null ? rVarC.a() : null;
        this.logger.d("InterstitialActivity", "Firing " + set.size() + " tracker(s): " + set);
        com.applovin.impl.a.n.a(set, seconds, uriA, hVar, this.sdk);
    }

    private com.applovin.impl.a.a b() {
        if (this.currentAd instanceof com.applovin.impl.a.a) {
            return (com.applovin.impl.a.a) this.currentAd;
        }
        return null;
    }

    @Override // com.applovin.impl.adview.az
    public void clickThroughFromVideo() {
        super.clickThroughFromVideo();
        a(com.applovin.impl.a.e.b);
    }

    @Override // com.applovin.impl.adview.az, com.applovin.impl.adview.aq, android.content.DialogInterface
    public void dismiss() {
        if (isVastAd()) {
            a(com.applovin.impl.a.e.d, "close");
            a(com.applovin.impl.a.e.e, "close");
        }
        super.dismiss();
    }

    @Override // com.applovin.impl.adview.az, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.g);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    public void handleCountdownStep() {
        if (isVastAd()) {
            long seconds = ((long) this.computedLengthSeconds) - TimeUnit.MILLISECONDS.toSeconds(this.videoView.getDuration() - this.videoView.getCurrentPosition());
            HashSet hashSet = new HashSet();
            for (com.applovin.impl.a.l lVar : new HashSet(this.a)) {
                if (lVar.a(seconds, getVideoPercentViewed())) {
                    hashSet.add(lVar);
                    this.a.remove(lVar);
                }
            }
            a(hashSet);
        }
    }

    @Override // com.applovin.impl.adview.az
    public void handleMediaError() {
        a(com.applovin.impl.a.e.f, com.applovin.impl.a.h.j);
        super.handleMediaError();
    }

    @Override // com.applovin.impl.adview.az, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/cm;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/cm;->onCreate(Landroid/os/Bundle;)V");
            safedk_cm_onCreate_7944299a99ba803c855a58bba2002504(bundle);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/cm;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.applovin.impl.adview.az
    public void playVideo() {
        this.countdownManager.a("PROGRESS_TRACKING", this.settingsProxy.Z(), new cn(this));
        super.playVideo();
    }

    protected void safedk_cm_onCreate_7944299a99ba803c855a58bba2002504(Bundle p0) {
        super.onCreate(p0);
        if (isVastAd()) {
            String strA = b().a(this.currentPlacement);
            if (gh.isValidString(strA)) {
                this.logger.d("InterstitialActivity", "Firing AppLovin impression...");
                this.sdk.getPersistentPostbackManager().a(strA, null, false);
            }
            this.a.addAll(b().a(com.applovin.impl.a.e.d, com.applovin.impl.a.m.a));
            a(com.applovin.impl.a.e.a);
            a(com.applovin.impl.a.e.d, "creativeView");
        }
    }

    @Override // com.applovin.impl.adview.az
    public void showPoststitial() {
        if (!isVastAd()) {
            super.showPoststitial();
            return;
        }
        a();
        if (!com.applovin.impl.a.n.c(b())) {
            dismiss();
        } else {
            if (this.poststitialWasDisplayed) {
                return;
            }
            a(com.applovin.impl.a.e.e, "creativeView");
            super.showPoststitial();
        }
    }

    @Override // com.applovin.impl.adview.az
    public void skipVideo() {
        a(com.applovin.impl.a.e.d, "skip");
        super.skipVideo();
    }

    @Override // com.applovin.impl.adview.az
    public void toggleMute() {
        super.toggleMute();
        if (this.videoMuted) {
            a(com.applovin.impl.a.e.d, "mute");
        } else {
            a(com.applovin.impl.a.e.d, "unmute");
        }
    }
}
