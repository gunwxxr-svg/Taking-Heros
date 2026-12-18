package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: compiled from: AvocarrotSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AvocarrotFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("AvocarrotFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AvocarrotFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.avocarrot")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("AvocarrotFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AvocarrotFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.avocarrot")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("AvocarrotFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AvocarrotFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.avocarrot") ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("AvocarrotFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AvocarrotFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.avocarrot")) {
            return targetInstance.mkdirs();
        }
        return false;
    }
}
