package com.outfit7.funnetworks.ui.dialog;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public class RateThisAppDialog extends O7Dialog {
    public static final String PN_DISPLAYED_COUNT = "rateDialogDisplayedCount";
    public static final String PN_DISPLAYED_TIMESTAMP = "rateDialogLastDisplayedTimestamp";
    public static final String PN_RATED = "rateDialogRated";
    public static final long RATE_DIALOG_DISPLAY_INTERVAL = 57600000;
    public static final long RATE_DIALOG_DISPLAY_INTERVAL_DEBUG = 0;
    public static final int RATE_DIALOG_MAX_DISPLAYED_COUNT = 3;
    public static final int RATE_DIALOG_MAX_DISPLAYED_COUNT_DEBUG = 9999;
    private static final String TAG = RateThisAppDialog.class.getSimpleName();
    private String rateMarketMessage;
    private final RateThisAppView rateThisAppView;

    public RateThisAppDialog(Context context, String rateMarketMessage) {
        super((RateThisAppView) View.inflate(context, R.layout.rate_this_app, null));
        this.rateMarketMessage = rateMarketMessage;
        this.rateThisAppView = (RateThisAppView) getDialogInterface().getDialogView();
    }

    @Override // com.outfit7.funnetworks.ui.dialog.ImmersiveDialog, android.app.Dialog
    public void show() {
        if (!canShow()) {
            Logger.debug(TAG, "Can't show Rate this app dialog. At least one of the conditions is false");
            return;
        }
        if (!this.rateThisAppView.isInitialised()) {
            init();
        }
        super.show();
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7Dialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        Util.enableImmersiveMode(getOwnerActivity());
    }

    public boolean canShow() {
        if (this.rateMarketMessage == null || !Util.isOnline(getContext()) || this.rateThisAppView.getStoreUrl() == null) {
            return false;
        }
        SharedPreferences settings = Util.getGridSharedPreferences(getContext());
        int displayedCount = settings.getInt(PN_DISPLAYED_COUNT, 0);
        long lastDisplayedTs = settings.getLong("rateDialogLastDisplayedTimestamp", 0L);
        long dt = System.currentTimeMillis() - lastDisplayedTs;
        return displayedCount < 3 && dt >= RATE_DIALOG_DISPLAY_INTERVAL;
    }

    private void init() {
        this.rateThisAppView.init(this, this.rateMarketMessage);
    }

    public String getRateMarketMessage() {
        return this.rateMarketMessage;
    }

    public RateThisAppView getRateThisAppView() {
        return this.rateThisAppView;
    }
}
