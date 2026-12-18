package com.google.ads.interactivemedia.v3.api;

import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes4.dex */
public interface AdsManager extends BaseManager {
    void clicked();

    void discardAdBreak();

    List<Float> getAdCuePoints();

    void pause();

    void requestNextAdBreak();

    void resume();

    void skip();

    void start();
}
