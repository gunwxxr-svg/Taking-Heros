package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: inMobiSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class inMobiFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.l)) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.l)) {
            return targetInstance.exists();
        }
        return false;
    }

    public static long fileLength(File targetInstance) {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled(b.l)) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.l) ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.l)) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.l)) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.l)) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static int fileInputStreamRead(FileInputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("inMobiFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/inMobiFilesBridge;->fileInputStreamRead(Ljava/io/FileInputStream;[B)I");
        if (FilesBridge.isFilesEnabled(b.l)) {
            return targetInstance.read(buffer);
        }
        throw new IOException();
    }
}
