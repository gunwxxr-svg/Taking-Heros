package com.google.obf;

import com.google.ads.interactivemedia.v3.api.StreamDisplayContainer;
import com.google.ads.interactivemedia.v3.api.player.VideoStreamPlayer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class hq extends gx implements StreamDisplayContainer {
    private VideoStreamPlayer a;

    @Override // com.google.ads.interactivemedia.v3.api.StreamDisplayContainer
    public VideoStreamPlayer getVideoStreamPlayer() {
        return this.a;
    }

    @Override // com.google.ads.interactivemedia.v3.api.StreamDisplayContainer
    public void setVideoStreamPlayer(VideoStreamPlayer videoStreamPlayer) {
        this.a = videoStreamPlayer;
    }
}
