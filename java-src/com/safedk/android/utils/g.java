package com.safedk.android.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.safedk.android.analytics.events.base.StatsEvent;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeature;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public static final String a = "UNKNOWN_PROCESS";
    private static final String c = "Utils";
    private static boolean d;
    private static boolean e = false;
    static Map<String, String> b = new HashMap<String, String>() { // from class: com.safedk.android.utils.Utils$1
        {
            put(MRAIDNativeFeature.SMS, "SMS MMS");
            put("calllog", "Call Log");
            put("packagemanager", "User Apps");
            put("advertising_identifier", "Identifier for Advertising");
        }
    };

    public static Object a(Object obj, String str) {
        Object obj2 = null;
        try {
            Field fieldA = a((Class) obj.getClass(), str);
            fieldA.setAccessible(true);
            obj2 = fieldA.get(obj);
            Logger.d("reflection", str + " = " + obj2);
            return obj2;
        } catch (NoSuchFieldException e2) {
            Logger.w(c, "Failed to get reflection field:" + str);
            return obj2;
        } catch (Exception e3) {
            Logger.e(c, "Failed to get reflection field value", e3);
            return obj2;
        }
    }

    private static Field a(Class cls, String str) throws NoSuchFieldException {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e2) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                throw e2;
            }
            return a(superclass, str);
        }
    }

    public static Object b(Object obj, String str) {
        Object objInvoke;
        Exception e2;
        NoSuchMethodException e3;
        try {
            Method method = obj.getClass().getMethod(str, new Class[0]);
            method.setAccessible(true);
            objInvoke = method.invoke(obj, new Object[0]);
            try {
                Logger.d("reflection", str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + objInvoke);
            } catch (NoSuchMethodException e4) {
                e3 = e4;
                e3.printStackTrace();
            } catch (Exception e5) {
                e2 = e5;
                e2.printStackTrace();
            }
        } catch (NoSuchMethodException e6) {
            objInvoke = null;
            e3 = e6;
        } catch (Exception e7) {
            objInvoke = null;
            e2 = e7;
        }
        return objInvoke;
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 14;
    }

    public static boolean a(Context context) {
        ActivityManager.RunningAppProcessInfo next;
        try {
            if (e) {
                return d;
            }
            String packageName = context.getPackageName();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                next = null;
                break;
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!next.processName.equals(packageName));
            if (next == null) {
                d = true;
                e = true;
                return d;
            }
            d = next.pid == Process.myPid();
            e = true;
            return d;
        } catch (Throwable th) {
            Logger.d(c, "caught crash", th);
            e = true;
            d = true;
            return d;
        }
    }

    public static long b() {
        return a(System.currentTimeMillis());
    }

    public static long a(long j) {
        return (j / 60000) * 60;
    }

    public static long b(long j) {
        return j / 1000;
    }

    public static boolean a(ArrayList<StatsEvent> arrayList) {
        for (int i = 0; i < arrayList.size() - 1; i++) {
            StatsEvent statsEvent = arrayList.get(i);
            StatsEvent statsEvent2 = arrayList.get(i + 1);
            int iC = statsEvent.compareTo(statsEvent2);
            if (iC > 0) {
                Logger.e(c, "failed sort. first: " + statsEvent + " second: " + statsEvent2);
                Logger.e(c, "compare score: " + iC);
                return false;
            }
        }
        return true;
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        try {
            InputStreamReader inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
            char[] cArr = new char[65536];
            while (true) {
                int i = inputStreamReader.read(cArr);
                if (i == -1) {
                    break;
                }
                sb.append(cArr, 0, i);
            }
        } catch (ArrayIndexOutOfBoundsException e2) {
            Logger.e(c, "Failed to read configuration from input stream", e2);
        }
        return sb.toString();
    }

    public static long c(long j) {
        return (j / 60) * 60000;
    }

    public static String b(Context context) {
        String str;
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            str = "";
            break;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (true) {
            if (!it.hasNext()) {
                str = "";
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (next.pid == iMyPid) {
                str = next.processName;
                break;
            }
        }
        if (str.equals("")) {
            return a;
        }
        return str;
    }

    public static String a(String str) {
        String str2 = b.get(str);
        return TextUtils.isEmpty(str2) ? c(str) : str2;
    }

    private static String c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.substring(0, 1).toUpperCase() + str.substring(1, str.length());
        }
        return str;
    }

    public static DisplayMetrics a(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        } catch (Throwable th) {
            Logger.e(c, "error during display metrics extraction");
        }
        return displayMetrics;
    }

    public static Map<String, String> b(String str) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, (String) jSONObject.get(next));
                }
            } catch (JSONException e2) {
                Logger.e(c, "exception while parsing json string to map", e2);
                return null;
            }
        }
        return map;
    }

    public static JSONObject a(Map<String, String> map) {
        try {
            return new JSONObject(map.toString());
        } catch (JSONException e2) {
            Logger.e(c, "exception while parsing map to JSON object", e2);
            return null;
        }
    }
}
