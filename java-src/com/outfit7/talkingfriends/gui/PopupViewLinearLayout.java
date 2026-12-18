package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes4.dex */
public class PopupViewLinearLayout extends LinearLayout {
    public PopupViewLinearLayout(Context context) {
        super(context);
    }

    public PopupViewLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public PopupViewLinearLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        if (changed) {
            final int w = r - l;
            final int h = b - t;
            if (w != 0 && h != 0) {
                final PopupView top = (PopupView) getParent().getParent();
                if (Build.VERSION.SDK_INT > 17) {
                    top.setupBgnd(w, h);
                } else {
                    post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.PopupViewLinearLayout.1
                        @Override // java.lang.Runnable
                        public void run() {
                            top.setupBgnd(w, h);
                        }
                    });
                }
            }
        }
    }
}
