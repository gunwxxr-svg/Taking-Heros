package com.outfit7.talkingfriends.gui.dialog;

import com.outfit7.talkingfriends.MainProxy;

/* JADX INFO: loaded from: classes4.dex */
public class SimpleOkDialogCallback extends SimpleCancelableCallback implements OkDialogCallback {
    public SimpleOkDialogCallback(MainProxy main, int dialog) {
        super(main, dialog);
    }

    @Override // com.outfit7.talkingfriends.gui.dialog.OkDialogCallback
    public void onOk() {
        this.main.onDialogAnswered(this.dialog);
    }
}
