package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.widget.EditText;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class AutoResizeEditText extends EditText {
    private float maxTextSize;
    private float minTextSize;
    private boolean needResize;
    private float spacingAdd;
    private float spacingMult;

    public AutoResizeEditText(Context context) {
        super(context);
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMult = 1.0f;
        this.spacingAdd = 0.0f;
        init();
    }

    public AutoResizeEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMult = 1.0f;
        this.spacingAdd = 0.0f;
        init();
    }

    public AutoResizeEditText(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMult = 1.0f;
        this.spacingAdd = 0.0f;
        init();
    }

    private void init() {
        addTextChangedListener(new TextWatcher() { // from class: com.outfit7.talkingfriends.gui.AutoResizeEditText.1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                AutoResizeEditText.this.resizeText();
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
        if (changed || this.needResize) {
            resizeText();
        }
        super.onLayout(changed, left, top, right, bottom);
    }

    public void resizeText() {
        String text = getText().toString();
        if (text.length() != 0) {
            float fs = calcSize(text, getWidth(), getHeight());
            setTextSize(0, fs);
            this.needResize = false;
        }
    }

    private float calcSize(String text, int width, int height) {
        int h;
        int h2;
        float size = getTextSize();
        int height2 = height - (getPaddingTop() + getPaddingBottom());
        int startHeight = calcHeight(size, width, text);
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
                h2 = calcHeight(size, width, text);
            } while (h2 <= height2);
            return size - 1.0f;
        }
        do {
            size -= 1.0f;
            if (size <= this.minTextSize) {
                return this.minTextSize;
            }
            h = calcHeight(size, width, text);
        } while (h > height2);
        return size;
    }

    private int calcHeight(float textSize, int width, CharSequence source) {
        TextPaint paint = new TextPaint(getPaint());
        paint.setTextSize(textSize);
        StaticLayout layout = new StaticLayout(source, paint, width, Layout.Alignment.ALIGN_NORMAL, this.spacingMult, this.spacingAdd, true);
        return layout.getHeight();
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
        super.setLineSpacing(add, mult);
        this.spacingMult = mult;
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
