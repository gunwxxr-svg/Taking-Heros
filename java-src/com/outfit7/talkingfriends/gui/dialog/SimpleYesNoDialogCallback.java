package com.outfit7.talkingfriends.gui.dialog;

import com.outfit7.funnetworks.ui.YesNoDialogCallback;
import com.outfit7.talkingfriends.MainProxy;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleYesNoDialogCallback extends SimpleCancelableCallback implements YesNoDialogCallback {
    public SimpleYesNoDialogCallback(MainProxy main, int dialog) {
        super(main, dialog);
    }

    public void onYes() {
        this.main.onDialogAnswered(this.dialog);
    }

    public void onNo() {
        this.main.onDialogAnswered(this.dialog);
    }
}
