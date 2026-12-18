package com.outfit7.talkingfriends.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.widget.ImageView;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public class ImageViewAnimator {
    private List<Bitmap> bmpList = new LinkedList();
    private Bitmap next;
    private Bitmap prev;
    private int sleepMillis;
    private int steps;
    private ImageView v;

    public ImageViewAnimator(ImageView v, Bitmap prev, Bitmap next, int steps, int sleepMillis) {
        this.v = v;
        this.prev = prev;
        this.next = next;
        this.steps = steps;
        this.sleepMillis = sleepMillis;
    }

    private void draw(int i, Bitmap src) {
        Matrix m = new Matrix();
        final Bitmap bm = Bitmap.createBitmap(src.getWidth(), src.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bm);
        m.setScale(i / this.steps, 1.0f, src.getWidth() / 2.0f, 0.0f);
        canvas.drawBitmap(src, m, null);
        this.bmpList.add(bm);
        this.v.post(new Runnable() { // from class: com.outfit7.talkingfriends.util.ImageViewAnimator.1
            @Override // java.lang.Runnable
            public void run() {
                ImageViewAnimator.this.v.setImageBitmap(bm);
            }
        });
    }

    public void animate() {
        for (int i = this.steps - 1; i >= 0; i--) {
            draw(i, this.prev);
            try {
                Thread.sleep(this.sleepMillis);
            } catch (InterruptedException e) {
            }
        }
        for (int i2 = 1; i2 <= this.steps; i2++) {
            draw(i2, this.next);
            try {
                Thread.sleep(this.sleepMillis);
            } catch (InterruptedException e2) {
            }
        }
        final Lock lock = new ReentrantLock();
        final Condition cond = lock.newCondition();
        lock.lock();
        try {
            this.v.post(new Runnable() { // from class: com.outfit7.talkingfriends.util.ImageViewAnimator.2
                @Override // java.lang.Runnable
                public void run() {
                    ImageViewAnimator.this.v.setImageBitmap(ImageViewAnimator.this.next);
                    lock.lock();
                    try {
                        cond.signal();
                    } finally {
                        lock.unlock();
                    }
                }
            });
            cond.await();
            for (Bitmap bm : this.bmpList) {
                bm.recycle();
            }
            lock.unlock();
        } catch (InterruptedException e3) {
            lock.unlock();
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
