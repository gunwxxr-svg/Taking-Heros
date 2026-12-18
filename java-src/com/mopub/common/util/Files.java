package com.mopub.common.util;

import com.safedk.android.internal.partials.MoPubFilesBridge;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class Files {
    public static File createDirectory(String absolutePath) {
        if (absolutePath == null) {
            return null;
        }
        File directory = new File(absolutePath);
        if (!MoPubFilesBridge.fileExists(directory) || !directory.isDirectory()) {
            if (MoPubFilesBridge.fileMkdirs(directory) && directory.isDirectory()) {
                return directory;
            }
            return null;
        }
        return directory;
    }

    public static int intLength(File file) {
        if (file == null) {
            return 0;
        }
        long length = MoPubFilesBridge.fileLength(file);
        if (length < 2147483647L) {
            return (int) length;
        }
        return Integer.MAX_VALUE;
    }
}
