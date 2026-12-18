package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public final class CipherSuite {
    public static final CipherSuite TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_CBC_SHA256 = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_DSS_WITH_DES_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_CBC_SHA256 = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA = null;
    public static final CipherSuite TLS_DHE_RSA_WITH_DES_CBC_SHA = null;
    public static final CipherSuite TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA = null;
    public static final CipherSuite TLS_DH_anon_EXPORT_WITH_RC4_40_MD5 = null;
    public static final CipherSuite TLS_DH_anon_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_DH_anon_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_CBC_SHA256 = null;
    public static final CipherSuite TLS_DH_anon_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_DH_anon_WITH_DES_CBC_SHA = null;
    public static final CipherSuite TLS_DH_anon_WITH_RC4_128_MD5 = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384 = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256 = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_NULL_SHA = null;
    public static final CipherSuite TLS_ECDHE_ECDSA_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384 = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_NULL_SHA = null;
    public static final CipherSuite TLS_ECDHE_RSA_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384 = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_NULL_SHA = null;
    public static final CipherSuite TLS_ECDH_ECDSA_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384 = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_NULL_SHA = null;
    public static final CipherSuite TLS_ECDH_RSA_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_anon_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_anon_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_ECDH_anon_WITH_NULL_SHA = null;
    public static final CipherSuite TLS_ECDH_anon_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_EMPTY_RENEGOTIATION_INFO_SCSV = null;
    public static final CipherSuite TLS_FALLBACK_SCSV = null;
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5 = null;
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA = null;
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_MD5 = null;
    public static final CipherSuite TLS_KRB5_EXPORT_WITH_RC4_40_SHA = null;
    public static final CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_MD5 = null;
    public static final CipherSuite TLS_KRB5_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_KRB5_WITH_DES_CBC_MD5 = null;
    public static final CipherSuite TLS_KRB5_WITH_DES_CBC_SHA = null;
    public static final CipherSuite TLS_KRB5_WITH_RC4_128_MD5 = null;
    public static final CipherSuite TLS_KRB5_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_PSK_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_PSK_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_PSK_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_PSK_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_RSA_EXPORT_WITH_DES40_CBC_SHA = null;
    public static final CipherSuite TLS_RSA_EXPORT_WITH_RC4_40_MD5 = null;
    public static final CipherSuite TLS_RSA_WITH_3DES_EDE_CBC_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_AES_128_CBC_SHA256 = null;
    public static final CipherSuite TLS_RSA_WITH_AES_128_GCM_SHA256 = null;
    public static final CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_AES_256_CBC_SHA256 = null;
    public static final CipherSuite TLS_RSA_WITH_AES_256_GCM_SHA384 = null;
    public static final CipherSuite TLS_RSA_WITH_CAMELLIA_128_CBC_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_CAMELLIA_256_CBC_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_DES_CBC_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_NULL_MD5 = null;
    public static final CipherSuite TLS_RSA_WITH_NULL_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_NULL_SHA256 = null;
    public static final CipherSuite TLS_RSA_WITH_RC4_128_MD5 = null;
    public static final CipherSuite TLS_RSA_WITH_RC4_128_SHA = null;
    public static final CipherSuite TLS_RSA_WITH_SEED_CBC_SHA = null;
    static final Comparator<String> a = null;
    private static final Map<String, CipherSuite> c = null;
    final String b;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/CipherSuite;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/CipherSuite;-><clinit>()V");
            safedk_CipherSuite_clinit_7eacab4a0dfdae955a8ae9b15d3748d5();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/CipherSuite;-><clinit>()V");
        }
    }

    static void safedk_CipherSuite_clinit_7eacab4a0dfdae955a8ae9b15d3748d5() {
        a = new Comparator<String>() { // from class: okhttp3.hyprmx.CipherSuite.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(String str, String str2) {
                String str3 = str;
                String str4 = str2;
                int iMin = Math.min(str3.length(), str4.length());
                for (int i = 4; i < iMin; i++) {
                    char cCharAt = str3.charAt(i);
                    char cCharAt2 = str4.charAt(i);
                    if (cCharAt != cCharAt2) {
                        return cCharAt < cCharAt2 ? -1 : 1;
                    }
                }
                int length = str3.length();
                int length2 = str4.length();
                if (length != length2) {
                    return length >= length2 ? 1 : -1;
                }
                return 0;
            }
        };
        c = new TreeMap(a);
        TLS_RSA_WITH_NULL_MD5 = forJavaName("SSL_RSA_WITH_NULL_MD5");
        TLS_RSA_WITH_NULL_SHA = forJavaName("SSL_RSA_WITH_NULL_SHA");
        TLS_RSA_EXPORT_WITH_RC4_40_MD5 = forJavaName("SSL_RSA_EXPORT_WITH_RC4_40_MD5");
        TLS_RSA_WITH_RC4_128_MD5 = forJavaName("SSL_RSA_WITH_RC4_128_MD5");
        TLS_RSA_WITH_RC4_128_SHA = forJavaName("SSL_RSA_WITH_RC4_128_SHA");
        TLS_RSA_EXPORT_WITH_DES40_CBC_SHA = forJavaName("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA");
        TLS_RSA_WITH_DES_CBC_SHA = forJavaName("SSL_RSA_WITH_DES_CBC_SHA");
        TLS_RSA_WITH_3DES_EDE_CBC_SHA = forJavaName("SSL_RSA_WITH_3DES_EDE_CBC_SHA");
        TLS_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA = forJavaName("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA");
        TLS_DHE_DSS_WITH_DES_CBC_SHA = forJavaName("SSL_DHE_DSS_WITH_DES_CBC_SHA");
        TLS_DHE_DSS_WITH_3DES_EDE_CBC_SHA = forJavaName("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA");
        TLS_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA = forJavaName("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA");
        TLS_DHE_RSA_WITH_DES_CBC_SHA = forJavaName("SSL_DHE_RSA_WITH_DES_CBC_SHA");
        TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = forJavaName("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA");
        TLS_DH_anon_EXPORT_WITH_RC4_40_MD5 = forJavaName("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5");
        TLS_DH_anon_WITH_RC4_128_MD5 = forJavaName("SSL_DH_anon_WITH_RC4_128_MD5");
        TLS_DH_anon_EXPORT_WITH_DES40_CBC_SHA = forJavaName("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA");
        TLS_DH_anon_WITH_DES_CBC_SHA = forJavaName("SSL_DH_anon_WITH_DES_CBC_SHA");
        TLS_DH_anon_WITH_3DES_EDE_CBC_SHA = forJavaName("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA");
        TLS_KRB5_WITH_DES_CBC_SHA = forJavaName("TLS_KRB5_WITH_DES_CBC_SHA");
        TLS_KRB5_WITH_3DES_EDE_CBC_SHA = forJavaName("TLS_KRB5_WITH_3DES_EDE_CBC_SHA");
        TLS_KRB5_WITH_RC4_128_SHA = forJavaName("TLS_KRB5_WITH_RC4_128_SHA");
        TLS_KRB5_WITH_DES_CBC_MD5 = forJavaName("TLS_KRB5_WITH_DES_CBC_MD5");
        TLS_KRB5_WITH_3DES_EDE_CBC_MD5 = forJavaName("TLS_KRB5_WITH_3DES_EDE_CBC_MD5");
        TLS_KRB5_WITH_RC4_128_MD5 = forJavaName("TLS_KRB5_WITH_RC4_128_MD5");
        TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA = forJavaName("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA");
        TLS_KRB5_EXPORT_WITH_RC4_40_SHA = forJavaName("TLS_KRB5_EXPORT_WITH_RC4_40_SHA");
        TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5 = forJavaName("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5");
        TLS_KRB5_EXPORT_WITH_RC4_40_MD5 = forJavaName("TLS_KRB5_EXPORT_WITH_RC4_40_MD5");
        TLS_RSA_WITH_AES_128_CBC_SHA = forJavaName("TLS_RSA_WITH_AES_128_CBC_SHA");
        TLS_DHE_DSS_WITH_AES_128_CBC_SHA = forJavaName("TLS_DHE_DSS_WITH_AES_128_CBC_SHA");
        TLS_DHE_RSA_WITH_AES_128_CBC_SHA = forJavaName("TLS_DHE_RSA_WITH_AES_128_CBC_SHA");
        TLS_DH_anon_WITH_AES_128_CBC_SHA = forJavaName("TLS_DH_anon_WITH_AES_128_CBC_SHA");
        TLS_RSA_WITH_AES_256_CBC_SHA = forJavaName("TLS_RSA_WITH_AES_256_CBC_SHA");
        TLS_DHE_DSS_WITH_AES_256_CBC_SHA = forJavaName("TLS_DHE_DSS_WITH_AES_256_CBC_SHA");
        TLS_DHE_RSA_WITH_AES_256_CBC_SHA = forJavaName("TLS_DHE_RSA_WITH_AES_256_CBC_SHA");
        TLS_DH_anon_WITH_AES_256_CBC_SHA = forJavaName("TLS_DH_anon_WITH_AES_256_CBC_SHA");
        TLS_RSA_WITH_NULL_SHA256 = forJavaName("TLS_RSA_WITH_NULL_SHA256");
        TLS_RSA_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_RSA_WITH_AES_128_CBC_SHA256");
        TLS_RSA_WITH_AES_256_CBC_SHA256 = forJavaName("TLS_RSA_WITH_AES_256_CBC_SHA256");
        TLS_DHE_DSS_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256");
        TLS_RSA_WITH_CAMELLIA_128_CBC_SHA = forJavaName("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA");
        TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA = forJavaName("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA");
        TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA = forJavaName("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA");
        TLS_DHE_RSA_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256");
        TLS_DHE_DSS_WITH_AES_256_CBC_SHA256 = forJavaName("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256");
        TLS_DHE_RSA_WITH_AES_256_CBC_SHA256 = forJavaName("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256");
        TLS_DH_anon_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_DH_anon_WITH_AES_128_CBC_SHA256");
        TLS_DH_anon_WITH_AES_256_CBC_SHA256 = forJavaName("TLS_DH_anon_WITH_AES_256_CBC_SHA256");
        TLS_RSA_WITH_CAMELLIA_256_CBC_SHA = forJavaName("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA");
        TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA = forJavaName("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA");
        TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA = forJavaName("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA");
        TLS_PSK_WITH_RC4_128_SHA = forJavaName("TLS_PSK_WITH_RC4_128_SHA");
        TLS_PSK_WITH_3DES_EDE_CBC_SHA = forJavaName("TLS_PSK_WITH_3DES_EDE_CBC_SHA");
        TLS_PSK_WITH_AES_128_CBC_SHA = forJavaName("TLS_PSK_WITH_AES_128_CBC_SHA");
        TLS_PSK_WITH_AES_256_CBC_SHA = forJavaName("TLS_PSK_WITH_AES_256_CBC_SHA");
        TLS_RSA_WITH_SEED_CBC_SHA = forJavaName("TLS_RSA_WITH_SEED_CBC_SHA");
        TLS_RSA_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_RSA_WITH_AES_128_GCM_SHA256");
        TLS_RSA_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_RSA_WITH_AES_256_GCM_SHA384");
        TLS_DHE_RSA_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256");
        TLS_DHE_RSA_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384");
        TLS_DHE_DSS_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256");
        TLS_DHE_DSS_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384");
        TLS_DH_anon_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_DH_anon_WITH_AES_128_GCM_SHA256");
        TLS_DH_anon_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_DH_anon_WITH_AES_256_GCM_SHA384");
        TLS_EMPTY_RENEGOTIATION_INFO_SCSV = forJavaName("TLS_EMPTY_RENEGOTIATION_INFO_SCSV");
        TLS_FALLBACK_SCSV = forJavaName("TLS_FALLBACK_SCSV");
        TLS_ECDH_ECDSA_WITH_NULL_SHA = forJavaName("TLS_ECDH_ECDSA_WITH_NULL_SHA");
        TLS_ECDH_ECDSA_WITH_RC4_128_SHA = forJavaName("TLS_ECDH_ECDSA_WITH_RC4_128_SHA");
        TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA = forJavaName("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA");
        TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA = forJavaName("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA");
        TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA = forJavaName("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA");
        TLS_ECDHE_ECDSA_WITH_NULL_SHA = forJavaName("TLS_ECDHE_ECDSA_WITH_NULL_SHA");
        TLS_ECDHE_ECDSA_WITH_RC4_128_SHA = forJavaName("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA");
        TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA = forJavaName("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA");
        TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA = forJavaName("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA");
        TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA = forJavaName("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA");
        TLS_ECDH_RSA_WITH_NULL_SHA = forJavaName("TLS_ECDH_RSA_WITH_NULL_SHA");
        TLS_ECDH_RSA_WITH_RC4_128_SHA = forJavaName("TLS_ECDH_RSA_WITH_RC4_128_SHA");
        TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA = forJavaName("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA");
        TLS_ECDH_RSA_WITH_AES_128_CBC_SHA = forJavaName("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA");
        TLS_ECDH_RSA_WITH_AES_256_CBC_SHA = forJavaName("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA");
        TLS_ECDHE_RSA_WITH_NULL_SHA = forJavaName("TLS_ECDHE_RSA_WITH_NULL_SHA");
        TLS_ECDHE_RSA_WITH_RC4_128_SHA = forJavaName("TLS_ECDHE_RSA_WITH_RC4_128_SHA");
        TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA = forJavaName("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA");
        TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA = forJavaName("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA");
        TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA = forJavaName("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA");
        TLS_ECDH_anon_WITH_NULL_SHA = forJavaName("TLS_ECDH_anon_WITH_NULL_SHA");
        TLS_ECDH_anon_WITH_RC4_128_SHA = forJavaName("TLS_ECDH_anon_WITH_RC4_128_SHA");
        TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA = forJavaName("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA");
        TLS_ECDH_anon_WITH_AES_128_CBC_SHA = forJavaName("TLS_ECDH_anon_WITH_AES_128_CBC_SHA");
        TLS_ECDH_anon_WITH_AES_256_CBC_SHA = forJavaName("TLS_ECDH_anon_WITH_AES_256_CBC_SHA");
        TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256");
        TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384 = forJavaName("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384");
        TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256");
        TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384 = forJavaName("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384");
        TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256");
        TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384 = forJavaName("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384");
        TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256 = forJavaName("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256");
        TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384 = forJavaName("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384");
        TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256");
        TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384");
        TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256");
        TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384");
        TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384");
        TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256 = forJavaName("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256");
        TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384 = forJavaName("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384");
        TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA = forJavaName("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA");
        TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA = forJavaName("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA");
        TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 = forJavaName("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256");
        TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256 = forJavaName("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256");
    }

    public static synchronized CipherSuite forJavaName(String javaName) {
        CipherSuite cipherSuite;
        cipherSuite = c.get(javaName);
        if (cipherSuite == null) {
            cipherSuite = new CipherSuite(javaName);
            c.put(javaName, cipherSuite);
        }
        return cipherSuite;
    }

    static List<CipherSuite> a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(forJavaName(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private CipherSuite(String javaName) {
        if (javaName == null) {
            throw new NullPointerException();
        }
        this.b = javaName;
    }

    public final String javaName() {
        return this.b;
    }

    public final String toString() {
        return this.b;
    }
}
