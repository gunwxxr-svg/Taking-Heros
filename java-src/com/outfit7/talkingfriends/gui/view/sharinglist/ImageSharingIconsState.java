package com.outfit7.talkingfriends.gui.view.sharinglist;

import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateAction;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;

/* JADX INFO: loaded from: classes5.dex */
public class ImageSharingIconsState extends UiState implements EventListener {
    private boolean buttonsEnabled = true;
    private ImageSharingListViewHelper imageSharingListViewHelper;

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onAction(UiAction action, Object actionObject, UiState callerState) {
        Logger.verbose("action = " + action + ", actionObject = " + actionObject + ", callerState = " + callerState);
        if (action instanceof AgeGateAction) {
            this.imageSharingListViewHelper.handleAgeScreeningActions(action, actionObject);
        }
        switch ((ImageSharingAction) action) {
            case START:
                Preconditions.checkState(callerState == this || callerState == null, "Unknown caller state: %s, action: %s", callerState, action);
                this.buttonsEnabled = true;
                break;
            case BACK:
                Preconditions.checkState(callerState == this, "Unknown caller state: %s, action: %s", callerState, action);
                if (!this.imageSharingListViewHelper.hideStatusView()) {
                    this.imageSharingListViewHelper.getStateManager().fireAction(ImageSharingAction.CLOSE);
                }
                break;
            case CLOSE:
                Preconditions.checkState(callerState == this || (callerState instanceof ImageSharingState), "Unknown caller state: %s, action: %s", callerState, action);
                this.imageSharingListViewHelper.hide();
                if (actionObject == null) {
                    this.imageSharingListViewHelper.getMain().checkAndOpenDialog(-26);
                }
                this.buttonsEnabled = true;
                break;
            default:
                Preconditions.checkState(callerState == this, "Unknown caller state: %s, action: %s", callerState, action);
                if (!this.imageSharingListViewHelper.checkForAgeCheck(action, actionObject)) {
                    switch ((ImageSharingAction) action) {
                        case BUTTON_HARDCODED_GALLERY:
                            break;
                        default:
                            AgeGateState ageGateState = this.imageSharingListViewHelper.getMain().getGridManager().getAgeGateInfo().getAgeGateState();
                            switch (ageGateState) {
                                case AGE_GATE_NEVER_USED:
                                    this.imageSharingListViewHelper.showAgeScreeningDialog();
                                    break;
                            }
                            break;
                    }
                    switch ((ImageSharingAction) action) {
                        case BUTTON_HARDCODED_GALLERY:
                        case BUTTON_DEFAULT:
                        case BUTTON_HARDCODED_MMS:
                            if (this.buttonsEnabled && !onPreButtonPress(action, actionObject)) {
                                Preconditions.checkArgument(!this.imageSharingListViewHelper.isShown(), "Image Sharing View already shown!");
                                if (this.imageSharingListViewHelper.canShow()) {
                                    this.imageSharingListViewHelper.show();
                                    this.buttonsEnabled = false;
                                }
                                break;
                            }
                            break;
                        default:
                            throwOnUnknownAction(action, callerState);
                            break;
                    }
                    switch ((ImageSharingAction) action) {
                        case BUTTON_HARDCODED_GALLERY:
                            this.imageSharingListViewHelper.saveImageToGallery(true);
                            break;
                        case BUTTON_DEFAULT:
                            this.imageSharingListViewHelper.onButtonRelease((SharingAppItem) actionObject);
                            break;
                        case BUTTON_HARDCODED_MMS:
                            this.imageSharingListViewHelper.sendViaMMS();
                            break;
                        default:
                            throwOnUnknownAction(action, callerState);
                            break;
                    }
                    onPostButtonPress(action, actionObject);
                }
                break;
        }
    }

    private boolean onPreButtonPress(UiAction action, Object actionObject) {
        if (this.imageSharingListViewHelper.getOnPreButtonClicked() != null) {
            return this.imageSharingListViewHelper.getOnPreButtonClicked().onPreButtonClicked(action, actionObject);
        }
        return false;
    }

    private void onPostButtonPress(UiAction action, Object actionObject) {
        if (this.imageSharingListViewHelper.getOnPostButtonClicked() != null) {
            this.imageSharingListViewHelper.getOnPostButtonClicked().onPostButtonClicked(action, actionObject);
        }
    }

    public ImageSharingListViewHelper getImageSharingListViewHelper() {
        return this.imageSharingListViewHelper;
    }

    public void setImageSharingListViewHelper(ImageSharingListViewHelper imageSharingListViewHelper) {
        this.imageSharingListViewHelper = imageSharingListViewHelper;
    }

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onEnter(UiState previousState) {
        super.onEnter(previousState);
        this.imageSharingListViewHelper.getMain().getEventBus().addListener(-9, this);
    }

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onExit(UiState newState) {
        super.onExit(newState);
        this.imageSharingListViewHelper.getMain().getEventBus().removeListener(-9, this);
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        if (eventId == -9) {
            this.imageSharingListViewHelper.getMain().checkAndOpenDialog(-26);
        }
    }
}
