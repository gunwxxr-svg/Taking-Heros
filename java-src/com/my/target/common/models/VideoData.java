package com.my.target.common.models;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.my.target.ag;
import com.my.target.g;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class VideoData extends ag<String> {
    private static final String M3U8 = ".m3u8";
    private int bitrate;
    private final boolean cacheable;

    @Nullable
    public static VideoData chooseBest(@NonNull List<VideoData> videoDatas, int videoQuality) {
        VideoData videoData = null;
        int i = 0;
        for (VideoData videoData2 : videoDatas) {
            int height = videoData2.getHeight();
            if (videoData == null || ((height <= videoQuality && i > videoQuality) || ((height <= videoQuality && height > i) || (height > videoQuality && height < i)))) {
                i = height;
            } else {
                videoData2 = videoData;
            }
            videoData = videoData2;
        }
        g.a("Accepted videoData quality = " + i + TtmlNode.TAG_P);
        return videoData;
    }

    @NonNull
    public static VideoData newVideoData(@NonNull String videoUrl, int width, int height) {
        return new VideoData(videoUrl, width, height);
    }

    private VideoData(@NonNull String videoUrl, int width, int height) {
        super(videoUrl);
        this.width = width;
        this.height = height;
        this.cacheable = !this.url.endsWith(M3U8);
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public void setBitrate(int bitrate) {
        this.bitrate = bitrate;
    }

    public boolean isCacheable() {
        return this.cacheable;
    }
}
