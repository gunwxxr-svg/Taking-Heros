package com.outfit7.engine.animation;

import android.app.Activity;
import com.outfit7.engine.Engine;
import com.outfit7.engine.MessageHandler;
import com.outfit7.engine.sound.Listener;
import com.outfit7.engine.sound.Sound;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ActionThread extends Thread {
    public static final int PRIORITY_CHUCK_NORRIS = Integer.MAX_VALUE;
    public static final int PRIORITY_HIGH = 70;
    public static final int PRIORITY_HIGHER = 80;
    public static final int PRIORITY_HIGHEST = 90;
    public static final int PRIORITY_IDLE = 10;
    public static final int PRIORITY_LOW = 30;
    public static final int PRIORITY_LOWER = 20;
    public static final int PRIORITY_NONE = Integer.MIN_VALUE;
    public static final int PRIORITY_NORMAL = 50;
    public static final int PRIORITY_NORMAL_HIGH = 60;
    public static final int PRIORITY_NORMAL_LOW = 40;
    public static final int PRIORITY_ZERO = 0;
    public static final String TAG = ActionThread.class.getName();
    public Throwable creatingSpot;
    public Sound currSound;
    public Activity invokerActivity;
    protected Listener listener;
    private int nResetListener;
    public boolean quit;
    protected int soundOffset;
    public MessageHandler taskMsgHandler;
    public String type;
    public boolean killListener = true;
    protected boolean requestIdleAnimation = true;
    protected Lock lock = new ReentrantLock();
    protected Condition loopWaitCond = this.lock.newCondition();
    protected Condition startedCond = this.lock.newCondition();
    protected int priority = 50;

    protected abstract void execute();

    public ActionThread killListener() {
        this.killListener = true;
        return this;
    }

    public ActionThread() {
        setName(getClass().getSimpleName());
    }

    public void cleanUp() {
        synchronized (this) {
            if (this.currSound != null) {
                this.currSound.stopPlaying();
                this.currSound = null;
            }
        }
    }

    public void onRefuse() {
    }

    public void takeOver(ActionThread prevTask) {
        if (prevTask instanceof AnimatingThread) {
            AnimatingThread prevAnimatingThread = (AnimatingThread) prevTask;
            if (prevAnimatingThread.getAuxAnimations() != null) {
                synchronized (prevAnimatingThread.getAuxAnimations()) {
                    for (AnimatingThread auxAnimation : prevAnimatingThread.getAuxAnimations()) {
                        auxAnimation.dontStartIdle = true;
                        auxAnimation.quit();
                    }
                }
            }
        }
    }

    public void setupListener() {
        this.listener = Engine.getEngine().listener;
        if (this.listener != null && !this.killListener) {
            this.listener.listen();
        }
    }

    protected void resetListener() {
        int i = this.nResetListener;
        this.nResetListener = i + 1;
        if (i <= 0 && this.listener != null && !this.killListener) {
            this.listener.dontListen();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            execute();
            Engine.getEngine().msgLooper.getMsgHandler().remove(this);
            cleanUp();
            synchronized (this) {
                notify();
            }
        } finally {
            Engine.getEngine().msgLooper.getMsgHandler().remove(this);
            cleanUp();
            synchronized (this) {
                notify();
                resetListener();
            }
        }
    }

    public void quit() {
        this.quit = true;
    }

    public boolean postOnUi(Runnable action) {
        return Engine.getEngine().guiHandler.post(action);
    }

    public boolean postOnUiDelayed(Runnable action, long delayMillis) {
        return Engine.getEngine().guiHandler.postDelayed(action, delayMillis);
    }

    public ActionThread setActionPriority(int priority) {
        this.priority = priority;
        return this;
    }

    public void setInitialPriority() {
    }

    public boolean shouldRun() {
        return true;
    }

    public AnimationElt getNextAnimationElt() {
        return null;
    }

    public int getActionPriority() {
        return this.priority;
    }

    public int getSoundOffset() {
        return this.soundOffset;
    }

    public boolean dontStart() {
        return false;
    }

    public boolean shouldRequestIdleAnimation() {
        return this.requestIdleAnimation;
    }
}
