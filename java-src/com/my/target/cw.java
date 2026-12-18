package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mopub.mobileads.resource.DrawableConstants;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.my.target.nativeads.views.MediaAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: VideoDialogView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cw extends ViewGroup {
    private static final int SOUND_BUTTON_ID = 0;
    private static final int TITLE_ID = 0;
    private static final int ab = 0;
    private static final int ac = 0;
    private static final int ad = 0;
    private static final int ae = 0;
    private static final int af = 0;
    private static final int ag = 0;
    private static final int ah = 0;
    private static final int ai = 0;
    private static final int aj = 0;

    @Nullable
    private final Bitmap aA;
    private int aB;
    private final int aC;
    private boolean aD;

    @Nullable
    private String aE;

    @Nullable
    private d aF;

    @NonNull
    private final TextView ak;

    @NonNull
    private final ca al;

    @NonNull
    private final Button am;

    @NonNull
    private final LinearLayout an;

    @NonNull
    private final TextView ao;

    @NonNull
    private final FrameLayout ap;

    @NonNull
    private final TextView aq;

    @NonNull
    private final cx ar;

    @NonNull
    private final by as;

    @NonNull
    private final cu at;

    @NonNull
    private final cu au;

    @NonNull
    private final cu av;

    @NonNull
    private final Runnable aw;

    @NonNull
    private final c ax;

    @NonNull
    private final View.OnClickListener ay;

    @Nullable
    private final Bitmap az;

    @NonNull
    private final Button ctaButton;

    @NonNull
    private final MediaAdView mediaAdView;
    private final int padding;

    @NonNull
    private final cm uiUtils;

    /* JADX INFO: compiled from: VideoDialogView.java */
    public interface d {
        void a(View view);

        void k();

        void l();

        void m();

        void onPauseClicked();

        void onPlayClicked();
    }

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;-><clinit>()V");
            safedk_cw_clinit_57e71e09308a365a7c231404e17ec508();
            startTimeStats.stopMeasure("Lcom/my/target/cw;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cw(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cw;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ int E() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->E()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->E()I");
        int iSafedk_cw_E_47cc6bdf97d05f5c9ab92d3bb7bee1b0 = safedk_cw_E_47cc6bdf97d05f5c9ab92d3bb7bee1b0();
        startTimeStats.stopMeasure("Lcom/my/target/cw;->E()I");
        return iSafedk_cw_E_47cc6bdf97d05f5c9ab92d3bb7bee1b0;
    }

    static /* synthetic */ int F() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->F()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->F()I");
        int iSafedk_cw_F_b927ee1cddb8dac077d437c7d276c952 = safedk_cw_F_b927ee1cddb8dac077d437c7d276c952();
        startTimeStats.stopMeasure("Lcom/my/target/cw;->F()I");
        return iSafedk_cw_F_b927ee1cddb8dac077d437c7d276c952;
    }

    static /* synthetic */ int G() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->G()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->G()I");
        int iSafedk_cw_G_8d9319f83cb70237ff25f7eaa0dcf06a = safedk_cw_G_8d9319f83cb70237ff25f7eaa0dcf06a();
        startTimeStats.stopMeasure("Lcom/my/target/cw;->G()I");
        return iSafedk_cw_G_8d9319f83cb70237ff25f7eaa0dcf06a;
    }

    static /* synthetic */ int H() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->H()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->H()I");
        int iSafedk_cw_H_a763b3ba936ea10186b01a20c845ddd9 = safedk_cw_H_a763b3ba936ea10186b01a20c845ddd9();
        startTimeStats.stopMeasure("Lcom/my/target/cw;->H()I");
        return iSafedk_cw_H_a763b3ba936ea10186b01a20c845ddd9;
    }

    static /* synthetic */ int I() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->I()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->I()I");
        int iSafedk_cw_I_6406657c96d23406c91c25ae293ac6c3 = safedk_cw_I_6406657c96d23406c91c25ae293ac6c3();
        startTimeStats.stopMeasure("Lcom/my/target/cw;->I()I");
        return iSafedk_cw_I_6406657c96d23406c91c25ae293ac6c3;
    }

    static /* synthetic */ int J() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->J()I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->J()I");
        int iSafedk_cw_J_33aca43511ef31794f2b840bd5e71512 = safedk_cw_J_33aca43511ef31794f2b840bd5e71512();
        startTimeStats.stopMeasure("Lcom/my/target/cw;->J()I");
        return iSafedk_cw_J_33aca43511ef31794f2b840bd5e71512;
    }

    static /* synthetic */ d a(cw cwVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->a(Lcom/my/target/cw;)Lcom/my/target/cw$d;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->a(Lcom/my/target/cw;)Lcom/my/target/cw$d;");
        d dVarSafedk_cw_a_070276acf2604eb2e51177212399391c = safedk_cw_a_070276acf2604eb2e51177212399391c(cwVar);
        startTimeStats.stopMeasure("Lcom/my/target/cw;->a(Lcom/my/target/cw;)Lcom/my/target/cw$d;");
        return dVarSafedk_cw_a_070276acf2604eb2e51177212399391c;
    }

    static /* synthetic */ int b(cw cwVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->b(Lcom/my/target/cw;)I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->b(Lcom/my/target/cw;)I");
        int iSafedk_cw_b_3e568c56d929a868576eb3e17eb42c35 = safedk_cw_b_3e568c56d929a868576eb3e17eb42c35(cwVar);
        startTimeStats.stopMeasure("Lcom/my/target/cw;->b(Lcom/my/target/cw;)I");
        return iSafedk_cw_b_3e568c56d929a868576eb3e17eb42c35;
    }

    static /* synthetic */ void c(cw cwVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->c(Lcom/my/target/cw;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->c(Lcom/my/target/cw;)V");
            safedk_cw_c_cfb364d03b9ad834f0c3e2dca7bd26f7(cwVar);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->c(Lcom/my/target/cw;)V");
        }
    }

    static /* synthetic */ Runnable d(cw cwVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->d(Lcom/my/target/cw;)Ljava/lang/Runnable;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Runnable) DexBridge.generateEmptyObject("Ljava/lang/Runnable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->d(Lcom/my/target/cw;)Ljava/lang/Runnable;");
        Runnable runnableSafedk_cw_d_e71b7a3b27d5c29e3a98c9e407d93492 = safedk_cw_d_e71b7a3b27d5c29e3a98c9e407d93492(cwVar);
        startTimeStats.stopMeasure("Lcom/my/target/cw;->d(Lcom/my/target/cw;)Ljava/lang/Runnable;");
        return runnableSafedk_cw_d_e71b7a3b27d5c29e3a98c9e407d93492;
    }

    static /* synthetic */ void e(cw cwVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->e(Lcom/my/target/cw;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->e(Lcom/my/target/cw;)V");
            safedk_cw_e_b29201975d12434021721063a44a2ce8(cwVar);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->e(Lcom/my/target/cw;)V");
        }
    }

    public final void A() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->A()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->A()V");
            safedk_cw_A_27c0d03d7c4bb4307612d466cf9d6887();
            startTimeStats.stopMeasure("Lcom/my/target/cw;->A()V");
        }
    }

    public final void B() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->B()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->B()V");
            safedk_cw_B_b8335333d8402a124fb0d58fc6f363ef();
            startTimeStats.stopMeasure("Lcom/my/target/cw;->B()V");
        }
    }

    public final void C() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->C()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->C()V");
            safedk_cw_C_b7ef2a026414f5b3ee015a8db5b0e2cc();
            startTimeStats.stopMeasure("Lcom/my/target/cw;->C()V");
        }
    }

    public final void D() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->D()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->D()V");
            safedk_cw_D_8b6e6c2071672ceeb197f5eeb847481c();
            startTimeStats.stopMeasure("Lcom/my/target/cw;->D()V");
        }
    }

    public final void a(@NonNull com.my.target.core.models.banners.a aVar, @NonNull VideoData videoData) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->a(Lcom/my/target/core/models/banners/a;Lcom/my/target/common/models/VideoData;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->a(Lcom/my/target/core/models/banners/a;Lcom/my/target/common/models/VideoData;)V");
            safedk_cw_a_6a2b9ffd02ba6a5695f4f58fb0014ae9(aVar, videoData);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->a(Lcom/my/target/core/models/banners/a;Lcom/my/target/common/models/VideoData;)V");
        }
    }

    public final void b(float progress, float videoBannerDuration) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->b(FF)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->b(FF)V");
            safedk_cw_b_2bc3cbad5b9b26bead54ab618f17791c(progress, videoBannerDuration);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->b(FF)V");
        }
    }

    public final void b(@NonNull cv cvVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->b(Lcom/my/target/cv;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->b(Lcom/my/target/cv;)V");
            safedk_cw_b_07e0b9066845ef2f8e9e072681d5003c(cvVar);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->b(Lcom/my/target/cv;)V");
        }
    }

    public final void c(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->c(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->c(Z)V");
            safedk_cw_c_405b3259dd0e3be738c1fdb5cbb6e23c(z);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->c(Z)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int l, int t, int r, int b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->onLayout(ZIIII)V");
            safedk_cw_onLayout_1881d553f0ffa602c666d55d3e8fc132(z, l, t, r, b2);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->onMeasure(II)V");
            safedk_cw_onMeasure_09747645b5248f4f8f31dc3a9ae6e8fc(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->onMeasure(II)V");
        }
    }

    public final void setVideoDialogViewListener(@Nullable d videoDialogViewListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->setVideoDialogViewListener(Lcom/my/target/cw$d;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->setVideoDialogViewListener(Lcom/my/target/cw$d;)V");
            safedk_cw_setVideoDialogViewListener_773c49d63c04d1a540d830a8a24a9803(videoDialogViewListener);
            startTimeStats.stopMeasure("Lcom/my/target/cw;->setVideoDialogViewListener(Lcom/my/target/cw$d;)V");
        }
    }

    public final void z() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;->z()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cw;->z()V");
            safedk_cw_z_b73f680de1dce9c4b0b1cbdd1e0bb359();
            startTimeStats.stopMeasure("Lcom/my/target/cw;->z()V");
        }
    }

    static int safedk_cw_E_47cc6bdf97d05f5c9ab92d3bb7bee1b0() {
        return ac;
    }

    static int safedk_cw_F_b927ee1cddb8dac077d437c7d276c952() {
        return ad;
    }

    static int safedk_cw_G_8d9319f83cb70237ff25f7eaa0dcf06a() {
        return af;
    }

    static int safedk_cw_H_a763b3ba936ea10186b01a20c845ddd9() {
        return ae;
    }

    static int safedk_cw_I_6406657c96d23406c91c25ae293ac6c3() {
        return ab;
    }

    static int safedk_cw_J_33aca43511ef31794f2b840bd5e71512() {
        return SOUND_BUTTON_ID;
    }

    static d safedk_cw_a_070276acf2604eb2e51177212399391c(cw p0) {
        return p0.aF;
    }

    static int safedk_cw_b_3e568c56d929a868576eb3e17eb42c35(cw p0) {
        return p0.aB;
    }

    static Runnable safedk_cw_d_e71b7a3b27d5c29e3a98c9e407d93492(cw p0) {
        return p0.aw;
    }

    static void safedk_cw_clinit_57e71e09308a365a7c231404e17ec508() {
        ab = cm.bE();
        ac = cm.bE();
        ad = cm.bE();
        ae = cm.bE();
        af = cm.bE();
        ag = cm.bE();
        TITLE_ID = cm.bE();
        ah = cm.bE();
        ai = cm.bE();
        SOUND_BUTTON_ID = cm.bE();
        aj = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cw(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cw;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cw;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        byte b2 = 0;
        super(p1);
        this.am = new Button(p1);
        this.ak = new TextView(p1);
        this.al = new ca(p1);
        this.ctaButton = new Button(p1);
        this.ao = new TextView(p1);
        this.ap = new FrameLayout(p1);
        this.at = new cu(p1);
        this.au = new cu(p1);
        this.av = new cu(p1);
        this.aq = new TextView(p1);
        this.mediaAdView = new MediaAdView(p1);
        this.ar = new cx(p1);
        this.as = new by(p1);
        this.an = new LinearLayout(p1);
        this.uiUtils = cm.x(p1);
        this.aw = new b(this, b2);
        this.ax = new c(this, b2);
        this.ay = new a(this, b2);
        this.az = com.my.target.core.resources.a.getVolumeOnIcon(this.uiUtils.n(28));
        this.aA = com.my.target.core.resources.a.getVolumeOffIcon(this.uiUtils.n(28));
        cm.a(this.am, "dismiss_button");
        cm.a(this.ak, "title_text");
        cm.a(this.al, "stars_view");
        cm.a(this.ctaButton, "cta_button");
        cm.a(this.ao, "replay_text");
        cm.a(this.ap, "shadow");
        cm.a(this.at, "pause_button");
        cm.a(this.au, "play_button");
        cm.a(this.av, "replay_button");
        cm.a(this.aq, "domain_text");
        cm.a(this.mediaAdView, "media_view");
        cm.a(this.ar, "video_progress_wheel");
        cm.a(this.as, "sound_button");
        this.aC = this.uiUtils.n(28);
        this.padding = this.uiUtils.n(16);
        setBackgroundColor(-16777216);
        int i = this.padding;
        this.as.setId(SOUND_BUTTON_ID);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13, -1);
        this.mediaAdView.setLayoutParams(layoutParams);
        this.mediaAdView.setId(ai);
        this.mediaAdView.setOnClickListener(this.ax);
        this.mediaAdView.setBackgroundColor(-16777216);
        this.ap.setBackgroundColor(-1728053248);
        this.ap.setVisibility(8);
        this.am.setId(ab);
        this.am.setTextSize(2, 16.0f);
        this.am.setTransformationMethod(null);
        this.am.setEllipsize(TextUtils.TruncateAt.END);
        this.am.setMaxLines(2);
        this.am.setPadding(i, i, i, i);
        this.am.setTextColor(-1);
        cm.a(this.am, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.uiUtils.n(1), this.uiUtils.n(4));
        this.ak.setId(TITLE_ID);
        this.ak.setMaxLines(2);
        this.ak.setEllipsize(TextUtils.TruncateAt.END);
        this.ak.setTextSize(2, 18.0f);
        this.ak.setTextColor(-1);
        cm.a(this.ctaButton, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.uiUtils.n(1), this.uiUtils.n(4));
        this.ctaButton.setId(ac);
        this.ctaButton.setTextColor(-1);
        this.ctaButton.setTransformationMethod(null);
        this.ctaButton.setGravity(1);
        this.ctaButton.setTextSize(2, 16.0f);
        this.ctaButton.setMinimumWidth(this.uiUtils.n(100));
        this.ctaButton.setPadding(i, i, i, i);
        this.ak.setShadowLayer(this.uiUtils.n(1), this.uiUtils.n(1), this.uiUtils.n(1), -16777216);
        this.aq.setId(ah);
        this.aq.setTextColor(-3355444);
        this.aq.setMaxEms(10);
        this.aq.setShadowLayer(this.uiUtils.n(1), this.uiUtils.n(1), this.uiUtils.n(1), -16777216);
        this.an.setId(ad);
        this.an.setOnClickListener(this.ay);
        this.an.setGravity(17);
        this.an.setVisibility(8);
        this.an.setPadding(this.uiUtils.n(8), 0, this.uiUtils.n(8), 0);
        this.ao.setSingleLine();
        this.ao.setEllipsize(TextUtils.TruncateAt.END);
        this.ao.setTypeface(this.ao.getTypeface(), 1);
        this.ao.setTextColor(-1);
        this.ao.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = this.uiUtils.n(4);
        this.av.setPadding(this.uiUtils.n(16), this.uiUtils.n(16), this.uiUtils.n(16), this.uiUtils.n(16));
        this.at.setId(af);
        this.at.setOnClickListener(this.ay);
        this.at.setVisibility(8);
        this.at.setPadding(this.uiUtils.n(16), this.uiUtils.n(16), this.uiUtils.n(16), this.uiUtils.n(16));
        this.au.setId(ae);
        this.au.setOnClickListener(this.ay);
        this.au.setVisibility(8);
        this.au.setPadding(this.uiUtils.n(16), this.uiUtils.n(16), this.uiUtils.n(16), this.uiUtils.n(16));
        this.ap.setId(aj);
        Context context = getContext();
        byte[] bArrDecode = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAABmJLR0QA/wD/AP+gvaeTAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAB3RJTUUH4AMXCy8fw79+rQAAAhVJREFUeNrt2y9IXlEYx3H3ooIiiCAIC4JgMRgsCyaLwWaxLK0srZhWVtYWVtYWlpYMNsvK0sKKRTANBivDIIggIiLiZ+URDncHFgzbznN+8d77nvPwvec99zz/xsa6uv4oPMWjzADgK55kBnCvj3icGQBc4hWmsgK41w/sZAPwswLiC9ayAJjGa1wNrt/hAxaaBlBcW8ReZTVc4CUmmwZQ3FvHYQXEd2w3DyDuj/AMJxUQn7HaNIDiuRm8wfUAwi3eY75pAMXzS9ivrIZz7GKiaQDF7zZwVAHxDVvNAyj2h+c4rYD4hJWmARRjzOItbir7wzvMNQ2gGGsZB5XVcIYXGG8aQDHmJo4rII6x2TyAGHc83vpZBcQBlpsGUIw/F/vA7QDCTewbs00DKOZZiS/DUKfxJRk1DaCYbyvOCkMdYaN5ADHnRJwazysg9rHUNIBi7vnwI4b7w3X4HTNNAyhsWA3PcqiT8ERHTQMobNmOWMNQh1hvHkDYMxlRp4sKiD0sNg2gsGsh4pB3AwhXEbecbhpAYd9aRKZVItgPT+v96wAKO3ciVzHUw9J6/wuAsHUqslaXFRC/pfVGY139L9A3wf4Z7AehfhTuzlB3h3tApIfE/jqAtEHRtGHx1ImRtKmxtMnRtOnx1AUSaUtk0hZJpS2TS10ombZUNm2xdPpy+d4w0VtmetNU2ra51I2TuVtnuxrWL/YiKQ6CN9uRAAAAAElFTkSuQmCC", 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = 420;
        options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
        if (bitmapDecodeByteArray != null) {
            this.au.setImageBitmap(bitmapDecodeByteArray);
        }
        Context context2 = getContext();
        byte[] bArrDecode2 = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAABmJLR0QA/wD/AP+gvaeTAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAB3RJTUUH4AMXCjITNKc0rQAAAJFJREFUeNrt2tENgCAMQEEwLuD+QzpC3cBURWLsvV+JNRfhi9YkSSpbP3sYETF0WO89s27m3KX6H1AeYL2wdrs5Y3/4ja/OTZ8B2f074h0z5zoDAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA/lr6rvDoK+xfmWsLNEmSVLUD47EiX/OuE8UAAAAASUVORK5CYII=", 0);
        BitmapFactory.Options options2 = new BitmapFactory.Options();
        options2.inDensity = 420;
        options2.inTargetDensity = context2.getResources().getDisplayMetrics().densityDpi;
        Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArrDecode2, 0, bArrDecode2.length, options2);
        if (bitmapDecodeByteArray2 != null) {
            this.at.setImageBitmap(bitmapDecodeByteArray2);
        }
        cm.a(this.at, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.uiUtils.n(1), this.uiUtils.n(4));
        cm.a(this.au, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.uiUtils.n(1), this.uiUtils.n(4));
        cm.a(this.av, DrawableConstants.TRANSPARENT_GRAY, -1, -1, this.uiUtils.n(1), this.uiUtils.n(4));
        this.al.setStarSize(this.uiUtils.n(12));
        this.ar.setId(ag);
        this.ar.setVisibility(8);
        MediaAdView mediaAdView = this.mediaAdView;
        if (mediaAdView != null) {
            addView(mediaAdView);
        }
        FrameLayout frameLayout = this.ap;
        if (frameLayout != null) {
            addView(frameLayout);
        }
        by byVar = this.as;
        if (byVar != null) {
            addView(byVar);
        }
        Button button = this.am;
        if (button != null) {
            addView(button);
        }
        cx cxVar = this.ar;
        if (cxVar != null) {
            addView(cxVar);
        }
        LinearLayout linearLayout = this.an;
        if (linearLayout != null) {
            addView(linearLayout);
        }
        cu cuVar = this.at;
        if (cuVar != null) {
            addView(cuVar);
        }
        cu cuVar2 = this.au;
        if (cuVar2 != null) {
            addView(cuVar2);
        }
        ca caVar = this.al;
        if (caVar != null) {
            addView(caVar);
        }
        TextView textView = this.aq;
        if (textView != null) {
            addView(textView);
        }
        Button button2 = this.ctaButton;
        if (button2 != null) {
            addView(button2);
        }
        TextView textView2 = this.ak;
        if (textView2 != null) {
            addView(textView2);
        }
        LinearLayout linearLayout2 = this.an;
        cu cuVar3 = this.av;
        if (cuVar3 != null) {
            linearLayout2.addView(cuVar3);
        }
        LinearLayout linearLayout3 = this.an;
        TextView textView3 = this.ao;
        if (textView3 != null) {
            linearLayout3.addView(textView3, layoutParams2);
        }
        this.ctaButton.setOnClickListener(this.ay);
        this.am.setOnClickListener(this.ay);
        this.as.setOnClickListener(this.ay);
    }

    public void safedk_cw_a_6a2b9ffd02ba6a5695f4f58fb0014ae9(com.my.target.core.models.banners.a p0, VideoData p1) {
        aj<VideoData> videoBanner = p0.getVideoBanner();
        if (videoBanner != null) {
            this.ar.setMax(p0.getDuration());
            this.aD = videoBanner.isAllowReplay();
            this.ctaButton.setText(p0.getCtaText());
            this.ak.setText(p0.getTitle());
            if ("store".equals(p0.getNavigationType())) {
                this.aq.setVisibility(8);
                if (p0.getVotes() != 0 && p0.getRating() > 0.0f) {
                    this.al.setVisibility(0);
                    this.al.setRating(p0.getRating());
                } else {
                    this.al.setVisibility(8);
                }
            } else {
                this.al.setVisibility(8);
                this.aq.setVisibility(0);
                this.aq.setText(p0.getDomain());
            }
            this.aE = videoBanner.getCloseActionText();
            this.am.setText(this.aE);
            this.ao.setText(videoBanner.getReplayActionText());
            Context context = getContext();
            byte[] bArrDecode = Base64.decode("iVBORw0KGgoAAAANSUhEUgAAAEAAAABACAYAAACqaXHeAAAABmJLR0QA/wD/AP+gvaeTAAAACXBIWXMAAAsTAAALEwEAmpwYAAAAB3RJTUUH4AMXCjM59gfMOgAAA59JREFUeNrtmkloFEEUhl/N6KgxriiJOHEXF4gENYlgRFA8uyAoCNGggl68CCJ6EQx6cCFqUFzABQQRMYh4EfSi4IJbiFERQVxRgxuRMWri5yE1UBY9yWh6Znq6+z+96a6ZV/8/tbz3qkRChAgRwiMAFgJngWgQyVcDHXTiFKCCRH4Df6MFKAkK+W0W+VfAxCAQV8A+i/wTIB4E8lHgpEX+LjA8COQHAM8t8o3ATKC338kXA59IjXbgEVAPLAb6+k2AHRbhVrrGV+AwMNVPIpx3INncjRi/gTPAWL+IcMIieBGIAXFgGXAU+OggRALY7ItIEdhvkTsNRIz3MWCp3h1sXAGK/RAHnLKIHUzRdgnwwmr7Epjsh3jggkWsNkXbQuC4Q8g8Ld9F6ANctYht7KL9GiNpAnib94ujDo5uaUIdwMo00uafhghNQL98F2EYcA9YlGb75daoOeqHnSHyj+23WyLMC1oRJQpct7LJXkETYSrwyxBhlQQNwAFrFKigCTDK2hXmBnEUnDMEOBZEARYaArwLogAF1jRIq4YQ8YsASqmEiNw2HpUHSgCNB4Y9KYgCPDXs8UEU4LNhF6bzhW7DRmCEiFTqjx+VUtc8LECrYfd3RQA9lxq03SgiZR4WIGbYv9yaAt8Me5DHp8DAFP3ukQDvDTvu8WxrnGG/dUUApdQrEUkYU2a8hwWYnGJH6PEu0GzYczwaCSoRqTIeNbkpwFXDnu/Rf79URJKnyz9E5Kab6i4wYuxvQKEHR8BO8+DE7R+PAu8MB6s9Rj4GvDH6tzYTTvZaVZeIhwSoMfr2HRiUCSd21aXGI+T7WRcu6jLp7Ijh6AMw1AMCmKXxtozeLgOKgC+Gw4ZcFiCB2fpWSRLbsuF0nXUYsSlH5EfqE+IknmblSo0+1m6wRKjOMvnB+jzQHPpl2ezAEOCx0YEOYH2WfMct8rlZkIES4LXVkXqgTwZ9Vjn43JrLFXgC8Mzq0H2g0mU/BTrSa7d8bfHCPlwE3HC41XWyp9fbdIS3Tt8fxprzq7wUivYGdmnithCXgRXpxgw67K4A9ljhdxKPgVK3+q5cFqJcRA6JyAyn1zpFfaBz9RZdtYnpStNonc/PEpEhDt9vE5FaEdmtlPrh2YoEEAEWpbje9j9o1aNrhOQbgOlAncNC2R0SwCVgZaZTb5VFMUpEpEJEpojIGBEZLJ21+zbpLGe3iMgTEXkoIneUUj8lRIgQIUKECJFJ/AEepzU1TSID5QAAAABJRU5ErkJggg==", 0);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inDensity = 420;
            options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
            if (bitmapDecodeByteArray != null) {
                this.av.setImageBitmap(bitmapDecodeByteArray);
            }
            this.mediaAdView.setPlaceHolderDimension(p1.getWidth(), p1.getHeight());
            ImageData image = p0.getImage();
            if (image != null) {
                this.mediaAdView.getImageView().setImageBitmap(image.getBitmap());
            }
        }
    }

    public void safedk_cw_setVideoDialogViewListener_773c49d63c04d1a540d830a8a24a9803(d p0) {
        this.aF = p0;
    }

    public void safedk_cw_b_07e0b9066845ef2f8e9e072681d5003c(cv p0) {
        MediaAdView mediaAdView = this.mediaAdView;
        if (p0 != null) {
            mediaAdView.addView(p0, 0);
        }
    }

    public void safedk_cw_b_2bc3cbad5b9b26bead54ab618f17791c(float p0, float p1) {
        if (this.ar.getVisibility() != 0) {
            this.ar.setVisibility(0);
        }
        this.ar.setProgress(p0 / p1);
        this.ar.setDigit((int) Math.ceil(p1 - p0));
    }

    public void safedk_cw_z_b73f680de1dce9c4b0b1cbdd1e0bb359() {
        if (this.aB != 4) {
            this.aB = 4;
            this.mediaAdView.getImageView().setVisibility(0);
            this.mediaAdView.getProgressBarView().setVisibility(8);
            if (this.aD) {
                this.an.setVisibility(0);
                this.ap.setVisibility(0);
            }
            this.au.setVisibility(8);
            this.at.setVisibility(8);
            this.ar.setVisibility(8);
        }
    }

    public void safedk_cw_A_27c0d03d7c4bb4307612d466cf9d6887() {
        if (this.aB != 3) {
            this.aB = 3;
            this.mediaAdView.getImageView().setVisibility(8);
            this.mediaAdView.getProgressBarView().setVisibility(0);
            this.an.setVisibility(8);
            this.au.setVisibility(8);
            this.at.setVisibility(8);
            this.ap.setVisibility(8);
        }
    }

    public void safedk_cw_B_b8335333d8402a124fb0d58fc6f363ef() {
        if (this.aB != 1) {
            this.aB = 1;
            this.mediaAdView.getImageView().setVisibility(8);
            this.mediaAdView.getProgressBarView().setVisibility(8);
            this.an.setVisibility(8);
            this.au.setVisibility(0);
            this.at.setVisibility(8);
            this.ap.setVisibility(0);
        }
    }

    public void safedk_cw_C_b7ef2a026414f5b3ee015a8db5b0e2cc() {
        if (this.aB != 0 && this.aB != 2) {
            this.aB = 0;
            this.mediaAdView.getImageView().setVisibility(8);
            this.mediaAdView.getProgressBarView().setVisibility(8);
            this.an.setVisibility(8);
            this.au.setVisibility(8);
            if (this.aB != 2) {
                this.at.setVisibility(8);
            }
        }
    }

    public void safedk_cw_c_405b3259dd0e3be738c1fdb5cbb6e23c(boolean p0) {
        if (p0) {
            this.as.b(this.aA, false);
            this.as.setContentDescription("sound off");
        } else {
            this.as.b(this.az, false);
            this.as.setContentDescription("sound on");
        }
    }

    public void safedk_cw_D_8b6e6c2071672ceeb197f5eeb847481c() {
        this.mediaAdView.getImageView().setVisibility(0);
    }

    protected void safedk_cw_onMeasure_09747645b5248f4f8f31dc3a9ae6e8fc(int p0, int p1) {
        this.as.measure(View.MeasureSpec.makeMeasureSpec(this.aC, 1073741824), View.MeasureSpec.makeMeasureSpec(this.aC, 1073741824));
        this.ar.measure(View.MeasureSpec.makeMeasureSpec(this.aC, 1073741824), View.MeasureSpec.makeMeasureSpec(this.aC, 1073741824));
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1);
        this.mediaAdView.measure(View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(size2, Integer.MIN_VALUE));
        int i = size - (this.padding << 1);
        int i2 = size2 - (this.padding << 1);
        this.am.measure(View.MeasureSpec.makeMeasureSpec(i / 2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.at.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.au.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.an.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.al.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.ap.measure(View.MeasureSpec.makeMeasureSpec(this.mediaAdView.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(this.mediaAdView.getMeasuredHeight(), 1073741824));
        this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.ak.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        this.aq.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
        if (size > size2) {
            int measuredWidth = this.ctaButton.getMeasuredWidth();
            int measuredWidth2 = this.ak.getMeasuredWidth();
            if (measuredWidth + measuredWidth2 + this.ar.getMeasuredWidth() + Math.max(this.al.getMeasuredWidth(), this.aq.getMeasuredWidth()) + (this.padding * 3) > i) {
                int measuredWidth3 = (i - this.ar.getMeasuredWidth()) - (this.padding * 3);
                this.ctaButton.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                this.al.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                this.aq.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth3 / 3, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
                this.ak.measure(View.MeasureSpec.makeMeasureSpec(((measuredWidth3 - this.ctaButton.getMeasuredWidth()) - this.aq.getMeasuredWidth()) - this.al.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE));
            }
        }
        setMeasuredDimension(size, size2);
    }

    protected void safedk_cw_onLayout_1881d553f0ffa602c666d55d3e8fc132(boolean p0, int p1, int p2, int p3, int p4) {
        int i = p3 - p1;
        int i2 = p4 - p2;
        int measuredWidth = this.mediaAdView.getMeasuredWidth();
        int measuredHeight = this.mediaAdView.getMeasuredHeight();
        int i3 = (i - measuredWidth) >> 1;
        int i4 = (i2 - measuredHeight) >> 1;
        this.mediaAdView.layout(i3, i4, measuredWidth + i3, measuredHeight + i4);
        this.ap.layout(this.mediaAdView.getLeft(), this.mediaAdView.getTop(), this.mediaAdView.getRight(), this.mediaAdView.getBottom());
        int measuredWidth2 = this.au.getMeasuredWidth();
        int measuredHeight2 = this.au.getMeasuredHeight();
        this.au.layout((p3 >> 1) - (measuredWidth2 >> 1), (p4 >> 1) - (measuredHeight2 >> 1), (measuredWidth2 >> 1) + (p3 >> 1), (measuredHeight2 >> 1) + (p4 >> 1));
        int measuredWidth3 = this.at.getMeasuredWidth();
        int measuredHeight3 = this.at.getMeasuredHeight();
        this.at.layout((p3 >> 1) - (measuredWidth3 >> 1), (p4 >> 1) - (measuredHeight3 >> 1), (measuredWidth3 >> 1) + (p3 >> 1), (measuredHeight3 >> 1) + (p4 >> 1));
        int measuredWidth4 = this.an.getMeasuredWidth();
        int measuredHeight4 = this.an.getMeasuredHeight();
        this.an.layout((p3 >> 1) - (measuredWidth4 >> 1), (p4 >> 1) - (measuredHeight4 >> 1), (measuredWidth4 >> 1) + (p3 >> 1), (measuredHeight4 >> 1) + (p4 >> 1));
        this.am.layout(this.padding, this.padding, this.padding + this.am.getMeasuredWidth(), this.padding + this.am.getMeasuredHeight());
        if (i > i2) {
            int iMax = Math.max(this.ctaButton.getMeasuredHeight(), Math.max(this.ak.getMeasuredHeight(), this.al.getMeasuredHeight()));
            this.ctaButton.layout((i - this.padding) - this.ctaButton.getMeasuredWidth(), ((i2 - this.padding) - this.ctaButton.getMeasuredHeight()) - ((iMax - this.ctaButton.getMeasuredHeight()) >> 1), i - this.padding, (i2 - this.padding) - ((iMax - this.ctaButton.getMeasuredHeight()) >> 1));
            this.as.layout((this.ctaButton.getRight() - this.as.getMeasuredWidth()) + this.as.getPadding(), (((this.mediaAdView.getBottom() - (this.padding << 1)) - this.as.getMeasuredHeight()) - iMax) + this.as.getPadding(), this.ctaButton.getRight() + this.as.getPadding(), ((this.mediaAdView.getBottom() - (this.padding << 1)) - iMax) + this.as.getPadding());
            this.al.layout((this.ctaButton.getLeft() - this.padding) - this.al.getMeasuredWidth(), ((i2 - this.padding) - this.al.getMeasuredHeight()) - ((iMax - this.al.getMeasuredHeight()) >> 1), this.ctaButton.getLeft() - this.padding, (i2 - this.padding) - ((iMax - this.al.getMeasuredHeight()) >> 1));
            this.aq.layout((this.ctaButton.getLeft() - this.padding) - this.aq.getMeasuredWidth(), ((i2 - this.padding) - this.aq.getMeasuredHeight()) - ((iMax - this.aq.getMeasuredHeight()) >> 1), this.ctaButton.getLeft() - this.padding, (i2 - this.padding) - ((iMax - this.aq.getMeasuredHeight()) >> 1));
            int iMin = Math.min(this.al.getLeft(), this.aq.getLeft());
            this.ak.layout((iMin - this.padding) - this.ak.getMeasuredWidth(), ((i2 - this.padding) - this.ak.getMeasuredHeight()) - ((iMax - this.ak.getMeasuredHeight()) >> 1), iMin - this.padding, (i2 - this.padding) - ((iMax - this.ak.getMeasuredHeight()) >> 1));
            this.ar.layout(this.padding, ((i2 - this.padding) - this.ar.getMeasuredHeight()) - ((iMax - this.ar.getMeasuredHeight()) >> 1), this.padding + this.ar.getMeasuredWidth(), (i2 - this.padding) - ((iMax - this.ar.getMeasuredHeight()) >> 1));
            return;
        }
        this.as.layout(((this.mediaAdView.getRight() - this.padding) - this.as.getMeasuredWidth()) + this.as.getPadding(), ((this.mediaAdView.getBottom() - this.padding) - this.as.getMeasuredHeight()) + this.as.getPadding(), (this.mediaAdView.getRight() - this.padding) + this.as.getPadding(), (this.mediaAdView.getBottom() - this.padding) + this.as.getPadding());
        this.ak.layout((i >> 1) - (this.ak.getMeasuredWidth() >> 1), this.mediaAdView.getBottom() + this.padding, (i >> 1) + (this.ak.getMeasuredWidth() >> 1), this.mediaAdView.getBottom() + this.padding + this.ak.getMeasuredHeight());
        this.al.layout((i >> 1) - (this.al.getMeasuredWidth() >> 1), this.ak.getBottom() + this.padding, (i >> 1) + (this.al.getMeasuredWidth() >> 1), this.ak.getBottom() + this.padding + this.al.getMeasuredHeight());
        this.aq.layout((i >> 1) - (this.aq.getMeasuredWidth() >> 1), this.ak.getBottom() + this.padding, (i >> 1) + (this.aq.getMeasuredWidth() >> 1), this.ak.getBottom() + this.padding + this.aq.getMeasuredHeight());
        this.ctaButton.layout((i >> 1) - (this.ctaButton.getMeasuredWidth() >> 1), this.al.getBottom() + this.padding, (i >> 1) + (this.ctaButton.getMeasuredWidth() >> 1), this.al.getBottom() + this.padding + this.ctaButton.getMeasuredHeight());
        this.ar.layout(this.padding, (this.mediaAdView.getBottom() - this.padding) - this.ar.getMeasuredHeight(), this.padding + this.ar.getMeasuredWidth(), this.mediaAdView.getBottom() - this.padding);
    }

    /* JADX INFO: compiled from: VideoDialogView.java */
    private class a implements View.OnClickListener {
        private a() {
        }

        /* synthetic */ a(cw cwVar, byte b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            if (cw.a(cw.this) != null) {
                int id = v.getId();
                if (id == cw.E()) {
                    cw.a(cw.this).a(v);
                    return;
                }
                if (id == cw.F()) {
                    cw.a(cw.this).k();
                    return;
                }
                if (id == cw.G()) {
                    cw.a(cw.this).onPauseClicked();
                    return;
                }
                if (id == cw.H()) {
                    cw.a(cw.this).onPlayClicked();
                } else if (id == cw.I()) {
                    cw.a(cw.this).l();
                } else if (id == cw.J()) {
                    cw.a(cw.this).m();
                }
            }
        }
    }

    /* JADX INFO: compiled from: VideoDialogView.java */
    private class b implements Runnable {
        private b() {
        }

        /* synthetic */ b(cw cwVar, byte b) {
            this();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (cw.b(cw.this) == 2) {
                cw.c(cw.this);
            }
        }
    }

    /* JADX INFO: compiled from: VideoDialogView.java */
    private class c implements View.OnClickListener {
        private c() {
        }

        /* synthetic */ c(cw cwVar, byte b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            cw.this.removeCallbacks(cw.d(cw.this));
            if (cw.b(cw.this) == 2) {
                cw.c(cw.this);
                return;
            }
            if (cw.b(cw.this) == 0) {
                cw.e(cw.this);
            }
            cw.this.postDelayed(cw.d(cw.this), 4000L);
        }
    }

    static void safedk_cw_c_cfb364d03b9ad834f0c3e2dca7bd26f7(cw p0) {
        if (p0.aB == 0) {
            return;
        }
        p0.aB = 0;
        p0.mediaAdView.getImageView().setVisibility(8);
        p0.mediaAdView.getProgressBarView().setVisibility(8);
        p0.an.setVisibility(8);
        p0.au.setVisibility(8);
        p0.at.setVisibility(8);
        p0.ap.setVisibility(8);
    }

    static void safedk_cw_e_b29201975d12434021721063a44a2ce8(cw p0) {
        if (p0.aB == 2) {
            return;
        }
        p0.aB = 2;
        p0.mediaAdView.getImageView().setVisibility(8);
        p0.mediaAdView.getProgressBarView().setVisibility(8);
        p0.an.setVisibility(8);
        p0.au.setVisibility(8);
        p0.at.setVisibility(0);
        p0.ap.setVisibility(8);
    }
}
