package okhttp3;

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
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.internal.Util;
import okhttp3.internal.tls.CertificateChainCleaner;
import okio.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public final class CertificatePinner {
    public static final CertificatePinner DEFAULT = null;
    private final CertificateChainCleaner certificateChainCleaner;
    private final Set<Pin> pins;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/CertificatePinner;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/CertificatePinner;-><clinit>()V");
            safedk_CertificatePinner_clinit_9497dedfd3e7a9311aba2fb796a030b7();
            startTimeStats.stopMeasure("Lokhttp3/CertificatePinner;-><clinit>()V");
        }
    }

    public static String safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->base64()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->base64()Ljava/lang/String;");
        String strBase64 = p0.base64();
        startTimeStats.stopMeasure("Lokio/ByteString;->base64()Ljava/lang/String;");
        return strBase64;
    }

    public static boolean safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(ByteString p0, Object p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static ByteString safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(byte[] p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->of([B)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->of([B)Lokio/ByteString;");
        ByteString byteStringOf = ByteString.of(p0);
        startTimeStats.stopMeasure("Lokio/ByteString;->of([B)Lokio/ByteString;");
        return byteStringOf;
    }

    public static ByteString safedk_ByteString_sha1_0a1114974da5224a13afd4cc4129e2da(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->sha1()Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->sha1()Lokio/ByteString;");
        ByteString byteStringSha1 = p0.sha1();
        startTimeStats.stopMeasure("Lokio/ByteString;->sha1()Lokio/ByteString;");
        return byteStringSha1;
    }

    public static ByteString safedk_ByteString_sha256_cf9bea528b76a411a067d7b0eda9f55b(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->sha256()Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->sha256()Lokio/ByteString;");
        ByteString byteStringSha256 = p0.sha256();
        startTimeStats.stopMeasure("Lokio/ByteString;->sha256()Lokio/ByteString;");
        return byteStringSha256;
    }

    static void safedk_CertificatePinner_clinit_9497dedfd3e7a9311aba2fb796a030b7() {
        DEFAULT = new Builder().build();
    }

    CertificatePinner(Set<Pin> pins, CertificateChainCleaner certificateChainCleaner) {
        this.pins = pins;
        this.certificateChainCleaner = certificateChainCleaner;
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        return (other instanceof CertificatePinner) && Util.equal(this.certificateChainCleaner, ((CertificatePinner) other).certificateChainCleaner) && this.pins.equals(((CertificatePinner) other).pins);
    }

    public int hashCode() {
        int result = this.certificateChainCleaner != null ? this.certificateChainCleaner.hashCode() : 0;
        return (result * 31) + this.pins.hashCode();
    }

    public void check(String hostname, List<Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        List<Pin> pins = findMatchingPins(hostname);
        if (!pins.isEmpty()) {
            if (this.certificateChainCleaner != null) {
                peerCertificates = this.certificateChainCleaner.clean(peerCertificates, hostname);
            }
            int certsSize = peerCertificates.size();
            for (int c = 0; c < certsSize; c++) {
                X509Certificate x509Certificate = (X509Certificate) peerCertificates.get(c);
                ByteString sha1 = null;
                ByteString sha256 = null;
                int pinsSize = pins.size();
                for (int p = 0; p < pinsSize; p++) {
                    Pin pin = pins.get(p);
                    if (pin.hashAlgorithm.equals("sha256/")) {
                        if (sha256 == null) {
                            sha256 = sha256(x509Certificate);
                        }
                        if (safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(pin.hash, sha256)) {
                            return;
                        }
                    } else if (pin.hashAlgorithm.equals("sha1/")) {
                        if (sha1 == null) {
                            sha1 = sha1(x509Certificate);
                        }
                        if (safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(pin.hash, sha1)) {
                            return;
                        }
                    } else {
                        throw new AssertionError();
                    }
                }
            }
            StringBuilder message = new StringBuilder().append("Certificate pinning failure!").append("\n  Peer certificate chain:");
            int certsSize2 = peerCertificates.size();
            for (int c2 = 0; c2 < certsSize2; c2++) {
                X509Certificate x509Certificate2 = (X509Certificate) peerCertificates.get(c2);
                message.append("\n    ").append(pin(x509Certificate2)).append(": ").append(x509Certificate2.getSubjectDN().getName());
            }
            message.append("\n  Pinned certificates for ").append(hostname).append(":");
            int pinsSize2 = pins.size();
            for (int p2 = 0; p2 < pinsSize2; p2++) {
                message.append("\n    ").append(pins.get(p2));
            }
            throw new SSLPeerUnverifiedException(message.toString());
        }
    }

    public void check(String hostname, Certificate... peerCertificates) throws SSLPeerUnverifiedException {
        check(hostname, Arrays.asList(peerCertificates));
    }

    List<Pin> findMatchingPins(String hostname) {
        List<Pin> result = Collections.emptyList();
        for (Pin pin : this.pins) {
            if (pin.matches(hostname)) {
                if (result.isEmpty()) {
                    result = new ArrayList<>();
                }
                result.add(pin);
            }
        }
        return result;
    }

    CertificatePinner withCertificateChainCleaner(CertificateChainCleaner certificateChainCleaner) {
        return Util.equal(this.certificateChainCleaner, certificateChainCleaner) ? this : new CertificatePinner(this.pins, certificateChainCleaner);
    }

    public static String pin(Certificate certificate) {
        if (!(certificate instanceof X509Certificate)) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(sha256((X509Certificate) certificate));
    }

    static ByteString sha1(X509Certificate x509Certificate) {
        return safedk_ByteString_sha1_0a1114974da5224a13afd4cc4129e2da(safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(x509Certificate.getPublicKey().getEncoded()));
    }

    static ByteString sha256(X509Certificate x509Certificate) {
        return safedk_ByteString_sha256_cf9bea528b76a411a067d7b0eda9f55b(safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(x509Certificate.getPublicKey().getEncoded()));
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Pin {
        private static final String WILDCARD = "*.";
        final String canonicalHostname;
        final ByteString hash;
        final String hashAlgorithm;
        final String pattern;

        public static String safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(ByteString p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->base64()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->base64()Ljava/lang/String;");
            String strBase64 = p0.base64();
            startTimeStats.stopMeasure("Lokio/ByteString;->base64()Ljava/lang/String;");
            return strBase64;
        }

        public static ByteString safedk_ByteString_decodeBase64_ca0d39868dcf59741149a7c36bb03ea8(String p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/ByteString;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/ByteString;");
            ByteString byteStringDecodeBase64 = ByteString.decodeBase64(p0);
            startTimeStats.stopMeasure("Lokio/ByteString;->decodeBase64(Ljava/lang/String;)Lokio/ByteString;");
            return byteStringDecodeBase64;
        }

        public static boolean safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(ByteString p0, Object p1) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
            if (!DexBridge.isSDKEnabled("okio")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
            boolean zEquals = p0.equals(p1);
            startTimeStats.stopMeasure("Lokio/ByteString;->equals(Ljava/lang/Object;)Z");
            return zEquals;
        }

        public static int safedk_ByteString_hashCode_baf36826faa6be55e01132127a43359b(ByteString p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->hashCode()I");
            if (!DexBridge.isSDKEnabled("okio")) {
                return 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->hashCode()I");
            int iHashCode = p0.hashCode();
            startTimeStats.stopMeasure("Lokio/ByteString;->hashCode()I");
            return iHashCode;
        }

        Pin(String pattern, String pin) {
            String strHost;
            this.pattern = pattern;
            if (pattern.startsWith(WILDCARD)) {
                strHost = HttpUrl.parse("http://" + pattern.substring(WILDCARD.length())).host();
            } else {
                strHost = HttpUrl.parse("http://" + pattern).host();
            }
            this.canonicalHostname = strHost;
            if (pin.startsWith("sha1/")) {
                this.hashAlgorithm = "sha1/";
                this.hash = safedk_ByteString_decodeBase64_ca0d39868dcf59741149a7c36bb03ea8(pin.substring("sha1/".length()));
            } else if (pin.startsWith("sha256/")) {
                this.hashAlgorithm = "sha256/";
                this.hash = safedk_ByteString_decodeBase64_ca0d39868dcf59741149a7c36bb03ea8(pin.substring("sha256/".length()));
            } else {
                throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + pin);
            }
            if (this.hash == null) {
                throw new IllegalArgumentException("pins must be base64: " + pin);
            }
        }

        boolean matches(String hostname) {
            if (!this.pattern.startsWith(WILDCARD)) {
                return hostname.equals(this.canonicalHostname);
            }
            int firstDot = hostname.indexOf(46);
            return hostname.regionMatches(false, firstDot + 1, this.canonicalHostname, 0, this.canonicalHostname.length());
        }

        public boolean equals(Object other) {
            return (other instanceof Pin) && this.pattern.equals(((Pin) other).pattern) && this.hashAlgorithm.equals(((Pin) other).hashAlgorithm) && safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(this.hash, ((Pin) other).hash);
        }

        public int hashCode() {
            int result = this.pattern.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
            return (((result * 31) + this.hashAlgorithm.hashCode()) * 31) + safedk_ByteString_hashCode_baf36826faa6be55e01132127a43359b(this.hash);
        }

        public String toString() {
            return this.hashAlgorithm + safedk_ByteString_base64_c03c22040f3ea221383019de4f9ab20a(this.hash);
        }
    }

    public static final class Builder {
        private final List<Pin> pins = new ArrayList();

        public Builder add(String pattern, String... pins) {
            if (pattern == null) {
                throw new NullPointerException("pattern == null");
            }
            for (String pin : pins) {
                this.pins.add(new Pin(pattern, pin));
            }
            return this;
        }

        public CertificatePinner build() {
            return new CertificatePinner(new LinkedHashSet(this.pins), null);
        }
    }
}
