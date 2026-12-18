package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.widget.TextView;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class AutoResizeTextView extends TextView {
    private float maxTextSize;
    private float minTextSize;
    private boolean multiLineDownScale;
    private float multiLineDownScaleFactor;
    private int multiLineDownScaleLineLimit;
    private boolean needResize;
    private float originalTextSize;
    private float spacingAdd;
    private float spacingMultiplier;

    public AutoResizeTextView(Context context) {
        super(context);
        this.multiLineDownScale = false;
        this.multiLineDownScaleLineLimit = Integer.MAX_VALUE;
        this.multiLineDownScaleFactor = 1.0f;
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMultiplier = 1.0f;
        this.spacingAdd = 0.0f;
    }

    public AutoResizeTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.multiLineDownScale = false;
        this.multiLineDownScaleLineLimit = Integer.MAX_VALUE;
        this.multiLineDownScaleFactor = 1.0f;
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMultiplier = 1.0f;
        this.spacingAdd = 0.0f;
        initAttrs(attrs);
    }

    public AutoResizeTextView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.multiLineDownScale = false;
        this.multiLineDownScaleLineLimit = Integer.MAX_VALUE;
        this.multiLineDownScaleFactor = 1.0f;
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMultiplier = 1.0f;
        this.spacingAdd = 0.0f;
        initAttrs(attrs);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    private void initAttrs(AttributeSet attrs) {
        TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.AutoResizeTextView);
        int N = a.getIndexCount();
        for (int i = 0; i < N; i++) {
            int attr = a.getIndex(i);
            if (attr == R.styleable.AutoResizeTextView_minTextSize) {
                this.minTextSize = a.getDimension(attr, this.minTextSize);
            } else if (attr == R.styleable.AutoResizeTextView_maxTextSize) {
                this.maxTextSize = a.getDimension(attr, this.maxTextSize);
            } else if (attr == R.styleable.AutoResizeTextView_spacingMultiplier) {
                this.spacingMultiplier = a.getDimension(attr, this.spacingMultiplier);
            } else if (attr == R.styleable.AutoResizeTextView_spacingAdd) {
                this.spacingAdd = a.getDimension(attr, this.spacingMultiplier);
            }
        }
        if (this.maxTextSize - this.minTextSize < 0.0f) {
            throw new RuntimeException("minTextSize (" + this.minTextSize + ") cannot be bigger than maxTextSize (" + this.maxTextSize + ")");
        }
        a.recycle();
    }

    private void init() {
        addTextChangedListener(new TextWatcher() { // from class: com.outfit7.talkingfriends.gui.AutoResizeTextView.1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                AutoResizeTextView.this.resizeText();
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (w != oldw || h != oldh) {
            this.needResize = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        if (getLayoutParams().width == -2 && getBackground() != null) {
            getLayoutParams().width = getBackground().getIntrinsicWidth();
        }
        if (getLayoutParams().height == -2 && getBackground() != null) {
            getLayoutParams().height = getBackground().getIntrinsicHeight();
        }
        if (changed || this.needResize) {
            resizeText();
        }
        super.onLayout(changed, left, top, right, bottom);
    }

    public void resizeText() {
        if (this.originalTextSize != 0.0f) {
            setTextSize(this.originalTextSize);
        }
        String text = getText().toString();
        if (text.length() != 0) {
            int width = getWidth();
            int height = getHeight();
            if (getLayoutParams().width == -2 && getBackground() != null) {
                width = getBackground().getIntrinsicWidth();
            }
            if (getLayoutParams().height == -2 && getBackground() != null) {
                height = getBackground().getIntrinsicHeight();
            }
            if (width != 0 && height != 0) {
                float fs = calcSize(text, width, height);
                if (this.multiLineDownScale && getLineCount() >= this.multiLineDownScaleLineLimit) {
                    fs *= this.multiLineDownScaleFactor;
                }
                setTextSize(0, fs);
                this.originalTextSize = getTextSize();
                this.needResize = false;
            }
        }
    }

    public void configureMultiLineDownScale(int lineLimit, float factor) {
        this.multiLineDownScale = true;
        this.multiLineDownScaleLineLimit = lineLimit;
        this.multiLineDownScaleFactor = factor;
    }

    private float calcSize(String text, int width, int height) {
        int h;
        int h2;
        float size = getTextSize();
        int height2 = height - (getPaddingTop() + getPaddingBottom());
        int width2 = width - (getPaddingLeft() + getPaddingRight());
        int startHeight = calcHeight(size, width2, text);
        if (startHeight == height2) {
            if (size >= this.maxTextSize) {
                return this.maxTextSize;
            }
            return size <= this.minTextSize ? this.minTextSize : size;
        }
        if (startHeight < height2) {
            do {
                size += 1.0f;
                if (size > this.maxTextSize) {
                    return this.maxTextSize;
                }
                h2 = calcHeight(size, width2, text);
            } while (h2 <= height2);
            return size - 1.0f;
        }
        do {
            size -= 1.0f;
            if (size <= this.minTextSize) {
                return this.minTextSize;
            }
            h = calcHeight(size, width2, text);
        } while (h > height2);
        return size;
    }

    private int calcHeight(float textSize, int width, CharSequence source) {
        TextPaint paint = new TextPaint(getPaint());
        paint.setTextSize(textSize);
        StaticLayout layout = new StaticLayout(source, paint, width, Layout.Alignment.ALIGN_NORMAL, this.spacingMultiplier, this.spacingAdd, true);
        return layout.getHeight();
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
        super.setLineSpacing(add, mult);
        this.spacingMultiplier = mult;
        this.spacingAdd = add;
    }

    public void setMinTextSize(float minTextSize) {
        Preconditions.checkState(minTextSize > 0.0f, "minTextSize must be > 0");
        Preconditions.checkState(minTextSize <= this.maxTextSize, "minTextSize must be <= max text size");
        this.minTextSize = minTextSize;
        if (getTextSize() < minTextSize) {
            requestLayout();
            invalidate();
        }
    }

    public float getMinTextSize() {
        return this.minTextSize;
    }

    public void setMaxTextSize(float maxTextSize) {
        Preconditions.checkState(maxTextSize >= this.minTextSize, "maxTextSize must be >= min text size");
        this.maxTextSize = maxTextSize;
        if (getTextSize() > maxTextSize) {
            requestLayout();
            invalidate();
        }
    }

    public float getMaxTextSize() {
        return this.maxTextSize;
    }
}
