package com.outfit7.talkingfriends.gui.dialog;

import com.outfit7.funnetworks.push.PushNotifications;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.MainProxy;

/* JADX INFO: loaded from: classes3.dex */
public class PushYesNoDialogCallback extends SimpleYesNoDialogCallback {
    public PushYesNoDialogCallback(MainProxy main, int dialog) {
        super(main, dialog);
    }

    @Override // com.outfit7.talkingfriends.gui.dialog.SimpleYesNoDialogCallback, com.outfit7.funnetworks.ui.YesNoDialogCallback
    public void onYes() {
        super.onYes();
        Analytics.logEvent(!PushNotifications.isAskingAgain() ? "PushNotifications" : "PushNotificationsRetry", "subscribed", "yes");
    }

    @Override // com.outfit7.talkingfriends.gui.dialog.SimpleYesNoDialogCallback, com.outfit7.funnetworks.ui.YesNoDialogCallback
    public void onNo() {
        super.onNo();
        Analytics.logEvent(!PushNotifications.isAskingAgain() ? "PushNotifications" : "PushNotificationsRetry", "subscribed", "no");
    }
}
