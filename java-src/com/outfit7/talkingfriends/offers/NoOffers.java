package com.outfit7.talkingfriends.offers;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NoOffers extends OfferProvider {
    public NoOffers() {
        this.providerID = "nooffers";
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void startOffer(OfferProvider.Offer offer) {
        super.startOffer(offer);
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    protected void getOffers(String offerID, List<OfferProvider.Offer> offers) {
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    void checkRewards() {
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider
    public void spendPoints(int points) {
    }
}
