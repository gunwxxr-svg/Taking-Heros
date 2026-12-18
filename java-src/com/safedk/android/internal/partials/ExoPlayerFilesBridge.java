package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: ExoPlayerSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ExoPlayerFilesBridge {
    public static File fileCreateTempFile(String prefix, String suffix, File directory) throws IOException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileCreateTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return File.createTempFile(prefix, suffix, directory);
        }
        throw new IOException();
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.google.android.exoplayer") ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.google.android.exoplayer") ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.google.android.exoplayer") ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer, int offset, int count) throws IOException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[BII)V");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            targetInstance.write(buffer, offset, count);
            return;
        }
        throw new IOException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[B)V");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            targetInstance.write(buffer);
            return;
        }
        throw new IOException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, int oneByte) throws IOException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;I)V");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            targetInstance.write(oneByte);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(FileDescriptor fd) {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileInputStreamCtor(Ljava/io/FileDescriptor;)Ljava/io/FileInputStream;");
        return new FileInputStream(fd);
    }

    public static int fileInputStreamRead(FileInputStream targetInstance, byte[] buffer, int byteOffset, int byteCount) throws IOException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->fileInputStreamRead(Ljava/io/FileInputStream;[BII)I");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return targetInstance.read(buffer, byteOffset, byteCount);
        }
        throw new IOException();
    }

    public static RandomAccessFile randomAccessFileCtor(String fileName, String mode) throws FileNotFoundException {
        Logger.d("ExoPlayerFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ExoPlayerFilesBridge;->randomAccessFileCtor(Ljava/lang/String;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled("com.google.android.exoplayer")) {
            return new RandomAccessFile(fileName, mode);
        }
        throw new FileNotFoundException();
    }
}
