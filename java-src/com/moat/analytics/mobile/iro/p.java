package com.moat.analytics.mobile.iro;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.support.annotation.FloatRange;
import android.telephony.TelephonyManager;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static long f370;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String f371;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static a f372;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static b f373;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/p;-><clinit>()V");
            safedk_p_clinit_aba36b3f3d5471f5076097dc698e7ce3();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/p;-><clinit>()V");
        }
    }

    p() {
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static double m348() {
        try {
            AudioManager audioManager = (AudioManager) com.moat.analytics.mobile.iro.a.m216().getSystemService(m349("㇕ꍩ\uf102߆嗠殛").intern());
            return ((double) m339()) / ((double) audioManager.getStreamMaxVolume(3));
        } catch (Exception e) {
            o.m337(e);
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m339() {
        try {
            return ((AudioManager) com.moat.analytics.mobile.iro.a.m216().getSystemService(m349("㇕ꍩ\uf102߆嗠殛").intern())).getStreamVolume(3);
        } catch (Exception e) {
            o.m337(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static void m341(final Application application) {
        try {
            MoatAnalyticsThreadBridge.asyncTaskExecute(new Runnable() { // from class: com.moat.analytics.mobile.iro.p.1
                public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
                    Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                        return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                    String id = p0.getId();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                    return id;
                }

                public static boolean safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(AdvertisingIdClient.Info p0) {
                    Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                    boolean zIsLimitAdTrackingEnabled = p0.isLimitAdTrackingEnabled();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->isLimitAdTrackingEnabled()Z");
                    return zIsLimitAdTrackingEnabled;
                }

                public static AdvertisingIdClient.Info safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(Context p0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
                    Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(p0);
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                    return advertisingIdInfo;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        AdvertisingIdClient.Info infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(application);
                        if (!safedk_AdvertisingIdClient$Info_isLimitAdTrackingEnabled_cdfec3fce844ac75639bce44e64d9f54(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb)) {
                            String unused = p.f371 = safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb);
                            com.moat.analytics.mobile.iro.b.m225(3, "Util", this, "Retrieved Advertising ID = " + p.f371);
                        } else {
                            com.moat.analytics.mobile.iro.b.m225(3, "Util", this, "User has limited ad tracking");
                        }
                    } catch (Exception e) {
                        o.m337(e);
                    }
                }
            });
        } catch (Exception e) {
            o.m337(e);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m349(String str) {
        char[] charArray = str.toCharArray();
        char c = charArray[0];
        char[] cArr = new char[charArray.length - 1];
        int i = 1;
        while (true) {
            switch (i < charArray.length ? 'K' : (char) 11) {
                case 'K':
                    cArr[i - 1] = (char) (((long) (charArray[i] ^ (i * c))) ^ f370);
                    i++;
                    break;
                default:
                    return new String(cArr);
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static String m347() {
        return f371;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static Context m343() {
        WeakReference<Context> weakReference = ((j) MoatAnalytics.getInstance()).f342;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static b m344() {
        if (f373 == null || !f373.f384) {
            f373 = new b((byte) 0);
        }
        return f373;
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class b {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private String f381;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private String f382;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private String f383;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private boolean f384;

        /* synthetic */ b(byte b) {
            this();
        }

        private b() {
            this.f384 = false;
            this.f382 = "_unknown_";
            this.f381 = "_unknown_";
            this.f383 = "_unknown_";
            try {
                Context contextM343 = p.m343();
                if (contextM343 != null) {
                    this.f384 = true;
                    PackageManager packageManager = contextM343.getPackageManager();
                    this.f381 = contextM343.getPackageName();
                    this.f382 = packageManager.getApplicationLabel(contextM343.getApplicationInfo()).toString();
                    this.f383 = packageManager.getInstallerPackageName(this.f381);
                } else {
                    com.moat.analytics.mobile.iro.b.m225(3, "Util", this, "Can't get app name, appContext is null.");
                }
            } catch (Exception e) {
                o.m337(e);
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final String m352() {
            return this.f382;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final String m351() {
            return this.f381;
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final String m353() {
            return this.f383 != null ? this.f383 : "_unknown_";
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static a m340() {
        if (f372 == null || !f372.f380) {
            f372 = new a((byte) 0);
        }
        return f372;
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        String f375;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        String f376;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        Integer f377;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        boolean f378;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        boolean f379;

        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
        boolean f380;

        /* synthetic */ a(byte b) {
            this();
        }

        private a() {
            this.f376 = "_unknown_";
            this.f375 = "_unknown_";
            this.f377 = -1;
            this.f378 = false;
            this.f379 = false;
            this.f380 = false;
            try {
                Context contextM343 = p.m343();
                if (contextM343 != null) {
                    this.f380 = true;
                    TelephonyManager telephonyManager = (TelephonyManager) contextM343.getSystemService("phone");
                    this.f376 = telephonyManager.getSimOperatorName();
                    this.f375 = telephonyManager.getNetworkOperatorName();
                    this.f377 = Integer.valueOf(telephonyManager.getPhoneType());
                    this.f378 = p.m342();
                    this.f379 = p.m346(contextM343);
                }
            } catch (Exception e) {
                o.m337(e);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static boolean m346(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m342() {
        int i;
        WeakReference<Context> weakReference = ((j) MoatAnalytics.getInstance()).f342;
        Context context = weakReference != null ? weakReference.get() : null;
        switch (context == null ? '9' : 'X') {
            case '9':
                i = 0;
                break;
            default:
                switch (Build.VERSION.SDK_INT < 17 ? (char) 14 : 'J') {
                    case 'J':
                        i = Settings.Global.getInt(context.getContentResolver(), m349("涓Ｏ䦟\uda06Ⓨ녧ρ涹︧䢚픆⟨").intern(), 0);
                        break;
                    default:
                        i = Settings.Secure.getInt(context.getContentResolver(), m349("涓Ｏ䦟\uda06Ⓨ녧ρ涹︧䢚픆⟨").intern(), 0);
                        break;
                }
                break;
        }
        switch (i != 1 ? 'c' : '/') {
            case 'c':
                return false;
            default:
                return true;
        }
    }

    static void safedk_p_clinit_aba36b3f3d5471f5076097dc698e7ce3() {
        f370 = 9141242330850693853L;
        f373 = null;
        f372 = null;
    }
}
