package com.outfit7.funnetworks.ui.event;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class DelayedButtonOnActionTouchListener extends ButtonOnActionTouchListener {
    private final long minPressedMs;
    private long pressedStartMillis;
    private boolean released;
    private Thread waitThread;

    public abstract void onMaturePress(View view);

    public abstract void onPrematureRelease(View view);

    public DelayedButtonOnActionTouchListener(long minPressedMs) {
        this.minPressedMs = minPressedMs;
    }

    @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onPress(final View v, MotionEvent event) {
        super.onPress(v, event);
        this.pressedStartMillis = System.currentTimeMillis();
        this.released = false;
        Runnable reportButtonRunnable = new Runnable() { // from class: com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(DelayedButtonOnActionTouchListener.this.minPressedMs);
                    if (!DelayedButtonOnActionTouchListener.this.released) {
                        v.post(new Runnable() { // from class: com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener.1.2
                            @Override // java.lang.Runnable
                            public void run() {
                                DelayedButtonOnActionTouchListener.this.onMaturePress(v);
                                DelayedButtonOnActionTouchListener.this.removeColorFilter(v);
                            }
                        });
                    }
                } catch (InterruptedException e) {
                    v.post(new Runnable() { // from class: com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            DelayedButtonOnActionTouchListener.this.removeColorFilter(v);
                        }
                    });
                }
            }
        };
        this.waitThread = new Thread(reportButtonRunnable);
        this.waitThread.start();
    }

    @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onRelease(View v, MotionEvent event) {
        super.onRelease(v, event);
        this.released = true;
        if (this.pressedStartMillis + this.minPressedMs > System.currentTimeMillis()) {
            if (this.waitThread != null) {
                this.waitThread.interrupt();
            }
            onPrematureRelease(v);
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
    public void onCancel(View v, MotionEvent event) {
        super.onCancel(v, event);
        this.released = true;
        if (this.waitThread != null) {
            this.waitThread.interrupt();
        }
    }
}
