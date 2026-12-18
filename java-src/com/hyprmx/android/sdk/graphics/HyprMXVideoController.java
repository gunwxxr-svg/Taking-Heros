package com.hyprmx.android.sdk.graphics;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.Utils;
import com.hyprmx.android.sdk.utility.ViewId;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXVideoController extends RelativeLayout {
    private final HyprMXCloseButton a;
    private final ImageView b;
    private final TextView c;
    private final Context d;
    private SimpleDateFormat e;

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXVideoController(Context context, boolean showCloseButton) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;-><init>(Landroid/content/Context;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, showCloseButton, startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;-><init>(Landroid/content/Context;Z)V");
    }

    private ViewGroup.LayoutParams a() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->a()Landroid/view/ViewGroup$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (ViewGroup.LayoutParams) DexBridge.generateEmptyObject("Landroid/view/ViewGroup$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->a()Landroid/view/ViewGroup$LayoutParams;");
        ViewGroup.LayoutParams layoutParamsSafedk_HyprMXVideoController_a_d2b78140103083802e26dc59125bd3f9 = safedk_HyprMXVideoController_a_d2b78140103083802e26dc59125bd3f9();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->a()Landroid/view/ViewGroup$LayoutParams;");
        return layoutParamsSafedk_HyprMXVideoController_a_d2b78140103083802e26dc59125bd3f9;
    }

    private ViewGroup.LayoutParams b() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->b()Landroid/view/ViewGroup$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (ViewGroup.LayoutParams) DexBridge.generateEmptyObject("Landroid/view/ViewGroup$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->b()Landroid/view/ViewGroup$LayoutParams;");
        ViewGroup.LayoutParams layoutParamsSafedk_HyprMXVideoController_b_5148f5667485df5fbbc1ae0d8454bb2a = safedk_HyprMXVideoController_b_5148f5667485df5fbbc1ae0d8454bb2a();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->b()Landroid/view/ViewGroup$LayoutParams;");
        return layoutParamsSafedk_HyprMXVideoController_b_5148f5667485df5fbbc1ae0d8454bb2a;
    }

    private RelativeLayout.LayoutParams c() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->c()Landroid/widget/RelativeLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (RelativeLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/RelativeLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->c()Landroid/widget/RelativeLayout$LayoutParams;");
        RelativeLayout.LayoutParams layoutParamsSafedk_HyprMXVideoController_c_712806a15866d410a77fd49fae829880 = safedk_HyprMXVideoController_c_712806a15866d410a77fd49fae829880();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->c()Landroid/widget/RelativeLayout$LayoutParams;");
        return layoutParamsSafedk_HyprMXVideoController_c_712806a15866d410a77fd49fae829880;
    }

    public static RelativeLayout.LayoutParams getVideoControllerLayout(Activity activity) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->getVideoControllerLayout(Landroid/app/Activity;)Landroid/widget/RelativeLayout$LayoutParams;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (RelativeLayout.LayoutParams) DexBridge.generateEmptyObject("Landroid/widget/RelativeLayout$LayoutParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->getVideoControllerLayout(Landroid/app/Activity;)Landroid/widget/RelativeLayout$LayoutParams;");
        RelativeLayout.LayoutParams layoutParamsSafedk_HyprMXVideoController_getVideoControllerLayout_0b1562828851f9a9045fc020e0e3a76a = safedk_HyprMXVideoController_getVideoControllerLayout_0b1562828851f9a9045fc020e0e3a76a(activity);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->getVideoControllerLayout(Landroid/app/Activity;)Landroid/widget/RelativeLayout$LayoutParams;");
        return layoutParamsSafedk_HyprMXVideoController_getVideoControllerLayout_0b1562828851f9a9045fc020e0e3a76a;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setCloseButtonOnClickListener(View.OnClickListener onClickListener) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->setCloseButtonOnClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->setCloseButtonOnClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_HyprMXVideoController_setCloseButtonOnClickListener_d30b5d5dbd7b10fb66a06282f94ab8b4(onClickListener);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->setCloseButtonOnClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    public void showCloseButton(boolean visible) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->showCloseButton(Z)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->showCloseButton(Z)V");
            safedk_HyprMXVideoController_showCloseButton_c7ca6e79df7b270099350dd5d0e38af9(visible);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->showCloseButton(Z)V");
        }
    }

    public void updateDurationWidget(int remainingTime) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->updateDurationWidget(I)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->updateDurationWidget(I)V");
            safedk_HyprMXVideoController_updateDurationWidget_606ebb8ae73be816f139551c86d0553e(remainingTime);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;->updateDurationWidget(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HyprMXVideoController(Context p1, boolean p2, StartTimeStats p3) {
        Bitmap bitmap;
        super(p1);
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;-><init>(Landroid/content/Context;Z)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/graphics/HyprMXVideoController;-><init>(Landroid/content/Context;Z)V")) {
            return;
        }
        super(p1);
        this.e = new SimpleDateFormat("mm:ss", Locale.US);
        Utils.assertRunningOnMainThread();
        this.d = p1;
        this.e.setTimeZone(TimeZone.getTimeZone("GMT"));
        setId(ViewId.VIDEO_CONTROLLER_VIEW_ID);
        setTag(getClass().getSimpleName());
        setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(12.0f);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setAlpha(180);
        setBackground(gradientDrawable);
        this.a = new HyprMXCloseButton(this.d);
        this.a.setId(651);
        Utils.assertRunningOnMainThread();
        float f = getResources().getDisplayMetrics().density;
        if (f == 0.75f) {
            bitmap = BitmapDrawables.LOGO_MDPI.getBitmap();
        } else if (f >= 1.0f && f < 1.5f) {
            bitmap = BitmapDrawables.LOGO_MDPI.getBitmap();
        } else if (f == 1.5f) {
            bitmap = BitmapDrawables.LOGO_HDPI.getBitmap();
        } else if (f > 1.5f && f <= 2.0f) {
            bitmap = BitmapDrawables.LOGO_HDPI.getBitmap();
        } else {
            bitmap = BitmapDrawables.LOGO_XXHDPI.getBitmap();
        }
        ImageView imageView = new ImageView(this.d);
        imageView.setImageBitmap(bitmap);
        imageView.setId(652);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setAdjustViewBounds(true);
        this.b = imageView;
        Utils.assertRunningOnMainThread();
        TextView textView = new TextView(this.d);
        textView.setId(653);
        textView.setText("00:00");
        textView.setSingleLine();
        textView.setTextColor(-1);
        textView.setTextSize(0, HyprMXViewUtilities.convertDpToPixel(15, this.d));
        this.c = textView;
        if (!p2) {
            View view = this.b;
            ViewGroup.LayoutParams layoutParamsA = a();
            if (view != null) {
                addView(view, layoutParamsA);
            }
            View view2 = this.a;
            ViewGroup.LayoutParams layoutParamsB = b();
            if (view2 != null) {
                addView(view2, layoutParamsB);
            }
            View view3 = this.c;
            RelativeLayout.LayoutParams layoutParamsC = c();
            if (view3 != null) {
                addView(view3, layoutParamsC);
            }
            this.a.setVisibility(4);
            return;
        }
        View view4 = this.a;
        ViewGroup.LayoutParams layoutParamsA2 = a();
        if (view4 != null) {
            addView(view4, layoutParamsA2);
        }
        View view5 = this.b;
        ViewGroup.LayoutParams layoutParamsB2 = b();
        if (view5 != null) {
            addView(view5, layoutParamsB2);
        }
        View view6 = this.c;
        RelativeLayout.LayoutParams layoutParamsC2 = c();
        if (view6 != null) {
            addView(view6, layoutParamsC2);
        }
    }

    private ViewGroup.LayoutParams safedk_HyprMXVideoController_a_d2b78140103083802e26dc59125bd3f9() {
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.setMargins(HyprMXViewUtilities.convertDpToPixel(12, this.d), HyprMXViewUtilities.convertDpToPixel(8, this.d), 0, HyprMXViewUtilities.convertDpToPixel(8, this.d));
        return layoutParams;
    }

    private ViewGroup.LayoutParams safedk_HyprMXVideoController_b_5148f5667485df5fbbc1ae0d8454bb2a() {
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(14);
        layoutParams.setMargins(0, HyprMXViewUtilities.convertDpToPixel(8, this.d), 0, HyprMXViewUtilities.convertDpToPixel(8, this.d));
        return layoutParams;
    }

    private RelativeLayout.LayoutParams safedk_HyprMXVideoController_c_712806a15866d410a77fd49fae829880() {
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, HyprMXViewUtilities.convertDpToPixel(8, this.d), HyprMXViewUtilities.convertDpToPixel(12, this.d), HyprMXViewUtilities.convertDpToPixel(8, this.d));
        return layoutParams;
    }

    public void safedk_HyprMXVideoController_setCloseButtonOnClickListener_d30b5d5dbd7b10fb66a06282f94ab8b4(View.OnClickListener p0) {
        Utils.assertRunningOnMainThread();
        this.a.setOnClickListener(p0);
    }

    public void safedk_HyprMXVideoController_updateDurationWidget_606ebb8ae73be816f139551c86d0553e(int p0) {
        Utils.assertRunningOnMainThread();
        if (p0 >= 0) {
            this.c.setText(this.e.format(Integer.valueOf(p0)));
        }
    }

    public void safedk_HyprMXVideoController_showCloseButton_c7ca6e79df7b270099350dd5d0e38af9(boolean p0) {
        if (p0) {
            this.b.setLayoutParams(b());
            this.c.setLayoutParams(c());
            this.a.setVisibility(0);
            this.a.setLayoutParams(a());
            return;
        }
        this.a.setVisibility(4);
        this.b.setLayoutParams(a());
        this.c.setLayoutParams(c());
    }

    public static RelativeLayout.LayoutParams safedk_HyprMXVideoController_getVideoControllerLayout_0b1562828851f9a9045fc020e0e3a76a(Activity p0) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        p0.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int iConvertDpToPixel = HyprMXViewUtilities.convertDpToPixel(34, p0);
        int iConvertDpToPixel2 = HyprMXViewUtilities.convertDpToPixel(34, p0);
        int iConvertDpToPixel3 = HyprMXViewUtilities.convertDpToPixel(34, p0);
        int iConvertDpToPixel4 = -1;
        if (displayMetrics.widthPixels > iConvertDpToPixel + 270 + iConvertDpToPixel2) {
            iConvertDpToPixel3 = HyprMXViewUtilities.convertDpToPixel(35, p0);
            iConvertDpToPixel4 = HyprMXViewUtilities.convertDpToPixel(270, p0);
            iConvertDpToPixel2 = 0;
            iConvertDpToPixel = 0;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iConvertDpToPixel4, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        layoutParams.setMargins(iConvertDpToPixel, 0, iConvertDpToPixel2, iConvertDpToPixel3);
        return layoutParams;
    }
}
