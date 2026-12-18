package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: FasterXMLJacksonSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class FasterXMLJacksonFilesBridge {
    public static FileOutputStream fileOutputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("FasterXMLJacksonFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FasterXMLJacksonFilesBridge;->fileOutputStreamCtor(Ljava/io/File;)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("com.fasterxml.jackson")) {
            return new FileOutputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(File file) throws FileNotFoundException {
        Logger.d("FasterXMLJacksonFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FasterXMLJacksonFilesBridge;->fileInputStreamCtor(Ljava/io/File;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.fasterxml.jackson")) {
            return new FileInputStream(file);
        }
        throw new FileNotFoundException();
    }

    public static FileInputStream fileInputStreamCtor(String path) throws FileNotFoundException {
        Logger.d("FasterXMLJacksonFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/FasterXMLJacksonFilesBridge;->fileInputStreamCtor(Ljava/lang/String;)Ljava/io/FileInputStream;");
        if (FilesBridge.isFilesEnabled("com.fasterxml.jackson")) {
            return new FileInputStream(path);
        }
        throw new FileNotFoundException();
    }
}
