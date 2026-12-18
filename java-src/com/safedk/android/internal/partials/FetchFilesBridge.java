package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: FetchSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FetchFilesBridge {
    public static boolean fileCreateNewFile(File targetInstance) throws IOException {
        Logger.d("FetchFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FetchFilesBridge;->fileCreateNewFile(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.createNewFile();
        }
        throw new IOException();
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("FetchFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FetchFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("FetchFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FetchFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.exists();
        }
        return false;
    }

    public static long fileLength(File targetInstance) {
        Logger.d("FetchFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FetchFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("FetchFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FetchFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(BuildConfig.APPLICATION_ID)) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static RandomAccessFile randomAccessFileCtor(String fileName, String mode) throws FileNotFoundException {
        Logger.d("FetchFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FetchFilesBridge;->randomAccessFileCtor(Ljava/lang/String;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled(BuildConfig.APPLICATION_ID)) {
            return new RandomAccessFile(fileName, mode);
        }
        throw new FileNotFoundException();
    }
}
