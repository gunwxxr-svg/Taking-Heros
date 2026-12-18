package com.google.android.bee7.repackaged.exoplayer.hls;

import com.google.android.bee7.repackaged.exoplayer.chunk.Format;
import com.google.android.bee7.repackaged.exoplayer.chunk.FormatWrapper;

/* JADX INFO: loaded from: classes2.dex */
public final class Variant implements FormatWrapper {
    public final Format format;
    public final String url;

    public Variant(int index, String url, int bitrate, String codecs, int width, int height) {
        this.url = url;
        this.format = new Format(Integer.toString(index), "application/x-mpegURL", width, height, -1.0f, -1, -1, bitrate, null, codecs);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.chunk.FormatWrapper
    public Format getFormat() {
        return this.format;
    }
}
