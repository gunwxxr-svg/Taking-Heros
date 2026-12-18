package com.outfit7.funnetworks.ui.event;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ButtonOnActionMultiTouchListener extends MultiTouchOnActionTouchListener {
    public static final int FILTER_COLOR_DEFAULT = -7829368;
    public static final int FILTER_COLOR_LIGHT = -3355444;
    protected boolean applyColorFilter;
    protected boolean applyFilterToChildren;
    protected int filterColor;
    protected ColorFilter pressedColorFilter;

    public ButtonOnActionMultiTouchListener() {
        this(-7829368);
    }

    public ButtonOnActionMultiTouchListener(int filterColor) {
        this.applyFilterToChildren = false;
        this.applyColorFilter = false;
        this.filterColor = -7829368;
        this.filterColor = filterColor;
        this.pressedColorFilter = new PorterDuffColorFilter(filterColor, PorterDuff.Mode.MULTIPLY);
    }

    public ButtonOnActionMultiTouchListener(boolean applyColorFilter, boolean applyFilterToChildren) {
        this();
        this.applyFilterToChildren = applyFilterToChildren;
        this.applyColorFilter = applyColorFilter;
    }

    public ButtonOnActionMultiTouchListener(boolean applyFilterToChildren) {
        this();
        this.applyFilterToChildren = applyFilterToChildren;
    }

    public ButtonOnActionMultiTouchListener(boolean applyFilterToChildren, int filterColor) {
        this(filterColor);
        this.applyFilterToChildren = applyFilterToChildren;
    }

    @Override // com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onPress(View v, MotionEvent event) {
        applyColorFilter(v);
        v.setPressed(true);
        if (this.applyFilterToChildren) {
            applyFilterToChildren(v);
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onRelease(View v, MotionEvent event) {
        if (v != null) {
            removeColorFilter(v);
            v.setPressed(false);
            if (this.applyFilterToChildren) {
                removeFilterFromChildren(v);
            }
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onCancel(View v, MotionEvent event) {
        removeColorFilter(v);
        v.setPressed(false);
        if (this.applyFilterToChildren) {
            removeFilterFromChildren(v);
        }
    }

    protected void applyColorFilter(View v) {
        if (this.applyColorFilter) {
            if (v instanceof ImageView) {
                ((ImageView) v).setColorFilter(this.pressedColorFilter);
                return;
            }
            if (v.getBackground() != null) {
                v.getBackground().setColorFilter(this.pressedColorFilter);
            }
            if (v instanceof TextView) {
                TextView textView = (TextView) v;
                for (Drawable drawable : textView.getCompoundDrawables()) {
                    if (drawable != null) {
                        drawable.setColorFilter(this.pressedColorFilter);
                    }
                }
                textView.setTag(textView.getId(), textView.getTextColors());
                int textColor = textView.getTextColors().getDefaultColor();
                textView.setTextColor(calculateTextColorForFilter(textColor, this.filterColor));
            }
        }
    }

    protected void removeColorFilter(View v) {
        if (this.applyColorFilter) {
            if (v instanceof ImageView) {
                ((ImageView) v).setColorFilter((ColorFilter) null);
                return;
            }
            if (v.getBackground() != null) {
                v.getBackground().setColorFilter(null);
            }
            if (v instanceof TextView) {
                TextView textView = (TextView) v;
                for (Drawable drawable : textView.getCompoundDrawables()) {
                    if (drawable != null) {
                        drawable.setColorFilter(null);
                    }
                }
                ColorStateList colorStateList = (ColorStateList) textView.getTag(textView.getId());
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
            }
        }
    }

    private void applyFilterToChildren(View parent) {
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                applyFilterToChildren(viewGroup.getChildAt(i));
            }
        }
        applyColorFilter(parent);
        parent.setPressed(true);
    }

    private void removeFilterFromChildren(View parent) {
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                removeFilterFromChildren(viewGroup.getChildAt(i));
            }
        }
        removeColorFilter(parent);
        parent.setPressed(false);
    }

    private int calculateTextColorForFilter(int textColor, int filterColor) {
        int a = applyFilterToColor(Color.alpha(textColor), Color.alpha(filterColor));
        int r = applyFilterToColor(Color.red(textColor), Color.red(filterColor));
        int g = applyFilterToColor(Color.green(textColor), Color.green(filterColor));
        int b = applyFilterToColor(Color.blue(textColor), Color.blue(filterColor));
        return Color.argb(a, r, g, b);
    }

    private int applyFilterToColor(int textColor, int filterColor) {
        return Math.max(textColor - ((-filterColor) + 255), 0);
    }

    public ColorFilter getPressedColorFilter() {
        return this.pressedColorFilter;
    }

    public void setPressedColorFilter(ColorFilter pressedColorFilter) {
        this.pressedColorFilter = pressedColorFilter;
    }

    public boolean isApplyFilterToChildren() {
        return this.applyFilterToChildren;
    }

    public void setApplyFilterToChildren(boolean applyFilterToChildren) {
        this.applyFilterToChildren = applyFilterToChildren;
    }
}
