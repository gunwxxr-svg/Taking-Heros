package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class az extends RelativeLayout {
    private final Rect a;
    final a c;
    protected Button d;
    boolean e;

    /* JADX WARN: Illegal instructions before constructor call */
    public az(Context context) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @SuppressLint({"ClickableViewAccessibility"})
    public az(Context context, AttributeSet attributeSet) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    public TextView a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;->a()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az;->a()Landroid/widget/TextView;");
        TextView textViewSafedk_az_a_e30eadcb7537b08786c0d3bfa336575e = safedk_az_a_e30eadcb7537b08786c0d3bfa336575e();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;->a()Landroid/widget/TextView;");
        return textViewSafedk_az_a_e30eadcb7537b08786c0d3bfa336575e;
    }

    protected abstract void a(MotionEvent motionEvent);

    public void a(ImageView.ScaleType scaleType) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;->a(Landroid/widget/ImageView$ScaleType;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az;->a(Landroid/widget/ImageView$ScaleType;)V");
            safedk_az_a_b132b1c490ec052ebdc17d4b78912ea9(scaleType);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;->a(Landroid/widget/ImageView$ScaleType;)V");
        }
    }

    public void a(com.chartboost.sdk.Libraries.h hVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;->a(Lcom/chartboost/sdk/Libraries/h;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az;->a(Lcom/chartboost/sdk/Libraries/h;)V");
            safedk_az_a_d23f5533ab0216671f7497905c0d5025(hVar);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;->a(Lcom/chartboost/sdk/Libraries/h;)V");
        }
    }

    public void a(String str) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az;->a(Ljava/lang/String;)V");
            safedk_az_a_a422af5d7f4f6866b7d79eb113f39d87(str);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;->a(Ljava/lang/String;)V");
        }
    }

    public void a(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az;->a(Z)V");
            safedk_az_a_a55a07aa7672a4156b447be995c76b28(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;->a(Z)V");
        }
    }

    boolean a(View view, MotionEvent motionEvent) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;->a(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az;->a(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        boolean zSafedk_az_a_660c210410178ec13430dbd642d92cb1 = safedk_az_a_660c210410178ec13430dbd642d92cb1(view, motionEvent);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az;->a(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zSafedk_az_a_660c210410178ec13430dbd642d92cb1;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private az(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private az(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/az;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.a = new Rect();
        this.d = null;
        this.e = true;
        this.c = new a(this, getContext());
        this.c.setOnTouchListener(new View.OnTouchListener() { // from class: com.chartboost.sdk.impl.az.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                boolean zA = az.this.a(v, event);
                switch (event.getActionMasked()) {
                    case 0:
                        az.this.c.a(zA);
                        return zA;
                    case 1:
                        if (az.this.getVisibility() == 0 && az.this.isEnabled() && zA) {
                            az.this.a(event);
                        }
                        az.this.c.a(false);
                        return true;
                    case 2:
                        az.this.c.a(zA);
                        return true;
                    case 3:
                    case 4:
                        az.this.c.a(false);
                        return true;
                    default:
                        return true;
                }
            }
        });
        a aVar = this.c;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (aVar != null) {
            addView(aVar, layoutParams);
        }
    }

    boolean safedk_az_a_660c210410178ec13430dbd642d92cb1(View p0, MotionEvent p1) {
        p0.getLocalVisibleRect(this.a);
        this.a.left += p0.getPaddingLeft();
        this.a.top += p0.getPaddingTop();
        this.a.right -= p0.getPaddingRight();
        this.a.bottom -= p0.getPaddingBottom();
        return this.a.contains(Math.round(p1.getX()), Math.round(p1.getY()));
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class a extends ay {
        final /* synthetic */ az b;
        private boolean c;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(az azVar, Context context) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az$a;-><init>(Lcom/chartboost/sdk/impl/az;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(azVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az$a;-><init>(Lcom/chartboost/sdk/impl/az;Landroid/content/Context;)V");
        }

        protected void a(boolean z) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az$a;->a(Z)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az$a;->a(Z)V");
                safedk_az$a_a_8790d2efd889ff554ce2b8a8e0fe789d(z);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az$a;->a(Z)V");
            }
        }

        @Override // com.chartboost.sdk.impl.ay, android.widget.ImageView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az$a;->performClick()Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.performClick();
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/az$a;->performClick()Z");
            boolean zSafedk_az$a_performClick_e60e1a6ea88b2aa6a60290f652c35547 = safedk_az$a_performClick_e60e1a6ea88b2aa6a60290f652c35547();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/az$a;->performClick()Z");
            return zSafedk_az$a_performClick_e60e1a6ea88b2aa6a60290f652c35547;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(az p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/az$a;-><init>(Lcom/chartboost/sdk/impl/az;Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/az$a;-><init>(Lcom/chartboost/sdk/impl/az;Landroid/content/Context;)V")) {
                this.b = p1;
            } else {
                this.b = p1;
                super(p2);
                this.c = false;
                this.c = false;
            }
        }

        public boolean safedk_az$a_performClick_e60e1a6ea88b2aa6a60290f652c35547() {
            super.performClick();
            return true;
        }

        protected void safedk_az$a_a_8790d2efd889ff554ce2b8a8e0fe789d(boolean p0) {
            if (this.b.e && p0) {
                if (!this.c) {
                    if (getDrawable() != null) {
                        getDrawable().setColorFilter(1996488704, PorterDuff.Mode.SRC_ATOP);
                    } else if (getBackground() != null) {
                        getBackground().setColorFilter(1996488704, PorterDuff.Mode.SRC_ATOP);
                    }
                    invalidate();
                    this.c = true;
                    return;
                }
                return;
            }
            if (this.c) {
                if (getDrawable() != null) {
                    getDrawable().clearColorFilter();
                } else if (getBackground() != null) {
                    getBackground().clearColorFilter();
                }
                invalidate();
                this.c = false;
            }
        }
    }

    public void safedk_az_a_a422af5d7f4f6866b7d79eb113f39d87(String p0) {
        if (p0 != null) {
            a().setText(p0);
            TextView textViewA = a();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            if (textViewA != null) {
                addView(textViewA, layoutParams);
            }
            this.c.setVisibility(8);
            a(false);
            this.d.setOnClickListener(new View.OnClickListener() { // from class: com.chartboost.sdk.impl.az.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    az.this.a((MotionEvent) null);
                }
            });
            return;
        }
        if (this.d != null) {
            removeView(a());
            this.d = null;
            this.c.setVisibility(0);
            a(true);
        }
    }

    public TextView safedk_az_a_e30eadcb7537b08786c0d3bfa336575e() {
        if (this.d == null) {
            this.d = new Button(getContext());
            this.d.setGravity(17);
        }
        this.d.postInvalidate();
        return this.d;
    }

    public void safedk_az_a_d23f5533ab0216671f7497905c0d5025(com.chartboost.sdk.Libraries.h p0) {
        if (p0 != null && p0.d()) {
            this.c.a(p0);
            a((String) null);
        }
    }

    public void safedk_az_a_b132b1c490ec052ebdc17d4b78912ea9(ImageView.ScaleType p0) {
        this.c.setScaleType(p0);
    }

    public void safedk_az_a_a55a07aa7672a4156b447be995c76b28(boolean p0) {
        this.e = p0;
    }
}
