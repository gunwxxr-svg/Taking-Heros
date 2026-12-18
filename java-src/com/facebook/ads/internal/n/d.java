package com.facebook.ads.internal.n;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.facebook.ads.internal.w.b.f;
import com.facebook.ads.internal.w.b.h;
import com.facebook.ads.internal.w.b.i;
import com.facebook.ads.internal.w.b.k;
import com.facebook.ads.internal.w.b.o;
import com.facebook.ads.internal.w.b.u;
import com.facebook.ads.internal.w.b.v;
import com.facebook.ads.internal.w.b.x;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.DeflaterOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d {
    private static final AtomicBoolean a = null;
    private static final AtomicInteger b = null;
    private static String c;
    private static final f.a d = null;

    @Nullable
    private static String e;
    private final Context f;
    private final com.facebook.ads.internal.l.b g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/n/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/n/d;-><clinit>()V");
            safedk_d_clinit_65fc5f5a11051bf6b38d64ad64c226d2();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/n/d;-><clinit>()V");
        }
    }

    public d(Context context, boolean z) {
        this.f = context;
        this.g = new com.facebook.ads.internal.l.b(context);
        a(context, z);
    }

    private static String a(Context context, String str, String str2) throws NoSuchMethodException, ClassNotFoundException {
        Class<?> cls = Class.forName(str);
        Constructor<?> declaredConstructor = cls.getDeclaredConstructor(Context.class, Class.forName(str2));
        declaredConstructor.setAccessible(true);
        try {
            return (String) cls.getMethod("getUserAgentString", new Class[0]).invoke(declaredConstructor.newInstance(context, null), new Object[0]);
        } finally {
            declaredConstructor.setAccessible(false);
        }
    }

    public static String a(com.facebook.ads.internal.l.b bVar, Context context, boolean z) {
        return b(context, z) + " [FBAN/AudienceNetworkForAndroid;FBSN/" + Constants.JAVASCRIPT_INTERFACE_NAME + ";FBSV/" + com.facebook.ads.internal.l.b.a + ";FBAB/" + bVar.f() + ";FBAV/" + bVar.g() + ";FBBV/" + bVar.h() + ";FBVS/5.1.0;FBLC/" + Locale.getDefault().toString() + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    @WorkerThread
    public static void a(Context context) {
        if (context == null) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        com.facebook.ads.internal.v.a.a.a(new com.facebook.ads.internal.v.a.a.InterfaceC0054a() { // from class: com.facebook.ads.internal.n.d.2
            @Override // com.facebook.ads.internal.v.a.a.InterfaceC0054a
            public Map<String, String> a() {
                HashMap map = new HashMap();
                if (!com.facebook.ads.internal.g.b.c) {
                    map.put("X-FB-Pool-Routing-Token", new d(applicationContext, true).a());
                }
                return map;
            }
        });
    }

    private static void a(final Context context, boolean z) {
        if (b.compareAndSet(0, 1)) {
            try {
                o.a();
                final SharedPreferences sharedPreferences = context.getSharedPreferences(com.facebook.ads.internal.w.f.a.a("FBAdPrefs", context), 0);
                final String str = "AFP;" + new com.facebook.ads.internal.l.b(context).g();
                c = sharedPreferences.getString(str, null);
                FutureTask futureTask = new FutureTask(new Callable<Boolean>() { // from class: com.facebook.ads.internal.n.d.1
                    @Override // java.util.concurrent.Callable
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public Boolean call() {
                        String unused = d.c = d.b(context, context.getPackageName());
                        sharedPreferences.edit().putString(str, d.c).apply();
                        d.b.set(2);
                        return true;
                    }
                });
                Executors.newSingleThreadExecutor().submit(futureTask);
                if (z) {
                    futureTask.get();
                }
            } catch (Exception e2) {
                b.set(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String b(Context context, String str) {
        try {
            return i.a(new File(context.getPackageManager().getApplicationInfo(str, 0).sourceDir));
        } catch (Exception e2) {
            if (a.compareAndSet(false, true)) {
                com.facebook.ads.internal.w.h.a.b(context.getApplicationContext(), "generic", com.facebook.ads.internal.w.h.b.A, e2);
            }
            return null;
        }
    }

    @Nullable
    private static String b(Context context, boolean z) {
        if (context == null) {
            return "Unknown";
        }
        if (z) {
            return System.getProperty("http.agent");
        }
        if (e != null) {
            return e;
        }
        synchronized (d.class) {
            if (e != null) {
                return e;
            }
            if (Build.VERSION.SDK_INT >= 17) {
                try {
                    e = WebSettings.getDefaultUserAgent(context);
                    return e;
                } catch (Exception e2) {
                }
            }
            try {
                e = a(context, "android.webkit.WebSettings", "android.webkit.WebView");
            } catch (Exception e3) {
                try {
                    e = a(context, "android.webkit.WebSettingsClassic", "android.webkit.WebViewClassic");
                } catch (Exception e4) {
                    WebView webView = new WebView(context.getApplicationContext());
                    e = webView.getSettings().getUserAgentString();
                    webView.destroy();
                }
            }
            return e;
        }
    }

    public static Map<String, String> b(Context context) {
        try {
            return new d(context, false).b();
        } catch (Throwable th) {
            com.facebook.ads.internal.w.h.a.a(th);
            return new HashMap();
        }
    }

    static void safedk_d_clinit_65fc5f5a11051bf6b38d64ad64c226d2() {
        a = new AtomicBoolean();
        b = new AtomicInteger(0);
        c = null;
        d = f.a();
        e = null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0068 A[Catch: IOException -> 0x00a5, TryCatch #1 {IOException -> 0x00a5, blocks: (B:11:0x0063, B:13:0x0068, B:15:0x006d), top: B:45:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x006d A[Catch: IOException -> 0x00a5, TRY_LEAVE, TryCatch #1 {IOException -> 0x00a5, blocks: (B:11:0x0063, B:13:0x0068, B:15:0x006d), top: B:45:0x0063 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0085 A[Catch: IOException -> 0x008e, TryCatch #7 {IOException -> 0x008e, blocks: (B:23:0x0080, B:25:0x0085, B:27:0x008a), top: B:49:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x008a A[Catch: IOException -> 0x008e, TRY_LEAVE, TryCatch #7 {IOException -> 0x008e, blocks: (B:23:0x0080, B:25:0x0085, B:27:0x008a), top: B:49:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @WorkerThread
    public String a() throws Throwable {
        DeflaterOutputStream deflaterOutputStream;
        Base64OutputStream base64OutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        a(this.f, true);
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 0);
                try {
                    deflaterOutputStream = new DeflaterOutputStream(base64OutputStream);
                    try {
                        try {
                            Map<String, String> mapB = b();
                            if (TextUtils.isEmpty(com.facebook.ads.internal.g.b.b)) {
                                com.facebook.ads.internal.g.b.a(this.f);
                                a(this.f);
                            }
                            mapB.put("IDFA", com.facebook.ads.internal.g.b.b);
                            mapB.put("USER_AGENT", a(this.g, this.f, false));
                            deflaterOutputStream.write(new JSONObject(mapB).toString().getBytes());
                            deflaterOutputStream.close();
                            String strReplaceAll = byteArrayOutputStream.toString().replaceAll("\n", "");
                            if (deflaterOutputStream != null) {
                                try {
                                    deflaterOutputStream.close();
                                    if (base64OutputStream != null) {
                                        base64OutputStream.close();
                                    }
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                } catch (IOException e2) {
                                }
                            } else {
                                if (base64OutputStream != null) {
                                    base64OutputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            }
                            return strReplaceAll;
                        } catch (IOException e3) {
                            e = e3;
                            throw new RuntimeException("Failed to build user token", e);
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (deflaterOutputStream != null) {
                            try {
                                deflaterOutputStream.close();
                                if (base64OutputStream != null) {
                                    base64OutputStream.close();
                                }
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                            } catch (IOException e4) {
                                throw th;
                            }
                        } else {
                            if (base64OutputStream != null) {
                                base64OutputStream.close();
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e5) {
                    e = e5;
                    deflaterOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    deflaterOutputStream = null;
                    if (deflaterOutputStream != null) {
                        deflaterOutputStream.close();
                        if (base64OutputStream != null) {
                            base64OutputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    } else {
                        if (base64OutputStream != null) {
                            base64OutputStream.close();
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
                deflaterOutputStream = null;
                base64OutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                deflaterOutputStream = null;
                base64OutputStream = null;
            }
        } catch (IOException e7) {
            e = e7;
            deflaterOutputStream = null;
            base64OutputStream = null;
            byteArrayOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            deflaterOutputStream = null;
            base64OutputStream = null;
            byteArrayOutputStream = null;
        }
    }

    public Map<String, String> b() {
        a(this.f, false);
        com.facebook.ads.internal.l.a.a(this.f);
        HashMap map = new HashMap();
        map.put("SDK", "android");
        map.put("SDK_VERSION", "5.1.0");
        map.put("LOCALE", Locale.getDefault().toString());
        float f = x.b;
        int i = this.f.getResources().getDisplayMetrics().widthPixels;
        int i2 = this.f.getResources().getDisplayMetrics().heightPixels;
        map.put("DENSITY", String.valueOf(f));
        map.put("SCREEN_WIDTH", String.valueOf((int) (i / f)));
        map.put("SCREEN_HEIGHT", String.valueOf((int) (i2 / f)));
        map.put("ATTRIBUTION_ID", com.facebook.ads.internal.g.b.a);
        map.put("ID_SOURCE", com.facebook.ads.internal.g.b.d);
        map.put("OS", Constants.JAVASCRIPT_INTERFACE_NAME);
        map.put("OSVERS", com.facebook.ads.internal.l.b.a);
        map.put("BUNDLE", this.g.f());
        map.put("APPNAME", this.g.d());
        map.put("APPVERS", this.g.g());
        map.put("APPBUILD", String.valueOf(this.g.h()));
        map.put("CARRIER", this.g.c());
        map.put("MAKE", this.g.a());
        map.put("MODEL", this.g.b());
        map.put("ROOTED", String.valueOf(d.d));
        map.put("INSTALLER", this.g.e());
        map.put("SDK_CAPABILITY", com.facebook.ads.internal.w.b.b.b());
        map.put("NETWORK_TYPE", String.valueOf(u.a(this.f).g));
        map.put("SESSION_TIME", v.a(o.b()));
        map.put("SESSION_ID", o.c());
        if (c != null) {
            map.put("AFP", c);
        }
        String strA = f.a(this.f);
        if (strA != null) {
            map.put("ASHAS", strA);
        }
        map.put("UNITY", String.valueOf(h.a(this.f)));
        String mediationService = AdInternalSettings.getMediationService();
        if (mediationService != null) {
            map.put("MEDIATION_SERVICE", mediationService);
        }
        map.put("ACCESSIBILITY_ENABLED", String.valueOf(this.g.i()));
        if (this.g.j() != -1) {
            map.put("APP_MIN_SDK_VERSION", String.valueOf(this.g.j()));
        }
        map.put("VALPARAMS", b.a(this.f));
        map.put("ANALOG", k.a(com.facebook.ads.internal.l.a.a()));
        map.put("PROCESS", c.a(this.f));
        return map;
    }
}
