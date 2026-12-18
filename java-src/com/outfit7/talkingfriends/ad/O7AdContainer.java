package com.outfit7.talkingfriends.ad;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class O7AdContainer extends RelativeLayout {
    public O7AdContainer(Context context) {
        super(context);
    }

    public O7AdContainer(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7AdContainer(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
    }

    void calcLayout() {
        WindowManager wm = (WindowManager) getContext().getSystemService("window");
        Display display = wm.getDefaultDisplay();
        try {
            measure(display.getWidth(), display.getHeight());
            ViewGroup.LayoutParams lp = getLayoutParams();
            lp.height = getChildAt(1).getMeasuredHeight();
            if (getChildAt(0).isShown()) {
                lp.height += getChildAt(0).getMeasuredHeight();
            }
            if (getChildAt(2).isShown()) {
                lp.height += getChildAt(2).getMeasuredHeight();
            }
            setLayoutParams(lp);
            Logger.debug("==920==", "root ad h = %s", (Object) Integer.valueOf(lp.height));
        } catch (IllegalStateException e) {
        }
    }
}
