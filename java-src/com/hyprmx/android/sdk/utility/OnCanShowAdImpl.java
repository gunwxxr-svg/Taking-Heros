package com.hyprmx.android.sdk.utility;

import com.hyprmx.android.sdk.HyprMXOfferHolder;

/* JADX INFO: loaded from: classes4.dex */
public class OnCanShowAdImpl implements HyprMXOfferHolder.OnCanShowAdListener {
    HyprMXOfferHolder.OnCanShowAdListener a;

    public OnCanShowAdImpl(HyprMXOfferHolder.OnCanShowAdListener listener) {
        this.a = listener;
    }

    @Override // com.hyprmx.android.sdk.HyprMXOfferHolder.OnCanShowAdListener
    public void onCanShowAd(boolean adAvailable) {
        Utils.assertRunningOnMainThread();
        this.a.onCanShowAd(adAvailable);
    }
}
