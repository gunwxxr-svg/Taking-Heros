package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class AutoResizeSingleLineTextViewOld extends TextView {
    private static int MAX_ITERATIONS = 30;
    private float MIN_WIDTH;
    private float THRESHOLD;
    private Paint mTestPaint;
    private boolean needResize;

    public AutoResizeSingleLineTextViewOld(Context context) {
        super(context);
        this.THRESHOLD = 0.5f;
    }

    public AutoResizeSingleLineTextViewOld(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.THRESHOLD = 0.5f;
    }

    public AutoResizeSingleLineTextViewOld(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.THRESHOLD = 0.5f;
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (w != oldw || h != oldh) {
            this.needResize = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (changed || this.needResize) {
            calculateTextSize(left, top, right, bottom);
        }
        super.onLayout(changed, left + getPaddingLeft(), top, right - getPaddingRight(), bottom);
    }

    private void calculateTextSize(int left, int top, int right, int bottom) {
        this.needResize = false;
        float width = (right - left) - (getPaddingLeft() + getPaddingRight());
        if (width >= this.MIN_WIDTH) {
            float max = getTextSize();
            float min = this.MIN_WIDTH;
            this.mTestPaint = new Paint();
            this.mTestPaint.set(getPaint());
            int i = 0;
            while (max - min > this.THRESHOLD && i < MAX_ITERATIONS) {
                float size = (max + min) / 2.0f;
                this.mTestPaint.setTextSize(size);
                float currentTextWidth = this.mTestPaint.measureText(getText().toString());
                if (currentTextWidth >= width) {
                    max = size;
                } else {
                    min = size;
                }
                i++;
            }
            if (max - min <= this.THRESHOLD && i >= MAX_ITERATIONS) {
                throw new IllegalArgumentException("Text resizing failed in : " + MAX_ITERATIONS + " iterations");
            }
            setTextSize(0, min);
        }
    }
}
