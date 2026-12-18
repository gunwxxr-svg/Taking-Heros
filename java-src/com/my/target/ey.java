package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: SliderAdView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ey extends RelativeLayout {
    private static final int dK = 0;
    private static final int dL = 0;
    private static final int dM = 0;

    @NonNull
    private final cm aw;

    @NonNull
    private final ex dN;

    @NonNull
    private final by dO;

    @NonNull
    private final fb dP;

    @NonNull
    private final FrameLayout dQ;

    @NonNull
    private final RelativeLayout.LayoutParams dR;

    @NonNull
    private final RelativeLayout.LayoutParams dS;

    @NonNull
    private final RelativeLayout.LayoutParams dT;
    private int orientation;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ey;-><clinit>()V");
            safedk_ey_clinit_f5f7a924ad1f9c4cbc8cf869ba4a6213();
            startTimeStats.stopMeasure("Lcom/my/target/ey;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ey(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ey;-><init>(Landroid/content/Context;)V");
    }

    private void setLayoutOrientation(int newOrientation) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;->setLayoutOrientation(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ey;->setLayoutOrientation(I)V");
            safedk_ey_setLayoutOrientation_0d7dece4748214a8d5879b5d989d77cd(newOrientation);
            startTimeStats.stopMeasure("Lcom/my/target/ey;->setLayoutOrientation(I)V");
        }
    }

    public final void a(@NonNull dw dwVar, @NonNull List<com.my.target.core.models.banners.g> list) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;->a(Lcom/my/target/dw;Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ey;->a(Lcom/my/target/dw;Ljava/util/List;)V");
            safedk_ey_a_e2c12d6850286070778b9460d89d34e6(dwVar, list);
            startTimeStats.stopMeasure("Lcom/my/target/ey;->a(Lcom/my/target/dw;Ljava/util/List;)V");
        }
    }

    public final void g(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;->g(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ey;->g(I)V");
            safedk_ey_g_4e9ff591d14b905c32585c7b1bb104c1(i);
            startTimeStats.stopMeasure("Lcom/my/target/ey;->g(I)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ey;->onMeasure(II)V");
            safedk_ey_onMeasure_f3c3b04b10933de3a740cc89f020159f(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/ey;->onMeasure(II)V");
        }
    }

    public final void setCloseClickListener(@Nullable View.OnClickListener closeClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;->setCloseClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ey;->setCloseClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_ey_setCloseClickListener_359d804d01eefb11fda0b8fa5c9437a5(closeClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/ey;->setCloseClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public final void setFSSliderCardListener(@Nullable fb.c sliderCardListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;->setFSSliderCardListener(Lcom/my/target/fb$c;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ey;->setFSSliderCardListener(Lcom/my/target/fb$c;)V");
            safedk_ey_setFSSliderCardListener_079a99d24d144a95a8b57ce9a812e1a5(sliderCardListener);
            startTimeStats.stopMeasure("Lcom/my/target/ey;->setFSSliderCardListener(Lcom/my/target/fb$c;)V");
        }
    }

    static void safedk_ey_clinit_f5f7a924ad1f9c4cbc8cf869ba4a6213() {
        dK = cm.bE();
        dL = cm.bE();
        dM = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ey(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ey;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ey;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.aw = cm.x(p1);
        this.dN = new ex(p1);
        this.dO = new by(p1);
        this.dQ = new FrameLayout(p1);
        this.dP = new fb(p1);
        this.dP.setId(dK);
        this.dS = new RelativeLayout.LayoutParams(-2, -2);
        this.dO.setId(dM);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.dP.setLayoutParams(layoutParams);
        this.dR = new RelativeLayout.LayoutParams(-2, -2);
        this.dR.addRule(14, -1);
        this.dR.addRule(12, -1);
        this.dN.setId(dL);
        this.dT = new RelativeLayout.LayoutParams(-1, -1);
        this.dT.addRule(2, dL);
        FrameLayout frameLayout = this.dQ;
        fb fbVar = this.dP;
        if (fbVar != null) {
            frameLayout.addView(fbVar);
        }
        FrameLayout frameLayout2 = this.dQ;
        if (frameLayout2 != null) {
            addView(frameLayout2);
        }
        ex exVar = this.dN;
        if (exVar != null) {
            addView(exVar);
        }
        by byVar = this.dO;
        if (byVar != null) {
            addView(byVar);
        }
    }

    public void safedk_ey_setCloseClickListener_359d804d01eefb11fda0b8fa5c9437a5(View.OnClickListener p0) {
        this.dO.setOnClickListener(p0);
    }

    public void safedk_ey_setFSSliderCardListener_079a99d24d144a95a8b57ce9a812e1a5(fb.c p0) {
        this.dP.setSliderCardListener(p0);
    }

    public void safedk_ey_a_e2c12d6850286070778b9460d89d34e6(dw p0, List<com.my.target.core.models.banners.g> list) {
        ImageData closeIcon = p0.getCloseIcon();
        if (closeIcon != null && closeIcon.getBitmap() != null) {
            this.dO.b(closeIcon.getBitmap(), true);
        } else {
            this.dO.b(com.my.target.core.resources.b.d(this.aw.n(36)), false);
        }
        setBackgroundColor(p0.getBackgroundColor());
        int size = list.size();
        if (size > 1) {
            this.dN.a(size, p0.n(), p0.m());
        } else {
            this.dN.setVisibility(8);
        }
        this.dP.a(list, p0.getBackgroundColor());
    }

    public void safedk_ey_g_4e9ff591d14b905c32585c7b1bb104c1(int p0) {
        this.dN.g(p0);
    }

    protected void safedk_ey_onMeasure_f3c3b04b10933de3a740cc89f020159f(int p0, int p1) {
        int i;
        if (View.MeasureSpec.getSize(p0) / View.MeasureSpec.getSize(p1) > 1.0f) {
            i = 2;
        } else {
            i = 1;
        }
        if (i != this.orientation) {
            setLayoutOrientation(i);
        }
        super.onMeasure(p0, p1);
    }

    private void safedk_ey_setLayoutOrientation_0d7dece4748214a8d5879b5d989d77cd(int p0) {
        this.orientation = p0;
        if (this.orientation == 1) {
            this.dR.setMargins(0, this.aw.n(12), 0, this.aw.n(16));
            this.dT.topMargin = this.aw.n(56);
            this.dS.setMargins(0, 0, 0, 0);
        } else {
            this.dR.setMargins(0, this.aw.n(6), 0, this.aw.n(8));
            this.dT.topMargin = this.aw.n(28);
            this.dS.setMargins(this.aw.n(-4), this.aw.n(-8), 0, 0);
        }
        this.dQ.setLayoutParams(this.dT);
        this.dN.setLayoutParams(this.dR);
        this.dO.setLayoutParams(this.dS);
    }
}
