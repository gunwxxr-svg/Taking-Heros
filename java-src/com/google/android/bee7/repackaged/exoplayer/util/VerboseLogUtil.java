package com.google.android.bee7.repackaged.exoplayer.util;

/* JADX INFO: loaded from: classes4.dex */
public class VerboseLogUtil {
    private static volatile boolean enableAllTags;
    private static volatile String[] enabledTags;

    private VerboseLogUtil() {
    }

    public static boolean isTagEnabled(String tag) {
        if (enableAllTags) {
            return true;
        }
        String[] tags = enabledTags;
        if (tags == null || tags.length == 0) {
            return false;
        }
        for (String str : tags) {
            if (str.equals(tag)) {
                return true;
            }
        }
        return false;
    }
}
