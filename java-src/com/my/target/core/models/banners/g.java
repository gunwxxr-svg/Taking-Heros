package com.my.target.core.models.banners;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: InterstitialAdImageBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends d {

    @Nullable
    private ImageData optimalLandscapeImage;

    @Nullable
    private ImageData optimalPortraitImage;

    @NonNull
    private final List<ImageData> portraitImages = new ArrayList();

    @NonNull
    private final List<ImageData> landscapeImages = new ArrayList();

    @NonNull
    public static g newBanner() {
        return new g();
    }

    private g() {
    }

    @NonNull
    public final List<ImageData> getPortraitImages() {
        return new ArrayList(this.portraitImages);
    }

    @NonNull
    public final List<ImageData> getLandscapeImages() {
        return new ArrayList(this.landscapeImages);
    }

    @Nullable
    public final ImageData getOptimalPortraitImage() {
        return this.optimalPortraitImage;
    }

    public final void setOptimalPortraitImage(@Nullable ImageData optimalPortraitImage) {
        this.optimalPortraitImage = optimalPortraitImage;
    }

    @Nullable
    public final ImageData getOptimalLandscapeImage() {
        return this.optimalLandscapeImage;
    }

    public final void setOptimalLandscapeImage(@Nullable ImageData optimalLandscapeImage) {
        this.optimalLandscapeImage = optimalLandscapeImage;
    }

    public final void addPortraitImage(@NonNull ImageData imageData) {
        this.portraitImages.add(imageData);
    }

    public final void addLandscapeImage(@NonNull ImageData imageData) {
        this.landscapeImages.add(imageData);
    }
}
