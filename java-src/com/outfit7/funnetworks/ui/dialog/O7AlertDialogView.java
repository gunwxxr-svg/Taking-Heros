package com.outfit7.funnetworks.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;

/* JADX INFO: loaded from: classes.dex */
public class O7AlertDialogView extends RelativeLayout implements O7DialogInterface {
    private static final String TAG = "O7AlertDialogView";
    protected ImageView bottomSeparatorLine;
    protected ImageView buttonClose;
    protected TextView buttonNegative;
    protected TextView buttonNeutral;
    protected TextView buttonPositive;
    protected Typeface customFont;
    private Dialog dialog;
    private Drawable drawable;
    protected ImageView icon;
    private boolean initialised;
    protected LinearLayout mainLayout;
    protected TextView message;
    protected ImageView middleSeparator;
    private OnCloseButtonListener onCloseButtonListener;
    private OnNegativeButtonListener onNegativeButtonListener;
    private OnNeutralButtonListener onNeutralButtonListener;
    private OnPositiveButtonListener onPositiveButtonListener;
    protected View separatorLine;
    protected ProgressBar spinner;
    protected TextView title;

    /* JADX INFO: loaded from: classes5.dex */
    public interface OnCloseButtonListener {
        void onCloseButton(Dialog dialog);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnNegativeButtonListener {
        void onNegativeButton(Dialog dialog);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public interface OnNeutralButtonListener {
        void onNeutralButton(Dialog dialog);
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnPositiveButtonListener {
        void onPositiveButton(Dialog dialog);
    }

    public O7AlertDialogView(Context context) {
        super(context);
        this.initialised = false;
    }

    public O7AlertDialogView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.initialised = false;
    }

    public O7AlertDialogView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.initialised = false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mainLayout = (LinearLayout) findViewById(R.id.o7DialogMainLayout);
        this.title = (TextView) findViewById(R.id.o7DialogTitle);
        this.message = (TextView) findViewById(R.id.o7DialogMessage);
        this.icon = (ImageView) findViewById(R.id.o7DialogMessageIcon);
        this.separatorLine = findViewById(R.id.o7DialogSeparatorLine);
        this.bottomSeparatorLine = (ImageView) findViewById(R.id.o7DialogBottomSeparatorLine);
        this.spinner = (ProgressBar) findViewById(R.id.o7DialogProgressBarSpinner);
        this.middleSeparator = (ImageView) findViewById(R.id.O7AlertDialogMiddleSeparator);
        this.buttonPositive = (TextView) findViewById(R.id.o7DialogButtonPositive);
        this.buttonNeutral = (TextView) findViewById(R.id.o7DialogButtonNeutral);
        this.buttonNegative = (TextView) findViewById(R.id.o7DialogButtonNegative);
        this.buttonClose = (ImageView) findViewById(R.id.o7DialogButtonClose);
        this.buttonPositive.setVisibility(8);
        this.buttonPositive.setText(this.buttonPositive.getText().toString().toUpperCase());
        this.buttonNeutral.setVisibility(8);
        this.buttonNeutral.setText(this.buttonNeutral.getText().toString().toUpperCase());
        this.buttonNegative.setVisibility(8);
        this.buttonNegative.setText(this.buttonNegative.getText().toString().toUpperCase());
        this.buttonClose.setVisibility(8);
        this.drawable = this.title.getCompoundDrawables()[2];
        if (isInEditMode()) {
            setTitle("TTitle");
            setMessage("MMessage");
            this.buttonNeutral.setVisibility(0);
            showButtonClose(true);
        } else {
            setTitle((CharSequence) null);
            setMessage((CharSequence) null);
            this.customFont = Util.loadCustomFont(getContext().getString(R.string.O7DialogPathToCustomFont), getContext().getAssets());
        }
        if (this.customFont != null) {
            this.title.setTypeface(this.customFont);
            this.buttonPositive.setTypeface(this.customFont);
            this.buttonNeutral.setTypeface(this.customFont);
            this.buttonNegative.setTypeface(this.customFont);
        }
        Typeface semiBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
        Typeface extraBoldTypeface = Util.loadCustomFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
        if (semiBoldTypeface != null) {
            this.title.setTypeface(extraBoldTypeface);
            this.message.setTypeface(semiBoldTypeface);
            this.buttonPositive.setTypeface(extraBoldTypeface);
            this.buttonNegative.setTypeface(extraBoldTypeface);
            this.buttonNeutral.setTypeface(extraBoldTypeface);
            ViewGroup.LayoutParams params = this.mainLayout.getLayoutParams();
            params.width = this.mainLayout.getBackground().getIntrinsicWidth();
            this.mainLayout.setLayoutParams(params);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (getBackground() != null) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.mainLayout.getBackground().getIntrinsicWidth(), Integer.MIN_VALUE), heightMeasureSpec);
        }
    }

    @Override // android.content.DialogInterface
    public void cancel() {
    }

    @Override // android.content.DialogInterface
    public void dismiss() {
        destroyView();
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7DialogInterface
    public View getDialogView() {
        return this;
    }

    public void init(Dialog dialog) {
        boolean z = true;
        this.dialog = dialog;
        if (this.onPositiveButtonListener != null) {
            Bitmap bmp = Util.drawableToBitmap(this.buttonPositive.getBackground());
            BitmapDrawable d = new BitmapDrawable(getResources(), bmp);
            this.buttonPositive.setBackgroundDrawable(d);
            this.buttonPositive.setOnTouchListener(new ButtonOnActionTouchListener(z) { // from class: com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.1
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    if (O7AlertDialogView.this.onPositiveButtonListener != null && O7AlertDialogView.this.dialog != null) {
                        O7AlertDialogView.this.onPositiveButtonListener.onPositiveButton(O7AlertDialogView.this.dialog);
                    }
                }
            });
            this.buttonPositive.setVisibility(0);
        }
        if (this.onNeutralButtonListener != null) {
            Bitmap bmp2 = Util.drawableToBitmap(this.buttonNeutral.getBackground());
            BitmapDrawable d2 = new BitmapDrawable(getResources(), bmp2);
            this.buttonNeutral.setBackgroundDrawable(d2);
            this.buttonNeutral.setOnTouchListener(new ButtonOnActionTouchListener(z) { // from class: com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.2
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    if (O7AlertDialogView.this.onNeutralButtonListener != null && O7AlertDialogView.this.dialog != null) {
                        O7AlertDialogView.this.onNeutralButtonListener.onNeutralButton(O7AlertDialogView.this.dialog);
                    }
                }
            });
            this.buttonNeutral.setVisibility(0);
        }
        if (this.onNegativeButtonListener != null) {
            Bitmap bmp3 = Util.drawableToBitmap(this.buttonNegative.getBackground());
            BitmapDrawable d3 = new BitmapDrawable(getResources(), bmp3);
            this.buttonNegative.setBackgroundDrawable(d3);
            this.buttonNegative.setOnTouchListener(new ButtonOnActionTouchListener(z) { // from class: com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.3
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    if (O7AlertDialogView.this.onNegativeButtonListener != null && O7AlertDialogView.this.dialog != null) {
                        O7AlertDialogView.this.onNegativeButtonListener.onNegativeButton(O7AlertDialogView.this.dialog);
                    }
                }
            });
            this.buttonNegative.setVisibility(0);
        }
        if (this.onCloseButtonListener != null) {
            this.buttonClose.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.ui.dialog.O7AlertDialogView.4
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    if (O7AlertDialogView.this.onCloseButtonListener != null && O7AlertDialogView.this.dialog != null) {
                        O7AlertDialogView.this.onCloseButtonListener.onCloseButton(O7AlertDialogView.this.dialog);
                    }
                }
            });
            this.buttonClose.setVisibility(0);
        }
        int buttonNeutralId = (String.valueOf(this.buttonNeutral.getText()).equals(getContext().getString(R.string.dialog_watch_another)) && GridManager.shouldShowAdLabel(getContext())) ? R.string.rate_this_app_now_light_button_background_ad : R.string.rate_this_app_now_light_button_background;
        String buttonNeutralBackground = getResources().getString(buttonNeutralId);
        this.buttonNeutral.setBackgroundDrawable(Util.displayNinePatch(getResources().getIdentifier(buttonNeutralBackground, "drawable", getContext().getPackageName()), getContext()));
        this.initialised = true;
        if (Build.VERSION.SDK_INT <= 18) {
            this.buttonNeutral.setBackgroundDrawable(Util.displayNinePatch(R.drawable.gray_btn, getContext(), new Rect(Util.dpToPx(getContext(), (int) getResources().getDimension(R.dimen.padding_9patch_api_18_and_lower)), Util.dpToPx(getContext(), (int) getResources().getDimension(R.dimen.padding_9patch_api_18_and_lower)), Util.dpToPx(getContext(), (int) getResources().getDimension(R.dimen.padding_9patch_api_18_and_lower)), Util.dpToPx(getContext(), (int) getResources().getDimension(R.dimen.padding_9patch_api_18_and_lower)))));
        }
    }

    public void destroyView() {
        this.onPositiveButtonListener = null;
        this.onNeutralButtonListener = null;
        this.onNegativeButtonListener = null;
        this.onCloseButtonListener = null;
        this.dialog = null;
        this.initialised = false;
    }

    public void setTitle(int titleId) {
        setTitle(getResources().getText(titleId));
    }

    public void setTitle(CharSequence title) {
        setTitle(title, false);
    }

    public void setTitle(CharSequence title, boolean showGC) {
        this.title.setText(title);
        if (!showGC) {
            this.title.setCompoundDrawables(null, null, null, null);
        } else {
            this.title.setCompoundDrawables(null, null, this.drawable, null);
        }
        if (title != null) {
            this.title.setVisibility(0);
            this.separatorLine.setVisibility(0);
        } else {
            this.title.setVisibility(8);
            this.separatorLine.setVisibility(8);
        }
        if (title == null || title.length() == 0) {
            this.mainLayout.setBackground(getResources().getDrawable(getResources().getIdentifier(getResources().getString(R.string.title_without_header), "drawable", getContext().getPackageName())));
        } else {
            this.mainLayout.setBackground(getResources().getDrawable(getResources().getIdentifier(getResources().getString(R.string.title_with_header), "drawable", getContext().getPackageName())));
        }
    }

    public boolean setTitleColor(String colorRGB) {
        return setTextViewColor(this.title, colorRGB);
    }

    public void setMessage(int messageId) {
        setMessage(getResources().getText(messageId));
    }

    public void setMessage(CharSequence message) {
        this.message.setText(message);
        if (message != null) {
            this.message.setVisibility(0);
        } else {
            this.message.setVisibility(8);
        }
    }

    public boolean setMessageColor(String colorRGB) {
        return setTextViewColor(this.message, colorRGB);
    }

    public void setIcon(String iconName) {
        int iconId = getResources().getIdentifier(iconName, "drawable", getContext().getPackageName());
        setIcon(iconId);
    }

    public void setIcon(int iconId) {
        setIcon(iconId, true);
    }

    public void setIcon(int iconId, boolean applyPadding) {
        if (iconId != 0) {
            BitmapFactory.Options dimensions = new BitmapFactory.Options();
            dimensions.inJustDecodeBounds = true;
            BitmapFactory.decodeResource(getResources(), iconId, dimensions);
            int height = 0;
            if (applyPadding) {
                if (getResources().getDisplayMetrics().density > 1.0d) {
                    height = dimensions.outHeight / 2;
                } else {
                    height = dimensions.outHeight / 4;
                }
            }
            this.icon.setImageDrawable(getResources().getDrawable(iconId));
            this.icon.setPadding(0, height, 0, height);
            this.icon.setVisibility(0);
            return;
        }
        this.icon.setVisibility(8);
    }

    public void setIconWithoutPadding(String iconName) {
        int iconId = getResources().getIdentifier(iconName, "drawable", getContext().getPackageName());
        if (iconId != 0) {
            this.icon.setImageDrawable(getResources().getDrawable(iconId));
            this.icon.setVisibility(0);
        } else {
            this.icon.setVisibility(8);
        }
    }

    public void showButtonClose(boolean show) {
        if (show) {
            this.buttonClose.setVisibility(0);
        } else {
            this.buttonClose.setVisibility(8);
        }
    }

    public OnPositiveButtonListener getOnPositiveButtonListener() {
        return this.onPositiveButtonListener;
    }

    public void setOnPositiveButtonListener(OnPositiveButtonListener onPositiveButtonListener) {
        this.onPositiveButtonListener = onPositiveButtonListener;
    }

    public OnNeutralButtonListener getOnNeutralButtonListener() {
        return this.onNeutralButtonListener;
    }

    public void setOnNeutralButtonListener(OnNeutralButtonListener onNeutralButtonListener) {
        this.onNeutralButtonListener = onNeutralButtonListener;
    }

    public OnNegativeButtonListener getOnNegativeButtonListener() {
        return this.onNegativeButtonListener;
    }

    public void setOnNegativeButtonListener(OnNegativeButtonListener onNegativeButtonListener) {
        this.onNegativeButtonListener = onNegativeButtonListener;
    }

    public OnCloseButtonListener getOnCloseButtonListener() {
        return this.onCloseButtonListener;
    }

    public void setOnCloseButtonListener(OnCloseButtonListener onCloseButtonListener) {
        this.onCloseButtonListener = onCloseButtonListener;
    }

    public boolean isInitialised() {
        return this.initialised;
    }

    public TextView getButtonPositive() {
        return this.buttonPositive;
    }

    public TextView getButtonNeutral() {
        return this.buttonNeutral;
    }

    public TextView getButtonNegative() {
        return this.buttonNegative;
    }

    boolean setTextViewColor(TextView textView, String colorRGB) {
        try {
            textView.setTextColor(Color.parseColor(colorRGB));
            return true;
        } catch (Exception e) {
            Logger.error(TAG, "", (Throwable) e);
            return false;
        }
    }

    public TextView getTitleView() {
        return this.title;
    }

    public void setTitleTypeface(Typeface typeface) {
        this.title.setTypeface(typeface);
    }

    public TextView getMessageView() {
        return this.message;
    }

    public void setDialogBackground(Drawable dwb) {
        this.mainLayout.setBackgroundDrawable(dwb);
    }

    public void setMessagePadding(int left, int top, int right, int bottom) {
        this.message.setPadding(Util.dpToPx(getContext(), left), Util.dpToPx(getContext(), top), Util.dpToPx(getContext(), right), Util.dpToPx(getContext(), bottom));
    }

    public void setMessageTextSize(float textSize) {
        this.message.setTextSize(0, textSize);
    }

    public void showBottomSeparator() {
        this.bottomSeparatorLine.setVisibility(0);
    }

    public void setButtonNeutralText(String text) {
        this.middleSeparator.setVisibility(8);
        if (text != null) {
            this.buttonNeutral.setText(text.toString().toUpperCase());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            this.buttonNeutral.setLayoutParams(layoutParams);
        }
    }

    public void setButtonNeutralColor(String colorRGB) {
        try {
            this.buttonNeutral.setTextColor(Color.parseColor(colorRGB));
        } catch (Exception e) {
            Logger.error(TAG, "", (Throwable) e);
        }
    }

    public ImageView getButtonClose() {
        return this.buttonClose;
    }

    public void setSpinner(int action) {
        this.middleSeparator.setVisibility(8);
        switch (action) {
            case 0:
                this.spinner.setVisibility(0);
                this.buttonNeutral.setVisibility(8);
                break;
            case 1:
                this.spinner.setVisibility(8);
                this.buttonNeutral.setVisibility(0);
                break;
            case 2:
                this.spinner.setVisibility(8);
                this.buttonNeutral.setVisibility(0);
                this.buttonNeutral.getBackground().setColorFilter(new PorterDuffColorFilter(1728053247, PorterDuff.Mode.MULTIPLY));
                this.buttonNeutral.getTextColors().withAlpha(102);
                this.buttonNeutral.setEnabled(false);
                this.buttonNeutral.setClickable(false);
                break;
        }
    }

    public ProgressBar getSpinner() {
        return this.spinner;
    }
}
