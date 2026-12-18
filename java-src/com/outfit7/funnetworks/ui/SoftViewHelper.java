package com.outfit7.funnetworks.ui;

import android.app.Dialog;

/* JADX INFO: loaded from: classes4.dex */
public interface SoftViewHelper {
    boolean canShow();

    void cancel();

    Dialog getDialog();

    void hide();

    boolean isShown();

    boolean onBackPressed();

    void setDialog(Dialog dialog);

    void show();
}
