package com.google.android.bee7.repackaged.exoplayer.hls;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class HlsMasterPlaylist extends HlsPlaylist {
    public final List<Variant> variants;

    public HlsMasterPlaylist(String baseUri, List<Variant> variants) {
        super(baseUri, 0);
        this.variants = variants;
    }
}
