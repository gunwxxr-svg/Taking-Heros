package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class O7ButtonLayout extends RelativeLayout {
    private static final String TAG = O7ButtonLayout.class.getName();

    public O7ButtonLayout(Context context) {
        super(context);
    }

    public O7ButtonLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        if (changed) {
            float w = 0.0f;
            float d = 0.0f;
            float h = 0.0f;
            int c = getChildCount();
            for (int i = 0; i < c; i++) {
                View child = getChildAt(i);
                if (w == 0.0f) {
                    w = child.getMeasuredWidth();
                    h = child.getMeasuredHeight();
                    d = ((r - l) - (c * w)) / (c - 1.0f);
                }
                int cl = (int) (i * (w + d));
                child.layout(cl, 0, (int) (cl + w), (int) h);
            }
        }
    }
}
