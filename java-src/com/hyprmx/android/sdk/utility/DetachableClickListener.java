package com.hyprmx.android.sdk.utility;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes3.dex */
public final class DetachableClickListener implements DialogInterface.OnClickListener {
    private DialogInterface.OnClickListener a;

    static /* synthetic */ DialogInterface.OnClickListener a(DetachableClickListener detachableClickListener) {
        detachableClickListener.a = null;
        return null;
    }

    public static DetachableClickListener wrap(DialogInterface.OnClickListener delegate) {
        return new DetachableClickListener(delegate);
    }

    private DetachableClickListener(DialogInterface.OnClickListener delegate) {
        this.a = delegate;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialog, int which) {
        if (this.a != null) {
            this.a.onClick(dialog, which);
        }
    }

    public final void clearOnDetach(Dialog dialog) {
        dialog.getWindow().getDecorView().getViewTreeObserver().addOnWindowAttachListener(new ViewTreeObserver.OnWindowAttachListener() { // from class: com.hyprmx.android.sdk.utility.DetachableClickListener.1
            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public final void onWindowAttached() {
            }

            @Override // android.view.ViewTreeObserver.OnWindowAttachListener
            public final void onWindowDetached() {
                DetachableClickListener.a(DetachableClickListener.this);
            }
        });
    }
}
