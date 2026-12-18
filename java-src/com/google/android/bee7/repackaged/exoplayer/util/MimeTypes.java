package com.google.android.bee7.repackaged.exoplayer.util;

/* JADX INFO: loaded from: classes3.dex */
public class MimeTypes {
    public static final String APPLICATION_EIA608 = "application/eia-608";
    public static final String APPLICATION_ID3 = "application/id3";
    public static final String APPLICATION_M3U8 = "application/x-mpegURL";
    public static final String AUDIO_AAC = "audio/mp4a-latm";
    public static final String AUDIO_AC3 = "audio/ac3";
    public static final String AUDIO_EC3 = "audio/eac3";
    public static final String BASE_TYPE_APPLICATION = "application";
    public static final String BASE_TYPE_AUDIO = "audio";
    public static final String BASE_TYPE_VIDEO = "video";
    public static final String VIDEO_H264 = "video/avc";

    private MimeTypes() {
    }

    public static String getTopLevelType(String mimeType) {
        int indexOfSlash = mimeType.indexOf(47);
        if (indexOfSlash == -1) {
            throw new IllegalArgumentException("Invalid mime type: " + mimeType);
        }
        return mimeType.substring(0, indexOfSlash);
    }

    public static boolean isAudio(String mimeType) {
        return getTopLevelType(mimeType).equals("audio");
    }

    public static boolean isVideo(String mimeType) {
        return getTopLevelType(mimeType).equals("video");
    }

    public static int getEncodingForMimeType(String mimeType) {
        if ("audio/ac3".equals(mimeType)) {
            return 5;
        }
        if ("audio/eac3".equals(mimeType)) {
            return 6;
        }
        return isAudio(mimeType) ? 2 : 0;
    }

    public static boolean isPassthroughAudio(String mimeType) {
        return "audio/ac3".equals(mimeType) || "audio/eac3".equals(mimeType);
    }
}
