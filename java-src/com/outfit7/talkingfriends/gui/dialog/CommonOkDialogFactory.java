package com.outfit7.talkingfriends.gui.dialog;

import android.app.Dialog;
import android.content.Context;
import com.outfit7.funnetworks.ui.dialog.O7AlertDialogView;
import com.outfit7.funnetworks.ui.dialog.O7CommonOkAlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class CommonOkDialogFactory {
    public static Dialog create(Context context, int titleId, int messageId, OkDialogCallback callback) {
        return create(context, titleId > 0 ? context.getString(titleId) : null, context.getString(messageId), callback);
    }

    public static Dialog create(Context context, int titleId, int messageId, int iconId, OkDialogCallback callback) {
        return create(context, titleId > 0 ? context.getString(titleId) : null, context.getString(messageId), null, iconId, callback);
    }

    public static Dialog create(Context context, String title, String message, OkDialogCallback callback) {
        return create(context, title, message, null, 0, callback);
    }

    public static Dialog create(Context context, String title, String message, String buttonNeutralText, int iconId, OkDialogCallback callback) {
        return create(context, title, message, null, iconId, callback, true);
    }

    public static Dialog create(Context context, String title, String message, String buttonNeutralText, int iconId, OkDialogCallback callback, boolean applyPaddingToIcon) {
        O7CommonOkAlertDialog alertDialog = new O7CommonOkAlertDialog(context, callback, false);
        O7AlertDialogView alertDialogView = alertDialog.getAlertDialogView();
        alertDialogView.setTitle(title);
        alertDialogView.setMessage(message);
        alertDialogView.setButtonNeutralText(buttonNeutralText);
        alertDialogView.setIcon(iconId, applyPaddingToIcon);
        alertDialog.init();
        return alertDialog;
    }
}
