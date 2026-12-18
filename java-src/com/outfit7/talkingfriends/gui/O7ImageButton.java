package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.outfit7.talkingfriends.R;
import com.outfit7.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public class O7ImageButton extends TextView {
    public O7ImageButton(Context context) {
        super(context);
    }

    public O7ImageButton(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7ImageButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            setText("A very long string not for single line button");
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int width = Math.min(getBackground().getIntrinsicWidth(), View.MeasureSpec.getSize(widthMeasureSpec));
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(getBackground().getIntrinsicHeight(), Integer.MIN_VALUE));
    }

    public void init(int textResourceRID, int iconResourceRID) {
        if (textResourceRID > 0) {
            setText(textResourceRID);
        }
        Typeface semiBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
        if (semiBoldTypeface != null) {
            setTypeface(semiBoldTypeface);
        }
        if (iconResourceRID > 0) {
            Drawable icon = getResources().getDrawable(iconResourceRID);
            icon.setBounds(com.outfit7.funnetworks.util.Util.getIconRectBasedOnBackgroundPadding(getBackground()));
            setCompoundDrawables(icon, null, null, null);
        }
    }

    public void init(CharSequence text, Drawable icon) {
        setText(text);
        Typeface semiBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
        if (semiBoldTypeface != null) {
            setTypeface(semiBoldTypeface);
        }
        icon.setBounds(com.outfit7.funnetworks.util.Util.getIconRectBasedOnBackgroundPadding(getBackground()));
        setCompoundDrawables(icon, null, null, null);
    }
}
