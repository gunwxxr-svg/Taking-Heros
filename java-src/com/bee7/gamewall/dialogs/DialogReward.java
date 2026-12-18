package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class DialogReward extends Bee7Dialog {
    private static final String TAG = null;
    private TextView buttonOk;
    private LinearLayout dialogContainer;
    private ImageView iconAdvertiser;
    private ImageView iconPublisher;
    private ImageView iconReward;
    private ImageView iconVirtualCurrency;
    private SharedPreferences sharedPreferences;
    private TextView textPart1;
    private TextView textPart2;
    private TextView textPart3;
    private TextView textPart4;
    private TextView textPart5;
    private TextView textPart6;
    private TextView textRewardAmount;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/DialogReward;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/DialogReward;-><clinit>()V");
            safedk_DialogReward_clinit_cee85c9f65253f7f5f659fc888e0e88b();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/DialogReward;-><clinit>()V");
        }
    }

    static void safedk_DialogReward_clinit_cee85c9f65253f7f5f659fc888e0e88b() {
        TAG = DialogReward.class.getName();
    }

    public DialogReward(Context context, boolean videoReward, boolean immersiveMode) {
        super(context, immersiveMode);
        this.sharedPreferences = context.getSharedPreferences("pref_dialog_conf", 0);
        if (this.sharedPreferences.getBoolean("pref_dialog_2", false) || videoReward) {
            setContentView(R.layout.gamewall_dialog_reward);
            this.iconAdvertiser = (ImageView) findViewById(R.id.bee7_dialog_reward_icon_advertiser);
            this.textPart1 = (TextView) findViewById(R.id.bee7_dialog_reward_text_part1);
            this.textRewardAmount = (TextView) findViewById(R.id.bee7_dialog_reward_text_amount);
            this.iconReward = (ImageView) findViewById(R.id.bee7_dialog_reward_icon_amount_virtualcurrency);
            this.buttonOk = (TextView) findViewById(R.id.bee7_dialog_reward_text_button);
            this.dialogContainer = (LinearLayout) findViewById(R.id.dialog_container);
            try {
                String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
                if (Utils.hasText(fontFile)) {
                    Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                    this.textPart1.setTypeface(typeface);
                    this.textRewardAmount.setTypeface(typeface);
                    if (this.buttonOk != null) {
                        this.buttonOk.setTypeface(typeface);
                    }
                }
            } catch (Exception ex) {
                com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
            }
        } else {
            setContentView(R.layout.gamewall_dialog_reward_tutorial);
            this.textPart1 = (TextView) findViewById(R.id.bee7_dialog_reward_text_part1);
            this.textRewardAmount = (TextView) findViewById(R.id.bee7_dialog_reward_text_amount);
            this.iconReward = (ImageView) findViewById(R.id.bee7_dialog_reward_icon_amount_virtualcurrency);
            this.textPart2 = (TextView) findViewById(R.id.bee7_dialog_reward_text_part2);
            this.iconAdvertiser = (ImageView) findViewById(R.id.bee7_dialog_reward_icon_advertiser);
            this.textPart4 = (TextView) findViewById(R.id.bee7_dialog_reward_text_part4);
            this.iconVirtualCurrency = (ImageView) findViewById(R.id.bee7_dialog_reward_icon_virtualcurrency);
            this.textPart5 = (TextView) findViewById(R.id.bee7_dialog_reward_text_part5);
            this.iconPublisher = (ImageView) findViewById(R.id.bee7_dialog_reward_icon_publisher);
            this.buttonOk = (TextView) findViewById(R.id.bee7_dialog_reward_text_button);
            this.textPart3 = (TextView) findViewById(R.id.bee7_dialog_reward_text_part3);
            this.textPart6 = (TextView) findViewById(R.id.bee7_dialog_reward_text_part6);
            this.dialogContainer = (LinearLayout) findViewById(R.id.dialog_container);
            try {
                String fontFile2 = getContext().getResources().getString(R.string.bee7_font_file);
                if (Utils.hasText(fontFile2)) {
                    Typeface typeface2 = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile2);
                    this.textPart1.setTypeface(typeface2);
                    this.textRewardAmount.setTypeface(typeface2);
                    this.textPart2.setTypeface(typeface2);
                    this.textPart3.setTypeface(typeface2);
                    this.textPart4.setTypeface(typeface2);
                    if (this.buttonOk != null) {
                        this.buttonOk.setTypeface(typeface2);
                    }
                    this.textPart5.setTypeface(typeface2);
                    this.textPart6.setTypeface(typeface2);
                }
            } catch (Exception ex2) {
                com.bee7.sdk.common.util.Logger.debug(TAG, ex2, "Failed to load font", new Object[0]);
            }
            this.sharedPreferences.edit().putBoolean("pref_dialog_2", true).apply();
        }
        if (this.buttonOk != null) {
            this.buttonOk.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogReward.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DialogReward.this.dismiss();
                }
            });
        }
        if (this.dialogContainer != null) {
            this.dialogContainer.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogReward.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DialogReward.this.dismiss();
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:10:0x0037, B:12:0x003e), top: B:17:0x0037 }] */
    public void show(String rewardAmount, Bitmap advertiserIcon, Drawable vcIcon, Drawable publisherIcon) {
        com.bee7.sdk.common.util.Logger.debug(TAG, "show: rewardAmount " + rewardAmount, new Object[0]);
        if (!TextUtils.isEmpty(rewardAmount)) {
            this.textRewardAmount.setText(rewardAmount);
        }
        if (advertiserIcon != null) {
            this.iconAdvertiser.setImageBitmap(advertiserIcon);
        }
        if (vcIcon != null) {
            this.iconReward.setImageDrawable(vcIcon);
        }
        if (vcIcon != null) {
            try {
                this.iconVirtualCurrency.setImageDrawable(vcIcon);
                if (publisherIcon != null) {
                    this.iconPublisher.setImageDrawable(publisherIcon);
                }
            } catch (Exception e) {
                com.bee7.sdk.common.util.Logger.debug(TAG, "Failed to set icon {0}", e.getMessage());
            }
        } else if (publisherIcon != null) {
            this.iconPublisher.setImageDrawable(publisherIcon);
        }
        show();
    }
}
