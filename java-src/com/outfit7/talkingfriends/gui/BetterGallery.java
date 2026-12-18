package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Gallery;

/* JADX INFO: loaded from: classes2.dex */
public class BetterGallery extends Gallery {
    private boolean scrollingHorizontally;

    public BetterGallery(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.scrollingHorizontally = false;
    }

    public BetterGallery(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.scrollingHorizontally = false;
    }

    public BetterGallery(Context context) {
        super(context);
        this.scrollingHorizontally = false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        super.onInterceptTouchEvent(ev);
        return this.scrollingHorizontally;
    }

    @Override // android.widget.Gallery, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
        this.scrollingHorizontally = true;
        return super.onScroll(e1, e2, distanceX, distanceY);
    }

    @Override // android.widget.Gallery, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case 1:
            case 3:
                this.scrollingHorizontally = false;
                break;
        }
        return super.onTouchEvent(event);
    }
}
