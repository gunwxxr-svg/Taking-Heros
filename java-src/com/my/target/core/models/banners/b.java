package com.my.target.core.models.banners;

import android.support.annotation.NonNull;
import com.my.target.ah;

/* JADX INFO: compiled from: NativeAdCard.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends ah {
    @NonNull
    public static b newCard(@NonNull a nativeAdBanner) {
        b bVar = new b();
        bVar.ctaText = nativeAdBanner.ctaText;
        bVar.navigationType = nativeAdBanner.navigationType;
        bVar.urlscheme = nativeAdBanner.urlscheme;
        bVar.bundleId = nativeAdBanner.bundleId;
        bVar.directLink = nativeAdBanner.directLink;
        bVar.openInBrowser = nativeAdBanner.openInBrowser;
        bVar.usePlayStoreAction = nativeAdBanner.usePlayStoreAction;
        bVar.deeplink = nativeAdBanner.deeplink;
        bVar.clickArea = nativeAdBanner.clickArea;
        bVar.rating = nativeAdBanner.rating;
        bVar.votes = nativeAdBanner.votes;
        bVar.domain = nativeAdBanner.domain;
        bVar.category = nativeAdBanner.category;
        bVar.subCategory = nativeAdBanner.subCategory;
        return bVar;
    }

    private b() {
    }
}
