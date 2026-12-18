package com.outfit7.funnetworks.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.Analytics;
import com.outfit7.funnetworks.AppleConstantsExtended;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class RateThisAppView extends RelativeLayout implements O7DialogInterface, NonObfuscatable {
    private static final int SEND_BUTTON_DISABLED_ALPHA_VALUE = 100;
    private static final int[] STAR_IDS = {R.id.rate_star1, R.id.rate_star2, R.id.rate_star3, R.id.rate_star4, R.id.rate_star5};
    private static final String TAG = RateThisAppView.class.getSimpleName();
    private View buttonClose;
    private String currentScreen;
    private Dialog dialog;
    private boolean initialised;
    private ViewGroup mainLayout;
    private int minimumStarsForGPlay;
    private Rect padding;
    private View rateBadRatingButton;
    private EditText rateBadRatingEditText;
    private ViewGroup rateBadRatingLayout;
    private View rateButton;
    private View rateGoodRatingButton;
    private ViewGroup rateGoodRatingLayout;
    private TextView rateGoodRatingOnMarketText;
    private ViewGroup rateMainLayout;
    private int selectedStarIndex;
    private SharedPreferences settings;
    private View[] stars;
    private ViewGroup starsLayout;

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

    public RateThisAppView(Context context) {
        super(context);
        this.selectedStarIndex = -1;
        this.initialised = false;
        this.padding = new Rect();
        this.minimumStarsForGPlay = 4;
    }

    public RateThisAppView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.selectedStarIndex = -1;
        this.initialised = false;
        this.padding = new Rect();
        this.minimumStarsForGPlay = 4;
    }

    public RateThisAppView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.selectedStarIndex = -1;
        this.initialised = false;
        this.padding = new Rect();
        this.minimumStarsForGPlay = 4;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mainLayout = (ViewGroup) findViewById(R.id.o7DialogMainLayout);
        this.buttonClose = findViewById(R.id.rateButtonClose);
        this.rateMainLayout = (ViewGroup) findViewById(R.id.rateMainLayout);
        this.stars = new View[STAR_IDS.length];
        for (int i = 0; i < this.stars.length; i++) {
            this.stars[i] = findViewById(STAR_IDS[i]);
        }
        this.starsLayout = (ViewGroup) findViewById(R.id.rateMainStarLayout);
        this.rateButton = findViewById(R.id.rateMainButton);
        this.rateGoodRatingLayout = (ViewGroup) findViewById(R.id.rateGoodRatingLayout);
        this.rateGoodRatingOnMarketText = (TextView) findViewById(R.id.rateGoodRatingOnMarketText);
        this.rateGoodRatingButton = findViewById(R.id.rateGoodRatingButton);
        this.rateBadRatingLayout = (ViewGroup) findViewById(R.id.rateBadRatingLayout);
        this.rateBadRatingEditText = (EditText) findViewById(R.id.rateBadRatingEditText);
        this.rateBadRatingButton = findViewById(R.id.rateBadRatingButton);
        if (isInEditMode()) {
            this.rateButton.setVisibility(0);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.mainLayout.getBackground().getPadding(this.padding);
        int width = (((ImageView) this.stars[0]).getDrawable().getIntrinsicWidth() * this.stars.length) + this.padding.left + this.padding.right;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.max(this.mainLayout.getBackground().getIntrinsicWidth(), width), Integer.MIN_VALUE), heightMeasureSpec);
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
        String action = "close";
        if (this.currentScreen.equals(AppleConstantsExtended.kEventRate2RatingScr) && this.selectedStarIndex < -1) {
            action = AppleConstantsExtended.kEventRate2ActionRatedButClosed;
        }
        Analytics.logEvent(this.currentScreen, "action", action);
        int displayedCount = this.settings.getInt(RateThisAppDialog.PN_DISPLAYED_COUNT, 0);
        this.settings.edit().putInt(RateThisAppDialog.PN_DISPLAYED_COUNT, displayedCount + 1).putLong("rateDialogLastDisplayedTimestamp", System.currentTimeMillis()).apply();
        Util.hideSoftKeyboard(getContext(), this);
        this.dialog = null;
    }

    public void init(final Dialog dialog, String rateMarketMessage) {
        this.dialog = dialog;
        this.currentScreen = AppleConstantsExtended.kEventRate2RatingScr;
        this.settings = Util.getGridSharedPreferences(getContext());
        this.buttonClose.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppView.1
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                dialog.dismiss();
            }
        });
        this.starsLayout.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                Rect drawRect = new Rect();
                v.getDrawingRect(drawRect);
                if (drawRect.contains((int) event.getX(), (int) event.getY())) {
                    RateThisAppView.this.selectStars((int) ((event.getX() / v.getWidth()) * RateThisAppView.this.stars.length));
                    return true;
                }
                return true;
            }
        });
        this.rateButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppView.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                RateThisAppView.this.onRateButtonPressed();
            }
        });
        this.rateGoodRatingOnMarketText.setText(rateMarketMessage);
        this.rateGoodRatingButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppView.4
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                RateThisAppView.this.rateOnMarket();
                if (dialog != null) {
                    dialog.dismiss();
                }
            }
        });
        this.rateBadRatingEditText.addTextChangedListener(new TextWatcher() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppView.5
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                if (s.toString().trim().length() > 0) {
                    RateThisAppView.this.rateBadRatingButton.getBackground().setAlpha(255);
                    RateThisAppView.this.rateBadRatingButton.setEnabled(true);
                } else {
                    RateThisAppView.this.rateBadRatingButton.getBackground().setAlpha(100);
                    RateThisAppView.this.rateBadRatingButton.setEnabled(false);
                }
            }
        });
        this.rateBadRatingButton.getBackground().setAlpha(100);
        this.rateBadRatingButton.setEnabled(false);
        this.rateBadRatingButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppView.6
            /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.funnetworks.ui.dialog.RateThisAppView$6$1] */
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                new Thread() { // from class: com.outfit7.funnetworks.ui.dialog.RateThisAppView.6.1
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            RESTClient.getString(FunNetworks.getRateUrl(FunNetworks.getBaseUrl(RateThisAppView.this.getContext()), RateThisAppView.this.selectedStarIndex + 1, RateThisAppView.this.getContext()), RateThisAppView.this.rateBadRatingEditText.getText().toString());
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }.start();
                Util.hideSoftKeyboard(RateThisAppView.this.getContext(), RateThisAppView.this.rateBadRatingEditText);
                Analytics.logEvent(AppleConstantsExtended.kEventRate2CommentScr, "action", AppleConstantsExtended.kEventRate2ActionSent);
                dialog.dismiss();
            }
        });
        this.initialised = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectStars(int starIndex) {
        this.selectedStarIndex = starIndex;
        this.rateButton.setVisibility(0);
        int i = 0;
        while (i < this.stars.length) {
            this.stars[i].setSelected(i <= starIndex);
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRateButtonPressed() {
        this.rateMainLayout.setVisibility(8);
        if (this.selectedStarIndex >= this.minimumStarsForGPlay) {
            this.rateGoodRatingLayout.setVisibility(0);
            this.currentScreen = AppleConstantsExtended.kEventRate2StoreScr;
        } else {
            this.rateBadRatingLayout.setVisibility(0);
            this.currentScreen = AppleConstantsExtended.kEventRate2CommentScr;
        }
        this.settings.edit().putInt(RateThisAppDialog.PN_DISPLAYED_COUNT, 3).putBoolean(RateThisAppDialog.PN_RATED, true).apply();
        Analytics.logEvent(AppleConstantsExtended.kEventRate2RatingScr, "action", AppleConstantsExtended.kEventRate2ActionRate, AppleConstantsExtended.kEventRate2RatingScr, Integer.valueOf(this.selectedStarIndex + 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rateOnMarket() {
        Uri marketUri = Uri.parse(getStoreUrl());
        Intent marketIntent = safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(new Intent("android.intent.action.VIEW"), marketUri);
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), marketIntent);
        Analytics.logEvent(AppleConstantsExtended.kEventRate2StoreScr, "action", AppleConstantsExtended.kEventRate2ActionRate);
    }

    public String getStoreUrl() {
        return Util.getGridSharedPreferences(getContext()).getString("rateAppUrl", null);
    }

    public boolean isInitialised() {
        return this.initialised;
    }

    public void setMinimumStarsForGPlay(int minimumStarsForGPlay) {
        this.minimumStarsForGPlay = minimumStarsForGPlay;
    }

    public boolean setTextColor(String colorRGB) {
        try {
            int color = Color.parseColor(colorRGB);
            int[] viewIds = {R.id.rateDialogTitle, R.id.rateBadRatingTitleText, R.id.rateGoodRatingOnMarketText, R.id.rateGoodRatingOnMarketTitleText};
            for (int viewId : viewIds) {
                TextView textView = (TextView) findViewById(viewId);
                textView.setTextColor(color);
            }
            return true;
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "", (Throwable) e);
            return false;
        }
    }
}
