package com.outfit7.talkingfriends.gui.view.infowebview;

import android.content.Intent;
import android.net.Uri;
import android.util.Pair;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class InfoWebWebState extends UiState implements EventListener {
    private static final String TAG = InfoWebWebState.class.getSimpleName();
    private EventBus eventBus;
    private InfoWebActions infoScreenComponentToReport = null;
    private InfoWebViewHelper infoWebViewHelper;

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public static void safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(MainProxy p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/MainProxy;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public InfoWebWebState(InfoWebViewHelper infoWebViewHelper, EventBus eventBus) {
        this.infoWebViewHelper = infoWebViewHelper;
        this.eventBus = eventBus;
    }

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onAction(UiAction action, Object actionObject, UiState callerState) {
        switch ((InfoWebActions) action) {
            case BUTTON_MORE_SETTINGS:
                this.infoWebViewHelper.getMainProxy().launchSettingsActivity();
                this.infoWebViewHelper.setCanShowInterstitialAfterClose(false);
                this.infoWebViewHelper.getUiStateManager().fireAction(InfoWebActions.CLOSE);
                return;
            case BUTTON_HOW_TO_PLAY:
            case LINK_COPYRIGHT:
            case LINK_EULA:
            case LINK_PRIVACY:
                this.infoWebViewHelper.getInfoWebView().showLoadingProgressBar(false);
                break;
            case BUTTON_URL_SHOP:
            case BUTTON_URL_WEBSITE:
                break;
            case BACK:
            case CLOSE:
                if (this.infoScreenComponentToReport != null) {
                    if (this.infoScreenComponentToReport == InfoWebActions.BUTTON_HOW_TO_PLAY) {
                        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("screen-exit", "screen-how-to", new String[0]);
                    } else if (this.infoScreenComponentToReport == InfoWebActions.BUTTON_URL_SHOP) {
                        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("screen-exit", "screen-toys", new String[0]);
                    } else if (this.infoScreenComponentToReport == InfoWebActions.BUTTON_URL_WEBSITE) {
                        TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent("screen-exit", "screen-mywebsite", new String[0]);
                    }
                    this.infoScreenComponentToReport = null;
                }
                this.eventBus.removeListener(-7, this);
                this.infoWebViewHelper.close();
                return;
            default:
                throwOnUnknownAction(action, callerState);
                return;
        }
        Pair<String, String> pair = (Pair) actionObject;
        if (action == InfoWebActions.BUTTON_URL_WEBSITE) {
            this.infoScreenComponentToReport = InfoWebActions.BUTTON_URL_WEBSITE;
        } else if (action == InfoWebActions.BUTTON_HOW_TO_PLAY) {
            this.infoScreenComponentToReport = InfoWebActions.BUTTON_HOW_TO_PLAY;
        } else if (action == InfoWebActions.BUTTON_URL_SHOP) {
            this.infoScreenComponentToReport = InfoWebActions.BUTTON_URL_SHOP;
        }
        if (checkAndOpenLinkInExternalBrowser((String) pair.second)) {
            this.infoWebViewHelper.getUiStateManager().fireAction(InfoWebActions.CLOSE);
        } else {
            this.eventBus.addListener(-7, this);
            this.infoWebViewHelper.getInfoWebView().loadUrlWithTitle((String) pair.first, (String) pair.second);
        }
    }

    private boolean checkAndOpenLinkInExternalBrowser(String url) {
        if (url.contains(InfoWebViewHelper.WEB_PARAM_O7_BROWSER_TRUE)) {
            Intent intent = new Intent("android.intent.action.VIEW");
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(url));
            try {
                safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(this.infoWebViewHelper.getMainProxy(), intent);
                return true;
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error(TAG, url, (Throwable) e);
            }
        }
        return false;
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        switch (eventId) {
            case -7:
                this.infoWebViewHelper.getUiStateManager().fireAction(InfoWebActions.CLOSE);
                break;
        }
    }
}
