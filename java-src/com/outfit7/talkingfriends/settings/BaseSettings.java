package com.outfit7.talkingfriends.settings;

import android.app.Activity;
import android.os.Environment;
import android.widget.Toast;
import com.outfit7.funnetworks.game.DummyGameCenter;
import com.outfit7.funnetworks.game.GameCenter;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl;

/* JADX INFO: loaded from: classes.dex */
public class BaseSettings {
    private static final String TAG = BaseSettings.class.getName();
    private Activity activity;
    private String linkToAnimationPlayer;
    private String linkToBackgroundActivity;

    public BaseSettings() {
        this.linkToBackgroundActivity = "com.outfit7.talkingtom.BackgroundActivity";
        this.linkToAnimationPlayer = "com.outfit7.talkingtom.AnimationPlayer";
    }

    public BaseSettings(String linkToBackgroundActivity, String linkToAnimationPlayer) {
        this.linkToBackgroundActivity = "com.outfit7.talkingtom.BackgroundActivity";
        this.linkToAnimationPlayer = "com.outfit7.talkingtom.AnimationPlayer";
        this.linkToBackgroundActivity = linkToBackgroundActivity;
        this.linkToAnimationPlayer = linkToAnimationPlayer;
    }

    public void onCreate(Activity activity) {
    }

    public void onDestroy() {
    }

    public static boolean checkSdCard() {
        String state = Environment.getExternalStorageState();
        if ("mounted".equals(state)) {
            return true;
        }
        if ("mounted_ro".equals(state)) {
        }
        return false;
    }

    public static void showSdCardNeededMessage(Activity activity) {
        String msg = activity.getString(R.string.sd_card_missing);
        Toast.makeText(activity, msg, 1).show();
    }

    public String getMarketSpecificGridString() {
        return "";
    }

    public String getMarketSpecificNewsString() {
        return "";
    }

    public String getMarketSpecificUserAgentString() {
        return "";
    }

    public String getLinkToBackgroundActivity() {
        return this.linkToBackgroundActivity;
    }

    public String getLinkToAnimationPlayer() {
        return this.linkToAnimationPlayer;
    }

    public Activity getActivity() {
        return this.activity;
    }

    public PurchaseManager getPurchaseManager(MainProxy main) {
        return new PurchaseManagerImpl(main.getActivity(), main.getEventBus());
    }

    public boolean useOffers() {
        return true;
    }

    public String getRateThisAppString(Activity main) {
        return main.getString(R.string.rate_can_you_also_rate_it);
    }

    public boolean allowWardrobe() {
        return true;
    }

    public boolean allowPush() {
        return false;
    }

    public GameCenter getGameCenter(MainProxy main) {
        return new DummyGameCenter();
    }

    public boolean showEula() {
        return false;
    }

    public boolean isChina() {
        return false;
    }
}
