package com.outfit7.talkingfriends.gui.view.infowebview;

import android.content.SharedPreferences;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.outfit7.funnetworks.game.GameCenter;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.outfit7.talkingfriends.ui.state.UiStateManager;

/* JADX INFO: loaded from: classes2.dex */
public class InfoWebViewHelper extends AbstractSoftViewHelper {
    public static final int SOFT_VIEW_ID = -1;
    public static final String WEB_PARAM_O7_BROWSER_TRUE = "o7browser=true";
    private Runnable buttonNoAdsCallback;
    private GameCenter gameCenter;
    private InfoWebView infoWebView;
    private MainProxy mainProxy;
    private boolean showAchievements;
    private ViewGroup softViewPlaceholder;
    private String urlShop;
    private String urlWebsite;
    private InfoWebWebState webState;
    private boolean canShowInterstitialAfterClose = true;
    private UiStateManager uiStateManager = new UiStateManager();
    private InfoWebMainState mainState = new InfoWebMainState(this);

    public InfoWebViewHelper(MainProxy mainProxy) {
        this.mainProxy = mainProxy;
        this.softViewPlaceholder = mainProxy.getSoftViewPlaceholder();
        this.webState = new InfoWebWebState(this, mainProxy.getEventBus());
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        this.canShowInterstitialAfterClose = true;
        this.uiStateManager.fireAction(this.mainState, InfoWebActions.START);
        this.infoWebView = (InfoWebView) View.inflate(this.mainProxy, R.layout.info_web, null);
        this.infoWebView.init(this.uiStateManager, this.mainProxy.getPreferencesName(), !this.mainProxy.isXLargeLayout());
        ViewGroup viewGroup = this.softViewPlaceholder;
        InfoWebView infoWebView = this.infoWebView;
        if (infoWebView != null) {
            viewGroup.addView(infoWebView);
        }
        this.softViewPlaceholder.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.infowebview.InfoWebViewHelper.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
        if (this.urlShop != null) {
            this.infoWebView.getMainView().setUrlShop(this.urlShop);
        }
        if (this.urlWebsite != null) {
            this.infoWebView.getMainView().setUrlWebsite(this.urlWebsite);
        }
        TalkingFriendsApplication.getSurface().setVisibility(8);
        if (this.gameCenter != null) {
            this.infoWebView.getMainView().updateButtonAchievements(this.gameCenter.isConnected());
        }
        if (this.buttonNoAdsCallback != null) {
            this.infoWebView.getMainView().showNoAdsButton(this.mainProxy.isFullVersion(true) ? false : true);
        }
        hideOtherButtonsIfAchievementsAreShow();
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        this.uiStateManager.fireAction((UiState) null, (UiAction) null);
        this.softViewPlaceholder.removeView(this.infoWebView);
        this.infoWebView.destroyView();
        this.infoWebView = null;
        TalkingFriendsApplication.getSurface().setVisibility(0);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
        this.uiStateManager.fireAction(InfoWebActions.CLOSE);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        this.uiStateManager.fireAction(InfoWebActions.BACK);
        return true;
    }

    public void close() {
        this.mainProxy.checkAndCloseSoftView(-1);
    }

    public void onGridUpdate() {
        SharedPreferences preferences = this.mainProxy.getSharedPreferences("prefs", 0);
        if (preferences.contains(GridManager.JSON_INFO_SHOP_URL)) {
            this.urlShop = preferences.getString(GridManager.JSON_INFO_SHOP_URL, null);
        }
        if (preferences.contains(GridManager.JSON_INFO_WEBSITE_URL)) {
            this.urlWebsite = preferences.getString(GridManager.JSON_INFO_WEBSITE_URL, null);
        }
        if (this.infoWebView != null && this.infoWebView.getMainView() != null) {
            this.infoWebView.getMainView().setUrlShop(this.urlShop);
            this.infoWebView.getMainView().setUrlWebsite(this.urlWebsite);
            hideOtherButtonsIfAchievementsAreShow();
        }
    }

    private void hideOtherButtonsIfAchievementsAreShow() {
        if (this.infoWebView != null && this.infoWebView.getMainView() != null) {
            if (isShowAchievements()) {
                this.infoWebView.getMainView().showButtonAchievements(true);
                if (this.urlShop != null) {
                    this.infoWebView.getMainView().setUrlWebsite(null);
                    return;
                }
                return;
            }
            this.infoWebView.getMainView().showButtonAchievements(false);
        }
    }

    public void updateButtonAchievements(boolean signedIn) {
        if (this.infoWebView != null && this.infoWebView.getMainView() != null) {
            this.infoWebView.getMainView().updateButtonAchievements(signedIn);
        }
    }

    public InfoWebView getInfoWebView() {
        return this.infoWebView;
    }

    public UiStateManager getUiStateManager() {
        return this.uiStateManager;
    }

    public InfoWebWebState getWebState() {
        return this.webState;
    }

    public MainProxy getMainProxy() {
        return this.mainProxy;
    }

    public boolean isShowAchievements() {
        Logger.debug("==AgeGate== isShowAchievements getAgeGatePassed: " + this.mainProxy.getGridManager().getAgeGateInfo().getAgeGatePassed());
        return this.showAchievements && this.mainProxy.getGridManager().getAgeGateInfo().getAgeGatePassed();
    }

    public void setShowAchievements(boolean showAchievements) {
        this.showAchievements = showAchievements;
    }

    public GameCenter getGameCenter() {
        return this.gameCenter;
    }

    public void setGameCenter(GameCenter gameCenter) {
        this.gameCenter = gameCenter;
    }

    public Runnable getButtonNoAdsCallback() {
        return this.buttonNoAdsCallback;
    }

    public void setButtonNoAdsCallback(Runnable buttonNoAdsCallback) {
        this.buttonNoAdsCallback = buttonNoAdsCallback;
    }

    public boolean isCanShowInterstitialAfterClose() {
        return this.canShowInterstitialAfterClose;
    }

    protected void setCanShowInterstitialAfterClose(boolean canShowInterstitialAfterClose) {
        this.canShowInterstitialAfterClose = canShowInterstitialAfterClose;
    }
}
