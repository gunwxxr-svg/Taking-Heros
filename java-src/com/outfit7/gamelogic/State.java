package com.outfit7.gamelogic;

import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.animations.ListenAnimationFactory;
import com.outfit7.talkingfriends.animations.SpeechAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimationFactory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class State {
    private boolean entered = false;

    public abstract ListenAnimationFactory getListenAnimationFactory();

    public abstract SpeechAnimation getSpeechAnimation();

    public abstract TalkAnimationFactory getTalkAnimationFactory();

    public abstract AnimatingThread newIdleAnimation();

    public abstract State onAction(int i);

    public abstract boolean shouldListen();

    public void onEnter(Integer action, State previousState) {
        Util.ensureUiThread();
        this.entered = true;
    }

    public void onExit(Integer action, State newState) {
        Util.ensureUiThread();
        this.entered = false;
    }

    public void cancelAction(int action) {
    }

    public boolean isEntered() {
        return this.entered;
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public boolean shouldAcquireMicrophone() {
        return true;
    }
}
