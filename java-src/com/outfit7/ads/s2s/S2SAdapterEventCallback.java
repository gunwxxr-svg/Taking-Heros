package com.outfit7.ads.s2s;

import com.outfit7.ads.interfaces.O7LoadStatus;

/* JADX INFO: loaded from: classes3.dex */
public interface S2SAdapterEventCallback {
    void adClicked();

    void adClosed(boolean z);

    void adLoadFailed(String str, O7LoadStatus o7LoadStatus);

    void adLoaded();

    void adShowFailed(String str);

    void adShown();

    boolean isTimeoutCalled();
}
