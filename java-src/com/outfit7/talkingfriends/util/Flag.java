package com.outfit7.talkingfriends.util;

/* JADX INFO: loaded from: classes2.dex */
public class Flag {
    private int setCounter;

    public synchronized boolean set(boolean value) {
        boolean z;
        synchronized (this) {
            this.setCounter = Math.max(0, (value ? 1 : -1) + this.setCounter);
            z = this.setCounter > 0;
        }
        return z;
    }

    public synchronized boolean isSet() {
        return this.setCounter > 0;
    }
}
