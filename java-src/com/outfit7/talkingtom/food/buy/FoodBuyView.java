package com.outfit7.talkingtom.food.buy;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.ads.O7Ads;
import com.outfit7.funnetworks.ui.event.ActivateListener;
import com.outfit7.talkingfriends.O7AdsManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeHeaderView;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeOffersView;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.talkingtom.EventTrackerEvents;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.R;
import com.outfit7.util.Util;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FoodBuyView extends RelativeLayout implements ActivateListener {
    private WardrobeHeaderView headerView;
    private boolean init;
    private ArrayAdapter<FoodBuyItem> listAdapter;
    private ListView listView;
    private TextView noOffersAvailableTextView;
    private WardrobeOffersView offersView;
    private boolean showOnlyPaidItems;
    private TextView wardrobeHeaderText;

    public FoodBuyView(Context context) {
        super(context);
        this.init = false;
        this.showOnlyPaidItems = false;
    }

    public FoodBuyView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.init = false;
        this.showOnlyPaidItems = false;
    }

    public FoodBuyView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.init = false;
        this.showOnlyPaidItems = false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            init(null);
        }
    }

    public void init(final UiStateManager stateManager) {
        int i = 0;
        if (!this.init) {
            this.init = true;
            this.headerView = (WardrobeHeaderView) findViewById(R.id.foodBuyHeaderInclude);
            this.listView = (ListView) findViewById(R.id.foodBuyList);
            this.offersView = (WardrobeOffersView) findViewById(R.id.foodOffersViewInclude);
            this.wardrobeHeaderText = (TextView) this.headerView.findViewById(R.id.wardrobeHeaderText);
            this.noOffersAvailableTextView = (TextView) findViewById(R.id.purchaseNoConnectionTextView);
            this.headerView.init(stateManager);
            this.headerView.showCurrentGoldCoinsBalance(false);
            this.headerView.setPriceLineClickable(false);
            Typeface extraBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_extra_bold_typeface), getContext().getAssets());
            Typeface semiBoldTypeface = Util.getFont(getContext().getString(R.string.info_web_screen_semi_bold_typeface), getContext().getAssets());
            if (extraBoldTypeface != null) {
                this.wardrobeHeaderText.setTypeface(extraBoldTypeface);
                ((TextView) this.headerView.findViewById(R.id.foodAvailableTextView)).setTypeface(extraBoldTypeface);
                ((TextView) this.headerView.findViewById(R.id.wardrobeHeaderCurrencyTextYouHave)).setTypeface(semiBoldTypeface);
                this.headerView.findViewById(R.id.wardrobeHeaderText).setVisibility(0);
                this.noOffersAvailableTextView.setTypeface(extraBoldTypeface);
            }
            this.listAdapter = new ArrayAdapter<FoodBuyItem>(getContext(), i) { // from class: com.outfit7.talkingtom.food.buy.FoodBuyView.1
                @Override // android.widget.ArrayAdapter, android.widget.Adapter
                public View getView(int position, View convertView, ViewGroup parent) {
                    if (convertView == null) {
                        convertView = View.inflate(FoodBuyView.this.getContext(), R.layout.food_buy_item, null);
                        ((FoodBuyItemView) convertView).init(stateManager);
                    }
                    ((FoodBuyItemView) convertView).updateView(getItem(position));
                    return convertView;
                }
            };
            this.listView.setAdapter((ListAdapter) this.listAdapter);
            this.listView.setEmptyView(this.noOffersAvailableTextView);
        }
    }

    public void updateView(List<FoodBuyItem> buyItems) {
        this.listAdapter.setNotifyOnChange(false);
        this.listAdapter.clear();
        for (FoodBuyItem buyItem : buyItems) {
            if (!this.showOnlyPaidItems || (this.showOnlyPaidItems && !buyItem.getPack().isFree())) {
                this.listAdapter.add(buyItem);
            }
        }
        this.listAdapter.notifyDataSetChanged();
    }

    public void removeItem(FoodBuyItem item) {
        this.listAdapter.remove(item);
    }

    public void purchaseScreenVideoSpinnerSetup(boolean shouldShow) {
        FoodBuyItemView videoClipView = (FoodBuyItemView) this.listView.getChildAt(0);
        if (videoClipView != null) {
            if (shouldShow) {
                videoClipView.getSpinner().setVisibility(0);
                videoClipView.getPriceText().setVisibility(8);
                return;
            }
            ((Main) TalkingFriendsApplication.getMainActivity()).setVideoOfferedCounter(((Main) TalkingFriendsApplication.getMainActivity()).getVideoOfferedCounter() + 1);
            String clipProvider = "";
            if (O7AdsManager.USE_O7_ADS_LIBRARY) {
                if (TalkingFriendsApplication.getMainActivity().mO7adsManager != null && O7Ads.getRewardedVideos().isLoaded()) {
                    clipProvider = O7Ads.getRewardedVideos().getProviderBEIdentifier();
                }
            } else if (TalkingFriendsApplication.getMainActivity().getClipManager().getCurrentProvider() != null) {
                clipProvider = TalkingFriendsApplication.getMainActivity().getClipManager().getCurrentProvider().getProviderID();
            }
            TalkingFriendsApplication.getMainActivity().getEventTracker().logEvent(EventTrackerEvents.eventShowVideoOffers, "p1", "iap", "p2", clipProvider, "p3", ((Main) TalkingFriendsApplication.getMainActivity()).getVideoOfferedCounter() + "");
            videoClipView.getSpinner().setVisibility(8);
            videoClipView.getPriceText().setVisibility(0);
        }
    }

    public void updateNumber(int number) {
        this.headerView.setCurrentGoldCoinsBalance(number);
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onActivate() {
        this.headerView.onActivate();
        for (int i = 0; i < this.listView.getChildCount(); i++) {
            View view = this.listView.getChildAt(i);
            if (view instanceof FoodBuyItemView) {
                FoodBuyItemView itemView = (FoodBuyItemView) view;
                itemView.onActivate();
            }
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onDeactivate() {
        this.headerView.onDeactivate();
        for (int i = 0; i < this.listView.getChildCount(); i++) {
            View view = this.listView.getChildAt(i);
            if (view instanceof FoodBuyItemView) {
                FoodBuyItemView itemView = (FoodBuyItemView) view;
                itemView.onDeactivate();
            }
        }
    }

    public void setShowOnlyPaidItems(boolean showOnlyPaidItems) {
        this.showOnlyPaidItems = showOnlyPaidItems;
    }
}
