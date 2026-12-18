package com.safedk.android.internal.partials;

import android.support.annotation.RequiresApi;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: OkHttpSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class OkHttpFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static long fileLength(File targetInstance) {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled("okhttp3") ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static RandomAccessFile randomAccessFileCtor(File file, String mode) throws FileNotFoundException {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->randomAccessFileCtor(Ljava/io/File;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return new RandomAccessFile(file, mode);
        }
        throw new FileNotFoundException();
    }

    @RequiresApi(api = 26)
    public static int fileChannelRead(FileChannel targetInstance, ByteBuffer dst, long position) throws IOException {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileChannelRead(Ljava/nio/channels/FileChannel;Ljava/nio/ByteBuffer;J)I");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return targetInstance.read(dst, position);
        }
        throw new IOException();
    }

    @RequiresApi(api = 26)
    public static int fileChannelWrite(FileChannel targetInstance, ByteBuffer src, long position) throws IOException {
        Logger.d("OkHttpFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/OkHttpFilesBridge;->fileChannelWrite(Ljava/nio/channels/FileChannel;Ljava/nio/ByteBuffer;J)I");
        if (FilesBridge.isFilesEnabled("okhttp3")) {
            return targetInstance.write(src, position);
        }
        throw new IOException();
    }
}
