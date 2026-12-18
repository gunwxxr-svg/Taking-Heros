package com.inmobi.commons.core.utilities;

import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiFilesBridge;
import java.io.File;

/* JADX INFO: compiled from: FileUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static final String a = null;

    static {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/c;-><clinit>()V");
            safedk_c_clinit_b64a4fc5c7c956e03c96a7501f11bc27();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_b64a4fc5c7c956e03c96a7501f11bc27() {
        a = c.class.getSimpleName();
    }

    public static void a(File file) {
        try {
            if (inMobiFilesBridge.fileExists(file)) {
                File[] fileArrFileListFiles = inMobiFilesBridge.fileListFiles(file);
                if (fileArrFileListFiles != null) {
                    for (File file2 : fileArrFileListFiles) {
                        if (file2.isDirectory()) {
                            a(file2);
                        } else {
                            inMobiFilesBridge.fileDelete(file2);
                        }
                    }
                }
                inMobiFilesBridge.fileDelete(file);
            }
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in deleting directory; ").append(e.getMessage());
        }
    }

    public static long a(String str) {
        try {
            File file = new File(Uri.parse(str).getPath());
            if (inMobiFilesBridge.fileExists(file)) {
                return inMobiFilesBridge.fileLength(file);
            }
            return 0L;
        } catch (Exception e) {
            return 0L;
        }
    }
}
