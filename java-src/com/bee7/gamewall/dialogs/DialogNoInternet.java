package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class DialogNoInternet extends Bee7Dialog {
    private static final String TAG = null;
    private TextView buttonOK;
    private TextView textNoInternet;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/DialogNoInternet;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/DialogNoInternet;-><clinit>()V");
            safedk_DialogNoInternet_clinit_b3f39bcc19feadac79ac1e34ae864f06();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/DialogNoInternet;-><clinit>()V");
        }
    }

    static void safedk_DialogNoInternet_clinit_b3f39bcc19feadac79ac1e34ae864f06() {
        TAG = DialogNoInternet.class.getName();
    }

    public DialogNoInternet(Context context, boolean immersiveMode) {
        super(context, immersiveMode);
        setContentView(R.layout.gamewall_dialog_no_internet);
        this.textNoInternet = (TextView) findViewById(R.id.bee7_dialog_internet_message);
        this.buttonOK = (TextView) findViewById(R.id.bee7_dialog_internet_ok);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.textNoInternet.setTypeface(typeface);
                this.buttonOK.setTypeface(typeface);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        this.buttonOK.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogNoInternet.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DialogNoInternet.this.dismiss();
            }
        });
    }
}
