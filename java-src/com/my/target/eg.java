package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: PromoMediaAdView.java */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ViewConstructor"})
public final class eg extends RelativeLayout implements View.OnClickListener {
    private final boolean aW;

    @Nullable
    private ee.b ad;

    @NonNull
    private final cm aw;

    @NonNull
    private final by bQ;

    @NonNull
    private final a bR;

    @NonNull
    private final fc bS;

    @NonNull
    private final FrameLayout bT;

    @Nullable
    private VideoData bU;
    private int bV;
    private int bW;

    @Nullable
    private Bitmap bX;

    @NonNull
    private final bv bv;

    /* JADX WARN: Illegal instructions before constructor call */
    public eg(@NonNull Context context, @NonNull cm cmVar, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cmVar, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/eg;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
    }

    static /* synthetic */ ee.b a(eg egVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->a(Lcom/my/target/eg;)Lcom/my/target/ee$b;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->a(Lcom/my/target/eg;)Lcom/my/target/ee$b;");
        ee.b bVarSafedk_eg_a_62b8c832a605ac78f4cabeedb0d9e6a2 = safedk_eg_a_62b8c832a605ac78f4cabeedb0d9e6a2(egVar);
        startTimeStats.stopMeasure("Lcom/my/target/eg;->a(Lcom/my/target/eg;)Lcom/my/target/ee$b;");
        return bVarSafedk_eg_a_62b8c832a605ac78f4cabeedb0d9e6a2;
    }

    private void c(@NonNull com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->c(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->c(Lcom/my/target/core/models/banners/h;)V");
            safedk_eg_c_ee9e9a225c0e8d0eebd3570664f54f21(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->c(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    public final void H() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->H()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->H()V");
            safedk_eg_H_be8f5046fd610799c9d5646eae144985();
            startTimeStats.stopMeasure("Lcom/my/target/eg;->H()V");
        }
    }

    final void I() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->I()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->I()V");
            safedk_eg_I_917ae8b5fb439e68f441e5139252d626();
            startTimeStats.stopMeasure("Lcom/my/target/eg;->I()V");
        }
    }

    final void a(@NonNull com.my.target.core.models.banners.h hVar, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->a(Lcom/my/target/core/models/banners/h;I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->a(Lcom/my/target/core/models/banners/h;I)V");
            safedk_eg_a_953356b2c8c28e1afe886abecb0542c7(hVar, i);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->a(Lcom/my/target/core/models/banners/h;I)V");
        }
    }

    public final void b(com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->b(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->b(Lcom/my/target/core/models/banners/h;)V");
            safedk_eg_b_9e777554cb4ddba278a3c5ff1043eb81(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->b(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    public final void e(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->e(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->e(I)V");
            safedk_eg_e_f77f9cd232409fe811543e3b1b41c4a5(i);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->e(I)V");
        }
    }

    final void h(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->h(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->h(Z)V");
            safedk_eg_h_f35552d5e062f401c98424071cbb9400(z);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->h(Z)V");
        }
    }

    public final boolean isPaused() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->isPaused()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->isPaused()Z");
        boolean zSafedk_eg_isPaused_596bfe7eb1e6334852ec198b92c6c208 = safedk_eg_isPaused_596bfe7eb1e6334852ec198b92c6c208();
        startTimeStats.stopMeasure("Lcom/my/target/eg;->isPaused()Z");
        return zSafedk_eg_isPaused_596bfe7eb1e6334852ec198b92c6c208;
    }

    public final boolean isPlaying() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->isPlaying()Z");
        boolean zSafedk_eg_isPlaying_4188f1955eeb18503c6481a8dfd617dd = safedk_eg_isPlaying_4188f1955eeb18503c6481a8dfd617dd();
        startTimeStats.stopMeasure("Lcom/my/target/eg;->isPlaying()Z");
        return zSafedk_eg_isPlaying_4188f1955eeb18503c6481a8dfd617dd;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->onClick(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->onClick(Landroid/view/View;)V");
            safedk_eg_onClick_2e31a1a31371910e07b5f9ae3e971520(view);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->onClick(Landroid/view/View;)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->onMeasure(II)V");
            safedk_eg_onMeasure_0c30d8b8f78f843e28fb8d6767ed8d40(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->onMeasure(II)V");
        }
    }

    public final void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->pause()V");
            safedk_eg_pause_a936e196766a020af8c021aeabe9588a();
            startTimeStats.stopMeasure("Lcom/my/target/eg;->pause()V");
        }
    }

    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->resume()V");
            safedk_eg_resume_b7eecf15ffbc48ecd428953638ab2bb2();
            startTimeStats.stopMeasure("Lcom/my/target/eg;->resume()V");
        }
    }

    public final void setImageClickable(boolean imageClickable) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->setImageClickable(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->setImageClickable(Z)V");
            safedk_eg_setImageClickable_66dbaa6eba75382020b02ee5ec04163d(imageClickable);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->setImageClickable(Z)V");
        }
    }

    public final void setInterstitialPromoViewListener(@Nullable ee.b interstitialPromoViewListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
            safedk_eg_setInterstitialPromoViewListener_7154d582664c8b1ccbfb451403fbc5b6(interstitialPromoViewListener);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        }
    }

    public final void setVideoListener(@Nullable cc.a videoListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;->setVideoListener(Lcom/my/target/cc$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eg;->setVideoListener(Lcom/my/target/cc$a;)V");
            safedk_eg_setVideoListener_f24bb90c3f61f899200bfde79f9ad303(videoListener);
            startTimeStats.stopMeasure("Lcom/my/target/eg;->setVideoListener(Lcom/my/target/cc$a;)V");
        }
    }

    static ee.b safedk_eg_a_62b8c832a605ac78f4cabeedb0d9e6a2(eg p0) {
        return p0.ad;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private eg(Context p1, cm p2, boolean p3, StartTimeStats p4) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eg;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/eg;-><init>(Landroid/content/Context;Lcom/my/target/cm;Z)V")) {
            return;
        }
        super(p1);
        this.aw = p2;
        this.aW = p3;
        this.bv = new bv(p1);
        this.bQ = new by(p1);
        this.bT = new FrameLayout(p1);
        cm.a(this.bT, 0, 868608760);
        this.bS = new fc(p1);
        this.bR = new a(this, (byte) 0);
    }

    public void safedk_eg_H_be8f5046fd610799c9d5646eae144985() {
        cm.a(this.bQ, "play_button");
        cm.a(this.bv, "media_image");
        cm.a(this.bS, "video_texture");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        this.bv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.bv.setAdjustViewBounds(true);
        this.bv.setLayoutParams(layoutParams);
        this.bS.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        fc fcVar = this.bS;
        if (fcVar != null) {
            addView(fcVar);
        }
        bv bvVar = this.bv;
        if (bvVar != null) {
            addView(bvVar);
        }
        by byVar = this.bQ;
        if (byVar != null) {
            addView(byVar);
        }
        FrameLayout frameLayout = this.bT;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if (frameLayout != null) {
            addView(frameLayout, layoutParams2);
        }
    }

    public void safedk_eg_b_9e777554cb4ddba278a3c5ff1043eb81(com.my.target.core.models.banners.h p0) {
        c(p0);
    }

    public void safedk_eg_setInterstitialPromoViewListener_7154d582664c8b1ccbfb451403fbc5b6(ee.b p0) {
        this.ad = p0;
        this.bS.setVideoListener(p0);
        this.bv.setOnClickListener(this.bR);
        this.bQ.setOnClickListener(this.bR);
        setOnClickListener(this.bR);
    }

    public boolean safedk_eg_isPlaying_4188f1955eeb18503c6481a8dfd617dd() {
        return this.bS.getVideoState() == 3;
    }

    public boolean safedk_eg_isPaused_596bfe7eb1e6334852ec198b92c6c208() {
        return this.bS.getVideoState() == 4;
    }

    public void safedk_eg_resume_b7eecf15ffbc48ecd428953638ab2bb2() {
        if (this.bU != null) {
            this.bS.resume();
            this.bv.setVisibility(8);
        }
        this.bQ.setVisibility(8);
    }

    public void safedk_eg_pause_a936e196766a020af8c021aeabe9588a() {
        this.bS.j(true);
        this.bQ.setVisibility(0);
        if (this.bS.getScreenShot() != null) {
            this.bv.setVisibility(0);
            this.bv.setImageBitmap(this.bS.getScreenShot());
        }
    }

    public void safedk_eg_setVideoListener_f24bb90c3f61f899200bfde79f9ad303(cc.a p0) {
        this.bS.setVideoListener(p0);
    }

    public void safedk_eg_e_f77f9cd232409fe811543e3b1b41c4a5(int p0) {
        if (p0 == 1) {
            this.bS.bl();
        } else if (p0 == 0) {
            this.bS.bj();
        } else {
            this.bS.bk();
        }
    }

    public void safedk_eg_setImageClickable_66dbaa6eba75382020b02ee5ec04163d(boolean p0) {
        if (p0) {
            this.bT.setOnClickListener(this);
        } else {
            this.bT.setOnClickListener(null);
            this.bT.setEnabled(false);
        }
    }

    public void safedk_eg_onClick_2e31a1a31371910e07b5f9ae3e971520(View p0) {
        if (this.ad != null) {
            this.ad.E();
        }
    }

    void safedk_eg_a_953356b2c8c28e1afe886abecb0542c7(com.my.target.core.models.banners.h p0, int p1) {
        int iN;
        if (p0.getVideoBanner() == null) {
            c(p0);
            return;
        }
        this.bT.setVisibility(8);
        aj<VideoData> videoBanner = p0.getVideoBanner();
        if (videoBanner != null) {
            this.bU = (VideoData) videoBanner.getMediaData();
            if (this.bU != null) {
                this.bW = this.bU.getWidth();
                this.bV = this.bU.getHeight();
                ImageData preview = videoBanner.getPreview();
                if (preview != null) {
                    this.bX = preview.getData();
                    this.bv.setImageBitmap(this.bX);
                } else {
                    ImageData image = p0.getImage();
                    if (image != null) {
                        this.bX = image.getData();
                        this.bv.setImageBitmap(this.bX);
                    }
                }
                if (p1 != 1) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                    layoutParams.addRule(13);
                    this.bQ.setLayoutParams(layoutParams);
                    ImageData playIcon = p0.getPlayIcon();
                    if (playIcon != null && playIcon.getData() != null) {
                        this.bQ.b(playIcon.getData(), true);
                        return;
                    }
                    if (this.aW) {
                        iN = this.aw.n(140);
                    } else {
                        iN = this.aw.n(96);
                    }
                    this.bQ.b(com.my.target.core.resources.b.getPlayIcon(iN), false);
                }
            }
        }
    }

    void safedk_eg_h_f35552d5e062f401c98424071cbb9400(boolean p0) {
        this.bS.k(true);
        this.bv.setVisibility(0);
        this.bv.setImageBitmap(this.bX);
        if (p0) {
            this.bQ.setVisibility(0);
            return;
        }
        this.bv.setOnClickListener(null);
        this.bQ.setOnClickListener(null);
        setOnClickListener(null);
    }

    void safedk_eg_I_917ae8b5fb439e68f441e5139252d626() {
        this.bQ.setVisibility(8);
        this.bv.setVisibility(8);
        if (this.bU != null) {
            this.bS.a(this.bU, true);
        }
    }

    protected void safedk_eg_onMeasure_0c30d8b8f78f843e28fb8d6767ed8d40(int p0, int p1) {
        int iRound;
        int iRound2;
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        int mode2 = View.MeasureSpec.getMode(p1);
        int size2 = View.MeasureSpec.getSize(p1);
        int i = mode == 0 ? Integer.MIN_VALUE : mode;
        if (mode2 == 0) {
            mode2 = Integer.MIN_VALUE;
        }
        if (this.bV == 0 || this.bW == 0) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(0, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 1073741824));
            return;
        }
        float f = this.bW / this.bV;
        float f2 = 0.0f;
        if (size2 != 0) {
            f2 = size / size2;
        }
        if (i == 1073741824 && mode2 == 1073741824) {
            iRound = size;
            iRound2 = size2;
        } else if (i == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            if (f < f2) {
                iRound = Math.round(size2 * f);
                if (size <= 0 || iRound <= size) {
                    iRound2 = size2;
                } else {
                    iRound = size;
                    iRound2 = Math.round(size / f);
                }
            } else {
                int iRound3 = Math.round(size / f);
                if (size2 <= 0 || iRound3 <= size2) {
                    iRound = size;
                    iRound2 = iRound3;
                } else {
                    iRound = Math.round(size2 * f);
                    iRound2 = size2;
                }
            }
        } else if (i == Integer.MIN_VALUE && mode2 == 1073741824) {
            iRound = Math.round(size2 * f);
            if (size <= 0 || iRound <= size) {
                iRound2 = size2;
            } else {
                iRound = size;
                iRound2 = Math.round(size / f);
            }
        } else if (i == 1073741824 && mode2 == Integer.MIN_VALUE) {
            int iRound4 = Math.round(size / f);
            if (size2 <= 0 || iRound4 <= size2) {
                iRound = size;
                iRound2 = iRound4;
            } else {
                iRound = Math.round(size2 * f);
                iRound2 = size2;
            }
        } else {
            iRound = 0;
            iRound2 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824));
    }

    private void safedk_eg_c_ee9e9a225c0e8d0eebd3570664f54f21(com.my.target.core.models.banners.h p0) {
        this.bT.setVisibility(0);
        setOnClickListener(null);
        this.bQ.setVisibility(8);
        ImageData image = p0.getImage();
        if (image != null && image.getData() != null) {
            this.bW = image.getWidth();
            this.bV = image.getHeight();
            if (this.bW == 0 || this.bV == 0) {
                this.bW = image.getData().getWidth();
                this.bV = image.getData().getHeight();
            }
            this.bv.setImageBitmap(image.getData());
            this.bv.setClickable(false);
        }
    }

    /* JADX INFO: compiled from: PromoMediaAdView.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class a implements View.OnClickListener {
        private a() {
        }

        /* synthetic */ a(eg egVar, byte b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (eg.a(eg.this) != null) {
                if (!eg.this.isPlaying() && !eg.this.isPaused()) {
                    eg.a(eg.this).onPlayClicked();
                } else if (!eg.this.isPaused()) {
                    eg.a(eg.this).onPauseClicked();
                } else {
                    eg.a(eg.this).D();
                }
            }
        }
    }
}
