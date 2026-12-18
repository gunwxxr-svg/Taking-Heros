package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.RelativeLayout;
import com.my.target.common.models.VideoData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: InterstitialPromoView.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ee extends RelativeLayout {
    static final int bw = 0;

    @Nullable
    protected b ad;
    float bA;

    @NonNull
    protected final a bx;

    @Nullable
    private final Bitmap by;

    @Nullable
    private final Bitmap bz;
    private int orientation;
    final int style;

    /* JADX INFO: compiled from: InterstitialPromoView.java */
    public interface b extends AudioManager.OnAudioFocusChangeListener, cc.a {
        void A();

        void D();

        void E();

        void a(@NonNull com.my.target.core.models.banners.e eVar);

        void b(@NonNull List<com.my.target.core.models.banners.e> list);

        void d(boolean z);

        void onPauseClicked();

        void onPlayClicked();

        void z();
    }

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;-><clinit>()V");
            safedk_ee_clinit_7504ea96f9611d884060643248b41371();
            startTimeStats.stopMeasure("Lcom/my/target/ee;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected ee(Context context, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;-><init>(Landroid/content/Context;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ee;-><init>(Landroid/content/Context;I)V");
    }

    public abstract void G();

    public abstract void b(@NonNull com.my.target.core.models.banners.h hVar);

    public abstract void e(int i);

    public abstract void f(boolean z);

    public abstract void finish();

    public final void g(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;->g(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;->g(Z)V");
            safedk_ee_g_2b50a9fd116b926c6fb68eebdfea6c1b(z);
            startTimeStats.stopMeasure("Lcom/my/target/ee;->g(Z)V");
        }
    }

    @Nullable
    protected abstract View getCloseButton();

    @NonNull
    public int[] getNumbersOfCurrentShowingCards() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;->getNumbersOfCurrentShowingCards()[I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;->getNumbersOfCurrentShowingCards()[I");
        int[] iArrSafedk_ee_getNumbersOfCurrentShowingCards_adcc7265a13491fb4fc9b469930ab398 = safedk_ee_getNumbersOfCurrentShowingCards_adcc7265a13491fb4fc9b469930ab398();
        startTimeStats.stopMeasure("Lcom/my/target/ee;->getNumbersOfCurrentShowingCards()[I");
        return iArrSafedk_ee_getNumbersOfCurrentShowingCards_adcc7265a13491fb4fc9b469930ab398;
    }

    @Nullable
    protected abstract by getSoundButton();

    public abstract boolean isPaused();

    public abstract boolean isPlaying();

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;->onAttachedToWindow()V");
        safedk_ee_onAttachedToWindow_6f961eaf2add3445664aa6de40250d4d();
        startTimeStats.stopMeasure("Lcom/my/target/ee;->onAttachedToWindow()V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;->onMeasure(II)V");
            safedk_ee_onMeasure_089fe82ae17ca45546a8444f4d805aaf(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/ee;->onMeasure(II)V");
        }
    }

    public abstract void pause();

    public abstract void play();

    public abstract void resume();

    public void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;->setBanner(Lcom/my/target/core/models/banners/h;)V");
            safedk_ee_setBanner_6b4eb835f580f3c1f909a7978dc6894e(banner);
            startTimeStats.stopMeasure("Lcom/my/target/ee;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    public abstract void setClickArea(@NonNull af afVar);

    public void setInterstitialPromoViewListener(@Nullable b interstitialPromoViewListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
            safedk_ee_setInterstitialPromoViewListener_31c0d7530a4fb8bdf94553d88dd26a34(interstitialPromoViewListener);
            startTimeStats.stopMeasure("Lcom/my/target/ee;->setInterstitialPromoViewListener(Lcom/my/target/ee$b;)V");
        }
    }

    protected void setLayoutOrientation(int orientation) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;->setLayoutOrientation(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ee;->setLayoutOrientation(I)V");
            safedk_ee_setLayoutOrientation_6d24811b8b33572a9402d960080a1719(orientation);
            startTimeStats.stopMeasure("Lcom/my/target/ee;->setLayoutOrientation(I)V");
        }
    }

    public abstract void setTimeChanged(float f);

    static void safedk_ee_clinit_7504ea96f9611d884060643248b41371() {
        bw = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ee(Context p1, int p2, StartTimeStats p3) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ee;-><init>(Landroid/content/Context;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ee;-><init>(Landroid/content/Context;I)V")) {
            return;
        }
        super(p1);
        this.style = p2;
        cm cmVarX = cm.x(p1);
        this.by = com.my.target.core.resources.b.getVolumeOnIcon(cmVarX.n(28));
        this.bz = com.my.target.core.resources.b.getVolumeOffIcon(cmVarX.n(28));
        setBackgroundColor(-1);
        this.bx = new a();
    }

    public void safedk_ee_setBanner_6b4eb835f580f3c1f909a7978dc6894e(com.my.target.core.models.banners.h p0) {
        aj<VideoData> videoBanner = p0.getVideoBanner();
        if (videoBanner != null) {
            this.bA = videoBanner.getDuration();
        }
        by soundButton = getSoundButton();
        if (soundButton != null) {
            soundButton.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.ee.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (ee.this.ad != null) {
                        ee.this.ad.A();
                    }
                }
            });
            soundButton.b(this.by, false);
            soundButton.setContentDescription("sound_on");
        }
        View closeButton = getCloseButton();
        if (closeButton != null) {
            closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.my.target.ee.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (ee.this.ad != null) {
                        ee.this.ad.z();
                    }
                }
            });
        }
    }

    @NonNull
    public int[] safedk_ee_getNumbersOfCurrentShowingCards_adcc7265a13491fb4fc9b469930ab398() {
        return new int[0];
    }

    public void safedk_ee_setInterstitialPromoViewListener_31c0d7530a4fb8bdf94553d88dd26a34(b p0) {
        this.ad = p0;
    }

    public void safedk_ee_g_2b50a9fd116b926c6fb68eebdfea6c1b(boolean p0) {
        by soundButton = getSoundButton();
        if (soundButton != null) {
            if (p0) {
                soundButton.b(this.bz, false);
                soundButton.setContentDescription("sound_off");
            } else {
                soundButton.b(this.by, false);
                soundButton.setContentDescription("sound_on");
            }
        }
    }

    protected void safedk_ee_setLayoutOrientation_6d24811b8b33572a9402d960080a1719(int p0) {
        this.orientation = p0;
    }

    protected void safedk_ee_onAttachedToWindow_6f961eaf2add3445664aa6de40250d4d() {
        super.onAttachedToWindow();
        boolean z = true;
        if (this.bA > 0.0f && !isHardwareAccelerated()) {
            z = false;
        }
        if (this.ad != null) {
            this.ad.d(z);
        }
    }

    protected void safedk_ee_onMeasure_089fe82ae17ca45546a8444f4d805aaf(int p0, int p1) {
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

    /* JADX INFO: compiled from: InterstitialPromoView.java */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            if (v.isEnabled() && ee.this.ad != null) {
                ee.this.ad.E();
            }
        }
    }
}
