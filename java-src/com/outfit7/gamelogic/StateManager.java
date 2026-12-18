package com.outfit7.gamelogic;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public class StateManager {
    private static final String TAG = StateManager.class.getName();
    private static StateManager instance;
    private boolean blocked = false;
    protected State currentState;

    public static StateManager getInstance() {
        if (instance == null) {
            instance = new StateManager();
        }
        return instance;
    }

    public void start() {
        start(-1);
    }

    public void start(int action) {
        this.currentState.onEnter(Integer.valueOf(action), null);
        fireAction(action);
    }

    public void stop() {
        Util.ensureUiThread();
        if (this.currentState != null && this.currentState.isEntered()) {
            this.currentState.onExit(null, null);
        }
    }

    public void fireAction(int action) {
        Util.ensureUiThread();
        Logger.verbose(TAG, "Action %s fired - blocked=%s", Integer.valueOf(action), Boolean.valueOf(this.blocked));
        if (!this.blocked) {
            State newState = this.currentState.onAction(action);
            Preconditions.checkNotNull(newState);
            if (newState != this.currentState) {
                changeState(Integer.valueOf(action), newState);
            }
        }
    }

    public void cancelAction(int action) {
        Util.ensureUiThread();
        this.currentState.cancelAction(action);
    }

    public void changeState(State newState) {
        changeState(null, newState);
    }

    public void changeState(Integer action, State newState) {
        Util.ensureUiThread();
        Logger.verbose(TAG, "Changing state from %s to %s, action = %s", this.currentState, newState, action);
        if (this.currentState != null) {
            this.currentState.onExit(action, newState);
        }
        State previousState = this.currentState;
        this.currentState = newState;
        newState.onEnter(action, previousState);
    }

    public void block() {
        Util.ensureUiThread();
        Logger.verbose(TAG, "Blocked");
        this.blocked = true;
    }

    public void unblock() {
        Util.ensureUiThread();
        Logger.verbose(TAG, "Unblocked");
        this.blocked = false;
    }

    public void setCurrentState(State state) {
        this.currentState = state;
    }

    public State getCurrentState() {
        return this.currentState;
    }

    public boolean isBlocked() {
        return this.blocked;
    }

    public boolean shouldAcquireMicrophone() {
        if (this.currentState == null) {
            return true;
        }
        return this.currentState.shouldAcquireMicrophone();
    }
}
