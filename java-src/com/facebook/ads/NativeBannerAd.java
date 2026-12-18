package com.facebook.ads;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import com.facebook.ads.internal.protocol.e;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NativeBannerAd extends NativeAdBase {
    public NativeBannerAd(Context context, String str) {
        super(context, str);
        a(e.k);
    }

    NativeBannerAdView.Type a() {
        if (f().x() == null) {
            return null;
        }
        return NativeBannerAdView.Type.a(f().x());
    }

    void a(NativeBannerAdView.Type type) {
        f().a(type.a());
    }

    public void registerViewForInteraction(View view, MediaView mediaView) {
        registerViewForInteraction(view, mediaView, null);
    }

    public void registerViewForInteraction(View view, MediaView mediaView, @Nullable List<View> list) {
        if (mediaView != null) {
            mediaView.a((NativeAdBase) this, true);
        }
        if (list != null) {
            f().a(view, mediaView, list);
        } else {
            f().a(view, mediaView);
        }
    }
}
