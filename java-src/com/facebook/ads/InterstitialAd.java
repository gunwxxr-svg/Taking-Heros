package com.facebook.ads;

import android.content.Context;
import android.support.annotation.UiThread;
import com.facebook.ads.internal.c.f;
import com.facebook.ads.internal.c.g;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
@UiThread
public class InterstitialAd implements Ad {
    private final g a;
    private final f b;

    public InterstitialAd(Context context, String str) {
        this.a = new g(context.getApplicationContext(), this, str);
        this.b = new f(this.a);
    }

    private void a(EnumSet<CacheFlag> enumSet, String str) {
        this.b.a(this, enumSet, str);
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        this.b.d();
    }

    protected void finalize() {
        this.b.e();
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        return this.a.b;
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        return this.b.g();
    }

    public boolean isAdLoaded() {
        return this.b.f();
    }

    @Override // com.facebook.ads.Ad
    public void loadAd() {
        loadAd(CacheFlag.ALL);
    }

    public void loadAd(EnumSet<CacheFlag> enumSet) {
        a(enumSet, null);
    }

    @Override // com.facebook.ads.Ad
    public void loadAdFromBid(String str) {
        a(CacheFlag.ALL, str);
    }

    public void loadAdFromBid(EnumSet<CacheFlag> enumSet, String str) {
        a(enumSet, str);
    }

    public void setAdListener(InterstitialAdListener interstitialAdListener) {
        this.a.c = interstitialAdListener;
    }

    public void setExtraHints(ExtraHints extraHints) {
        this.a.d = extraHints.getHints();
    }

    public boolean show() {
        return this.b.a(this);
    }
}
