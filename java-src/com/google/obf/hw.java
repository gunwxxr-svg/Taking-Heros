package com.google.obf;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.Shape;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hw extends LinearLayout {
    private hz a;
    private TextView b;
    private TextView c;
    private List<a> d;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void c();
    }

    public hw(Context context, hz hzVar) {
        this(context, hzVar, new TextView(context), new TextView(context));
    }

    hw(Context context, hz hzVar, TextView textView, TextView textView2) {
        super(context);
        this.d = new ArrayList();
        this.a = hzVar;
        this.b = textView;
        this.c = textView2;
        textView.setTextColor(hzVar.i);
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        int iA = hy.a(hzVar.l, getResources().getDisplayMetrics().density);
        textView.setPadding(iA, iA, iA, iA);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2, 1.0f);
        if (textView != null) {
            addView(textView, layoutParams);
        }
        if (hzVar.m) {
            textView2.setTextColor(hzVar.p);
            textView2.setTextSize(hzVar.q);
            textView2.setText(hzVar.o);
            textView2.setIncludeFontPadding(false);
            textView2.setPadding(10, 10, 10, 10);
            textView2.setGravity(16);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            textView2.setSingleLine();
            ShapeDrawable shapeDrawable = new ShapeDrawable(new Shape(this) { // from class: com.google.obf.hw.1
                @Override // android.graphics.drawable.shapes.Shape
                public void draw(Canvas canvas, Paint paint) {
                    canvas.drawLine(0.0f, 0.0f, 0.0f, getHeight(), paint);
                }
            });
            shapeDrawable.getPaint().setColor(hzVar.f);
            shapeDrawable.getPaint().setStrokeWidth(hzVar.g);
            shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
            textView2.setBackgroundDrawable(shapeDrawable);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.google.obf.hw.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    hw.this.a();
                }
            });
            ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            textView2.setLayoutParams(layoutParams2);
            if (textView2 != null) {
                addView(textView2, layoutParams2);
            }
        }
    }

    public void a(String str) {
        this.b.setText(str);
    }

    public void b(String str) {
        this.c.setText(str);
    }

    public void a(a aVar) {
        this.d.add(aVar);
    }

    protected void a() {
        Iterator<a> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, this.a.c);
        gradientDrawable.setBounds(0, 0, i, i2);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new Shape(this) { // from class: com.google.obf.hw.3
            @Override // android.graphics.drawable.shapes.Shape
            public void draw(Canvas canvas, Paint paint) {
                canvas.drawLine(0.0f, getHeight(), getWidth(), getHeight(), paint);
            }
        });
        shapeDrawable.getPaint().setColor(this.a.d);
        shapeDrawable.getPaint().setStrokeWidth(this.a.e);
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.setBounds(0, 0, i, i2);
        setBackgroundDrawable(new LayerDrawable(new Drawable[]{gradientDrawable, shapeDrawable}));
    }
}
