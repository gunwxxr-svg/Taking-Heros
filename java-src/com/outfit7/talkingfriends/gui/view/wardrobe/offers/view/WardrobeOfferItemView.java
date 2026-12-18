package com.outfit7.talkingfriends.gui.view.wardrobe.offers.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.ui.event.ActivateListener;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.R;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes3.dex */
public class WardrobeOfferItemView extends LinearLayout implements ActivateListener {
    private Rect framePadding;
    private TextView getGoldCoinsTextView;
    private ImageView iconView;
    private TextView itemDescriptionTextView;
    private TextView itemTitleTextView;
    private OfferProvider.Offer offer;
    private View wardrobeOffersItemEarnView;
    private ViewGroup wardrobeOffersItemPromoImageLayout;
    private View wardrobeOffersItemPromoImageProgressBar;

    public WardrobeOfferItemView(Context context) {
        super(context);
        this.framePadding = new Rect();
    }

    public WardrobeOfferItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.framePadding = new Rect();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.wardrobeOffersItemPromoImageLayout = (ViewGroup) findViewById(R.id.wardrobeOffersItemPromoImageLayout);
        this.wardrobeOffersItemPromoImageProgressBar = findViewById(R.id.wardrobeOffersItemPromoImageProgressBar);
        this.iconView = (ImageView) findViewById(R.id.wardrobeOffersItemPromoImage);
        this.itemDescriptionTextView = (TextView) findViewById(R.id.wardrobeOffersItemDescription);
        this.itemTitleTextView = (TextView) findViewById(R.id.wardrobeOffersItemTitle);
        this.getGoldCoinsTextView = (TextView) findViewById(R.id.wardrobeOffersItemPoints);
        this.wardrobeOffersItemEarnView = findViewById(R.id.wardrobeOffersItemEarnView);
        if (isInEditMode()) {
            init(null);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.wardrobeOffersItemPromoImageLayout.getBackground().getPadding(this.framePadding);
        int width = (this.wardrobeOffersItemPromoImageLayout.getBackground().getIntrinsicWidth() - this.framePadding.left) - this.framePadding.right;
        int height = (this.wardrobeOffersItemPromoImageLayout.getBackground().getIntrinsicHeight() - this.framePadding.top) - this.framePadding.bottom;
        this.iconView.getLayoutParams().width = width;
        this.iconView.getLayoutParams().height = height;
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public void init(final UiStateManager stateManager) {
        setOnTouchListener(new ButtonOnActionTouchListener(true, -3355444) { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeOfferItemView.1
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                Logger.debug("Offer clicked: " + WardrobeOfferItemView.this.offer.title + "\ndescription: " + WardrobeOfferItemView.this.offer.requiredAction);
                if (WardrobeOfferItemView.this.isEnabled()) {
                    stateManager.fireAction(WardrobeAction.OFFER_CLICK, WardrobeOfferItemView.this.offer);
                }
            }
        });
    }

    public void updateView(OfferProvider.Offer offer) {
        if (this.offer != offer) {
            this.offer = offer;
            this.itemTitleTextView.setText(offer.title);
            this.itemDescriptionTextView.setText(offer.requiredAction);
            this.getGoldCoinsTextView.setText(NumberFormat.getInstance().format(offer.points / (Offers.usePointsDivisor() ? Offers.getOffersCallback().offersPointsDivisor() : 1)));
            Bitmap bitmap = offer.getThumb(true);
            if (bitmap != null) {
                this.iconView.setImageBitmap(bitmap);
                this.wardrobeOffersItemPromoImageProgressBar.setVisibility(8);
            } else {
                dowloadThumbnailAsync();
            }
        }
    }

    public void hideEarnTextView() {
        this.wardrobeOffersItemEarnView.setVisibility(8);
    }

    private void dowloadThumbnailAsync() {
        this.iconView.setImageBitmap(null);
        this.wardrobeOffersItemPromoImageProgressBar.setVisibility(0);
        Thread downloadThread = new Thread() { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeOfferItemView.2
            OfferProvider.Offer threadOffer;

            {
                this.threadOffer = WardrobeOfferItemView.this.offer;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                if (this.threadOffer == WardrobeOfferItemView.this.offer) {
                    Bitmap bitmap = WardrobeOfferItemView.this.offer.getThumb();
                    if (this.threadOffer == WardrobeOfferItemView.this.offer) {
                        if (bitmap == null || bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
                            WardrobeOfferItemView.this.postImageOnUiThread(null);
                        } else {
                            WardrobeOfferItemView.this.postImageOnUiThread(bitmap);
                        }
                    }
                }
            }
        };
        downloadThread.start();
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onActivate() {
        setEnabled(true);
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onDeactivate() {
        setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postImageOnUiThread(final Bitmap bitmap) {
        post(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeOfferItemView.3
            @Override // java.lang.Runnable
            public void run() {
                WardrobeOfferItemView.this.iconView.setImageBitmap(bitmap);
                WardrobeOfferItemView.this.wardrobeOffersItemPromoImageProgressBar.setVisibility(8);
            }
        });
    }
}
