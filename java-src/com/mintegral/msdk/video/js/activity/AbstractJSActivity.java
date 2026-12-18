package com.mintegral.msdk.video.js.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.MotionEvent;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.video.js.a.a;
import com.mintegral.msdk.video.js.a.b;
import com.mintegral.msdk.video.js.d;
import com.mintegral.msdk.video.js.e;
import com.mintegral.msdk.video.js.g;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractJSActivity extends Activity implements b {
    protected static final String TAG = "AbstractJSActivity";
    protected b jsFactory;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractJSActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/AbstractJSActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/js/activity/AbstractJSActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/AbstractJSActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/js/activity/AbstractJSActivity;->onDestroy()V");
        safedk_AbstractJSActivity_onDestroy_14dc22fe7ea509fe85de9dc6f620701b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/js/activity/AbstractJSActivity;->onDestroy()V");
    }

    private AbstractJSActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/AbstractJSActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/js/activity/AbstractJSActivity;-><init>()V")) {
            this.jsFactory = new a();
        }
    }

    public void registerJsFactory(b bVar) {
        this.jsFactory = bVar;
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (getJSCommon().a()) {
            getActivityProxy().b();
        }
        getActivityProxy().a(0);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        if (getJSCommon().a()) {
            getActivityProxy().a();
        }
        getActivityProxy().a(1);
    }

    public void safedk_AbstractJSActivity_onDestroy_14dc22fe7ea509fe85de9dc6f620701b() {
        super.onDestroy();
        if (getJSCommon().a()) {
            getActivityProxy().c();
        }
        com.mintegral.msdk.video.module.b.a.a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (getJSCommon().a()) {
            getActivityProxy().a(configuration);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (getJSCommon().a()) {
            getActivityProxy().d();
        } else if (canBackPress()) {
            super.onBackPressed();
        } else {
            h.a(TAG, "onBackPressed can't excute");
        }
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public com.mintegral.msdk.video.js.a getActivityProxy() {
        return this.jsFactory.getActivityProxy();
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public com.mintegral.msdk.video.js.b getJSCommon() {
        return this.jsFactory.getJSCommon();
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public com.mintegral.msdk.video.js.h getJSVideoModule() {
        return this.jsFactory.getJSVideoModule();
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public e getJSNotifyProxy() {
        return this.jsFactory.getJSNotifyProxy();
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public d getJSContainerModule() {
        return this.jsFactory.getJSContainerModule();
    }

    @Override // com.mintegral.msdk.video.js.a.b
    public g getIJSRewardVideoV1() {
        return this.jsFactory.getIJSRewardVideoV1();
    }

    public boolean canBackPress() {
        return false;
    }
}
