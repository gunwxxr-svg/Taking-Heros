package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Paint;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class AutoResizeSingleLineTextView extends TextView implements TextWatcher {
    private Paint mTestPaint;
    private boolean needResize;

    public AutoResizeSingleLineTextView(Context context) {
        super(context);
        this.mTestPaint = new Paint();
        this.needResize = true;
        addTextChangedListener(this);
    }

    public AutoResizeSingleLineTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mTestPaint = new Paint();
        this.needResize = true;
        addTextChangedListener(this);
    }

    public AutoResizeSingleLineTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mTestPaint = new Paint();
        this.needResize = true;
        addTextChangedListener(this);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setSingleLine();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        calculateTextSize(getMeasuredWidth());
    }

    private void calculateTextSize(int viewWidth) {
        if (this.needResize) {
            this.needResize = false;
            float width = viewWidth - (getPaddingLeft() + getPaddingRight());
            this.mTestPaint.set(getPaint());
            float baseTextWidth = this.mTestPaint.measureText(getText().toString());
            if (baseTextWidth > width) {
                int newSize = (int) ((width / baseTextWidth) * getTextSize() * 0.99f);
                setTextSize(0, newSize);
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (w != oldw || h != oldh) {
            this.needResize = true;
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        this.needResize = true;
    }
}
