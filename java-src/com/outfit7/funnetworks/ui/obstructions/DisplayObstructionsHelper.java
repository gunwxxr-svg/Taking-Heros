package com.outfit7.funnetworks.ui.obstructions;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.support.annotation.NonNull;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DisplayObstructionsHelper {
    private static final String MANUFACTURER_ONE_PLUS = "OnePlus";
    private static final String MODEL_ONE_PLUS_6 = "ONEPLUS A6003";
    private static final String MODEL_ONE_PLUS_6T = "ONEPLUS A6013";
    public static final String PREFS_DISPLAY_OBSTRUCTIONS_INFO_CONFIG_JSON = "displayObstructionsInfoConfigJson";
    private static final int SUPPORT_DISABLED_CUTOUT_MODE = 2;
    private static ReadWriteLock infoLock;
    private static DisplayObstructionsInfo obstructionsInfo;
    private static String obstructionsInfoJson;
    private static final String TAG = DisplayObstructionsHelper.class.getSimpleName();
    private static final Map<String, DisplayObstructionsInfo> DEVICE_DEFAULT_INFOS = new HashMap();

    static {
        addDeviceDefaultInfo(MANUFACTURER_ONE_PLUS, MODEL_ONE_PLUS_6, new Rect(362, 0, 718, 80));
        addDeviceDefaultInfo(MANUFACTURER_ONE_PLUS, MODEL_ONE_PLUS_6T, new Rect(0, 0, 0, 80));
        infoLock = new ReentrantReadWriteLock();
    }

    public static void enableDisplayObstructionsSupport(Activity activity) {
        if (isDisplayObstructionsSupportDisabled(activity)) {
            Logger.info(TAG, "Not enabling display obstructions support, support was disabled in configuration");
            return;
        }
        if (isAndroid9OrAbove()) {
            activity.requestWindowFeature(1);
            activity.getWindow().setFlags(1024, 1024);
            WindowManager.LayoutParams layoutParams = activity.getWindow().getAttributes();
            layoutParams.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(layoutParams);
            enableFullScreenMode(activity);
            Logger.info(TAG, "Display obstructions support enabled");
            return;
        }
        Logger.info(TAG, "Will not enable display obstructions support since API level is lower than P");
    }

    public static void initDisplayObstructionsOnAttachedToWindow(Activity activity) {
        SharedPreferences prefs = activity.getSharedPreferences("prefs", 0);
        String remoteConfigJson = prefs.getString(PREFS_DISPLAY_OBSTRUCTIONS_INFO_CONFIG_JSON, null);
        initDisplayObstructions(activity, remoteConfigJson);
    }

    public static void initDisplayObstructionsOnRemoteConfigChange(Activity activity, String displayObstructionsInfoRemoteConfig) {
        initDisplayObstructions(activity, displayObstructionsInfoRemoteConfig);
    }

    public static DisplayObstructionsInfo getDisplayObstructionsInfo() {
        infoLock.readLock().lock();
        try {
            return obstructionsInfo;
        } finally {
            infoLock.readLock().unlock();
        }
    }

    public static String getDisplayObstructionsInfoJson() {
        infoLock.readLock().lock();
        try {
            return obstructionsInfoJson;
        } finally {
            infoLock.readLock().unlock();
        }
    }

    private static void addDeviceDefaultInfo(String manufacturer, String model, Rect... obstructionRects) {
        List<DisplayObstruction> obstructions;
        if (obstructionRects == null || obstructionRects.length == 0) {
            throw new IllegalArgumentException("obstructionRects is null or empty");
        }
        if (obstructionRects.length == 1) {
            obstructions = Collections.singletonList(new DisplayObstruction(obstructionRects[0], false));
        } else {
            obstructions = getObstructions(Arrays.asList(obstructionRects));
        }
        String key = getDeviceManufacturerAndModelKey(manufacturer, model);
        DisplayObstructionsInfo info = new DisplayObstructionsInfo(DisplayObstructionsInfo.Orientation.PORTRAIT, obstructions);
        DEVICE_DEFAULT_INFOS.put(key, info);
    }

    private static DisplayObstructionsInfo getDefaultDisplayObstructionsInfo(String manufacturer, String model, DisplayObstructionsInfo.Orientation orientation, Point portraitScreenSize) {
        String key = getDeviceManufacturerAndModelKey(manufacturer, model);
        DisplayObstructionsInfo info = DEVICE_DEFAULT_INFOS.get(key);
        return transposeFromPortraitObstructionInfo(info, orientation, portraitScreenSize);
    }

    private static String getDeviceManufacturerAndModelKey(String manufacturer, String model) {
        return manufacturer + "|" + model;
    }

    private static void enableFullScreenMode(Activity activity) {
        View decorView = activity.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        activity.getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility | 1030);
    }

    private static void initDisplayObstructions(Activity activity, String remoteConfigJson) {
        if (isDisplayObstructionsSupportDisabled(activity)) {
            Logger.info(TAG, "Not initializing display obstructions info, support was disabled in configuration");
            return;
        }
        infoLock.writeLock().lock();
        try {
            DisplayObstructionsInfoRemoteConfig obstructionsInfoRemoteConfig = deserializeDisplayObstructionsRemoteConfig(remoteConfigJson);
            obstructionsInfo = resolveDisplayObstructionsInfo(activity, obstructionsInfoRemoteConfig, Build.MANUFACTURER, Build.MODEL);
            obstructionsInfoJson = toJson(obstructionsInfo);
        } finally {
            infoLock.writeLock().unlock();
        }
    }

    private static boolean isDisplayObstructionsSupportDisabled(Activity activity) {
        return activity.getResources().getInteger(R.integer.displayObstructionsSupportCutoutMode) == 2;
    }

    private static DisplayObstructionsInfoRemoteConfig deserializeDisplayObstructionsRemoteConfig(String displayObstructionsInfoRemoteConfig) {
        if (displayObstructionsInfoRemoteConfig == null) {
            return null;
        }
        try {
            return (DisplayObstructionsInfoRemoteConfig) Util.JSONStringToObj(displayObstructionsInfoRemoteConfig, DisplayObstructionsInfoRemoteConfig.class);
        } catch (IOException e) {
            Logger.error(TAG, "Failed parsing DisplayObstructionsInfoConfig from remote config, assuming null: %s", displayObstructionsInfoRemoteConfig, e);
            return null;
        }
    }

    private static DisplayObstructionsInfo resolveDisplayObstructionsInfo(Activity activity, DisplayObstructionsInfoRemoteConfig remoteConfig, String deviceManufacturer, String deviceModel) {
        DisplayObstructionsInfo.Orientation orientation = parseScreenOrientation(activity.getRequestedOrientation());
        Point portraitScreenSize = getPortraitScreenSize(activity);
        DisplayObstructionsInfo remoteConfigInfo = null;
        if (remoteConfig != null && (remoteConfigInfo = getDisplayObstructionsInfoFromRemoteConfig(remoteConfig, orientation, portraitScreenSize)) != null && remoteConfig.isOverrideApi()) {
            return remoteConfigInfo;
        }
        DisplayObstructionsInfo androidInfo = getDisplayObstructionsInfoFromAndroidApi(activity, orientation);
        if (androidInfo == null || mustIgnoreAndroidInfo(deviceManufacturer, deviceModel)) {
            DisplayObstructionsInfo manufacturerInfo = getDisplayObstructionsInfoFromManufacturerApi(activity, deviceManufacturer, deviceModel, orientation);
            if (manufacturerInfo != null) {
                return manufacturerInfo;
            }
            if (remoteConfigInfo != null) {
                return remoteConfigInfo;
            }
            DisplayObstructionsInfo defaultInfo = getDefaultDisplayObstructionsInfo(deviceManufacturer, deviceModel, orientation, portraitScreenSize);
            return defaultInfo != null ? defaultInfo : new DisplayObstructionsInfo(orientation, Collections.emptyList());
        }
        return androidInfo;
    }

    private static Point getPortraitScreenSize(Activity activity) {
        WindowManager windowManager = activity.getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        Point displaySize = new Point();
        if (Build.VERSION.SDK_INT >= 17) {
            display.getRealSize(displaySize);
        } else {
            display.getSize(displaySize);
        }
        return displaySize.x <= displaySize.y ? displaySize : new Point(displaySize.y, displaySize.x);
    }

    private static boolean mustIgnoreAndroidInfo(String deviceManufacturer, String deviceModel) {
        return isAndroid9OrAbove() && deviceManufacturer.equalsIgnoreCase(MANUFACTURER_ONE_PLUS);
    }

    private static boolean isAndroid9OrAbove() {
        return Build.VERSION.SDK_INT >= 28;
    }

    private static DisplayObstructionsInfo getDisplayObstructionsInfoFromRemoteConfig(DisplayObstructionsInfoRemoteConfig remoteConfig, DisplayObstructionsInfo.Orientation orientation, Point portraitScreenSize) {
        if (remoteConfig == null) {
            return null;
        }
        return transposeFromPortraitObstructionInfo(remoteConfig, orientation, portraitScreenSize);
    }

    private static DisplayObstructionsInfo getDisplayObstructionsInfoFromAndroidApi(Activity activity, DisplayObstructionsInfo.Orientation orientation) {
        if (!isAndroid9OrAbove()) {
            Logger.debug(TAG, "Will not parse display cutouts, Android OS lower than 9.0");
            return null;
        }
        View decorView = activity.getWindow().getDecorView();
        WindowInsets insets = decorView.getRootWindowInsets();
        if (insets == null) {
            Logger.warning(TAG, "View hasn't been attached to window, can not parse display cutouts");
            return null;
        }
        DisplayCutout displayCutout = insets.getDisplayCutout();
        if (displayCutout == null) {
            Logger.debug(TAG, "This device does not have display cutouts");
            return null;
        }
        List<Rect> boundingRects = displayCutout.getBoundingRects();
        if (boundingRects.isEmpty()) {
            Logger.debug(TAG, "This device reports empty list of display cutout bounding rectangles");
            return null;
        }
        List<DisplayObstruction> obstructions = getObstructions(boundingRects);
        return new DisplayObstructionsInfo(orientation, obstructions);
    }

    private static DisplayObstructionsInfo getDisplayObstructionsInfoFromManufacturerApi(Activity activity, String deviceManufacturer, String deviceModel, DisplayObstructionsInfo.Orientation orientation) {
        return ManufacturerDisplayObstructionsUtils.getManufacturerDisplayObstructions(activity, orientation, deviceManufacturer, deviceModel);
    }

    private static DisplayObstructionsInfo transposeFromPortraitObstructionInfo(DisplayObstructionsInfo info, DisplayObstructionsInfo.Orientation targetOrientation, Point portraitScreenSize) {
        if (info == null) {
            return null;
        }
        if (info.getOrientation() != DisplayObstructionsInfo.Orientation.PORTRAIT) {
            Logger.error(TAG, "Unsupported source orientation, ignoring display obstructions info: %s", (Object) info);
            return null;
        }
        if (info.getOrientation() != targetOrientation) {
            List<DisplayObstruction> targetObstructions = transposeFromPortraitObstructions(info.getObstructions(), targetOrientation, portraitScreenSize);
            return new DisplayObstructionsInfo(targetOrientation, targetObstructions);
        }
        return info;
    }

    private static List<DisplayObstruction> transposeFromPortraitObstructions(List<DisplayObstruction> obstructions, DisplayObstructionsInfo.Orientation targetOrientation, Point portraitScreenSize) {
        List<DisplayObstruction> targetObstructions = new ArrayList<>();
        for (DisplayObstruction obstruction : obstructions) {
            DisplayObstruction targetObstruction = transposeFromPortraitObstruction(obstruction, targetOrientation, portraitScreenSize);
            targetObstructions.add(targetObstruction);
        }
        return targetObstructions;
    }

    private static DisplayObstruction transposeFromPortraitObstruction(DisplayObstruction obstruction, DisplayObstructionsInfo.Orientation targetOrientation, Point portraitScreenSize) {
        int targetLeft;
        int targetTop;
        int targetRight;
        int targetBottom;
        if (targetOrientation != DisplayObstructionsInfo.Orientation.PORTRAIT) {
            Rect sourceRect = obstruction.getRect();
            switch (targetOrientation) {
                case PORTRAIT_UPSIDE_DOWN:
                    targetLeft = portraitScreenSize.x - sourceRect.right;
                    targetTop = portraitScreenSize.y - sourceRect.bottom;
                    targetRight = portraitScreenSize.x - sourceRect.left;
                    targetBottom = portraitScreenSize.y - sourceRect.top;
                    break;
                case LANDSCAPE_LEFT:
                    targetLeft = sourceRect.top;
                    targetTop = portraitScreenSize.x - sourceRect.right;
                    targetRight = portraitScreenSize.y - sourceRect.bottom;
                    targetBottom = portraitScreenSize.x - sourceRect.left;
                    break;
                case LANDSCAPE_RIGHT:
                    targetLeft = portraitScreenSize.y - sourceRect.bottom;
                    targetTop = sourceRect.left;
                    targetRight = portraitScreenSize.y - sourceRect.top;
                    targetBottom = sourceRect.right;
                    break;
                default:
                    throw new IllegalArgumentException("Unsupported orientation: " + targetOrientation);
            }
            Rect targetRect = new Rect(targetLeft, targetTop, targetRight, targetBottom);
            return new DisplayObstruction(targetRect, obstruction.isTransparent());
        }
        return obstruction;
    }

    @NonNull
    private static List<DisplayObstruction> getObstructions(List<Rect> boundingRects) {
        List<DisplayObstruction> obstructions = new ArrayList<>();
        for (Rect boundingRect : boundingRects) {
            obstructions.add(new DisplayObstruction(boundingRect, false));
        }
        return obstructions;
    }

    private static String toJson(DisplayObstructionsInfo obstructionsInfo2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", obstructionsInfo2.getOrientation().getCode());
            JSONArray obstructionsArray = new JSONArray();
            jSONObject.put("obstructions", obstructionsArray);
            for (DisplayObstruction obstruction : obstructionsInfo2.getObstructions()) {
                JSONObject obstructionObj = new JSONObject();
                obstructionObj.put("x", obstruction.getRect().left);
                obstructionObj.put("y", obstruction.getRect().top);
                obstructionObj.put("width", obstruction.getRect().width());
                obstructionObj.put("height", obstruction.getRect().height());
                obstructionObj.put("transparent", obstruction.isTransparent());
                obstructionsArray.put(obstructionObj);
            }
        } catch (JSONException e) {
            Logger.error(TAG, "Failed creating display obstructions info JSON", (Throwable) e);
        }
        return jSONObject.toString();
    }

    private static DisplayObstructionsInfo.Orientation parseScreenOrientation(int requestedOrientation) {
        switch (requestedOrientation) {
            case 0:
            case 6:
                return DisplayObstructionsInfo.Orientation.LANDSCAPE_LEFT;
            case 1:
            case 7:
                return DisplayObstructionsInfo.Orientation.PORTRAIT;
            case 2:
            case 3:
            case 4:
            case 5:
            default:
                return DisplayObstructionsInfo.Orientation.PORTRAIT;
            case 8:
                return DisplayObstructionsInfo.Orientation.LANDSCAPE_RIGHT;
            case 9:
                return DisplayObstructionsInfo.Orientation.PORTRAIT_UPSIDE_DOWN;
        }
    }

    public static int getSafeAreaTop() {
        DisplayObstructionsInfo displayObstructionsInfo = getDisplayObstructionsInfo();
        if (displayObstructionsInfo != null) {
            for (DisplayObstruction obstruction : displayObstructionsInfo.getObstructions()) {
                Rect rect = obstruction.getRect();
                if (rect.top == 0 && displayObstructionsInfo.getOrientation() == DisplayObstructionsInfo.Orientation.PORTRAIT) {
                    return rect.bottom;
                }
            }
        }
        return 0;
    }
}
