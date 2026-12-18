package okhttp3.hyprmx;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.tls.CertificateChainCleaner;
import okio.hyprmx.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class CertificatePinner {
    public static final CertificatePinner DEFAULT = null;
    final Set<a> a;

    @Nullable
    final CertificateChainCleaner b;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/CertificatePinner;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/CertificatePinner;-><clinit>()V");
            safedk_CertificatePinner_clinit_1d1e7da71774f66305bd64feb36a6801();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/CertificatePinner;-><clinit>()V");
        }
    }

    public static String safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        String strBase64 = p0.base64();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
        return strBase64;
    }

    public static boolean safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(ByteString p0, Object p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static ByteString safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(byte[] p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
        ByteString byteStringOf = ByteString.of(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->of([B)Lokio/hyprmx/ByteString;");
        return byteStringOf;
    }

    public static ByteString safedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
        ByteString byteStringSha1 = p0.sha1();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->sha1()Lokio/hyprmx/ByteString;");
        return byteStringSha1;
    }

    public static ByteString safedk_ByteString_sha256_5aaa84cff4db10d1de0f62819c1de9b4(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->sha256()Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->sha256()Lokio/hyprmx/ByteString;");
        ByteString byteStringSha256 = p0.sha256();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->sha256()Lokio/hyprmx/ByteString;");
        return byteStringSha256;
    }

    static void safedk_CertificatePinner_clinit_1d1e7da71774f66305bd64feb36a6801() {
        DEFAULT = new Builder().build();
    }

    CertificatePinner(Set<a> pins, @Nullable CertificateChainCleaner certificateChainCleaner) {
        this.a = pins;
        this.b = certificateChainCleaner;
    }

    public final boolean equals(@Nullable Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof CertificatePinner) && Util.equal(this.b, ((CertificatePinner) other).b) && this.a.equals(((CertificatePinner) other).a);
    }

    public final int hashCode() {
        return ((this.b != null ? this.b.hashCode() : 0) * 31) + this.a.hashCode();
    }

    public final void check(String hostname, Certificate... peerCertificates) throws SSLPeerUnverifiedException {
        check(hostname, Arrays.asList(peerCertificates));
    }

    public static String pin(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(a((X509Certificate) certificate));
    }

    private static ByteString a(X509Certificate x509Certificate) {
        return safedk_ByteString_sha256_5aaa84cff4db10d1de0f62819c1de9b4(safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(x509Certificate.getPublicKey().getEncoded()));
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class a {
        final String a;
        final String b;
        final String c;
        final ByteString d;

        public static String safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(ByteString p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
            String strBase64 = p0.base64();
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->base64()Ljava/lang/String;");
            return strBase64;
        }

        public static ByteString safedk_ByteString_decodeBase64_85a5f7ce64b81c1be1de5449bb2cf621(String p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            ByteString byteStringDecodeBase64 = ByteString.decodeBase64(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
            return byteStringDecodeBase64;
        }

        public static boolean safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(ByteString p0, Object p1) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
            boolean zEquals = p0.equals(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->equals(Ljava/lang/Object;)Z");
            return zEquals;
        }

        public static int safedk_ByteString_hashCode_83bf4fdca709cdbc2c0046ef95fdf7f4(ByteString p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->hashCode()I");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->hashCode()I");
            int iHashCode = p0.hashCode();
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->hashCode()I");
            return iHashCode;
        }

        a(String str, String str2) {
            String strHost;
            this.a = str;
            if (str.startsWith("*.")) {
                strHost = HttpUrl.parse("http://" + str.substring(2)).host();
            } else {
                strHost = HttpUrl.parse("http://" + str).host();
            }
            this.b = strHost;
            if (str2.startsWith("sha1/")) {
                this.c = "sha1/";
                this.d = safedk_ByteString_decodeBase64_85a5f7ce64b81c1be1de5449bb2cf621(str2.substring(5));
            } else if (str2.startsWith("sha256/")) {
                this.c = "sha256/";
                this.d = safedk_ByteString_decodeBase64_85a5f7ce64b81c1be1de5449bb2cf621(str2.substring(7));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + str2);
            }
            if (this.d == null) {
                throw new IllegalArgumentException("pins must be base64: " + str2);
            }
        }

        public final boolean equals(Object other) {
            return (other instanceof a) && this.a.equals(((a) other).a) && this.c.equals(((a) other).c) && safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(this.d, ((a) other).d);
        }

        public final int hashCode() {
            return ((((this.a.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.c.hashCode()) * 31) + safedk_ByteString_hashCode_83bf4fdca709cdbc2c0046ef95fdf7f4(this.d);
        }

        public final String toString() {
            return this.c + safedk_ByteString_base64_cb13f04d44e44b51e8a4214756721d9e(this.d);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {
        private final List<a> a = new ArrayList();

        public final Builder add(String pattern, String... pins) {
            if (pattern == null) {
                throw new NullPointerException("pattern == null");
            }
            for (String str : pins) {
                this.a.add(new a(pattern, str));
            }
            return this;
        }

        public final CertificatePinner build() {
            return new CertificatePinner(new LinkedHashSet(this.a), null);
        }
    }

    public final void check(String hostname, List<Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        boolean zEquals;
        List arrayList;
        List listEmptyList = Collections.emptyList();
        for (a aVar : this.a) {
            if (aVar.a.startsWith("*.")) {
                int iIndexOf = hostname.indexOf(46);
                zEquals = (hostname.length() - iIndexOf) + (-1) == aVar.b.length() && hostname.regionMatches(false, iIndexOf + 1, aVar.b, 0, aVar.b.length());
            } else {
                zEquals = hostname.equals(aVar.b);
            }
            if (zEquals) {
                arrayList = listEmptyList.isEmpty() ? new ArrayList() : listEmptyList;
                arrayList.add(aVar);
            } else {
                arrayList = listEmptyList;
            }
            listEmptyList = arrayList;
        }
        if (!listEmptyList.isEmpty()) {
            if (this.b != null) {
                peerCertificates = this.b.clean(peerCertificates, hostname);
            }
            int size = peerCertificates.size();
            for (int i = 0; i < size; i++) {
                X509Certificate x509Certificate = (X509Certificate) peerCertificates.get(i);
                int size2 = listEmptyList.size();
                int i2 = 0;
                ByteString byteStringA = null;
                ByteString byteStringSafedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743 = null;
                while (i2 < size2) {
                    a aVar2 = (a) listEmptyList.get(i2);
                    if (aVar2.c.equals("sha256/")) {
                        if (byteStringA == null) {
                            byteStringA = a(x509Certificate);
                        }
                        if (safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(aVar2.d, byteStringA)) {
                            return;
                        }
                    } else if (aVar2.c.equals("sha1/")) {
                        if (byteStringSafedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743 == null) {
                            byteStringSafedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743 = safedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743(safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(x509Certificate.getPublicKey().getEncoded()));
                        }
                        if (safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(aVar2.d, byteStringSafedk_ByteString_sha1_872c60ca27344a50ee992c2b6dc90743)) {
                            return;
                        }
                    } else {
                        throw new AssertionError("unsupported hashAlgorithm: " + aVar2.c);
                    }
                    i2++;
                    byteStringA = byteStringA;
                }
            }
            StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
            int size3 = peerCertificates.size();
            for (int i3 = 0; i3 < size3; i3++) {
                X509Certificate x509Certificate2 = (X509Certificate) peerCertificates.get(i3);
                sb.append("\n    ").append(pin(x509Certificate2)).append(": ").append(x509Certificate2.getSubjectDN().getName());
            }
            sb.append("\n  Pinned certificates for ").append(hostname).append(":");
            int size4 = listEmptyList.size();
            for (int i4 = 0; i4 < size4; i4++) {
                sb.append("\n    ").append((a) listEmptyList.get(i4));
            }
            throw new SSLPeerUnverifiedException(sb.toString());
        }
    }
}
