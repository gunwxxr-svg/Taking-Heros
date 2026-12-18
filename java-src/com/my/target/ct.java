package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;

/* JADX INFO: compiled from: CardRecyclerLayoutManager.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ct extends LinearLayoutManager {

    /* JADX INFO: compiled from: CardRecyclerLayoutManager.java */
    public interface a {
        void onLayoutCompleted();
    }

    public ct(@NonNull Context context) {
        super(context, 0, false);
    }

    @Override // android.support.v7.widget.RecyclerView.LayoutManager
    public final void measureChildWithMargins(View child, int widthUsed, int heightUsed) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
        child.measure(LinearLayoutManager.getChildMeasureSpec((int) (getWidth() * 0.75f), getWidthMode(), getPaddingLeft() + getPaddingRight() + layoutParams.leftMargin + layoutParams.rightMargin + widthUsed, layoutParams.width, canScrollHorizontally()), LinearLayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + layoutParams.topMargin + layoutParams.bottomMargin + heightUsed, layoutParams.height, canScrollVertically()));
    }
}
