package com.adcolony.sdk;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdColonyAdViewActivity extends b {
    az n;
    boolean o;

    /* JADX WARN: Illegal instructions before constructor call */
    public AdColonyAdViewActivity() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyAdViewActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyAdViewActivity;-><init>()V");
    }

    @Override // com.adcolony.sdk.b, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.f);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyAdViewActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyAdViewActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AdColonyAdViewActivity_onCreate_4c8d9d78cc9623fc612f38017101047e(bundle);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyAdViewActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // com.adcolony.sdk.b, android.app.Activity
    public /* bridge */ /* synthetic */ void onDestroy() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyAdViewActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyAdViewActivity;->onDestroy()V");
        safedk_AdColonyAdViewActivity_onDestroy_5c3cd7a377262c731474be223fa1aae7();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyAdViewActivity;->onDestroy()V");
    }

    private AdColonyAdViewActivity(StartTimeStats p1) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyAdViewActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/AdColonyAdViewActivity;-><init>()V")) {
            this.n = !a.b() ? null : a.a().t();
            this.o = this.n instanceof AdColonyNativeAdView;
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

    public void safedk_AdColonyAdViewActivity_onDestroy_5c3cd7a377262c731474be223fa1aae7() {
        super.onDestroy();
    }

    public void safedk_AdColonyAdViewActivity_onCreate_4c8d9d78cc9623fc612f38017101047e(Bundle p0) {
        this.d = this.n == null ? 0 : this.n.b;
        super.onCreate(p0);
        if (a.b() && this.n != null) {
            a.a().d(true);
            e listener = this.n.getListener();
            if (listener != null && (listener instanceof AdColonyNativeAdViewListener)) {
                ((AdColonyNativeAdViewListener) listener).onOpened((AdColonyNativeAdView) this.n);
            }
        }
    }

    @Override // com.adcolony.sdk.b
    void a(af afVar) {
        super.a(afVar);
        if (this.n.getExpandedContainer() != null) {
            JSONObject jSONObjectF = y.f(afVar.c(), "v4iap");
            JSONArray jSONArrayG = y.g(jSONObjectF, "product_ids");
            e listener = this.n.getListener();
            if (listener != null) {
                if (this.o) {
                    ((AdColonyNativeAdViewListener) listener).onClosed((AdColonyNativeAdView) this.n);
                    if (jSONObjectF != null && jSONArrayG.length() > 0) {
                        ((AdColonyNativeAdViewListener) listener).onIAPEvent((AdColonyNativeAdView) this.n, y.c(jSONArrayG, 0), y.c(jSONObjectF, "engagement_type"));
                    }
                } else {
                    ((ba) listener).c(this.n);
                    if (jSONObjectF != null && jSONArrayG.length() > 0) {
                        ((ba) listener).a(this.n, y.c(jSONArrayG, 0), y.c(jSONObjectF, "engagement_type"));
                    }
                }
            }
            ((ViewGroup) this.n.getExpandedContainer().getParent()).removeView(this.n.getExpandedContainer());
            a.a().m().a(this.n.getExpandedContainer());
            this.n.setExpandedContainer(null);
            System.gc();
        }
    }
}
