package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: SmaatoSOMASDKSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SmaatoSOMASDKFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.smaato") ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.smaato") ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file, boolean append) throws FileNotFoundException {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileOutputStreamCtor(Ljava/io/File;Z)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return new FileOutputStream(file, append);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer, int offset, int count) throws IOException {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[BII)V");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            targetInstance.write(buffer, offset, count);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("SmaatoSOMASDKFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SmaatoSOMASDKFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.smaato")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }
}
