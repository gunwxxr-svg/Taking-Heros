package com.outfit7.talkingfriends.animations;

import com.outfit7.engine.Engine;
import com.outfit7.engine.RecorderStopAction;
import com.outfit7.engine.animation.ActionThread;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.engine.sound.Listener;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultListenAnimation extends AnimatingThread implements ListenAnimation {
    private boolean dontResetMarkedPosition;
    private final SpeechAnimation speechAnimation;
    private Lock recorderLock = new ReentrantLock();
    private Condition startRecorder = this.recorderLock.newCondition();

    public DefaultListenAnimation(SpeechAnimation speechAnimation) {
        Preconditions.checkNotNull(speechAnimation, "speechAnimation must not be null");
        this.speechAnimation = speechAnimation;
        setActionPriority(40);
        this.killListener = false;
        this.isRecordable = false;
        this.requestIdleAnimation = false;
    }

    @Override // com.outfit7.talkingfriends.animations.ListenAnimation
    public void setListener(Listener listener) {
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        Engine.getEngine().recorder.disableRecorder();
        loadImageDir(getSpeechAnimation().getListenAnimationDir());
        addImages(getSpeechAnimation().firstImageIdx(), getSpeechAnimation().lastImageIdx());
        this.cycleBegin = getSpeechAnimation().getCycleBegin();
        this.cycleEnd = getSpeechAnimation().getCycleEnd();
        getSpeechAnimation().listeningStarted();
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onExit() {
        super.onExit();
        Engine.getEngine().recorder.enableRecorder();
        getSpeechAnimation().resetBoredom();
        this.recorderLock.lock();
        try {
            this.startRecorder.signal();
            this.recorderLock.unlock();
            getSpeechAnimation().listeningFinished();
        } catch (Throwable th) {
            this.recorderLock.unlock();
            throw th;
        }
    }

    public void quit(ActionThread nextTask) {
        super.quit();
        if (nextTask instanceof RecorderStopAction) {
            this.dontResetMarkedPosition = true;
        }
    }

    @Override // com.outfit7.engine.animation.ActionThread
    public void quit() {
        super.quit();
        Engine.getEngine().recorder.enableRecorder();
    }

    @Override // com.outfit7.talkingfriends.animations.ListenAnimation
    public void stopListening() {
        this.recorderLock.lock();
        try {
            this.quit = true;
        } finally {
            this.recorderLock.unlock();
        }
    }

    public SpeechAnimation getSpeechAnimation() {
        return this.speechAnimation;
    }

    public void scheduleIdleAnimation() {
        this.requestIdleAnimation = true;
    }
}
