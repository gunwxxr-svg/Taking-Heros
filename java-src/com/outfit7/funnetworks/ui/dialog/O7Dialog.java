package com.outfit7.funnetworks.ui.dialog;

import android.content.DialogInterface;
import com.outfit7.funnetworks.R;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class O7Dialog extends ImmersiveDialog {
    private O7DialogInterface dialogInterface;
    private LinkedList<DialogInterface.OnDismissListener> dismissListeners;
    private boolean intrusive;
    private boolean softPause;

    public O7Dialog(O7DialogInterface dialogInterface) {
        super(dialogInterface.getDialogView().getContext(), R.style.O7DialogTheme);
        this.softPause = false;
        this.intrusive = false;
        this.dismissListeners = new LinkedList<>();
        this.dialogInterface = dialogInterface;
        setContentView(dialogInterface.getDialogView());
        setCanceledOnTouchOutside(false);
        getWindow().setFlags(1024, 1024);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        if (this.dialogInterface != null) {
            this.dialogInterface.cancel();
        }
        super.cancel();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.dialogInterface == null) {
            super.dismiss();
            return;
        }
        this.dialogInterface.dismiss();
        for (DialogInterface.OnDismissListener dismissListener : this.dismissListeners) {
            dismissListener.onDismiss(this);
        }
        this.dismissListeners.clear();
        super.dismiss();
        this.dismissListeners = null;
        this.dialogInterface = null;
    }

    public void addOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.dismissListeners.add(onDismissListener);
    }

    public O7DialogInterface getDialogInterface() {
        return this.dialogInterface;
    }

    public boolean isSoftPause() {
        return this.softPause;
    }

    public void setSoftPause(boolean softPause) {
        this.softPause = softPause;
    }

    public boolean isIntrusive() {
        return this.intrusive;
    }

    public void setIntrusive(boolean intrusive) {
        this.intrusive = intrusive;
    }
}
