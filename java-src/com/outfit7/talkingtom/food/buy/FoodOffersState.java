package com.outfit7.talkingtom.food.buy;

import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.outfit7.talkingtom.food.FoodStockChangeEvent;

/* JADX INFO: loaded from: classes.dex */
public class FoodOffersState extends UiState implements EventListener {
    private boolean closeOnBack = false;
    private FoodBuyViewHelper viewHelper;

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onAction(UiAction action, Object actionObject, UiState callerState) {
        switch ((WardrobeAction) action) {
            case FORWARD_DIRECT:
                Preconditions.checkState(callerState == this.viewHelper.getBuyState(), "Invalid caller state %s", callerState);
                this.closeOnBack = true;
                break;
            case FORWARD:
                Preconditions.checkState(callerState == this.viewHelper.getBuyState(), "Invalid caller state %s", callerState);
                break;
            case CLOSE:
            case BACK:
                Preconditions.checkState(callerState == this, "Invalid caller state %s", callerState);
                if (this.closeOnBack) {
                    this.viewHelper.getStateManager().fireAction(this.viewHelper.getBuyState(), WardrobeAction.CLOSE);
                    return;
                } else {
                    this.viewHelper.getStateManager().fireAction(this.viewHelper.getBuyState(), WardrobeAction.BACK);
                    return;
                }
            case OFFER_CLICK:
                Offers.setCurrActionIsGC();
                try {
                    Offers.provider.startOffer((OfferProvider.Offer) actionObject);
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (Offers.provider.shouldCloseOffers()) {
                    if (this.closeOnBack) {
                        this.viewHelper.getStateManager().fireAction(this.viewHelper.getBuyState(), WardrobeAction.CLOSE);
                        return;
                    } else {
                        this.viewHelper.getStateManager().fireAction(this.viewHelper.getBuyState(), WardrobeAction.BACK);
                        return;
                    }
                }
                return;
            default:
                throwOnUnknownAction(action, callerState);
                break;
        }
        int foodNumber = this.viewHelper.getFoodManager().getNumber();
        this.viewHelper.getOffersView().updateGoldCoinBalance(foodNumber);
        this.viewHelper.showOffersView();
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        if (isEntered()) {
            switch (eventId) {
                case 2:
                    FoodStockChangeEvent event = (FoodStockChangeEvent) eventData;
                    this.viewHelper.getOffersView().updateGoldCoinBalance(event.getNumber());
                    break;
            }
        }
    }

    public FoodBuyViewHelper getViewHelper() {
        return this.viewHelper;
    }

    public void setViewHelper(FoodBuyViewHelper viewHelper) {
        this.viewHelper = viewHelper;
    }

    public boolean isCloseOnBack() {
        return this.closeOnBack;
    }

    public void setCloseOnBack(boolean closeOnBack) {
        this.closeOnBack = closeOnBack;
    }
}
