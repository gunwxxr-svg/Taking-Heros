package com.mintegral.msdk.video.js.activity;

import android.os.Handler;
import android.view.MotionEvent;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.video.module.MintegralContainerView;
import com.mintegral.msdk.video.module.MintegralVideoView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class VideoWebViewActivity extends AbstractActivity {
    private boolean a;
    private int b;
    protected Runnable jsbridgeConnectTimeout;
    protected Handler mHandler;
    public boolean mIsIV;
    protected MintegralContainerView mintegralContainerView;
    protected MintegralVideoView mintegralVideoView;
    protected Runnable receiveRunnable;
    protected WindVaneWebView windVaneWebView;

    /* JADX INFO: loaded from: classes.dex */
    public static final class a {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VideoWebViewActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/VideoWebViewActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/js/activity/VideoWebViewActivity;-><init>()V");
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity, com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    public abstract MintegralContainerView findMintegralContainerView();

    public abstract MintegralVideoView findMintegralVideoView();

    public abstract WindVaneWebView findWindVaneWebView();

    public abstract CampaignEx getCampaignEx();

    public abstract a getH5Templete();

    public abstract boolean initViews();

    public abstract void loadModuleDatas();

    @Override // com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity
    public void onDestroy() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/VideoWebViewActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/js/activity/VideoWebViewActivity;->onDestroy()V");
        safedk_VideoWebViewActivity_onDestroy_e337435d91a2b844febb1341a01a928e();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/js/activity/VideoWebViewActivity;->onDestroy()V");
    }

    private VideoWebViewActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/VideoWebViewActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/js/activity/VideoWebViewActivity;-><init>()V")) {
            this.mIsIV = false;
            this.mHandler = new Handler();
            this.a = false;
            this.b = 0;
            this.receiveRunnable = new Runnable() { // from class: com.mintegral.msdk.video.js.activity.VideoWebViewActivity.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (VideoWebViewActivity.this.getActivityProxy().e() != 0) {
                        VideoWebViewActivity.this.b = -3;
                    } else {
                        VideoWebViewActivity.this.defaultLoad(-1, "WebView load timeout");
                    }
                }
            };
            this.jsbridgeConnectTimeout = new Runnable() { // from class: com.mintegral.msdk.video.js.activity.VideoWebViewActivity.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (VideoWebViewActivity.this.getActivityProxy().e() != 0) {
                        VideoWebViewActivity.this.b = -4;
                    } else {
                        VideoWebViewActivity.this.defaultLoad(-3, "JS bridge connect timeout");
                    }
                }
            };
        }
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity
    protected void loadVideoData() {
        try {
            if (this.windVaneWebView != null) {
                getJSNotifyProxy().a(getResources().getConfiguration().orientation, getCampaignEx().getRewardTemplateMode().b(), l.i(this), l.h(this));
                getJSNotifyProxy().a();
                getJSCommon().b();
                loadModuleDatas();
                this.mHandler.postDelayed(this.receiveRunnable, 2000L);
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Runnable runnable = null;
        if (this.b == -3) {
            runnable = this.receiveRunnable;
        } else if (this.b == -4) {
            runnable = this.jsbridgeConnectTimeout;
        }
        if (runnable == null) {
            return;
        }
        runnable.run();
        this.b = 0;
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity
    protected boolean initVideoView() {
        this.windVaneWebView = findWindVaneWebView();
        this.mintegralVideoView = findMintegralVideoView();
        this.mintegralVideoView.setIsIV(this.mIsIV);
        this.mintegralContainerView = findMintegralContainerView();
        return (this.mintegralVideoView == null || this.mintegralContainerView == null || !initViews()) ? false : true;
    }

    @Override // com.mintegral.msdk.video.js.activity.AbstractActivity
    public void defaultLoad(int i, String str) {
        super.defaultLoad(i, str);
        this.mHandler.removeCallbacks(this.receiveRunnable);
        this.mHandler.removeCallbacks(this.jsbridgeConnectTimeout);
        this.errorListener.a();
        if (this.windVaneWebView != null) {
            this.windVaneWebView.setVisibility(8);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        this.mHandler.removeCallbacks(this.receiveRunnable);
        this.mHandler.removeCallbacks(this.jsbridgeConnectTimeout);
        this.a = true;
        if (isLoadSuccess()) {
            if (this.windVaneWebView != null) {
                this.windVaneWebView.clearWebView();
            }
            this.mHandler.postDelayed(new Runnable() { // from class: com.mintegral.msdk.video.js.activity.VideoWebViewActivity.3
                @Override // java.lang.Runnable
                public final void run() {
                    VideoWebViewActivity.super.finish();
                }
            }, 100L);
            return;
        }
        super.finish();
    }

    public void safedk_VideoWebViewActivity_onDestroy_e337435d91a2b844febb1341a01a928e() {
        super.onDestroy();
        this.mHandler.removeCallbacks(this.receiveRunnable);
        this.mHandler.removeCallbacks(this.jsbridgeConnectTimeout);
        this.a = true;
        if (this.windVaneWebView != null) {
            this.windVaneWebView.release();
        }
        getJSCommon().e();
    }
}
