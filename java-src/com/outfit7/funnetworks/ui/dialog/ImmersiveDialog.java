package com.outfit7.funnetworks.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class ImmersiveDialog extends Dialog {
    public ImmersiveDialog(Context context) {
        super(context);
    }

    public ImmersiveDialog(Context context, int theme) {
        super(context, theme);
    }

    protected ImmersiveDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
    }

    @Override // android.app.Dialog
    public void show() {
        if (getOwnerActivity() != null) {
            getWindow().setFlags(8, 8);
            if (Build.VERSION.SDK_INT >= 19) {
                getWindow().getDecorView().setSystemUiVisibility(getOwnerActivity().getWindow().getDecorView().getSystemUiVisibility());
            }
        }
        super.show();
        if (getOwnerActivity() != null) {
            getWindow().clearFlags(8);
        }
    }
}
