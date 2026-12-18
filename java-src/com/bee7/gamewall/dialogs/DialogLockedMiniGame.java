package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class DialogLockedMiniGame extends Bee7Dialog {
    private static final String TAG = null;
    private RelativeLayout backgroundLayout;
    private TextView buttonOk;
    private LinearLayout dialogContainer;
    private TextView dialogText;
    private ImageView iconMiniGame;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/DialogLockedMiniGame;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/DialogLockedMiniGame;-><clinit>()V");
            safedk_DialogLockedMiniGame_clinit_fe92274c5958a53c941e7d751a0c30c8();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/DialogLockedMiniGame;-><clinit>()V");
        }
    }

    static void safedk_DialogLockedMiniGame_clinit_fe92274c5958a53c941e7d751a0c30c8() {
        TAG = DialogLockedMiniGame.class.getName();
    }

    public DialogLockedMiniGame(Context context, boolean immersiveMode) {
        super(context, immersiveMode);
        setContentView(R.layout.gamewall_dialog_locked_minigame);
        this.iconMiniGame = (ImageView) findViewById(R.id.bee7_dialog_locked_minigame_icon);
        this.buttonOk = (TextView) findViewById(R.id.bee7_dialog_reward_text_button);
        this.dialogText = (TextView) findViewById(R.id.bee7_dialog_locked_minigame_text_part1);
        this.dialogContainer = (LinearLayout) findViewById(R.id.dialog_container);
        this.backgroundLayout = (RelativeLayout) findViewById(R.id.dialog_locked_minigame_background);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.dialogText.setTypeface(typeface);
                if (this.buttonOk != null) {
                    this.buttonOk.setTypeface(typeface);
                }
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        if (this.buttonOk != null) {
            this.buttonOk.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogLockedMiniGame.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DialogLockedMiniGame.this.dismiss();
                }
            });
        }
        if (this.dialogContainer != null) {
            this.dialogContainer.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogLockedMiniGame.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DialogLockedMiniGame.this.dismiss();
                }
            });
        }
        if (this.backgroundLayout != null) {
            this.backgroundLayout.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogLockedMiniGame.3
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    DialogLockedMiniGame.this.dismiss();
                }
            });
        }
    }

    public void show(int level, Drawable miniGameIcon) {
        String string = String.format(getContext().getResources().getString(R.string.bee7_dialog_locked_minigame_text), Integer.valueOf(level));
        this.dialogText.setText(string);
        if (this.iconMiniGame != null) {
            this.iconMiniGame.setImageDrawable(miniGameIcon);
        }
        show();
    }
}
