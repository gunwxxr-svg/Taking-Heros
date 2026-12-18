package com.tapjoy.internal;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class hp extends View {
    public boolean a;
    private Bitmap b;
    private Rect c;
    private Rect d;
    private Rect e;
    private Rect f;

    /* JADX WARN: Illegal instructions before constructor call */
    public hp(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hp;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hp;-><init>(Landroid/content/Context;)V");
    }

    final void a() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hp;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hp;->a()V");
            safedk_hp_a_eb86fedcb0b15b012cfcc60653d014c0();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hp;->a()V");
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hp;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hp;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_hp_onDraw_86d19f2998e11b683a551e358b3ffc9f(canvas);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hp;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setImageBitmap(Bitmap bitmap) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hp;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hp;->setImageBitmap(Landroid/graphics/Bitmap;)V");
            safedk_hp_setImageBitmap_e3f110c04827b0309b8b824315bb8fb3(bitmap);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hp;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private hp(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hp;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/hp;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = false;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = new Rect();
    }

    public void safedk_hp_setImageBitmap_e3f110c04827b0309b8b824315bb8fb3(Bitmap p0) {
        this.b = p0;
        int width = this.b.getWidth();
        int height = this.b.getHeight();
        this.d = new Rect(0, 0, width / 2, height);
        this.c = new Rect(width / 2, 0, width, height);
        a();
    }

    void safedk_hp_a_eb86fedcb0b15b012cfcc60653d014c0() {
        if (this.a) {
            this.e = this.c;
        } else {
            this.e = this.d;
        }
    }

    public void safedk_hp_onDraw_86d19f2998e11b683a551e358b3ffc9f(Canvas p0) {
        if (this.e != null && this.b != null) {
            getDrawingRect(this.f);
            p0.drawBitmap(this.b, this.e, this.f, (Paint) null);
        }
    }
}
