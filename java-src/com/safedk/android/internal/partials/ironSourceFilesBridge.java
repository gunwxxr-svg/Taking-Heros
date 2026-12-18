package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

/* JADX INFO: compiled from: ironSourceSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ironSourceFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.e) ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.e) ? targetInstance.getPath() : new String();
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.e) ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileWriter fileWriterCtor(File file) throws IOException {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileWriterCtor(Ljava/io/File;)Ljava/io/FileWriter;");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return new FileWriter(file);
        }
        throw new IOException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer, int offset, int count) throws IOException {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[BII)V");
        if (FilesBridge.isFilesEnabled(b.e)) {
            targetInstance.write(buffer, offset, count);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("ironSourceFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ironSourceFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.e)) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }
}
