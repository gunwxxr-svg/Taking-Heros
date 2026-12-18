package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.Writer;

/* JADX INFO: compiled from: ChartboostSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ChartboostFilesBridge {
    public static boolean fileCanRead(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileCanRead(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return targetInstance.canRead();
        }
        return false;
    }

    public static boolean fileDelete(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return targetInstance.exists();
        }
        return false;
    }

    public static String fileGetName(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileGetName(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.a) ? targetInstance.getName() : new String();
    }

    public static String fileGetPath(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileGetPath(Ljava/io/File;)Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.a) ? targetInstance.getPath() : new String();
    }

    public static long fileLength(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileLength(Ljava/io/File;)J");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return targetInstance.length();
        }
        return 0L;
    }

    public static String[] fileList(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileList(Ljava/io/File;)[Ljava/lang/String;");
        return FilesBridge.isFilesEnabled(b.a) ? targetInstance.list() : new String[0];
    }

    public static File[] fileListFiles(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileListFiles(Ljava/io/File;)[Ljava/io/File;");
        return FilesBridge.isFilesEnabled(b.a) ? targetInstance.listFiles() : new File[0];
    }

    public static boolean fileMkdir(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileMkdir(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return targetInstance.mkdir();
        }
        return false;
    }

    public static boolean fileMkdirs(File targetInstance) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileMkdirs(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return targetInstance.mkdirs();
        }
        return false;
    }

    public static boolean fileRenameTo(File targetInstance, File newPath) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileRenameTo(Ljava/io/File;Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return targetInstance.renameTo(newPath);
        }
        return false;
    }

    public static FileReader fileReaderCtor(File file) throws FileNotFoundException {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileReaderCtor(Ljava/io/File;)Ljava/io/FileReader;");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return new FileReader(file);
        }
        throw new FileNotFoundException();
    }

    public static PrintWriter printWriterCtor(Writer wr) {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->printWriterCtor(Ljava/io/Writer;)Ljava/io/PrintWriter;");
        return new PrintWriter(wr);
    }

    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static RandomAccessFile randomAccessFileCtor(File file, String mode) throws FileNotFoundException {
        Logger.d("ChartboostFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/ChartboostFilesBridge;->randomAccessFileCtor(Ljava/io/File;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled(b.a)) {
            return new RandomAccessFile(file, mode);
        }
        throw new FileNotFoundException();
    }
}
