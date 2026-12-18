package com.smaato.soma;

/* JADX INFO: loaded from: classes.dex */
public class AdSettings implements AdSettingsInterface {
    private String nativeSupport;
    private AdType mAdType = AdType.ALL;
    private boolean formatStrict = true;
    private AdDimension mAdDimension = AdDimension.DEFAULT;
    private int mbannerWidth = 0;
    private int mbannerHeight = 0;
    private long mPublisherId = 0;
    private long mAdspaceId = 0;
    private boolean httpsOnly = false;
    private boolean dimensionStrict = true;

    public boolean isHttpsOnly() {
        return this.httpsOnly;
    }

    public void setHttpsOnly(boolean httpsOnly) {
        this.httpsOnly = httpsOnly;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public final long getPublisherId() {
        return this.mPublisherId;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public final void setPublisherId(long publisherId) {
        this.mPublisherId = publisherId;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public final long getAdspaceId() {
        return this.mAdspaceId;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public final void setAdspaceId(long adspaceId) {
        this.mAdspaceId = adspaceId;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    @Deprecated
    public final AdType getAdType() {
        return this.mAdType;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public final void setAdType(AdType adType) {
        if (adType == null) {
            throw new IllegalArgumentException("adType must not be null");
        }
        this.mAdType = adType;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public final AdDimension getAdDimension() {
        return this.mAdDimension;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public final void setAdDimension(AdDimension adDimension) {
        if (adDimension == null) {
            throw new IllegalArgumentException("adDimension must not be null");
        }
        this.mAdDimension = adDimension;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public int getBannerWidth() {
        return this.mbannerWidth;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public void setBannerWidth(int mbannerWidth) {
        this.mbannerWidth = mbannerWidth;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public int getBannerHeight() {
        return this.mbannerHeight;
    }

    @Override // com.smaato.soma.AdSettingsInterface
    public void setBannerHeight(int mbannerHeight) {
        this.mbannerHeight = mbannerHeight;
    }

    public boolean isDimensionStrict() {
        return this.dimensionStrict;
    }

    public void setDimensionStrict(boolean dimensionStrict) {
        this.dimensionStrict = dimensionStrict;
    }

    public boolean isFormatStrict() {
        return this.formatStrict;
    }

    public void setFormatStrict(boolean formatStrict) {
        this.formatStrict = formatStrict;
    }

    public void setNativeSupport(String nativeSupport) {
        this.nativeSupport = nativeSupport;
    }

    public String getNativeSupport() {
        return this.nativeSupport;
    }
}
