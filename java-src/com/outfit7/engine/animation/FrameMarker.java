package com.outfit7.engine.animation;

/* JADX INFO: loaded from: classes2.dex */
public class FrameMarker {
    private long mark = System.currentTimeMillis();
    private int seqNum;

    public boolean skip() {
        this.seqNum++;
        long now = System.currentTimeMillis();
        return this.mark + ((long) (this.seqNum * 100)) <= now;
    }

    public void sleep() {
        long now = System.currentTimeMillis();
        long tmdur = now - (this.mark + ((long) ((this.seqNum - 1) * 100)));
        if (tmdur < 100) {
            try {
                Thread.sleep(100 - tmdur);
            } catch (Exception e) {
            }
        }
    }

    public void sleepEndFrame() {
        long tmdur = System.currentTimeMillis() - this.mark;
        if (tmdur < 100) {
            try {
                Thread.sleep(100 - tmdur);
            } catch (Exception e) {
            }
        }
    }

    public long getMark() {
        return this.mark;
    }

    public long getCurrPos() {
        return this.mark + ((long) (this.seqNum * 100));
    }
}
