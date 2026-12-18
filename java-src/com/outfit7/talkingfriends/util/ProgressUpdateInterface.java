package com.outfit7.talkingfriends.util;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ProgressUpdateInterface {
    protected double progressMax;

    public abstract void updateProgress(double d);

    public void onStart() {
    }

    public void onFinish() {
    }

    public void onCancel() {
    }

    public void onError() {
    }

    public double getProgressMax() {
        return this.progressMax;
    }

    public void setProgressMax(double progressMax) {
        this.progressMax = progressMax;
    }
}
