package com.adcolony.sdk;

import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdColonyInterstitialActivity extends b {
    AdColonyInterstitial n;
    private k o;

    /* JADX WARN: Illegal instructions before constructor call */
    public AdColonyInterstitialActivity() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyInterstitialActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyInterstitialActivity;-><init>()V");
    }

    @Override // com.adcolony.sdk.b, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.f);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AdColonyInterstitialActivity_onCreate_2820af6b1973079cbfd555f3b89f169c(bundle);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onDestroy() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyInterstitialActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyInterstitialActivity;->onDestroy()V");
        safedk_AdColonyInterstitialActivity_onDestroy_0cb4e800b99817fd7acf15f9a9bf30bb();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyInterstitialActivity;->onDestroy()V");
    }

    private AdColonyInterstitialActivity(StartTimeStats p1) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyInterstitialActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/AdColonyInterstitialActivity;-><init>()V")) {
            this.n = !a.b() ? null : a.a().u();
        }
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.adcolony.sdk.b, android.app.Activity, android.content.ComponentCallbacks
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onPause() {
        super.onPause();
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onResume() {
        super.onResume();
    }

    @Override // com.adcolony.sdk.b, android.app.Activity, android.view.Window.Callback
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void safedk_AdColonyInterstitialActivity_onDestroy_0cb4e800b99817fd7acf15f9a9bf30bb() {
        super.onDestroy();
    }

    public void safedk_AdColonyInterstitialActivity_onCreate_2820af6b1973079cbfd555f3b89f169c(Bundle p0) {
        this.d = this.n == null ? 0 : this.n.e();
        super.onCreate(p0);
        if (a.b() && this.n != null) {
            if (this.n.g()) {
                this.n.h().a(this.n.d());
            }
            this.o = new k(new Handler(Looper.getMainLooper()), this.n);
            if (this.n.getListener() != null) {
                this.n.getListener().onOpened(this.n);
            }
        }
    }

    @Override // com.adcolony.sdk.b
    void a(af afVar) {
        super.a(afVar);
        d dVarM = a.a().m();
        f fVarRemove = dVarM.g().remove(this.e);
        if (fVarRemove != null) {
            for (MediaPlayer mediaPlayer : fVarRemove.c().c().values()) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
            fVarRemove.d().a().autoPause();
            fVarRemove.d().a().release();
        }
        JSONObject jSONObjectF = y.f(afVar.c(), "v4iap");
        JSONArray jSONArrayG = y.g(jSONObjectF, "product_ids");
        if (jSONObjectF != null && this.n != null && this.n.getListener() != null && jSONArrayG.length() > 0) {
            this.n.getListener().onIAPEvent(this.n, y.c(jSONArrayG, 0), y.c(jSONObjectF, "engagement_type"));
        }
        dVarM.a(this.c);
        if (this.n != null) {
            dVarM.c().remove(this.n.f());
            if (this.n.g()) {
                this.n.h().a();
            }
        }
        if (this.n != null && this.n.getListener() != null) {
            this.n.getListener().onClosed(this.n);
            this.n.a((c) null);
            this.n.setListener(null);
            this.n = null;
        }
        if (this.o != null) {
            this.o.a();
            this.o = null;
        }
        new aa.a().a("finish_ad call finished").a(aa.d);
    }

    void a(AdColonyInterstitial adColonyInterstitial) {
        this.n = adColonyInterstitial;
    }
}
