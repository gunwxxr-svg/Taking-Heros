package com.facebook.ads.internal.w.b;

import android.content.Context;
import android.content.pm.Signature;
import android.os.Build;
import android.support.annotation.Nullable;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes3.dex */
public class f {
    private static final String a = null;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] e = null;
        public final int d;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/f$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/f$a;-><clinit>()V");
            safedk_f$a_clinit_6c397d405137b855d2b029ab73cdfbd1();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/f$a;-><clinit>()V");
        }

        private a(String str, int i, int i2) {
            super(str, i);
            this.d = i2;
        }

        static void safedk_f$a_clinit_6c397d405137b855d2b029ab73cdfbd1() {
            a = new a("UNKNOWN", 0, 0);
            b = new a("UNROOTED", 1, 1);
            c = new a("ROOTED", 2, 2);
            e = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/f;-><clinit>()V");
            safedk_f_clinit_656952ce365d09b9df0bc12dbfa253ee();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/f;-><clinit>()V");
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    public static a a() {
        boolean z;
        try {
            if (!FacebookAudienceNetworkFilesBridge.fileExists(new File("/system/app/Superuser.apk"))) {
                String str = Build.TAGS;
                z = (str != null && str.contains("test-keys")) || a("su");
            }
            return z ? a.c : a.b;
        } catch (Throwable th) {
            return a.a;
        }
    }

    @Nullable
    public static String a(Context context) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Signature signature : context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures) {
                sb.append(i.a(MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1).digest(CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(signature.toByteArray())).getPublicKey().getEncoded())));
                sb.append(";");
            }
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }

    private static boolean a(String str) {
        File[] fileArrFileListFiles;
        for (String str2 : System.getenv("PATH").split(":")) {
            File file = new File(str2);
            if (FacebookAudienceNetworkFilesBridge.fileExists(file) && file.isDirectory() && (fileArrFileListFiles = FacebookAudienceNetworkFilesBridge.fileListFiles(file)) != null) {
                for (File file2 : fileArrFileListFiles) {
                    if (FacebookAudienceNetworkFilesBridge.fileGetName(file2).equals(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static void safedk_f_clinit_656952ce365d09b9df0bc12dbfa253ee() {
        a = f.class.getSimpleName();
    }
}
