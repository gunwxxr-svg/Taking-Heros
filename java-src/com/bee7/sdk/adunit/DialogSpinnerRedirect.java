package com.bee7.sdk.adunit;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.os.Build;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.Utils;

/* JADX INFO: loaded from: classes2.dex */
public class DialogSpinnerRedirect extends Dialog {
    private boolean immersiveMode;

    public DialogSpinnerRedirect(Context context, boolean immersiveMode) {
        super(context, context.getResources().getIdentifier("Bee7_video_unit_dialog_spinner_theme", "style", context.getPackageName()));
        this.immersiveMode = true;
        this.immersiveMode = immersiveMode;
        if (immersiveMode && Build.VERSION.SDK_INT >= 19) {
            Utils.setImmersiveModeFlags(getWindow().getDecorView());
        }
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        relativeLayout.setBackgroundColor(Color.parseColor("#B3474945"));
        ProgressBar progressBar = new ProgressBar(context, null, R.attr.progressBarStyleLarge);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-2, -2);
        params.addRule(13);
        progressBar.setLayoutParams(params);
        if (progressBar != null) {
            relativeLayout.addView(progressBar);
        }
        setContentView(relativeLayout);
        getWindow().setFlags(8, 8);
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (Exception e) {
            Logger.debug("Bee7Dialog", e, "Failed to show dialog", new Object[0]);
        }
        if (this.immersiveMode && Build.VERSION.SDK_INT >= 11) {
            Utils.setImmersiveModeFlags(getWindow().getDecorView());
        }
        getWindow().clearFlags(8);
    }

    @Override // android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener listener) {
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }
}
