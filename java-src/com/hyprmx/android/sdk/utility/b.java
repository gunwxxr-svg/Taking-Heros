package com.hyprmx.android.sdk.utility;

import com.google.android.exoplayer2.C;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
final class b {
    static final Charset a = null;
    static final Charset b = null;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/utility/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/utility/b;-><clinit>()V");
            safedk_b_clinit_ae54af1f9f837d10b44040f8380eebc6();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/utility/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_ae54af1f9f837d10b44040f8380eebc6() {
        a = Charset.forName(C.ASCII_NAME);
        b = Charset.forName("UTF-8");
    }

    static String a(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    return stringWriter.toString();
                }
            }
        } finally {
            reader.close();
        }
    }

    static void a(File file) throws IOException {
        File[] fileArrFileListFiles = HyprMXFilesBridge.fileListFiles(file);
        if (fileArrFileListFiles == null) {
            throw new IOException("not a readable directory: " + file);
        }
        for (File file2 : fileArrFileListFiles) {
            if (file2.isDirectory()) {
                a(file2);
            }
            if (!HyprMXFilesBridge.fileDelete(file2)) {
                throw new IOException("failed to delete file: " + file2);
            }
        }
        if (!HyprMXFilesBridge.fileDelete(file)) {
            throw new IOException("failed to delete directory file: " + file);
        }
    }

    static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
            }
        }
    }
}
