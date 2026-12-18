package com.inmobi.rendering;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class CustomView extends View {
    private float a;
    private float b;
    private float c;
    private float d;
    private float e;
    private int f;
    private int g;
    private Paint h;
    private Path i;
    private RectF j;

    /* JADX WARN: Illegal instructions before constructor call */
    private CustomView(Context context) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomView(Context context, float f, int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;FI)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, f, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;FI)V");
    }

    private void a(Canvas canvas) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;->a(Landroid/graphics/Canvas;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/CustomView;->a(Landroid/graphics/Canvas;)V");
            safedk_CustomView_a_102ffa24ccf93e7110da67b61c385532(canvas);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/CustomView;->a(Landroid/graphics/Canvas;)V");
        }
    }

    private void b(Canvas canvas) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;->b(Landroid/graphics/Canvas;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/CustomView;->b(Landroid/graphics/Canvas;)V");
            safedk_CustomView_b_16cd91c2f7249c2c24ba1b0ddebad846(canvas);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/CustomView;->b(Landroid/graphics/Canvas;)V");
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/CustomView;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_CustomView_onDraw_bfbbcc88d32674dbc6db83baae6b9e00(canvas);
        startTimeStats.stopMeasure("Lcom/inmobi/rendering/CustomView;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setSwitchInt(int i) {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;->setSwitchInt(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/CustomView;->setSwitchInt(I)V");
            safedk_CustomView_setSwitchInt_7560b84f0a1561a66696bdd526379d3e(i);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/CustomView;->setSwitchInt(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CustomView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private CustomView(Context p1, float p2, int p3, StartTimeStats p4) {
        this(p1);
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;FI)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/CustomView;-><init>(Landroid/content/Context;FI)V")) {
            return;
        }
        this(p1);
        this.f = p3;
        this.a = p2;
        this.g = 15;
        this.h = new Paint(1);
        this.j = new RectF();
        this.i = new Path();
    }

    protected void safedk_CustomView_onDraw_bfbbcc88d32674dbc6db83baae6b9e00(Canvas p0) {
        super.onDraw(p0);
        this.h.reset();
        switch (this.f) {
            case 0:
                float f = (50.0f * this.a) / 2.0f;
                float f2 = (30.0f * this.a) / 2.0f;
                float f3 = f - (f2 / 3.0f);
                float f4 = f + (f2 / 3.0f);
                this.h.setAntiAlias(true);
                this.h.setColor(-16777216);
                this.h.setStrokeWidth(3.0f);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                p0.drawCircle(f, f, f2, this.h);
                this.h.setColor(-1);
                this.h.setStyle(Paint.Style.STROKE);
                p0.drawLine(f3, f3, f4, f4, this.h);
                p0.drawLine(f3, f4, f4, f3, this.h);
                p0.drawCircle(f, f, f2, this.h);
                break;
            case 1:
                float f5 = (50.0f * this.a) / 2.0f;
                this.h.setAntiAlias(true);
                this.h.setColor(0);
                this.h.setStrokeWidth(3.0f);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                p0.drawCircle(f5, f5, f5, this.h);
                break;
            case 2:
                this.h.setAntiAlias(true);
                this.h.setColor(-1);
                this.h.setStrokeWidth(5.0f);
                this.h.setStyle(Paint.Style.STROKE);
                p0.drawLine((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) - ((this.g * this.a) / 2.0f), ((this.g * this.a) / 2.0f) + (getWidth() / 2), ((this.g * this.a) / 2.0f) + (getHeight() / 2), this.h);
                p0.drawLine((getWidth() / 2) - ((this.g * this.a) / 2.0f), ((this.g * this.a) / 2.0f) + (getHeight() / 2), ((this.g * this.a) / 2.0f) + (getWidth() / 2), (getHeight() / 2) - ((this.g * this.a) / 2.0f), this.h);
                break;
            case 3:
                float f6 = (50.0f * this.a) / 2.0f;
                float f7 = (30.0f * this.a) / 2.0f;
                this.i.reset();
                this.h.setAntiAlias(true);
                this.h.setColor(-16777216);
                this.h.setStrokeWidth(3.0f);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                p0.drawCircle(f6, f6, f7, this.h);
                this.h.setColor(-1);
                this.h.setStyle(Paint.Style.STROKE);
                p0.drawCircle(f6, f6, f7, this.h);
                this.j.set((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) - ((this.g * this.a) / 2.0f), (getWidth() / 2) + ((this.g * this.a) / 2.0f), (getHeight() / 2) + ((this.g * this.a) / 2.0f));
                p0.drawArc(this.j, 0.0f, 270.0f, false, this.h);
                this.i.setFillType(Path.FillType.EVEN_ODD);
                this.i.moveTo((getWidth() / 2) + ((this.g * this.a) / 2.0f), (getHeight() / 2) - (this.a * 2.0f));
                this.i.lineTo(((getWidth() / 2) + ((this.g * this.a) / 2.0f)) - (this.a * 2.0f), getHeight() / 2);
                this.i.lineTo((getWidth() / 2) + ((this.g * this.a) / 2.0f) + (this.a * 2.0f), getHeight() / 2);
                this.i.lineTo((getWidth() / 2) + ((this.g * this.a) / 2.0f), (getHeight() / 2) - (this.a * 2.0f));
                this.i.close();
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                p0.drawPath(this.i, this.h);
                break;
            case 4:
                this.i.reset();
                this.i.setFillType(Path.FillType.EVEN_ODD);
                this.i.moveTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), getHeight() / 2);
                this.i.lineTo((getWidth() / 2) + ((this.g * this.a) / 2.0f), (getHeight() / 2) - ((this.g * this.a) / 2.0f));
                this.i.lineTo((getWidth() / 2) + ((this.g * this.a) / 2.0f), (getHeight() / 2) + ((this.g * this.a) / 2.0f));
                this.i.lineTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), getHeight() / 2);
                this.i.close();
                this.h.setAntiAlias(true);
                this.h.setColor(-16777216);
                this.h.setStrokeWidth(3.0f);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                p0.drawPath(this.i, this.h);
                break;
            case 5:
                this.i.reset();
                this.i.setFillType(Path.FillType.EVEN_ODD);
                this.i.moveTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) - ((this.g * this.a) / 2.0f));
                this.i.lineTo((getWidth() / 2) + ((this.g * this.a) / 2.0f), getHeight() / 2);
                this.i.lineTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) + ((this.g * this.a) / 2.0f));
                this.i.lineTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) - ((this.g * this.a) / 2.0f));
                this.i.close();
                this.h.setAntiAlias(true);
                this.h.setColor(-16777216);
                this.h.setStrokeWidth(3.0f);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                p0.drawPath(this.i, this.h);
                break;
            case 6:
                this.i.reset();
                this.i.setFillType(Path.FillType.EVEN_ODD);
                this.i.moveTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) - ((this.g * this.a) / 2.0f));
                this.i.lineTo((getWidth() / 2) + ((this.g * this.a) / 2.0f), getHeight() / 2);
                this.i.lineTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) + ((this.g * this.a) / 2.0f));
                this.i.lineTo((getWidth() / 2) - ((this.g * this.a) / 2.0f), (getHeight() / 2) - ((this.g * this.a) / 2.0f));
                this.i.close();
                this.h.setAntiAlias(true);
                this.h.setColor(-12303292);
                this.h.setStrokeWidth(3.0f);
                this.h.setStyle(Paint.Style.FILL_AND_STROKE);
                p0.drawPath(this.i, this.h);
                break;
            case 7:
                b(p0);
                this.b = this.e / 3.0f;
                this.c = this.e / 3.0f;
                this.h.setStyle(Paint.Style.FILL);
                this.i.moveTo(this.d + this.b, this.d);
                this.i.lineTo(this.d - this.b, this.d - this.c);
                this.i.lineTo(this.d - this.b, this.d + this.c);
                this.i.lineTo(this.d + this.b, this.d);
                p0.drawPath(this.i, this.h);
                break;
            case 8:
                b(p0);
                this.b = this.e / 4.0f;
                this.c = this.e / 3.0f;
                p0.drawLine(this.d - this.b, this.d - this.c, this.d - this.b, this.c + this.d, this.h);
                p0.drawLine(this.b + this.d, this.d - this.c, this.b + this.d, this.c + this.d, this.h);
                break;
            case 9:
                a(p0);
                RectF rectF = new RectF(this.d - (10.0f * this.a), (this.d - this.c) - (this.a * 2.0f), this.d + (14.0f * this.a), this.d + this.c + (this.a * 2.0f));
                RectF rectF2 = new RectF(this.d - (10.0f * this.a), (this.d - this.c) - (this.a * 4.0f), this.d + (18.0f * this.a), this.d + this.c + (this.a * 4.0f));
                this.h.setColor(-1);
                this.h.setStrokeWidth(4.0f);
                this.h.setStyle(Paint.Style.STROKE);
                p0.drawArc(rectF, -45.0f, 90.0f, false, this.h);
                p0.drawArc(rectF2, -45.0f, 90.0f, false, this.h);
                p0.drawPath(this.i, this.h);
                p0.drawPath(this.i, this.h);
                break;
            case 11:
                a(p0);
                this.h.setColor(-1);
                this.h.setStrokeWidth(4.0f);
                this.h.setStyle(Paint.Style.STROKE);
                this.i.moveTo(this.d + (10.0f * this.a), this.d - this.c);
                this.i.lineTo(this.d + (18.0f * this.a), this.d + this.c);
                this.i.moveTo(this.d + (18.0f * this.a), this.d - this.c);
                this.i.lineTo(this.d + (10.0f * this.a), this.d + this.c);
                p0.drawPath(this.i, this.h);
                break;
            case 12:
                this.d = (50.0f * this.a) / 2.0f;
                this.b = this.a * 3.0f;
                this.c = this.a * 3.0f;
                this.h.setStyle(Paint.Style.STROKE);
                this.h.setStrokeWidth(4.0f);
                this.h.setColor(-1);
                this.i.moveTo(this.d - this.b, (this.d - this.c) - (this.a * 5.0f));
                this.i.lineTo(this.d - this.b, this.d - this.c);
                this.i.lineTo((this.d - this.b) - (this.a * 5.0f), this.d - this.c);
                this.i.moveTo(this.d + this.b, (this.d - this.c) - (this.a * 5.0f));
                this.i.lineTo(this.d + this.b, this.d - this.c);
                this.i.lineTo(this.d + this.b + (this.a * 5.0f), this.d - this.c);
                this.i.moveTo(this.d - this.b, this.d + this.c + (this.a * 5.0f));
                this.i.lineTo(this.d - this.b, this.d + this.c);
                this.i.lineTo((this.d - this.b) - (this.a * 5.0f), this.d + this.c);
                this.i.moveTo(this.d + this.b, this.d + this.c + (this.a * 5.0f));
                this.i.lineTo(this.d + this.b, this.d + this.c);
                this.i.lineTo(this.d + this.b + (this.a * 5.0f), this.d + this.c);
                p0.drawPath(this.i, this.h);
                break;
        }
    }

    private void safedk_CustomView_a_102ffa24ccf93e7110da67b61c385532(Canvas p0) {
        this.d = ((30.0f * this.a) / 2.0f) - (this.a * 5.0f);
        this.b = this.a * 5.0f;
        this.c = this.a * 5.0f;
        this.h.setStyle(Paint.Style.FILL);
        this.h.setColor(-1);
        this.h.setStrokeWidth(4.0f);
        this.h.setAntiAlias(true);
        this.i.moveTo(this.d - this.b, this.d - this.c);
        this.i.lineTo(this.d, this.d - this.c);
        this.i.lineTo(this.d + (this.a * 6.0f), (this.d - this.c) - (this.a * 4.0f));
        this.i.lineTo(this.d + (this.a * 6.0f), this.d + this.c + (this.a * 4.0f));
        this.i.lineTo(this.d, this.d + this.c);
        this.i.lineTo(this.d - this.b, this.d + this.c);
        this.i.lineTo(this.d - this.b, this.d - this.c);
        p0.drawPath(this.i, this.h);
    }

    private void safedk_CustomView_b_16cd91c2f7249c2c24ba1b0ddebad846(Canvas p0) {
        this.e = 25.0f * this.a;
        this.d = 30.0f * this.a;
        this.h.setAntiAlias(true);
        this.h.setColor(-1);
        this.h.setStrokeWidth(7.0f);
        this.h.setStyle(Paint.Style.STROKE);
        p0.drawCircle(this.d, this.d, this.e, this.h);
    }

    public void safedk_CustomView_setSwitchInt_7560b84f0a1561a66696bdd526379d3e(int p0) {
        this.f = p0;
    }
}
