package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes3.dex */
public class O7RelativeLayout extends RelativeLayout {
    KeyEventPreImeCallback callback;
    private OnLayoutCallback onLayoutCallback;

    /* JADX INFO: loaded from: classes2.dex */
    public interface KeyEventPreImeCallback {
        boolean onKeyEventPreIme(KeyEvent keyEvent);
    }

    public O7RelativeLayout(Context context) {
        super(context);
    }

    public O7RelativeLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7RelativeLayout(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        if (this.onLayoutCallback != null) {
            boolean stop = this.onLayoutCallback.onLayout(changed, l, t, r, b);
            if (stop) {
                return;
            }
        }
        try {
            super.onLayout(changed, l, t, r, b);
        } catch (NullPointerException e) {
        }
    }

    public OnLayoutCallback getOnLayoutCallback() {
        return this.onLayoutCallback;
    }

    public void setOnLayoutCallback(OnLayoutCallback onLayoutCallback) {
        this.onLayoutCallback = onLayoutCallback;
    }

    public synchronized void registerKeyPreImeCallback(KeyEventPreImeCallback callback) {
        this.callback = callback;
    }

    @Override // android.view.ViewGroup, android.view.View
    public synchronized boolean dispatchKeyEventPreIme(KeyEvent event) {
        return this.callback != null ? this.callback.onKeyEventPreIme(event) : super.dispatchKeyEventPreIme(event);
    }
}
