package com.outfit7.talkingfriends;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.outfit7.engine.Engine;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.consent.ConsentFromSceneType;
import com.outfit7.funnetworks.push.PushNotifications;
import com.outfit7.funnetworks.ui.SoftViewHelper;
import com.outfit7.funnetworks.ui.YesNoDialogCallback;
import com.outfit7.funnetworks.ui.dialog.RateThisAppDialog;
import com.outfit7.funnetworks.ui.dialog.RateThisAppNowDialog;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.gui.dialog.CommonDialogs;
import com.outfit7.talkingfriends.gui.dialog.CommonOkDialogFactory;
import com.outfit7.talkingfriends.gui.dialog.LessIntrusivePromoDialogHelper;
import com.outfit7.talkingfriends.gui.dialog.NoInternetConnectionDialogManager;
import com.outfit7.talkingfriends.gui.dialog.OkDialogCallback;
import com.outfit7.talkingfriends.gui.dialog.PushYesNoDialogCallback;
import com.outfit7.talkingfriends.gui.dialog.SimpleOkDialogCallback;
import com.outfit7.talkingfriends.gui.dialog.SimpleYesNoDialogCallback;
import com.outfit7.talkingfriends.gui.dialog.SubscribeToNewsletterAndLookAtPromoVideoDialogManager;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog;
import com.outfit7.talkingfriends.gui.view.consent.ConsentInitialDialog;
import com.outfit7.talkingfriends.settings.BaseSettings;
import com.outfit7.util.Util;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class CommonDialogManager {
    protected MainProxy main;
    private LessIntrusivePromoDialogHelper promoDialogHelper;
    protected PushNotifications pushNotifications;
    private SoftViewHelper shownNewsSoftView;
    protected SubscribeToNewsletterAndLookAtPromoVideoDialogManager subscribeToNewsletterAndLookAtPromoVideoDialogManager;
    protected boolean intrusive = true;
    protected boolean softPause = true;
    protected boolean softResume = false;
    private Map<Integer, Dialog> shownDialogs = new HashMap();
    private String inAppBillingIdUpgrade = null;

    public CommonDialogManager(MainProxy mainProxy) {
        this.main = mainProxy;
        this.subscribeToNewsletterAndLookAtPromoVideoDialogManager = new SubscribeToNewsletterAndLookAtPromoVideoDialogManager(this.main);
        this.promoDialogHelper = new LessIntrusivePromoDialogHelper(this.main);
    }

    public Dialog checkAndOpenDialog(int id) {
        return checkAndOpenDialog(id, null);
    }

    public Dialog checkAndOpenDialog(int id, Dialog dialog) {
        boolean canContinue = checkAndOpenDialogBeforeSwitch(id, dialog);
        if (!canContinue) {
            return null;
        }
        switch (id) {
            case CommonDialogs.BILLING_ERROR /* -230 */:
                OkDialogCallback billingErrorCallback = new SimpleOkDialogCallback(this.main, id);
                dialog = CommonOkDialogFactory.create(this.main, R.string.billing_error_title1, R.string.billing_error_msg2, billingErrorCallback);
                this.intrusive = false;
                this.softPause = false;
                break;
            case CommonDialogs.CONSENT_TOOL /* -32 */:
                ConsentInitialDialog consentInitialDialog = new ConsentInitialDialog(this.main);
                consentInitialDialog.setMode(ConsentFromSceneType.MAIN);
                consentInitialDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.outfit7.talkingfriends.CommonDialogManager.4
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialog2) {
                        CommonDialogManager.this.onDialogCanceled(-32);
                    }
                });
                dialog = consentInitialDialog;
                this.intrusive = false;
                this.softPause = true;
                break;
            case CommonDialogs.MUSIC_DOWNLOAD_UNAVAILABLE /* -31 */:
                OkDialogCallback musicCallback = new SimpleOkDialogCallback(this.main, id);
                dialog = CommonOkDialogFactory.create(this.main, -1, R.string.music_download_error, musicCallback);
                this.intrusive = false;
                this.softPause = false;
                break;
            case CommonDialogs.NO_INTERNET_CONNECTION_SHARING_SCREEN /* -30 */:
            case -9:
                if (!Util.isOnline(this.main)) {
                    OkDialogCallback noNetViewCallback = new SimpleOkDialogCallback(this.main, id);
                    dialog = NoInternetConnectionDialogManager.create(this.main, noNetViewCallback);
                    this.intrusive = false;
                    this.softPause = false;
                }
                break;
            case CommonDialogs.RATE_THIS_APP_NOW /* -29 */:
                if (this.pushNotifications.isFourthAppStart()) {
                    RateThisAppNowDialog rateThisAppNowDialog = new RateThisAppNowDialog(this.main, TalkingFriendsApplication.getSettings().getRateThisAppString(this.main));
                    rateThisAppNowDialog.addOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.outfit7.talkingfriends.CommonDialogManager.6
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialog2) {
                            CommonDialogManager.this.onDialogCanceled(-29);
                        }
                    });
                    dialog = rateThisAppNowDialog;
                    this.intrusive = false;
                    this.softPause = false;
                }
                break;
            case CommonDialogs.AGE_GATE /* -28 */:
                Logger.debug("==AgeGate== CommonDialogs.AGE_GATE");
                if (AgeGateInfo.getAgeGateState(this.main) == AgeGateState.AGE_GATE_PASSED || AgeGateInfo.getAgeGateState(this.main) == AgeGateState.AGE_GATE_FAILED || AgeGateInfo.getAgeGateState(this.main) == AgeGateState.AGE_GATE_GRID_LIMIT_PENDING) {
                    Logger.debug("==AgeGate== CommonDialogs.AGE_GATE don't ask");
                } else {
                    AgeGateDialog ageGateDialog = new AgeGateDialog(this.main);
                    ageGateDialog.setOnResultListener(new AgeGateDialog.OnResultListener() { // from class: com.outfit7.talkingfriends.CommonDialogManager.1
                        @Override // com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog.OnResultListener
                        public void onResultListener(AgeGateState ageGateState, AgeGateDialog dialog2) {
                            dialog2.dismiss();
                        }
                    });
                    ageGateDialog.addOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.outfit7.talkingfriends.CommonDialogManager.2
                        @Override // android.content.DialogInterface.OnDismissListener
                        public void onDismiss(DialogInterface dialog2) {
                            CommonDialogManager.this.onDialogCanceled(-28);
                        }
                    });
                    ageGateDialog.setCancelable(false);
                    ageGateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.outfit7.talkingfriends.CommonDialogManager.3
                        @Override // android.content.DialogInterface.OnKeyListener
                        public boolean onKey(DialogInterface dialog2, int keyCode, KeyEvent event) {
                            return keyCode == 84 && event.getRepeatCount() == 0;
                        }
                    });
                    dialog = ageGateDialog;
                    this.intrusive = false;
                }
                break;
            case -26:
                RateThisAppDialog rateThisAppDialog = new RateThisAppDialog(this.main, TalkingFriendsApplication.getSettings().getRateThisAppString(this.main));
                rateThisAppDialog.addOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.outfit7.talkingfriends.CommonDialogManager.5
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialog2) {
                        CommonDialogManager.this.onDialogCanceled(-26);
                    }
                });
                dialog = rateThisAppDialog;
                this.intrusive = false;
                this.softPause = false;
                break;
            case -22:
                if (!BaseSettings.checkSdCard()) {
                    OkDialogCallback sdCallback = new SimpleOkDialogCallback(this.main, id);
                    dialog = CommonOkDialogFactory.create(this.main, -1, R.string.sd_card_missing, sdCallback);
                    this.intrusive = false;
                    this.softPause = false;
                }
                break;
            case CommonDialogs.RATE_THIS_APP_OR_SUBSCRIBE_TO_NEWSLETTER_OR_LOOK_AT_PROMO_VIDEO /* -21 */:
                break;
            case -15:
            case -12:
                this.intrusive = false;
                this.softPause = false;
                break;
            case -14:
                if (!this.main.getPurchaseManager().isBillingAvailable()) {
                    OkDialogCallback unavailBillingViewCallback = new SimpleOkDialogCallback(this.main, id);
                    dialog = CommonOkDialogFactory.create(this.main, R.string.billing_error_title1, R.string.billing_error_msg1, unavailBillingViewCallback);
                    this.intrusive = false;
                    this.softPause = false;
                }
                break;
            case -13:
                if (!this.main.getPurchaseManager().isBillingAvailable()) {
                    OkDialogCallback unavailBillingMainCallback = new SimpleOkDialogCallback(this.main, id);
                    dialog = CommonOkDialogFactory.create(this.main, R.string.billing_error_title1, R.string.billing_error_msg1, unavailBillingMainCallback);
                    this.intrusive = false;
                }
                break;
            case -11:
                if (!Util.isOnline(this.main)) {
                    OkDialogCallback noNetViewCallback2 = new SimpleOkDialogCallback(this.main, id);
                    dialog = NoInternetConnectionDialogManager.create(this.main, noNetViewCallback2);
                    this.intrusive = false;
                    this.softPause = false;
                }
                break;
            case -10:
                if (!Util.isOnline(this.main)) {
                    OkDialogCallback noNetMainCallback = new SimpleOkDialogCallback(this.main, id);
                    dialog = NoInternetConnectionDialogManager.create(this.main, noNetMainCallback);
                    this.intrusive = false;
                }
                break;
            case -8:
                if (!Util.isOnline(this.main)) {
                    OkDialogCallback noNetMainCallback2 = new SimpleOkDialogCallback(this.main, id);
                    dialog = NoInternetConnectionDialogManager.create(this.main, noNetMainCallback2);
                    this.intrusive = false;
                }
                break;
            case -5:
                if (!Engine.getEngine().recorder.isRecording()) {
                    YesNoDialogCallback pvCallback = new SimpleYesNoDialogCallback(this.main, id);
                    dialog = getSubscribeToNewsletterAndLookAtPromoVideoDialogManager().checkAndSubscribeNewsletterOrLookAtPromoVideo("knockdown", pvCallback);
                }
                break;
            case -2:
                if (this.pushNotifications != null) {
                    YesNoDialogCallback pushCallbackGC = new PushYesNoDialogCallback(this.main, id);
                    dialog = this.pushNotifications.checkSubscribeToPushNotifications(pushCallbackGC, false);
                    this.intrusive = false;
                    this.softPause = false;
                }
                break;
            case -1:
                if (TalkingFriendsApplication.getSettings().allowPush() && this.pushNotifications != null && this.pushNotifications.isSecondAppStart()) {
                    YesNoDialogCallback pushCallback = new PushYesNoDialogCallback(this.main, id);
                    dialog = this.pushNotifications.checkSubscribeToPushNotifications(pushCallback);
                    this.intrusive = false;
                }
                break;
            default:
                throw new IllegalStateException("Unknown dialog ID = " + id);
        }
        return checkAndOpenDialogAfterSwitch(id, dialog);
    }

    public boolean checkAndOpenDialogBeforeSwitch(int id, Dialog dialog) {
        Logger.debug("dialog id = " + id);
        boolean paused = this.main.isPaused();
        boolean started = this.main.isStarted();
        if (paused || !started || this.shownDialogs.containsKey(Integer.valueOf(id))) {
            return false;
        }
        this.intrusive = true;
        this.softPause = true;
        return true;
    }

    public Dialog checkAndOpenDialogAfterSwitch(int id, Dialog dialog) {
        if (dialog == null) {
            return null;
        }
        if ((!this.intrusive || getPromoDialogHelper() == null || getPromoDialogHelper().canShowDialog()) && getShownNewsSoftView() == null) {
            if (this.softPause) {
                if (this.main.isAppSoftPaused()) {
                    return null;
                }
                this.main.softPause();
            }
            this.main.hideAds();
            dialog.setOwnerActivity(this.main);
            dialog.show();
            this.shownDialogs.put(Integer.valueOf(id), dialog);
            return dialog;
        }
        return null;
    }

    public void onDialogAnswered(int id) {
        Logger.debug("dialog id = " + id);
        this.intrusive = false;
        switch (id) {
            case CommonDialogs.BILLING_ERROR /* -230 */:
            case CommonDialogs.MUSIC_DOWNLOAD_UNAVAILABLE /* -31 */:
            case CommonDialogs.NO_INTERNET_CONNECTION_SHARING_SCREEN /* -30 */:
            case CommonDialogs.RATE_THIS_APP_NOW /* -29 */:
            case CommonDialogs.AGE_GATE /* -28 */:
            case -26:
            case -22:
            case -15:
            case -14:
            case -12:
            case -11:
            case -10:
            case -9:
            case -8:
            case -5:
            case -2:
            case -1:
                onDialogAnsweredAfterSwitch(id);
                return;
            default:
                throw new IllegalStateException("Unknown dialog ID = " + id);
        }
    }

    public void onDialogAnsweredAfterSwitch(int id) {
        if (this.intrusive) {
            getPromoDialogHelper().dialogAnswered();
        }
        onDialogCanceled(id);
    }

    public void onDialogCanceled(int id) {
        Logger.debug("dialog id = " + id);
        this.softResume = false;
        this.main.showAds();
        switch (id) {
            case CommonDialogs.BILLING_ERROR /* -230 */:
            case CommonDialogs.MUSIC_DOWNLOAD_UNAVAILABLE /* -31 */:
            case CommonDialogs.NO_INTERNET_CONNECTION_SHARING_SCREEN /* -30 */:
            case CommonDialogs.RATE_THIS_APP_NOW /* -29 */:
            case -26:
            case -22:
            case -15:
            case -14:
            case -12:
            case -11:
            case -9:
            case -2:
                break;
            case CommonDialogs.CONSENT_TOOL /* -32 */:
            case CommonDialogs.AGE_GATE /* -28 */:
            case -10:
            case -8:
            case -5:
            case -1:
                this.softResume = true;
                break;
            default:
                throw new IllegalStateException("Unknown dialog ID = " + id);
        }
        onDialogCanceledAfterSwitch(id);
    }

    public void onDialogCanceledAfterSwitch(int id) {
        if (this.softResume) {
            if (this.main.isPaused()) {
                this.main.appSoftPaused = false;
            }
            this.main.softResume();
        }
        this.shownDialogs.remove(Integer.valueOf(id));
        this.main.showAds();
    }

    public void launchBuy() {
        if (this.inAppBillingIdUpgrade == null) {
            throw new IllegalStateException("'inAppBillingIdUpgrade' == NULL! This value has to be set before calling launchBuy().");
        }
        Dialog dialog = checkAndOpenDialog(-11);
        if (dialog == null) {
            Dialog dialog2 = checkAndOpenDialog(-14);
            if (dialog2 == null) {
                this.main.getPurchaseManager().buy(this.inAppBillingIdUpgrade);
                Analytics.logEvent("UpgradeStarted", new Object[0]);
            }
        }
    }

    public void setInAppBillingIdUpgrade(String inAppBillingIdUpgrade) {
        this.inAppBillingIdUpgrade = inAppBillingIdUpgrade;
    }

    public void setPushNotifications(PushNotifications pushNotifications) {
        this.pushNotifications = pushNotifications;
    }

    public PushNotifications getPushNotifications() {
        return this.pushNotifications;
    }

    public Map<Integer, Dialog> getShownDialogs() {
        return this.shownDialogs;
    }

    public LessIntrusivePromoDialogHelper getPromoDialogHelper() {
        return this.promoDialogHelper;
    }

    public SoftViewHelper getShownNewsSoftView() {
        return this.shownNewsSoftView;
    }

    public void setShownNewsSoftView(SoftViewHelper shownNewsSoftView) {
        this.shownNewsSoftView = shownNewsSoftView;
    }

    public SubscribeToNewsletterAndLookAtPromoVideoDialogManager getSubscribeToNewsletterAndLookAtPromoVideoDialogManager() {
        return this.subscribeToNewsletterAndLookAtPromoVideoDialogManager;
    }
}
