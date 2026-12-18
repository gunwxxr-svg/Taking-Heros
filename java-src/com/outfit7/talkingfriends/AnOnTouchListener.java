package com.outfit7.talkingfriends;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
class AnOnTouchListener extends Thread implements View.OnTouchListener {
    private static final float CLICK_MARGIN = 5.0f;
    private static final long INTENT_DETECTION_MILLIS = 200;
    private Activity activity;
    private float drMax;
    private OnTouchHandler handler;
    private long lastDownTime;
    private long nTouchDowns;
    private View view;
    private float xDown;
    private float yDown;
    private Lock lock = new ReentrantLock();
    private Condition startedCond = this.lock.newCondition();
    private Condition tickCond = this.lock.newCondition();

    public AnOnTouchListener(Activity activity) {
        this.activity = activity;
        this.lock.lock();
        try {
            start();
            try {
                this.startedCond.await();
            } catch (InterruptedException e) {
            }
        } finally {
            this.lock.unlock();
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0051 */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() {
        /*
            r6 = this;
            java.util.concurrent.locks.Lock r1 = r6.lock
            r1.lock()
            android.os.HandlerThread r0 = new android.os.HandlerThread     // Catch: java.lang.Throwable -> L3c
            java.lang.String r1 = "onTouch"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L3c
            r0.start()     // Catch: java.lang.Throwable -> L3c
            com.outfit7.talkingfriends.AnOnTouchListener$OnTouchHandler r1 = new com.outfit7.talkingfriends.AnOnTouchListener$OnTouchHandler     // Catch: java.lang.Throwable -> L3c
            android.os.Looper r2 = r0.getLooper()     // Catch: java.lang.Throwable -> L3c
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L3c
            r6.handler = r1     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.locks.Condition r1 = r6.startedCond     // Catch: java.lang.Throwable -> L3c
            r1.signal()     // Catch: java.lang.Throwable -> L3c
            java.util.concurrent.locks.Lock r1 = r6.lock
            r1.unlock()
        L24:
            java.util.concurrent.locks.Lock r1 = r6.lock
            r1.lock()
            long r2 = r6.lastDownTime     // Catch: java.lang.Throwable -> L51
            r4 = 0
            int r1 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r1 != 0) goto L43
            java.util.concurrent.locks.Condition r1 = r6.tickCond     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L5a
            r1.await()     // Catch: java.lang.Throwable -> L51 java.lang.InterruptedException -> L5a
        L36:
            java.util.concurrent.locks.Lock r1 = r6.lock
            r1.unlock()
            goto L24
        L3c:
            r1 = move-exception
            java.util.concurrent.locks.Lock r2 = r6.lock
            r2.unlock()
            throw r1
        L43:
            java.util.concurrent.locks.Lock r1 = r6.lock
            r1.unlock()
            r2 = 200(0xc8, double:9.9E-322)
            java.lang.Thread.sleep(r2)     // Catch: java.lang.InterruptedException -> L58
        L4d:
            r6.tick()
            goto L24
        L51:
            r1 = move-exception
            java.util.concurrent.locks.Lock r2 = r6.lock
            r2.unlock()
            throw r1
        L58:
            r1 = move-exception
            goto L4d
        L5a:
            r1 = move-exception
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.outfit7.talkingfriends.AnOnTouchListener.run():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View.OnTouchListener
    public synchronized boolean onTouch(final View view, final MotionEvent event) {
        switch (event.getAction()) {
            case 0:
                this.xDown = event.getRawX();
                this.yDown = event.getRawY();
                this.drMax = 0.0f;
                this.view = view;
                this.lock.lock();
                try {
                    this.lastDownTime = System.currentTimeMillis();
                    this.tickCond.signal();
                    this.lock.unlock();
                } catch (Throwable th) {
                    this.lock.unlock();
                    throw th;
                }
                break;
            case 1:
                this.nTouchDowns++;
                this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.AnOnTouchListener.1
                    private long currTouchDowns;

                    {
                        this.currTouchDowns = AnOnTouchListener.this.nTouchDowns;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        AnOnTouchListener.this.lock.lock();
                        try {
                            if (AnOnTouchListener.this.lastDownTime != 0) {
                                AnOnTouchListener.this.lastDownTime = 0L;
                                if (event.getEventTime() - event.getDownTime() < 200) {
                                    AnOnTouchListener.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.AnOnTouchListener.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (AnonymousClass1.this.currTouchDowns >= AnOnTouchListener.this.nTouchDowns) {
                                                view.performClick();
                                            }
                                        }
                                    });
                                }
                            }
                        } finally {
                            AnOnTouchListener.this.lock.unlock();
                        }
                    }
                });
                break;
            case 2:
                float dx = Math.abs(event.getRawX() - this.xDown);
                float dy = Math.abs(event.getRawY() - this.yDown);
                if (dx > this.drMax) {
                    this.drMax = dx;
                }
                if (dy > this.drMax) {
                    this.drMax = dy;
                }
                break;
            default:
                break;
        }
        return true;
    }

    private void tick() {
        this.lock.lock();
        try {
            if (this.lastDownTime != 0) {
                if (this.drMax < CLICK_MARGIN) {
                    this.handler.post(new Runnable() { // from class: com.outfit7.talkingfriends.AnOnTouchListener.2
                        private long currTouchDowns;

                        {
                            this.currTouchDowns = AnOnTouchListener.this.nTouchDowns;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            AnOnTouchListener.this.lock.lock();
                            try {
                                AnOnTouchListener.this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.AnOnTouchListener.2.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (AnonymousClass2.this.currTouchDowns >= AnOnTouchListener.this.nTouchDowns) {
                                            AnOnTouchListener.this.view.performClick();
                                        }
                                    }
                                });
                            } finally {
                                AnOnTouchListener.this.lock.unlock();
                            }
                        }
                    });
                    this.lastDownTime = 0L;
                } else {
                    this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.AnOnTouchListener.3
                        @Override // java.lang.Runnable
                        public void run() {
                            if (AnOnTouchListener.this.view.isShown()) {
                                AnOnTouchListener.this.view.performLongClick();
                            }
                        }
                    });
                }
            }
        } finally {
            this.lock.unlock();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class OnTouchHandler extends Handler {
        OnTouchHandler(Looper looper) {
            super(looper);
        }
    }
}
