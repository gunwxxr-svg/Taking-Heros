package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.Writer;

/* JADX INFO: compiled from: IQzoneSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class IQzoneFilesBridge {
    public static boolean fileCanExecute(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileCanExecute(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.canExecute();
        }
        return false;
    }

    public static boolean fileCanRead(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileCanRead(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.canRead();
        }
        return false;
    }

    public static boolean fileCanWrite(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileCanWrite(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.canWrite();
        }
        return false;
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.IQzone") ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static String[] fileList(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileList(Ljava/io/File;)[Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.IQzone") ? targetInstance.list() : new String[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static int fileInputStreamRead(FileInputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->fileInputStreamRead(Ljava/io/FileInputStream;[B)I");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return targetInstance.read(buffer);
        }
        throw new IOException();
    }

    public static RandomAccessFile randomAccessFileCtor(File file, String mode) throws FileNotFoundException {
        Logger.d("IQzoneFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/IQzoneFilesBridge;->randomAccessFileCtor(Ljava/io/File;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled("com.IQzone")) {
            return new RandomAccessFile(file, mode);
        }
        throw new FileNotFoundException();
    }
}
