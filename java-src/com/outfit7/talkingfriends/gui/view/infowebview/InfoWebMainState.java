package com.outfit7.talkingfriends.gui.view.infowebview;

import android.util.Pair;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.outfit7.util.Util;

/* JADX INFO: loaded from: classes.dex */
public class InfoWebMainState extends UiState {
    private InfoWebViewHelper infoWebViewHelper;

    public InfoWebMainState(InfoWebViewHelper infoWebViewHelper) {
        this.infoWebViewHelper = infoWebViewHelper;
    }

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onAction(UiAction action, Object actionObject, UiState callerState) {
        boolean openLinksInExternalBrowser = true;
        boolean disableHardwareAcceleration = true;
        switch ((InfoWebActions) action) {
            case START:
                break;
            case BUTTON_URL_SHOP:
                if (action == InfoWebActions.BUTTON_URL_SHOP) {
                    TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("screen-enter", "screen-toys", new String[0]);
                    break;
                }
            case BUTTON_URL_WEBSITE:
                if (!Util.isOnline(this.infoWebViewHelper.getMainProxy())) {
                    this.infoWebViewHelper.getMainProxy().checkAndOpenDialog(-9);
                    break;
                } else {
                    if (((Pair) actionObject).second != null) {
                        if (action == InfoWebActions.BUTTON_URL_WEBSITE) {
                            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("screen-enter", "screen-mywebsite", new String[0]);
                        }
                        openLinksInExternalBrowser = false;
                        disableHardwareAcceleration = false;
                    }
                    break;
                }
            case BUTTON_HOW_TO_PLAY:
                if (action == InfoWebActions.BUTTON_HOW_TO_PLAY) {
                    TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("screen-enter", "screen-how-to", new String[0]);
                    break;
                }
            case LINK_COPYRIGHT:
            case LINK_EULA:
            case LINK_PRIVACY:
                this.infoWebViewHelper.getInfoWebView().switchToWebView(true, openLinksInExternalBrowser, disableHardwareAcceleration);
                this.infoWebViewHelper.getUiStateManager().fireAction(this.infoWebViewHelper.getWebState(), action, actionObject);
                break;
            case BUTTON_MORE_SETTINGS:
                this.infoWebViewHelper.getMainProxy().launchSettingsActivity();
                this.infoWebViewHelper.setCanShowInterstitialAfterClose(false);
                this.infoWebViewHelper.getUiStateManager().fireAction(InfoWebActions.CLOSE);
                break;
            case BUTTON_ACHIEVEMENTS:
                this.infoWebViewHelper.getMainProxy().openAchievements();
                break;
            case BUTTON_NO_ADS:
                this.infoWebViewHelper.setCanShowInterstitialAfterClose(false);
                this.infoWebViewHelper.getButtonNoAdsCallback().run();
            case BACK:
            case CLOSE:
                this.infoWebViewHelper.close();
                break;
            default:
                throwOnUnknownAction(action, callerState);
                break;
        }
    }
}
