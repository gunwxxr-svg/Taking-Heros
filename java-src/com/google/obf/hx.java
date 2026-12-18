package com.google.obf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.widget.FrameLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hx extends FrameLayout {
    private final float a;
    private final TextView b;

    public hx(Context context, hz hzVar) {
        super(context);
        this.a = getResources().getDisplayMetrics().density;
        setBackgroundDrawable(new a());
        int iA = a(hzVar.t, this.a);
        setPadding(iA, iA, iA, iA);
        this.b = new TextView(context);
        this.b.setTextColor(-3355444);
        this.b.setIncludeFontPadding(false);
        this.b.setGravity(17);
        TextView textView = this.b;
        if (textView != null) {
            addView(textView);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private static class a extends ShapeDrawable {
        private Paint a;
        private Paint b;

        public a() {
            super(new Shape() { // from class: com.google.obf.hx.a.1
                private Path a;

                @Override // android.graphics.drawable.shapes.Shape
                public void onResize(float f, float f2) {
                    this.a = new Path();
                    this.a.moveTo(getWidth(), getHeight());
                    this.a.lineTo(6, getHeight());
                    this.a.arcTo(new RectF(0.0f, getHeight() - 12, 12, getHeight()), 90.0f, 90.0f);
                    this.a.lineTo(0.0f, 6);
                    this.a.arcTo(new RectF(0.0f, 0.0f, 12, 12), 180.0f, 90.0f);
                    this.a.lineTo(getWidth(), 0.0f);
                }

                @Override // android.graphics.drawable.shapes.Shape
                public void draw(Canvas canvas, Paint paint) {
                    canvas.drawPath(this.a, paint);
                }
            });
            this.a = new Paint();
            this.a.setAntiAlias(true);
            this.a.setStyle(Paint.Style.STROKE);
            this.a.setStrokeWidth(1.0f);
            this.a.setARGB(150, 255, 255, 255);
            this.b = new Paint();
            this.b.setStyle(Paint.Style.FILL);
            this.b.setColor(-16777216);
            this.b.setAlpha(140);
        }

        @Override // android.graphics.drawable.ShapeDrawable
        protected void onDraw(Shape shape, Canvas canvas, Paint paint) {
            shape.draw(canvas, this.b);
            shape.draw(canvas, this.a);
        }
    }

    private int a(int i, float f) {
        return (int) ((i * f) + 0.5f);
    }

    public void a(String str) {
        this.b.setText(str);
    }
}
