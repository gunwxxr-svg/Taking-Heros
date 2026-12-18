package com.safedk.android.analytics.brandsafety;

import android.view.MotionEvent;
import android.view.View;
import com.mopub.nativeads.ClickInterface;

/* JADX INFO: loaded from: classes.dex */
public class n implements View.OnTouchListener, ClickInterface {
    private final String a;
    private View.OnTouchListener b;
    private ClickInterface c;
    private String d;

    public n(View.OnTouchListener onTouchListener, String str) {
        this.a = n.class.getSimpleName();
        this.b = null;
        this.c = null;
        this.b = onTouchListener;
        this.d = str;
    }

    public n(ClickInterface clickInterface) {
        this.a = n.class.getSimpleName();
        this.b = null;
        this.c = null;
        this.c = clickInterface;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (this.b == null) {
            return false;
        }
        DetectTouchUtils.a(v, event, this.d);
        return this.b.onTouch(v, event);
    }

    @Override // com.mopub.nativeads.ClickInterface
    public void handleClick(View view) {
        if (view != null && this.c != null) {
            DetectTouchUtils.a(view, "com.mopub");
            this.c.handleClick(view);
        }
    }
}
