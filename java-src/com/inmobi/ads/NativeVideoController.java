package com.inmobi.ads;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.inmobi.rendering.CustomView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(15)
public class NativeVideoController extends FrameLayout {
    private static final String b = null;
    boolean a;
    private ba c;
    private a d;
    private NativeVideoView e;
    private CustomView f;
    private CustomView g;
    private ProgressBar h;
    private RelativeLayout i;
    private boolean j;
    private float k;
    private final View.OnClickListener l;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;-><clinit>()V");
            safedk_NativeVideoController_clinit_dce42f6bde73880b4eb927a2b6ce8d8e();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeVideoController(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeVideoController(Context context, AttributeSet attributeSet) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeVideoController(Context context, AttributeSet attributeSet, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ int a(NativeVideoController nativeVideoController) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->a(Lcom/inmobi/ads/NativeVideoController;)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->a(Lcom/inmobi/ads/NativeVideoController;)I");
        int iSafedk_NativeVideoController_a_0bb7ccd22cd6414524474b6ea0d3d5d8 = safedk_NativeVideoController_a_0bb7ccd22cd6414524474b6ea0d3d5d8(nativeVideoController);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->a(Lcom/inmobi/ads/NativeVideoController;)I");
        return iSafedk_NativeVideoController_a_0bb7ccd22cd6414524474b6ea0d3d5d8;
    }

    static /* synthetic */ NativeVideoView b(NativeVideoController nativeVideoController) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->b(Lcom/inmobi/ads/NativeVideoController;)Lcom/inmobi/ads/NativeVideoView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (NativeVideoView) DexBridge.generateEmptyObject("Lcom/inmobi/ads/NativeVideoView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->b(Lcom/inmobi/ads/NativeVideoController;)Lcom/inmobi/ads/NativeVideoView;");
        NativeVideoView nativeVideoViewSafedk_NativeVideoController_b_611a957b3cd1e7ea106c640b0881dba5 = safedk_NativeVideoController_b_611a957b3cd1e7ea106c640b0881dba5(nativeVideoController);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->b(Lcom/inmobi/ads/NativeVideoController;)Lcom/inmobi/ads/NativeVideoView;");
        return nativeVideoViewSafedk_NativeVideoController_b_611a957b3cd1e7ea106c640b0881dba5;
    }

    private void c() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->c()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->c()V");
            safedk_NativeVideoController_c_a1f1cf8066496c5930ad672750dd397d();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->c()V");
        }
    }

    static /* synthetic */ void c(NativeVideoController nativeVideoController) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->c(Lcom/inmobi/ads/NativeVideoController;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->c(Lcom/inmobi/ads/NativeVideoController;)V");
            safedk_NativeVideoController_c_1ce1832b9d433dba7527a4471bf81466(nativeVideoController);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->c(Lcom/inmobi/ads/NativeVideoController;)V");
        }
    }

    private void d() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->d()V");
            safedk_NativeVideoController_d_0d57dea186dddf58a15b3832cc7b86cc();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->d()V");
        }
    }

    @TargetApi(15)
    private int e() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->e()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->e()I");
        int iSafedk_NativeVideoController_e_c5de37e1654900c84d07d7afc9b8a8d3 = safedk_NativeVideoController_e_c5de37e1654900c84d07d7afc9b8a8d3();
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->e()I");
        return iSafedk_NativeVideoController_e_c5de37e1654900c84d07d7afc9b8a8d3;
    }

    public final void a() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->a()V");
            safedk_NativeVideoController_a_167c2ce1f8fee801e11c9396a981df50();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->a()V");
        }
    }

    public final void b() {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->b()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->b()V");
            safedk_NativeVideoController_b_c6d65c9fa0002cf0b26566c373ae8935();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->b()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(15)
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.dispatchKeyEvent(keyEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        boolean zSafedk_NativeVideoController_dispatchKeyEvent_5f9eeb5fdf7009e319728c0f1caff90c = safedk_NativeVideoController_dispatchKeyEvent_5f9eeb5fdf7009e319728c0f1caff90c(keyEvent);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z");
        return zSafedk_NativeVideoController_dispatchKeyEvent_5f9eeb5fdf7009e319728c0f1caff90c;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V");
        safedk_NativeVideoController_onInitializeAccessibilityEvent_e08a4bd66f8df328a1f03c03fc1a8873(accessibilityEvent);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V");
    }

    @Override // android.view.View
    @TargetApi(15)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V");
        safedk_NativeVideoController_onInitializeAccessibilityNodeInfo_2b03301bb24aa5df808c43fa86d64990(accessibilityNodeInfo);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    @TargetApi(15)
    public boolean onTrackballEvent(MotionEvent motionEvent) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onTrackballEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_NativeVideoController_onTrackballEvent_69dc9ec5a3eab84c8cf98768b4b77813 = safedk_NativeVideoController_onTrackballEvent_69dc9ec5a3eab84c8cf98768b4b77813(motionEvent);
        startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_NativeVideoController_onTrackballEvent_69dc9ec5a3eab84c8cf98768b4b77813;
    }

    public void setMediaPlayer(@NonNull NativeVideoView nativeVideoView) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->setMediaPlayer(Lcom/inmobi/ads/NativeVideoView;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->setMediaPlayer(Lcom/inmobi/ads/NativeVideoView;)V");
            safedk_NativeVideoController_setMediaPlayer_a2df1db48223ef6797c57f321a3155ba(nativeVideoView);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->setMediaPlayer(Lcom/inmobi/ads/NativeVideoView;)V");
        }
    }

    public void setVideoAd(ba baVar) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;->setVideoAd(Lcom/inmobi/ads/ba;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeVideoController;->setVideoAd(Lcom/inmobi/ads/ba;)V");
            safedk_NativeVideoController_setVideoAd_460838e0e7dd945adf09ec4d1c0ccc92(baVar);
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeVideoController;->setVideoAd(Lcom/inmobi/ads/ba;)V");
        }
    }

    static int safedk_NativeVideoController_a_0bb7ccd22cd6414524474b6ea0d3d5d8(NativeVideoController p0) {
        return p0.e();
    }

    static NativeVideoView safedk_NativeVideoController_b_611a957b3cd1e7ea106c640b0881dba5(NativeVideoController p0) {
        return p0.e;
    }

    static void safedk_NativeVideoController_clinit_dce42f6bde73880b4eb927a2b6ce8d8e() {
        b = NativeVideoController.class.getSimpleName();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeVideoController(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeVideoController(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeVideoController(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/ads/NativeVideoController;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.j = false;
        this.l = new View.OnClickListener() { // from class: com.inmobi.ads.NativeVideoController.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                NativeVideoController.c(NativeVideoController.this);
            }
        };
        this.i = new RelativeLayout(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout relativeLayout = this.i;
        if (relativeLayout != null) {
            addView(relativeLayout, layoutParams);
        }
        this.i.setPadding(0, 0, 0, 0);
        if (this.i != null) {
            this.k = com.inmobi.commons.core.utilities.b.c.a().c;
            this.f = new CustomView(getContext(), this.k, 9);
            this.g = new CustomView(getContext(), this.k, 11);
            this.h = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
            this.h.setScaleY(0.8f);
            c();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams2.addRule(12, -1);
            float f = com.inmobi.commons.core.utilities.b.c.a().c;
            layoutParams2.setMargins(0, (int) ((-6.0f) * f), 0, (int) (f * (-8.0f)));
            LayerDrawable layerDrawable = (LayerDrawable) this.h.getProgressDrawable();
            if (layerDrawable != null) {
                layerDrawable.getDrawable(0).setColorFilter(-1, PorterDuff.Mode.SRC_IN);
                layerDrawable.getDrawable(2).setColorFilter(-327674, PorterDuff.Mode.SRC_IN);
            }
            RelativeLayout relativeLayout2 = this.i;
            ProgressBar progressBar = this.h;
            if (progressBar != null) {
                relativeLayout2.addView(progressBar, layoutParams2);
            }
        }
        this.d = new a(this);
    }

    public void safedk_NativeVideoController_setMediaPlayer_a2df1db48223ef6797c57f321a3155ba(NativeVideoView p0) {
        this.e = p0;
        bb bbVar = (bb) this.e.getTag();
        if (bbVar == null || !bbVar.B || bbVar.a()) {
            return;
        }
        this.j = true;
        this.i.removeView(this.g);
        this.i.removeView(this.f);
        d();
    }

    private void safedk_NativeVideoController_c_a1f1cf8066496c5930ad672750dd397d() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (this.k * 30.0f), (int) (this.k * 30.0f));
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        RelativeLayout relativeLayout = this.i;
        CustomView customView = this.f;
        if (customView != null) {
            relativeLayout.addView(customView, layoutParams);
        }
        this.f.setOnClickListener(this.l);
    }

    private void safedk_NativeVideoController_d_0d57dea186dddf58a15b3832cc7b86cc() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (this.k * 30.0f), (int) (this.k * 30.0f));
        layoutParams.addRule(9, -1);
        layoutParams.addRule(12, -1);
        RelativeLayout relativeLayout = this.i;
        CustomView customView = this.g;
        if (customView != null) {
            relativeLayout.addView(customView, layoutParams);
        }
        this.g.setOnClickListener(this.l);
    }

    public void safedk_NativeVideoController_a_167c2ce1f8fee801e11c9396a981df50() {
        if (!this.a) {
            e();
            this.a = true;
            bb bbVar = (bb) this.e.getTag();
            if (bbVar != null) {
                this.f.setVisibility(bbVar.B ? 0 : 4);
                this.h.setVisibility(bbVar.D ? 0 : 4);
            }
            setVisibility(0);
        }
        this.d.sendEmptyMessage(2);
    }

    public void safedk_NativeVideoController_b_c6d65c9fa0002cf0b26566c373ae8935() {
        if (this.a) {
            try {
                this.d.removeMessages(2);
                setVisibility(8);
            } catch (IllegalArgumentException e) {
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
            this.a = false;
        }
    }

    @TargetApi(15)
    private int safedk_NativeVideoController_e_c5de37e1654900c84d07d7afc9b8a8d3() {
        if (this.e == null) {
            return 0;
        }
        int currentPosition = this.e.getCurrentPosition();
        int duration = this.e.getDuration();
        if (this.h != null && duration != 0) {
            this.h.setProgress((currentPosition * 100) / duration);
            return currentPosition;
        }
        return currentPosition;
    }

    @TargetApi(15)
    public boolean safedk_NativeVideoController_onTrackballEvent_69dc9ec5a3eab84c8cf98768b4b77813(MotionEvent p0) {
        if (Build.VERSION.SDK_INT < 15 || this.e == null || !this.e.b()) {
            return false;
        }
        if (this.a) {
            b();
            return false;
        }
        a();
        return false;
    }

    @TargetApi(15)
    public boolean safedk_NativeVideoController_dispatchKeyEvent_5f9eeb5fdf7009e319728c0f1caff90c(KeyEvent p0) {
        int keyCode = p0.getKeyCode();
        boolean z = p0.getRepeatCount() == 0 && p0.getAction() == 0;
        if (Build.VERSION.SDK_INT >= 15) {
            if (keyCode == 79 || keyCode == 85 || keyCode == 62) {
                if (!z) {
                    return true;
                }
                if (this.e.isPlaying()) {
                    this.e.pause();
                } else {
                    this.e.start();
                }
                a();
                return true;
            }
            if (keyCode == 126) {
                if (!z || this.e.isPlaying()) {
                    return true;
                }
                this.e.start();
                a();
                return true;
            }
            if (keyCode == 86 || keyCode == 127) {
                if (!z || !this.e.isPlaying()) {
                    return true;
                }
                this.e.pause();
                a();
                return true;
            }
            if (keyCode == 25 || keyCode == 24 || keyCode == 164 || keyCode == 27) {
                return super.dispatchKeyEvent(p0);
            }
            a();
        }
        return super.dispatchKeyEvent(p0);
    }

    public void safedk_NativeVideoController_onInitializeAccessibilityEvent_e08a4bd66f8df328a1f03c03fc1a8873(AccessibilityEvent p0) {
        super.onInitializeAccessibilityEvent(p0);
        p0.setClassName(NativeVideoController.class.getName());
    }

    @TargetApi(15)
    public void safedk_NativeVideoController_onInitializeAccessibilityNodeInfo_2b03301bb24aa5df808c43fa86d64990(AccessibilityNodeInfo p0) {
        super.onInitializeAccessibilityNodeInfo(p0);
        if (Build.VERSION.SDK_INT >= 15) {
            p0.setClassName(NativeVideoController.class.getName());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class a extends Handler {

        @NonNull
        private final WeakReference<NativeVideoController> a;

        a(@NonNull NativeVideoController nativeVideoController) {
            this.a = new WeakReference<>(nativeVideoController);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            switch (message.what) {
                case 2:
                    NativeVideoController nativeVideoController = this.a.get();
                    if (nativeVideoController != null) {
                        NativeVideoController.a(nativeVideoController);
                        if (nativeVideoController.a && NativeVideoController.b(nativeVideoController).isPlaying()) {
                            sendMessageDelayed(obtainMessage(2), 200L);
                            break;
                        }
                    }
                    break;
                default:
                    super.handleMessage(message);
                    break;
            }
        }
    }

    public void safedk_NativeVideoController_setVideoAd_460838e0e7dd945adf09ec4d1c0ccc92(ba p0) {
        this.c = p0;
    }

    static void safedk_NativeVideoController_c_1ce1832b9d433dba7527a4471bf81466(NativeVideoController p0) {
        if (p0.e != null) {
            bb bbVar = (bb) p0.e.getTag();
            if (p0.j) {
                p0.e.e();
                p0.j = false;
                p0.i.removeView(p0.g);
                p0.i.removeView(p0.f);
                p0.c();
                if (bbVar != null && p0.c != null) {
                    try {
                        p0.c.d(bbVar);
                        bbVar.A = true;
                        return;
                    } catch (Exception e) {
                        new StringBuilder("SDK encountered unexpected error in handling the onVideoUnMuted event; ").append(e.getMessage());
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                        return;
                    }
                }
                return;
            }
            p0.e.d();
            p0.j = true;
            p0.i.removeView(p0.f);
            p0.i.removeView(p0.g);
            p0.d();
            if (bbVar != null && p0.c != null) {
                try {
                    p0.c.c(bbVar);
                    bbVar.A = false;
                } catch (Exception e2) {
                    new StringBuilder("SDK encountered unexpected error in handling the onVideoMuted event; ").append(e2.getMessage());
                    com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
                }
            }
        }
    }
}
