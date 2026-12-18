package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.Writer;

/* JADX INFO: compiled from: UnityAdsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class UnityAdsFilesBridge {
    public static boolean fileCanRead(File targetInstance) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileCanRead(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return targetInstance.canRead();
        }
        return false;
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.unity3d.ads") ? targetInstance.getName() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.unity3d.ads") ? targetInstance.listFiles() : new File[0];
    }

    public static File[] fileListFiles(File targetInstance, FilenameFilter filter) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileListFiles(Ljava/io/File;Ljava/io/FilenameFilter;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.unity3d.ads") ? targetInstance.listFiles(filter) : new File[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileSetReadable(File targetInstance, boolean readable, boolean ownerOnly) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileSetReadable(Ljava/io/File;ZZ)Z");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return targetInstance.setReadable(readable, ownerOnly);
        }
        return false;
    }

    public static FileReader fileReaderCtor(File file) throws FileNotFoundException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileReaderCtor(Ljava/io/File;)Ljava/io/FileReader;");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return new FileReader(file);
        }
        throw new FileNotFoundException();
    }

    public static PrintWriter printWriterCtor(Writer wr, boolean autoFlush) {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->printWriterCtor(Ljava/io/Writer;Z)Ljava/io/PrintWriter;");
        return new PrintWriter(wr, autoFlush);
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file, boolean append) throws FileNotFoundException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileOutputStreamCtor(Ljava/io/File;Z)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return new FileOutputStream(file, append);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileOutputStreamCtor(Ljava/lang/String;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return new FileOutputStream(path);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[B)V");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            targetInstance.write(buffer);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static int fileInputStreamRead(FileInputStream targetInstance, byte[] buffer, int byteOffset, int byteCount) throws IOException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->fileInputStreamRead(Ljava/io/FileInputStream;[BII)I");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return targetInstance.read(buffer, byteOffset, byteCount);
        }
        throw new IOException();
    }

    public static RandomAccessFile randomAccessFileCtor(String fileName, String mode) throws FileNotFoundException {
        Logger.d("UnityAdsFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/UnityAdsFilesBridge;->randomAccessFileCtor(Ljava/lang/String;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled("com.unity3d.ads")) {
            return new RandomAccessFile(fileName, mode);
        }
        throw new FileNotFoundException();
    }
}
