package com.google.obf;

import com.google.ads.interactivemedia.v3.api.AdsRenderingSettings;
import com.google.ads.interactivemedia.v3.api.UiElement;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.ironsource.sdk.constants.Constants;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public class gt implements AdsRenderingSettings {

    @fa(a = "uiElements")
    private Set<UiElement> c;

    @fa(a = "enablePreloading")
    private boolean d;

    @fa(a = "bitrate")
    private int a = -1;

    @fa(a = "mimeTypes")
    private List<String> b = null;

    @fa(a = "playAdsAfterTime")
    private double e = -1.0d;

    @fa(a = "disableUi")
    private boolean f = false;

    @fa(a = "loadVideoTimeout")
    private int g = -1;
    private boolean h = true;

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public int getBitrateKbps() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setBitrateKbps(int i) {
        this.a = i;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public List<String> getMimeTypes() {
        return this.b;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setMimeTypes(List<String> list) {
        this.b = list;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setUiElements(Set<UiElement> set) {
        this.c = set;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public boolean getEnablePreloading() {
        return this.d;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setEnablePreloading(boolean z) {
        this.d = z;
    }

    public String toString() {
        int i = this.a;
        String strValueOf = String.valueOf(this.b);
        String strValueOf2 = String.valueOf(this.c);
        boolean z = this.d;
        return new StringBuilder(String.valueOf(strValueOf).length() + TsExtractor.TS_STREAM_TYPE_SPLICE_INFO + String.valueOf(strValueOf2).length()).append("AdsRenderingSettings [bitrate=").append(i).append(", mimeTypes=").append(strValueOf).append(", uiElements=").append(strValueOf2).append(", enablePreloading=").append(z).append(", playAdsAfterTime=").append(this.e).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public boolean isRenderCompanions() {
        return this.h;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setRenderCompanions(boolean z) {
        this.h = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setPlayAdsAfterTime(double d) {
        this.e = d;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public void setDisableUi(boolean z) {
        this.f = z;
    }

    @Override // com.google.ads.interactivemedia.v3.api.AdsRenderingSettings
    public boolean getDisableUi() {
        return this.f;
    }
}
