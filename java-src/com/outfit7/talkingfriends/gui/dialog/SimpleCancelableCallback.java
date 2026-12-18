package com.outfit7.talkingfriends.gui.dialog;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.ui.CancelableDialogCallback;
import com.outfit7.talkingfriends.MainProxy;

/* JADX INFO: loaded from: classes.dex */
public class SimpleCancelableCallback implements CancelableDialogCallback {
    public int dialog;
    public MainProxy main;

    public SimpleCancelableCallback(MainProxy main, int dialog) {
        Preconditions.checkNotNull(main, "main must not be null");
        this.main = main;
        this.dialog = dialog;
    }

    @Override // com.outfit7.funnetworks.ui.CancelableDialogCallback
    public void onCancel() {
        this.main.onDialogCanceled(this.dialog);
    }
}
