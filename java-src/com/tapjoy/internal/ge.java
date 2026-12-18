package com.tapjoy.internal;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConnectFlag;
import java.io.File;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class ge {
    public static final String a = null;
    private static ge d;
    public final ek.a b;
    public final gl c;
    private final ed.a e;
    private final dx.a f;
    private final Context g;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ge;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ge;-><clinit>()V");
            safedk_ge_clinit_0169299e81b60c7cdd9aa8e0cbd4f58e();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ge;-><clinit>()V");
        }
    }

    static void safedk_ge_clinit_0169299e81b60c7cdd9aa8e0cbd4f58e() {
        a = UUID.randomUUID().toString();
    }

    public static synchronized ge a(Context context) {
        if (d == null) {
            d = new ge(context, gl.a(context));
        }
        return d;
    }

    private ge(Context context, gl glVar) {
        String strA;
        gp.a();
        this.e = new ed.a();
        this.f = new dx.a();
        this.b = new ek.a();
        this.e.p = "11.12.1/Android";
        this.e.g = Constants.JAVASCRIPT_INTERFACE_NAME;
        this.e.h = Build.VERSION.RELEASE;
        this.e.e = Build.MANUFACTURER;
        this.e.f = Build.MODEL;
        this.e.l = Locale.getDefault().toString();
        this.e.m = TimeZone.getDefault().getID();
        Context applicationContext = context.getApplicationContext();
        this.g = applicationContext;
        ed.a aVar = this.e;
        if (fd.b().b(TapjoyConnectFlag.DISABLE_ANDROID_ID_AS_ANALYTICS_ID)) {
            strA = null;
        } else {
            String string = Settings.Secure.getString(applicationContext.getContentResolver(), "android_id");
            strA = !"9774d56d682e549c".equals(string) ? ct.b(string) : null;
        }
        if (strA == null) {
            File fileA = w.a(applicationContext);
            strA = aa.a(new File(gb.c(applicationContext), "deviceid"), fileA != null ? new File(fileA, ".io.5rocks") : null);
        }
        aVar.d = strA;
        String strA2 = ab.a(applicationContext);
        if (strA2 != null) {
            this.e.c = strA2.replace(":", "").toLowerCase(Locale.US);
        }
        PackageManager packageManager = applicationContext.getPackageManager();
        TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
        if (telephonyManager != null) {
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (!ct.c(simCountryIso)) {
                this.e.q = simCountryIso.toUpperCase(Locale.US);
            }
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (!ct.c(networkCountryIso)) {
                this.e.r = networkCountryIso.toUpperCase(Locale.US);
            }
        }
        String packageName = applicationContext.getPackageName();
        this.e.n = packageName;
        ed.a aVar2 = this.e;
        Signature[] signatureArrE = ae.e(packageManager, packageName);
        aVar2.o = ct.a((signatureArrE == null || signatureArrE.length <= 0) ? null : Base64.encodeToString(cm.a(signatureArrE[0].toByteArray()), 2));
        this.f.c = ae.a(packageManager, packageName);
        this.f.d = Integer.valueOf(ae.b(packageManager, packageName));
        String installerPackageName = packageManager.getInstallerPackageName(packageName);
        if (!ct.c(installerPackageName)) {
            this.f.f = installerPackageName;
        }
        String strA3 = a(packageManager, packageName);
        if (!ct.c(strA3)) {
            this.f.g = strA3;
        }
        a();
        this.c = glVar;
        String strA4 = this.c.c.a();
        if (strA4 != null && strA4.length() > 0) {
            this.e.p = strA4 + " 11.12.1/Android";
        }
        String strB = this.c.b();
        if (strB != null) {
            this.b.d = strB;
        }
        ek.a aVar3 = this.b;
        gl glVar2 = this.c;
        long jC = glVar2.b.getLong("it", 0L);
        if (jC == 0) {
            Context context2 = glVar2.a;
            jC = ae.c(context2.getPackageManager(), context2.getPackageName());
            if (jC == 0) {
                jC = gb.d(glVar2.a).lastModified();
                if (jC == 0) {
                    Context context3 = glVar2.a;
                    jC = new File(ae.d(context3.getPackageManager(), context3.getPackageName())).lastModified();
                    if (jC == 0) {
                        jC = System.currentTimeMillis();
                    }
                }
            }
            glVar2.b.edit().putLong("it", jC).commit();
        }
        aVar3.c = Long.valueOf(jC);
        int iB = this.c.f.b();
        this.b.e = Integer.valueOf(a(7, iB));
        this.b.f = Integer.valueOf(a(30, iB));
        int iB2 = this.c.h.b();
        if (iB2 > 0) {
            this.b.h = Integer.valueOf(iB2);
        }
        long jA = this.c.i.a();
        if (jA > 0) {
            this.b.i = Long.valueOf(jA);
        }
        long jA2 = this.c.j.a();
        if (jA2 > 0) {
            this.b.j = Long.valueOf(jA2);
        }
        long jA3 = this.c.k.a();
        if (jA3 > 0) {
            this.b.k = Long.valueOf(jA3);
        }
        String strA5 = this.c.l.a();
        if (strA5 != null) {
            this.b.l = strA5;
        }
        int iB3 = this.c.m.b();
        if (iB3 > 0) {
            this.b.m = Integer.valueOf(iB3);
        }
        double dA = this.c.n.a();
        if (dA != 0.0d) {
            this.b.n = Double.valueOf(dA);
        }
        long jA4 = this.c.o.a();
        if (jA4 > 0) {
            this.b.o = Long.valueOf(jA4);
        }
        double dA2 = this.c.p.a();
        if (dA2 != 0.0d) {
            this.b.p = Double.valueOf(dA2);
        }
        String strA6 = this.c.g.a();
        if (strA6 != null) {
            try {
                ei eiVar = (ei) ei.c.a(Base64.decode(strA6, 2));
                this.b.g.clear();
                this.b.g.addAll(eiVar.d);
            } catch (IOException e) {
                this.c.g.c();
            } catch (IllegalArgumentException e2) {
                this.c.g.c();
            }
        }
        this.f.e = this.c.q.a();
        this.b.s = this.c.r.a();
        int iIntValue = this.c.s.a().intValue();
        this.b.t = iIntValue != -1 ? Integer.valueOf(iIntValue) : null;
        int iIntValue2 = this.c.t.a().intValue();
        this.b.u = iIntValue2 != -1 ? Integer.valueOf(iIntValue2) : null;
        this.b.v = this.c.u.a();
        this.b.w = this.c.v.a();
        this.b.x = this.c.w.a();
        this.b.y = this.c.x.a();
        this.b.z = this.c.y.a();
        String strA7 = this.c.z.a();
        if (strA7 != null) {
            try {
                ej ejVar = (ej) ej.c.a(Base64.decode(strA7, 2));
                this.b.A.clear();
                this.b.A.addAll(ejVar.d);
            } catch (IOException e3) {
                this.c.z.c();
            } catch (IllegalArgumentException e4) {
                this.c.z.c();
            }
        }
        String strA8 = this.c.A.a();
        boolean zBooleanValue = this.c.B.a().booleanValue();
        if (strA8 != null) {
            this.b.q = strA8;
            this.b.r = Boolean.valueOf(zBooleanValue);
        } else {
            this.b.q = null;
            this.b.r = null;
        }
        this.b.B = this.c.C.a();
    }

    private static String a(PackageManager packageManager, String str) {
        Object obj;
        try {
            Bundle bundle = packageManager.getApplicationInfo(str, 128).metaData;
            if (bundle != null && (obj = bundle.get("com.tapjoy.appstore")) != null) {
                return obj.toString().trim();
            }
        } catch (PackageManager.NameNotFoundException e) {
        }
        return null;
    }

    final void a() {
        Window window;
        synchronized (this) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) this.g.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                Activity activityA = ft.a();
                if (activityA != null && (window = activityA.getWindow()) != null) {
                    int i = displayMetrics.heightPixels;
                    Rect rect = new Rect();
                    window.getDecorView().getWindowVisibleDisplayFrame(rect);
                    displayMetrics.heightPixels = i - rect.top;
                }
                this.e.i = Integer.valueOf(displayMetrics.densityDpi);
                this.e.j = Integer.valueOf(displayMetrics.widthPixels);
                this.e.k = Integer.valueOf(displayMetrics.heightPixels);
            } catch (Exception e) {
            }
        }
    }

    public final ee b() {
        ee eeVar;
        boolean z;
        synchronized (this) {
            this.e.l = Locale.getDefault().toString();
            this.e.m = TimeZone.getDefault().getID();
            boolean z2 = false;
            long jCurrentTimeMillis = System.currentTimeMillis() - 259200000;
            Iterator it = this.b.g.iterator();
            while (it.hasNext()) {
                if (((eh) it.next()).g.longValue() <= jCurrentTimeMillis) {
                    it.remove();
                    z = true;
                } else {
                    z = z2;
                }
                z2 = z;
            }
            if (z2) {
                g();
            }
            eeVar = new ee(this.e.b(), this.f.b(), this.b.b());
        }
        return eeVar;
    }

    final String c() {
        String strA;
        synchronized (this) {
            strA = this.c.d.a();
        }
        return strA;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0127 A[Catch: all -> 0x00ff, LOOP:0: B:23:0x011f->B:25:0x0127, LOOP_END, TryCatch #0 {, blocks: (B:4:0x0005, B:7:0x0030, B:8:0x004c, B:9:0x005a, B:11:0x005c, B:12:0x0093, B:13:0x0096, B:14:0x00a1, B:17:0x00a8, B:31:0x0156, B:32:0x015a, B:21:0x0102, B:23:0x011f, B:25:0x0127, B:26:0x012f, B:33:0x015f), top: B:35:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x014e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0151  */
    public final ef d() {
        Calendar calendar;
        long timeInMillis;
        int i;
        int i2;
        int i3;
        ef efVar = null;
        int i4 = 1;
        synchronized (this) {
            Calendar calendar2 = Calendar.getInstance();
            int i5 = calendar2.get(5) + (calendar2.get(1) * 10000) + (calendar2.get(2) * 100) + 100;
            int iIntValue = this.c.e.a().intValue();
            if (iIntValue != i5) {
                if (iIntValue == 0) {
                    this.b.e = 1;
                    this.b.f = 1;
                    efVar = new ef("fq7_0_1", "fq30_0_1", null);
                } else {
                    int iIntValue2 = this.c.f.a().intValue();
                    int iA = a(7, iIntValue2);
                    int iA2 = a(30, iIntValue2);
                    Calendar calendar3 = Calendar.getInstance();
                    calendar3.set(iIntValue / 10000, ((iIntValue / 100) % 100) - 1, iIntValue % 100);
                    int iSignum = Integer.signum(calendar2.get(1) - calendar3.get(1));
                    switch (iSignum) {
                        case -1:
                            calendar = (Calendar) calendar3.clone();
                            calendar.set(calendar2.get(1), calendar2.get(2), calendar2.get(5));
                            timeInMillis = calendar3.getTimeInMillis();
                            i = 0;
                            while (calendar.getTimeInMillis() < timeInMillis) {
                                calendar.add(5, 1);
                                i++;
                            }
                            if (iSignum > 0) {
                                i2 = -i;
                            } else {
                                i2 = i;
                            }
                            break;
                        case 0:
                        default:
                            i2 = calendar2.get(6) - calendar3.get(6);
                            break;
                        case 1:
                            calendar = (Calendar) calendar2.clone();
                            calendar.set(calendar3.get(1), calendar3.get(2), calendar3.get(5));
                            timeInMillis = calendar2.getTimeInMillis();
                            i = 0;
                            while (calendar.getTimeInMillis() < timeInMillis) {
                                calendar.add(5, 1);
                                i++;
                            }
                            if (iSignum > 0) {
                                i2 = -i;
                            } else {
                                i2 = i;
                            }
                            break;
                    }
                    if (Math.abs(i2) >= 30) {
                        i3 = 0;
                    } else if (i2 >= 0) {
                        i3 = iIntValue2 << i2;
                    } else {
                        i3 = iIntValue2 >> (-i2);
                    }
                    i4 = i3 | 1;
                    int iA3 = a(7, i4);
                    int iA4 = a(30, i4);
                    this.b.e = Integer.valueOf(iA3);
                    this.b.f = Integer.valueOf(iA4);
                    efVar = new ef("fq7_" + iA + "_" + iA3, "fq30_" + iA2 + "_" + iA4, null);
                }
                this.c.e.a(i5);
                this.c.f.a(i4);
            }
        }
        return efVar;
    }

    private static int a(int i, int i2) {
        return Integer.bitCount(((1 << i) - 1) & i2);
    }

    final boolean a(String str, long j, boolean z) {
        synchronized (this) {
            int size = this.b.g.size();
            for (int i = 0; i < size; i++) {
                eh ehVar = (eh) this.b.g.get(i);
                if (ehVar.f.equals(str)) {
                    if (!z) {
                        return false;
                    }
                    eh.a aVarB = ehVar.b();
                    aVarB.d = Long.valueOf(j);
                    this.b.g.set(i, aVarB.b());
                    return true;
                }
            }
            this.b.g.add(new eh(str, Long.valueOf(j)));
            g();
            return true;
        }
    }

    private void g() {
        this.c.g.a(Base64.encodeToString(ei.c.b(new ei(this.b.g)), 2));
    }

    public final boolean a(String str) {
        boolean z;
        synchronized (this) {
            this.c.q.a(str);
            if (str != null) {
                z = cr.a(this.f.e, str) ? false : true;
                this.f.e = str;
            } else {
                z = this.f.e != null;
                this.f.e = null;
            }
        }
        return z;
    }

    public final boolean b(String str) {
        boolean z;
        synchronized (this) {
            this.c.r.a(str);
            z = !cr.a(this.b.s, str);
            if (z) {
                this.b.s = str;
            }
        }
        return z;
    }

    public final boolean a(Integer num) {
        boolean z;
        synchronized (this) {
            this.c.s.a(num);
            z = !cr.a(this.b.t, num);
            if (z) {
                this.b.t = num;
            }
        }
        return z;
    }

    public final boolean b(Integer num) {
        boolean z;
        synchronized (this) {
            this.c.t.a(num);
            z = !cr.a(this.b.u, num);
            if (z) {
                this.b.u = num;
            }
        }
        return z;
    }

    public final boolean a(int i, String str) {
        boolean z = false;
        synchronized (this) {
            try {
                switch (i) {
                    case 1:
                        this.c.u.a(str);
                        z = cr.a(this.b.v, str) ? false : true;
                        if (z) {
                            this.b.v = str;
                        }
                        break;
                    case 2:
                        this.c.v.a(str);
                        z = cr.a(this.b.w, str) ? false : true;
                        if (z) {
                            this.b.w = str;
                        }
                        break;
                    case 3:
                        this.c.w.a(str);
                        z = cr.a(this.b.x, str) ? false : true;
                        if (z) {
                            this.b.x = str;
                        }
                        break;
                    case 4:
                        this.c.x.a(str);
                        z = cr.a(this.b.y, str) ? false : true;
                        if (z) {
                            this.b.y = str;
                        }
                        break;
                    case 5:
                        this.c.y.a(str);
                        z = cr.a(this.b.z, str) ? false : true;
                        if (z) {
                            this.b.z = str;
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final Set e() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.b.A);
        }
        return hashSet;
    }

    public final boolean c(String str) {
        synchronized (this) {
            for (int size = this.b.g.size() - 1; size >= 0; size--) {
                eh ehVar = (eh) this.b.g.get(size);
                if (ehVar.f.equals(str)) {
                    eh.a aVarB = ehVar.b();
                    aVarB.e = Long.valueOf(System.currentTimeMillis());
                    this.b.g.set(size, aVarB.b());
                    g();
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean f() {
        return ((Boolean) cr.b(this.b.B, ek.r)).booleanValue();
    }

    public final boolean a(boolean z) {
        boolean z2;
        synchronized (this) {
            this.c.C.a(z);
            z2 = z != ((Boolean) cr.b(this.b.B, ek.r)).booleanValue();
            this.b.B = Boolean.valueOf(z);
        }
        return z2;
    }
}
