package com.bee7.sdk.publisher.appoffer;

import com.bee7.sdk.common.NonObfuscatable;
import com.ironsource.sdk.constants.Constants;
import java.util.EventObject;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class AppOffersModelEvent extends EventObject implements NonObfuscatable {
    private Set<AppOffer> addedAppOffers;
    private Set<AppOffer> changedAppOffers;
    private Set<AppOffer> removedAppOffers;

    public AppOffersModelEvent(Object source, Set<AppOffer> addedAppOffers, Set<AppOffer> removedAppOffers, Set<AppOffer> changedAppOffers) {
        super(source);
        this.addedAppOffers = addedAppOffers;
        this.removedAppOffers = removedAppOffers;
        this.changedAppOffers = changedAppOffers;
    }

    public Set<AppOffer> getAddedAppOffers() {
        return this.addedAppOffers;
    }

    public Set<AppOffer> getRemovedAppOffers() {
        return this.removedAppOffers;
    }

    public Set<AppOffer> getChangedAppOffers() {
        return this.changedAppOffers;
    }

    @Override // java.util.EventObject
    public String toString() {
        return "AppOffersChangeEvent [addedAppOffers=" + this.addedAppOffers + ", removedAppOffers=" + this.removedAppOffers + ", changedAppOffers=" + this.changedAppOffers + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
