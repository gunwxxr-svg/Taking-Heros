package com.outfit7.funnetworks.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.MotionEvent;
import com.outfit7.talkingfriends.gui.dialog.OkDialogCallback;

/* JADX INFO: loaded from: classes4.dex */
public class O7CommonOkAlertDialog extends O7AlertDialog {
    private boolean anythingClosesIt;
    private OkDialogCallback callback;

    public O7CommonOkAlertDialog(Context context, OkDialogCallback callback, boolean anythingClosesIt) {
        super(context);
        this.anythingClosesIt = false;
        this.callback = callback;
        this.anythingClosesIt = anythingClosesIt;
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialog
    public void init() {
        this.alertDialogView.setOnNeutralButtonListener(new O7AlertDialogView.OnNeutralButtonListener() { // from class: com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog.1
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnNeutralButtonListener
            public void onNeutralButton(Dialog dialog) {
                if (O7CommonOkAlertDialog.this.callback != null) {
                    O7CommonOkAlertDialog.this.callback.onOk();
                }
                dialog.dismiss();
            }
        });
        this.alertDialogView.setOnCloseButtonListener(new O7AlertDialogView.OnCloseButtonListener() { // from class: com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog.2
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnCloseButtonListener
            public void onCloseButton(Dialog dialog) {
                dialog.cancel();
            }
        });
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                if (O7CommonOkAlertDialog.this.callback != null) {
                    O7CommonOkAlertDialog.this.callback.onCancel();
                }
            }
        });
        super.init();
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.anythingClosesIt) {
            return super.onTouchEvent(event);
        }
        cancel();
        return true;
    }
}
