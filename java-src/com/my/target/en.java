package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: CarouselHorizontalView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class en extends ee implements View.OnTouchListener {
    private static final int az = 0;
    private static final int bC = 0;
    private static final int bi = 0;
    private static final int cO = 0;
    private static final int cP = 0;
    private static final int cQ = 0;
    private static final int cR = 0;
    private static final int cS = 0;

    @NonNull
    private final by F;

    @NonNull
    private final HashMap<View, Boolean> aX;

    @NonNull
    private final cm aw;

    @NonNull
    private final Button bL;

    @NonNull
    private final bv bk;

    @NonNull
    private final by bp;

    @NonNull
    private final TextView cT;

    @NonNull
    private final eu cU;

    @NonNull
    private final RelativeLayout cV;

    @NonNull
    private final TextView ch;

    @Nullable
    private com.my.target.core.models.banners.d s;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;-><clinit>()V");
            safedk_en_clinit_980bca6f2ab3f552103bef7389adf0e6();
            startTimeStats.stopMeasure("Lcom/my/target/en;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public en(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/en;-><init>(Landroid/content/Context;)V");
    }

    @Override // com.my.target.ee
    public final void G() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->G()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->G()V");
            safedk_en_G_db58cb33b6799c7bb0a817e8ce021607();
            startTimeStats.stopMeasure("Lcom/my/target/en;->G()V");
        }
    }

    @Override // com.my.target.ee
    public final void b(@NonNull com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->b(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->b(Lcom/my/target/core/models/banners/h;)V");
            safedk_en_b_ae6817b5a56022f2dd5be0cccb4b876f(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/en;->b(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    @Override // com.my.target.ee
    public final void e(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->e(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->e(I)V");
            safedk_en_e_50d19a6124341da3bc506cd75112011d(i);
            startTimeStats.stopMeasure("Lcom/my/target/en;->e(I)V");
        }
    }

    @Override // com.my.target.ee
    public final void f(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->f(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->f(Z)V");
            safedk_en_f_2d97c935eca9f876d2714a4204c73aab(z);
            startTimeStats.stopMeasure("Lcom/my/target/en;->f(Z)V");
        }
    }

    @Override // com.my.target.ee
    public final void finish() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->finish()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->finish()V");
            safedk_en_finish_b842fb53b36cd9dd2776c9786c5a1ffc();
            startTimeStats.stopMeasure("Lcom/my/target/en;->finish()V");
        }
    }

    @Override // com.my.target.ee
    public final View getCloseButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->getCloseButton()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->getCloseButton()Landroid/view/View;");
        View viewSafedk_en_getCloseButton_fa3a33e062b33069f46c6876d379a053 = safedk_en_getCloseButton_fa3a33e062b33069f46c6876d379a053();
        startTimeStats.stopMeasure("Lcom/my/target/en;->getCloseButton()Landroid/view/View;");
        return viewSafedk_en_getCloseButton_fa3a33e062b33069f46c6876d379a053;
    }

    @Override // com.my.target.ee
    @NonNull
    public final int[] getNumbersOfCurrentShowingCards() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->getNumbersOfCurrentShowingCards()[I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.getNumbersOfCurrentShowingCards();
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->getNumbersOfCurrentShowingCards()[I");
        int[] iArrSafedk_en_getNumbersOfCurrentShowingCards_664377e6a9bf23bd90eebd41e67123da = safedk_en_getNumbersOfCurrentShowingCards_664377e6a9bf23bd90eebd41e67123da();
        startTimeStats.stopMeasure("Lcom/my/target/en;->getNumbersOfCurrentShowingCards()[I");
        return iArrSafedk_en_getNumbersOfCurrentShowingCards_664377e6a9bf23bd90eebd41e67123da;
    }

    @Override // com.my.target.ee
    @NonNull
    public final by getSoundButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->getSoundButton()Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->getSoundButton()Lcom/my/target/by;");
        by byVarSafedk_en_getSoundButton_98f2c63810fc8f69fe68d8310b2870ff = safedk_en_getSoundButton_98f2c63810fc8f69fe68d8310b2870ff();
        startTimeStats.stopMeasure("Lcom/my/target/en;->getSoundButton()Lcom/my/target/by;");
        return byVarSafedk_en_getSoundButton_98f2c63810fc8f69fe68d8310b2870ff;
    }

    @Override // com.my.target.ee
    public final boolean isPaused() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->isPaused()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->isPaused()Z");
        boolean zSafedk_en_isPaused_ce06e3593af66bbbd393b37a714a180f = safedk_en_isPaused_ce06e3593af66bbbd393b37a714a180f();
        startTimeStats.stopMeasure("Lcom/my/target/en;->isPaused()Z");
        return zSafedk_en_isPaused_ce06e3593af66bbbd393b37a714a180f;
    }

    @Override // com.my.target.ee
    public final boolean isPlaying() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->isPlaying()Z");
        boolean zSafedk_en_isPlaying_c7fc65247b910236b5f4bc271b02c4bb = safedk_en_isPlaying_c7fc65247b910236b5f4bc271b02c4bb();
        startTimeStats.stopMeasure("Lcom/my/target/en;->isPlaying()Z");
        return zSafedk_en_isPlaying_c7fc65247b910236b5f4bc271b02c4bb;
    }

    @Override // com.my.target.ee, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_en_onTouch_4c39b642115b28e0c5312d7f32fbfcd1 = safedk_en_onTouch_4c39b642115b28e0c5312d7f32fbfcd1(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/en;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_en_onTouch_4c39b642115b28e0c5312d7f32fbfcd1;
    }

    @Override // com.my.target.ee
    public final void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->pause()V");
            safedk_en_pause_aa2b6c9689659a624f7038ed8cfd01c1();
            startTimeStats.stopMeasure("Lcom/my/target/en;->pause()V");
        }
    }

    @Override // com.my.target.ee
    public final void play() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->play()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->play()V");
            safedk_en_play_0e64c39290a341e84403b07b2bb04a0a();
            startTimeStats.stopMeasure("Lcom/my/target/en;->play()V");
        }
    }

    @Override // com.my.target.ee
    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->resume()V");
            safedk_en_resume_62247fa4338b02c286bc246c53d84d66();
            startTimeStats.stopMeasure("Lcom/my/target/en;->resume()V");
        }
    }

    @Override // com.my.target.ee
    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setBanner(banner);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        safedk_en_setBanner_9eb2428a9375a4421f68530c2c06ca12(banner);
        startTimeStats.stopMeasure("Lcom/my/target/en;->setBanner(Lcom/my/target/core/models/banners/h;)V");
    }

    @Override // com.my.target.ee
    public final void setClickArea(@NonNull af area) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->setClickArea(Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->setClickArea(Lcom/my/target/af;)V");
            safedk_en_setClickArea_b0376bcbf1b01dd6d90ff79df48ec196(area);
            startTimeStats.stopMeasure("Lcom/my/target/en;->setClickArea(Lcom/my/target/af;)V");
        }
    }

    @Override // com.my.target.ee
    public final void setTimeChanged(float f) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->setTimeChanged(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->setTimeChanged(F)V");
            safedk_en_setTimeChanged_9e819583f296e261e24f6edc9e07d2a7(f);
            startTimeStats.stopMeasure("Lcom/my/target/en;->setTimeChanged(F)V");
        }
    }

    public final void setVideoListener(@Nullable cc.a aVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;->setVideoListener(Lcom/my/target/cc$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/en;->setVideoListener(Lcom/my/target/cc$a;)V");
            safedk_en_setVideoListener_7ecae690a6e25f2ec0c7f4c9a0b2f588(aVar);
            startTimeStats.stopMeasure("Lcom/my/target/en;->setVideoListener(Lcom/my/target/cc$a;)V");
        }
    }

    static void safedk_en_clinit_980bca6f2ab3f552103bef7389adf0e6() {
        cO = cm.bE();
        bi = cm.bE();
        cP = cm.bE();
        az = cm.bE();
        cQ = cm.bE();
        bC = cm.bE();
        cR = cm.bE();
        cS = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private en(Context p1, StartTimeStats p2) {
        super(p1, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/en;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/en;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, 0);
        this.aX = new HashMap<>();
        cm.a(this, -1, -3806472);
        this.F = new by(p1);
        this.aw = cm.x(p1);
        this.bp = new by(p1);
        this.ch = new TextView(p1);
        this.cT = new TextView(p1);
        this.bk = new bv(p1);
        this.bL = new Button(p1);
        this.bL.setId(bC);
        this.bL.setPadding(this.aw.n(15), this.aw.n(10), this.aw.n(15), this.aw.n(10));
        this.bL.setMinimumWidth(this.aw.n(100));
        this.bL.setMaxEms(12);
        this.bL.setTransformationMethod(null);
        this.bL.setSingleLine();
        this.bL.setTextSize(18.0f);
        this.bL.setEllipsize(TextUtils.TruncateAt.END);
        if (Build.VERSION.SDK_INT >= 21) {
            this.bL.setElevation(this.aw.n(2));
        }
        cm.a(this.bL, -16733198, -16746839, this.aw.n(2));
        this.bL.setTextColor(-1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11, -1);
        layoutParams.setMargins(this.aw.n(12), this.aw.n(12), 0, this.aw.n(12));
        this.bL.setLayoutParams(layoutParams);
        this.cV = new RelativeLayout(p1);
        this.cV.setId(cQ);
        this.cV.setPadding(this.aw.n(10), this.aw.n(0), this.aw.n(10), this.aw.n(0));
        this.F.setId(cO);
        this.F.setContentDescription("close");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        this.F.setVisibility(8);
        this.F.setLayoutParams(layoutParams2);
        this.bk.setId(bi);
        this.bk.setContentDescription("icon");
        this.ch.setLines(1);
        this.ch.setEllipsize(TextUtils.TruncateAt.END);
        this.ch.setTextSize(22.0f);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setId(cP);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(1, bi);
        layoutParams3.addRule(0, bC);
        frameLayout.setLayoutParams(layoutParams3);
        this.cT.setId(cS);
        this.cT.setTextSize(18.0f);
        this.cT.setLines(1);
        this.cT.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        frameLayout2.setId(cR);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(1, bi);
        layoutParams4.addRule(3, cP);
        layoutParams4.addRule(0, bC);
        frameLayout2.setLayoutParams(layoutParams4);
        this.cU = new eu(p1);
        this.cU.setPadding(0, this.aw.n(16), 0, this.aw.n(12));
        this.cU.setSideSlidesMargins(this.aw.n(10));
        RelativeLayout relativeLayout = this.cV;
        Button button = this.bL;
        if (button != null) {
            relativeLayout.addView(button);
        }
        RelativeLayout relativeLayout2 = this.cV;
        bv bvVar = this.bk;
        if (bvVar != null) {
            relativeLayout2.addView(bvVar);
        }
        this.ch.setId(az);
        RelativeLayout relativeLayout3 = this.cV;
        if (frameLayout != null) {
            relativeLayout3.addView(frameLayout);
        }
        TextView textView = this.ch;
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        if (textView != null) {
            frameLayout.addView(textView, layoutParams5);
        }
        RelativeLayout relativeLayout4 = this.cV;
        if (frameLayout2 != null) {
            relativeLayout4.addView(frameLayout2);
        }
        TextView textView2 = this.cT;
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        if (textView2 != null) {
            frameLayout2.addView(textView2, layoutParams6);
        }
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.addRule(12, -1);
        this.cV.setLayoutParams(layoutParams7);
        RelativeLayout relativeLayout5 = this.cV;
        if (relativeLayout5 != null) {
            addView(relativeLayout5);
        }
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, cQ);
        this.cU.setLayoutParams(layoutParams8);
        eu euVar = this.cU;
        if (euVar != null) {
            addView(euVar);
        }
        by byVar = this.F;
        if (byVar != null) {
            addView(byVar);
        }
    }

    @NonNull
    public int[] safedk_en_getNumbersOfCurrentShowingCards_664377e6a9bf23bd90eebd41e67123da() {
        int i = 0;
        int iFindFirstVisibleItemPosition = this.cU.getCardLayoutManager().findFirstVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = this.cU.getCardLayoutManager().findLastCompletelyVisibleItemPosition();
        if (iFindFirstVisibleItemPosition == -1 || iFindLastCompletelyVisibleItemPosition == -1) {
            return new int[0];
        }
        int i2 = (iFindLastCompletelyVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
        int[] iArr = new int[i2];
        while (i < i2) {
            iArr[i] = iFindFirstVisibleItemPosition;
            i++;
            iFindFirstVisibleItemPosition++;
        }
        return iArr;
    }

    public void safedk_en_setBanner_9eb2428a9375a4421f68530c2c06ca12(com.my.target.core.models.banners.h p0) {
        int height;
        int width;
        super.setBanner(p0);
        this.s = p0;
        this.bL.setText(p0.getCtaText());
        ImageData closeIcon = p0.getCloseIcon();
        if (closeIcon != null && closeIcon.getData() != null) {
            this.F.b(closeIcon.getData(), true);
        } else {
            Bitmap bitmapI = bq.i(this.aw.n(28));
            if (bitmapI != null) {
                this.F.b(bitmapI, false);
            }
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        ImageData icon = p0.getIcon();
        if (icon != null) {
            width = icon.getWidth();
            height = icon.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        if (width != 0 && height != 0) {
            float f = height / width;
            int iN = this.aw.n(64);
            int iN2 = (int) (f * this.aw.n(64));
            layoutParams.width = iN;
            layoutParams.height = iN2;
        }
        this.bk.setLayoutParams(layoutParams);
        if (icon != null) {
            this.bk.setImageBitmap(icon.getData());
        }
        this.ch.setTextColor(-16777216);
        this.ch.setText(p0.getTitle());
        String category = p0.getCategory();
        String subCategory = p0.getSubCategory();
        String str = TextUtils.isEmpty(category) ? "" : "" + category;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(subCategory)) {
            str = str + ", ";
        }
        if (!TextUtils.isEmpty(subCategory)) {
            str = str + subCategory;
        }
        if (!TextUtils.isEmpty(str)) {
            this.cT.setText(str);
            this.cT.setVisibility(0);
        } else {
            this.cT.setVisibility(8);
        }
        this.cU.c(p0.getInterstitialAdCards());
    }

    public void safedk_en_b_ae6817b5a56022f2dd5be0cccb4b876f(com.my.target.core.models.banners.h p0) {
    }

    public void safedk_en_G_db58cb33b6799c7bb0a817e8ce021607() {
        this.F.setVisibility(0);
    }

    public boolean safedk_en_isPlaying_c7fc65247b910236b5f4bc271b02c4bb() {
        return false;
    }

    public boolean safedk_en_isPaused_ce06e3593af66bbbd393b37a714a180f() {
        return false;
    }

    @NonNull
    public by safedk_en_getSoundButton_98f2c63810fc8f69fe68d8310b2870ff() {
        return this.bp;
    }

    public View safedk_en_getCloseButton_fa3a33e062b33069f46c6876d379a053() {
        return this.F;
    }

    public void safedk_en_play_0e64c39290a341e84403b07b2bb04a0a() {
    }

    public void safedk_en_finish_b842fb53b36cd9dd2776c9786c5a1ffc() {
    }

    public void safedk_en_setTimeChanged_9e819583f296e261e24f6edc9e07d2a7(float p0) {
    }

    public void safedk_en_setVideoListener_7ecae690a6e25f2ec0c7f4c9a0b2f588(cc.a p0) {
    }

    public void safedk_en_resume_62247fa4338b02c286bc246c53d84d66() {
    }

    public void safedk_en_setClickArea_b0376bcbf1b01dd6d90ff79df48ec196(af p0) {
        if (p0.cE) {
            setOnClickListener(this.bx);
            cm.a(this, -1, -3806472);
            setClickable(true);
        } else {
            this.ch.setOnTouchListener(this);
            this.cT.setOnTouchListener(this);
            this.bk.setOnTouchListener(this);
            setOnTouchListener(this);
            this.cV.setOnTouchListener(this);
            this.aX.put(this.ch, Boolean.valueOf(p0.cs));
            this.aX.put(this.cT, Boolean.valueOf(p0.cC));
            this.aX.put(this.bk, Boolean.valueOf(p0.cu));
            this.aX.put(this, Boolean.valueOf(p0.cD));
            this.aX.put(this.cV, Boolean.valueOf(p0.cD));
            if (p0.cy) {
                this.bL.setOnClickListener(this.bx);
            } else {
                this.bL.setOnClickListener(null);
                this.bL.setEnabled(false);
            }
        }
        this.cU.setOnPromoCardListener(this.ad);
    }

    public boolean safedk_en_onTouch_4c39b642115b28e0c5312d7f32fbfcd1(View p0, MotionEvent p1) {
        if (!this.aX.containsKey(p0)) {
            return false;
        }
        if (!this.aX.get(p0).booleanValue()) {
            return true;
        }
        switch (p1.getAction()) {
            case 0:
                setBackgroundColor(-3806472);
                break;
            case 1:
                setBackgroundColor(-1);
                this.bx.onClick(p0);
                break;
            case 3:
                setBackgroundColor(-1);
                break;
        }
        return true;
    }

    public void safedk_en_f_2d97c935eca9f876d2714a4204c73aab(boolean p0) {
    }

    public void safedk_en_pause_aa2b6c9689659a624f7038ed8cfd01c1() {
    }

    public void safedk_en_e_50d19a6124341da3bc506cd75112011d(int p0) {
    }
}
