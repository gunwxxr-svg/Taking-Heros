package com.outfit7.funnetworks.ui.dialog;

import android.content.Context;
import android.view.View;
import com.outfit7.funnetworks.R;

/* JADX INFO: loaded from: classes5.dex */
public class O7AlertDialog extends O7Dialog {
    protected O7AlertDialogView alertDialogView;

    public O7AlertDialog(Context context) {
        super((O7AlertDialogView) View.inflate(context, R.layout.o7_alert_dialog, null));
        this.alertDialogView = (O7AlertDialogView) getDialogInterface().getDialogView();
    }

    @Override // com.outfit7.funnetworks.ui.dialog.ImmersiveDialog, android.app.Dialog
    public void show() {
        if (!this.alertDialogView.isInitialised()) {
            init();
        }
        super.show();
    }

    public void init() {
        this.alertDialogView.init(this);
    }

    public O7AlertDialogView getAlertDialogView() {
        return this.alertDialogView;
    }
}
