package com.google.android.bee7.repackaged.exoplayer.extractor;

/* JADX INFO: loaded from: classes.dex */
public interface ExtractorOutput {
    void endTracks();

    void seekMap(SeekMap seekMap);

    TrackOutput track(int i);
}
