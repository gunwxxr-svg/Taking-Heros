package com.outfit7.talkingfriends.gui.dialog;

import android.app.Dialog;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes4.dex */
public class NoInternetConnectionDialogManager {
    public static Dialog create(MainProxy main, OkDialogCallback callback) {
        return CommonOkDialogFactory.create(main, -1, R.string.no_internet_connection, callback);
    }

    public static Dialog create(MainProxy main, OkDialogCallback callback, int message) {
        return CommonOkDialogFactory.create(main, R.string.no_internet_connection, message, callback);
    }
}
