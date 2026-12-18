package com.outfit7.talkingfriends.gui.view.nonwardrobe;

import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingfriends.ui.state.UiAction;
import com.outfit7.talkingfriends.ui.state.UiState;

/* JADX INFO: loaded from: classes4.dex */
public class OffersState extends UiState implements EventListener {
    private OffersViewHelper viewHelper;

    public OffersState(OffersViewHelper viewHelper) {
        this.viewHelper = viewHelper;
    }

    @Override // com.outfit7.talkingfriends.ui.state.UiState
    public void onAction(UiAction action, Object actionObject, UiState callerState) {
        switch ((WardrobeAction) action) {
            case FORWARD:
                break;
            case BACK:
            case CLOSE:
                this.viewHelper.close();
                break;
            case OFFER_CLICK:
                Offers.setCurrActionIsGC();
                try {
                    Offers.provider.startOffer((OfferProvider.Offer) actionObject);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (Offers.provider.shouldCloseOffers()) {
                    this.viewHelper.close();
                }
                break;
            default:
                throwOnUnknownAction(action, callerState);
                break;
        }
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        if (!isEntered()) {
        }
    }
}
