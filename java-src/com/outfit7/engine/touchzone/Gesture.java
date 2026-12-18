package com.outfit7.engine.touchzone;

import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public class Gesture {
    protected Gesture next;
    protected TouchZone tz;
    protected int[] nEvents = new int[10];
    protected int[] sx = new int[10];
    protected int[] sy = new int[10];

    public Gesture(TouchZone tz) {
        this.tz = tz;
    }

    protected void processEvent(int pid, int action, int x, int y) {
        Util.ensureUiThread();
        int[] iArr = this.nEvents;
        iArr[pid] = iArr[pid] + 1;
        if (this.next != null) {
            this.next.processEvent(pid, action, x, y);
        }
    }

    protected void cancelEvent(int pid) {
        Util.ensureUiThread();
        if (this.next != null) {
            this.next.cancelEvent(pid);
        }
        this.nEvents[pid] = 0;
    }

    protected void cancelEvent(int pid, int action, int x, int y) {
        Util.ensureUiThread();
        if (this.next != null) {
            this.next.cancelEvent(pid, action, x, y);
        }
        this.nEvents[pid] = 0;
    }

    protected void startDispatching(int pid) {
        Util.ensureUiThread();
        this.nEvents[pid] = 0;
        if (this.next != null) {
            this.next.startDispatching(pid);
        }
    }
}
