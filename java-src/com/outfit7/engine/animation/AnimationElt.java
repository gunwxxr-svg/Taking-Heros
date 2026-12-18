package com.outfit7.engine.animation;

import com.outfit7.engine.sound.Sound;

/* JADX INFO: loaded from: classes2.dex */
public class AnimationElt {
    private final AnimatingThread animatingThread;
    public BitmapProxy bmProxy;
    private boolean canCache;
    public boolean canRemove;
    Effect effect;
    public String image;
    public int imgIdx;
    private boolean killMic = true;
    boolean shouldPause;
    public int sndSkipFrames;
    public String sound;
    public long stopDelayMillis;
    Sound wavSound;
    int z;

    public AnimationElt(AnimatingThread animatingThread) {
        this.animatingThread = animatingThread;
    }

    public AnimationElt setKillMic(boolean killMic) {
        this.killMic = killMic;
        return this;
    }

    public boolean getKillMic() {
        return this.killMic;
    }

    AnimationElt setImage(int image) {
        this.image = this.animatingThread.getImages().get(image);
        this.imgIdx = image;
        return this;
    }

    public AnimationElt setBitmapProxy(BitmapProxy bmProxy) {
        this.bmProxy = bmProxy;
        return this;
    }

    public AnimationElt canCache(boolean canCache) {
        this.canCache = canCache;
        return this;
    }

    public boolean canCache() {
        return this.canCache;
    }

    public void dontCache() {
        if (this.bmProxy != null && this.bmProxy.bm != null && this.bmProxy.canRecycle) {
            this.bmProxy.bm.recycle();
        }
    }

    public AnimationElt setSound(String sound) {
        return setSound(sound, false);
    }

    AnimationElt setSound(String sound, boolean shouldPause) {
        this.sound = sound;
        this.shouldPause = shouldPause;
        return this;
    }

    public AnimationElt setSound(Sound sound) {
        this.wavSound = sound;
        return this;
    }

    public AnimationElt setStopDelay(long stopDelayMillis) {
        this.stopDelayMillis = stopDelayMillis;
        return this;
    }

    public String toString() {
        return this.image;
    }

    public AnimationElt addEffect(Effect effect) {
        this.effect = effect;
        return this;
    }

    public AnimationElt sndSkipFrames(int sndSkipFrames) {
        this.sndSkipFrames = sndSkipFrames;
        return this;
    }
}
