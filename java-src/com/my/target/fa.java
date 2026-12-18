package com.my.target;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* JADX INFO: compiled from: SliderLayoutManager.java */
/* JADX INFO: loaded from: classes4.dex */
final class fa extends LinearLayoutManager {
    private int dZ;
    private final int df;
    private int ea;

    fa(Context context) {
        super(context, 0, false);
        this.df = cm.x(context).n(16);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public final void measureChildWithMargins(View child, int widthUsed, int heightUsed) {
        float f;
        int i;
        int i2;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
        int width = getWidth();
        int height = getHeight();
        if (height != 0 && width != 0 && this.ea != 0 && this.dZ != 0) {
            if (width < height) {
                f = 0.125f;
            } else {
                f = 0.05f;
            }
            int paddingRight = getPaddingRight();
            int paddingLeft = getPaddingLeft();
            if (width / height > (this.dZ + (this.df * 2)) / this.ea) {
                int i3 = ((int) ((this.dZ * height) / this.ea)) - (this.df * 2);
                i2 = ((int) (width - ((f * width) + ((width + i3) / 2)))) / 2;
                i = i3;
            } else {
                i = (((int) ((1.0f - (f * 2.0f)) * width)) - paddingRight) - paddingLeft;
                i2 = 0;
            }
            if (getItemViewType(child) == 1) {
                layoutParams.leftMargin = (int) ((((width - paddingLeft) - paddingRight) - i) / 2.0f);
                layoutParams.rightMargin = i2;
            } else if (getItemViewType(child) == 2) {
                layoutParams.rightMargin = (int) ((((width - paddingLeft) - paddingRight) - i) / 2.0f);
                layoutParams.leftMargin = i2;
            } else {
                layoutParams.leftMargin = i2;
                layoutParams.rightMargin = i2;
            }
            child.measure(getChildMeasureSpec(width, getWidthMode(), paddingLeft + paddingRight + layoutParams.leftMargin + layoutParams.rightMargin + widthUsed, i, canScrollHorizontally()), getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin + heightUsed, layoutParams.height, canScrollVertically()));
        }
    }

    final void d(int i, int i2) {
        this.dZ = i;
        this.ea = i2;
    }
}
