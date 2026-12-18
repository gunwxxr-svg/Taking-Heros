package com.outfit7.funnetworks.ui.event;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MultiTouchOnActionTouchListener implements OnActionTouchListener, View.OnTouchListener {
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        switch (action) {
            case 0:
            case 5:
                onPress(v, event);
                break;
            case 1:
            case 3:
            case 6:
                onRelease(v, event);
                break;
        }
        return true;
    }
}
