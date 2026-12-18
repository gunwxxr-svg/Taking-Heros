package com.safedk.android.internal.partials;

import android.content.Context;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: TapJoySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class TapJoyFilesBridge {
    public static File fileCreateTempFile(String prefix, String suffix, File directory) throws IOException {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileCreateTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return File.createTempFile(prefix, suffix, directory);
        }
        throw new IOException();
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.m) ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.m) ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.m) ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileOutputStream contextOpenFileOutput(Context targetInstance, String name, int mode) throws FileNotFoundException {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->contextOpenFileOutput(Landroid/content/Context;Ljava/lang/String;I)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.openFileOutput(name, mode);
        }
        throw new FileNotFoundException();
    }

    public static boolean contextDeleteFile(Context targetInstance, String name) {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->contextDeleteFile(Landroid/content/Context;Ljava/lang/String;)Z");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return targetInstance.deleteFile(name);
        }
        return false;
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer, int offset, int count) throws IOException {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[BII)V");
        if (FilesBridge.isFilesEnabled(b.m)) {
            targetInstance.write(buffer, offset, count);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("TapJoyFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/TapJoyFilesBridge;->fileInputStreamCtor(Ljava/lang/String;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.m)) {
            return new FileInputStream(path);
        }
        throw new FileNotFoundException();
    }
}
