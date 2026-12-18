package com.safedk.android.internal.partials;

import android.content.Context;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: compiled from: SuperAwesomeSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SuperAwesomeFilesBridge {
    public static boolean fileDelete(File targetInstance) {
        Logger.d("SuperAwesomeFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SuperAwesomeFilesBridge;->fileDelete(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("tv.superawesome")) {
            return targetInstance.delete();
        }
        return false;
    }

    public static boolean fileExists(File targetInstance) {
        Logger.d("SuperAwesomeFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SuperAwesomeFilesBridge;->fileExists(Ljava/io/File;)Z");
        if (FilesBridge.isFilesEnabled("tv.superawesome")) {
            return targetInstance.exists();
        }
        return false;
    }

    public static FileOutputStream contextOpenFileOutput(Context targetInstance, String name, int mode) throws FileNotFoundException {
        Logger.d("SuperAwesomeFiles|SafeDK: Partial-Files> Lcom/safedk/android/internal/partials/SuperAwesomeFilesBridge;->contextOpenFileOutput(Landroid/content/Context;Ljava/lang/String;I)Ljava/io/FileOutputStream;");
        if (FilesBridge.isFilesEnabled("tv.superawesome")) {
            return targetInstance.openFileOutput(name, mode);
        }
        throw new FileNotFoundException();
    }
}
