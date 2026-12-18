package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: CarouselVerticalView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ep extends ee implements View.OnTouchListener {
    private static final int az = 0;
    private static final int bD = 0;
    private static final int bi = 0;
    private static final int cO = 0;
    private static final int cQ = 0;
    private static final int cS = 0;
    private static final int dd = 0;

    @NonNull
    private final by F;

    @NonNull
    private final HashMap<View, Boolean> aX;

    @NonNull
    private final cm aw;

    @NonNull
    private final bv bk;

    @NonNull
    private final by bp;

    @NonNull
    private final TextView cT;

    @NonNull
    private final TextView cZ;

    @NonNull
    private final TextView ch;

    @NonNull
    private final ew de;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;-><clinit>()V");
            safedk_ep_clinit_caa73164434e8dcbfbdaa56dd518552d();
            startTimeStats.stopMeasure("Lcom/my/target/ep;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ep(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ep;-><init>(Landroid/content/Context;)V");
    }

    @Override // com.my.target.ee
    public final void G() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->G()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->G()V");
            safedk_ep_G_af420c4ca677a11d61f0af199d590d15();
            startTimeStats.stopMeasure("Lcom/my/target/ep;->G()V");
        }
    }

    @Override // com.my.target.ee
    public final void b(@NonNull com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->b(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->b(Lcom/my/target/core/models/banners/h;)V");
            safedk_ep_b_d3d0d15c1d7ab9aa65bfda117fa33daa(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/ep;->b(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    @Override // com.my.target.ee
    public final void e(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->e(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->e(I)V");
            safedk_ep_e_ae15d4380611b8d1d9b9b28165ae164f(i);
            startTimeStats.stopMeasure("Lcom/my/target/ep;->e(I)V");
        }
    }

    @Override // com.my.target.ee
    public final void f(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->f(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->f(Z)V");
            safedk_ep_f_e84dea7eae0ade55038d6c1916c596c6(z);
            startTimeStats.stopMeasure("Lcom/my/target/ep;->f(Z)V");
        }
    }

    @Override // com.my.target.ee
    public final void finish() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->finish()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->finish()V");
            safedk_ep_finish_13a00f9b4adcd94fc8a67129c518185c();
            startTimeStats.stopMeasure("Lcom/my/target/ep;->finish()V");
        }
    }

    @Override // com.my.target.ee
    public final View getCloseButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->getCloseButton()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->getCloseButton()Landroid/view/View;");
        View viewSafedk_ep_getCloseButton_e93dc876f819e6285ed431ac80c10267 = safedk_ep_getCloseButton_e93dc876f819e6285ed431ac80c10267();
        startTimeStats.stopMeasure("Lcom/my/target/ep;->getCloseButton()Landroid/view/View;");
        return viewSafedk_ep_getCloseButton_e93dc876f819e6285ed431ac80c10267;
    }

    @Override // com.my.target.ee
    @NonNull
    public final int[] getNumbersOfCurrentShowingCards() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->getNumbersOfCurrentShowingCards()[I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.getNumbersOfCurrentShowingCards();
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->getNumbersOfCurrentShowingCards()[I");
        int[] iArrSafedk_ep_getNumbersOfCurrentShowingCards_95eb26df44b14801b2139bbf5e250981 = safedk_ep_getNumbersOfCurrentShowingCards_95eb26df44b14801b2139bbf5e250981();
        startTimeStats.stopMeasure("Lcom/my/target/ep;->getNumbersOfCurrentShowingCards()[I");
        return iArrSafedk_ep_getNumbersOfCurrentShowingCards_95eb26df44b14801b2139bbf5e250981;
    }

    @Override // com.my.target.ee
    @NonNull
    public final by getSoundButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->getSoundButton()Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->getSoundButton()Lcom/my/target/by;");
        by byVarSafedk_ep_getSoundButton_c66fe59f498632f908720f20f1fade57 = safedk_ep_getSoundButton_c66fe59f498632f908720f20f1fade57();
        startTimeStats.stopMeasure("Lcom/my/target/ep;->getSoundButton()Lcom/my/target/by;");
        return byVarSafedk_ep_getSoundButton_c66fe59f498632f908720f20f1fade57;
    }

    @Override // com.my.target.ee
    public final boolean isPaused() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->isPaused()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->isPaused()Z");
        boolean zSafedk_ep_isPaused_5a93dd1f98b60698abb46bc6e2bbd6df = safedk_ep_isPaused_5a93dd1f98b60698abb46bc6e2bbd6df();
        startTimeStats.stopMeasure("Lcom/my/target/ep;->isPaused()Z");
        return zSafedk_ep_isPaused_5a93dd1f98b60698abb46bc6e2bbd6df;
    }

    @Override // com.my.target.ee
    public final boolean isPlaying() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->isPlaying()Z");
        boolean zSafedk_ep_isPlaying_0c131fabb240cd2b945520f00b30e98a = safedk_ep_isPlaying_0c131fabb240cd2b945520f00b30e98a();
        startTimeStats.stopMeasure("Lcom/my/target/ep;->isPlaying()Z");
        return zSafedk_ep_isPlaying_0c131fabb240cd2b945520f00b30e98a;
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_ep_onTouch_c7473335f3d393fbb93e5f8092e28042 = safedk_ep_onTouch_c7473335f3d393fbb93e5f8092e28042(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/ep;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_ep_onTouch_c7473335f3d393fbb93e5f8092e28042;
    }

    @Override // com.my.target.ee
    public final void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->pause()V");
            safedk_ep_pause_a3dcac0e8842ad028affcd7394da3444();
            startTimeStats.stopMeasure("Lcom/my/target/ep;->pause()V");
        }
    }

    @Override // com.my.target.ee
    public final void play() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->play()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->play()V");
            safedk_ep_play_06850267aee6d024105b96b05095de64();
            startTimeStats.stopMeasure("Lcom/my/target/ep;->play()V");
        }
    }

    @Override // com.my.target.ee
    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->resume()V");
            safedk_ep_resume_b082c06ed0a4702ca843ccae59df741a();
            startTimeStats.stopMeasure("Lcom/my/target/ep;->resume()V");
        }
    }

    @Override // com.my.target.ee
    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setBanner(banner);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        safedk_ep_setBanner_8103548e31806dac243e2a120b2b78c3(banner);
        startTimeStats.stopMeasure("Lcom/my/target/ep;->setBanner(Lcom/my/target/core/models/banners/h;)V");
    }

    @Override // com.my.target.ee
    @SuppressLint({"ClickableViewAccessibility"})
    public final void setClickArea(@NonNull af area) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->setClickArea(Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->setClickArea(Lcom/my/target/af;)V");
            safedk_ep_setClickArea_841422202d38db9c4bdbabea9d4b9642(area);
            startTimeStats.stopMeasure("Lcom/my/target/ep;->setClickArea(Lcom/my/target/af;)V");
        }
    }

    @Override // com.my.target.ee
    public final void setTimeChanged(float f) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;->setTimeChanged(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ep;->setTimeChanged(F)V");
            safedk_ep_setTimeChanged_115d9c3a4c5aab9f98a7945c169c4edc(f);
            startTimeStats.stopMeasure("Lcom/my/target/ep;->setTimeChanged(F)V");
        }
    }

    static void safedk_ep_clinit_caa73164434e8dcbfbdaa56dd518552d() {
        cO = cm.bE();
        bi = cm.bE();
        az = cm.bE();
        cQ = cm.bE();
        dd = cm.bE();
        bD = cm.bE();
        cS = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:19:0x01bf  */
    private ep(Context p1, StartTimeStats p2) {
        super(p1, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ep;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ep;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, 0);
        cm.a(this, -1, -3806472);
        this.F = new by(p1);
        this.aw = cm.x(p1);
        this.bp = new by(p1);
        this.ch = new TextView(p1);
        this.cT = new TextView(p1);
        this.cZ = new TextView(p1);
        this.bk = new bv(p1);
        RelativeLayout relativeLayout = new RelativeLayout(p1);
        relativeLayout.setId(cQ);
        relativeLayout.setPadding(this.aw.n(10), this.aw.n(0), this.aw.n(10), this.aw.n(0));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, cO);
        relativeLayout.setLayoutParams(layoutParams);
        this.F.setId(cO);
        this.F.setContentDescription("close");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(11);
        this.F.setVisibility(4);
        this.F.setLayoutParams(layoutParams2);
        this.bk.setId(bi);
        this.bk.setContentDescription("icon");
        this.ch.setId(az);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        this.ch.setLines(1);
        this.ch.setEllipsize(TextUtils.TruncateAt.END);
        layoutParams3.addRule(1, bi);
        this.ch.setTextSize(22.0f);
        this.ch.setLayoutParams(layoutParams3);
        this.cT.setId(cS);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(1, bi);
        layoutParams4.addRule(3, az);
        this.cT.setTextSize(18.0f);
        this.cT.setLines(1);
        this.cT.setEllipsize(TextUtils.TruncateAt.END);
        this.cT.setLayoutParams(layoutParams4);
        this.cZ.setId(bD);
        this.cZ.setPadding(this.aw.n(10), this.aw.n(4), this.aw.n(10), this.aw.n(4));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(3, cQ);
        layoutParams5.bottomMargin = this.aw.n(12);
        this.cZ.setTextSize(18.0f);
        this.cZ.setLayoutParams(layoutParams5);
        this.cZ.setTextColor(-16777216);
        this.de = new ew(p1);
        this.de.setId(dd);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams6.addRule(3, bD);
        this.de.setPadding(0, 0, 0, this.aw.n(8));
        this.de.setSideSlidesMargins(this.aw.n(10));
        this.de.setLayoutParams(layoutParams6);
        View view = this.de;
        if (view != null) {
            addView(view);
        }
        bv bvVar = this.bk;
        if (bvVar != null) {
            relativeLayout.addView(bvVar);
        }
        TextView textView = this.ch;
        if (textView != null) {
            relativeLayout.addView(textView);
        }
        TextView textView2 = this.cT;
        if (textView2 != null) {
            relativeLayout.addView(textView2);
            if (relativeLayout != null) {
                addView(relativeLayout);
            }
        } else {
            addView(relativeLayout);
        }
        View view2 = this.cZ;
        if (view2 != null) {
            addView(view2);
        }
        View view3 = this.F;
        if (view3 != null) {
            addView(view3);
        }
        this.aX = new HashMap<>();
    }

    public void safedk_ep_setBanner_8103548e31806dac243e2a120b2b78c3(com.my.target.core.models.banners.h p0) {
        int height;
        int width;
        super.setBanner(p0);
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
        this.cZ.setText(p0.getDescription());
        this.de.c(p0.getInterstitialAdCards());
    }

    public void safedk_ep_b_d3d0d15c1d7ab9aa65bfda117fa33daa(com.my.target.core.models.banners.h p0) {
    }

    public void safedk_ep_G_af420c4ca677a11d61f0af199d590d15() {
        this.F.setVisibility(0);
    }

    public boolean safedk_ep_isPlaying_0c131fabb240cd2b945520f00b30e98a() {
        return false;
    }

    public boolean safedk_ep_isPaused_5a93dd1f98b60698abb46bc6e2bbd6df() {
        return false;
    }

    @NonNull
    public by safedk_ep_getSoundButton_c66fe59f498632f908720f20f1fade57() {
        return this.bp;
    }

    public View safedk_ep_getCloseButton_e93dc876f819e6285ed431ac80c10267() {
        return this.F;
    }

    public void safedk_ep_play_06850267aee6d024105b96b05095de64() {
    }

    public void safedk_ep_finish_13a00f9b4adcd94fc8a67129c518185c() {
    }

    public void safedk_ep_setTimeChanged_115d9c3a4c5aab9f98a7945c169c4edc(float p0) {
    }

    public void safedk_ep_resume_b082c06ed0a4702ca843ccae59df741a() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_ep_setClickArea_841422202d38db9c4bdbabea9d4b9642(af p0) {
        if (p0.cE) {
            setOnClickListener(this.bx);
            cm.a(this, -1, -3806472);
            setClickable(true);
        } else {
            this.ch.setOnTouchListener(this);
            this.cT.setOnTouchListener(this);
            this.bk.setOnTouchListener(this);
            this.cZ.setOnTouchListener(this);
            setOnTouchListener(this);
            this.aX.put(this.ch, Boolean.valueOf(p0.cs));
            this.aX.put(this.cT, Boolean.valueOf(p0.cC));
            this.aX.put(this.bk, Boolean.valueOf(p0.cu));
            this.aX.put(this.cZ, Boolean.valueOf(p0.ct));
            this.aX.put(this, Boolean.valueOf(p0.cD));
        }
        this.de.setOnPromoCardListener(this.ad);
    }

    public boolean safedk_ep_onTouch_c7473335f3d393fbb93e5f8092e28042(View p0, MotionEvent p1) {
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

    @NonNull
    public int[] safedk_ep_getNumbersOfCurrentShowingCards_95eb26df44b14801b2139bbf5e250981() {
        int i = 0;
        int iFindFirstVisibleItemPosition = this.de.getCardLayoutManager().findFirstVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = this.de.getCardLayoutManager().findLastCompletelyVisibleItemPosition();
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

    public void safedk_ep_f_e84dea7eae0ade55038d6c1916c596c6(boolean p0) {
    }

    public void safedk_ep_pause_a3dcac0e8842ad028affcd7394da3444() {
    }

    public void safedk_ep_e_ae15d4380611b8d1d9b9b28165ae164f(int p0) {
    }
}
