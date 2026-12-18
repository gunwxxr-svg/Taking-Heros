package com.mopub.common.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.StatFs;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.mopub.common.CreativeOrientation;
import com.mopub.common.Preconditions;
import com.mopub.common.logging.MoPubLog;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.partials.MoPubNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.net.SocketException;

/* JADX INFO: loaded from: classes.dex */
public class DeviceUtils {
    private static final int MAX_DISK_CACHE_SIZE = 104857600;
    private static final int MAX_MEMORY_CACHE_SIZE = 31457280;
    private static final int MIN_DISK_CACHE_SIZE = 31457280;

    private DeviceUtils() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class ForceOrientation {
        private static final /* synthetic */ ForceOrientation[] $VALUES = null;
        public static final ForceOrientation DEVICE_ORIENTATION = null;
        public static final ForceOrientation FORCE_LANDSCAPE = null;
        public static final ForceOrientation FORCE_PORTRAIT = null;
        public static final ForceOrientation UNDEFINED = null;

        @NonNull
        private final String mKey;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/util/DeviceUtils$ForceOrientation;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/util/DeviceUtils$ForceOrientation;-><clinit>()V");
            safedk_DeviceUtils$ForceOrientation_clinit_edef8ec8bbe98f460cb2469925fc2f02();
            startTimeStats.stopMeasure("Lcom/mopub/common/util/DeviceUtils$ForceOrientation;-><clinit>()V");
        }

        public static ForceOrientation valueOf(String name) {
            return (ForceOrientation) Enum.valueOf(ForceOrientation.class, name);
        }

        public static ForceOrientation[] values() {
            return (ForceOrientation[]) $VALUES.clone();
        }

        static void safedk_DeviceUtils$ForceOrientation_clinit_edef8ec8bbe98f460cb2469925fc2f02() {
            FORCE_PORTRAIT = new ForceOrientation("FORCE_PORTRAIT", 0, "portrait");
            FORCE_LANDSCAPE = new ForceOrientation("FORCE_LANDSCAPE", 1, "landscape");
            DEVICE_ORIENTATION = new ForceOrientation("DEVICE_ORIENTATION", 2, "device");
            UNDEFINED = new ForceOrientation("UNDEFINED", 3, "");
            $VALUES = new ForceOrientation[]{FORCE_PORTRAIT, FORCE_LANDSCAPE, DEVICE_ORIENTATION, UNDEFINED};
        }

        private ForceOrientation(@NonNull String str, int i, String key) {
            super(str, i);
            this.mKey = key;
        }

        @NonNull
        public static ForceOrientation getForceOrientation(@Nullable String key) {
            for (ForceOrientation orientation : values()) {
                if (orientation.mKey.equalsIgnoreCase(key)) {
                    return orientation;
                }
            }
            return UNDEFINED;
        }
    }

    public static boolean isNetworkAvailable(@Nullable Context context) {
        if (context == null || !isPermissionGranted(context, "android.permission.INTERNET")) {
            return false;
        }
        if (!isPermissionGranted(context, "android.permission.ACCESS_NETWORK_STATE")) {
            return true;
        }
        try {
            ConnectivityManager connnectionManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo networkInfo = MoPubNetworkBridge.connectivityManagerGetActiveNetworkInfo(connnectionManager);
            return MoPubNetworkBridge.networkInfoIsConnected(networkInfo);
        } catch (NullPointerException e) {
            return false;
        }
    }

    public static int memoryCacheSizeBytes(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        long memoryClass = activityManager.getMemoryClass();
        try {
            int flagLargeHeap = ApplicationInfo.class.getDeclaredField("FLAG_LARGE_HEAP").getInt(null);
            if (Utils.bitMaskContainsFlag(context.getApplicationInfo().flags, flagLargeHeap)) {
                memoryClass = ((Integer) new Reflection.MethodBuilder(activityManager, "getLargeMemoryClass").execute()).intValue();
            }
        } catch (Exception e) {
            MoPubLog.d("Unable to reflectively determine large heap size.");
        }
        long result = Math.min(31457280L, (memoryClass / 8) * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID * PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        return (int) result;
    }

    public static long diskCacheSizeBytes(File dir, long minSize) {
        long size = minSize;
        try {
            StatFs statFs = new StatFs(dir.getAbsolutePath());
            long availableBytes = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
            size = availableBytes / 50;
        } catch (IllegalArgumentException e) {
            MoPubLog.d("Unable to calculate 2% of available disk space, defaulting to minimum");
        }
        return Math.max(Math.min(size, 104857600L), 31457280L);
    }

    public static long diskCacheSizeBytes(File dir) {
        return diskCacheSizeBytes(dir, 31457280L);
    }

    public static int getScreenOrientation(@NonNull Activity activity) {
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        int deviceOrientation = activity.getResources().getConfiguration().orientation;
        return getScreenOrientationFromRotationAndOrientation(rotation, deviceOrientation);
    }

    static int getScreenOrientationFromRotationAndOrientation(int rotation, int orientation) {
        if (1 == orientation) {
            switch (rotation) {
                case 1:
                case 2:
                    return 9;
                default:
                    return 1;
            }
        }
        if (2 == orientation) {
            switch (rotation) {
                case 2:
                case 3:
                    return 8;
                default:
                    return 0;
            }
        }
        MoPubLog.d("Unknown screen orientation. Defaulting to portrait.");
        return 9;
    }

    public static void lockOrientation(@NonNull Activity activity, @NonNull CreativeOrientation creativeOrientation) {
        int requestedOrientation;
        if (Preconditions.NoThrow.checkNotNull(creativeOrientation) && Preconditions.NoThrow.checkNotNull(activity)) {
            Display display = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay();
            int currentRotation = display.getRotation();
            int deviceOrientation = activity.getResources().getConfiguration().orientation;
            int currentOrientation = getScreenOrientationFromRotationAndOrientation(currentRotation, deviceOrientation);
            if (CreativeOrientation.PORTRAIT == creativeOrientation) {
                if (9 == currentOrientation) {
                    requestedOrientation = 9;
                } else {
                    requestedOrientation = 1;
                }
            } else if (CreativeOrientation.LANDSCAPE == creativeOrientation) {
                if (8 == currentOrientation) {
                    requestedOrientation = 8;
                } else {
                    requestedOrientation = 0;
                }
            } else {
                return;
            }
            activity.setRequestedOrientation(requestedOrientation);
        }
    }

    @TargetApi(17)
    public static Point getDeviceDimensions(@NonNull Context context) {
        Integer bestWidthPixels = null;
        Integer bestHeightPixels = null;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display display = windowManager.getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 17) {
            Point screenSize = new Point();
            display.getRealSize(screenSize);
            bestWidthPixels = Integer.valueOf(screenSize.x);
            bestHeightPixels = Integer.valueOf(screenSize.y);
        } else {
            try {
                bestWidthPixels = (Integer) new Reflection.MethodBuilder(display, "getRawWidth").execute();
                bestHeightPixels = (Integer) new Reflection.MethodBuilder(display, "getRawHeight").execute();
            } catch (Exception e) {
                MoPubLog.v("Display#getRawWidth/Height failed.", e);
            }
        }
        if (bestWidthPixels == null || bestHeightPixels == null) {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            bestWidthPixels = Integer.valueOf(displayMetrics.widthPixels);
            bestHeightPixels = Integer.valueOf(displayMetrics.heightPixels);
        }
        return new Point(bestWidthPixels.intValue(), bestHeightPixels.intValue());
    }

    public static boolean isPermissionGranted(@NonNull Context context, @NonNull String permission) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(permission);
        return ContextCompat.checkSelfPermission(context, permission) == 0;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Deprecated
    public static final class IP {
        private static final /* synthetic */ IP[] $VALUES = null;
        public static final IP IPv4 = null;
        public static final IP IPv6 = null;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/util/DeviceUtils$IP;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/util/DeviceUtils$IP;-><clinit>()V");
            safedk_DeviceUtils$IP_clinit_081c83085816886111b6a9ea2eaaab93();
            startTimeStats.stopMeasure("Lcom/mopub/common/util/DeviceUtils$IP;-><clinit>()V");
        }

        public static IP valueOf(String name) {
            return (IP) Enum.valueOf(IP.class, name);
        }

        public static IP[] values() {
            return (IP[]) $VALUES.clone();
        }

        private IP(String str, int i) {
            super(str, i);
        }

        static void safedk_DeviceUtils$IP_clinit_081c83085816886111b6a9ea2eaaab93() {
            IPv4 = new IP("IPv4", 0);
            IPv6 = new IP("IPv6", 1);
            $VALUES = new IP[]{IPv4, IPv6};
        }
    }

    @Nullable
    @Deprecated
    public static String getIpAddress(IP ip) throws SocketException {
        return null;
    }

    @Nullable
    @Deprecated
    public static String getHashedUdid(Context context) {
        return null;
    }
}
