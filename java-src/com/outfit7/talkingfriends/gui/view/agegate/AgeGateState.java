package com.outfit7.talkingfriends.gui.view.agegate;

import android.content.Context;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.tracker.EventTrackerCommonEvents;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;

/* JADX INFO: loaded from: classes3.dex */
public class AgeGateState extends UiState {
    private static AgeGateCallback ageGateCallback;
    private Context context;
    private AgeGateDialog dialog;

    /* JADX INFO: loaded from: classes.dex */
    public interface AgeGateCallback {
        void ageGateStateAction(int i);
    }

    public static synchronized void setAgeGateCallback(AgeGateCallback ageGateCallback2) {
        ageGateCallback = ageGateCallback2;
    }

    public AgeGateState(AgeGateDialog dialog) {
        this.dialog = dialog;
    }

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onAction(UiAction action, Object actionObject, UiState callerState) {
        synchronized (AgeGateState.class) {
            Preconditions.checkNotNull(ageGateCallback, "ageGateCallback cannot not be null.");
        }
        switch ((AgeGateAction) action) {
            case START:
                TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerCommonEvents.eventSharingQuestion, new String[0]);
                return;
            case BUTTON_OK:
                Logger.debug("==AgeGate== BUTTON_OK age: " + actionObject);
                MainProxy main = (MainProxy) this.dialog.getOwnerActivity();
                Preconditions.checkNotNull(main, "main / activity cannot not be null.");
                AgeGateInfo ageGateInfo = main.getGridManager().getAgeGateInfo();
                ageGateInfo.setUserBirthYear(main, main.getEventTracker().getBQTracker(), ((Integer) actionObject).intValue());
                if (this.dialog.getOnResultListener() != null) {
                    this.dialog.getOnResultListener().onResultListener(ageGateInfo.getAgeGateState(), this.dialog);
                }
                synchronized (AgeGateState.class) {
                    if (ageGateInfo.getAgeGateState() == com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_PASSED) {
                        Logger.debug("==AgeGate== BUTTON_OK: AGE_GATE_PASSED " + actionObject);
                        ageGateCallback.ageGateStateAction(com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_PASSED.getValue());
                    } else if (ageGateInfo.getAgeGateState() == com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_FAILED) {
                        Logger.debug("==AgeGate== BUTTON_OK: AGE_GATE_FAILED " + actionObject);
                        ageGateCallback.ageGateStateAction(com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_FAILED.getValue());
                    }
                    break;
                }
                if (ageGateInfo.getAgeGateState() == com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_PASSED || ageGateInfo.getAgeGateState() == com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_FAILED) {
                    EventBus.getInstance().fireEvent(CommonEvents.AGE_GATE_RESULT, Boolean.valueOf(ageGateInfo.getAgeGateState() == com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_PASSED));
                    return;
                }
                return;
            case BACK:
            case CLOSE:
                this.dialog.dismiss();
                synchronized (AgeGateState.class) {
                    ageGateCallback.ageGateStateAction(com.outfit7.funnetworks.agegate.AgeGateState.AGE_GATE_CANCELLED.getValue());
                    break;
                }
                return;
            case BUTTON_GALLERY:
            case BUTTON_RINGTONE:
                if (this.dialog.getOnSharingButtonPressedListener() != null) {
                    this.dialog.getOnSharingButtonPressedListener().onSharingButtonPressedListener((AgeGateAction) action, this.dialog);
                    return;
                }
                break;
        }
        throwOnUnknownAction(action, callerState);
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }
}
