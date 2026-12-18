package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.PrintWriter;
import java.io.Writer;

/* JADX INFO: compiled from: PicassoSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class PicassoFilesBridge {
    public static boolean fileExists(File targetInstance) {
        Logger.d("PicassoFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/PicassoFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.squareup.picasso")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("PicassoFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/PicassoFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.squareup.picasso")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("PicassoFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/PicassoFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }
}
