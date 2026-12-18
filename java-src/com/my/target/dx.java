package com.my.target;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.TypedValue;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.my.target.nativeads.views.MediaAdView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: InterstitialImageView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dx extends RelativeLayout {
    private static final int ar = 0;

    @NonNull
    private final by F;

    @NonNull
    private final RelativeLayout.LayoutParams as;

    @NonNull
    private final bx at;

    @NonNull
    private final RelativeLayout.LayoutParams au;

    @NonNull
    private final bu av;

    @NonNull
    private final cm aw;

    @Nullable
    private ImageData ax;

    @Nullable
    private ImageData ay;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dx;-><clinit>()V");
            safedk_dx_clinit_e10e1bab8c19862821359c0bd0a34f3b();
            startTimeStats.stopMeasure("Lcom/my/target/dx;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dx(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/dx;-><init>(Landroid/content/Context;)V");
    }

    private void F() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;->F()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dx;->F()V");
            safedk_dx_F_8dcc5c097e7e5109c95fa87f64bd6996();
            startTimeStats.stopMeasure("Lcom/my/target/dx;->F()V");
        }
    }

    public final void a(@Nullable ImageData imageData, @Nullable ImageData imageData2, @Nullable ImageData imageData3) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;->a(Lcom/my/target/common/models/ImageData;Lcom/my/target/common/models/ImageData;Lcom/my/target/common/models/ImageData;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dx;->a(Lcom/my/target/common/models/ImageData;Lcom/my/target/common/models/ImageData;Lcom/my/target/common/models/ImageData;)V");
            safedk_dx_a_bd629d4a3a585f12d4c845125609e678(imageData, imageData2, imageData3);
            startTimeStats.stopMeasure("Lcom/my/target/dx;->a(Lcom/my/target/common/models/ImageData;Lcom/my/target/common/models/ImageData;Lcom/my/target/common/models/ImageData;)V");
        }
    }

    @NonNull
    public final by getCloseButton() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;->getCloseButton()Lcom/my/target/by;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (by) DexBridge.generateEmptyObject("Lcom/my/target/by;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dx;->getCloseButton()Lcom/my/target/by;");
        by byVarSafedk_dx_getCloseButton_e4bc31d1786ffda353522c3506c12b87 = safedk_dx_getCloseButton_e4bc31d1786ffda353522c3506c12b87();
        startTimeStats.stopMeasure("Lcom/my/target/dx;->getCloseButton()Lcom/my/target/by;");
        return byVarSafedk_dx_getCloseButton_e4bc31d1786ffda353522c3506c12b87;
    }

    @NonNull
    public final ImageView getImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;->getImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dx;->getImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_dx_getImageView_449475133ebfb1d9c317ce23a1b75447 = safedk_dx_getImageView_449475133ebfb1d9c317ce23a1b75447();
        startTimeStats.stopMeasure("Lcom/my/target/dx;->getImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_dx_getImageView_449475133ebfb1d9c317ce23a1b75447;
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(Configuration newConfig) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onConfigurationChanged(newConfig);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dx;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_dx_onConfigurationChanged_adad01e37292702942793c9df4b26f7c(newConfig);
        startTimeStats.stopMeasure("Lcom/my/target/dx;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setAgeRestrictions(@NonNull String ageRestrictions) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;->setAgeRestrictions(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/dx;->setAgeRestrictions(Ljava/lang/String;)V");
            safedk_dx_setAgeRestrictions_debdbc7f4075f7b461f8e31da6f0bead(ageRestrictions);
            startTimeStats.stopMeasure("Lcom/my/target/dx;->setAgeRestrictions(Ljava/lang/String;)V");
        }
    }

    static void safedk_dx_clinit_e10e1bab8c19862821359c0bd0a34f3b() {
        ar = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private dx(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/dx;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/dx;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        setBackgroundColor(0);
        this.aw = cm.x(p1);
        this.at = new bx(p1);
        this.at.setId(ar);
        this.au = new RelativeLayout.LayoutParams(-2, -2);
        this.au.addRule(13);
        this.at.setLayoutParams(this.au);
        bx bxVar = this.at;
        if (bxVar != null) {
            addView(bxVar);
        }
        this.F = new by(p1);
        this.F.b(bq.i((int) TypedValue.applyDimension(1, 28.0f, p1.getResources().getDisplayMetrics())), false);
        this.as = new RelativeLayout.LayoutParams(-2, -2);
        this.as.addRule(7, ar);
        this.as.addRule(6, ar);
        this.F.setLayoutParams(this.as);
        this.av = new bu(p1);
        by byVar = this.F;
        if (byVar != null) {
            addView(byVar);
        }
        bu buVar = this.av;
        if (buVar != null) {
            addView(buVar);
        }
    }

    @NonNull
    public by safedk_dx_getCloseButton_e4bc31d1786ffda353522c3506c12b87() {
        return this.F;
    }

    @NonNull
    public ImageView safedk_dx_getImageView_449475133ebfb1d9c317ce23a1b75447() {
        return this.at;
    }

    public void safedk_dx_a_bd629d4a3a585f12d4c845125609e678(ImageData p0, ImageData p1, ImageData p2) {
        this.ay = p0;
        this.ax = p1;
        Bitmap bitmap = null;
        if (p2 != null) {
            bitmap = p2.getBitmap();
        }
        if (bitmap != null) {
            this.F.b(bitmap, true);
            RelativeLayout.LayoutParams layoutParams = this.as;
            RelativeLayout.LayoutParams layoutParams2 = this.as;
            int i = -this.F.getMeasuredWidth();
            layoutParams2.leftMargin = i;
            layoutParams.bottomMargin = i;
        }
        F();
    }

    public void safedk_dx_setAgeRestrictions_debdbc7f4075f7b461f8e31da6f0bead(String p0) {
        this.av.c(1, -7829368);
        this.av.setPadding(this.aw.n(2), 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        int iN = this.aw.n(10);
        layoutParams.topMargin = iN;
        layoutParams.leftMargin = iN;
        layoutParams.addRule(5, ar);
        layoutParams.addRule(6, ar);
        this.av.setLayoutParams(layoutParams);
        this.av.setTextColor(MediaAdView.COLOR_PLACEHOLDER_GRAY);
        this.av.a(1, MediaAdView.COLOR_PLACEHOLDER_GRAY, this.aw.n(3));
        this.av.setBackgroundColor(1711276032);
        this.av.setText(p0);
    }

    protected void safedk_dx_onConfigurationChanged_adad01e37292702942793c9df4b26f7c(Configuration p0) {
        super.onConfigurationChanged(p0);
        F();
    }

    private void safedk_dx_F_8dcc5c097e7e5109c95fa87f64bd6996() {
        WindowManager windowManager = (WindowManager) getContext().getApplicationContext().getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            ImageData imageData = ((float) defaultDisplay.getWidth()) / ((float) defaultDisplay.getHeight()) > 1.0f ? this.ay : this.ax;
            if (imageData == null) {
                imageData = this.ay != null ? this.ay : this.ax;
            }
            if (imageData != null) {
                this.at.setImageData(imageData);
            }
        }
    }
}
