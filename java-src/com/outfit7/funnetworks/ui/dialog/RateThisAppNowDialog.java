package com.outfit7.funnetworks.ui.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.view.View;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public class RateThisAppNowDialog extends O7Dialog {
    public static final String PN_CAN_DISPLAY_AGAIN = "rateDialogCanShowAgain";
    public static final String PN_DISPLAYED_TIMESTAMP = "rateDialogLastDisplayedTimestamp";
    public static final long RATE_DIALOG_DISPLAY_INTERVAL = 432000000;
    public static final long RATE_DIALOG_DISPLAY_INTERVAL_DEBUG = 0;
    private static final String TAG = RateThisAppNowDialog.class.getSimpleName();
    private OnDismissReasonListener onDismissReasonListener;
    private String rateMarketMessage;
    private final RateThisAppNowView rateThisAppNowView;

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnDismissReasonListener {
        void onDismissReason(String str);
    }

    public RateThisAppNowDialog(Context context, String rateMarketMessage) {
        super((RateThisAppNowView) View.inflate(context, R.layout.rate_this_app_now, null));
        this.rateMarketMessage = rateMarketMessage;
        this.rateThisAppNowView = (RateThisAppNowView) getDialogInterface().getDialogView();
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppNowDialog.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface arg0, int keyCode, KeyEvent event) {
                if (RateThisAppNowDialog.this.onDismissReasonListener != null) {
                    RateThisAppNowDialog.this.onDismissReasonListener.onDismissReason("not-now");
                }
                if (keyCode == 4) {
                    RateThisAppNowDialog.this.dismiss();
                    return true;
                }
                return true;
            }
        });
    }

    @Override // com.outfit7.funnetworks.ui.dialog.ImmersiveDialog, android.app.Dialog
    public void show() {
        if (!canShow()) {
            Logger.debug(TAG, "Can't show Rate this app dialog. At least one of the conditions is false");
            dismiss();
        } else {
            if (!this.rateThisAppNowView.isInitialised()) {
                init();
            }
            super.show();
        }
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7Dialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    public boolean canShow() {
        if (this.rateMarketMessage == null || !Util.isOnline(getContext()) || this.rateThisAppNowView.getStoreUrl() == null) {
            return false;
        }
        SharedPreferences settings = Util.getGridSharedPreferences(getContext());
        if (!settings.getBoolean(PN_CAN_DISPLAY_AGAIN, true)) {
            return false;
        }
        long lastDisplayedTs = settings.getLong("rateDialogLastDisplayedTimestamp", 0L);
        long dt = System.currentTimeMillis() - lastDisplayedTs;
        return dt >= RATE_DIALOG_DISPLAY_INTERVAL;
    }

    private void init() {
        this.rateThisAppNowView.init(this, this.rateMarketMessage);
    }

    public String getRateMarketMessage() {
        return this.rateMarketMessage;
    }

    public RateThisAppNowView getRateThisAppView() {
        return this.rateThisAppNowView;
    }

    public void setOnDismissReasonListener(OnDismissReasonListener onDismissReasonListener) {
        this.onDismissReasonListener = onDismissReasonListener;
        this.rateThisAppNowView.setOnDismissReasonListener(onDismissReasonListener);
    }
}
