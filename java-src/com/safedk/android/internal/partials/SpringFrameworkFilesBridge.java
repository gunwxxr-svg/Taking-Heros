package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: SpringFrameworkSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SpringFrameworkFilesBridge {
    public static boolean fileCanRead(File targetInstance) {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileCanRead(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("org.springframework")) {
            return targetInstance.canRead();
        }
        return false;
    }

    public static boolean fileCanWrite(File targetInstance) {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileCanWrite(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("org.springframework")) {
            return targetInstance.canWrite();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("org.springframework")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("org.springframework") ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("org.springframework") ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("org.springframework")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("org.springframework")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileOutputStreamCtor(Ljava/lang/String;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("org.springframework")) {
            return new FileOutputStream(path);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("SpringFrameworkFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SpringFrameworkFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("org.springframework")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }
}
