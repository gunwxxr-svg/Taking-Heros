package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes4.dex */
public class O7TextView extends TextView {
    private Layout.Alignment alignment;
    private int color;
    private boolean includePadding;
    private float spacingAdd;
    private float spacingMult;
    private int strokeColor;
    private Paint.Join strokeJoin;
    private float strokeWidth;
    private TextPaint textPaint;
    private TextPaint textPaintOutline;

    public O7TextView(Context context) {
        super(context);
        this.spacingMult = 1.0f;
        this.spacingAdd = 0.0f;
        this.includePadding = true;
        this.strokeJoin = Paint.Join.ROUND;
        this.alignment = null;
    }

    public O7TextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.spacingMult = 1.0f;
        this.spacingAdd = 0.0f;
        this.includePadding = true;
        this.strokeJoin = Paint.Join.ROUND;
        this.alignment = null;
    }

    public O7TextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.spacingMult = 1.0f;
        this.spacingAdd = 0.0f;
        this.includePadding = true;
        this.strokeJoin = Paint.Join.ROUND;
        this.alignment = null;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.color = getCurrentTextColor();
        initPaint();
    }

    private void initPaint() {
        this.textPaint = new TextPaint();
        this.textPaint.setAntiAlias(true);
        this.textPaint.setTextSize(getTextSize());
        this.textPaint.setColor(this.color);
        this.textPaint.setStyle(Paint.Style.FILL);
        this.textPaint.setTypeface(getTypeface());
        this.textPaintOutline = new TextPaint();
        this.textPaintOutline.setAntiAlias(true);
        this.textPaintOutline.setTextSize(getTextSize());
        this.textPaintOutline.setColor(this.strokeColor);
        this.textPaintOutline.setStyle(Paint.Style.STROKE);
        this.textPaintOutline.setTypeface(getTypeface());
        this.textPaintOutline.setStrokeWidth(this.strokeWidth);
        if (this.strokeJoin == null) {
            this.strokeJoin = Paint.Join.ROUND;
        }
        this.textPaintOutline.setStrokeJoin(this.strokeJoin);
        if (getLayout() != null) {
            this.alignment = getLayout().getAlignment();
        }
    }

    public void setTextString(String text) {
        super.setText(text);
        initPaint();
        requestLayout();
        invalidate();
        forceLayout();
        postInvalidate();
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
        super.setTextSize(size);
        requestLayout();
        invalidate();
        initPaint();
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        this.color = color;
        invalidate();
        initPaint();
    }

    @Override // android.widget.TextView
    public void setShadowLayer(float radius, float dx, float dy, int color) {
        super.setShadowLayer(radius, dx, dy, color);
        this.strokeWidth = radius;
        this.strokeColor = color;
        requestLayout();
        invalidate();
        initPaint();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf, int style) {
        super.setTypeface(tf, style);
        requestLayout();
        invalidate();
        initPaint();
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf) {
        super.setTypeface(tf);
        requestLayout();
        invalidate();
        initPaint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Layout layout = new StaticLayout(getText(), this.textPaintOutline, getWidth(), this.alignment, this.spacingMult, this.spacingAdd, this.includePadding);
        layout.draw(canvas);
        Layout layout2 = new StaticLayout(getText(), this.textPaint, getWidth(), this.alignment, this.spacingMult, this.spacingAdd, this.includePadding);
        layout2.draw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = measureWidth(widthMeasureSpec);
        Layout layout = new StaticLayout(getText(), this.textPaintOutline, width, this.alignment, this.spacingMult, this.spacingAdd, this.includePadding);
        setMeasuredDimension(width, (int) (layout.getHeight() + (this.strokeWidth / 2.0f)));
    }

    @Override // android.widget.TextView, android.view.View
    public int getBaseline() {
        Layout layout = new StaticLayout(getText(), this.textPaintOutline, getWidth(), this.alignment, this.spacingMult, this.spacingAdd, this.includePadding);
        return layout.getLineBaseline(0);
    }

    private int measureWidth(int measureSpec) {
        int specMode = View.MeasureSpec.getMode(measureSpec);
        int specSize = View.MeasureSpec.getSize(measureSpec);
        if (specMode == 1073741824) {
            return specSize;
        }
        int result = (int) (this.textPaintOutline.measureText(getText().toString()) + getCompoundPaddingLeft() + getCompoundPaddingRight() + this.strokeWidth);
        if (specMode == Integer.MIN_VALUE) {
            return Math.min(result, specSize);
        }
        return result;
    }

    private int measureHeight(int measureSpec) {
        int specMode = View.MeasureSpec.getMode(measureSpec);
        int specSize = View.MeasureSpec.getSize(measureSpec);
        if (specMode == 1073741824) {
            return specSize;
        }
        int result = (int) ((-this.textPaintOutline.ascent()) + this.textPaintOutline.descent() + getPaddingTop() + getPaddingBottom() + (this.strokeWidth * 2.0f) + 1.0f);
        if (specMode == Integer.MIN_VALUE) {
            return Math.min(result, specSize);
        }
        return result;
    }
}
