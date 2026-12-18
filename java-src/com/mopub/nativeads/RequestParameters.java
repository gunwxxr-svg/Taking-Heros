package com.mopub.nativeads;

import android.location.Location;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes.dex */
public class RequestParameters {

    @Nullable
    private final EnumSet<NativeAdAsset> mDesiredAssets;

    @Nullable
    private final String mKeywords;

    @Nullable
    private final Location mLocation;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class NativeAdAsset {
        private static final /* synthetic */ NativeAdAsset[] $VALUES = null;
        public static final NativeAdAsset CALL_TO_ACTION_TEXT = null;
        public static final NativeAdAsset ICON_IMAGE = null;
        public static final NativeAdAsset MAIN_IMAGE = null;
        public static final NativeAdAsset STAR_RATING = null;
        public static final NativeAdAsset TEXT = null;
        public static final NativeAdAsset TITLE = null;
        private final String mAssetName;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/RequestParameters$NativeAdAsset;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/RequestParameters$NativeAdAsset;-><clinit>()V");
            safedk_RequestParameters$NativeAdAsset_clinit_6534642a84516ff180f694749fadc1a4();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/RequestParameters$NativeAdAsset;-><clinit>()V");
        }

        public static NativeAdAsset valueOf(String name) {
            return (NativeAdAsset) Enum.valueOf(NativeAdAsset.class, name);
        }

        public static NativeAdAsset[] values() {
            return (NativeAdAsset[]) $VALUES.clone();
        }

        static void safedk_RequestParameters$NativeAdAsset_clinit_6534642a84516ff180f694749fadc1a4() {
            TITLE = new NativeAdAsset("TITLE", 0, "title");
            TEXT = new NativeAdAsset("TEXT", 1, "text");
            ICON_IMAGE = new NativeAdAsset("ICON_IMAGE", 2, "iconimage");
            MAIN_IMAGE = new NativeAdAsset("MAIN_IMAGE", 3, "mainimage");
            CALL_TO_ACTION_TEXT = new NativeAdAsset("CALL_TO_ACTION_TEXT", 4, CampaignEx.JSON_KEY_CTA_TEXT);
            STAR_RATING = new NativeAdAsset("STAR_RATING", 5, "starrating");
            $VALUES = new NativeAdAsset[]{TITLE, TEXT, ICON_IMAGE, MAIN_IMAGE, CALL_TO_ACTION_TEXT, STAR_RATING};
        }

        private NativeAdAsset(@NonNull String str, int i, String assetName) {
            super(str, i);
            this.mAssetName = assetName;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.mAssetName;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder {
        private EnumSet<NativeAdAsset> desiredAssets;
        private String keywords;
        private Location location;

        @NonNull
        public final Builder keywords(String keywords) {
            this.keywords = keywords;
            return this;
        }

        @NonNull
        public final Builder location(Location location) {
            this.location = location;
            return this;
        }

        @NonNull
        public final Builder desiredAssets(EnumSet<NativeAdAsset> desiredAssets) {
            this.desiredAssets = EnumSet.copyOf((EnumSet) desiredAssets);
            return this;
        }

        @NonNull
        public final RequestParameters build() {
            return new RequestParameters(this);
        }
    }

    private RequestParameters(@NonNull Builder builder) {
        this.mKeywords = builder.keywords;
        this.mLocation = builder.location;
        this.mDesiredAssets = builder.desiredAssets;
    }

    @Nullable
    public final String getKeywords() {
        return this.mKeywords;
    }

    @Nullable
    public final Location getLocation() {
        return this.mLocation;
    }

    public final String getDesiredAssets() {
        if (this.mDesiredAssets == null) {
            return "";
        }
        String result = TextUtils.join(",", this.mDesiredAssets.toArray());
        return result;
    }
}
