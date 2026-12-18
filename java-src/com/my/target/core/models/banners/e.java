package com.my.target.core.models.banners;

import android.support.annotation.NonNull;
import com.my.target.af;
import com.my.target.ah;

/* JADX INFO: compiled from: InterstitialAdCard.java */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends ah {
    @NonNull
    public static e newCard(@NonNull d interstitialAdBanner) {
        e eVar = new e();
        eVar.ctaText = interstitialAdBanner.ctaText;
        eVar.navigationType = interstitialAdBanner.navigationType;
        eVar.urlscheme = interstitialAdBanner.urlscheme;
        eVar.bundleId = interstitialAdBanner.bundleId;
        eVar.directLink = interstitialAdBanner.directLink;
        eVar.openInBrowser = interstitialAdBanner.openInBrowser;
        eVar.usePlayStoreAction = interstitialAdBanner.usePlayStoreAction;
        eVar.deeplink = interstitialAdBanner.deeplink;
        eVar.clickArea = interstitialAdBanner.clickArea;
        eVar.rating = interstitialAdBanner.rating;
        eVar.votes = interstitialAdBanner.votes;
        eVar.domain = interstitialAdBanner.domain;
        eVar.category = interstitialAdBanner.category;
        eVar.subCategory = interstitialAdBanner.subCategory;
        return eVar;
    }

    private e() {
        this.clickArea = af.ce;
    }
}
