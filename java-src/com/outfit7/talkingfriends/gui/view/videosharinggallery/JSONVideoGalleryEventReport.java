package com.outfit7.talkingfriends.gui.view.videosharinggallery;

/* JADX INFO: loaded from: classes2.dex */
public class JSONVideoGalleryEventReport {
    public static final String MAGIC_SHA1 = "080utf1t808";
    private int down;
    private int flag;
    private int up;
    private String videoId;

    public JSONVideoGalleryEventReport(String videoId, boolean thumbUp, boolean thumbDown, boolean offensive) {
        this.up = 0;
        this.down = 0;
        this.flag = 0;
        this.videoId = videoId;
        if (thumbUp) {
            this.up = 1;
        }
        if (thumbDown) {
            this.down = 1;
        }
        if (offensive) {
            this.flag = 1;
        }
    }

    public void rateUp() {
        this.up = 1;
        this.down = 0;
    }

    public void rateDown() {
        this.down = 1;
        this.up = 0;
    }

    public void rateOffensive() {
        this.flag = 1;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public int getUp() {
        return this.up;
    }

    public int getDown() {
        return this.down;
    }

    public int getFlag() {
        return this.flag;
    }
}
