package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class AdFrameLayout extends FrameLayout {
    public AdFrameLayout(Context context) {
        super(context);
    }

    public AdFrameLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public AdFrameLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int direction, Rect previouslyFocusedRect) {
        try {
            return super.onRequestFocusInDescendants(direction, previouslyFocusedRect);
        } catch (NullPointerException e) {
            return false;
        }
    }
}
