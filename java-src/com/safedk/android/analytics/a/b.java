package com.safedk.android.analytics.a;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsReporter;
import com.safedk.android.utils.SdksMapping;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final String a = "com.safedk.partial!";
    public static final String b = "com.safedk.internal!";
    public static final String c = "application";
    protected static final String d = "com.safedk";
    private static final String f = "INSTALLATION_ID";
    private static final String g = "REPORT_ID";
    private static final String h = "APP_VERSION_CODE";
    private static final String i = "APP_VERSION_NAME";
    private static final String j = "ANDROID_VERSION";
    private static final String k = "PACKAGE_NAME";
    private static final String l = "APPLICATION_PACKAGE";
    private static final String m = "BUILD";
    private static final String n = "STACK_TRACE";
    private static final String o = "SDK";
    private static final String p = "SDK_UID";
    private static final String q = "CAUSE";
    private static final String r = "USER_CRASH_DATE";
    private static final String s = "IS_ANDROID_LOW_MEMORY";
    private static final String t = "SDK_VERSION";
    private static final String u = "com.safedk.android.internal.partials";
    private static final String v = "com.safedk.android.internal.special";
    private static final String w = "com.safedk.android.internal.internal";
    private static final String y = "yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ";
    protected Context e;
    private static final Set<String> x = new HashSet(Arrays.asList("read", "write", "close"));
    private static final Set<String> z = new HashSet(Arrays.asList("android", "androidx", "com.android", "dalvik", "java", "javax", "junit.framework", "junit.runner", "org.apache", "org.json", "org.w3c", "org.xml", "org.xmlpull"));

    public b() {
        this.e = null;
        if (SafeDK.getInstance() != null) {
            this.e = SafeDK.getInstance().g();
        }
    }

    public b(Context context) {
        this.e = null;
        this.e = context;
    }

    protected JSONObject a(Throwable th, g gVar) throws JSONException, PackageManager.NameNotFoundException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectC = SafeDK.getInstance().n().c();
        jSONObjectC.put(StatsReporter.b, com.safedk.android.a.a);
        jSONObjectC.put("userId", SafeDK.getInstance().getUserId());
        jSONObjectC.put(StatsReporter.d, SafeDK.getInstance().d());
        jSONObjectC.put(StatsReporter.e, SafeDK.getInstance().f());
        jSONObject.put(StatsReporter.a, jSONObjectC);
        PackageInfo packageInfo = this.e.getPackageManager().getPackageInfo(this.e.getPackageName(), 0);
        jSONObject.put(m, a());
        jSONObject.put(j, Build.VERSION.RELEASE);
        jSONObject.put(h, Integer.toString(packageInfo.versionCode));
        jSONObject.put(i, packageInfo.versionName);
        jSONObject.put(l, this.e.getPackageName());
        jSONObject.put("PACKAGE_NAME", this.e.getPackageName());
        jSONObject.put(n, a(th.getMessage(), th));
        jSONObject.put(g, UUID.randomUUID().toString());
        jSONObject.put(f, SafeDK.getInstance().getUserId());
        jSONObject.put(r, b());
        jSONObject.put(o, gVar.b());
        jSONObject.put(q, b(th, gVar));
        jSONObject.put(s, com.safedk.android.utils.a.b(this.e));
        String sdkUUIDByPackage = SdksMapping.getSdkUUIDByPackage(gVar.b());
        if (sdkUUIDByPackage == null) {
            sdkUUIDByPackage = gVar.b();
        }
        jSONObject.put(p, sdkUUIDByPackage);
        String strC = SafeDK.getInstance().c(gVar.b());
        if (!TextUtils.isEmpty(strC)) {
            jSONObject.put(t, strC);
        }
        return jSONObject;
    }

    private JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        a(Build.class, "", jSONObject);
        a(Build.VERSION.class, "VERSION", jSONObject);
        return jSONObject;
    }

    private String b(Throwable th, g gVar) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th.getClass().toString() + (gVar != null ? ": " + gVar.a().toString() : "");
    }

    private void a(Class<?> cls, String str, JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder();
        for (Field field : cls.getFields()) {
            StringBuilder sb2 = new StringBuilder();
            if (str != null && str.length() > 0) {
                sb2.append(str).append('.');
            }
            sb2.append(field.getName());
            try {
                Object obj = field.get(null);
                if (obj != null) {
                    if (field.getType().isArray()) {
                        jSONObject.put(sb2.toString(), Arrays.asList(obj));
                    } else {
                        jSONObject.put(sb2.toString(), obj);
                    }
                }
            } catch (IllegalAccessException e) {
                sb.append("N/A");
            } catch (IllegalArgumentException e2) {
                sb.append("N/A");
            } catch (JSONException e3) {
            } catch (Exception e4) {
            }
        }
    }

    protected String a(String str, Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        if (str != null && !TextUtils.isEmpty(str)) {
            printWriter.println(str);
        }
        while (th != null) {
            th.printStackTrace(printWriter);
            th = th.getCause();
        }
        String string = stringWriter.toString();
        printWriter.close();
        return string;
    }

    public g a(Throwable th) {
        if (th == null) {
            return null;
        }
        g gVarA = a(th.getCause());
        if (gVarA != null) {
            return gVarA;
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i2 = 0;
        int i3 = 0;
        g gVarA2 = gVarA;
        for (int i4 = 0; i4 < stackTrace.length; i4++) {
            gVarA2 = a(stackTrace[i4], i3 > 0, i2 > 0);
            if (gVarA2 != null) {
                if (gVarA2.b().equals(a)) {
                    i3++;
                } else if (gVarA2.b().equals(b)) {
                    i2++;
                } else {
                    gVarA2.a(i4);
                    return gVarA2;
                }
            }
        }
        return gVarA2;
    }

    public g a(StackTraceElement stackTraceElement) {
        return a(stackTraceElement, true, true);
    }

    public g a(StackTraceElement stackTraceElement, boolean z2, boolean z3) {
        String className = stackTraceElement.getClassName();
        if (className.startsWith(this.e.getPackageName())) {
            return new g(stackTraceElement);
        }
        if (className.startsWith("com.safedk")) {
            if (!z2 && c(stackTraceElement)) {
                return new g(stackTraceElement, a);
            }
            if (!z3 && d(stackTraceElement)) {
                return new g(stackTraceElement, b);
            }
            return new g(stackTraceElement, "com.safedk");
        }
        String sdkPackageByClass = SdksMapping.getSdkPackageByClass(className);
        if (!TextUtils.isEmpty(sdkPackageByClass)) {
            return new g(stackTraceElement, sdkPackageByClass);
        }
        if (!a(className)) {
            return new g(stackTraceElement);
        }
        return null;
    }

    private boolean a(String str) {
        Iterator<String> it = z.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next() + ".")) {
                return true;
            }
        }
        return false;
    }

    private boolean b(StackTraceElement stackTraceElement) {
        String fileName = stackTraceElement.getFileName();
        Iterator<String> it = SdksMapping.getAllSdkNames().iterator();
        while (it.hasNext()) {
            if (fileName.startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    private boolean c(StackTraceElement stackTraceElement) {
        String className = stackTraceElement.getClassName();
        return className.startsWith(v) || (className.startsWith(u) && b(stackTraceElement));
    }

    private boolean d(StackTraceElement stackTraceElement) {
        return stackTraceElement.getClassName().startsWith(w) && x.contains(stackTraceElement.getMethodName());
    }

    private String b() {
        return new SimpleDateFormat(y, Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis()));
    }
}
