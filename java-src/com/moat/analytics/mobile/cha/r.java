package com.moat.analytics.mobile.cha;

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

/* JADX INFO: loaded from: classes2.dex */
final class r {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f160;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static e f161;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static d f162;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f163;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String f164;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int[] f165;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/r;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/r;-><clinit>()V");
            safedk_r_clinit_0d15eafeed637f0a4c9100cbb6ec608e();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/r;-><clinit>()V");
        }
    }

    public static int[] safedk_b_a_7b0a3780f6f6f9d7228ee9aac9db01c1(char[] p0, int[] p1, boolean p2) {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/impl/b;->a([C[IZ)[I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/b;->a([C[IZ)[I");
        int[] iArrA = com.chartboost.sdk.impl.b.a(p0, p1, p2);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/b;->a([C[IZ)[I");
        return iArrA;
    }

    r() {
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static double m174() {
        try {
            AudioManager audioManager = (AudioManager) c.m54().getSystemService(m171(new int[]{-1741845568, 995393484, -1443163044, -1832527325}, 5).intern());
            return ((double) m165()) / ((double) audioManager.getStreamMaxVolume(3));
        } catch (Exception e2) {
            o.m153(e2);
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m165() {
        try {
            return ((AudioManager) c.m54().getSystemService(m171(new int[]{-1741845568, 995393484, -1443163044, -1832527325}, 5).intern())).getStreamVolume(3);
        } catch (Exception e2) {
            o.m153(e2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static void m172(final Application application) {
        try {
            MoatAnalyticsThreadBridge.asyncTaskExecute(new Runnable() { // from class: com.moat.analytics.mobile.cha.r.5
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
                            String unused = r.f164 = safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb);
                            a.m33(3, "Util", this, "Retrieved Advertising ID = " + r.f164);
                        } else {
                            a.m33(3, "Util", this, "User has limited ad tracking");
                        }
                    } catch (Exception e2) {
                        o.m153(e2);
                    }
                }
            });
        } catch (Exception e2) {
            o.m153(e2);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static String m170() {
        return f164;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static Context m173() {
        WeakReference<Context> weakReference = ((f) MoatAnalytics.getInstance()).f60;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static e m167() {
        if (f161 == null || !f161.f175) {
            f161 = new e((byte) 0);
        }
        return f161;
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class e {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private String f173;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private String f174;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private boolean f175;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private String f176;

        /* synthetic */ e(byte b) {
            this();
        }

        private e() {
            this.f175 = false;
            this.f173 = "_unknown_";
            this.f174 = "_unknown_";
            this.f176 = "_unknown_";
            try {
                Context contextM173 = r.m173();
                if (contextM173 != null) {
                    this.f175 = true;
                    PackageManager packageManager = contextM173.getPackageManager();
                    this.f174 = contextM173.getPackageName();
                    this.f173 = packageManager.getApplicationLabel(contextM173.getApplicationInfo()).toString();
                    this.f176 = packageManager.getInstallerPackageName(this.f174);
                } else {
                    a.m33(3, "Util", this, "Can't get app name, appContext is null.");
                }
            } catch (Exception e) {
                o.m153(e);
            }
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final String m178() {
            return this.f173;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final String m177() {
            return this.f174;
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final String m179() {
            return this.f176 != null ? this.f176 : "_unknown_";
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m171(int[] iArr, int i) {
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length << 1];
        int[] iArr2 = (int[]) f165.clone();
        int i2 = 0;
        while (true) {
            switch (i2 < iArr.length ? (char) 0 : (char) 1) {
                case 1:
                    return new String(cArr2, 0, i);
                default:
                    cArr[0] = iArr[i2] >>> 16;
                    cArr[1] = (char) iArr[i2];
                    cArr[2] = iArr[i2 + 1] >>> 16;
                    cArr[3] = (char) iArr[i2 + 1];
                    safedk_b_a_7b0a3780f6f6f9d7228ee9aac9db01c1(cArr, iArr2, false);
                    cArr2[i2 << 1] = cArr[0];
                    cArr2[(i2 << 1) + 1] = cArr[1];
                    cArr2[(i2 << 1) + 2] = cArr[2];
                    cArr2[(i2 << 1) + 3] = cArr[3];
                    i2 += 2;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static d m168() {
        if (f162 == null || !f162.f167) {
            f162 = new d((byte) 0);
        }
        return f162;
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class d {

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        boolean f167;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean f168;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        boolean f169;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        String f170;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        String f171;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        Integer f172;

        /* synthetic */ d(byte b) {
            this();
        }

        private d() {
            this.f170 = "_unknown_";
            this.f171 = "_unknown_";
            this.f172 = -1;
            this.f169 = false;
            this.f168 = false;
            this.f167 = false;
            try {
                Context contextM173 = r.m173();
                if (contextM173 != null) {
                    this.f167 = true;
                    TelephonyManager telephonyManager = (TelephonyManager) contextM173.getSystemService("phone");
                    this.f170 = telephonyManager.getSimOperatorName();
                    this.f171 = telephonyManager.getNetworkOperatorName();
                    this.f172 = Integer.valueOf(telephonyManager.getPhoneType());
                    this.f169 = r.m164();
                    this.f168 = r.m169(contextM173);
                }
            } catch (Exception e) {
                o.m153(e);
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static boolean m169(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static /* synthetic */ boolean m164() {
        int i;
        WeakReference<Context> weakReference = ((f) MoatAnalytics.getInstance()).f60;
        Context context = weakReference != null ? weakReference.get() : null;
        switch (context == null ? (char) 0 : (char) 1) {
            case 0:
                i = 0;
                break;
            default:
                int i2 = f160 + 27;
                f163 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                switch (Build.VERSION.SDK_INT < 17 ? (char) 22 : (char) 19) {
                    case 22:
                        i = Settings.Secure.getInt(context.getContentResolver(), m171(new int[]{-474338915, -1244865125, 562481890, 44523707, -1306238932, 74746991}, 11).intern(), 0);
                        break;
                    default:
                        int i3 = f160 + 87;
                        f163 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        i = Settings.Global.getInt(context.getContentResolver(), m171(new int[]{-474338915, -1244865125, 562481890, 44523707, -1306238932, 74746991}, 11).intern(), 0);
                        break;
                }
                break;
        }
        switch (i != 1 ? (char) 0 : (char) 1) {
            case 1:
                int i4 = f163 + 33;
                f160 = i4 % 128;
                if (i4 % 2 == 0) {
                }
                return true;
            default:
                return false;
        }
    }

    static void safedk_r_clinit_0d15eafeed637f0a4c9100cbb6ec608e() {
        f165 = new int[]{-39340411, 1646369784, -593413711, -1069164445, -50787683, -1327220997, 423245644, -742130253, 54775946, -495304555, 1880137505, 1742082653, 65717847, 1497802820, 828947133, -614454858, 941569790, -1897799303};
        f163 = 0;
        f160 = 1;
        f161 = null;
        f162 = null;
    }
}
