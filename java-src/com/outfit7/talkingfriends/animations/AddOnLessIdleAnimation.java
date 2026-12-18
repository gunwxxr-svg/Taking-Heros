package com.outfit7.talkingfriends.animations;

import com.outfit7.gamelogic.State;
import com.outfit7.gamelogic.StateManager;

/* JADX INFO: loaded from: classes2.dex */
public class AddOnLessIdleAnimation extends IdleAnimation {
    public AddOnLessIdleAnimation(StateManager stateManager, State validState, String animation, int image) {
        super(stateManager, validState, animation, image);
    }

    @Override // com.outfit7.engine.animation.AnimatingThread
    protected void setupAddOns() {
    }
}
