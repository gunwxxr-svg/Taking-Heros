package com.hyprmx.android.sdk.graphics;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class HyprMXSkipController extends RelativeLayout {
    public static final int SKIP_CONTROLLER_TEXTVIEW_ID = 550;
    boolean a;
    boolean b;
    boolean c;
    private TextView d;
    private int e;
    private int f;
    private int g;
    private Listener h;
    private SimpleDateFormat i;

    public interface Listener {
        void onSkipOffsetReached();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXSkipController(Context context, int skipOffset) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;-><init>(Landroid/content/Context;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, skipOffset, startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;-><init>(Landroid/content/Context;I)V");
    }

    public void forceVisibility(int visibility) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->forceVisibility(I)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->forceVisibility(I)V");
            safedk_HyprMXSkipController_forceVisibility_230cba83bc16881c499de4d0cc651cdd(visibility);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->forceVisibility(I)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean performClick() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->performClick()Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.performClick();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->performClick()Z");
        boolean zSafedk_HyprMXSkipController_performClick_d611e62dda618444626acba88cceceb7 = safedk_HyprMXSkipController_performClick_d611e62dda618444626acba88cceceb7();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->performClick()Z");
        return zSafedk_HyprMXSkipController_performClick_d611e62dda618444626acba88cceceb7;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.setOnClickListener(l);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
        safedk_HyprMXSkipController_setOnClickListener_475bd2b7ba92fa7a65ef45e2ad83dcec(l);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
    }

    public void setOnSkipOffsetReachedListener(Listener listener) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setOnSkipOffsetReachedListener(Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController$Listener;)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setOnSkipOffsetReachedListener(Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController$Listener;)V");
            safedk_HyprMXSkipController_setOnSkipOffsetReachedListener_8c637089cfafd3772d0aeeef444cd9c3(listener);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setOnSkipOffsetReachedListener(Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController$Listener;)V");
        }
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setVisibility(I)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.setVisibility(visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setVisibility(I)V");
        safedk_HyprMXSkipController_setVisibility_fb227be7761cb38374f5c388454f48f9(visibility);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->setVisibility(I)V");
    }

    public void updateDurationWidget(int elapsedTime, int remainingTime) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->updateDurationWidget(II)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->updateDurationWidget(II)V");
            safedk_HyprMXSkipController_updateDurationWidget_1272a27aba1d3838ae3417f198abb194(elapsedTime, remainingTime);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;->updateDurationWidget(II)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private HyprMXSkipController(Context p1, int p2, StartTimeStats p3) {
        super(p1);
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;-><init>(Landroid/content/Context;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/graphics/HyprMXSkipController;-><init>(Landroid/content/Context;I)V")) {
            return;
        }
        super(p1);
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.a = false;
        this.b = false;
        this.c = false;
        this.i = new SimpleDateFormat("ss", Locale.US);
        Utils.assertRunningOnMainThread();
        setId(Utils.generateViewIdCompat());
        setTag(getClass().getSimpleName());
        this.e = p2;
        setVisibility(4);
        setClickable(false);
        Utils.assertRunningOnMainThread();
        TextView textView = new TextView(getContext());
        textView.setId(550);
        textView.setText(String.format(Locale.US, "Skip in %d", 30));
        textView.setSingleLine();
        textView.setTextColor(-1);
        textView.setTextSize(0, HyprMXViewUtilities.convertDpToPixel(15, getContext()));
        textView.setWidth(HyprMXViewUtilities.convertDpToPixel(80, getContext()));
        textView.setGravity(17);
        textView.setPadding(0, HyprMXViewUtilities.convertDpToPixel(8, getContext()), 0, HyprMXViewUtilities.convertDpToPixel(8, getContext()));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(12.0f);
        gradientDrawable.setColor(-16777216);
        gradientDrawable.setAlpha(180);
        textView.setBackground(gradientDrawable);
        this.d = textView;
        TextView textView2 = this.d;
        if (textView2 != null) {
            addView(textView2);
        }
    }

    public void safedk_HyprMXSkipController_setVisibility_fb227be7761cb38374f5c388454f48f9(int p0) {
        if (this.f - this.e > -1000 && this.f - this.e < 3000 && this.g >= 1000) {
            super.setVisibility(0);
        } else {
            super.setVisibility(p0);
        }
    }

    public void safedk_HyprMXSkipController_forceVisibility_230cba83bc16881c499de4d0cc651cdd(int p0) {
        super.setVisibility(p0);
    }

    public void safedk_HyprMXSkipController_updateDurationWidget_1272a27aba1d3838ae3417f198abb194(int p0, int p1) {
        Utils.assertRunningOnMainThread();
        this.f = p0;
        this.g = p1;
        if (this.e - p0 > 0) {
            this.d.setText("Skip in " + this.i.format(Integer.valueOf((((this.e - p0) + 999) / 1000) * 1000)));
        } else {
            this.d.setText("Skip Ad");
            setClickable(true);
            if (!this.b) {
                this.b = true;
                if (this.e != 0 && this.h != null) {
                    this.h.onSkipOffsetReached();
                }
                if (getVisibility() == 0) {
                    this.c = true;
                }
            }
        }
        if (p0 - this.e >= 0 && p0 - this.e < 3000) {
            setVisibility(0);
        }
        if ((p0 - this.e > 3000 || p1 < 1000) && !this.a && !this.c) {
            setVisibility(8);
            this.a = true;
        }
    }

    public void safedk_HyprMXSkipController_setOnClickListener_475bd2b7ba92fa7a65ef45e2ad83dcec(View.OnClickListener p0) {
        super.setOnClickListener(p0);
        setClickable(false);
    }

    public void safedk_HyprMXSkipController_setOnSkipOffsetReachedListener_8c637089cfafd3772d0aeeef444cd9c3(Listener p0) {
        this.h = p0;
    }

    public boolean safedk_HyprMXSkipController_performClick_d611e62dda618444626acba88cceceb7() {
        this.g = 0;
        return super.performClick();
    }
}
