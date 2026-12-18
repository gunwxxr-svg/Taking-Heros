package com.mintegral.msdk.video.js.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractActivity extends AbstractJSActivity {
    protected static final int ERROR_UNKNOWN = 0;
    protected a errorListener;
    protected boolean loadSuccess;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/AbstractActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/js/activity/AbstractActivity;-><init>()V");
    }

    public abstract boolean checkEnv(Intent intent);

    @Override // com.mintegral.msdk.video.js.activity.AbstractJSActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    public abstract int getLayoutID();

    protected abstract boolean initVideoView();

    protected abstract void loadVideoData();

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/AbstractActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/js/activity/AbstractActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_AbstractActivity_onCreate_9658e3cb78668cca891f933adb880123(bundle);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/js/activity/AbstractActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private AbstractActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/js/activity/AbstractActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/js/activity/AbstractActivity;-><init>()V")) {
            this.loadSuccess = false;
            this.errorListener = new a.C0127a();
        }
    }

    protected void safedk_AbstractActivity_onCreate_9658e3cb78668cca891f933adb880123(Bundle p0) {
        try {
            h.a("AbstractJSActivity", "onCreate");
            super.onCreate(p0);
            if (checkEnv(getIntent())) {
                int layoutID = getLayoutID();
                if (layoutID <= 0) {
                    h.d("AbstractJSActivity", "layoutID not found");
                    this.errorListener.a("not found resource");
                    finish();
                } else {
                    setContentView(layoutID);
                    if (!initVideoView()) {
                        this.errorListener.a("not found View IDS");
                        finish();
                    } else {
                        this.loadSuccess = true;
                        loadVideoData();
                    }
                }
            } else {
                h.d("AbstractJSActivity", "checkEnv error");
                this.errorListener.a("data error");
                finish();
            }
        } catch (Throwable th) {
            h.c("AbstractJSActivity", "onCreate error", th);
            defaultLoad(0, "onCreate error." + th.getMessage());
            finish();
        }
    }

    public boolean isLoadSuccess() {
        return this.loadSuccess;
    }

    public void defaultLoad(int i, String str) {
        h.d("AbstractJSActivity", "receiveError:" + i + ",descroption:" + str);
    }

    public void receiveSuccess() {
        h.d("AbstractJSActivity", "receiveSuccess");
    }

    public void registerErrorListener(a aVar) {
        this.errorListener = aVar;
    }

    public int findID(String str) {
        return q.a(getApplicationContext(), str, "id");
    }

    public int findLayout(String str) {
        return q.a(getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    public interface a {
        void a();

        void a(String str);

        /* JADX INFO: renamed from: com.mintegral.msdk.video.js.activity.AbstractActivity$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes.dex */
        public static class C0127a implements a {
            private boolean a = false;

            @Override // com.mintegral.msdk.video.js.activity.AbstractActivity.a
            public void a(String str) {
                h.d("ActivityErrorListener", str);
                this.a = true;
            }

            @Override // com.mintegral.msdk.video.js.activity.AbstractActivity.a
            public final void a() {
                this.a = true;
            }
        }
    }
}
