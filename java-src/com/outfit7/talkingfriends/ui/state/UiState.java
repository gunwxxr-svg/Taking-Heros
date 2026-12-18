package com.outfit7.talkingfriends.ui.state;

/* JADX INFO: loaded from: classes3.dex */
public abstract class UiState {
    private boolean entered = false;
    protected UiState newState;
    protected UiState previousState;

    public abstract void onAction(UiAction uiAction, Object obj, UiState uiState);

    public void onEnter(UiState previousState) {
        this.previousState = previousState;
        this.entered = true;
    }

    public void onExit(UiState newState) {
        this.newState = newState;
        this.entered = false;
    }

    public boolean isEntered() {
        return this.entered;
    }

    protected void throwOnUnknownAction(UiAction action, UiState callerState) throws IllegalStateException {
        if (action != null) {
            throw new IllegalStateException("Unknown action = " + action.getClass().getSimpleName() + "" + action + ", state = " + this + ", callerState = " + callerState + ", previous state = " + this.previousState);
        }
        throw new IllegalStateException("Unknown action = " + action + ", state = " + this + ", callerState = " + callerState + ", previous state = " + this.previousState);
    }

    protected void throwOnUnknownAction(UiAction action, UiState callerState, UiStateManager stateManager) throws IllegalStateException {
        throw new IllegalStateException("Unknown action = " + action + ", state = " + this + ", callerState = " + callerState + ", previous state = " + this.previousState + ", last actions fired: " + stateManager.getLastActions());
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public UiState getPreviousState() {
        return this.previousState;
    }
}
