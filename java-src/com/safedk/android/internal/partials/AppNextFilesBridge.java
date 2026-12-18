package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.io.Writer;

/* JADX INFO: compiled from: AppNextSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AppNextFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("AppNextFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AppNextFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.appnext")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("AppNextFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AppNextFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.appnext")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("AppNextFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AppNextFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.appnext") ? targetInstance.getPath() : new String();
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("AppNextFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AppNextFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.appnext") ? targetInstance.listFiles() : new File[0];
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("AppNextFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AppNextFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("AppNextFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AppNextFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.appnext")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }
}
