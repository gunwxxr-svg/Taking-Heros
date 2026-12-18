package com.outfit7.talkingfriends.gui.dialog;

import android.content.SharedPreferences;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;

/* JADX INFO: loaded from: classes4.dex */
public class LessIntrusivePromoDialogHelper {
    private static final int MAX_NUMBER_ASKED_PER_SESSION = 1;
    private static final long MIN_ASK_MEAN_TIME_MS = 129600000;
    private static final String SETTING_LAST_ANSWERED = "nAnswered";
    private final MainProxy main;
    private int nAnswered = 0;

    public LessIntrusivePromoDialogHelper(MainProxy main) {
        this.main = main;
    }

    public boolean canShowDialog() {
        if (TalkingFriendsApplication.isInDebugMode()) {
            return true;
        }
        return this.nAnswered < 1 && System.currentTimeMillis() - getLastTimeMs() >= MIN_ASK_MEAN_TIME_MS;
    }

    public void dialogAnswered() {
        this.nAnswered++;
        setLastTimeMs(System.currentTimeMillis());
    }

    private long getLastTimeMs() {
        SharedPreferences settings = this.main.getSharedPreferences(TalkingFriendsApplication.PREF_PROMO_DIALOG, 0);
        return settings.getLong(SETTING_LAST_ANSWERED, 0L);
    }

    private void setLastTimeMs(long millis) {
        SharedPreferences settings = this.main.getSharedPreferences(TalkingFriendsApplication.PREF_PROMO_DIALOG, 0);
        settings.edit().putLong(SETTING_LAST_ANSWERED, millis).apply();
    }

    public void resetSession() {
        this.nAnswered = 0;
    }
}
