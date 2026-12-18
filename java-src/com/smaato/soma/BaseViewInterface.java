package com.smaato.soma;

/* JADX INFO: loaded from: classes2.dex */
public interface BaseViewInterface extends StandardPublisherMethods {
    int getBackgroundColor();

    boolean isScalingEnabled();

    void setBackgroundColor(int i);

    void setBannerStateListener(BannerStateListener bannerStateListener);

    void setScalingEnabled(boolean z);
}
