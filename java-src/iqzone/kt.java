package iqzone;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.os.StatFs;
import android.provider.Settings;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.concurrent.ThreadFactory;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes4.dex */
final class kt {
    static final StringBuilder a = null;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/kt;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kt;-><clinit>()V");
            safedk_kt_clinit_5cd9afb66e21c8fd9ccb19b6aaaa641f();
            startTimeStats.stopMeasure("Liqzone/kt;-><clinit>()V");
        }
    }

    static void safedk_kt_clinit_5cd9afb66e21c8fd9ccb19b6aaaa641f() {
        a = new StringBuilder();
    }

    static int a(Bitmap bitmap) {
        int result;
        if (Build.VERSION.SDK_INT >= 12) {
            result = b.a(bitmap);
        } else {
            result = bitmap.getRowBytes() * bitmap.getHeight();
        }
        if (result < 0) {
            throw new IllegalStateException("Negative size: " + bitmap);
        }
        return result;
    }

    static <T> T a(T value, String message) {
        if (value == null) {
            throw new NullPointerException(message);
        }
        return value;
    }

    static void a() {
        if (!b()) {
            throw new IllegalStateException("Method call should happen from the main thread.");
        }
    }

    static boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    static String a(jq hunter) {
        return a(hunter, "");
    }

    static String a(jq hunter, String prefix) {
        StringBuilder builder = new StringBuilder(prefix);
        jo action = hunter.i();
        if (action != null) {
            builder.append(action.b.a());
        }
        List<jo> actions = hunter.k();
        if (actions != null) {
            int count = actions.size();
            for (int i = 0; i < count; i++) {
                if (i > 0 || action != null) {
                    builder.append(", ");
                }
                builder.append(actions.get(i).b.a());
            }
        }
        return builder.toString();
    }

    static void a(String owner, String verb, String logId) {
        a(owner, verb, logId, "");
    }

    static void a(String owner, String verb, String logId, String extras) {
        Log.d("Picasso", String.format("%1$-11s %2$-12s %3$s %4$s", owner, verb, logId, extras));
    }

    static String a(kl data) {
        String result = a(data, a);
        a.setLength(0);
        return result;
    }

    static String a(kl data, StringBuilder builder) {
        if (data.f != null) {
            builder.ensureCapacity(data.f.length() + 50);
            builder.append(data.f);
        } else if (data.d != null) {
            String path = data.d.toString();
            builder.ensureCapacity(path.length() + 50);
            builder.append(path);
        } else {
            builder.ensureCapacity(50);
            builder.append(data.e);
        }
        builder.append('\n');
        if (data.m != 0.0f) {
            builder.append("rotation:").append(data.m);
            if (data.p) {
                builder.append('@').append(data.n).append('x').append(data.o);
            }
            builder.append('\n');
        }
        if (data.d()) {
            builder.append("resize:").append(data.h).append('x').append(data.i);
            builder.append('\n');
        }
        if (data.j) {
            builder.append("centerCrop").append('\n');
        } else if (data.k) {
            builder.append("centerInside").append('\n');
        }
        if (data.g != null) {
            int count = data.g.size();
            for (int i = 0; i < count; i++) {
                builder.append(data.g.get(i).a());
                builder.append('\n');
            }
        }
        return builder.toString();
    }

    static void a(InputStream is) {
        if (is != null) {
            try {
                is.close();
            } catch (IOException e2) {
            }
        }
    }

    static boolean a(String header) {
        if (header == null) {
            return false;
        }
        String[] parts = header.split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, 2);
        if ("CACHE".equals(parts[0])) {
            return true;
        }
        if (parts.length == 1) {
            return false;
        }
        try {
            return "CONDITIONAL_CACHE".equals(parts[0]) && Integer.parseInt(parts[1]) == 304;
        } catch (NumberFormatException e2) {
            return false;
        }
    }

    static jx a(Context context) {
        try {
            Class.forName("com.squareup.okhttp.OkHttpClient");
            return c.a(context);
        } catch (ClassNotFoundException e2) {
            return new ks(context);
        }
    }

    static File b(Context context) {
        File cache = new File(context.getApplicationContext().getCacheDir(), "picasso-cache");
        if (!IQzoneFilesBridge.fileExists(cache)) {
            IQzoneFilesBridge.fileMkdirs(cache);
        }
        return cache;
    }

    static long a(File dir) {
        long size = 5242880;
        try {
            StatFs statFs = new StatFs(dir.getAbsolutePath());
            long available = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            size = available / 50;
        } catch (IllegalArgumentException e2) {
        }
        return Math.max(Math.min(size, 52428800L), 5242880L);
    }

    static int c(Context context) {
        ActivityManager am = (ActivityManager) a(context, "activity");
        boolean largeHeap = (context.getApplicationInfo().flags & 1048576) != 0;
        int memoryClass = am.getMemoryClass();
        if (largeHeap && Build.VERSION.SDK_INT >= 11) {
            memoryClass = a.a(am);
        }
        return (1048576 * memoryClass) / 7;
    }

    static boolean d(Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            return Settings.System.getInt(contentResolver, "airplane_mode_on", 0) != 0;
        } catch (NullPointerException e2) {
            return false;
        }
    }

    static <T> T a(Context context, String str) {
        return (T) context.getSystemService(str);
    }

    static boolean b(Context context, String permission) {
        return context.checkCallingOrSelfPermission(permission) == 0;
    }

    static byte[] b(InputStream input) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] buffer = new byte[4096];
        while (true) {
            int n = input.read(buffer);
            if (-1 != n) {
                byteArrayOutputStream.write(buffer, 0, n);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    static boolean c(InputStream stream) throws IOException {
        byte[] fileHeaderBytes = new byte[12];
        if (stream.read(fileHeaderBytes, 0, 12) == 12) {
            return "RIFF".equals(new String(fileHeaderBytes, 0, 4, C.ASCII_NAME)) && "WEBP".equals(new String(fileHeaderBytes, 8, 4, C.ASCII_NAME));
        }
        return false;
    }

    static int a(Resources resources, kl data) throws FileNotFoundException {
        if (data.e != 0 || data.d == null) {
            return data.e;
        }
        String pkg = data.d.getAuthority();
        if (pkg == null) {
            throw new FileNotFoundException("No package provided: " + data.d);
        }
        List<String> segments = data.d.getPathSegments();
        if (segments == null || segments.isEmpty()) {
            throw new FileNotFoundException("No path segments: " + data.d);
        }
        if (segments.size() == 1) {
            try {
                return Integer.parseInt(segments.get(0));
            } catch (NumberFormatException e2) {
                throw new FileNotFoundException("Last path segment is not a resource ID: " + data.d);
            }
        }
        if (segments.size() == 2) {
            String type = segments.get(0);
            String name = segments.get(1);
            return resources.getIdentifier(name, type, pkg);
        }
        throw new FileNotFoundException("More than two path segments: " + data.d);
    }

    static Resources a(Context context, kl data) throws FileNotFoundException {
        if (data.e != 0 || data.d == null) {
            return context.getResources();
        }
        String pkg = data.d.getAuthority();
        if (pkg == null) {
            throw new FileNotFoundException("No package provided: " + data.d);
        }
        try {
            PackageManager pm = context.getPackageManager();
            return pm.getResourcesForApplication(pkg);
        } catch (PackageManager.NameNotFoundException e2) {
            throw new FileNotFoundException("Unable to obtain resources for package: " + data.d);
        }
    }

    static void a(Looper looper) {
        Handler handler = new Handler(looper) { // from class: iqzone.kt.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                sendMessageDelayed(obtainMessage(), 1000L);
            }
        };
        handler.sendMessageDelayed(handler.obtainMessage(), 1000L);
    }

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes5.dex */
    @TargetApi(11)
    static class a {
        static int a(ActivityManager activityManager) {
            return activityManager.getLargeMemoryClass();
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes5.dex */
    static class e implements ThreadFactory {
        e() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r) {
            return new d(r);
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes5.dex */
    static class d extends Thread {
        public d(Runnable r) {
            super(r);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes5.dex */
    @TargetApi(12)
    static class b {
        static int a(Bitmap bitmap) {
            return bitmap.getByteCount();
        }
    }

    /* JADX INFO: compiled from: Utils.java */
    /* JADX INFO: loaded from: classes5.dex */
    static class c {
        static jx a(Context context) {
            return new kh(context);
        }
    }
}
