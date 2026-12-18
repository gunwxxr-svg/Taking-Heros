package com.hyprmx.android.sdk.utility;

import com.my.target.v;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class OnOffersAvailableResponseReceivedImpl extends OnOffersAvailableBaseImpl {
    public OnOffersAvailableResponseReceivedImpl(OfferHolder.OnOffersAvailableResponseReceivedListener listener) {
        Utils.assertRunningOnMainThread();
        this.c = listener;
    }

    @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl
    public void onError(int statusCode, Exception error) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d(v.aG);
        ((OfferHolder.OnOffersAvailableResponseReceivedListener) this.c).onError(statusCode);
    }
}
