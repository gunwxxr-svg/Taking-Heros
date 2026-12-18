package com.outfit7.talkingtom.util;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.gui.O7ImageButton;

/* JADX INFO: loaded from: classes4.dex */
public class AutoResizeO7ImageButton extends O7ImageButton {
    private int iconId;
    private int imageWidth;
    private float maxTextSize;
    private float minTextSize;
    private boolean multiLineDownScale;
    private float multiLineDownScaleFactor;
    private int multiLineDownScaleLineLimit;
    private boolean needResize;
    private float originalTextSize;
    private float spacingAdd;
    private float spacingMultiplier;

    public AutoResizeO7ImageButton(Context context) {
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

    public AutoResizeO7ImageButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.multiLineDownScale = false;
        this.multiLineDownScaleLineLimit = Integer.MAX_VALUE;
        this.multiLineDownScaleFactor = 1.0f;
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMultiplier = 1.0f;
        this.spacingAdd = 0.0f;
    }

    public AutoResizeO7ImageButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.multiLineDownScale = false;
        this.multiLineDownScaleLineLimit = Integer.MAX_VALUE;
        this.multiLineDownScaleFactor = 1.0f;
        this.needResize = false;
        this.minTextSize = 1.0f;
        this.maxTextSize = Float.MAX_VALUE;
        this.spacingMultiplier = 1.0f;
        this.spacingAdd = 0.0f;
    }

    @Override // com.outfit7.talkingfriends.gui.O7ImageButton, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
    }

    @Override // com.outfit7.talkingfriends.gui.O7ImageButton, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // com.outfit7.talkingfriends.gui.O7ImageButton
    public void init(int textResourceRID, int iconResourceRID) {
        super.init(textResourceRID, iconResourceRID);
        if (iconResourceRID > 0) {
            this.imageWidth = getResources().getDrawable(iconResourceRID).getIntrinsicWidth() + getCompoundDrawablePadding();
        }
        if (this.maxTextSize == Float.MAX_VALUE) {
            this.maxTextSize = getTextSize();
        }
        resizeText();
    }

    @Override // com.outfit7.talkingfriends.gui.O7ImageButton
    public void init(CharSequence text, Drawable icon) {
        super.init(text, icon);
        this.imageWidth = icon.getIntrinsicWidth() + getCompoundDrawablePadding();
        if (this.maxTextSize == Float.MAX_VALUE) {
            this.maxTextSize = getTextSize();
        }
        resizeText();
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
        int[] h;
        float size = getTextSize();
        int height2 = height - (getPaddingTop() + getPaddingBottom());
        int width2 = width - ((getPaddingLeft() + getPaddingRight()) + this.imageWidth);
        int[] dimens = calcHeight(size, width2, text);
        int startWidth = dimens[0];
        int startHeight = dimens[1];
        if ((startWidth == width2 && startHeight < height2) || (startWidth < width2 && startHeight == height2)) {
            if (size >= this.maxTextSize) {
                return this.maxTextSize;
            }
            return size <= this.minTextSize ? this.minTextSize : size;
        }
        if (startWidth < width2 && startHeight < height2) {
            do {
                size += 1.0f;
                if (size <= this.maxTextSize) {
                    h = calcHeight(size, width2, text);
                    if (h[0] > width2) {
                        break;
                    }
                } else {
                    return this.maxTextSize;
                }
            } while (h[1] <= height2);
            return size - 1.0f;
        }
        while (true) {
            size -= 1.0f;
            if (size <= this.minTextSize) {
                return this.minTextSize;
            }
            int[] h2 = calcHeight(size, width2, text);
            if (h2[0] <= width2 && h2[1] <= height2) {
                return size;
            }
        }
    }

    private int[] calcHeight(float textSize, int width, CharSequence source) {
        TextPaint paint = new TextPaint(getPaint());
        paint.setTextSize(textSize);
        StaticLayout layout = new StaticLayout(source, paint, width, Layout.Alignment.ALIGN_NORMAL, this.spacingMultiplier, this.spacingAdd, true);
        return new int[]{(int) paint.measureText(getText().toString()), layout.getHeight()};
    }

    public void setMaxTextSize(float maxTextSize) {
        Preconditions.checkState(maxTextSize >= this.minTextSize, "maxTextSize must be >= min text size");
        this.maxTextSize = maxTextSize;
        if (getTextSize() > maxTextSize) {
            requestLayout();
            invalidate();
        }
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
}
