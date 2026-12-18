package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

/* JADX INFO: compiled from: VungleSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class VungleFilesBridge {
    public static boolean fileCreateNewFile(File targetInstance) throws IOException {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileCreateNewFile(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return targetInstance.createNewFile();
        }
        throw new IOException();
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.b) ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.b) ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static String[] fileList(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileList(Ljava/io/File;)[Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.b) ? targetInstance.list() : new String[0];
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.b) ? targetInstance.listFiles() : new File[0];
    }

    public static File[] fileListFiles(File targetInstance, FilenameFilter filter) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileListFiles(Ljava/io/File;Ljava/io/FilenameFilter;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.b) ? targetInstance.listFiles(filter) : new File[0];
    }

    public static File[] fileListFiles(File targetInstance, FileFilter filter) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileListFiles(Ljava/io/File;Ljava/io/FileFilter;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.b) ? targetInstance.listFiles(filter) : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileWriter fileWriterCtor(File file, boolean append) throws IOException {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileWriterCtor(Ljava/io/File;Z)Ljava/io/FileWriter;");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return new FileWriter(file, append);
        }
        throw new IOException();
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileOutputStreamCtor(Ljava/lang/String;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return new FileOutputStream(path);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[B)V");
        if (FilesBridge.isFilesEnabled(b.b)) {
            targetInstance.write(buffer);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("VungleFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/VungleFilesBridge;->fileInputStreamCtor(Ljava/lang/String;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.b)) {
            return new FileInputStream(path);
        }
        throw new FileNotFoundException();
    }
}
