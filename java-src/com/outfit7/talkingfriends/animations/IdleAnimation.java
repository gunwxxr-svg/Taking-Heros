package com.outfit7.talkingfriends.animations;

import com.outfit7.engine.animation.SimpleAnimation;
import com.outfit7.gamelogic.State;
import com.outfit7.gamelogic.StateManager;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class IdleAnimation extends SimpleAnimation {
    private final String animation;
    private final int image;
    private Random random;
    private final StateManager stateManager;
    private final State validState;
    private int waitFrames = 15;
    private int waitFrameN = 0;

    public IdleAnimation(StateManager stateManager, State validState, String animation, int image) {
        this.stateManager = stateManager;
        this.validState = validState;
        this.animation = animation;
        this.image = image;
        this.killListener = false;
        setActionPriority(10);
        this.random = new Random();
        this.waitFrames += this.random.nextInt(16);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onEntry() {
        super.onEntry();
        loadImageDir(this.animation);
        addImage(this.image);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onCycle(int cycle) {
        super.onCycle(cycle);
        this.waitFrameN++;
        if (this.waitFrameN < this.waitFrames) {
            jumpToFrame(0);
        }
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    public void onFinished() {
        super.onFinished();
        postOnUi(new Runnable() { // from class: com.outfit7.talkingfriends.animations.IdleAnimation.1
            @Override // java.lang.Runnable
            public void run() {
                if (IdleAnimation.this.stateManager.getCurrentState() == IdleAnimation.this.validState) {
                    IdleAnimation.this.stateManager.fireAction(-3);
                }
            }
        });
    }

    public int getWaitFrames() {
        return this.waitFrames;
    }

    public void setWaitFrames(int waitFrames) {
        this.waitFrames = waitFrames;
    }
}
