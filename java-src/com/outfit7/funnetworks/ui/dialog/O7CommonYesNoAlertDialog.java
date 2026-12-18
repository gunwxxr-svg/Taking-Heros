package com.outfit7.funnetworks.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.outfit7.funnetworks.ui.YesNoDialogCallback;

/* JADX INFO: loaded from: classes4.dex */
public class O7CommonYesNoAlertDialog extends O7AlertDialog {
    private YesNoDialogCallback callback;

    public O7CommonYesNoAlertDialog(Context context, YesNoDialogCallback callback) {
        super(context);
        this.callback = callback;
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialog
    public void init() {
        this.alertDialogView.setOnPositiveButtonListener(new O7AlertDialogView.OnPositiveButtonListener() { // from class: com.outfit7.funnetworks.ui.dialog.O7CommonYesNoAlertDialog.1
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnPositiveButtonListener
            public void onPositiveButton(Dialog dialog) {
                if (O7CommonYesNoAlertDialog.this.callback != null) {
                    O7CommonYesNoAlertDialog.this.callback.onYes();
                }
                dialog.dismiss();
            }
        });
        this.alertDialogView.setOnNegativeButtonListener(new O7AlertDialogView.OnNegativeButtonListener() { // from class: com.outfit7.funnetworks.ui.dialog.O7CommonYesNoAlertDialog.2
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnNegativeButtonListener
            public void onNegativeButton(Dialog dialog) {
                if (O7CommonYesNoAlertDialog.this.callback != null) {
                    O7CommonYesNoAlertDialog.this.callback.onNo();
                }
                dialog.dismiss();
            }
        });
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.funnetworks.ui.dialog.O7CommonYesNoAlertDialog.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                if (O7CommonYesNoAlertDialog.this.callback != null) {
                    O7CommonYesNoAlertDialog.this.callback.onCancel();
                }
            }
        });
        super.init();
    }
}
