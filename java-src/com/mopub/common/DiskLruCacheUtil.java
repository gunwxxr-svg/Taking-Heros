package com.mopub.common;

import com.google.android.exoplayer2.C;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoPubFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public final class DiskLruCacheUtil {
    static final Charset US_ASCII = null;
    static final Charset UTF_8 = null;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/DiskLruCacheUtil;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/DiskLruCacheUtil;-><clinit>()V");
            safedk_DiskLruCacheUtil_clinit_844f3eff4935807d9de9d370f27ff3ba();
            startTimeStats.stopMeasure("Lcom/mopub/common/DiskLruCacheUtil;-><clinit>()V");
        }
    }

    static void safedk_DiskLruCacheUtil_clinit_844f3eff4935807d9de9d370f27ff3ba() {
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
        File[] files = MoPubFilesBridge.fileListFiles(dir);
        if (files == null) {
            throw new IOException("not a readable directory: " + dir);
        }
        for (File file : files) {
            if (file.isDirectory()) {
                deleteContents(file);
            }
            if (!MoPubFilesBridge.fileDelete(file)) {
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
