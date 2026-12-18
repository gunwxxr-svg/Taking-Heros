package com.outfit7.funnetworks.ui.event;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ButtonOnActionTouchListener extends DefaultOnActionTouchListener {
    public static final int FILTER_COLOR_DEFAULT = -7829368;
    public static final int FILTER_COLOR_LIGHT = -3355444;
    private static final int KEY_COLOR_BACKGROUND = -1001;
    private static final int KEY_COLOR_TEXT = -1000;
    protected boolean applyFilterToBackgroundColor;
    protected boolean applyFilterToChildren;
    protected int filterColor;
    protected ColorFilter pressedColorFilter;
    protected boolean propagatePressedState;

    public ButtonOnActionTouchListener() {
        this(-7829368);
    }

    public ButtonOnActionTouchListener(int filterColor) {
        this.applyFilterToChildren = false;
        this.applyFilterToBackgroundColor = false;
        this.propagatePressedState = true;
        this.filterColor = -7829368;
        this.filterColor = filterColor;
        this.pressedColorFilter = new PorterDuffColorFilter(filterColor, PorterDuff.Mode.MULTIPLY);
    }

    public ButtonOnActionTouchListener(boolean applyFilterToChildren) {
        this();
        this.applyFilterToChildren = applyFilterToChildren;
    }

    public ButtonOnActionTouchListener(boolean applyFilterToChildren, boolean applyFilterToBackgroundColor) {
        this(applyFilterToChildren);
        this.applyFilterToBackgroundColor = applyFilterToBackgroundColor;
    }

    public ButtonOnActionTouchListener(boolean applyFilterToChildren, int filterColor) {
        this(filterColor);
        this.applyFilterToChildren = applyFilterToChildren;
    }

    public ButtonOnActionTouchListener(boolean applyFilterToChildren, boolean applyFilterToBackgroundColor, int filterColor) {
        this(applyFilterToChildren, filterColor);
        this.applyFilterToBackgroundColor = applyFilterToBackgroundColor;
    }

    @Override // com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onPress(View v, MotionEvent event) {
        v.setPressed(true);
        if (this.applyFilterToChildren) {
            applyFilterToChildren(v);
        } else {
            applyColorFilter(v);
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onRelease(View v, MotionEvent event) {
        v.setPressed(false);
        if (this.applyFilterToChildren) {
            removeFilterFromChildren(v);
        } else {
            removeColorFilter(v);
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onCancel(View v, MotionEvent event) {
        v.setPressed(false);
        if (this.applyFilterToChildren) {
            removeFilterFromChildren(v);
        } else {
            removeColorFilter(v);
        }
    }

    protected void applyColorFilter(View v) {
        if (v instanceof ImageView) {
            ((ImageView) v).setColorFilter(this.pressedColorFilter);
        } else if (v instanceof TextView) {
            TextView textView = (TextView) v;
            for (Drawable drawable : textView.getCompoundDrawables()) {
                if (drawable != null) {
                    drawable.setColorFilter(this.pressedColorFilter);
                }
            }
            textView.setTag(-1000, textView.getTextColors());
            int textColor = textView.getTextColors().getDefaultColor();
            textView.setTextColor(calculateColorForFilter(textColor, this.filterColor));
        }
        Drawable backgrondDrawable = v.getBackground();
        if (backgrondDrawable != null) {
            if (this.applyFilterToBackgroundColor && (backgrondDrawable instanceof ColorDrawable)) {
                applyColorToColorDrawable(v, this.filterColor);
            } else {
                backgrondDrawable.setColorFilter(this.pressedColorFilter);
            }
        }
        if (this.propagatePressedState) {
            v.setPressed(true);
        }
    }

    protected void removeColorFilter(View v) {
        if (v instanceof ImageView) {
            ((ImageView) v).setColorFilter((ColorFilter) null);
        } else if (v instanceof TextView) {
            TextView textView = (TextView) v;
            for (Drawable drawable : textView.getCompoundDrawables()) {
                if (drawable != null) {
                    drawable.clearColorFilter();
                }
            }
            ColorStateList colorStateList = (ColorStateList) textView.getTag(-1000);
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
        Drawable backgrondDrawable = v.getBackground();
        if (backgrondDrawable != null) {
            if (backgrondDrawable instanceof ColorDrawable) {
                removeColorFromColorDrawable(v);
            } else {
                backgrondDrawable.clearColorFilter();
                v.postInvalidate();
            }
        }
        if (this.propagatePressedState) {
            v.setPressed(false);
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
    }

    private void removeFilterFromChildren(View parent) {
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                removeFilterFromChildren(viewGroup.getChildAt(i));
            }
        }
        removeColorFilter(parent);
    }

    private int calculateColorForFilter(int textColor, int filterColor) {
        int a = applyFilterToColor(Color.alpha(textColor), Color.alpha(filterColor));
        int r = applyFilterToColor(Color.red(textColor), Color.red(filterColor));
        int g = applyFilterToColor(Color.green(textColor), Color.green(filterColor));
        int b = applyFilterToColor(Color.blue(textColor), Color.blue(filterColor));
        return Color.argb(a, r, g, b);
    }

    private int applyFilterToColor(int textColor, int filterColor) {
        return Math.max(textColor - ((-filterColor) + 255), 0);
    }

    private void applyColorToColorDrawable(View view, int color) {
        if (Build.VERSION.SDK_INT >= 11) {
            ColorDrawable drawable = (ColorDrawable) view.getBackground();
            view.setTag(-1001, drawable);
            if (drawable.getOpacity() == -2) {
                view.setBackgroundColor(color);
            } else {
                ColorDrawable newColor = new ColorDrawable(calculateColorForFilter(drawable.getColor(), color));
                view.setBackgroundDrawable(newColor);
            }
        }
    }

    private void removeColorFromColorDrawable(View view) {
        if (view.getTag(-1001) != null) {
            view.setBackgroundDrawable((ColorDrawable) view.getTag(-1001));
        }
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
