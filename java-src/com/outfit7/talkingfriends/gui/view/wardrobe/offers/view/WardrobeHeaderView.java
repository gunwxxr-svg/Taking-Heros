package com.outfit7.talkingfriends.gui.view.wardrobe.offers.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.ui.event.ActivateListener;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.R;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes4.dex */
public class WardrobeHeaderView extends RelativeLayout implements ActivateListener {
    private ImageView backButton;
    private TextView buttonGetMore;
    private WardrobeAction closeAction;
    private ImageView closeButton;
    private TextView currentGoldCoinsBalance;
    private TextView headerText;
    private View priceLineLayout;
    private View priceLineStatus;
    private int priceLineStatusPaddingBottom;
    private int priceLineStatusPaddingLeft;
    private int priceLineStatusPaddingRight;
    private int priceLineStatusPaddingTop;
    private View spacerView;

    public WardrobeHeaderView(Context context) {
        super(context);
        this.closeAction = WardrobeAction.BACK;
    }

    public WardrobeHeaderView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.closeAction = WardrobeAction.BACK;
    }

    public WardrobeHeaderView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.closeAction = WardrobeAction.BACK;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.headerText = (TextView) findViewById(R.id.wardrobeHeaderText);
        this.priceLineLayout = findViewById(R.id.wardrobeHeaderCurrencyLayout);
        this.priceLineStatus = findViewById(R.id.wardrobeHeaderCurrencyStatus);
        this.currentGoldCoinsBalance = (TextView) findViewById(R.id.wardrobeHeaderCurrencyTextCurrentAmount);
        this.buttonGetMore = (TextView) findViewById(R.id.wardrobeHeaderButtonGetMore);
        this.closeButton = (ImageView) findViewById(R.id.wardrobeHeaderCloseButton);
        this.backButton = (ImageView) findViewById(R.id.wardrobeHeaderBackButton);
        this.spacerView = findViewById(R.id.wardrobeSpacer);
        if (isInEditMode()) {
            showCurrentGoldCoinsBalance(true);
            this.currentGoldCoinsBalance.setText("150.000.000");
        }
    }

    public void init(final UiStateManager stateManager) {
        this.priceLineStatusPaddingBottom = this.priceLineStatus.getPaddingBottom();
        this.priceLineStatusPaddingLeft = this.priceLineStatus.getPaddingLeft();
        this.priceLineStatusPaddingRight = this.priceLineStatus.getPaddingRight();
        this.priceLineStatusPaddingTop = this.priceLineStatus.getPaddingTop();
        findViewById(R.id.wardrobeHeaderTopBar).setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeHeaderView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                return true;
            }
        });
        this.closeButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeHeaderView.2
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (WardrobeHeaderView.this.isEnabled()) {
                    stateManager.fireAction(WardrobeHeaderView.this.closeAction);
                }
            }
        });
        this.backButton.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeHeaderView.3
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (WardrobeHeaderView.this.isEnabled()) {
                    stateManager.fireAction(WardrobeAction.BACK);
                }
            }
        });
        this.buttonGetMore.setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeHeaderView.4
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (WardrobeHeaderView.this.isEnabled()) {
                    stateManager.fireAction(WardrobeAction.OPEN_BUY_GC);
                }
            }
        });
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onActivate() {
        setEnabled(true);
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onDeactivate() {
        setEnabled(false);
    }

    public void setHeaderText(String text) {
        this.headerText.setText(text);
    }

    public void setCurrentGoldCoinsBalance(int currentBalance) {
        this.currentGoldCoinsBalance.setText(NumberFormat.getInstance().format(currentBalance));
    }

    private void hideBackButton() {
        this.backButton.setVisibility(8);
    }

    public void showCloseButton() {
        this.closeButton.setVisibility(0);
    }

    public void hideCloseButton() {
        this.closeButton.setVisibility(8);
    }

    public void hideCurrencyLayout() {
        this.priceLineLayout.setVisibility(8);
    }

    public void showHeaderText() {
        this.spacerView.setVisibility(8);
        this.headerText.setVisibility(0);
        this.backButton.setVisibility(4);
    }

    public void showCurrentGoldCoinsBalance(boolean showButtonGetMore) {
        this.closeAction = WardrobeAction.BACK;
        hideBackButton();
        this.headerText.setVisibility(8);
        this.priceLineLayout.setVisibility(0);
        showButtonGetMore(showButtonGetMore);
    }

    public void hideCurrentGoldCoinsBalance() {
        this.closeAction = WardrobeAction.CLOSE;
        this.priceLineLayout.setVisibility(8);
        this.headerText.setVisibility(0);
    }

    private void showButtonGetMore(boolean show) {
        if (show) {
            this.buttonGetMore.setVisibility(0);
            int crossOffset = this.buttonGetMore.getBackground().getIntrinsicWidth() / 2;
            ((RelativeLayout.LayoutParams) this.buttonGetMore.getLayoutParams()).leftMargin = -crossOffset;
            this.priceLineStatus.setPadding(this.priceLineStatusPaddingLeft, this.priceLineStatusPaddingTop, this.priceLineStatusPaddingRight + crossOffset, this.priceLineStatusPaddingBottom);
            return;
        }
        this.buttonGetMore.setVisibility(8);
        this.priceLineStatus.setPadding(this.priceLineStatusPaddingLeft, this.priceLineStatusPaddingTop, this.priceLineStatusPaddingRight, this.priceLineStatusPaddingBottom);
    }

    public void setPriceLineClickable(boolean clickable) {
        this.priceLineLayout.setClickable(clickable);
    }
}
