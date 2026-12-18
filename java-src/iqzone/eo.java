package iqzone;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VideoCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class eo {
    private static final Logger a = null;
    private static int b;
    private static File c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/eo;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/eo;-><clinit>()V");
            safedk_eo_clinit_772dce9146792aa3163f1f84131c1960();
            startTimeStats.stopMeasure("Liqzone/eo;-><clinit>()V");
        }
    }

    static void safedk_eo_clinit_772dce9146792aa3163f1f84131c1960() {
        a = LoggerFactory.getLogger(ea.class);
        b = 0;
        c = null;
    }

    public static File a(Context context, String vidURL, int MAX) throws IOException {
        int localIncrement = a(context, MAX);
        return b(context, vidURL, localIncrement);
    }

    private static synchronized int a(Context context, int MAX) {
        a.debug("VIDEOCACHE doInit");
        if (c == null) {
            if (hd.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") && Build.VERSION.SDK_INT < 16) {
                c = new File(IQzoneFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()) + "/imd/ads/videos");
            } else {
                c = new File(IQzoneFilesBridge.fileGetPath(context.getCacheDir()) + "/imd/ads/videos");
            }
            a();
        }
        if (!IQzoneFilesBridge.fileExists(c) && !c.isDirectory()) {
            a.debug("VIDEOCACHE cacheDir.mkDirs");
            IQzoneFilesBridge.fileMkdirs(c);
        }
        if (b >= MAX) {
            a.debug("VIDEOCACHE increment started over");
            b = 1;
        } else {
            b++;
        }
        return b;
    }

    private static File b(Context context, String vidURL, int increment) throws Throwable {
        a.debug("VIDEOCACHE writeFile");
        File videoFile = new File(c, context.getPackageName() + "-video-cache-file-" + increment + (vidURL.toLowerCase().endsWith(".mp4") ? ".mp4" : ""));
        FileOutputStream out = IQzoneFilesBridge.fileOutputStreamCtor(videoFile);
        ew.a(out, vidURL);
        a.debug("VIDEOCACHE writeFile DONE");
        return videoFile;
    }

    public static boolean a() {
        a.debug("VIDEOCACHE deleteWHOLE");
        return a(c);
    }

    public static boolean a(File dir) {
        a.debug("VIDEOCACHE delete");
        if (dir == null) {
            return false;
        }
        if (dir.isDirectory()) {
            String[] children = IQzoneFilesBridge.fileList(dir);
            for (String str : children) {
                boolean success = a(new File(dir, str));
                if (!success) {
                    return false;
                }
            }
        }
        return IQzoneFilesBridge.fileDelete(dir);
    }
}
