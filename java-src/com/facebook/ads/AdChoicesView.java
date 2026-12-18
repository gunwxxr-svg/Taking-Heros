package com.facebook.ads;

import android.content.Context;
import android.graphics.Paint;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.t.e;
import com.facebook.ads.internal.t.g;
import com.facebook.ads.internal.w.b.j;
import com.facebook.ads.internal.w.b.x;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AdChoicesView extends RelativeLayout {
    private final NativeAdBase a;
    private final float b;
    private boolean c;
    private TextView d;
    private String e;

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public AdChoicesView(Context context, NativeAdBase nativeAdBase) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdBase, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public AdChoicesView(Context context, NativeAdBase nativeAdBase, @Nullable NativeAdLayout nativeAdLayout) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdBase, nativeAdLayout, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AdChoicesView(Context p1, NativeAdBase p2, NativeAdLayout p3, StartTimeStats p4) {
        this(p1, p2, false, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Lcom/facebook/ads/NativeAdLayout;)V")) {
            this(p1, p2, false, p3);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AdChoicesView(Context p1, NativeAdBase p2, StartTimeStats p3) {
        this(p1, p2, false);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;)V")) {
            this(p1, p2, false);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public AdChoicesView(Context context, NativeAdBase nativeAdBase, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Z)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdBase, z, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Z)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated
    public AdChoicesView(Context context, NativeAdBase nativeAdBase, boolean z, @Nullable NativeAdLayout nativeAdLayout) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;ZLcom/facebook/ads/NativeAdLayout;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdBase, z, nativeAdLayout, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;ZLcom/facebook/ads/NativeAdLayout;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdChoicesView(Context p1, NativeAdBase p2, boolean p3, NativeAdLayout p4, StartTimeStats p5) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;ZLcom/facebook/ads/NativeAdLayout;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;ZLcom/facebook/ads/NativeAdLayout;)V")) {
            return;
        }
        super(p1);
        this.c = false;
        this.a = p2;
        this.b = x.b;
        this.a.f().a(p4);
        if (this.a.isAdLoaded() && !this.a.g().g()) {
            setVisibility(8);
            return;
        }
        this.e = this.a.getAdChoicesText();
        if (TextUtils.isEmpty(this.e)) {
            this.e = "AdChoices";
        }
        g gVarO = this.a.f().o();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.AdChoicesView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                if (AdChoicesView.a(AdChoicesView.this)) {
                    AdChoicesView.b(AdChoicesView.this).f().y();
                } else {
                    AdChoicesView.c(AdChoicesView.this);
                }
                return true;
            }
        });
        this.d = new TextView(getContext());
        View view = this.d;
        if (view != null) {
            addView(view);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        if (!p3 || gVarO == null) {
            this.c = true;
        } else {
            ImageView imageView = new ImageView(getContext());
            if (imageView != null) {
                addView(imageView);
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(Math.round(gVarO.b() * this.b), Math.round(gVarO.c() * this.b));
            layoutParams3.addRule(9);
            layoutParams3.addRule(15, -1);
            layoutParams3.setMargins(Math.round(4.0f * this.b), Math.round(2.0f * this.b), Math.round(2.0f * this.b), Math.round(2.0f * this.b));
            imageView.setLayoutParams(layoutParams3);
            e.a(gVarO, imageView);
            layoutParams2.addRule(11, imageView.getId());
            layoutParams2.width = 0;
            layoutParams.width = Math.round((gVarO.b() + 4) * this.b);
            layoutParams.height = Math.round((gVarO.c() + 2) * this.b);
            this.c = false;
        }
        setLayoutParams(layoutParams);
        layoutParams2.addRule(15, -1);
        this.d.setLayoutParams(layoutParams2);
        this.d.setSingleLine();
        this.d.setText(this.e);
        this.d.setTextSize(10.0f);
        this.d.setTextColor(-4341303);
        j.a(this, j.m);
        j.a(this.d, j.m);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AdChoicesView(Context p1, NativeAdBase p2, boolean p3, StartTimeStats p4) {
        this(p1, p2, p3, (NativeAdLayout) null);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Z)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/AdChoicesView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdBase;Z)V")) {
            this(p1, p2, p3, (NativeAdLayout) null);
        }
    }

    static /* synthetic */ boolean a(AdChoicesView adChoicesView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;->a(Lcom/facebook/ads/AdChoicesView;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdChoicesView;->a(Lcom/facebook/ads/AdChoicesView;)Z");
        boolean zSafedk_AdChoicesView_a_8bb87155e993dda493d3696f190ba810 = safedk_AdChoicesView_a_8bb87155e993dda493d3696f190ba810(adChoicesView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;->a(Lcom/facebook/ads/AdChoicesView;)Z");
        return zSafedk_AdChoicesView_a_8bb87155e993dda493d3696f190ba810;
    }

    static /* synthetic */ boolean a(AdChoicesView adChoicesView, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;->a(Lcom/facebook/ads/AdChoicesView;Z)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdChoicesView;->a(Lcom/facebook/ads/AdChoicesView;Z)Z");
        boolean zSafedk_AdChoicesView_a_4861cfdca0b294c0d5ff162c3867483c = safedk_AdChoicesView_a_4861cfdca0b294c0d5ff162c3867483c(adChoicesView, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;->a(Lcom/facebook/ads/AdChoicesView;Z)Z");
        return zSafedk_AdChoicesView_a_4861cfdca0b294c0d5ff162c3867483c;
    }

    static /* synthetic */ NativeAdBase b(AdChoicesView adChoicesView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;->b(Lcom/facebook/ads/AdChoicesView;)Lcom/facebook/ads/NativeAdBase;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdChoicesView;->b(Lcom/facebook/ads/AdChoicesView;)Lcom/facebook/ads/NativeAdBase;");
        NativeAdBase nativeAdBaseSafedk_AdChoicesView_b_71247036691d0b14c1bcb2fa931e88db = safedk_AdChoicesView_b_71247036691d0b14c1bcb2fa931e88db(adChoicesView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;->b(Lcom/facebook/ads/AdChoicesView;)Lcom/facebook/ads/NativeAdBase;");
        return nativeAdBaseSafedk_AdChoicesView_b_71247036691d0b14c1bcb2fa931e88db;
    }

    static /* synthetic */ void c(AdChoicesView adChoicesView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;->c(Lcom/facebook/ads/AdChoicesView;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdChoicesView;->c(Lcom/facebook/ads/AdChoicesView;)V");
            safedk_AdChoicesView_c_8a58614f64454b63696186e980575927(adChoicesView);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;->c(Lcom/facebook/ads/AdChoicesView;)V");
        }
    }

    static /* synthetic */ TextView d(AdChoicesView adChoicesView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;->d(Lcom/facebook/ads/AdChoicesView;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdChoicesView;->d(Lcom/facebook/ads/AdChoicesView;)Landroid/widget/TextView;");
        TextView textViewSafedk_AdChoicesView_d_17df0f41dd6f85c6299197ab8af63526 = safedk_AdChoicesView_d_17df0f41dd6f85c6299197ab8af63526(adChoicesView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;->d(Lcom/facebook/ads/AdChoicesView;)Landroid/widget/TextView;");
        return textViewSafedk_AdChoicesView_d_17df0f41dd6f85c6299197ab8af63526;
    }

    static /* synthetic */ void e(AdChoicesView adChoicesView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/AdChoicesView;->e(Lcom/facebook/ads/AdChoicesView;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/AdChoicesView;->e(Lcom/facebook/ads/AdChoicesView;)V");
            safedk_AdChoicesView_e_ddd17babfd9d95c202d1b2b3def17640(adChoicesView);
            startTimeStats.stopMeasure("Lcom/facebook/ads/AdChoicesView;->e(Lcom/facebook/ads/AdChoicesView;)V");
        }
    }

    static boolean safedk_AdChoicesView_a_4861cfdca0b294c0d5ff162c3867483c(AdChoicesView p0, boolean p1) {
        p0.c = p1;
        return p1;
    }

    static boolean safedk_AdChoicesView_a_8bb87155e993dda493d3696f190ba810(AdChoicesView p0) {
        return p0.c;
    }

    static NativeAdBase safedk_AdChoicesView_b_71247036691d0b14c1bcb2fa931e88db(AdChoicesView p0) {
        return p0.a;
    }

    static void safedk_AdChoicesView_c_8a58614f64454b63696186e980575927(AdChoicesView p0) {
        Paint paint = new Paint();
        paint.setTextSize(p0.d.getTextSize());
        int iRound = Math.round(paint.measureText(p0.e) + (4.0f * p0.b));
        final int width = p0.getWidth();
        final int i = iRound + width;
        p0.c = true;
        Animation animation = new Animation() { // from class: com.facebook.ads.AdChoicesView.2
            @Override // android.view.animation.Animation
            protected void applyTransformation(float f, Transformation transformation) {
                int i2 = (int) (width + ((i - width) * f));
                AdChoicesView.this.getLayoutParams().width = i2;
                AdChoicesView.this.requestLayout();
                AdChoicesView.d(AdChoicesView.this).getLayoutParams().width = i2 - width;
                AdChoicesView.d(AdChoicesView.this).requestLayout();
            }

            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }
        };
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.facebook.ads.AdChoicesView.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation2) {
                new Handler().postDelayed(new Runnable() { // from class: com.facebook.ads.AdChoicesView.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (AdChoicesView.a(AdChoicesView.this)) {
                            AdChoicesView.e(AdChoicesView.this);
                        }
                    }
                }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation2) {
            }
        });
        animation.setDuration(300L);
        animation.setFillAfter(true);
        p0.startAnimation(animation);
    }

    static TextView safedk_AdChoicesView_d_17df0f41dd6f85c6299197ab8af63526(AdChoicesView p0) {
        return p0.d;
    }

    static void safedk_AdChoicesView_e_ddd17babfd9d95c202d1b2b3def17640(AdChoicesView p0) {
        Paint paint = new Paint();
        paint.setTextSize(p0.d.getTextSize());
        int iRound = Math.round(paint.measureText(p0.e) + (4.0f * p0.b));
        final int width = p0.getWidth();
        final int i = width - iRound;
        Animation animation = new Animation() { // from class: com.facebook.ads.AdChoicesView.4
            @Override // android.view.animation.Animation
            protected void applyTransformation(float f, Transformation transformation) {
                int i2 = (int) (width + ((i - width) * f));
                AdChoicesView.this.getLayoutParams().width = i2;
                AdChoicesView.this.requestLayout();
                AdChoicesView.d(AdChoicesView.this).getLayoutParams().width = i2 - i;
                AdChoicesView.d(AdChoicesView.this).requestLayout();
            }

            @Override // android.view.animation.Animation
            public boolean willChangeBounds() {
                return true;
            }
        };
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.facebook.ads.AdChoicesView.5
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation2) {
                AdChoicesView.a(AdChoicesView.this, false);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation2) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation2) {
            }
        });
        animation.setDuration(300L);
        animation.setFillAfter(true);
        p0.startAnimation(animation);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }
}
