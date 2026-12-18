package com.outfit7.gamelogic;

import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.talkingfriends.animations.ListenAnimationFactory;
import com.outfit7.talkingfriends.animations.SpeechAnimation;
import com.outfit7.talkingfriends.animations.TalkAnimationFactory;

/* JADX INFO: loaded from: classes.dex */
public abstract class GUIState extends State {
    protected GUIState parentState;
    protected GUIState previousState;

    public abstract GUIState onAction(int i, Object obj);

    public GUIState(GUIState parentState) {
        this.parentState = parentState;
    }

    @Override // com.outfit7.gamelogic.State
    @Deprecated
    public void onEnter(Integer action, State previousState) {
        onEnter(action, (GUIState) previousState, null);
    }

    public void onEnter(Integer action, GUIState previousState, Object actionObject) {
        this.previousState = previousState;
    }

    @Override // com.outfit7.gamelogic.State
    @Deprecated
    public void onExit(Integer action, State newState) {
        onExit(action, (GUIState) newState, null);
    }

    public void onExit(Integer action, GUIState newState, Object actionObject) {
    }

    @Override // com.outfit7.gamelogic.State
    public GUIState onAction(int action) {
        return onAction(action, null);
    }

    @Override // com.outfit7.gamelogic.State
    public AnimatingThread newIdleAnimation() {
        return null;
    }

    @Override // com.outfit7.gamelogic.State
    public boolean shouldListen() {
        return false;
    }

    @Override // com.outfit7.gamelogic.State
    public ListenAnimationFactory getListenAnimationFactory() {
        return null;
    }

    @Override // com.outfit7.gamelogic.State
    public TalkAnimationFactory getTalkAnimationFactory() {
        return null;
    }

    @Override // com.outfit7.gamelogic.State
    public SpeechAnimation getSpeechAnimation() {
        return null;
    }

    public void throwIllegalStateExceptionUnknowAction(Integer action) throws IllegalStateException {
        throw new IllegalStateException(getClass().getSimpleName() + ": unknown action = " + action + ", previousState = " + (this.previousState != null ? this.previousState.getClass().getSimpleName() : null));
    }
}
