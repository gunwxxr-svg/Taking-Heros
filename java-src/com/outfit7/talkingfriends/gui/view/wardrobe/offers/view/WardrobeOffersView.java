package com.outfit7.talkingfriends.gui.view.wardrobe.offers.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.funnetworks.ui.event.ActivateListener;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.R;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WardrobeOffersView extends RelativeLayout implements ActivateListener {
    private View emptyDownloadingView;
    private TextView emptyNoOffersTextView;
    private WardrobeHeaderView headerView;
    private ArrayAdapter<OfferProvider.Offer> offersListAdapter;
    private ListView offersListView;
    private boolean shouldHideEarnTextView;
    private LinearLayout wardrobeHeaderTopBar;

    public WardrobeOffersView(Context context) {
        super(context);
    }

    public WardrobeOffersView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public WardrobeOffersView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.headerView = (WardrobeHeaderView) findViewById(R.id.wardrobeOffersHeaderInclude);
        this.offersListView = (ListView) findViewById(R.id.wardrobeOffersListView);
        this.emptyDownloadingView = findViewById(R.id.wardrobeOffersListViewEmptyViewDownloading);
        this.emptyNoOffersTextView = (TextView) findViewById(R.id.wardrobeOffersListViewEmptyViewText);
        this.wardrobeHeaderTopBar = (LinearLayout) findViewById(R.id.wardrobeHeaderTopBar);
    }

    public void init(final UiStateManager stateManager) {
        this.headerView.init(stateManager);
        this.headerView.showCurrentGoldCoinsBalance(false);
        this.headerView.setPriceLineClickable(false);
        this.wardrobeHeaderTopBar.setBackgroundResource(0);
        this.offersListAdapter = new ArrayAdapter<OfferProvider.Offer>(getContext(), 0) { // from class: com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeOffersView.1
            @Override // android.widget.ArrayAdapter, android.widget.Adapter
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null) {
                    convertView = View.inflate(WardrobeOffersView.this.getContext(), R.layout.wardrobe_offer_item, null);
                    ((WardrobeOfferItemView) convertView).init(stateManager);
                }
                ((WardrobeOfferItemView) convertView).updateView(getItem(position));
                if (WardrobeOffersView.this.isShouldHideEarnTextView()) {
                    ((WardrobeOfferItemView) convertView).hideEarnTextView();
                }
                return convertView;
            }
        };
        this.offersListView.setAdapter((ListAdapter) this.offersListAdapter);
    }

    public void showOffersLoading() {
        if (!Util.isOnline(getContext())) {
            showNoInternetConnection();
        } else {
            showDownloadingOffers();
        }
    }

    public void updateView(List<OfferProvider.Offer> offers) {
        this.offersListAdapter.clear();
        if (!Util.isOnline(getContext())) {
            showNoInternetConnection();
            return;
        }
        if (offers == null || offers.isEmpty()) {
            showNoOffersAvailable();
            return;
        }
        this.offersListAdapter.setNotifyOnChange(false);
        for (OfferProvider.Offer wardrobeBuyGCItem : offers) {
            this.offersListAdapter.add(wardrobeBuyGCItem);
        }
        this.offersListAdapter.notifyDataSetChanged();
    }

    public void updateGoldCoinBalance(int goldCoinBalance) {
        this.headerView.setCurrentGoldCoinsBalance(goldCoinBalance);
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onActivate() {
        this.headerView.onActivate();
        for (int i = 0; i < this.offersListView.getChildCount(); i++) {
            View view = this.offersListView.getChildAt(i);
            if (view instanceof WardrobeOfferItemView) {
                WardrobeOfferItemView itemView = (WardrobeOfferItemView) view;
                itemView.onActivate();
            }
        }
    }

    @Override // com.outfit7.funnetworks.ui.event.ActivateListener
    public void onDeactivate() {
        this.headerView.onDeactivate();
        for (int i = 0; i < this.offersListView.getChildCount(); i++) {
            View view = this.offersListView.getChildAt(i);
            if (view instanceof WardrobeOfferItemView) {
                WardrobeOfferItemView itemView = (WardrobeOfferItemView) view;
                itemView.onDeactivate();
            }
        }
    }

    private void showDownloadingOffers() {
        this.emptyNoOffersTextView.setVisibility(8);
        this.emptyDownloadingView.setVisibility(0);
        this.offersListView.setEmptyView(this.emptyDownloadingView);
    }

    private void showNoOffersAvailable() {
        showText(getContext().getString(R.string.offers_no_offers_available));
    }

    private void showNoInternetConnection() {
        showText(getContext().getString(R.string.no_internet_connection));
    }

    private void showText(String text) {
        this.emptyDownloadingView.setVisibility(8);
        this.emptyNoOffersTextView.setText(text);
        this.emptyNoOffersTextView.setVisibility(0);
        this.offersListView.setEmptyView(this.emptyNoOffersTextView);
    }

    public void hideCurrencyLayout() {
        this.headerView.hideCurrencyLayout();
    }

    public void showHeaderText() {
        this.headerView.showHeaderText();
    }

    public boolean isShouldHideEarnTextView() {
        return this.shouldHideEarnTextView;
    }

    public void setShouldHideEarnTextView(boolean shouldHideEarnTextView) {
        this.shouldHideEarnTextView = shouldHideEarnTextView;
    }
}
