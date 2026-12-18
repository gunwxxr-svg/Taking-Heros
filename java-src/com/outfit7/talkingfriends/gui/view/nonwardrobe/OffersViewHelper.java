package com.outfit7.talkingfriends.gui.view.nonwardrobe;

import android.app.Activity;
import android.view.ViewGroup;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.R;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeOffersView;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class OffersViewHelper extends AbstractSoftViewHelper implements OfferProvider.OfferListener {
    private static final String TAG = OffersViewHelper.class.getName();
    private boolean hideEarnCurrency = true;
    private boolean hideYouHaveCurrency = true;
    private final int includeID;
    private final NonWardrobeOffersCallback main;
    private UiState offersState;
    private WardrobeOffersView offersView;
    private UiStateManager stateManager;

    public interface NonWardrobeOffersCallback {
        void checkAndCloseOffersView();

        Activity getActivity();
    }

    public OffersViewHelper(NonWardrobeOffersCallback main, int includeID) {
        this.main = main;
        this.includeID = includeID;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        ViewGroup container = getDialog() == null ? (ViewGroup) this.main.getActivity().findViewById(this.includeID) : (ViewGroup) getDialog().findViewById(this.includeID);
        if (getDialog() == null) {
            this.main.getActivity().getLayoutInflater().inflate(R.layout.non_wardrobe_offers, container);
        } else {
            getDialog().getLayoutInflater().inflate(R.layout.non_wardrobe_offers, container);
        }
        this.offersView = (WardrobeOffersView) container.findViewById(R.id.offersViewInclude);
        this.offersState = new OffersState(this);
        this.stateManager = new UiStateManager();
        this.offersView.setShouldHideEarnTextView(this.hideEarnCurrency);
        this.offersView.init(this.stateManager);
        if (this.hideYouHaveCurrency) {
            this.offersView.hideCurrencyLayout();
        }
        this.offersView.showHeaderText();
        this.stateManager.fireAction(this.offersState, WardrobeAction.FORWARD);
        container.setVisibility(0);
        loadOffers();
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        ViewGroup container = getDialog() == null ? (ViewGroup) this.main.getActivity().findViewById(this.includeID) : (ViewGroup) getDialog().findViewById(this.includeID);
        if (container.getChildCount() > 0) {
            container.removeAllViews();
        }
        container.setVisibility(8);
        this.offersView = null;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
    }

    public void close() {
        onBackPressedInternal();
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        this.main.checkAndCloseOffersView();
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper$1] */
    private void loadOffers() {
        new Thread("OfferCheck") { // from class: com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Offers.loadOffers("feature_unlock", OffersViewHelper.this);
            }
        }.start();
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider.OfferListener
    public void startOffersLoading() {
        this.main.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper.2
            @Override // java.lang.Runnable
            public void run() {
                if (OffersViewHelper.this.offersView != null) {
                    OffersViewHelper.this.offersView.showOffersLoading();
                }
            }
        });
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider.OfferListener
    public void offersLoaded(final List<OfferProvider.Offer> offers) {
        this.main.getActivity().runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper.3
            @Override // java.lang.Runnable
            public void run() {
                if (OffersViewHelper.this.offersView != null) {
                    OffersViewHelper.this.offersView.updateView(offers);
                }
            }
        });
    }

    public void setHideEarnTextView(boolean hideEarnCurrency) {
        this.hideEarnCurrency = hideEarnCurrency;
        if (this.offersView != null) {
            this.offersView.setShouldHideEarnTextView(hideEarnCurrency);
        }
    }

    public void setHideYouHaveCurrency(boolean hideYouHaveCurrency) {
        this.hideYouHaveCurrency = hideYouHaveCurrency;
    }

    public boolean hasOwnUI() {
        return Offers.hasOwnUI();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper$4] */
    public void startUI() {
        new Thread() { // from class: com.outfit7.talkingfriends.gui.view.nonwardrobe.OffersViewHelper.4
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Offers.startUI();
            }
        }.start();
    }
}
