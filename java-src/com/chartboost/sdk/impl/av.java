package com.chartboost.sdk.impl;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.chartboost.sdk.Libraries.CBLogging;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class av extends FrameLayout {
    private View a;
    private boolean b;

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(int i);

        void a(int i, int i2);

        void a(MediaPlayer.OnCompletionListener onCompletionListener);

        void a(MediaPlayer.OnErrorListener onErrorListener);

        void a(MediaPlayer.OnPreparedListener onPreparedListener);

        void a(Uri uri);

        void b();

        int c();

        int d();

        boolean e();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public av(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/av;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/av;-><init>(Landroid/content/Context;)V");
    }

    private void b() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/av;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/av;->b()V");
            safedk_av_b_1695d5665af98e405c5565467ca012db();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/av;->b()V");
        }
    }

    public a a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/av;->a()Lcom/chartboost/sdk/impl/av$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/av;->a()Lcom/chartboost/sdk/impl/av$a;");
        a aVarSafedk_av_a_01e7e653fbf96df8552c6e2e8eda6e95 = safedk_av_a_01e7e653fbf96df8552c6e2e8eda6e95();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/av;->a()Lcom/chartboost/sdk/impl/av$a;");
        return aVarSafedk_av_a_01e7e653fbf96df8552c6e2e8eda6e95;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/av;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onSizeChanged(w, h, oldw, oldh);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/av;->onSizeChanged(IIII)V");
        safedk_av_onSizeChanged_107f3aa3145313cce29c47d575055a8b(w, h, oldw, oldh);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/av;->onSizeChanged(IIII)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private av(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/av;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/av;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            b();
        }
    }

    private void safedk_av_b_1695d5665af98e405c5565467ca012db() {
        this.b = true;
        CBLogging.e("VideoInit", "Choosing " + (this.b ? "texture" : "surface") + " solution for video playback");
        com.chartboost.sdk.g gVarA = com.chartboost.sdk.g.a();
        if (this.b) {
            this.a = (View) gVarA.a(new au(getContext()));
        } else {
            this.a = (View) gVarA.a(new at(getContext()));
        }
        this.a.setContentDescription("CBVideo");
        View view = this.a;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (view != null) {
            addView(view, layoutParams);
        }
        if (!this.b) {
            ((SurfaceView) this.a).setZOrderMediaOverlay(true);
        }
    }

    public a safedk_av_a_01e7e653fbf96df8552c6e2e8eda6e95() {
        return (a) this.a;
    }

    public void safedk_av_onSizeChanged_107f3aa3145313cce29c47d575055a8b(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        a().a(p0, p1);
    }
}
