package com.safedk.android.internal.partials;

import android.content.Context;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Writer;

/* JADX INFO: compiled from: MintegralSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MintegralFilesBridge {
    public static boolean fileCanRead(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileCanRead(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.canRead();
        }
        return false;
    }

    public static boolean fileCreateNewFile(File targetInstance) throws IOException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileCreateNewFile(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.createNewFile();
        }
        throw new IOException();
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.mintegral.msdk") ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.mintegral.msdk") ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static String[] fileList(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileList(Ljava/io/File;)[Ljava/lang/String;");
        return FilesBridge.isFilesEnabled("com.mintegral.msdk") ? targetInstance.list() : new String[0];
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.mintegral.msdk") ? targetInstance.listFiles() : new File[0];
    }

    public static File[] fileListFiles(File targetInstance, FileFilter filter) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileListFiles(Ljava/io/File;Ljava/io/FileFilter;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("com.mintegral.msdk") ? targetInstance.listFiles(filter) : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileReader fileReaderCtor(File file) throws FileNotFoundException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileReaderCtor(Ljava/io/File;)Ljava/io/FileReader;");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return new FileReader(file);
        }
        throw new FileNotFoundException();
    }

    public static FileWriter fileWriterCtor(File file) throws IOException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileWriterCtor(Ljava/io/File;)Ljava/io/FileWriter;");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return new FileWriter(file);
        }
        throw new IOException();
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }

    public static FileOutputStream contextOpenFileOutput(Context targetInstance, String name, int mode) throws FileNotFoundException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->contextOpenFileOutput(Landroid/content/Context;Ljava/lang/String;I)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.openFileOutput(name, mode);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileOutputStream fileOutputStreamCtor(File file, boolean append) throws FileNotFoundException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileOutputStreamCtor(Ljava/io/File;Z)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return new FileOutputStream(file, append);
        }
        throw new FileNotFoundException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer, int offset, int count) throws IOException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[BII)V");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            targetInstance.write(buffer, offset, count);
            return;
        }
        throw new IOException();
    }

    public static void fileOutputStreamWrite(FileOutputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileOutputStreamWrite(Ljava/io/FileOutputStream;[B)V");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            targetInstance.write(buffer);
            return;
        }
        throw new IOException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static int fileInputStreamRead(FileInputStream targetInstance, byte[] buffer) throws IOException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileInputStreamRead(Ljava/io/FileInputStream;[B)I");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.read(buffer);
        }
        throw new IOException();
    }

    public static int fileInputStreamRead(FileInputStream targetInstance, byte[] buffer, int byteOffset, int byteCount) throws IOException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileInputStreamRead(Ljava/io/FileInputStream;[BII)I");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.read(buffer, byteOffset, byteCount);
        }
        throw new IOException();
    }

    public static int fileInputStreamAvailable(FileInputStream targetInstance) throws IOException {
        Logger.d("MintegralFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/MintegralFilesBridge;->fileInputStreamAvailable(Ljava/io/FileInputStream;)I");
        if (FilesBridge.isFilesEnabled("com.mintegral.msdk")) {
            return targetInstance.available();
        }
        throw new IOException();
    }
}
