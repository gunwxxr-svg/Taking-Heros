package com.outfit7.funnetworks.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class RateThisAppNowView extends RelativeLayout implements O7DialogInterface, NonObfuscatable {
    private Dialog dialog;
    private boolean initialised;
    private ViewGroup mainLayout;
    private TextView notLikeItButton;
    private TextView notNowButton;
    private RateThisAppNowDialog.OnDismissReasonListener onDismissReasonListener;
    private TextView rateItNowButton;
    private SharedPreferences settings;
    private TextView titleText;

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    public RateThisAppNowView(Context context) {
        super(context);
        this.initialised = false;
    }

    public RateThisAppNowView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.initialised = false;
    }

    public RateThisAppNowView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.initialised = false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mainLayout = (ViewGroup) findViewById(R.id.rateNowMainLayout);
        this.titleText = (TextView) this.mainLayout.findViewById(R.id.rateItNowTitleText);
        this.rateItNowButton = (TextView) this.mainLayout.findViewById(R.id.rateItNowButton);
        this.notNowButton = (TextView) this.mainLayout.findViewById(R.id.notNowButton);
        this.notLikeItButton = (TextView) this.mainLayout.findViewById(R.id.notLikeButton);
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7DialogInterface
    public View getDialogView() {
        return this;
    }

    @Override // android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        this.dialog = null;
    }

    public void init(final Dialog dialog, String rateMarketMessage) {
        this.settings = Util.getGridSharedPreferences(getContext());
        Typeface extraBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
        Typeface semiBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
        if (extraBoldTypeface != null) {
            this.titleText.setTypeface(semiBoldTypeface);
            this.rateItNowButton.setText(this.rateItNowButton.getText().toString().toUpperCase());
            this.notNowButton.setText(this.notNowButton.getText().toString().toUpperCase());
            this.notLikeItButton.setText(this.notLikeItButton.getText().toString().toUpperCase());
            this.rateItNowButton.setTypeface(extraBoldTypeface);
            this.notNowButton.setTypeface(extraBoldTypeface);
            this.notLikeItButton.setTypeface(extraBoldTypeface);
        }
        this.rateItNowButton.setBackgroundDrawable(Util.displayNinePatch(getResources().getIdentifier(getContext().getString(R.string.rate_this_app_now_light_button_background), "drawable", getContext().getPackageName()), getContext()));
        this.notNowButton.setBackgroundDrawable(Util.displayNinePatch(getResources().getIdentifier(getContext().getString(R.string.rate_this_app_now_dark_button_background), "drawable", getContext().getPackageName()), getContext()));
        this.notLikeItButton.setBackgroundDrawable(Util.displayNinePatch(getResources().getIdentifier(getContext().getString(R.string.rate_this_app_now_dark_button_background), "drawable", getContext().getPackageName()), getContext()));
        this.rateItNowButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppNowView.1
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (RateThisAppNowView.this.onDismissReasonListener != null) {
                    RateThisAppNowView.this.onDismissReasonListener.onDismissReason("rate-it");
                }
                RateThisAppNowView.this.rateOnMarket();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
        this.notNowButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppNowView.2
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (RateThisAppNowView.this.onDismissReasonListener != null) {
                    RateThisAppNowView.this.onDismissReasonListener.onDismissReason("not-now");
                }
                RateThisAppNowView.this.settings.edit().putLong("rateDialogLastDisplayedTimestamp", System.currentTimeMillis()).apply();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
        this.notLikeItButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppNowView.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (RateThisAppNowView.this.onDismissReasonListener != null) {
                    RateThisAppNowView.this.onDismissReasonListener.onDismissReason("dont-like");
                }
                if (dialog != null) {
                    RateThisAppNowView.this.neverShowAgain();
                    dialog.dismiss();
                }
            }
        });
        this.initialised = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rateOnMarket() {
        Uri marketUri = Uri.parse(getStoreUrl());
        Intent marketIntent = safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(new Intent("android.intent.action.VIEW"), marketUri);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), marketIntent);
        neverShowAgain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void neverShowAgain() {
        this.settings.edit().putBoolean(RateThisAppNowDialog.PN_CAN_DISPLAY_AGAIN, false).apply();
    }

    public String getStoreUrl() {
        return Util.getGridSharedPreferences(getContext()).getString("rateAppUrl", null);
    }

    public boolean isInitialised() {
        return this.initialised;
    }

    public void setOnDismissReasonListener(RateThisAppNowDialog.OnDismissReasonListener onDismissReasonListener) {
        this.onDismissReasonListener = onDismissReasonListener;
    }
}
