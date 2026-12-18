package okhttp3.hyprmx.internal.tls;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class OkHostnameVerifier implements HostnameVerifier {
    public static final OkHostnameVerifier INSTANCE = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/tls/OkHostnameVerifier;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/tls/OkHostnameVerifier;-><clinit>()V");
            safedk_OkHostnameVerifier_clinit_96c8cb63640f792614ebcf6610ba5dd9();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/tls/OkHostnameVerifier;-><clinit>()V");
        }
    }

    static void safedk_OkHostnameVerifier_clinit_96c8cb63640f792614ebcf6610ba5dd9() {
        INSTANCE = new OkHostnameVerifier();
    }

    private OkHostnameVerifier() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String host, SSLSession session) {
        try {
            return verify(host, (X509Certificate) session.getPeerCertificates()[0]);
        } catch (SSLException e) {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x0135  */
    /* JADX WARN: Code duplicated, block: B:57:0x013f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:2: B:24:0x007a->B:78:?, LOOP_END, SYNTHETIC] */
    public final boolean verify(String host, X509Certificate certificate) {
        String strB;
        if (Util.verifyAsIpAddress(host)) {
            List<String> listA = a(certificate, 7);
            int size = listA.size();
            for (int i = 0; i < size; i++) {
                if (host.equalsIgnoreCase(listA.get(i))) {
                    return true;
                }
            }
            return false;
        }
        String lowerCase = host.toLowerCase(Locale.US);
        List<String> listA2 = a(certificate, 2);
        int size2 = listA2.size();
        int i2 = 0;
        boolean z = false;
        while (i2 < size2) {
            if (verifyHostname(lowerCase, listA2.get(i2))) {
                return true;
            }
            i2++;
            z = true;
        }
        if (!z) {
            a aVar = new a(certificate.getSubjectX500Principal());
            aVar.c = 0;
            aVar.d = 0;
            aVar.e = 0;
            aVar.f = 0;
            aVar.g = aVar.a.toCharArray();
            String strA = aVar.a();
            if (strA != null) {
                while (true) {
                    strB = "";
                    if (aVar.c != aVar.b) {
                        switch (aVar.g[aVar.c]) {
                            case '\"':
                                aVar.c++;
                                aVar.d = aVar.c;
                                aVar.e = aVar.d;
                                while (true) {
                                    if (aVar.c == aVar.b) {
                                        throw new IllegalStateException("Unexpected end of DN: " + aVar.a);
                                    }
                                    if (aVar.g[aVar.c] == '\"') {
                                        aVar.c++;
                                        while (aVar.c < aVar.b && aVar.g[aVar.c] == ' ') {
                                            aVar.c++;
                                        }
                                        strB = new String(aVar.g, aVar.d, aVar.e - aVar.d);
                                    } else {
                                        if (aVar.g[aVar.c] == '\\') {
                                            aVar.g[aVar.e] = aVar.d();
                                        } else {
                                            aVar.g[aVar.e] = aVar.g[aVar.c];
                                        }
                                        aVar.c++;
                                        aVar.e++;
                                    }
                                }
                                if ("cn".equalsIgnoreCase(strA)) {
                                    if (aVar.c >= aVar.b) {
                                        strB = null;
                                    } else {
                                        if (aVar.g[aVar.c] == ',' && aVar.g[aVar.c] != ';' && aVar.g[aVar.c] != '+') {
                                            throw new IllegalStateException("Malformed DN: " + aVar.a);
                                        }
                                        aVar.c++;
                                        strA = aVar.a();
                                        if (strA == null) {
                                            throw new IllegalStateException("Malformed DN: " + aVar.a);
                                        }
                                    }
                                }
                                break;
                            case '#':
                                strB = aVar.b();
                                if ("cn".equalsIgnoreCase(strA)) {
                                    if (aVar.c >= aVar.b) {
                                        strB = null;
                                    } else {
                                        if (aVar.g[aVar.c] == ',') {
                                        }
                                        aVar.c++;
                                        strA = aVar.a();
                                        if (strA == null) {
                                            throw new IllegalStateException("Malformed DN: " + aVar.a);
                                        }
                                    }
                                    break;
                                }
                                break;
                            case '+':
                            case ',':
                            case ';':
                                if ("cn".equalsIgnoreCase(strA)) {
                                    if (aVar.c >= aVar.b) {
                                        strB = null;
                                    } else {
                                        if (aVar.g[aVar.c] == ',') {
                                        }
                                        aVar.c++;
                                        strA = aVar.a();
                                        if (strA == null) {
                                            throw new IllegalStateException("Malformed DN: " + aVar.a);
                                        }
                                    }
                                    break;
                                }
                                break;
                            default:
                                strB = aVar.c();
                                if ("cn".equalsIgnoreCase(strA)) {
                                    if (aVar.c >= aVar.b) {
                                        strB = null;
                                    } else {
                                        if (aVar.g[aVar.c] == ',') {
                                        }
                                        aVar.c++;
                                        strA = aVar.a();
                                        if (strA == null) {
                                            throw new IllegalStateException("Malformed DN: " + aVar.a);
                                        }
                                    }
                                    break;
                                }
                                break;
                        }
                    } else {
                        strB = null;
                    }
                }
            } else {
                strB = null;
            }
            if (strB != null) {
                return verifyHostname(lowerCase, strB);
            }
        }
        return false;
    }

    public static List<String> allSubjectAltNames(X509Certificate certificate) {
        List<String> listA = a(certificate, 7);
        List<String> listA2 = a(certificate, 2);
        ArrayList arrayList = new ArrayList(listA.size() + listA2.size());
        arrayList.addAll(listA);
        arrayList.addAll(listA2);
        return arrayList;
    }

    private static List<String> a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException e) {
            return Collections.emptyList();
        }
    }

    public final boolean verifyHostname(String hostname, String pattern) {
        if (hostname == null || hostname.length() == 0 || hostname.startsWith(".") || hostname.endsWith("..") || pattern == null || pattern.length() == 0 || pattern.startsWith(".") || pattern.endsWith("..")) {
            return false;
        }
        if (!hostname.endsWith(".")) {
            hostname = hostname + '.';
        }
        if (!pattern.endsWith(".")) {
            pattern = pattern + '.';
        }
        String pattern2 = pattern.toLowerCase(Locale.US);
        if (!pattern2.contains(InterstitialTransitionScene.SCENE_WILDCARD)) {
            return hostname.equals(pattern2);
        }
        if (!pattern2.startsWith("*.") || pattern2.indexOf(42, 1) != -1 || hostname.length() < pattern2.length() || "*.".equals(pattern2)) {
            return false;
        }
        String strSubstring = pattern2.substring(1);
        if (!hostname.endsWith(strSubstring)) {
            return false;
        }
        int length = hostname.length() - strSubstring.length();
        return length <= 0 || hostname.lastIndexOf(46, length + (-1)) == -1;
    }
}
