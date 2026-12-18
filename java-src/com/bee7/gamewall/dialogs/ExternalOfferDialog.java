package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.bee7.gamewall.interfaces.Bee7ExternalOffer;
import com.bee7.gamewall.views.Bee7ImageView;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class ExternalOfferDialog extends Bee7Dialog {
    private static final String TAG = null;
    private Bee7ImageView closeIcon;
    private TextView description;
    private Button downloadButton;
    private Bee7ExternalOffer externalOffer;
    private Bee7ImageView icon;
    private boolean immersiveMode;
    private View offerContainer;
    private TextView title;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/ExternalOfferDialog;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/ExternalOfferDialog;-><clinit>()V");
            safedk_ExternalOfferDialog_clinit_b6827ac7e6090844550bc7f9491fb08b();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/ExternalOfferDialog;-><clinit>()V");
        }
    }

    static void safedk_ExternalOfferDialog_clinit_b6827ac7e6090844550bc7f9491fb08b() {
        TAG = ExternalOfferDialog.class.toString();
    }

    public ExternalOfferDialog(Context context, boolean immersiveMode) {
        super(context, immersiveMode);
        this.immersiveMode = false;
        this.immersiveMode = immersiveMode;
        if (Build.VERSION.SDK_INT >= 11) {
            getWindow().setFlags(16777216, 16777216);
        }
        setContentView(R.layout.gamewall_external_offer_dialog);
        this.icon = (Bee7ImageView) findViewById(R.id.gamewallGamesListItemIcon);
        this.title = (TextView) findViewById(R.id.gamewallGamesListItemTitle);
        this.description = (TextView) findViewById(R.id.gamewallGamesListItemDescription);
        this.closeIcon = (Bee7ImageView) findViewById(R.id.close_icon);
        this.offerContainer = findViewById(R.id.offerContainer);
        this.downloadButton = (Button) findViewById(R.id.external_offer_button);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setLayout(-1, -1);
    }

    public void setup(Bee7ExternalOffer _externalOffer) {
        this.externalOffer = _externalOffer;
        if (this.icon != null) {
            this.icon.setImageDrawable(_externalOffer.getIcon());
            this.icon.setOnTouchListener(new View.OnTouchListener() { // from class: com.bee7.gamewall.dialogs.ExternalOfferDialog.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    return true;
                }
            });
        }
        if (this.closeIcon != null) {
            this.closeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.ExternalOfferDialog.2
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    ExternalOfferDialog.this.hide(false);
                }
            });
        }
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                if (this.title != null) {
                    this.title.setTypeface(typeface);
                }
                if (this.description != null) {
                    this.description.setTypeface(typeface);
                }
                if (this.downloadButton != null) {
                    this.downloadButton.setTypeface(typeface);
                }
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        if (this.title != null) {
            this.title.setText(_externalOffer.getName());
        }
        if (this.description != null && _externalOffer.getLocalizedDescription() != null) {
            this.description.setText(_externalOffer.getLocalizedDescription());
        }
        if (this.downloadButton != null && _externalOffer.getCtaText() != null) {
            this.downloadButton.setText(_externalOffer.getCtaText());
        }
    }

    public void hide(boolean forceHide) {
        if (forceHide) {
            dismiss();
        } else if (this.externalOffer == null || this.externalOffer.getOfferCallback() == null || this.externalOffer.getOfferCallback().onClose(this.externalOffer)) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        hide(false);
    }

    public View getRootView() {
        return this.offerContainer;
    }
}
