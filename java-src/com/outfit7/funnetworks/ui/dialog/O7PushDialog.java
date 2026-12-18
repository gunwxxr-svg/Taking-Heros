package com.outfit7.funnetworks.ui.dialog;

import android.content.Context;
import android.view.View;
import com.outfit7.funnetworks.R;

/* JADX INFO: loaded from: classes3.dex */
public class O7PushDialog extends O7Dialog {
    protected O7PushDialogView dialogPushView;

    public O7PushDialog(Context context) {
        super((O7PushDialogView) View.inflate(context, R.layout.o7_dialog_push, null));
        this.dialogPushView = (O7PushDialogView) getDialogInterface().getDialogView();
    }

    @Override // com.outfit7.funnetworks.ui.dialog.ImmersiveDialog, android.app.Dialog
    public void show() {
        if (!this.dialogPushView.isInitialised()) {
            init();
        }
        super.show();
    }

    public void init() {
        this.dialogPushView.init(this);
    }

    public O7PushDialogView getPushDialogView() {
        return this.dialogPushView;
    }
}
