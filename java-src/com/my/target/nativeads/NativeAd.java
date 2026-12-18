package com.my.target.nativeads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import com.my.target.b;
import com.my.target.ch;
import com.my.target.co;
import com.my.target.common.BaseAd;
import com.my.target.common.models.ImageData;
import com.my.target.core.engines.a;
import com.my.target.cs;
import com.my.target.g;
import com.my.target.nativeads.banners.NativePromoBanner;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAd extends BaseAd {

    @NonNull
    private final Context appContext;

    @Nullable
    private NativePromoBanner banner;

    @Nullable
    private NativeAdListener listener;

    @Nullable
    private a nativeAdEngine;

    public interface NativeAdListener {
        void onClick(@NonNull NativeAd nativeAd);

        void onLoad(@NonNull NativeAd nativeAd);

        void onNoAd(@NonNull String str, @NonNull NativeAd nativeAd);

        void onShow(@NonNull NativeAd nativeAd);

        void onVideoComplete(@NonNull NativeAd nativeAd);

        void onVideoPause(@NonNull NativeAd nativeAd);

        void onVideoPlay(@NonNull NativeAd nativeAd);
    }

    public static void loadImageToView(@NonNull ImageData imageData, @NonNull ImageView view) {
        ch.a(imageData, view);
    }

    public NativeAd(int slotId, @NonNull Context context) {
        super(slotId, b.a.k);
        this.appContext = context.getApplicationContext();
        g.c("NativeAd created. Version: 5.1.0");
    }

    public final void setAutoLoadVideo(boolean autoLoadVideo) {
        this.adConfig.setAutoLoadVideo(autoLoadVideo);
    }

    public final void setAutoLoadImages(boolean autoLoadImages) {
        this.adConfig.setAutoLoadImages(autoLoadImages);
    }

    public final boolean isAutoLoadImages() {
        return this.adConfig.isAutoLoadImages();
    }

    public final boolean isAutoLoadVideo() {
        return this.adConfig.isAutoLoadVideo();
    }

    @Nullable
    public final NativeAdListener getListener() {
        return this.listener;
    }

    public final void setListener(@Nullable NativeAdListener listener) {
        this.listener = listener;
    }

    @Nullable
    public final NativePromoBanner getBanner() {
        return this.banner;
    }

    public final void load() {
        co.newFactory(this.adConfig).a(new co.b() { // from class: com.my.target.nativeads.NativeAd.1
            @Override // com.my.target.c.b
            /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
            public void b(@Nullable cs result, @Nullable String error) {
                NativeAd.this.handleResult(result, error);
            }
        }).a(this.appContext);
    }

    public final void registerView(@NonNull View view, @Nullable List<View> clickableViews) {
        if (this.nativeAdEngine != null) {
            this.nativeAdEngine.registerView(view, clickableViews);
        }
    }

    public final void registerView(@NonNull View view) {
        registerView(view, null);
    }

    public final void unregisterView() {
        if (this.nativeAdEngine != null) {
            this.nativeAdEngine.unregisterView();
        }
    }

    final void setBanner(@NonNull com.my.target.core.models.banners.a nativeAdBanner) {
        this.nativeAdEngine = a.a(this, nativeAdBanner);
        this.banner = NativePromoBanner.newBanner(nativeAdBanner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable cs result, @Nullable String error) {
        if (this.listener != null) {
            com.my.target.core.models.banners.a aVarW = result == null ? null : result.w();
            if (aVarW == null) {
                NativeAdListener nativeAdListener = this.listener;
                if (error == null) {
                    error = "no ad";
                }
                nativeAdListener.onNoAd(error, this);
                return;
            }
            this.nativeAdEngine = a.a(this, aVarW);
            this.banner = NativePromoBanner.newBanner(aVarW);
            this.listener.onLoad(this);
        }
    }
}
