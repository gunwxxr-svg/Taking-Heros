package com.outfit7.engine.animation;

import android.app.Activity;
import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public abstract class Effect {
    protected Activity activity;

    public abstract void executeLive();

    public abstract void executeRecording();

    public Effect activity(Activity activity) {
        this.activity = activity;
        return this;
    }

    public void reset() {
    }

    public void nextEffectFrame() {
    }

    public void draw(Canvas c) {
    }

    public boolean haveFinished() {
        return true;
    }
}
