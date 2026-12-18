package com.outfit7.talkingfriends.gui.dialog;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.agegate.AgeGateState;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.ui.YesNoDialogCallback;
import com.outfit7.funnetworks.ui.dialog.O7AlertDialog;
import com.outfit7.funnetworks.ui.dialog.O7AlertDialogView;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog;
import com.outfit7.util.Util;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes2.dex */
public class SubscribeToNewsletterAndLookAtPromoVideoDialogManager {
    private static final String FLURRY_PARAM_AGE_GATE = "ageGate";
    private static final int MAX_NUMBER_ASKED = 2;
    private static final long MIN_ASK_MEAN_TIME_MS = 172800000;
    private static final String TAG = SubscribeToNewsletterAndLookAtPromoVideoDialogManager.class.getName();
    private final MainProxy main;

    public SubscribeToNewsletterAndLookAtPromoVideoDialogManager(MainProxy main) {
        this.main = main;
    }

    public Dialog checkAndSubscribeNewsletterOrLookAtPromoVideo(String param, YesNoDialogCallback callback) {
        Dialog dialogShown = checkAndSubscribeToNewsletter(param, callback);
        if (dialogShown == null || AgeGateInfo.getAgeGateState(this.main) == AgeGateState.AGE_GATE_FAILED) {
            LookAtPromoVideoDialogManager promoVideo = new LookAtPromoVideoDialogManager(this.main);
            return promoVideo.checkAndLookAtPromoVideo(callback);
        }
        return dialogShown;
    }

    public Dialog checkAndLookAtPromoVideo(String params, YesNoDialogCallback callback) {
        LookAtPromoVideoDialogManager promoVideo = new LookAtPromoVideoDialogManager(this.main);
        return promoVideo.checkAndLookAtPromoVideo(callback);
    }

    public Dialog checkAndSubscribeToNewsletter(String param, YesNoDialogCallback callback) {
        return checkAndSubscribeToNewsletter(param, 2, MIN_ASK_MEAN_TIME_MS, true, callback);
    }

    public Dialog checkAndSubscribeToNewsletter(String param, int maxNumberAsked, long minAskMeanTimeMillis, boolean rememberTry, YesNoDialogCallback callback) {
        Preconditions.checkArgument(maxNumberAsked > 0);
        Preconditions.checkArgument(minAskMeanTimeMillis > 0);
        SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
        if (!prefs.contains(TalkingFriendsApplication.PREF_SUBSCRIPTION_EMAIL) || prefs.getString("subscribed", "false").equals("true")) {
            return null;
        }
        SharedPreferences settings = this.main.getSharedPreferences(TalkingFriendsApplication.PREF_NEWSLETTER, 0);
        int nAsked = settings.getInt("nAsked", 0);
        if (nAsked >= maxNumberAsked) {
            return null;
        }
        long lastAsked = settings.getLong("lastAsked", 0L);
        long now = System.currentTimeMillis();
        if (now - lastAsked < minAskMeanTimeMillis) {
            return null;
        }
        return subscribeToNewsletter(param, rememberTry, callback);
    }

    public Dialog subscribeToNewsletter(String param, boolean rememberTry, YesNoDialogCallback callback) {
        SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
        if (prefs.contains(TalkingFriendsApplication.PREF_SUBSCRIPTION_EMAIL) && AgeGateInfo.getAgeGateState(this.main) != AgeGateState.AGE_GATE_FAILED) {
            return createO7Dialog(param, rememberTry, callback);
        }
        return null;
    }

    private Dialog createO7Dialog(final String param, final boolean rememberTry, final YesNoDialogCallback callback) {
        O7AlertDialog alertDialog = new O7AlertDialog(this.main);
        O7AlertDialogView alertDialogView = alertDialog.getAlertDialogView();
        final long askTime = System.currentTimeMillis();
        alertDialogView.setTitle(R.string.subscribe_dialog_title);
        alertDialogView.setMessage(R.string.subscribe_dialog);
        alertDialogView.setOnPositiveButtonListener(new O7AlertDialogView.OnPositiveButtonListener() { // from class: com.outfit7.talkingfriends.gui.dialog.SubscribeToNewsletterAndLookAtPromoVideoDialogManager.1
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnPositiveButtonListener
            public void onPositiveButton(Dialog dialog) {
                dialog.dismiss();
                AgeGateState result = AgeGateInfo.getAgeGateState(SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.main);
                switch (AnonymousClass6.$SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[result.ordinal()]) {
                    case 1:
                    case 2:
                        SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.ageCheck(callback, param, rememberTry);
                        break;
                    case 3:
                        SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.subscribeToNewsletterDialogAnswered(false, askTime, SubscribeToNewsletterAndLookAtPromoVideoDialogManager.FLURRY_PARAM_AGE_GATE + (param == null ? "" : MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + param), rememberTry);
                        break;
                    default:
                        SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.subscribeToNewsletterDialogAnswered(true, askTime, param, rememberTry);
                        if (callback != null) {
                            callback.onYes();
                        }
                        break;
                }
            }
        });
        alertDialogView.setOnNegativeButtonListener(new O7AlertDialogView.OnNegativeButtonListener() { // from class: com.outfit7.talkingfriends.gui.dialog.SubscribeToNewsletterAndLookAtPromoVideoDialogManager.2
            @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.OnNegativeButtonListener
            public void onNegativeButton(Dialog dialog) {
                SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.subscribeToNewsletterDialogAnswered(false, askTime, param, rememberTry);
                if (callback != null) {
                    callback.onNo();
                }
                dialog.dismiss();
            }
        });
        alertDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.talkingfriends.gui.dialog.SubscribeToNewsletterAndLookAtPromoVideoDialogManager.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialog) {
                SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.subscribeToNewsletterDialogAnswered(false, askTime, param, rememberTry);
                if (callback != null) {
                    callback.onCancel();
                }
            }
        });
        alertDialog.init();
        return alertDialog;
    }

    /* JADX INFO: renamed from: com.outfit7.talkingfriends.gui.dialog.SubscribeToNewsletterAndLookAtPromoVideoDialogManager$6, reason: invalid class name */
    static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState = new int[AgeGateState.values().length];

        static {
            try {
                $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[AgeGateState.AGE_GATE_NEVER_USED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[AgeGateState.AGE_GATE_FORCE_SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[AgeGateState.AGE_GATE_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[AgeGateState.AGE_GATE_PASSED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    protected void subscribeToNewsletterDialogAnswered(boolean yes, long askTimeMillis, String param, boolean rememberTry) {
        if (yes) {
            SharedPreferences prefs = this.main.getSharedPreferences("prefs", 0);
            Object[] objArr = new Object[2];
            objArr[0] = "subscribeMenu";
            objArr[1] = "subscribe" + (param == null ? "" : MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + param);
            Analytics.logEvent("SubscribeToNewsletter", objArr);
            String to = prefs.getString(TalkingFriendsApplication.PREF_SUBSCRIPTION_EMAIL, "");
            String subject = this.main.getString(R.string.subscribe_title);
            String token = TalkingFriendsApplication.udidPrefix + Util.SHA1(TalkingFriendsApplication.udidHashPrefix + Util.getUDID(this.main, false));
            String body = String.format(this.main.getString(R.string.subscribe_body), token);
            try {
                ActionUtils.sendViaEmail(this.main, to, subject, body, 9);
            } catch (ActivityNotFoundException e) {
                Logger.error(TAG, "Cannot send email", (Throwable) e);
            }
        } else {
            Object[] objArr2 = new Object[2];
            objArr2[0] = "subscribeMenu";
            objArr2[1] = "no" + (param == null ? "" : MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + param);
            Analytics.logEvent("SubscribeToNewsletter", objArr2);
        }
        if (rememberTry) {
            SharedPreferences settings = this.main.getSharedPreferences(TalkingFriendsApplication.PREF_NEWSLETTER, 0);
            int nAsked = settings.getInt("nAsked", 0);
            settings.edit().putInt("nAsked", nAsked + 1).putLong("lastAsked", askTimeMillis).apply();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ageCheck(final YesNoDialogCallback callback, final String param, final boolean rememberTry) {
        AgeGateDialog ageGateDialog = new AgeGateDialog(this.main);
        ageGateDialog.setOnResultListener(new AgeGateDialog.OnResultListener() { // from class: com.outfit7.talkingfriends.gui.dialog.SubscribeToNewsletterAndLookAtPromoVideoDialogManager.4
            @Override // com.outfit7.talkingfriends.gui.view.agegate.AgeGateDialog.OnResultListener
            public void onResultListener(AgeGateState ageGateState, AgeGateDialog dialog) {
                long askTime = System.currentTimeMillis();
                switch (AnonymousClass6.$SwitchMap$com$outfit7$funnetworks$agegate$AgeGateState[ageGateState.ordinal()]) {
                    case 4:
                        SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.subscribeToNewsletterDialogAnswered(true, askTime, param, rememberTry);
                        callback.onYes();
                        break;
                    default:
                        SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.subscribeToNewsletterDialogAnswered(false, askTime, SubscribeToNewsletterAndLookAtPromoVideoDialogManager.FLURRY_PARAM_AGE_GATE + (param == null ? "" : MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + param), rememberTry);
                        callback.onNo();
                        SubscribeToNewsletterAndLookAtPromoVideoDialogManager.this.main.getEventBus().fireEvent(-600);
                        break;
                }
                dialog.dismiss();
            }
        });
        ageGateDialog.addOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.outfit7.talkingfriends.gui.dialog.SubscribeToNewsletterAndLookAtPromoVideoDialogManager.5
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
                callback.onCancel();
            }
        });
        ageGateDialog.show();
    }
}
