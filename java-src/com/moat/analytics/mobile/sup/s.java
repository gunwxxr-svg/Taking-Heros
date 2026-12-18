package com.moat.analytics.mobile.sup;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.provider.Settings;
import android.support.annotation.FloatRange;
import android.telephony.TelephonyManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MoatAnalyticsThreadBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class s {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static e f635;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static long f636;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f637;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static b f638;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String f639;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f640;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/s;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/s;-><clinit>()V");
            safedk_s_clinit_7b7629413aea74f5ea8c5a4c913e6da3();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/s;-><clinit>()V");
        }
    }

    s() {
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static /* synthetic */ String m544() {
        int i = f637 + 37;
        f640 = i % 128;
        if (i % 2 == 0) {
        }
        String str = f639;
        int i2 = f637 + 89;
        f640 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ String m548(String str) {
        int i = f637 + 85;
        f640 = i % 128;
        switch (i % 2 == 0 ? 'a' : '4') {
            case '4':
                f639 = str;
                return str;
            default:
                f639 = str;
                int i2 = 47 / 0;
                return str;
        }
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static double m547() {
        double dM543;
        int i = f640 + 71;
        f637 = i % 128;
        try {
            switch (i % 2 != 0 ? '+' : '4') {
                case '+':
                    dM543 = ((double) m543()) / ((double) ((AudioManager) c.m417().getSystemService(m553("ᶏ쥘ᷮ璞ܫ衡簩넑\ueb2c").intern())).getStreamMaxVolume(2));
                    break;
                default:
                    dM543 = ((double) m543()) / ((double) ((AudioManager) c.m417().getSystemService(m553("ᶏ쥘ᷮ璞ܫ衡簩넑\ueb2c").intern())).getStreamMaxVolume(3));
                    break;
            }
            int i2 = f637 + 45;
            f640 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 15 : '+') {
                case 15:
                    Object[] objArr = null;
                    int length = objArr.length;
                    return dM543;
                default:
                    return dM543;
            }
        } catch (Exception e2) {
            l.m495(e2);
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int m543() {
        int streamVolume;
        int i = f640 + 105;
        f637 = i % 128;
        try {
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    streamVolume = ((AudioManager) c.m417().getSystemService(m553("ᶏ쥘ᷮ璞ܫ衡簩넑\ueb2c").intern())).getStreamVolume(3);
                    break;
                default:
                    streamVolume = ((AudioManager) c.m417().getSystemService(m553("ᶏ쥘ᷮ璞ܫ衡簩넑\ueb2c").intern())).getStreamVolume(5);
                    break;
            }
            return streamVolume;
        } catch (Exception e2) {
            l.m495(e2);
            return 0;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static void m550(final Context context) {
        try {
            MoatAnalyticsThreadBridge.asyncTaskExecute(new Runnable() { // from class: com.moat.analytics.mobile.sup.s.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Class<?> cls = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                        Class<?> cls2 = Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient$Info");
                        Object objInvoke = cls.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
                        if (!((Boolean) cls2.getMethod("isLimitAdTrackingEnabled", new Class[0]).invoke(objInvoke, new Object[0])).booleanValue()) {
                            s.m548((String) cls2.getMethod("getId", new Class[0]).invoke(objInvoke, new Object[0]));
                            a.AnonymousClass5.m408(3, "Util", this, new StringBuilder("Retrieved Advertising ID = ").append(s.m544()).toString());
                        } else {
                            a.AnonymousClass5.m408(3, "Util", this, "User has limited ad tracking");
                        }
                    } catch (ClassNotFoundException e2) {
                        a.AnonymousClass5.m410("Util", this, "ClassNotFoundException while retrieving Advertising ID", e2);
                    } catch (NoSuchMethodException e3) {
                        a.AnonymousClass5.m410("Util", this, "NoSuchMethodException while retrieving Advertising ID", e3);
                    } catch (Exception e4) {
                        l.m495(e4);
                    }
                }
            });
            int i = f640 + 67;
            f637 = i % 128;
            switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                case 1:
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
            }
        } catch (Exception e2) {
            l.m495(e2);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static String m549() {
        int i = f637 + 71;
        f640 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : 'Q') {
            case 1:
                String str = f639;
                Object[] objArr = null;
                int length = objArr.length;
                return str;
            default:
                return f639;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static Context m545() {
        WeakReference<Context> weakReference = ((i) MoatAnalytics.getInstance()).f551;
        switch (weakReference != null ? (char) 0 : (char) 1) {
            case 0:
                int i = f637 + 25;
                f640 = i % 128;
                if (i % 2 == 0) {
                }
                Context context = weakReference.get();
                int i2 = f640 + 11;
                f637 = i2 % 128;
                switch (i2 % 2 != 0 ? '/' : '3') {
                    case '/':
                        int i3 = 33 / 0;
                        return context;
                    default:
                        return context;
                }
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static e m552() {
        byte b2 = 0;
        int i = f637 + 3;
        f640 = i % 128;
        if (i % 2 == 0) {
        }
        switch (f635 != null ? '2' : (char) 11) {
            default:
                int i2 = f637 + 97;
                f640 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                if (!f635.f649) {
                }
            case 11:
                f635 = new e(b2);
                break;
        }
        e eVar = f635;
        int i3 = f640 + 61;
        f637 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return eVar;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class e {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private String f648;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private boolean f649;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private String f650;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private String f651;

        /* synthetic */ e(byte b) {
            this();
        }

        private e() {
            this.f649 = false;
            this.f650 = "_unknown_";
            this.f648 = "_unknown_";
            this.f651 = "_unknown_";
            try {
                Context contextM545 = s.m545();
                if (contextM545 != null) {
                    this.f649 = true;
                    PackageManager packageManager = contextM545.getPackageManager();
                    this.f648 = contextM545.getPackageName();
                    this.f650 = packageManager.getApplicationLabel(contextM545.getApplicationInfo()).toString();
                    this.f651 = packageManager.getInstallerPackageName(this.f648);
                } else {
                    a.AnonymousClass5.m408(3, "Util", this, "Can't get app name, appContext is null.");
                }
            } catch (Exception e) {
                l.m495(e);
            }
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final String m557() {
            return this.f650;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final String m556() {
            return this.f648;
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final String m558() {
            return this.f651 != null ? this.f651 : "_unknown_";
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static b m551() {
        int i = f640 + 5;
        f637 = i % 128;
        if (i % 2 != 0) {
        }
        switch (f638 != null ? '4' : 'U') {
            default:
                int i2 = f640 + 47;
                f637 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                if (!f638.f647) {
                }
            case 'U':
                f638 = new b((byte) 0);
                break;
        }
        return f638;
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class b {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean f642;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        String f643;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        String f644;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        Integer f645;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        boolean f646;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        boolean f647;

        /* synthetic */ b(byte b) {
            this();
        }

        private b() {
            this.f644 = "_unknown_";
            this.f643 = "_unknown_";
            this.f645 = -1;
            this.f642 = false;
            this.f646 = false;
            this.f647 = false;
            try {
                Context contextM545 = s.m545();
                if (contextM545 != null) {
                    this.f647 = true;
                    TelephonyManager telephonyManager = (TelephonyManager) contextM545.getSystemService("phone");
                    this.f644 = telephonyManager.getSimOperatorName();
                    this.f643 = telephonyManager.getNetworkOperatorName();
                    this.f645 = Integer.valueOf(telephonyManager.getPhoneType());
                    this.f642 = s.m554();
                    this.f646 = s.m546(contextM545);
                }
            } catch (Exception e) {
                l.m495(e);
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static boolean m546(Context context) {
        boolean z = true;
        switch ((context.getApplicationInfo().flags & 2) != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i = f637 + 99;
                f640 = i % 128;
                switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        z = false;
                        break;
                }
                int i2 = f637 + 119;
                f640 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                return z;
            default:
                int i3 = f637 + 31;
                f640 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                return false;
        }
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m554() {
        int i;
        WeakReference<Context> weakReference = ((i) MoatAnalytics.getInstance()).f551;
        Context context = weakReference != null ? weakReference.get() : null;
        switch (context != null ? 'S' : '5') {
            case 'S':
                if (Build.VERSION.SDK_INT >= 17) {
                    i = Settings.Global.getInt(context.getContentResolver(), m553("㿀\uf48e㾡䥙륺⏝쉾\u1a9b쥩䂟쬩ౚ툴徠퇠").intern(), 0);
                } else {
                    i = Settings.Secure.getInt(context.getContentResolver(), m553("㿀\uf48e㾡䥙륺⏝쉾\u1a9b쥩䂟쬩ౚ툴徠퇠").intern(), 0);
                }
                break;
            default:
                i = 0;
                break;
        }
        if (i != 1) {
            int i2 = f637 + 29;
            f640 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return false;
        }
        int i3 = f640 + 51;
        f637 = i3 % 128;
        switch (i3 % 2 != 0 ? '>' : '+') {
            case '>':
                int i4 = 54 / 0;
                return true;
            default:
                return true;
        }
    }

    static void safedk_s_clinit_7b7629413aea74f5ea8c5a4c913e6da3() {
        Object[] objArr = null;
        f637 = 0;
        f640 = 1;
        f636 = -8855064924112372301L;
        f635 = null;
        f638 = null;
        int i = f637 + 69;
        f640 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:11:0x002f for B:14:0x0034 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m553(String str) {
        Object charArray;
        int i = 4;
        int i2 = f637 + 83;
        f640 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        switch (str != null ? (char) 1 : 'Y') {
            case 1:
                charArray = str.toCharArray();
                break;
            default:
                charArray = str;
                break;
        }
        char[] cArrM6 = com.a.c.e.m6(f636, (char[]) charArray);
        int i3 = f637 + 17;
        f640 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            super.hashCode();
        }
        while (true) {
            switch (i < cArrM6.length ? (char) 18 : '2') {
                case 18:
                    int i4 = f640 + 45;
                    f637 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    cArrM6[i] = (char) (((long) (cArrM6[i] ^ cArrM6[i % 4])) ^ (((long) (i - 4)) * f636));
                    i++;
                    break;
            }
            return new String(cArrM6, 4, cArrM6.length - 4);
        }
    }
}
