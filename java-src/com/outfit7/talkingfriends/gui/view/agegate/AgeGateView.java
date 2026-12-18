package com.outfit7.talkingfriends.gui.view.agegate;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryEvent;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.dialog.O7DialogInterface;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.gui.NumberPicker;
import com.outfit7.talkingfriends.gui.view.infowebview.InfoWebWebView;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.util.Util;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public class AgeGateView extends RelativeLayout implements O7DialogInterface {
    private static final int DEFAULT_AGE_GATE_VALUE = 1969;
    private TextView O7DialogAgeGateDialogTitle;
    private View ageGateLayout;
    private ViewGroup ageScreen;
    private TextView agegateWebLinkPrivacyPolicy;
    private View buttonClose;
    private View buttonGallery;
    private Button buttonOk;
    private View buttonRingtone;
    protected Typeface customFont;
    private ColorFilter disabledButtonColorFilter;
    Typeface extraBoldTypeface;
    private int filterColour;
    private boolean initialised;
    private ViewGroup notAvailable;
    private TextView notAvailableText;
    private NumberPicker numberPicker;
    private boolean shouldUseColorFilter;
    private boolean showRingtoneButton;
    private UiStateManager uiStateManager;

    public AgeGateView(Context context) {
        super(context);
        this.shouldUseColorFilter = false;
        this.initialised = false;
        this.showRingtoneButton = true;
    }

    public AgeGateView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.shouldUseColorFilter = false;
        this.initialised = false;
        this.showRingtoneButton = true;
    }

    public AgeGateView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.shouldUseColorFilter = false;
        this.initialised = false;
        this.showRingtoneButton = true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.extraBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
        Typeface semiBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
        Typeface boldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_bold_typeface), getContext().getAssets());
        this.buttonClose = findViewById(R.id.sharingAgeScreeningButtonClose);
        this.ageGateLayout = findViewById(R.id.sharingAgeGateLayout);
        this.ageScreen = (ViewGroup) findViewById(R.id.sharingAgeScreeningAgeScreen);
        this.numberPicker = (NumberPicker) findViewById(R.id.sharingAgeScreeningPicker);
        this.buttonOk = (Button) findViewById(R.id.sharingAgeScreeningButtonOk);
        this.agegateWebLinkPrivacyPolicy = (TextView) findViewById(R.id.agegateWebLinkPrivacyPolicy);
        this.O7DialogAgeGateDialogTitle = (TextView) findViewById(R.id.O7DialogAgeGateDialogTitle);
        this.notAvailable = (ViewGroup) findViewById(R.id.sharingAgeScreeningNotAvailable);
        this.notAvailableText = (TextView) findViewById(R.id.sharingAgeScreeningNotAvailableText);
        this.buttonGallery = findViewById(R.id.sharingAgeScreeningNotAvailableButtonGallery);
        this.buttonRingtone = findViewById(R.id.sharingAgeScreeningNotAvailableButtonRingtone);
        if (this.extraBoldTypeface != null) {
            this.O7DialogAgeGateDialogTitle.setTypeface(semiBoldTypeface);
            this.agegateWebLinkPrivacyPolicy.setTypeface(boldTypeface);
            this.buttonOk.setTypeface(this.extraBoldTypeface);
            this.numberPicker.setSelectorTypeface(semiBoldTypeface);
            this.numberPicker.setSelectorWheelItemCount(5);
        }
        if (isInEditMode()) {
            showAgeScreeningView();
        } else if (this.agegateWebLinkPrivacyPolicy != null) {
            if (TalkingFriendsApplication.getSettings().isChina()) {
                this.agegateWebLinkPrivacyPolicy.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        AgeGateView.this.handleChinaPrivacyPolicy();
                    }
                });
            } else if (com.outfit7.funnetworks.util.Util.isOnline(getContext())) {
                this.agegateWebLinkPrivacyPolicy.setMovementMethod(LinkMovementMethod.getInstance());
                this.agegateWebLinkPrivacyPolicy.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        AgeGateView.this.sendEvent();
                    }
                });
            } else {
                this.agegateWebLinkPrivacyPolicy.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View v) {
                        ((MainProxy) AgeGateView.this.getContext()).checkAndOpenDialog(-9);
                    }
                });
            }
        }
        this.disabledButtonColorFilter = new PorterDuffColorFilter(-1997475600, PorterDuff.Mode.MULTIPLY);
        this.buttonOk.getBackground().setColorFilter(this.disabledButtonColorFilter);
        this.buttonOk.getTextColors().withAlpha((this.filterColour & (-16777216)) >> 24);
        this.buttonOk.setEnabled(false);
        this.numberPicker.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.4
            @Override // com.outfit7.talkingfriends.gui.NumberPicker.OnValueChangeListener
            public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                if (picker.getDisplayedValues()[newVal].equals("--")) {
                    AgeGateView.this.buttonOk.getBackground().setColorFilter(AgeGateView.this.disabledButtonColorFilter);
                    AgeGateView.this.buttonOk.getTextColors().withAlpha((AgeGateView.this.filterColour & (-16777216)) >> 24);
                    AgeGateView.this.buttonOk.setEnabled(false);
                } else {
                    AgeGateView.this.buttonOk.getBackground().setColorFilter(null);
                    AgeGateView.this.buttonOk.getTextColors().withAlpha(255);
                    AgeGateView.this.buttonOk.setEnabled(true);
                }
            }
        });
        if (!isInEditMode()) {
            this.customFont = com.outfit7.funnetworks.util.Util.loadCustomFont(getContext().getString(R.string.O7DialogPathToCustomFont), getContext().getAssets());
        }
        if (this.customFont != null) {
            this.buttonOk.setTypeface(this.customFont);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent() {
        BigQueryEvent.Builder bqEvent = new BigQueryEvent.Builder("app-features", BigQueryCommonEventParams.EventId.AgeGatePrivacyPolicyClick);
        GridManager.getBigQueryTracker().addEvent(bqEvent.build(getContext()), true);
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
        closeView();
    }

    public void init(UiStateManager stateManager) {
        this.uiStateManager = stateManager;
        if (this.extraBoldTypeface != null) {
            ViewGroup.LayoutParams params = this.ageGateLayout.getLayoutParams();
            params.width = this.ageGateLayout.getBackground().getIntrinsicWidth();
            this.ageGateLayout.setLayoutParams(params);
        }
        setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.5
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
        showAgeScreeningView();
        this.numberPicker.setMinValue(0);
        this.numberPicker.setMaxValue(101);
        String[] displayedValues = new String[(this.numberPicker.getMaxValue() - this.numberPicker.getMinValue()) + 1];
        int currYear = Calendar.getInstance().get(1);
        int blankIndex = 0;
        for (int i = 0; i < displayedValues.length; i++) {
            int y = currYear - i;
            if (y > DEFAULT_AGE_GATE_VALUE) {
                displayedValues[i] = y + "";
            } else if (y == DEFAULT_AGE_GATE_VALUE) {
                displayedValues[i] = "--";
                blankIndex = i;
            } else {
                displayedValues[i] = (y + 1) + "";
            }
        }
        this.numberPicker.setDisplayedValues(displayedValues);
        this.numberPicker.setValue(blankIndex);
        this.buttonClose.setVisibility(8);
        this.buttonOk.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.6
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                try {
                    AgeGateView.this.uiStateManager.fireAction(AgeGateAction.BUTTON_OK, Integer.valueOf(Integer.parseInt(AgeGateView.this.numberPicker.getDisplayedValues()[AgeGateView.this.numberPicker.getValue()])));
                } catch (Exception e) {
                }
            }
        });
        Bitmap bmp = com.outfit7.funnetworks.util.Util.drawableToBitmap(this.buttonGallery.getBackground());
        BitmapDrawable d = new BitmapDrawable(getResources(), bmp);
        this.buttonGallery.setBackgroundDrawable(d);
        this.buttonGallery.setOnTouchListener(new ButtonOnActionTouchListener(true) { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.7
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                AgeGateView.this.uiStateManager.fireAction(AgeGateAction.BUTTON_GALLERY);
            }
        });
        Bitmap bmp2 = com.outfit7.funnetworks.util.Util.drawableToBitmap(this.buttonRingtone.getBackground());
        BitmapDrawable d2 = new BitmapDrawable(getResources(), bmp2);
        this.buttonRingtone.setBackgroundDrawable(d2);
        if (com.outfit7.funnetworks.util.Util.hasPhoneRadio(getContext())) {
            this.showRingtoneButton = true;
            DelayedButtonOnActionTouchListener ringtoneDelayedListener = new DelayedButtonOnActionTouchListener(RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS) { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.8
                @Override // com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener
                public void onMaturePress(View v) {
                    AgeGateView.this.uiStateManager.fireAction(AgeGateAction.BUTTON_RINGTONE);
                }

                @Override // com.outfit7.funnetworks.ui.event.DelayedButtonOnActionTouchListener
                public void onPrematureRelease(View v) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(AgeGateView.this.getContext());
                    builder.setMessage(String.format(AgeGateView.this.getContext().getString(R.string.recorder_menu_audio_set_as_ringtone_hold_button), 3L));
                    builder.setNeutralButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.8.1
                        @Override // android.content.DialogInterface.OnClickListener
                        public void onClick(DialogInterface dialog, int which) {
                            dialog.dismiss();
                        }
                    });
                    builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.8.2
                        @Override // android.content.DialogInterface.OnCancelListener
                        public void onCancel(DialogInterface dialog) {
                        }
                    });
                    builder.show();
                }
            };
            this.buttonRingtone.setOnTouchListener(ringtoneDelayedListener);
        } else {
            this.showRingtoneButton = false;
            this.buttonRingtone.setVisibility(8);
        }
        this.initialised = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleChinaPrivacyPolicy() {
        final InfoWebWebView view = (InfoWebWebView) LayoutInflater.from(getContext()).inflate(R.layout.info_web_web_view, (ViewGroup) null, false);
        view.setHeaderTitle("");
        WebView webView = (WebView) view.findViewById(R.id.infoWebWebView);
        webView.setBackgroundColor(0);
        webView.setLongClickable(true);
        webView.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.9
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View v) {
                return true;
            }
        });
        if (Build.VERSION.SDK_INT >= 11) {
            webView.setLayerType(1, null);
        }
        webView.loadUrl("file:///android_asset/html/privacy.htm");
        if (view != null) {
            addView(view);
        }
        ImageView imgClose = (ImageView) findViewById(R.id.infoWebButtonClose);
        imgClose.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.agegate.AgeGateView.10
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                AgeGateView.this.removeView(view);
            }
        });
    }

    public void showAgeScreeningView() {
        this.ageScreen.setVisibility(0);
        this.notAvailable.setVisibility(8);
    }

    public void showImageNotAvailableView() {
        this.ageScreen.setVisibility(8);
        this.notAvailableText.setText(R.string.sharing_not_available_image);
        this.buttonRingtone.setVisibility(8);
        this.notAvailable.setVisibility(0);
    }

    public void showVideoNotAvailableView() {
        this.ageScreen.setVisibility(8);
        this.notAvailableText.setText(R.string.sharing_not_available_video);
        this.notAvailable.setVisibility(0);
        if (this.showRingtoneButton) {
            this.buttonRingtone.setVisibility(0);
        }
    }

    public void closeView() {
        setVisibility(8);
        this.uiStateManager = null;
    }

    public boolean isInitialised() {
        return this.initialised;
    }

    public void setFilterColour(int filterColour) {
        this.filterColour = filterColour;
        this.shouldUseColorFilter = true;
    }
}
