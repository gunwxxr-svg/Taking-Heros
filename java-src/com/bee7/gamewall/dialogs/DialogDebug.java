package com.bee7.gamewall.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.bee7.gamewall.interfaces.Bee7GameWallManager;
import com.bee7.gamewall.interfaces.OnVideoRewardGeneratedListener;
import com.bee7.sdk.common.Reward;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.Publisher;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DialogDebug extends Dialog {
    private static final String TAG = null;
    private static String storeId;
    private DialogDebugInterface dialogDebugInterface;
    private Bee7GameWallManager manager;
    private OnVideoRewardGeneratedListener onVideoRewardGeneratedListener;
    private Publisher publisher;

    /* JADX INFO: loaded from: classes2.dex */
    public interface DialogDebugInterface {
        void onRewardGenerated(Reward reward);
    }

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/DialogDebug;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/DialogDebug;-><clinit>()V");
            safedk_DialogDebug_clinit_08d15e00b0020a11a1d6e5ec50172dea();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/DialogDebug;-><clinit>()V");
        }
    }

    static void safedk_DialogDebug_clinit_08d15e00b0020a11a1d6e5ec50172dea() {
        TAG = DialogDebug.class.getSimpleName();
    }

    public static void setStoreId(String storeId2) {
        storeId = storeId2;
    }

    public DialogDebug(Context context, Publisher publisher, OnVideoRewardGeneratedListener onVideoRewardGeneratedListener, Bee7GameWallManager manager, DialogDebugInterface dialogDebugInterface) {
        super(context);
        this.publisher = publisher;
        this.onVideoRewardGeneratedListener = onVideoRewardGeneratedListener;
        this.manager = manager;
        this.dialogDebugInterface = dialogDebugInterface;
        init();
    }

    private void init() {
        setTitle("Debug tools");
        setContentView(R.layout.gamewall_dialog_debug);
        Button buttonReward = (Button) findViewById(R.id.button_reward);
        Button buttonVideoReward = (Button) findViewById(R.id.button_video_reward);
        TextView debugUrlTxt = (TextView) findViewById(R.id.debug_url_txt);
        TextView storeIdTxt = (TextView) findViewById(R.id.debug_store_id);
        if (storeId != null && !TextUtils.isEmpty(storeId)) {
            storeIdTxt.setText("Store id: " + storeId);
        } else {
            storeIdTxt.setText("Store id: not set");
        }
        if (Utils.isDevBackendEnabled(getContext())) {
            debugUrlTxt.setVisibility(0);
            debugUrlTxt.setText("Connected to: " + Utils.getBackendUrl(getContext(), null, null, 0));
        } else {
            debugUrlTxt.setVisibility(8);
        }
        buttonReward.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogDebug.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                new Handler().postDelayed(new Runnable() { // from class: com.bee7.gamewall.dialogs.DialogDebug.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AppOffersModel appOffersModel = DialogDebug.this.publisher.getAppOffersModel();
                        List<AppOffer> appsNotInstalled = appOffersModel.getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL);
                        if (appsNotInstalled == null || appsNotInstalled.isEmpty()) {
                            com.bee7.sdk.common.util.Logger.debug(DialogDebug.TAG, "AppsNotInstalled is null or empty. Offer not found for reward to generate", new Object[0]);
                            return;
                        }
                        AppOffer appOffer = appsNotInstalled.get(0);
                        com.bee7.sdk.common.util.Logger.debug(DialogDebug.TAG, "generate Reward for " + appOffer.getLocalizedName(), new Object[0]);
                        Reward reward = DialogDebug.this.publisher.generateVideoReward(appOffer);
                        if (reward == null || DialogDebug.this.onVideoRewardGeneratedListener == null) {
                            com.bee7.sdk.common.util.Logger.debug(DialogDebug.TAG, "Generated reward or onVideoRewardGeneratedListener is null", new Object[0]);
                            return;
                        }
                        reward.setVideoReward(false);
                        if (DialogDebug.this.dialogDebugInterface != null) {
                            DialogDebug.this.dialogDebugInterface.onRewardGenerated(reward);
                        }
                    }
                }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            }
        });
        buttonVideoReward.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogDebug.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                new Handler().postDelayed(new Runnable() { // from class: com.bee7.gamewall.dialogs.DialogDebug.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AppOffersModel appOffersModel = DialogDebug.this.publisher.getAppOffersModel();
                        List<AppOffer> appsNotInstalled = appOffersModel.getCurrentOrderedAppOffers(AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL);
                        AppOffer appOffer = appsNotInstalled.get(0);
                        com.bee7.sdk.common.util.Logger.debug(DialogDebug.TAG, "generate Video Reward for " + appOffer.getLocalizedName(), new Object[0]);
                        Reward reward = DialogDebug.this.publisher.generateVideoReward(appOffer);
                        if (reward == null || DialogDebug.this.onVideoRewardGeneratedListener == null) {
                            com.bee7.sdk.common.util.Logger.debug(DialogDebug.TAG, "Generated reward or onVideoRewardGeneratedListener is null", new Object[0]);
                        } else {
                            DialogDebug.this.onVideoRewardGeneratedListener.onVideoRewardGenerated(appOffer);
                        }
                    }
                }, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
            }
        });
    }
}
