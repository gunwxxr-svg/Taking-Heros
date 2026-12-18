package com.outfit7.talkingfriends.gui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.YesNoDialogCallback;
import com.outfit7.funnetworks.ui.dialog.O7AlertDialog;
import com.outfit7.funnetworks.ui.dialog.O7AlertDialogView;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.QueueDispatcher;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public class LookAtPromoVideoDialogManager {
    private final MainProxy main;

    public LookAtPromoVideoDialogManager(MainProxy main) {
        this.main = main;
    }

    public Dialog checkAndLookAtPromoVideo(YesNoDialogCallback callback) {
        SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
        String promoVideoUrl = prefs.getString(TalkingFriendsApplication.PREF_PROMO_VIDEO_URL, null);
        if (promoVideoUrl == null || !Util.isOnline(this.main)) {
            return null;
        }
        SharedPreferences settings = this.main.getSharedPreferences(TalkingFriendsApplication.PREF_PROMO_VIDEO, 0);
        boolean alreadyViewed = settings.getBoolean(promoVideoUrl, false);
        if (!alreadyViewed || this.main.getPreferences().getBoolean("settings.alwaysShowPromoVideoDialog", false)) {
            return lookAtPromoVideo(callback);
        }
        return null;
    }

    public Dialog lookAtPromoVideo(final YesNoDialogCallback callback) {
        O7AlertDialog alertDialog = null;
        SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
        String promoVideoUrl = prefs.getString(TalkingFriendsApplication.PREF_PROMO_VIDEO_URL, null);
        if (promoVideoUrl != null) {
            alertDialog = new O7AlertDialog(this.main);
            O7AlertDialogView alertDialogView = alertDialog.getAlertDialogView();
            alertDialogView.setMessage(prefs.getString(TalkingFriendsApplication.PREF_PROMO_VIDEO_TEXT, ""));
            if (!TextUtils.isEmpty(this.main.getString(R.string.promo_small_background))) {
                alertDialogView.setDialogBackground(this.main.getResources().getDrawable(this.main.getResources().getIdentifier(this.main.getString(R.string.promo_small_background), "drawable", this.main.getPackageName())));
                alertDialogView.setMessagePadding(0, 0, 0, (int) this.main.getResources().getDimension(R.dimen.small_margin));
                alertDialogView.setMessageTextSize(this.main.getResources().getDimension(R.dimen.style_big_text_size));
            } else if (GridManager.shouldShowAdLabel(this.main)) {
                alertDialogView.setDialogBackground(this.main.getResources().getDrawable(R.drawable.dialog_background_ad));
            } else {
                alertDialogView.setDialogBackground(this.main.getResources().getDrawable(R.drawable.dialog_background));
            }
            alertDialogView.setOnPositiveButtonListener(new O7AlertDialogView.OnPositiveButtonListener() { // from class: com.outfit7.talkingfriends.gui.dialog.LookAtPromoVideoDialogManager.1
                @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnPositiveButtonListener
                public void onPositiveButton(Dialog dialog) {
                    dialog.dismiss();
                    LookAtPromoVideoDialogManager.this.lookAtPromoVideoDialogAnswered(true);
                    if (callback != null) {
                        callback.onYes();
                    }
                }
            });
            alertDialogView.setOnNegativeButtonListener(new O7AlertDialogView.OnNegativeButtonListener() { // from class: com.outfit7.talkingfriends.gui.dialog.LookAtPromoVideoDialogManager.2
                @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnNegativeButtonListener
                public void onNegativeButton(Dialog dialog) {
                    LookAtPromoVideoDialogManager.this.lookAtPromoVideoDialogAnswered(false);
                    if (callback != null) {
                        callback.onNo();
                    }
                    dialog.dismiss();
                }
            });
            alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.talkingfriends.gui.dialog.LookAtPromoVideoDialogManager.3
                @Override // android.content.DialogInterface.OnCancelListener
                public void onCancel(DialogInterface dialog) {
                    if (callback != null) {
                        callback.onCancel();
                    }
                }
            });
            alertDialog.init();
            alertDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.outfit7.talkingfriends.gui.dialog.LookAtPromoVideoDialogManager.4
                @Override // android.content.DialogInterface.OnShowListener
                public void onShow(DialogInterface dialog) {
                    SharedPreferences prefs2 = LookAtPromoVideoDialogManager.this.main.getSharedPreferences("prefs", 0);
                    final String promoVideoImpressionUrl = prefs2.getString("promoVideoImpressionUrl", null);
                    if (promoVideoImpressionUrl != null) {
                        QueueDispatcher.getInstance().post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.dialog.LookAtPromoVideoDialogManager.4.1
                            @Override // java.lang.Runnable
                            public void run() {
                                MyHttpResponse response = null;
                                try {
                                    response = RESTClient.getResponse(promoVideoImpressionUrl);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                } finally {
                                    if (response != null) {
                                        response.closeConnection();
                                    }
                                }
                            }
                        });
                    }
                }
            });
        }
        return alertDialog;
    }

    protected void lookAtPromoVideoDialogAnswered(boolean yes) {
        SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
        String promoVideoUrl = prefs.getString(TalkingFriendsApplication.PREF_PROMO_VIDEO_URL, null);
        if (promoVideoUrl != null) {
            if (yes) {
                Analytics.logEvent("PromoUrl", "accepted", "yes", "url", prefs.getString(TalkingFriendsApplication.PREF_PROMO_VIDEO_URL, ""));
                ActionUtils.openByUri(this.main, Uri.parse(prefs.getString("promoVideoClickUrl", prefs.getString(TalkingFriendsApplication.PREF_PROMO_VIDEO_URL, ""))));
            } else {
                Analytics.logEvent("PromoUrl", "accepted", "no");
            }
            SharedPreferences settings = this.main.getSharedPreferences(TalkingFriendsApplication.PREF_PROMO_VIDEO, 0);
            settings.edit().putBoolean(promoVideoUrl, true).apply();
        }
    }
}
