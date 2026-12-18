package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.common.models.ImageData;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: compiled from: CarouselTabletView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class eo extends ee implements View.OnTouchListener {
    private static final int az = 0;
    private static final int bD = 0;
    private static final int bi = 0;
    private static final int cO = 0;
    private static final int cQ = 0;
    private static final int cS = 0;
    private static final int cW = 0;
    static int cX;
    static int textSize;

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
    private final ev cY;

    @NonNull
    private final TextView cZ;

    @NonNull
    private final TextView ch;
    private int da;
    private float db;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;-><clinit>()V");
            safedk_eo_clinit_7ba87872869613235e2cdfa3fb2b3870();
            startTimeStats.stopMeasure("Lcom/my/target/eo;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public eo(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/eo;-><init>(Landroid/content/Context;)V");
    }

    @Override // com.my.target.ee
    public final void G() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->G()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->G()V");
            safedk_eo_G_013751ec6a3306030a04f8768ae339a1();
            startTimeStats.stopMeasure("Lcom/my/target/eo;->G()V");
        }
    }

    @Override // com.my.target.ee
    public final void b(@NonNull com.my.target.core.models.banners.h hVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->b(Lcom/my/target/core/models/banners/h;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->b(Lcom/my/target/core/models/banners/h;)V");
            safedk_eo_b_2b4e67d2f70ee3a8bec86b3a89bbe2e3(hVar);
            startTimeStats.stopMeasure("Lcom/my/target/eo;->b(Lcom/my/target/core/models/banners/h;)V");
        }
    }

    @Override // com.my.target.ee
    public final void e(int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->e(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->e(I)V");
            safedk_eo_e_e449c64c8b8bf7f2e98544ab11d32dc9(i);
            startTimeStats.stopMeasure("Lcom/my/target/eo;->e(I)V");
        }
    }

    @Override // com.my.target.ee
    public final void f(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->f(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->f(Z)V");
            safedk_eo_f_e1827b31a2181881a1a3a4405b375f28(z);
            startTimeStats.stopMeasure("Lcom/my/target/eo;->f(Z)V");
        }
    }

    @Override // com.my.target.ee
    public final void finish() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->finish()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->finish()V");
            safedk_eo_finish_eb90744254453d8b3e0dcf8bcf9053d5();
            startTimeStats.stopMeasure("Lcom/my/target/eo;->finish()V");
        }
    }

    @Override // com.my.target.ee
    public final View getCloseButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->getCloseButton()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->getCloseButton()Landroid/view/View;");
        View viewSafedk_eo_getCloseButton_8e932b883e1f86d799a4a55f09119e8d = safedk_eo_getCloseButton_8e932b883e1f86d799a4a55f09119e8d();
        startTimeStats.stopMeasure("Lcom/my/target/eo;->getCloseButton()Landroid/view/View;");
        return viewSafedk_eo_getCloseButton_8e932b883e1f86d799a4a55f09119e8d;
    }

    @Override // com.my.target.ee
    @NonNull
    public final int[] getNumbersOfCurrentShowingCards() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->getNumbersOfCurrentShowingCards()[I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.getNumbersOfCurrentShowingCards();
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->getNumbersOfCurrentShowingCards()[I");
        int[] iArrSafedk_eo_getNumbersOfCurrentShowingCards_6b285a4dbbd47262d0d2a76615887bee = safedk_eo_getNumbersOfCurrentShowingCards_6b285a4dbbd47262d0d2a76615887bee();
        startTimeStats.stopMeasure("Lcom/my/target/eo;->getNumbersOfCurrentShowingCards()[I");
        return iArrSafedk_eo_getNumbersOfCurrentShowingCards_6b285a4dbbd47262d0d2a76615887bee;
    }

    @Override // com.my.target.ee
    @NonNull
    public final by getSoundButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->getSoundButton()Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->getSoundButton()Lcom/my/target/by;");
        by byVarSafedk_eo_getSoundButton_9be3dc4a1a55ebd7ccca4b2a96151e9d = safedk_eo_getSoundButton_9be3dc4a1a55ebd7ccca4b2a96151e9d();
        startTimeStats.stopMeasure("Lcom/my/target/eo;->getSoundButton()Lcom/my/target/by;");
        return byVarSafedk_eo_getSoundButton_9be3dc4a1a55ebd7ccca4b2a96151e9d;
    }

    @Override // com.my.target.ee
    public final boolean isPaused() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->isPaused()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->isPaused()Z");
        boolean zSafedk_eo_isPaused_ff19dd394852ac012ba039edb1ac38ae = safedk_eo_isPaused_ff19dd394852ac012ba039edb1ac38ae();
        startTimeStats.stopMeasure("Lcom/my/target/eo;->isPaused()Z");
        return zSafedk_eo_isPaused_ff19dd394852ac012ba039edb1ac38ae;
    }

    @Override // com.my.target.ee
    public final boolean isPlaying() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->isPlaying()Z");
        boolean zSafedk_eo_isPlaying_1f5abfc9bf6bf514e8c6ea5544415b88 = safedk_eo_isPlaying_1f5abfc9bf6bf514e8c6ea5544415b88();
        startTimeStats.stopMeasure("Lcom/my/target/eo;->isPlaying()Z");
        return zSafedk_eo_isPlaying_1f5abfc9bf6bf514e8c6ea5544415b88;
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_eo_onTouch_7b6c0bb1c37c3be06aa242d5d8cac46d = safedk_eo_onTouch_7b6c0bb1c37c3be06aa242d5d8cac46d(v, event);
        startTimeStats.stopMeasure("Lcom/my/target/eo;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_eo_onTouch_7b6c0bb1c37c3be06aa242d5d8cac46d;
    }

    @Override // com.my.target.ee
    public final void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->pause()V");
            safedk_eo_pause_3229cec88daad8859171ed0b82586425();
            startTimeStats.stopMeasure("Lcom/my/target/eo;->pause()V");
        }
    }

    @Override // com.my.target.ee
    public final void play() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->play()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->play()V");
            safedk_eo_play_f10415a70786a49581000b707f65894f();
            startTimeStats.stopMeasure("Lcom/my/target/eo;->play()V");
        }
    }

    @Override // com.my.target.ee
    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->resume()V");
            safedk_eo_resume_1205de300538846b4bc60d4d43b2e334();
            startTimeStats.stopMeasure("Lcom/my/target/eo;->resume()V");
        }
    }

    @Override // com.my.target.ee
    public final void setBanner(@NonNull com.my.target.core.models.banners.h banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setBanner(banner);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->setBanner(Lcom/my/target/core/models/banners/h;)V");
        safedk_eo_setBanner_f307dc0f2df1abe07ac8b60440453984(banner);
        startTimeStats.stopMeasure("Lcom/my/target/eo;->setBanner(Lcom/my/target/core/models/banners/h;)V");
    }

    @Override // com.my.target.ee
    @SuppressLint({"ClickableViewAccessibility"})
    public final void setClickArea(@NonNull af area) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->setClickArea(Lcom/my/target/af;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->setClickArea(Lcom/my/target/af;)V");
            safedk_eo_setClickArea_6592613be33aaee2129ac47f511e5591(area);
            startTimeStats.stopMeasure("Lcom/my/target/eo;->setClickArea(Lcom/my/target/af;)V");
        }
    }

    @Override // com.my.target.ee
    protected final void setLayoutOrientation(int orientation) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->setLayoutOrientation(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setLayoutOrientation(orientation);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->setLayoutOrientation(I)V");
        safedk_eo_setLayoutOrientation_6e5663a3aa8b598acb3a50f1639bc4f1(orientation);
        startTimeStats.stopMeasure("Lcom/my/target/eo;->setLayoutOrientation(I)V");
    }

    @Override // com.my.target.ee
    public final void setTimeChanged(float f) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;->setTimeChanged(F)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eo;->setTimeChanged(F)V");
            safedk_eo_setTimeChanged_1e76ab15adc3c7414556268f71e9a31b(f);
            startTimeStats.stopMeasure("Lcom/my/target/eo;->setTimeChanged(F)V");
        }
    }

    static void safedk_eo_clinit_7ba87872869613235e2cdfa3fb2b3870() {
        cO = cm.bE();
        bi = cm.bE();
        az = cm.bE();
        bD = cm.bE();
        cQ = cm.bE();
        cS = cm.bE();
        cW = cm.bE();
        textSize = 18;
        cX = 18;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:31:0x028c  */
    private eo(Context p1, StartTimeStats p2) {
        super(p1, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eo;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/eo;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, 0);
        this.da = 96;
        this.db = 1.5f;
        cm.a(this, -1, -3806472);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) p1.getSystemService("window");
        if (windowManager != null) {
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        }
        float f = displayMetrics.density;
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        if (Math.max(i, i2) / Math.min(i, i2) < 1.5d) {
            this.db = 2.5f;
        } else {
            this.db = 1.5f;
        }
        float fMin = (((Math.min(i / f, i2 / f) - 600.0f) * 1.0f) / 600.0f) + 1.0f;
        int i3 = (int) (30.0f * fMin);
        textSize = (int) (18.0f * fMin);
        this.da = (int) (96.0f * fMin);
        cX = (int) (fMin * 18.0f);
        this.F = new by(p1);
        this.aw = cm.x(p1);
        this.bp = new by(p1);
        this.ch = new TextView(p1);
        this.cT = new TextView(p1);
        this.bk = new bv(p1);
        RelativeLayout relativeLayout = new RelativeLayout(p1);
        relativeLayout.setId(cQ);
        relativeLayout.setPadding(this.aw.n(20), this.aw.n(0), this.aw.n(20), this.aw.n(0));
        this.F.setId(cO);
        this.F.setContentDescription("close");
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.setMargins(this.aw.n(10), this.aw.n(10), this.aw.n(10), this.aw.n(10));
        layoutParams.addRule(11);
        this.F.setVisibility(8);
        this.F.setLayoutParams(layoutParams);
        this.cZ = new TextView(p1);
        this.cZ.setId(bD);
        this.cZ.setTextColor(-16777216);
        this.cZ.setTextSize(textSize);
        this.cZ.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(this.aw.n(20), 0, this.aw.n(20), 0);
        layoutParams2.addRule(3, cQ);
        this.cZ.setLayoutParams(layoutParams2);
        this.bk.setId(bi);
        this.bk.setContentDescription("icon");
        this.ch.setId(az);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(this.aw.n(4), 0, this.aw.n(4), 0);
        this.ch.setLines(1);
        this.ch.setEllipsize(TextUtils.TruncateAt.END);
        this.ch.setTypeface(null, 1);
        layoutParams3.addRule(1, bi);
        this.ch.setTextSize(i3);
        this.ch.setLayoutParams(layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(1, bi);
        layoutParams4.addRule(3, az);
        layoutParams4.setMargins(this.aw.n(4), 0, this.aw.n(4), 0);
        this.cT.setId(cS);
        this.cT.setTextSize(textSize);
        this.cT.setLines(1);
        this.cT.setEllipsize(TextUtils.TruncateAt.END);
        this.cT.setLayoutParams(layoutParams4);
        this.cY = new ev(p1);
        this.cY.setId(cW);
        this.cY.setPadding(0, this.aw.n(16), 0, this.aw.n(12));
        this.cY.setSideSlidesMargins(this.aw.n(20));
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams5.addRule(3, bD);
        this.cY.setLayoutParams(layoutParams5);
        RelativeLayout relativeLayout2 = new RelativeLayout(p1);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams6.addRule(15, -1);
        relativeLayout2.setLayoutParams(layoutParams6);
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
        }
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams7.setMargins(0, this.aw.n(20), 0, 0);
        relativeLayout.setLayoutParams(layoutParams7);
        if (relativeLayout != null) {
            relativeLayout2.addView(relativeLayout);
        }
        TextView textView3 = this.cZ;
        if (textView3 != null) {
            relativeLayout2.addView(textView3);
        }
        ev evVar = this.cY;
        if (evVar != null) {
            relativeLayout2.addView(evVar);
            if (relativeLayout2 != null) {
                addView(relativeLayout2);
            }
        } else {
            addView(relativeLayout2);
        }
        View view = this.F;
        if (view != null) {
            addView(view);
        }
        this.aX = new HashMap<>();
    }

    public void safedk_eo_setBanner_f307dc0f2df1abe07ac8b60440453984(com.my.target.core.models.banners.h p0) {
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
            int iN = this.aw.n(this.da);
            int iN2 = (int) (f * this.aw.n(this.da));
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
        this.cY.c(p0.getInterstitialAdCards());
    }

    public void safedk_eo_b_2b4e67d2f70ee3a8bec86b3a89bbe2e3(com.my.target.core.models.banners.h p0) {
    }

    public void safedk_eo_G_013751ec6a3306030a04f8768ae339a1() {
        this.F.setVisibility(0);
    }

    public boolean safedk_eo_isPlaying_1f5abfc9bf6bf514e8c6ea5544415b88() {
        return false;
    }

    public boolean safedk_eo_isPaused_ff19dd394852ac012ba039edb1ac38ae() {
        return false;
    }

    @NonNull
    public by safedk_eo_getSoundButton_9be3dc4a1a55ebd7ccca4b2a96151e9d() {
        return this.bp;
    }

    public View safedk_eo_getCloseButton_8e932b883e1f86d799a4a55f09119e8d() {
        return this.F;
    }

    public void safedk_eo_play_f10415a70786a49581000b707f65894f() {
    }

    public void safedk_eo_finish_eb90744254453d8b3e0dcf8bcf9053d5() {
    }

    public void safedk_eo_setTimeChanged_1e76ab15adc3c7414556268f71e9a31b(float p0) {
    }

    public void safedk_eo_resume_1205de300538846b4bc60d4d43b2e334() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void safedk_eo_setClickArea_6592613be33aaee2129ac47f511e5591(af p0) {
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
        this.cY.setOnPromoCardListener(this.ad);
    }

    public void safedk_eo_f_e1827b31a2181881a1a3a4405b375f28(boolean p0) {
    }

    public void safedk_eo_pause_3229cec88daad8859171ed0b82586425() {
    }

    @NonNull
    public int[] safedk_eo_getNumbersOfCurrentShowingCards_6b285a4dbbd47262d0d2a76615887bee() {
        int i = 0;
        int iFindFirstVisibleItemPosition = this.cY.getCardLayoutManager().findFirstVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = this.cY.getCardLayoutManager().findLastCompletelyVisibleItemPosition();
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

    public void safedk_eo_e_e449c64c8b8bf7f2e98544ab11d32dc9(int p0) {
    }

    public boolean safedk_eo_onTouch_7b6c0bb1c37c3be06aa242d5d8cac46d(View p0, MotionEvent p1) {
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

    protected void safedk_eo_setLayoutOrientation_6e5663a3aa8b598acb3a50f1639bc4f1(int p0) {
        super.setLayoutOrientation(p0);
        eq cardLayoutManager = this.cY.getCardLayoutManager();
        if (p0 == 1) {
            ((a) cardLayoutManager).a(this.db);
        } else {
            ((a) cardLayoutManager).a(3.8f);
        }
    }

    /* JADX INFO: compiled from: CarouselTabletView.java */
    static class a extends eq {
        private float dc;

        a(Context context) {
            super(context);
            this.dc = 2.5f;
        }

        @Override // com.my.target.eq, android.support.v7.widget.RecyclerView.LayoutManager
        public final void measureChildWithMargins(View child, int widthUsed, int heightUsed) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
            int width = (int) (getWidth() / this.dc);
            int i = this.dg;
            if (this.dn == 0) {
                this.dn = i;
            }
            if (getItemViewType(child) == 1) {
                layoutParams.leftMargin = this.dn;
                layoutParams.rightMargin = i;
            } else if (getItemViewType(child) == 2) {
                layoutParams.rightMargin = this.dn;
                layoutParams.leftMargin = i;
            } else {
                layoutParams.leftMargin = i;
                layoutParams.rightMargin = i;
            }
            child.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin + widthUsed, width, canScrollHorizontally()), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin + heightUsed, layoutParams.height, canScrollVertically()));
        }

        final void a(float f) {
            this.dc = f;
        }
    }
}
