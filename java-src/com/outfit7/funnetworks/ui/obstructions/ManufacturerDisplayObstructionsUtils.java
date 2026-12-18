package com.outfit7.funnetworks.ui.obstructions;

import android.app.Activity;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingtom.BuildConfig;
import com.safedk.android.analytics.brandsafety.InterstitialFinder;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ManufacturerDisplayObstructionsUtils {
    private static final String HONOR = "HONOR";
    private static final String HUAWEI = "HUAWEI";
    private static final String OPPO = "OPPO";
    private static final String SMARTISAN = "smartisan";
    private static final int SMARTISAN_NOTCH_HEIGHT = 82;
    private static final int SMARTISAN_NOTCH_WIDTH = 104;
    private static final String TAG = ManufacturerDisplayObstructionsUtils.class.getSimpleName();
    private static final String VIVO = "vivo";
    private static final int VIVO_NOTCH_HEIGHT = 27;
    private static final int VIVO_NOTCH_WIDTH = 100;
    private static final String XIAOMI = "Xiaomi";

    public static DisplayObstructionsInfo getManufacturerDisplayObstructions(Activity activity, DisplayObstructionsInfo.Orientation orientation, String deviceManufacturer, String deviceModel) {
        if (!isDeviceSupported(activity, deviceManufacturer)) {
            Logger.info(TAG, "Manufacturer not supported by this API: %s", (Object) deviceManufacturer);
            return null;
        }
        DisplayObstruction obstruction = null;
        try {
            switch (deviceManufacturer) {
                case "HONOR":
                case "HUAWEI":
                    obstruction = getHuaweiDisplayObstruction(orientation, activity);
                    break;
                case "vivo":
                    obstruction = getVivoDisplayObstruction(orientation, activity);
                    break;
                case "OPPO":
                    obstruction = getOppoDisplayObstruction();
                    break;
                case "Xiaomi":
                    obstruction = getXiaomiDisplayObstruction(orientation, activity, deviceModel);
                    break;
                case "smartisan":
                    obstruction = getSmartisanDisplayObstruction(orientation, activity);
                    break;
            }
        } catch (Exception e) {
            Logger.warning(TAG, "Failed resolving display obstructions using manufacturer API", (Throwable) e);
        }
        if (obstruction != null) {
            return new DisplayObstructionsInfo(orientation, Collections.singletonList(obstruction));
        }
        return null;
    }

    private static DisplayObstruction getHuaweiDisplayObstruction(DisplayObstructionsInfo.Orientation orientation, Activity activity) {
        try {
            ClassLoader cl = activity.getClassLoader();
            Class<?> huaweiNotchSizeUtil = cl.loadClass("com.huawei.android.util.HwNotchSizeUtil");
            Method get = huaweiNotchSizeUtil.getMethod("getNotchSize", new Class[0]);
            int[] ret = (int[]) get.invoke(huaweiNotchSizeUtil, new Object[0]);
            Rect rect = calculateCoordinate(orientation, ret[1], ret[0], activity);
            if (rect == null) {
                return null;
            }
            DisplayObstruction obstruction = new DisplayObstruction(rect, false);
            return obstruction;
        } catch (ClassNotFoundException e) {
            Logger.error(TAG, "Failed get classLoader for Huawei display obstruction", (Throwable) e);
            return null;
        } catch (IllegalAccessException e2) {
            Logger.error(TAG, "Failed invoke Huawei display obstruction method", (Throwable) e2);
            return null;
        } catch (NoSuchMethodException e3) {
            Logger.error(TAG, "Failed get Huawei display obstruction method", (Throwable) e3);
            return null;
        } catch (InvocationTargetException e4) {
            Logger.error(TAG, "Invoke Huawei display obstruction method exception", (Throwable) e4);
            return null;
        } catch (Exception e5) {
            Logger.error(TAG, "Unexpected Exception while trying to get Huawei display obstruction", (Throwable) e5);
            return null;
        }
    }

    private static DisplayObstruction getVivoDisplayObstruction(DisplayObstructionsInfo.Orientation orientation, Activity activity) {
        int height = Util.convertDpToPx(activity.getResources().getDisplayMetrics(), 27.0f);
        int width = Util.convertDpToPx(activity.getResources().getDisplayMetrics(), 100.0f);
        Rect rect = calculateCoordinate(orientation, height, width, activity);
        return new DisplayObstruction(rect, false);
    }

    private static DisplayObstruction getOppoDisplayObstruction() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method method = cls.getMethod("get", String.class);
            Object object = cls.newInstance();
            String properties = (String) method.invoke(object, "ro.oppo.screen.heteromorphism");
            int i = 0;
            int[] size = new int[4];
            for (String str : properties.split("[,:]")) {
                if (!str.equalsIgnoreCase("")) {
                    size[i] = Integer.parseInt(str);
                    i++;
                }
            }
            DisplayObstruction obstruction = new DisplayObstruction(new Rect(size[0], size[1], size[2], size[3]), false);
            return obstruction;
        } catch (ClassNotFoundException e) {
            Logger.error(TAG, "Failed get classLoader for OPPO display obstruction", (Throwable) e);
            return null;
        } catch (IllegalAccessException e2) {
            Logger.error(TAG, "Failed invoke Oppo display obstruction method", (Throwable) e2);
            return null;
        } catch (InstantiationException e3) {
            Logger.error(TAG, "Failed create instance for OPPO display obstruction method", (Throwable) e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Logger.error(TAG, "Failed get Oppo display obstruction method", (Throwable) e4);
            return null;
        } catch (InvocationTargetException e5) {
            Logger.error(TAG, "Invoke Oppo display obstruction method exception", (Throwable) e5);
            return null;
        } catch (Exception e6) {
            Logger.error(TAG, "Unexpected Exception while get Oppo display obstruction", (Throwable) e6);
            return null;
        }
    }

    private static DisplayObstruction getXiaomiDisplayObstruction(DisplayObstructionsInfo.Orientation orientation, Activity activity, String deviceModel) {
        int height = 0;
        int width = 0;
        int heightResourceID = activity.getResources().getIdentifier("notch_height", "dimen", "android");
        int widthResourceID = activity.getResources().getIdentifier("notch_width", "dimen", "android");
        if (heightResourceID > 0 && widthResourceID > 0) {
            height = activity.getResources().getDimensionPixelSize(heightResourceID);
            width = activity.getResources().getDimensionPixelSize(widthResourceID);
        } else {
            switch (deviceModel) {
                case "Mi 8":
                case "MI 8 Explorer Edition":
                case "MI 8 UD":
                    height = 89;
                    width = BuildConfig.VERSION_CODE;
                    break;
                case "MI 8 SE":
                    height = 85;
                    width = InterstitialFinder.c;
                    break;
                case "MI8Lite":
                    height = 82;
                    width = 296;
                    break;
                case "POCO F1":
                    height = 86;
                    width = 588;
                    break;
                case "Redmi 6 Pro":
                    height = 89;
                    width = 352;
                    break;
            }
        }
        Rect rect = calculateCoordinate(orientation, height, width, activity);
        if (rect != null) {
            return new DisplayObstruction(rect, false);
        }
        return null;
    }

    private static DisplayObstruction getSmartisanDisplayObstruction(DisplayObstructionsInfo.Orientation orientation, Activity activity) {
        Rect rect = calculateCoordinate(orientation, 82, 104, activity);
        if (rect != null) {
            return new DisplayObstruction(rect, false);
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static List<DisplayObstruction> getOnePlusDisplayObstruction(DisplayObstructionsInfo.Orientation orientation) {
        List<DisplayObstruction> obstructions = new ArrayList<>();
        switch (orientation) {
            case PORTRAIT:
                obstructions.add(new DisplayObstruction(new Rect(362, 0, 718, 80), false));
                return obstructions;
            case LANDSCAPE_LEFT:
                obstructions.add(new DisplayObstruction(new Rect(0, 362, 80, 718), false));
                return obstructions;
            case LANDSCAPE_RIGHT:
                obstructions.add(new DisplayObstruction(new Rect(2200, 362, 2280, 718), false));
                return obstructions;
            case PORTRAIT_UPSIDE_DOWN:
                obstructions.add(new DisplayObstruction(new Rect(362, 2200, 718, 2280), false));
                return obstructions;
            default:
                return obstructions;
        }
    }

    private static boolean isDeviceSupported(Activity activity, String deviceManufacturer) {
        switch (deviceManufacturer) {
            case "HONOR":
            case "HUAWEI":
                return isHuaweiDisplayObstructionEnabled(activity);
            case "vivo":
                return isVivoDisplayObstructionEnabled(activity);
            case "OPPO":
                return isOppoDisplayObstructionEnabled(activity);
            case "Xiaomi":
                return isXiaomiDisplayObstructionEnabled();
            case "smartisan":
                return isSmartisanDisplayObstructionEnabled(activity);
            default:
                return false;
        }
    }

    private static boolean isHuaweiDisplayObstructionEnabled(Activity activity) {
        try {
            ClassLoader cl = activity.getClassLoader();
            Class<?> hwNotchSizeUtil = cl.loadClass("com.huawei.android.util.HwNotchSizeUtil");
            Method get = hwNotchSizeUtil.getMethod("hasNotchInScreen", new Class[0]);
            boolean isEnabled = ((Boolean) get.invoke(hwNotchSizeUtil, new Object[0])).booleanValue();
            return isEnabled;
        } catch (ClassNotFoundException e) {
            Logger.error(TAG, "Failed get classLoader for Huawei display obstruction", (Throwable) e);
            return false;
        } catch (IllegalAccessException e2) {
            Logger.error(TAG, "Failed invoke Huawei display obstruction method", (Throwable) e2);
            return false;
        } catch (NoSuchMethodException e3) {
            Logger.error(TAG, "Failed get Huawei display obstruction method", (Throwable) e3);
            return false;
        } catch (InvocationTargetException e4) {
            Logger.error(TAG, "Failed invoke Huawei display obstruction method", (Throwable) e4);
            return false;
        } catch (Exception e5) {
            Logger.error(TAG, "Unexpected exception while check Huawei display obstruction enable status", (Throwable) e5);
            return false;
        }
    }

    private static boolean isVivoDisplayObstructionEnabled(Activity activity) {
        try {
            ClassLoader classLoader = activity.getApplicationContext().getClassLoader();
            Class<?> getFtFeature = classLoader.loadClass("android.util.FtFeature");
            Method get = getFtFeature.getMethod("isFeatureSupport", Integer.TYPE);
            return ((Boolean) get.invoke(getFtFeature, 8)).booleanValue() || ((Boolean) get.invoke(getFtFeature, 32)).booleanValue();
        } catch (ClassNotFoundException e) {
            Logger.error(TAG, "Failed get Vivo display obstruction class", (Throwable) e);
            return false;
        } catch (NoSuchMethodException e2) {
            Logger.error(TAG, "Failed get Vivo display obstruction method", (Throwable) e2);
            return false;
        } catch (Exception e3) {
            Logger.error(TAG, "Unexpected exception while check vivo display obstruction enable status", (Throwable) e3);
            return false;
        }
    }

    private static boolean isOppoDisplayObstructionEnabled(Activity activity) {
        return activity.getApplicationContext().getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
    }

    private static boolean isXiaomiDisplayObstructionEnabled() {
        try {
            Class<?> sysPropertiesClass = Class.forName("android.os.SystemProperties");
            Method method = sysPropertiesClass.getDeclaredMethod("getInt", String.class, Integer.TYPE);
            method.setAccessible(true);
            int result = ((Integer) method.invoke(null, "ro.miui.notch", 0)).intValue();
            return result == 1;
        } catch (Exception e) {
            Logger.error(TAG, "Failed get Xiaomi display obstruction enable status", (Throwable) e);
            return false;
        }
    }

    private static boolean isSmartisanDisplayObstructionEnabled(Activity activity) {
        try {
            ClassLoader classLoader = activity.getApplicationContext().getClassLoader();
            Class<?> getFtFeature = classLoader.loadClass("smartisanos.api.DisplayUtilsSmt");
            Method get = getFtFeature.getMethod("isFeatureSupport", Integer.TYPE);
            return ((Boolean) get.invoke(getFtFeature, 1)).booleanValue();
        } catch (ClassNotFoundException e) {
            Logger.error(TAG, "Failed get smartisan display obstruction class", (Throwable) e);
            return false;
        } catch (NoSuchMethodException e2) {
            Logger.error(TAG, "Failed get smartisan display obstruction method", (Throwable) e2);
            return false;
        } catch (Exception e3) {
            Logger.error(TAG, "Unknow exception happen while check smartisan display obstruction status", (Throwable) e3);
            return false;
        }
    }

    private static Rect calculateCoordinate(DisplayObstructionsInfo.Orientation orientation, int notchHeight, int notchWidth, Activity activity) {
        if (notchHeight == 0 || notchWidth == 0) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int screenHeight = displayMetrics.heightPixels;
        int screenWidth = displayMetrics.widthPixels;
        switch (orientation) {
            case PORTRAIT:
                return new Rect((screenWidth - notchWidth) / 2, 0, (screenWidth + notchWidth) / 2, notchHeight);
            case LANDSCAPE_LEFT:
                return new Rect(0, (screenHeight - notchWidth) / 2, notchHeight, (screenHeight + notchWidth) / 2);
            case LANDSCAPE_RIGHT:
                return new Rect(screenWidth - notchHeight, (screenHeight - notchWidth) / 2, screenWidth, (screenHeight + notchWidth) / 2);
            case PORTRAIT_UPSIDE_DOWN:
                return new Rect((screenWidth - notchWidth) / 2, screenHeight - notchHeight, (screenWidth + notchWidth) / 2, screenHeight);
            default:
                return new Rect((screenWidth - notchWidth) / 2, 0, (screenWidth + notchWidth) / 2, notchHeight);
        }
    }
}
