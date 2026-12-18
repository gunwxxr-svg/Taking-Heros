package com.google.ads.interactivemedia.v3.api;

import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public interface StreamManager extends BaseManager {
    AdProgressInfo getAdProgressInfo();

    double getContentTimeForStreamTime(double d);

    List<CuePoint> getCuePoints();

    CuePoint getPreviousCuePointForStreamTime(double d);

    String getStreamId();

    double getStreamTimeForContentTime(double d);
}
