package com.outfit7.video.avi;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes.dex */
public class AviData {
    private String filePath;
    private int lengthInSeconds;
    private long sizeInBytes;

    public AviData(String filePath, int lengthInSeconds, long sizeInBytes) {
        this.filePath = filePath;
        this.lengthInSeconds = lengthInSeconds;
        this.sizeInBytes = sizeInBytes;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public int getLengthInSeconds() {
        return this.lengthInSeconds;
    }

    public void setLengthInSeconds(int lengthInSeconds) {
        this.lengthInSeconds = lengthInSeconds;
    }

    public long getSizeInBytes() {
        return this.sizeInBytes;
    }

    public void setSizeInBytes(long sizeInBytes) {
        this.sizeInBytes = sizeInBytes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AviData[file=").append(this.filePath);
        sb.append(", lengthInSeconds=").append(this.lengthInSeconds);
        sb.append(", sizeInBytes=").append(this.sizeInBytes);
        sb.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return sb.toString();
    }
}
