package com.tapjoy;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes4.dex */
public class TJCloseButton extends ImageButton {
    private static final String a = null;
    private ClosePosition b;
    private boolean c;
    private boolean d;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJCloseButton;-><clinit>()V");
            safedk_TJCloseButton_clinit_e32d0fe7612b4f595a6cfbdf38352a37();
            startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TJCloseButton(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TJCloseButton(Context context, ClosePosition closePosition) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;Lcom/tapjoy/TJCloseButton$ClosePosition;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, closePosition, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;Lcom/tapjoy/TJCloseButton$ClosePosition;)V");
    }

    static /* synthetic */ boolean a(TJCloseButton tJCloseButton) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;->a(Lcom/tapjoy/TJCloseButton;)Z");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJCloseButton;->a(Lcom/tapjoy/TJCloseButton;)Z");
        boolean zSafedk_TJCloseButton_a_6499ad9785e62aae8369a8ac0a14ea5c = safedk_TJCloseButton_a_6499ad9785e62aae8369a8ac0a14ea5c(tJCloseButton);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton;->a(Lcom/tapjoy/TJCloseButton;)Z");
        return zSafedk_TJCloseButton_a_6499ad9785e62aae8369a8ac0a14ea5c;
    }

    static /* synthetic */ boolean b(TJCloseButton tJCloseButton) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;->b(Lcom/tapjoy/TJCloseButton;)Z");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJCloseButton;->b(Lcom/tapjoy/TJCloseButton;)Z");
        boolean zSafedk_TJCloseButton_b_d05e3a594e2bc3feff0863d1e168458c = safedk_TJCloseButton_b_d05e3a594e2bc3feff0863d1e168458c(tJCloseButton);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton;->b(Lcom/tapjoy/TJCloseButton;)Z");
        return zSafedk_TJCloseButton_b_d05e3a594e2bc3feff0863d1e168458c;
    }

    @Override // android.widget.ImageView, android.view.View
    @TargetApi(11)
    protected void onAttachedToWindow() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJCloseButton;->onAttachedToWindow()V");
        safedk_TJCloseButton_onAttachedToWindow_8a74d68b77df658b2dc4525e832ec467();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton;->onAttachedToWindow()V");
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    void setClickableRequested(boolean clickable) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;->setClickableRequested(Z)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJCloseButton;->setClickableRequested(Z)V");
            safedk_TJCloseButton_setClickableRequested_6c1683f296498d457197b5a2faee553c(clickable);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton;->setClickableRequested(Z)V");
        }
    }

    static boolean safedk_TJCloseButton_a_6499ad9785e62aae8369a8ac0a14ea5c(TJCloseButton p0) {
        return p0.c;
    }

    static boolean safedk_TJCloseButton_b_d05e3a594e2bc3feff0863d1e168458c(TJCloseButton p0) {
        p0.d = false;
        return false;
    }

    static void safedk_TJCloseButton_clinit_e32d0fe7612b4f595a6cfbdf38352a37() {
        a = TJCloseButton.class.getSimpleName();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class ClosePosition {
        public static final ClosePosition BOTTOM_CENTER = null;
        public static final ClosePosition BOTTOM_LEFT = null;
        public static final ClosePosition BOTTOM_RIGHT = null;
        public static final ClosePosition CENTER = null;
        public static final ClosePosition TOP_CENTER = null;
        public static final ClosePosition TOP_LEFT = null;
        public static final ClosePosition TOP_RIGHT = null;
        private static final /* synthetic */ ClosePosition[] b = null;
        final RelativeLayout.LayoutParams a;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton$ClosePosition;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJCloseButton$ClosePosition;-><clinit>()V");
            safedk_TJCloseButton$ClosePosition_clinit_e137e906539b8830ae6be0cad43e74c9();
            startTimeStats.stopMeasure("Lcom/tapjoy/TJCloseButton$ClosePosition;-><clinit>()V");
        }

        public static ClosePosition valueOf(String name) {
            return (ClosePosition) Enum.valueOf(ClosePosition.class, name);
        }

        public static ClosePosition[] values() {
            return (ClosePosition[]) b.clone();
        }

        static void safedk_TJCloseButton$ClosePosition_clinit_e137e906539b8830ae6be0cad43e74c9() {
            TOP_LEFT = new ClosePosition("TOP_LEFT", 0, new int[]{10, 9});
            TOP_CENTER = new ClosePosition("TOP_CENTER", 1, new int[]{10, 14});
            TOP_RIGHT = new ClosePosition("TOP_RIGHT", 2, new int[]{10, 11});
            CENTER = new ClosePosition("CENTER", 3, new int[]{13});
            BOTTOM_LEFT = new ClosePosition("BOTTOM_LEFT", 4, new int[]{12, 9});
            BOTTOM_CENTER = new ClosePosition("BOTTOM_CENTER", 5, new int[]{12, 14});
            BOTTOM_RIGHT = new ClosePosition("BOTTOM_RIGHT", 6, new int[]{12, 11});
            b = new ClosePosition[]{TOP_LEFT, TOP_CENTER, TOP_RIGHT, CENTER, BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT};
        }

        private ClosePosition(String str, int i, int[] layoutParams) {
            super(str, i);
            this.a = new RelativeLayout.LayoutParams(-2, -2);
            for (int i2 : layoutParams) {
                this.a.addRule(i2);
            }
            int deviceScreenDensityScale = (int) ((-10.0f) * TapjoyConnectCore.getDeviceScreenDensityScale());
            this.a.setMargins(0, deviceScreenDensityScale, deviceScreenDensityScale, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private TJCloseButton(Context p1, StartTimeStats p2) {
        this(p1, ClosePosition.TOP_RIGHT);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;)V")) {
            this(p1, ClosePosition.TOP_RIGHT);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TJCloseButton(Context p1, ClosePosition p2, StartTimeStats p3) throws Throwable {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;Lcom/tapjoy/TJCloseButton$ClosePosition;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TJCloseButton;-><init>(Landroid/content/Context;Lcom/tapjoy/TJCloseButton$ClosePosition;)V")) {
            return;
        }
        super(p1);
        this.c = true;
        this.b = p2;
        Bitmap bitmapLoadBitmapFromJar = TapjoyUtil.loadBitmapFromJar("tj_close_button.png", p1);
        if (bitmapLoadBitmapFromJar == null) {
            try {
                bitmapLoadBitmapFromJar = BitmapFactory.decodeResource(p1.getResources(), p1.getResources().getIdentifier("tj_close_button", "drawable", p1.getPackageName()));
            } catch (Exception e) {
                TapjoyLog.w(a, "Could not find close button asset");
            }
        }
        setImageBitmap(bitmapLoadBitmapFromJar);
        setBackgroundColor(16777215);
        setLayoutParams(this.b.a);
    }

    @TargetApi(11)
    protected void safedk_TJCloseButton_onAttachedToWindow_8a74d68b77df658b2dc4525e832ec467() {
        if (Build.VERSION.SDK_INT >= 12) {
            setAlpha(0.0f);
            setVisibility(0);
            this.d = true;
            setClickable(false);
            new Handler().postDelayed(new Runnable() { // from class: com.tapjoy.TJCloseButton.1
                @Override // java.lang.Runnable
                @SuppressLint({"NewApi"})
                public final void run() {
                    TJCloseButton.this.animate().alpha(1.0f).setDuration(500L).setListener(new Animator.AnimatorListener() { // from class: com.tapjoy.TJCloseButton.1.1
                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator arg0) {
                            TJCloseButton.this.setClickable(TJCloseButton.a(TJCloseButton.this));
                            TJCloseButton.b(TJCloseButton.this);
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator arg0) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator arg0) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator arg0) {
                            TJCloseButton.this.setClickable(TJCloseButton.a(TJCloseButton.this));
                            TJCloseButton.b(TJCloseButton.this);
                        }
                    });
                }
            }, 2000L);
        }
    }

    void safedk_TJCloseButton_setClickableRequested_6c1683f296498d457197b5a2faee553c(boolean p0) {
        this.c = p0;
        if (!this.d) {
            setClickable(p0);
        }
    }
}
