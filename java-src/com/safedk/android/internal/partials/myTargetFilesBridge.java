package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;

/* JADX INFO: compiled from: myTargetSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class myTargetFilesBridge {
    public static boolean fileCanWrite(File targetInstance) {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileCanWrite(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.my.target")) {
            return targetInstance.canWrite();
        }
        return false;
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.my.target")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.my.target")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.my.target") ? targetInstance.getPath() : new String();
    }

    public static File[] fileListFiles(File targetInstance, FilenameFilter filter) {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileListFiles(Ljava/io/File;Ljava/io/FilenameFilter;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.my.target") ? targetInstance.listFiles(filter) : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.my.target")) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileSetLastModified(File targetInstance, long time) {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileSetLastModified(Ljava/io/File;J)Z");
        if (FilesBridge.isFilesEnabled("com.my.target")) {
            return targetInstance.setLastModified(time);
        }
        return false;
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.my.target")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("myTargetFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/myTargetFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.my.target")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }
}
