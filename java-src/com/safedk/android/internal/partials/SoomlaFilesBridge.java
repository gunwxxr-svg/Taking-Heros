package com.safedk.android.internal.partials;

import com.safedk.android.utils.Logger;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: SoomlaSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SoomlaFilesBridge {
    public static RandomAccessFile randomAccessFileCtor(String fileName, String mode) throws FileNotFoundException {
        Logger.d("SoomlaFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SoomlaFilesBridge;->randomAccessFileCtor(Ljava/lang/String;Ljava/lang/String;)Ljava/io/RandomAccessFile;");
        if (FilesBridge.isFilesEnabled("com.soomla")) {
            return new RandomAccessFile(fileName, mode);
        }
        throw new FileNotFoundException();
    }
}
