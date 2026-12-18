package com.avocarrot.sdk.nativead.model;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.avocarrot.sdk.nativeassets.model.NativeAdData;
import com.avocarrot.sdk.vast.domain.VastMediaModel;
import com.avocarrot.sdk.vast.domain.VastModel;

/* JADX INFO: loaded from: classes.dex */
public class AdData {

    @NonNull
    public final NativeAdData.AdData coreAdData;

    @Nullable
    public final VastTag vastTag;

    private AdData(@NonNull NativeAdData.AdData coreAdData, @Nullable VastTag vastTag) {
        this.coreAdData = coreAdData;
        this.vastTag = vastTag;
    }

    @Nullable
    public VastMediaModel getMediaModel() {
        VastModel vastModel = getVastModel();
        if (vastModel != null) {
            return vastModel.mediaModel;
        }
        return null;
    }

    @Nullable
    @Deprecated
    public VastModel getVastModel() {
        if (this.vastTag != null) {
            return this.vastTag.vast;
        }
        return null;
    }

    @NonNull
    public Builder newBuilder() {
        return new Builder(this);
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class Builder {

        @NonNull
        private final NativeAdData.AdData.Builder adDataBuilder;

        @NonNull
        private VastTag.Builder vastTagBuilder;

        public Builder() {
            this.adDataBuilder = new NativeAdData.AdData.Builder();
            this.vastTagBuilder = new VastTag.Builder();
        }

        public Builder(@NonNull AdData origin) {
            this.adDataBuilder = origin.coreAdData.newBuilder();
            this.vastTagBuilder = origin.vastTag == null ? new VastTag.Builder() : origin.vastTag.newBuilder();
        }

        public Builder(@NonNull NativeAdData.AdData origin) {
            this.adDataBuilder = origin.newBuilder();
            this.vastTagBuilder = new VastTag.Builder();
        }

        @NonNull
        public Builder setImage(@NonNull NativeAdData.Setter<NativeAdData.AdData.Image.Builder> setter) {
            this.adDataBuilder.setImage(setter);
            return this;
        }

        @NonNull
        public Builder setIcon(@NonNull NativeAdData.Setter<NativeAdData.AdData.Image.Builder> setter) {
            this.adDataBuilder.setIcon(setter);
            return this;
        }

        @NonNull
        public Builder setVastTag(@NonNull NativeAdData.Setter<VastTag.Builder> setter) {
            this.vastTagBuilder = (VastTag.Builder) setter.set(this.vastTagBuilder);
            return this;
        }

        @NonNull
        public Builder setText(@Nullable String text) {
            this.adDataBuilder.setText(text);
            return this;
        }

        @NonNull
        public Builder setTitle(@Nullable String title) {
            this.adDataBuilder.setTitle(title);
            return this;
        }

        @NonNull
        public Builder setCallToAction(@Nullable String callToAction) {
            this.adDataBuilder.setCallToAction(callToAction);
            return this;
        }

        @NonNull
        public Builder setStarRating(@NonNull NativeAdData.Setter<NativeAdData.AdData.Rating.Builder> setter) {
            this.adDataBuilder.setStarRating(setter);
            return this;
        }

        @NonNull
        public Builder setAdChoice(@Nullable NativeAdData.AdData.AdChoice.Builder adChoice) {
            this.adDataBuilder.setAdChoice(adChoice);
            return this;
        }

        @NonNull
        public Builder setAdChoice(@NonNull NativeAdData.Setter<NativeAdData.AdData.AdChoice.Builder> setter) {
            this.adDataBuilder.setAdChoice(setter);
            return this;
        }

        @NonNull
        public AdData build() {
            NativeAdData.AdData coreAdData = this.adDataBuilder.build();
            if (coreAdData.vastTag != null) {
                this.vastTagBuilder.setXml(coreAdData.vastTag.xml);
            }
            return new AdData(coreAdData, this.vastTagBuilder.build());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class VastTag implements com.avocarrot.sdk.nativeassets.model.VastTag {

        @Nullable
        public final VastModel vast;

        @Nullable
        public final String xml;

        private VastTag(@Nullable String xml, @Nullable VastModel vast) {
            this.xml = xml;
            this.vast = vast;
        }

        @NonNull
        public Builder newBuilder() {
            return new Builder(this);
        }

        @Nullable
        public String getXml() {
            return this.xml;
        }

        public static class Builder {

            @Nullable
            private VastModel.Builder vast;

            @Nullable
            private String xml;

            public Builder() {
            }

            public Builder(@NonNull VastTag origin) {
                this.xml = origin.xml;
                this.vast = origin.vast == null ? null : origin.vast.newBuilder();
            }

            @NonNull
            public Builder setXml(@Nullable String xml) {
                this.xml = xml;
                return this;
            }

            @NonNull
            public Builder setVast(@Nullable VastModel vast) {
                this.vast = vast == null ? null : vast.newBuilder();
                return this;
            }

            @NonNull
            public Builder setVast(@NonNull VastModel.Setter<VastModel.Builder> setter) {
                if (this.vast == null) {
                    this.vast = new VastModel.Builder();
                }
                this.vast = (VastModel.Builder) setter.set(this.vast);
                return this;
            }

            @Nullable
            public VastTag build() {
                if (this.vast == null && TextUtils.isEmpty(this.xml)) {
                    return null;
                }
                return new VastTag(this.xml, this.vast == null ? null : this.vast.build());
            }
        }
    }
}
