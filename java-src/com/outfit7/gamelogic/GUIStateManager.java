package com.outfit7.gamelogic;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes.dex */
public class GUIStateManager extends StateManager {
    private boolean firingAction = false;

    @Override // com.outfit7.gamelogic.StateManager
    public void fireAction(int action) {
        fireAction(action, null);
    }

    public void fireAction(int action, Object actionObject) {
        Util.ensureUiThread();
        Logger.verbose("Action " + action + " fired - blocked = " + isBlocked());
        if (!isBlocked()) {
            if (this.firingAction) {
                throw new IllegalStateException("Firing a NEW action " + action + " in state '" + getCurrentState() + "' while the old action firing hasn't finished yet.");
            }
            this.firingAction = true;
            GUIState newState = getCurrentState().onAction(action, actionObject);
            Preconditions.checkNotNull(newState);
            if (newState != getCurrentState()) {
                changeState(Integer.valueOf(action), newState, actionObject);
            }
            this.firingAction = false;
        }
    }

    public void changeState(Integer action, GUIState newState, Object actionObject) {
        Util.ensureUiThread();
        Logger.verbose("Changing state from " + this.currentState + " to " + newState + ", action = " + action + ", actionObject = " + actionObject);
        if (this.currentState != null) {
            getCurrentState().onExit(action, newState, actionObject);
        }
        GUIState previousState = (GUIState) this.currentState;
        this.currentState = newState;
        newState.onEnter(action, previousState, actionObject);
    }

    @Override // com.outfit7.gamelogic.StateManager
    @Deprecated
    public void changeState(Integer action, State newState) {
        changeState(action, (GUIState) newState, null);
    }

    @Override // com.outfit7.gamelogic.StateManager
    @Deprecated
    public void changeState(State newState) {
        changeState(null, (GUIState) newState, null);
    }

    @Override // com.outfit7.gamelogic.StateManager
    public GUIState getCurrentState() {
        return (GUIState) this.currentState;
    }
}
