package com.my.target;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* JADX INFO: compiled from: MeasuringPromoLayoutManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class eq extends es {
    private final int df;
    int dg;
    private int dh;
    private int di;
    private float dj;
    private int dk;

    public eq(Context context) {
        super(context);
        this.dj = 0.125f;
        this.df = cm.x(context).n(16);
    }

    public final void K() {
        this.dj = 0.175f;
    }

    public final void f(int i) {
        this.dk = i;
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View child, int widthUsed, int heightUsed) {
        int i;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
        int width = getWidth();
        int height = getHeight();
        int iMax = 0;
        if (this.dj <= 0.0f) {
            if (width < height) {
                this.dj = 0.125f;
            } else {
                this.dj = 0.05f;
            }
        }
        if (this.di <= 0) {
            this.di = height;
        }
        if (this.dh <= 0) {
            this.dh = (int) (width - (width * (this.dj * 2.0f)));
        }
        if (height > 0 && width > 0 && this.di > 0 && this.dh > 0) {
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            if (width / height > this.dh / this.di) {
                i = ((int) ((this.dh * height) / this.di)) - this.df;
                if (this.dg > 0) {
                    iMax = this.dg;
                } else {
                    iMax = Math.max(this.dk, (int) (((int) (width - (((width + i) / 2.0f) + (width * this.dj)))) / 2.0f));
                }
            } else {
                i = (((int) (width / (1.0f + this.dj))) - paddingRight) - paddingLeft;
            }
            if (getItemViewType(child) == 1) {
                if (this.dn > 0) {
                    layoutParams.leftMargin = this.dn;
                } else {
                    layoutParams.leftMargin = (int) ((((width - paddingLeft) - paddingRight) - i) / 2.0f);
                }
                layoutParams.rightMargin = iMax;
            } else if (getItemViewType(child) == 2) {
                if (this.dn > 0) {
                    layoutParams.rightMargin = this.dn;
                } else {
                    layoutParams.rightMargin = (int) ((((width - paddingLeft) - paddingRight) - i) / 2.0f);
                }
                layoutParams.leftMargin = iMax;
            } else {
                layoutParams.leftMargin = iMax;
                layoutParams.rightMargin = iMax;
            }
            child.measure(LinearLayoutManager.getChildMeasureSpec(width, getWidthMode(), paddingLeft + paddingRight + layoutParams.leftMargin + layoutParams.rightMargin + widthUsed, i, canScrollHorizontally()), LinearLayoutManager.getChildMeasureSpec(height, getHeightMode(), getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin + heightUsed, layoutParams.height, canScrollVertically()));
        }
    }
}
