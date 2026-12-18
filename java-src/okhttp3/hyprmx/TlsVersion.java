package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes3.dex */
public final class TlsVersion {
    public static final TlsVersion SSL_3_0 = null;
    public static final TlsVersion TLS_1_0 = null;
    public static final TlsVersion TLS_1_1 = null;
    public static final TlsVersion TLS_1_2 = null;
    public static final TlsVersion TLS_1_3 = null;
    private static final /* synthetic */ TlsVersion[] b = null;
    final String a;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/TlsVersion;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/TlsVersion;-><clinit>()V");
        safedk_TlsVersion_clinit_4571880bc11f5d52a14ddb71d2da0122();
        startTimeStats.stopMeasure("Lokhttp3/hyprmx/TlsVersion;-><clinit>()V");
    }

    public static TlsVersion valueOf(String name) {
        return (TlsVersion) Enum.valueOf(TlsVersion.class, name);
    }

    public static TlsVersion[] values() {
        return (TlsVersion[]) b.clone();
    }

    static void safedk_TlsVersion_clinit_4571880bc11f5d52a14ddb71d2da0122() {
        TLS_1_3 = new TlsVersion("TLS_1_3", 0, "TLSv1.3");
        TLS_1_2 = new TlsVersion("TLS_1_2", 1, "TLSv1.2");
        TLS_1_1 = new TlsVersion("TLS_1_1", 2, "TLSv1.1");
        TLS_1_0 = new TlsVersion("TLS_1_0", 3, "TLSv1");
        SSL_3_0 = new TlsVersion("SSL_3_0", 4, "SSLv3");
        b = new TlsVersion[]{TLS_1_3, TLS_1_2, TLS_1_1, TLS_1_0, SSL_3_0};
    }

    private TlsVersion(String str, int i, String javaName) {
        super(str, i);
        this.a = javaName;
    }

    public static TlsVersion forJavaName(String javaName) {
        switch (javaName) {
            case "TLSv1.3":
                return TLS_1_3;
            case "TLSv1.2":
                return TLS_1_2;
            case "TLSv1.1":
                return TLS_1_1;
            case "TLSv1":
                return TLS_1_0;
            case "SSLv3":
                return SSL_3_0;
            default:
                throw new IllegalArgumentException("Unexpected TLS version: " + javaName);
        }
    }

    static List<TlsVersion> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(forJavaName(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final String javaName() {
        return this.a;
    }
}
