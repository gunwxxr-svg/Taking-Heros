package com.hyprmx.android.sdk.videoplayer;

import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class HyprMXVideoPlayerActivity extends FragmentActivity {
    public static final String EXTRA_VIDEO_URL = "com.hyprmx.android.VIDEO_URL";
    private static final int a = 0;
    private FrameLayout b;
    private FrameLayout.LayoutParams c;
    private VideoPlayerFragment d;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;-><clinit>()V");
            safedk_HyprMXVideoPlayerActivity_clinit_9b405bdfba71b94099954c1c39951f2b();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXVideoPlayerActivity() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;-><init>()V");
    }

    public static FragmentTransaction safedk_FragmentTransaction_add_8aa4e730e01c5845d72543ddfbda2ae8(FragmentTransaction p0, int p1, Fragment p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/app/FragmentTransaction;->add(ILandroid/support/v4/app/Fragment;)Landroid/support/v4/app/FragmentTransaction;");
        return p2 == null ? p0 : p0.add(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.hyprmx");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_HyprMXVideoPlayerActivity_onCreate_86ade64bbc1f70512fa38033ca3a3a16(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private HyprMXVideoPlayerActivity(StartTimeStats p1) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/videoplayer/HyprMXVideoPlayerActivity;-><init>()V")) {
        }
    }

    static void safedk_HyprMXVideoPlayerActivity_clinit_9b405bdfba71b94099954c1c39951f2b() {
        a = Utils.generateViewIdCompat();
    }

    protected void safedk_HyprMXVideoPlayerActivity_onCreate_86ade64bbc1f70512fa38033ca3a3a16(Bundle p0) {
        super.onCreate(p0);
        if (p0 != null) {
            finish();
        }
        this.b = new FrameLayout(this);
        this.b.setId(a);
        this.c = new FrameLayout.LayoutParams(-1, -1);
        setContentView(this.b, this.c);
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), EXTRA_VIDEO_URL);
        this.d = (VideoPlayerFragment) getSupportFragmentManager().findFragmentById(a);
        if (this.d == null) {
            this.d = VideoPlayerFragment.newInstance(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
            safedk_FragmentTransaction_add_8aa4e730e01c5845d72543ddfbda2ae8(getSupportFragmentManager().beginTransaction(), a, this.d).commit();
        }
        new VideoPlayerPresenter(this.d);
    }
}
