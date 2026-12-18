package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class a extends com.facebook.ads.internal.view.i.a.c {
    private final C0065a a;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.i.c.a$a, reason: collision with other inner class name */
    public static class C0065a extends RelativeLayout {
        private final String a;
        private final String b;
        private final String c;
        private final DisplayMetrics d;
        private ImageView e;
        private TextView f;
        private boolean g;

        /* JADX WARN: Illegal instructions before constructor call */
        public C0065a(Context context, String str, String str2, float[] fArr, String str3) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[FLjava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(context, str, str2, fArr, str3, startTimeStats);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[FLjava/lang/String;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private C0065a(Context p1, String p2, String p3, float[] p4, String p5, StartTimeStats p6) {
            super(p1);
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[FLjava/lang/String;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/a$a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[FLjava/lang/String;)V")) {
                return;
            }
            super(p1);
            this.g = false;
            this.a = p2;
            this.b = p3;
            this.c = p5;
            this.d = p1.getResources().getDisplayMetrics();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-16777216);
            gradientDrawable.setAlpha(178);
            gradientDrawable.setCornerRadii(new float[]{p4[0] * this.d.density, p4[0] * this.d.density, p4[1] * this.d.density, p4[1] * this.d.density, p4[2] * this.d.density, p4[2] * this.d.density, p4[3] * this.d.density, p4[3] * this.d.density});
            x.a(this, gradientDrawable);
            setOnTouchListener(new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.i.c.a.a.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() != 0) {
                        return false;
                    }
                    if (!C0065a.a(C0065a.this)) {
                        C0065a.d(C0065a.this);
                    } else if (!TextUtils.isEmpty(C0065a.b(C0065a.this))) {
                        com.facebook.ads.internal.w.e.g.a(new com.facebook.ads.internal.w.e.g(), C0065a.this.getContext(), Uri.parse(C0065a.b(C0065a.this)), C0065a.c(C0065a.this));
                    }
                    return true;
                }
            });
            this.e = new ImageView(getContext());
            this.e.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.e));
            ImageView imageView = this.e;
            if (imageView != null) {
                addView(imageView);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Math.round(16.0f * this.d.density), Math.round(16.0f * this.d.density));
            layoutParams.addRule(9);
            layoutParams.addRule(15, -1);
            layoutParams.setMargins(Math.round(4.0f * this.d.density), Math.round(this.d.density * 2.0f), Math.round(this.d.density * 2.0f), Math.round(this.d.density * 2.0f));
            this.e.setLayoutParams(layoutParams);
            this.f = new TextView(getContext());
            TextView textView = this.f;
            if (textView != null) {
                addView(textView);
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.width = 0;
            layoutParams2.leftMargin = (int) (20.0f * this.d.density);
            layoutParams2.addRule(9);
            layoutParams2.addRule(15, -1);
            this.f.setLayoutParams(layoutParams2);
            this.f.setSingleLine();
            this.f.setText(this.a);
            this.f.setTextSize(10.0f);
            this.f.setTextColor(-4341303);
            setMinimumWidth(Math.round(20.0f * this.d.density));
            setMinimumHeight(Math.round(18.0f * this.d.density));
        }

        static /* synthetic */ boolean a(C0065a c0065a) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;->a(Lcom/facebook/ads/internal/view/i/c/a$a;)Z");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/a$a;->a(Lcom/facebook/ads/internal/view/i/c/a$a;)Z");
            boolean z = c0065a.g;
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;->a(Lcom/facebook/ads/internal/view/i/c/a$a;)Z");
            return z;
        }

        static /* synthetic */ boolean a(C0065a c0065a, boolean z) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;->a(Lcom/facebook/ads/internal/view/i/c/a$a;Z)Z");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/a$a;->a(Lcom/facebook/ads/internal/view/i/c/a$a;Z)Z");
            boolean z2 = c0065a.g = z;
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;->a(Lcom/facebook/ads/internal/view/i/c/a$a;Z)Z");
            return z2;
        }

        static /* synthetic */ String b(C0065a c0065a) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;->b(Lcom/facebook/ads/internal/view/i/c/a$a;)Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/a$a;->b(Lcom/facebook/ads/internal/view/i/c/a$a;)Ljava/lang/String;");
            String str = c0065a.b;
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;->b(Lcom/facebook/ads/internal/view/i/c/a$a;)Ljava/lang/String;");
            return str;
        }

        static /* synthetic */ String c(C0065a c0065a) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;->c(Lcom/facebook/ads/internal/view/i/c/a$a;)Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/a$a;->c(Lcom/facebook/ads/internal/view/i/c/a$a;)Ljava/lang/String;");
            String str = c0065a.c;
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;->c(Lcom/facebook/ads/internal/view/i/c/a$a;)Ljava/lang/String;");
            return str;
        }

        static /* synthetic */ void d(C0065a c0065a) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;->d(Lcom/facebook/ads/internal/view/i/c/a$a;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/a$a;->d(Lcom/facebook/ads/internal/view/i/c/a$a;)V");
                safedk_a$a_d_c274af1f13c9824fa09791ac606e10e4(c0065a);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;->d(Lcom/facebook/ads/internal/view/i/c/a$a;)V");
            }
        }

        static /* synthetic */ TextView e(C0065a c0065a) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;->e(Lcom/facebook/ads/internal/view/i/c/a$a;)Landroid/widget/TextView;");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                return new TextView(SafeDK.getInstance().getApplicationContext());
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/a$a;->e(Lcom/facebook/ads/internal/view/i/c/a$a;)Landroid/widget/TextView;");
            TextView textView = c0065a.f;
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;->e(Lcom/facebook/ads/internal/view/i/c/a$a;)Landroid/widget/TextView;");
            return textView;
        }

        static /* synthetic */ void f(C0065a c0065a) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a$a;->f(Lcom/facebook/ads/internal/view/i/c/a$a;)V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/a$a;->f(Lcom/facebook/ads/internal/view/i/c/a$a;)V");
                safedk_a$a_f_72a053a6808c42f5fcaadf279f59cac3(c0065a);
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a$a;->f(Lcom/facebook/ads/internal/view/i/c/a$a;)V");
            }
        }

        static void safedk_a$a_d_c274af1f13c9824fa09791ac606e10e4(C0065a p0) {
            Paint paint = new Paint();
            paint.setTextSize(p0.f.getTextSize());
            int iRound = Math.round(paint.measureText(p0.a) + (4.0f * p0.d.density));
            final int width = p0.getWidth();
            final int i = iRound + width;
            p0.g = true;
            Animation animation = new Animation() { // from class: com.facebook.ads.internal.view.i.c.a.a.2
                @Override // android.view.animation.Animation
                protected void applyTransformation(float f, Transformation transformation) {
                    int i2 = (int) (width + ((i - width) * f));
                    C0065a.this.getLayoutParams().width = i2;
                    C0065a.this.requestLayout();
                    C0065a.e(C0065a.this).getLayoutParams().width = i2 - width;
                    C0065a.e(C0065a.this).requestLayout();
                }

                @Override // android.view.animation.Animation
                public boolean willChangeBounds() {
                    return true;
                }
            };
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.facebook.ads.internal.view.i.c.a.a.3
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    new Handler().postDelayed(new Runnable() { // from class: com.facebook.ads.internal.view.i.c.a.a.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (C0065a.a(C0065a.this)) {
                                C0065a.f(C0065a.this);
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

        static void safedk_a$a_f_72a053a6808c42f5fcaadf279f59cac3(C0065a p0) {
            Paint paint = new Paint();
            paint.setTextSize(p0.f.getTextSize());
            int iRound = Math.round(paint.measureText(p0.a) + (4.0f * p0.d.density));
            final int width = p0.getWidth();
            final int i = width - iRound;
            Animation animation = new Animation() { // from class: com.facebook.ads.internal.view.i.c.a.a.4
                @Override // android.view.animation.Animation
                protected void applyTransformation(float f, Transformation transformation) {
                    int i2 = (int) (width + ((i - width) * f));
                    C0065a.this.getLayoutParams().width = i2;
                    C0065a.this.requestLayout();
                    C0065a.e(C0065a.this).getLayoutParams().width = i2 - i;
                    C0065a.e(C0065a.this).requestLayout();
                }

                @Override // android.view.animation.Animation
                public boolean willChangeBounds() {
                    return true;
                }
            };
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: com.facebook.ads.internal.view.i.c.a.a.5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation2) {
                    C0065a.a(C0065a.this, false);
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

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, String str, String str2, float[] fArr) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[F)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, str2, fArr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[F)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, String p2, String p3, float[] p4, StartTimeStats p5) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[F)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;[F)V")) {
            return;
        }
        super(p1);
        this.a = new C0065a(p1, "AdChoices", p2, p4, p3);
        C0065a c0065a = this.a;
        if (c0065a != null) {
            addView(c0065a);
        }
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }
}
