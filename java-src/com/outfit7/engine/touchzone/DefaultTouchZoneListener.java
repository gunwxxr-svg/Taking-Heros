package com.outfit7.engine.touchzone;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultTouchZoneListener implements View.OnTouchListener {
    private final List<TouchZone> touchZones;
    private boolean useMultiTouchButtons;
    private final TouchZone[] currentTouchZones = new TouchZone[10];
    private final View[] currentButtons = new View[10];
    private List<View> buttons = new LinkedList();

    void setUseMultiTouchButtons(boolean useMultiTouchButtons) {
        this.useMultiTouchButtons = useMultiTouchButtons;
    }

    public DefaultTouchZoneListener(List<TouchZone> touchZones) {
        this.touchZones = touchZones;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int action = event.getAction();
        int actionCode = action & 255;
        int actionPid = -1;
        if (actionCode == 6) {
            int actionIndex = event.getActionIndex();
            actionPid = event.getPointerId(actionIndex);
            actionCode = 1;
        } else if (actionCode == 5) {
            actionCode = 0;
            int actionIndex2 = event.getActionIndex();
            actionPid = event.getPointerId(actionIndex2);
        } else if (actionCode == 3) {
            actionCode = 1;
        }
        for (int pIdx = 0; pIdx < event.getPointerCount(); pIdx++) {
            int pid = event.getPointerId(pIdx);
            if (actionPid == -1 || pid == actionPid) {
                if (pid >= this.currentTouchZones.length) {
                    return false;
                }
                float evx = event.getX(pIdx);
                float evy = event.getY(pIdx);
                boolean haveDispatchedEvent = false;
                if (this.useMultiTouchButtons) {
                    if (actionCode == 0) {
                        if (pid == actionPid) {
                            synchronized (this) {
                                for (View button : this.buttons) {
                                    if (button.isShown()) {
                                        int[] xy = new int[2];
                                        button.getLocationOnScreen(xy);
                                        int x = xy[0];
                                        int y = xy[1];
                                        int w = button.getWidth();
                                        int h = button.getHeight();
                                        if (evx >= x && evy >= y && evx < x + w && evy < y + h) {
                                            MotionEvent e = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, evx - x, evy - y, 0);
                                            button.dispatchTouchEvent(e);
                                            this.currentButtons[pid] = button;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (actionCode == 1) {
                        if (this.currentButtons[pid] != null && (actionPid == -1 || actionPid == pid)) {
                            int[] xy2 = new int[2];
                            this.currentButtons[pid].getLocationOnScreen(xy2);
                            MotionEvent e2 = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, evx - xy2[0], evy - xy2[1], 0);
                            this.currentButtons[pid].dispatchTouchEvent(e2);
                            this.currentButtons[pid] = null;
                        }
                    } else if (this.currentButtons[pid] != null) {
                        int[] xy3 = new int[2];
                        this.currentButtons[pid].getLocationOnScreen(xy3);
                        MotionEvent e3 = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 2, evx - xy3[0], evy - xy3[1], 0);
                        this.currentButtons[pid].dispatchTouchEvent(e3);
                    }
                }
                if (TouchZone.focusedTZ != null) {
                    TouchZone.focusedTZ.dispatchEvent(pid, actionCode, ((int) evx) - TouchZone.focusedTZ.getLeft(), ((int) evy) - TouchZone.focusedTZ.getTop());
                    haveDispatchedEvent = true;
                } else {
                    for (int i = this.touchZones.size() - 1; i >= 0; i--) {
                        TouchZone tz = this.touchZones.get(i);
                        int x2 = tz.getLeft();
                        int y2 = tz.getTop();
                        int w2 = tz.getWidth();
                        int h2 = tz.getHeight();
                        if (tz.getVisibility() == 0 && evx >= x2 && evy >= y2 && evx < x2 + w2 && evy < y2 + h2) {
                            if (tz != this.currentTouchZones[pid]) {
                                tz.startDispatching(pid);
                                if (this.currentTouchZones[pid] != null) {
                                    this.currentTouchZones[pid].cancelEvent(pid, action, ((int) evx) - this.currentTouchZones[pid].getLeft(), ((int) evy) - this.currentTouchZones[pid].getTop());
                                }
                            }
                            this.currentTouchZones[pid] = tz;
                            tz.dispatchEvent(pid, actionCode, ((int) evx) - x2, ((int) evy) - y2);
                            haveDispatchedEvent = true;
                            break;
                        }
                    }
                }
                if (!haveDispatchedEvent) {
                    if (this.currentTouchZones[pid] != null) {
                        this.currentTouchZones[pid].cancelEvent(pid, action, ((int) evx) - this.currentTouchZones[pid].getLeft(), ((int) evy) - this.currentTouchZones[pid].getTop());
                    }
                    this.currentTouchZones[pid] = null;
                }
                if (actionCode == 1 && this.currentTouchZones[pid] != null) {
                    this.currentTouchZones[pid] = null;
                }
            }
        }
        return true;
    }

    synchronized void setButtons(List<View> buttons) {
        this.buttons = buttons;
    }
}
