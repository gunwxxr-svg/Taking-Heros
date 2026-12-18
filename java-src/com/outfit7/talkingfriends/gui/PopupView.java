package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.util.Util;

/* JADX INFO: loaded from: classes4.dex */
public class PopupView extends RelativeLayout {
    private static float mag = 1.7f;
    private TextView amount;
    private LinearLayout amountTextWrapper;
    private int bgnd;
    private boolean canRunDelayedCode;
    private Typeface customFont;
    private long delayInterval;
    private Runnable delayedCode;
    private TextView foodText;
    private int h;
    private boolean hasAmount;
    private ImageView popupAppIcon;
    private ImageView popupBgnd;
    private PopupViewLinearLayout popupBubbleLayout;
    private TextView popupFreeText;
    private LinearLayout popupFreeTextLayout;
    private ImageView rewardIcon;
    private UiStateManager stateManager;
    private UiAction uiActionClose;
    private int w;

    public boolean isHasAmount() {
        return this.hasAmount;
    }

    public void setHasAmount(boolean hasAmount) {
        this.hasAmount = hasAmount;
    }

    public PopupView(Context context) {
        super(context);
        this.bgnd = R.drawable.bubblebig;
    }

    public PopupView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.bgnd = R.drawable.bubblebig;
    }

    public PopupView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.bgnd = R.drawable.bubblebig;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
        if (!isInEditMode()) {
        }
    }

    protected void init() {
        setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.PopupView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (PopupView.this.stateManager != null && PopupView.this.uiActionClose != null) {
                    PopupView.this.stateManager.fireAction(PopupView.this.uiActionClose);
                }
            }
        });
        this.popupBubbleLayout = (PopupViewLinearLayout) findViewById(R.id.popupBubbleLayout);
        this.popupFreeText = (TextView) findViewById(R.id.popupFreeText);
        this.popupFreeTextLayout = (LinearLayout) findViewById(R.id.popupFreeTextLayout);
        this.amount = (TextView) findViewById(R.id.popupAmount);
        this.rewardIcon = (ImageView) findViewById(R.id.rewardIcon);
        this.amountTextWrapper = (LinearLayout) findViewById(R.id.popupAmountWrapper);
        this.popupAppIcon = (ImageView) findViewById(R.id.popupAppIcon);
        this.popupBgnd = (ImageView) findViewById(R.id.popupBubbleBgnd);
        this.foodText = (TextView) findViewById(R.id.foodTextView);
    }

    public void showRewardView(boolean free, Bitmap appIcon) {
        if (free || appIcon != null) {
            this.popupBubbleLayout.setVisibility(0);
            if (appIcon != null) {
                this.popupAppIcon.setVisibility(0);
                this.popupAppIcon.setImageBitmap(appIcon);
                this.popupFreeText.setVisibility(8);
            } else {
                this.popupAppIcon.setVisibility(8);
                this.popupFreeText.setVisibility(0);
            }
            if (!isHasAmount()) {
                this.amountTextWrapper.setVisibility(8);
                return;
            }
            return;
        }
        this.popupBubbleLayout.setVisibility(0);
        this.popupFreeTextLayout.setVisibility(8);
        this.popupAppIcon.setVisibility(8);
        if (!isHasAmount()) {
            this.amountTextWrapper.setVisibility(8);
        }
    }

    public void hideView() {
        setVisibility(8);
    }

    public void setCustomFont(String pathToFont) {
        this.customFont = Typeface.createFromAsset(TalkingFriendsApplication.getMainActivity().getAssets(), pathToFont);
        this.popupFreeText.setTypeface(this.customFont);
        this.amount.setTypeface(this.customFont);
    }

    public void setCustomTypeface(Typeface tf) {
        this.popupFreeText.setTypeface(tf);
        this.amount.setTypeface(tf);
    }

    public void setCustomFont(String pathToFirstFont, String pathToSecondFont) {
        Typeface extraBoldTypeface = Util.getFont(pathToFirstFont, getContext().getAssets());
        Typeface semiBoldTypeface = Util.getFont(pathToSecondFont, getContext().getAssets());
        if (extraBoldTypeface != null) {
            this.amount.setTypeface(extraBoldTypeface);
            this.popupFreeText.setTypeface(semiBoldTypeface);
            this.foodText.setTypeface(semiBoldTypeface);
        }
    }

    public void setFreeText(String freeText) {
        this.popupFreeText.setText(freeText);
    }

    public void setRewardAmount(String amountText) {
        if (amountText == null) {
            setHasAmount(false);
        } else {
            setHasAmount(true);
        }
        this.amount.setText(amountText);
    }

    public void setRewardIcon(int rewardIcon) {
        this.rewardIcon.setImageDrawable(TalkingFriendsApplication.getMainActivity().getResources().getDrawable(rewardIcon));
    }

    public void setCustomBackground(int background) {
        this.bgnd = background;
    }

    public UiStateManager getStateManager() {
        return this.stateManager;
    }

    public void setStateManager(UiStateManager stateManager) {
        this.stateManager = stateManager;
    }

    public UiAction getUiActionClose() {
        return this.uiActionClose;
    }

    public void setUiActionClose(UiAction uiActionClose) {
        this.uiActionClose = uiActionClose;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        Logger.debug("==1220==", "onWindowFocusChanged = %s", (Object) Boolean.valueOf(hasFocus));
        this.canRunDelayedCode = hasFocus;
        scheduleDelayedExecution();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Logger.debug("==1220==", "onAttachedToWindow = " + hasWindowFocus());
        this.canRunDelayedCode = hasWindowFocus();
        scheduleDelayedExecution();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    private synchronized void scheduleDelayedExecution() {
        if (this.delayInterval != 0 && this.delayedCode != null && isShown() && this.canRunDelayedCode) {
            postDelayed(this.delayedCode, this.delayInterval);
            this.delayInterval = 0L;
            this.delayedCode = null;
        }
    }

    public void scheduleWhenVisible(Runnable r, long delay) {
        this.delayedCode = r;
        this.delayInterval = delay;
        scheduleDelayedExecution();
    }

    void setupBgnd(int w, int h) {
        int w2;
        int h2;
        if (this.popupBgnd.getWidth() != w) {
            if (this.popupAppIcon.getVisibility() == 8) {
                h = (int) (((double) h) * 1.5d);
            }
            Drawable bd = getResources().getDrawable(this.bgnd);
            int bw = bd.getIntrinsicWidth();
            int bh = bd.getIntrinsicHeight();
            float q = bw / bh;
            float r = w / h;
            if (q >= r) {
                h2 = (int) (h * mag);
                w2 = (int) (h2 * q);
            } else {
                w2 = (int) (w * mag);
                h2 = (int) (w2 / q);
            }
            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(w2, h2);
            lp.addRule(13);
            this.popupBgnd.setLayoutParams(lp);
            this.popupBgnd.setScaleType(ImageView.ScaleType.FIT_XY);
            this.popupBgnd.setImageDrawable(bd);
        }
    }

    public void setSmallerTextForUnlimited() {
        this.amount.setTextSize(0, getContext().getResources().getDimension(R.dimen.style_big_text_size));
        this.foodText.setTextSize(0, getContext().getResources().getDimension(R.dimen.style_big_text_size));
        this.popupFreeText.setTextSize(0, getContext().getResources().getDimension(R.dimen.style_medium_text));
    }
}
