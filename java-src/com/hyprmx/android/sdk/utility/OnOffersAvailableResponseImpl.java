package com.hyprmx.android.sdk.utility;

import com.my.target.v;

/* JADX INFO: loaded from: classes4.dex */
public class OnOffersAvailableResponseImpl extends OnOffersAvailableBaseImpl {
    public OnOffersAvailableResponseImpl(OnOffersAvailableResponseListener listener) {
        Utils.assertRunningOnMainThread();
        this.c = listener;
    }

    @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl
    public void onError(int statusCode, Exception error) {
        Utils.assertRunningOnMainThread();
        HyprMXLog.d(v.aG);
        ((OnOffersAvailableResponseListener) this.c).onError(statusCode, error);
    }
}
