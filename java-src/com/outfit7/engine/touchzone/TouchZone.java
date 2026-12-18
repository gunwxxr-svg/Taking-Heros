package com.outfit7.engine.touchzone;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Bounds;

/* JADX INFO: loaded from: classes4.dex */
public class TouchZone extends View {
    public static final int DEFAULT_TRIGGER_MILLIS = 200;
    public static final int MAX_POINTERS = 10;
    public static TouchZone focusedTZ;
    private Gesture gesture;
    private int h;
    protected int triggerClickMillis;
    private int w;
    private int x;
    private int y;

    public static void grabFocus(TouchZone tz) {
        focusedTZ = tz;
    }

    public static void releaseFocus() {
        focusedTZ = null;
    }

    public TouchZone(Context context) {
        this(context, 200);
    }

    public TouchZone(Context context, int triggerClickMillis) {
        super(context);
        Preconditions.checkState(triggerClickMillis >= 0, "Trigger click millis must be >= 0");
        this.triggerClickMillis = triggerClickMillis;
        setHapticFeedbackEnabled(false);
        setSoundEffectsEnabled(false);
    }

    public void newGesture(Gesture gesture) {
        if (this.gesture == null) {
            this.gesture = gesture;
            return;
        }
        Gesture currGesture = this.gesture;
        while (currGesture.next != null) {
            currGesture = currGesture.next;
        }
        currGesture.next = gesture;
    }

    public Gesture getGesture() {
        return this.gesture;
    }

    public void setGesture(Gesture gesture) {
        this.gesture = gesture;
    }

    public void startDispatching(int pid) {
        if (this.gesture != null) {
            this.gesture.startDispatching(pid);
        }
    }

    public void dispatchEvent(int pid, int action, int x, int y) {
        if (this.gesture != null) {
            this.gesture.processEvent(pid, action, x, y);
        }
    }

    public void cancelEvent(int pid) {
        if (this.gesture != null) {
            this.gesture.cancelEvent(pid);
        }
    }

    public void cancelEvent(int pid, int action, int x, int y) {
        if (this.gesture != null) {
            this.gesture.cancelEvent(pid, action, x, y);
        }
    }

    public void setGeom(Bounds bounds) {
        setGeom(bounds.x, bounds.y, bounds.width, bounds.height);
    }

    public void setGeom(int x, int y, int w, int h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        MainProxy mainProxy = TalkingFriendsApplication.getMainActivity();
        layoutParams.width = (int) (w * mainProxy.origVsFixedRatio * mainProxy.imgRatio);
        layoutParams.height = (int) (h * mainProxy.origVsFixedRatio * mainProxy.imgRatio);
        layoutParams.leftMargin = (int) ((x * mainProxy.origVsFixedRatio * mainProxy.imgRatio) + mainProxy.unNormalisedLeftMarginDelta);
        layoutParams.topMargin = (int) ((y * mainProxy.origVsFixedRatio * mainProxy.imgRatio) + mainProxy.unNormalisedTopMarginDelta);
    }

    public void layout() {
        setGeom(this.x, this.y, this.w, this.h);
    }
}
