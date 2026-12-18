package com.tapjoy.internal;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyNotificationsBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.Tapjoy;
import com.tapjoy.TapjoyReceiver;
import com.vungle.warren.ui.VungleActivity;

/* JADX INFO: loaded from: classes.dex */
public final class gd extends r {
    private static gd c;

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static synchronized gd b(Context context) {
        if (c == null) {
            c = new gd(context);
        }
        return c;
    }

    private gd(Context context) {
        super(context, new t() { // from class: com.tapjoy.internal.gd.1
            @Override // com.tapjoy.internal.t
            public final String a(Context context2) {
                return gl.a(context2).b.getString("gcm.senderIds", "");
            }

            @Override // com.tapjoy.internal.t
            public final void a(Context context2, String str) {
                p.a(gl.a(context2).b, "gcm.senderIds", str);
            }

            @Override // com.tapjoy.internal.t
            public final String b(Context context2) {
                return gl.a(context2).b.getString("gcm.regId", "");
            }

            @Override // com.tapjoy.internal.t
            public final void b(Context context2, String str) {
                p.a(gl.a(context2).b, "gcm.regId", str);
            }

            @Override // com.tapjoy.internal.t
            public final boolean c(Context context2) {
                return gl.a(context2).b.getBoolean("gcm.stale", true);
            }

            @Override // com.tapjoy.internal.t
            public final void a(Context context2, boolean z) {
                p.a(gl.a(context2).b, "gcm.stale", z);
            }

            @Override // com.tapjoy.internal.t
            public final int d(Context context2) {
                return gl.a(context2).b.getInt("gcm.appVersion", Integer.MIN_VALUE);
            }

            @Override // com.tapjoy.internal.t
            public final void a(Context context2, int i) {
                p.a(gl.a(context2).b, "gcm.appVersion", i);
            }

            @Override // com.tapjoy.internal.t
            public final boolean e(Context context2) {
                return gl.a(context2).b.getBoolean("gcm.onServer", false);
            }

            @Override // com.tapjoy.internal.t
            public final void b(Context context2, boolean z) {
                gl.a(context2).a(z);
            }

            @Override // com.tapjoy.internal.t
            public final long f(Context context2) {
                return gl.a(context2).b.getLong("gcm.onServerExpirationTime", 0L);
            }

            @Override // com.tapjoy.internal.t
            public final void a(Context context2, long j) {
                SharedPreferences.Editor editorEdit = gl.a(context2).b.edit();
                editorEdit.putLong("gcm.onServerExpirationTime", j);
                editorEdit.commit();
            }

            @Override // com.tapjoy.internal.t
            public final int g(Context context2) {
                return gl.a(context2).b.getInt("gcm.backoff", 0);
            }

            @Override // com.tapjoy.internal.t
            public final void b(Context context2, int i) {
                p.a(gl.a(context2).b, "gcm.backoff", i);
            }
        });
    }

    final void e(String str) {
        if (str == null || str.length() <= 0) {
            return;
        }
        super.a(this.a);
        super.a(new String[]{str}[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.s
    public final void a(Context context, String str) {
        new Object[1][0] = str;
        gb.a(context).a(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.s
    public final void b(String str) {
        new Object[1][0] = str;
        a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.s
    public final boolean a(Context context, Intent intent) {
        boolean z;
        Object[] objArr = {intent, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent)};
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "fiverocks");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null) {
            if (!ge.a(context).f()) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "title");
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "message");
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 != null) {
                    Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent);
                    Object obj = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.get("rich");
                    Object obj2 = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.get("sound");
                    Object obj3 = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.get("important");
                    String string = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.getString("payload");
                    Object obj4 = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.get("always");
                    boolean z2 = "true".equals(obj4) || Boolean.TRUE.equals(obj4);
                    Object obj5 = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.get("repeatable");
                    boolean z3 = "true".equals(obj5) || Boolean.TRUE.equals(obj5);
                    String string2 = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.getString(VungleActivity.PLACEMENT_EXTRA);
                    int iB = b(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.get("nid"));
                    if (z2 || !gb.a(context).d()) {
                        String strA = ct.a(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                        boolean zA = a(obj);
                        boolean zA2 = a(obj2);
                        a(obj3);
                        Notification notificationA = a(context, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412, strA, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414, zA, zA2, string, string2, iB);
                        gb gbVarA = gb.a(context);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        gbVarA.b(context);
                        if (gbVarA.f.a(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412, jCurrentTimeMillis, z3)) {
                            ga gaVar = gbVarA.g;
                            dy.a aVarA = gaVar.a(eb.APP, "push_show");
                            aVarA.s = new ef(null, null, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                            gaVar.a(aVarA);
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            TapJoyNotificationsBridge.notificationManagerNotify((NotificationManager) context.getSystemService("notification"), iB, notificationA);
                        }
                    }
                }
                return true;
            }
            ga gaVar2 = gb.a(context).g;
            dy.a aVarA2 = gaVar2.a(eb.APP, "push_ignore");
            aVarA2.s = new ef(null, null, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
            gaVar2.a(aVarA2);
            return true;
        }
        return false;
    }

    private static boolean a(Object obj) {
        return Boolean.TRUE.equals(obj) || "true".equals(obj);
    }

    private static int b(Object obj) {
        if (obj instanceof Number) {
            return ((Number) obj).intValue();
        }
        if (obj instanceof String) {
            try {
                return Integer.parseInt((String) obj);
            } catch (NumberFormatException e) {
            }
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.s
    public final void a(int i) {
        new Object[1][0] = Integer.valueOf(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.s
    public final boolean c(String str) {
        new Object[1][0] = str;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.s
    public final boolean d(String str) {
        new Object[1][0] = str;
        return false;
    }

    private static int a(Bundle bundle, String str, Context context) {
        if (bundle != null) {
            Object obj = bundle.get(str);
            if (obj instanceof Integer) {
                int iIntValue = ((Integer) obj).intValue();
                try {
                    if ("drawable".equals(context.getResources().getResourceTypeName(iIntValue))) {
                        return iIntValue;
                    }
                } catch (Resources.NotFoundException e) {
                }
            }
            if (obj != null) {
                Object[] objArr = {str};
                if (fy.a) {
                    ac.a(4, "Tapjoy", "meta-data of {} invalid", objArr);
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r8v2, types: [android.text.Spanned] */
    private static Notification a(Context context, String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, int i) {
        Intent intent = new Intent(context.getApplicationContext(), (Class<?>) TapjoyReceiver.class);
        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "com.tapjoy.PUSH_CLICK");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.tapjoy.PUSH_ID", str);
        if (str4 != null) {
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, Tapjoy.INTENT_EXTRA_PUSH_PAYLOAD, str4);
        }
        if (str5 != null) {
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.tapjoy.PUSH_PLACEMENT", str5);
        }
        int i2 = C.SAMPLE_FLAG_DECODE_ONLY;
        if (Build.VERSION.SDK_INT == 19) {
            i2 = 268435456;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(context.getApplicationContext(), i, intent, i2);
        if (broadcast == null) {
            return null;
        }
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128);
            int length = str2.length();
            CharSequence charSequenceFromHtml = str2;
            if (length == 0) {
                charSequenceFromHtml = packageManager.getApplicationLabel(applicationInfo);
            } else if (z) {
                charSequenceFromHtml = Html.fromHtml(str2);
            }
            if (z) {
                str3 = Html.fromHtml(str3);
            }
            int iA = a(applicationInfo.metaData, "com.tapjoy.notification.icon", context);
            if (iA == 0) {
                iA = applicationInfo.icon != 0 ? applicationInfo.icon : R.drawable.sym_def_app_icon;
            }
            int iA2 = a(applicationInfo.metaData, "com.tapjoy.notification.icon.large", context);
            Bitmap bitmapDecodeResource = iA2 != 0 ? BitmapFactory.decodeResource(context.getResources(), iA2) : null;
            a.d dVar = new a.d(context);
            dVar.r.icon = iA;
            dVar.r.tickerText = charSequenceFromHtml;
            dVar.b = charSequenceFromHtml;
            dVar.c = str3;
            dVar.d = broadcast;
            dVar.r.flags |= 16;
            a.c cVar = new a.c();
            cVar.e = charSequenceFromHtml;
            cVar.a = str3;
            a.d dVarA = dVar.a(cVar);
            if (z2) {
                dVarA.r.defaults = 1;
            }
            if (bitmapDecodeResource != null) {
                dVarA.g = bitmapDecodeResource;
            }
            return a.a.a(dVarA);
        } catch (PackageManager.NameNotFoundException e) {
            return null;
        }
    }
}
