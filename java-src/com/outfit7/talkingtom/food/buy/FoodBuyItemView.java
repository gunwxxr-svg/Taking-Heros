package com.outfit7.talkingtom.food.buy;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.ui.event.ActivateListener;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.talkingtom.R;
import com.outfit7.talkingtom.food.FoodPack;
import com.outfit7.util.Util;
import java.text.NumberFormat;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class FoodBuyItemView extends RelativeLayout implements ActivateListener {
    private ImageView adLabel;
    private TextView amountText;
    private FoodBuyItem buyItem;
    private TextView captionText;
    private TextView foodText;
    private ImageView icon;
    private boolean init;
    private TextView priceText;
    private ProgressBar spinner;

    public FoodBuyItemView(Context context) {
        super(context);
        this.init = false;
    }

    public FoodBuyItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.init = false;
    }

    public FoodBuyItemView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.init = false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            init(null);
        }
    }

    public void init(final UiStateManager stateManager) {
        boolean z = true;
        if (!this.init) {
            this.init = true;
            this.icon = (ImageView) findViewById(R.id.foodBuyItemIcon);
            this.priceText = (TextView) findViewById(R.id.foodBuyItemPrice);
            this.amountText = (TextView) findViewById(R.id.foodBuyItemNumber);
            this.captionText = (TextView) findViewById(R.id.foodBuyItemCaption);
            this.foodText = (TextView) findViewById(R.id.foodBuyItemFoodTextView);
            this.spinner = (ProgressBar) findViewById(R.id.purchaseScreenWatchVideoSpinner);
            this.adLabel = (ImageView) findViewById(R.id.foodBuyItemAdLabel);
            Typeface extraBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
            Typeface boldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_bold_typeface), getContext().getAssets());
            if (extraBoldTypeface != null) {
                this.priceText.setTypeface(extraBoldTypeface);
                this.foodText.setTypeface(boldTypeface);
                this.captionText.setTypeface(boldTypeface);
                this.amountText.setTypeface(extraBoldTypeface);
            }
            if (Build.VERSION.SDK_INT > 18) {
                findViewById(R.id.foodBuyItemBackground).setBackgroundDrawable(com.outfit7.funnetworks.util.Util.displayNinePatch(R.drawable.purchase_item_background, getContext()));
            } else {
                findViewById(R.id.foodBuyItemBackground).setBackgroundDrawable(com.outfit7.funnetworks.util.Util.displayNinePatch(R.drawable.purchase_item_background, getContext(), new Rect(com.outfit7.funnetworks.util.Util.dpToPx(getContext(), (int) getResources().getDimension(R.dimen.purchase_screen_item_padding_left_right)), 0, com.outfit7.funnetworks.util.Util.dpToPx(getContext(), (int) getResources().getDimension(R.dimen.purchase_screen_item_padding_left_right)), 0)));
            }
            setOnTouchListener(new ButtonOnActionTouchListener(z, -3355444) { // from class: com.outfit7.talkingtom.food.buy.FoodBuyItemView.1
                @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                public void onRelease(View v, MotionEvent event) {
                    super.onRelease(v, event);
                    if (FoodBuyItemView.this.isEnabled()) {
                        switch (AnonymousClass2.$SwitchMap$com$outfit7$talkingtom$food$FoodPack[FoodBuyItemView.this.buyItem.getPack().ordinal()]) {
                            case 1:
                            case 2:
                            case 3:
                                Dialog dialog = ((MainProxy) FoodBuyItemView.this.getContext()).checkAndOpenDialog(-11);
                                if (dialog == null) {
                                    Dialog dialog2 = ((MainProxy) FoodBuyItemView.this.getContext()).checkAndOpenDialog(-14);
                                    if (dialog2 != null) {
                                        return;
                                    }
                                } else {
                                    return;
                                }
                        }
                        stateManager.fireAction(WardrobeAction.BUY_GC_ITEM, FoodBuyItemView.this.buyItem);
                    }
                }
            });
        }
    }

    public void updateView(FoodBuyItem buyItem) {
        this.buyItem = buyItem;
        String price = buyItem.getPrice();
        if (price == null) {
            this.priceText.setText(R.string.wardrobe_buy_gc_free);
        } else {
            this.priceText.setText(price);
        }
        Integer amount = buyItem.getAmount();
        if (amount != null) {
            this.amountText.setText(NumberFormat.getInstance().format(amount));
        }
        String amountTextStr = buyItem.getAmountText();
        if (amountTextStr != null) {
            try {
                StringBuffer sb = new StringBuffer();
                Pattern p = Pattern.compile("\\d+");
                Matcher m = p.matcher(amountTextStr);
                while (m.find()) {
                    m.appendReplacement(sb, NumberFormat.getInstance().format(Integer.parseInt(m.group())));
                }
                m.appendTail(sb);
                this.amountText.setText(sb.toString());
            } catch (Exception e) {
                this.amountText.setText(amountTextStr);
            }
        }
        FoodPack pack = buyItem.getPack();
        switch (pack) {
            case PLUS100:
                this.icon.setImageResource(R.drawable.snack_purchase_small);
                setCaptionVisible(false);
                this.amountText.setVisibility(0);
                this.foodText.setVisibility(0);
                this.adLabel.setVisibility(8);
                return;
            case PLUS400:
                this.icon.setImageResource(R.drawable.snack_purchase_medium);
                setCaptionVisible(false);
                this.adLabel.setVisibility(8);
                return;
            case UNLIMITED:
                this.icon.setImageResource(R.drawable.snack_purchase_infinite);
                this.amountText.setText(R.string.iap_pack_unlimited);
                setCaptionVisible(false);
                this.adLabel.setVisibility(8);
                return;
            case CLIP:
                this.icon.setImageResource(R.drawable.purchase_watch_video);
                setCaptionVisible(false);
                this.amountText.setVisibility(8);
                this.foodText.setVisibility(8);
                this.priceText.setText(getResources().getString(R.string.purchase_screen_watch_video));
                if (GridManager.shouldShowAdLabel(getContext())) {
                    this.adLabel.setVisibility(0);
                    return;
                } else {
                    this.adLabel.setVisibility(8);
                    return;
                }
            default:
                throw new IllegalStateException("Unknown pack " + pack);
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onActivate() {
        setEnabled(true);
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onDeactivate() {
        setEnabled(false);
    }

    public void setCaptionText(String text) {
        this.captionText.setText(text);
    }

    public void setCaptionVisible(boolean visible) {
        this.captionText.setVisibility(visible ? 0 : 8);
    }

    public TextView getPriceText() {
        return this.priceText;
    }

    public ProgressBar getSpinner() {
        return this.spinner;
    }
}
