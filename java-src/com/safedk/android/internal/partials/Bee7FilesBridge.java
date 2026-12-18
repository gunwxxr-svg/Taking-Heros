package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;

/* JADX INFO: compiled from: Bee7SourceFile */
/* JADX INFO: loaded from: classes.dex */
public class Bee7FilesBridge {
    public static boolean fileCanRead(File targetInstance) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileCanRead(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return targetInstance.canRead();
        }
        return false;
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.bee7") ? targetInstance.getName() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static String[] fileList(File targetInstance) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileList(Ljava/io/File;)[Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.bee7") ? targetInstance.list() : new String[0];
    }

    public static File[] fileListFiles(File targetInstance, FileFilter filter) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileListFiles(Ljava/io/File;Ljava/io/FileFilter;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.bee7") ? targetInstance.listFiles(filter) : new File[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static FileReader fileReaderCtor(File file) throws FileNotFoundException {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileReaderCtor(Ljava/io/File;)Ljava/io/FileReader;");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return new FileReader(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("Bee7Files|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/Bee7FilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.bee7")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }
}
