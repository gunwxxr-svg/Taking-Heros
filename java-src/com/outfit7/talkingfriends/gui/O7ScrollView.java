package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes4.dex */
public class O7ScrollView extends ScrollView {
    private boolean scrollLocked;

    public O7ScrollView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.scrollLocked = false;
    }

    public O7ScrollView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.scrollLocked = false;
    }

    public O7ScrollView(Context context) {
        super(context);
        this.scrollLocked = false;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        if (this.scrollLocked) {
            return false;
        }
        return super.onInterceptTouchEvent(ev);
    }

    public boolean isScrollLocked() {
        return this.scrollLocked;
    }

    public void setScrollLocked(boolean scrollLocked) {
        this.scrollLocked = scrollLocked;
    }
}
