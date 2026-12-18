package com.safedk.android.internal;

import android.app.Application;
import android.content.ContentProvider;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.EditText;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes.dex */
public class DexBridge {
    private static final String DEFAULT_SHARED_PREFERENCES = "DEFAULT_SHARED_PREFERENCES";
    private static final String TAG = "DexBridge";

    public static boolean isSDKEnabled(String sdkPackageName) {
        boolean zC;
        Throwable th;
        try {
            if (SafeDK.getInstance() == null) {
                zC = true;
            } else {
                zC = SafeDK.getInstance().a(sdkPackageName).c();
            }
            try {
                try {
                    Logger.d(SdksMapping.getSdkNameByPackage(sdkPackageName), "Master enabled = " + zC);
                    if (!zC && SafeDK.getInstance().h()) {
                        new Handler(Looper.getMainLooper()).post(new com.safedk.android.utils.f(sdkPackageName));
                        return zC;
                    }
                    return zC;
                } catch (Throwable th2) {
                    th = th2;
                    Logger.e(TAG, "Caught exception", th);
                    new com.safedk.android.analytics.a.c().b(th);
                    return zC;
                }
            } catch (Throwable th3) {
                return zC;
            }
        } catch (Throwable th4) {
            return true;
        }
        return zC;
    }

    public static boolean startMeasureIfSDKEnabled(String sdkPackageNameAndMethodSignature) {
        String[] strArrSplit = sdkPackageNameAndMethodSignature.split("\\|");
        if (strArrSplit.length != 2 || !isSDKEnabled(strArrSplit[0])) {
            return false;
        }
        StartTimeStats.getInstance().startMeasure(strArrSplit[0], strArrSplit[1]);
        return true;
    }

    public static Object generateEmptyObject(String dexClassName) {
        Class<?> cls;
        int i = 0;
        for (int i2 = 0; i2 < dexClassName.length() && dexClassName.charAt(i2) == '['; i2++) {
            i++;
        }
        if (i > 0) {
            switch (dexClassName.charAt(i)) {
                case 'B':
                    cls = Byte.TYPE;
                    break;
                case 'C':
                    cls = Character.TYPE;
                    break;
                case 'D':
                    cls = Double.TYPE;
                    break;
                case 'F':
                    cls = Float.TYPE;
                    break;
                case 'I':
                    cls = Integer.TYPE;
                    break;
                case 'J':
                    cls = Long.TYPE;
                    break;
                case 'L':
                    try {
                        cls = Class.forName(dexClassName.substring(i + 1, dexClassName.length() - 1).replaceAll("/", "."));
                    } catch (Exception e) {
                        Logger.d(TAG, "Failed to create class: " + e.getMessage());
                        return null;
                    }
                    break;
                case 'S':
                    cls = Short.TYPE;
                    break;
                case 'Z':
                    cls = Boolean.TYPE;
                    break;
                default:
                    Logger.d(TAG, "Wrong class descriptor: " + dexClassName.charAt(i));
                    return null;
            }
            return Array.newInstance(cls, new int[i]);
        }
        if (dexClassName.equals("Ljava/util/Collection;") || dexClassName.equals("Ljava/util/Iterable;") || dexClassName.equals("Ljava/util/List;") || dexClassName.equals("Ljava/util/ArrayList;")) {
            return new ArrayList();
        }
        if (dexClassName.equals("Ljava/util/Map;") || dexClassName.equals("Ljava/util/HashMap;")) {
            return new HashMap();
        }
        if (dexClassName.equals("Ljava/util/concurrent/ConcurrentHashMap;")) {
            return new ConcurrentHashMap();
        }
        if (dexClassName.equals("Ljava/util/Set;") || dexClassName.equals("Ljava/util/HashSet;")) {
            return new HashSet();
        }
        if (dexClassName.equals("Ljava/util/EnumSet;")) {
            return EnumSet.noneOf(StartTimeStats.LaunchStatus.class);
        }
        if (dexClassName.equals("Ljava/lang/String;")) {
            return "";
        }
        if (dexClassName.equals("Landroid/os/Bundle;")) {
            return new Bundle();
        }
        if (dexClassName.equals("Landroid/net/Uri;")) {
            return Uri.parse("");
        }
        if (dexClassName.equals("Ljava/util/concurrent/CopyOnWriteArraySet;")) {
            return new CopyOnWriteArraySet();
        }
        if (dexClassName.equals("Ljava/lang/RuntimeException;")) {
            return new RuntimeException("");
        }
        if (dexClassName.equals("Ljava/lang/Exception;")) {
            return new Exception("");
        }
        if (dexClassName.equals("Ljava/lang/Throwable;")) {
            return new Throwable("");
        }
        if (dexClassName.equals("Ljava/lang/Boolean;")) {
            return new Boolean(false);
        }
        if (dexClassName.equals("Ljava/lang/Integer;")) {
            return new Integer(0);
        }
        if (dexClassName.equals("Ljava/lang/Float;")) {
            return new Float(0.0f);
        }
        if (dexClassName.equals("Ljava/lang/Double;")) {
            return new Double(0.0d);
        }
        if (dexClassName.equals("Ljava/lang/Short;")) {
            return new Short((short) 0);
        }
        if (dexClassName.equals("Ljava/lang/Long;")) {
            return new Long(0L);
        }
        if (dexClassName.equals("Ljava/lang/Byte;")) {
            return new Byte((byte) 0);
        }
        if (dexClassName.equals("Landroid/view/ViewGroup$LayoutParams;")) {
            return new ViewGroup.LayoutParams(0, 0);
        }
        if (dexClassName.equals("Ljava/util/Iterator;")) {
            return new ArrayList().iterator();
        }
        if (dexClassName.equals("Landroid/content/Context;")) {
            return SafeDK.getInstance().g();
        }
        if (dexClassName.equals("Landroid/content/ContextWrapper;")) {
            return new ContextWrapper(SafeDK.getInstance().g());
        }
        if (dexClassName.equals("Landroid/os/Handler;")) {
            return new Handler();
        }
        if (dexClassName.equals("Landroid/content/SharedPreferences;")) {
            return getContext().getSharedPreferences(DEFAULT_SHARED_PREFERENCES, 0);
        }
        if (dexClassName.equals("Landroid/text/Editable;")) {
            return new EditText(SafeDK.getInstance().g()).getText();
        }
        return null;
    }

    public static String generateString(String content) {
        return content;
    }

    public static Context getContext() {
        return SafeDK.getInstance().g();
    }

    public static void appClassOnCreateBefore(Application app) {
        StartTimeStats.getInstance().setLaunching(true, StartTimeStats.LaunchStatus.Application);
        Logger.d("SafeDKApplication", "onCreate");
        SafeDK.a(app.getApplicationContext());
        SafeDK.a(app);
    }

    public static void providerOnCreateBefore(ContentProvider provider) {
        Logger.d("SafeDK", "Content Provider: onCreate");
        StartTimeStats.getInstance().setLaunching(true, StartTimeStats.LaunchStatus.ContentProvider);
        SafeDK.a(provider.getContext());
        StartTimeStats.getInstance().setLaunching(false, StartTimeStats.LaunchStatus.ContentProvider);
    }
}
