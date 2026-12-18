package com.my.target.core.models.banners;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ah;
import com.my.target.aj;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: NativeAdBanner.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends ah {

    @NonNull
    private final List<b> nativeAdCards = new ArrayList();

    @Nullable
    private aj<VideoData> videoBanner;

    @NonNull
    public static a newBanner() {
        return new a();
    }

    private a() {
    }

    public final void setVideoBanner(@Nullable aj<VideoData> videoBanner) {
        this.videoBanner = videoBanner;
    }

    @Nullable
    public final aj<VideoData> getVideoBanner() {
        return this.videoBanner;
    }

    public final void addNativeAdCard(@NonNull b card) {
        this.nativeAdCards.add(card);
    }

    @NonNull
    public final List<b> getNativeAdCards() {
        return new ArrayList(this.nativeAdCards);
    }
}
