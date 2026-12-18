package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.bee7.sdk.common.util.Utils;

/* JADX INFO: loaded from: classes3.dex */
public class DialogFreeReward extends Bee7Dialog {
    private LinearLayout dialogContainer;
    private ImageView iconVirtualCurrency;
    private TextView textRewardAmount;

    public DialogFreeReward(Context context, boolean immersiveMode) {
        super(context, immersiveMode);
        setContentView(R.layout.gamewall_dialog_free_reward);
        this.dialogContainer = (LinearLayout) findViewById(R.id.dialog_free_reward_container);
        this.textRewardAmount = (TextView) findViewById(R.id.bee7_dialog_reward_free_text_amount);
        this.iconVirtualCurrency = (ImageView) findViewById(R.id.bee7_dialog_reward_free_virtualcurrency);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.textRewardAmount.setTypeface(typeface);
            }
        } catch (Exception e) {
        }
        if (this.dialogContainer != null) {
            this.dialogContainer.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogFreeReward.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DialogFreeReward.this.dismiss();
                }
            });
        }
    }

    public void show(String rewardAmount, Drawable vcIcon) {
        if (!TextUtils.isEmpty(rewardAmount)) {
            this.textRewardAmount.setText(rewardAmount);
        }
        if (vcIcon != null) {
            try {
                this.iconVirtualCurrency.setImageDrawable(vcIcon);
            } catch (Exception e) {
            }
        }
        show();
        Handler handler = new Handler();
        handler.postDelayed(new Runnable() { // from class: com.bee7.gamewall.dialogs.DialogFreeReward.2
            @Override // java.lang.Runnable
            public void run() {
                DialogFreeReward.this.dismiss();
            }
        }, 7500L);
    }
}
