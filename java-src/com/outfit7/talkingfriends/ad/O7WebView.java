package com.outfit7.talkingfriends.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes3.dex */
public class O7WebView extends WebView {
    public O7WebView(Context context) {
        super(context);
    }

    public O7WebView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7WebView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.widget.AbsoluteLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        super.onLayout(changed, l, t, r, b);
        if (changed) {
            post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.O7WebView.1
                @Override // java.lang.Runnable
                public void run() {
                    O7WebView.this.loadUrl("javascript:Init();");
                }
            });
        }
    }
}
