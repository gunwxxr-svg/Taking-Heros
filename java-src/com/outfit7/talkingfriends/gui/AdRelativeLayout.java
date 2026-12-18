package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.outfit7.talkingfriends.ad.AdManager;

/* JADX INFO: loaded from: classes2.dex */
public class AdRelativeLayout extends RelativeLayout {
    public AdRelativeLayout(Context context) {
        super(context);
    }

    public AdRelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public AdRelativeLayout(Context context, AttributeSet attrs, int defStyle) {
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

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        try {
            super.onLayout(changed, left, top, right, bottom);
        } catch (NullPointerException e) {
        }
        if (changed && bottom != 0) {
            post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.AdRelativeLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    AdManager adManager = AdManager.getAdManagerCallback().getAdManager();
                    adManager.onAdLayout();
                }
            });
        }
    }
}
