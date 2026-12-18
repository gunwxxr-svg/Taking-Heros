package com.inmobi.commons.core.utilities.uid;

import android.annotation.SuppressLint;
import android.content.Context;
import android.provider.Settings;
import android.support.annotation.Nullable;
import com.inmobi.commons.core.utilities.f;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import java.security.MessageDigest;

/* JADX INFO: compiled from: UidHelper.java */
/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String a = null;
    private static final Object b = null;
    private static c c;
    private static a d;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/uid/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/uid/c;-><clinit>()V");
            safedk_c_clinit_b7ba01411e7aacc664658a2dd1f93269();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/uid/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_b7ba01411e7aacc664658a2dd1f93269() {
        a = c.class.getSimpleName();
        b = new Object();
    }

    public static c a() {
        c cVar = c;
        if (cVar == null) {
            synchronized (b) {
                cVar = c;
                if (cVar == null) {
                    cVar = new c();
                    c = cVar;
                }
            }
        }
        return cVar;
    }

    private c() {
    }

    public static void c() {
        String str;
        try {
            if (!f.a("root")) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, a, "Publisher device Id is " + a(e(), "SHA-1"));
            } else {
                a aVar = d;
                if (aVar != null && (str = aVar.a) != null) {
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, a, "Publisher device Id is " + str);
                }
            }
        } catch (Exception e) {
            new StringBuilder("SDK encountered an unexpected error attempting to print the publisher test ID; ").append(e.getMessage());
        }
    }

    public static String d() {
        return "1";
    }

    static String a(String str, String str2) {
        if (str != null) {
            try {
                if (!"".equals(str.trim())) {
                    MessageDigest messageDigest = MessageDigest.getInstance(str2);
                    messageDigest.update(str.getBytes());
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (byte b2 : bArrDigest) {
                        stringBuffer.append(Integer.toString((b2 & 255) + 256, 16).substring(1));
                    }
                    return stringBuffer.toString();
                }
            } catch (Exception e) {
                new StringBuilder("SDK encountered an unexpected error attempting to get digested UID; ").append(e.getMessage());
                return null;
            }
        }
        return "TEST_EMULATOR";
    }

    @SuppressLint({"HardwareIds"})
    static String e() {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return "";
        }
        try {
            String string = Settings.Secure.getString(contextB.getContentResolver(), "android_id");
            if (string == null) {
                return Settings.System.getString(contextB.getContentResolver(), "android_id");
            }
            return string;
        } catch (Exception e) {
            return "";
        }
    }

    static a f() {
        return d;
    }

    @Nullable
    public static Boolean g() {
        a();
        a aVar = d;
        if (aVar == null) {
            return null;
        }
        return aVar.b;
    }

    public final void b() {
        try {
            final b bVar = new b();
            a aVar = new a();
            d = aVar;
            aVar.a = bVar.a.c(CampaignEx.JSON_KEY_ADV_ID);
            d.b = bVar.a.a.contains("limit_ad_tracking") ? Boolean.valueOf(bVar.a.b("limit_ad_tracking", true)) : null;
            inMobiThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.inmobi.commons.core.utilities.uid.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Class<?> cls = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                        Class<?> cls2 = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
                        Object objInvoke = cls.getDeclaredMethod("getAdvertisingIdInfo", Context.class).invoke(null, com.inmobi.commons.a.a.b());
                        String str = (String) cls2.getDeclaredMethod("getId", null).invoke(objInvoke, null);
                        c.d.a = str;
                        bVar.a.a(CampaignEx.JSON_KEY_ADV_ID, str);
                        Boolean bool = (Boolean) cls2.getDeclaredMethod("isLimitAdTrackingEnabled", null).invoke(objInvoke, null);
                        c.d.b = bool;
                        bVar.a.a("limit_ad_tracking", bool.booleanValue());
                    } catch (Exception e) {
                        String unused = c.a;
                        new StringBuilder("SDK encountered unexpected error in trying to set the advertising ID ").append(e.getMessage());
                    }
                }
            }));
        } catch (Exception e) {
            new StringBuilder("SDK encountered unexpected error in setting the advertising ID; ").append(e.getMessage());
        }
    }
}
