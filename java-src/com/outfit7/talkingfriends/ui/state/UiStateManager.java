package com.outfit7.talkingfriends.ui.state;

import com.ironsource.sdk.constants.Constants;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class UiStateManager {
    private static final String TAG = UiStateManager.class.getSimpleName();
    private UiState currentState;
    private boolean stateChanging = false;
    private List<UiAction> lastActions = new FIFOLimitedQueue(10);

    public void fireAction(UiAction action) {
        fireAction(this.currentState, action, null);
    }

    public void fireAction(UiAction action, Object actionObject) {
        fireAction(this.currentState, action, actionObject);
    }

    public void fireAction(UiState newState, UiAction action) {
        fireAction(newState, action, null);
    }

    public void fireAction(UiState newState, UiAction action, Object actionObject) {
        Util.ensureUiThread();
        this.lastActions.add(action);
        if (this.currentState != null) {
            Preconditions.checkState(!this.stateChanging, "Firing action %s while state [%s] is changing", action, this.currentState.getClass().getSimpleName());
        } else {
            Preconditions.checkState(!this.stateChanging, "Firing action %s while state is changing", action);
        }
        this.stateChanging = true;
        UiState previousState = this.currentState;
        if (newState != this.currentState) {
            if (Logger.isDebugEnabled()) {
                if (action != null) {
                    Logger.debug(TAG, "Changing state from %s to %s, action = %s%s", this.currentState, newState, action.getClass().getSimpleName(), action);
                } else {
                    Logger.debug(TAG, "Changing state from %s to %s, action = %s", this.currentState, newState, action);
                }
            }
            if (this.currentState != null) {
                this.currentState.onExit(newState);
            }
            this.currentState = newState;
            if (this.currentState != null) {
                this.currentState.onEnter(previousState);
            }
        }
        this.stateChanging = false;
        if (this.currentState == null) {
            Logger.debug(TAG, "Current state is NULL; consuming action %s", (Object) action);
            return;
        }
        if (Logger.isDebugEnabled()) {
            if (action != null) {
                Logger.debug(TAG, "Firing action %s%s in state: %s", action.getClass().getSimpleName(), action, this.currentState.getClass().getSimpleName());
            } else {
                Logger.debug(TAG, "Firing action %s in state: %s", action, this.currentState.getClass().getSimpleName());
            }
        }
        this.currentState.onAction(action, actionObject, previousState);
    }

    public UiState getCurrentState() {
        return this.currentState;
    }

    public String getLastActions() {
        StringBuilder sb = new StringBuilder();
        sb.append(Constants.RequestParameters.LEFT_BRACKETS);
        for (UiAction a : this.lastActions) {
            sb.append(a + ", ");
        }
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return sb.toString();
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class FIFOLimitedQueue<E> extends LinkedList<E> {
        private int limit;

        public FIFOLimitedQueue(int limit) {
            this.limit = limit;
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque, java.util.Queue
        public boolean add(E o) {
            while (size() + 1 > this.limit) {
                removeFirst();
            }
            return super.add(o);
        }
    }
}
