package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.Writer;

/* JADX INFO: compiled from: AdColonySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AdColonyFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.f) ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static String[] fileList(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileList(Ljava/io/File;)[Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.f) ? targetInstance.list() : new String[0];
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.f) ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileOutputStreamCtor(Ljava/lang/String;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return new FileOutputStream(path);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer, int offset, int count) throws IOException {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[BII)V");
        if (FilesBridge.isFilesEnabled(b.f)) {
            targetInstance.write(buffer, offset, count);
            return;
        }
        throw new IOException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[B)V");
        if (FilesBridge.isFilesEnabled(b.f)) {
            targetInstance.write(buffer);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->fileInputStreamCtor(Ljava/lang/String;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return new FileInputStream(path);
        }
        throw new FileNotFoundException();
    }

    public static RandomAccessFile randomAccessFileCtor(File file, String mode) throws FileNotFoundException {
        Logger.d("AdColonyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/AdColonyFilesBridge;->randomAccessFileCtor(Ljava/io/File;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled(b.f)) {
            return new RandomAccessFile(file, mode);
        }
        throw new FileNotFoundException();
    }
}
