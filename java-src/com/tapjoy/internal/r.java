package com.tapjoy.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.gcm.GoogleCloudMessaging;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.sql.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public abstract class r extends s {
    public final Context a;
    public final t b;
    private boolean c = false;

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static String safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getPackage()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getPackage();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    public r(Context context, t tVar) {
        this.a = context.getApplicationContext();
        this.b = tVar;
    }

    private boolean b() {
        boolean zE = this.b.e(this.a);
        if (zE) {
            long jF = this.b.f(this.a);
            if (jF != 0 && System.currentTimeMillis() > jF) {
                new Object[1][0] = new Timestamp(jF);
                return false;
            }
        }
        return zE;
    }

    public final boolean a() {
        String strA = this.b.a(this.a);
        if (ct.c(strA)) {
            return false;
        }
        a(strA);
        return true;
    }

    protected final void a(String str) {
        String strB = this.b.b(this.a);
        if (strB.length() == 0) {
            e(str);
            return;
        }
        String strA = this.b.a(this.a);
        if (!str.equals(strA)) {
            Object[] objArr = {strA, str, strB};
            e(str);
            return;
        }
        int iD = this.b.d(this.a);
        int iA = ae.a(this.a);
        if (iD != Integer.MIN_VALUE && iD != iA) {
            Object[] objArr2 = {Integer.valueOf(iD), Integer.valueOf(iA), strB};
            e(str);
        } else if (this.b.c(this.a)) {
            new Object[1][0] = strB;
            e(str);
        } else if (!b()) {
            Object[] objArr3 = {str, strB};
            a(this.a, strB);
        } else {
            Object[] objArr4 = {str, strB};
        }
    }

    private void e(String str) {
        this.b.a(this.a, str);
        this.b.a(this.a, true);
        if ((this.c || !b(this.a, str)) && c(this.a, str)) {
        }
    }

    private static boolean b(Context context, String str) {
        try {
            int iB = ae.b(context.getPackageManager(), "com.google.android.gms");
            if (iB >= 3159130) {
                Object[] objArr = {Integer.valueOf(iB), str};
                Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.google.android.gms");
                b(context, intent);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "sender", str);
                return safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent) != null;
            }
            new Object[1][0] = Integer.valueOf(iB);
            return false;
        } catch (RuntimeException e) {
        }
    }

    private static boolean c(Context context, String str) {
        try {
            Object[] objArr = {Integer.valueOf(ae.b(context.getPackageManager(), "com.google.android.gsf")), str};
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.google.android.gsf");
            b(context, intent);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "sender", str);
            return safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent) != null;
        } catch (RuntimeException e) {
            return false;
        }
    }

    private static void b(Context context, Intent intent) {
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "app", PendingIntent.getBroadcast(context, 0, new Intent(), 0));
    }

    protected final void a(Context context) {
        this.b.b(context, 3000);
    }

    public final boolean a(Intent intent) {
        boolean zD;
        String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent);
        if ("com.google.android.c2dm.intent.REGISTRATION".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "registration_id");
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "unregistered");
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "error");
            if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null) {
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.length() > 0) {
                    if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.startsWith("|")) {
                        return false;
                    }
                    f(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                    return false;
                }
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 == null && strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 == null && !this.c) {
                    this.c = true;
                    a();
                    return true;
                }
            }
            if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 == null) {
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 == null) {
                    return false;
                }
                if ("SERVICE_NOT_AVAILABLE".equals(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414)) {
                    zD = c(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414);
                } else {
                    if (!this.c) {
                        c(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414);
                        this.c = true;
                        a();
                    } else {
                        zD = d(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414);
                    }
                    return true;
                }
                if (zD) {
                    int iG = this.b.g(this.a);
                    new Object[1][0] = Integer.valueOf(iG);
                    Intent intent2 = new Intent("com.google.android.gcm.intent.RETRY");
                    safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent2, this.a.getPackageName());
                    ((AlarmManager) this.a.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(3, SystemClock.elapsedRealtime() + ((long) iG), PendingIntent.getBroadcast(this.a, 0, intent2, 0));
                    if (iG < 3600000) {
                        this.b.b(this.a, iG * 2);
                    }
                }
                return true;
            }
            String strB = this.b.b(this.a);
            a(this.a);
            this.b.b(this.a, false);
            this.b.b(this.a, "");
            this.b.a(this.a, true);
            b(strB);
            return false;
        }
        if ("com.google.android.c2dm.intent.RECEIVE".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "message_type");
            if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415 != null) {
                if (GoogleCloudMessaging.MESSAGE_TYPE_DELETED.equals(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415)) {
                    String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "total_deleted");
                    if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416 == null) {
                        return false;
                    }
                    try {
                        int i = Integer.parseInt(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416);
                        new Object[1][0] = Integer.valueOf(i);
                        a(i);
                        return false;
                    } catch (NumberFormatException e) {
                        new Object[1][0] = strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416;
                        return false;
                    }
                }
                new Object[1][0] = strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415;
                return false;
            }
            return a(this.a, intent);
        }
        if (!"com.google.android.gcm.intent.RETRY".equals(strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0)) {
            new Object[1][0] = strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0;
            return false;
        }
        String strSafedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4 = safedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4(intent);
        if (strSafedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4 == null || !strSafedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4.equals(this.a.getPackageName())) {
            new Object[1][0] = strSafedk_Intent_getPackage_639fdfe426692e02bb2a66740d6af6f4;
            return false;
        }
        a();
        return true;
    }

    private synchronized void f(String str) {
        a(this.a);
        this.b.a(this.a, false);
        this.b.a(this.a, ae.a(this.a));
        if (!str.equals(this.b.b(this.a))) {
            new Object[1][0] = str;
            this.b.b(this.a, false);
            this.b.b(this.a, str);
            a(this.a, str);
        } else if (!b()) {
            new Object[1][0] = str;
            a(this.a, str);
        } else {
            new Object[1][0] = str;
        }
    }
}
