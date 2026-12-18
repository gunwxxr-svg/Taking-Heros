package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

/* JADX INFO: compiled from: MoPubSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MoPubFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.mopub") ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.mopub") ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.mopub") ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file, boolean append) throws FileNotFoundException {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileOutputStreamCtor(Ljava/io/File;Z)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return new FileOutputStream(file, append);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[B)V");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            targetInstance.write(buffer);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("MoPubFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MoPubFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.mopub")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }
}
