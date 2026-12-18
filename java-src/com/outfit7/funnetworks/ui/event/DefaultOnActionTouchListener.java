package com.outfit7.funnetworks.ui.event;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DefaultOnActionTouchListener implements OnActionTouchListener, View.OnTouchListener {
    private boolean finished = false;

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        int actionCode = action & 255;
        float evx = event.getX();
        float evy = event.getY();
        int w = v.getWidth();
        int h = v.getHeight();
        boolean inside = evx >= 0.0f && evy >= 0.0f && evx < ((float) w) && evy < ((float) h);
        if (event.getPointerId(0) == 0) {
            switch (actionCode) {
                case 0:
                    this.finished = false;
                    onPress(v, event);
                    return true;
                case 1:
                    if (this.finished) {
                        return true;
                    }
                    this.finished = true;
                    onRelease(v, event);
                    return true;
                case 2:
                    if (!this.finished && !inside) {
                        this.finished = true;
                        onCancel(v, event);
                        return inside;
                    }
                    return inside;
                case 3:
                case 5:
                    this.finished = true;
                    onCancel(v, event);
                    return true;
                case 4:
                default:
                    return inside;
            }
        }
        return inside;
    }
}
