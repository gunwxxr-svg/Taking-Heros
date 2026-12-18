package com.safedk.android.internal.partials;

import android.content.Context;
import android.support.annotation.RequiresApi;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;

/* JADX INFO: compiled from: HyprMXSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class HyprMXFilesBridge {
    public static boolean fileCreateNewFile(File targetInstance) throws IOException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileCreateNewFile(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.createNewFile();
        }
        throw new IOException();
    }

    public static File fileCreateTempFile(String prefix, String suffix, File directory) throws IOException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileCreateTempFile(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;)Ljava/io/File;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return File.createTempFile(prefix, suffix, directory);
        }
        throw new IOException();
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.hyprmx") ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.hyprmx") ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileInputStream contextOpenFileInput(Context targetInstance, String name) throws FileNotFoundException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->contextOpenFileInput(Landroid/content/Context;Ljava/lang/String;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.openFileInput(name);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream contextOpenFileOutput(Context targetInstance, String name, int mode) throws FileNotFoundException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->contextOpenFileOutput(Landroid/content/Context;Ljava/lang/String;I)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return targetInstance.openFileOutput(name, mode);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file, boolean append) throws FileNotFoundException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileOutputStreamCtor(Ljava/io/File;Z)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return new FileOutputStream(file, append);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->fileInputStreamCtor(Ljava/lang/String;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return new FileInputStream(path);
        }
        throw new FileNotFoundException();
    }

    @RequiresApi(api = 26)
    public static InputStream filesNewInputStream(Path path, OpenOption... options) throws IOException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->filesNewInputStream(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/InputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return Files.newInputStream(path, options);
        }
        throw new IOException();
    }

    @RequiresApi(api = 26)
    public static OutputStream filesNewOutputStream(Path path, OpenOption... options) throws IOException {
        Logger.d("HyprMXFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/HyprMXFilesBridge;->filesNewOutputStream(Ljava/nio/file/Path;[Ljava/nio/file/OpenOption;)Ljava/io/OutputStream;");
        if (FilesBridge.isFilesEnabled("com.hyprmx")) {
            return Files.newOutputStream(path, options);
        }
        throw new IOException();
    }
}
