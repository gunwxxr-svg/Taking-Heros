package com.smaato.soma.video.utilities;

import com.google.android.exoplayer2.C;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class DiskLruCacheUtil {
    static final Charset US_ASCII = null;
    static final Charset UTF_8 = null;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/video/utilities/DiskLruCacheUtil;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/utilities/DiskLruCacheUtil;-><clinit>()V");
            safedk_DiskLruCacheUtil_clinit_fd0733604175125e50ce35dd98fdd807();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/utilities/DiskLruCacheUtil;-><clinit>()V");
        }
    }

    static void safedk_DiskLruCacheUtil_clinit_fd0733604175125e50ce35dd98fdd807() {
        US_ASCII = Charset.forName(C.ASCII_NAME);
        UTF_8 = Charset.forName("UTF-8");
    }

    private DiskLruCacheUtil() {
    }

    static String readFully(Reader reader) throws IOException {
        try {
            StringWriter writer = new StringWriter();
            char[] buffer = new char[1024];
            while (true) {
                int count = reader.read(buffer);
                if (count != -1) {
                    writer.write(buffer, 0, count);
                } else {
                    return writer.toString();
                }
            }
        } finally {
            reader.close();
        }
    }

    static void deleteContents(File dir) throws IOException {
        File[] files = SmaatoSOMASDKFilesBridge.fileListFiles(dir);
        if (files == null) {
            throw new IOException("not a readable directory: " + dir);
        }
        for (File file : files) {
            if (file.isDirectory()) {
                deleteContents(file);
            }
            if (!SmaatoSOMASDKFilesBridge.fileDelete(file)) {
                throw new IOException("failed to delete file: " + file);
            }
        }
    }

    static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException rethrown) {
                throw rethrown;
            } catch (Exception e) {
            }
        }
    }
}
