package com.bee7.gamewall.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import com.bee7.gamewall.R;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.Utils;

/* JADX INFO: loaded from: classes.dex */
public class Bee7Dialog extends Dialog {
    protected static final String PREF_DIALOG_CONF = "pref_dialog_conf";
    protected static final String PREF_DIALOG_REWARD_TUTORIAL_SHOWN = "pref_dialog_2";
    protected static final String PREF_DIALOG_TUTORIAL_SHOWN = "pref_dialog_1";
    boolean immersiveMode;

    public Bee7Dialog(Context context, boolean immersiveMode) {
        super(context, R.style.CustomBee7DialogTheme);
        this.immersiveMode = false;
        this.immersiveMode = immersiveMode;
        if (immersiveMode && Build.VERSION.SDK_INT >= 11) {
            Utils.setImmersiveModeFlags(getWindow().getDecorView());
        }
    }

    @Override // android.app.Dialog
    public void show() {
        if (this.immersiveMode && Build.VERSION.SDK_INT >= 11) {
            getWindow().setFlags(8, 8);
            Utils.setImmersiveModeFlags(getWindow().getDecorView());
        }
        try {
            super.show();
        } catch (Exception e) {
            Logger.debug("Bee7Dialog", e, "Failed to show dialog", new Object[0]);
        }
        if (this.immersiveMode && Build.VERSION.SDK_INT >= 11) {
            getWindow().clearFlags(8);
        }
    }
}
