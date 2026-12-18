package okhttp3.hyprmx;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class ConnectionSpec {
    public static final ConnectionSpec CLEARTEXT = null;
    public static final ConnectionSpec COMPATIBLE_TLS = null;
    public static final ConnectionSpec MODERN_TLS = null;
    private static final CipherSuite[] e = null;
    final boolean a;
    final boolean b;

    @Nullable
    final String[] c;

    @Nullable
    final String[] d;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/ConnectionSpec;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ConnectionSpec;-><clinit>()V");
            safedk_ConnectionSpec_clinit_e33278349f4baf247ecb5985d9477340();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/ConnectionSpec;-><clinit>()V");
        }
    }

    static void safedk_ConnectionSpec_clinit_e33278349f4baf247ecb5985d9477340() {
        e = new CipherSuite[]{CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        MODERN_TLS = new Builder(true).cipherSuites(e).tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).supportsTlsExtensions(true).build();
        COMPATIBLE_TLS = new Builder(MODERN_TLS).tlsVersions(TlsVersion.TLS_1_0).supportsTlsExtensions(true).build();
        CLEARTEXT = new Builder(false).build();
    }

    ConnectionSpec(Builder builder) {
        this.a = builder.a;
        this.c = builder.b;
        this.d = builder.c;
        this.b = builder.d;
    }

    public final boolean isTls() {
        return this.a;
    }

    @Nullable
    public final List<CipherSuite> cipherSuites() {
        if (this.c != null) {
            return CipherSuite.a(this.c);
        }
        return null;
    }

    @Nullable
    public final List<TlsVersion> tlsVersions() {
        if (this.d != null) {
            return TlsVersion.a(this.d);
        }
        return null;
    }

    public final boolean supportsTlsExtensions() {
        return this.b;
    }

    public final boolean isCompatible(SSLSocket socket) {
        if (!this.a) {
            return false;
        }
        if (this.d == null || Util.nonEmptyIntersection(Util.NATURAL_ORDER, this.d, socket.getEnabledProtocols())) {
            return this.c == null || Util.nonEmptyIntersection(CipherSuite.a, this.c, socket.getEnabledCipherSuites());
        }
        return false;
    }

    public final boolean equals(@Nullable Object other) {
        if (!(other instanceof ConnectionSpec)) {
            return false;
        }
        if (other == this) {
            return true;
        }
        ConnectionSpec connectionSpec = (ConnectionSpec) other;
        if (this.a == connectionSpec.a) {
            return !this.a || (Arrays.equals(this.c, connectionSpec.c) && Arrays.equals(this.d, connectionSpec.d) && this.b == connectionSpec.b);
        }
        return false;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        return (this.b ? 0 : 1) + ((((Arrays.hashCode(this.c) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.d)) * 31);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + (this.c != null ? cipherSuites().toString() : "[all enabled]") + ", tlsVersions=" + (this.d != null ? tlsVersions().toString() : "[all enabled]") + ", supportsTlsExtensions=" + this.b + ")";
    }

    public static final class Builder {
        boolean a;

        @Nullable
        String[] b;

        @Nullable
        String[] c;
        boolean d;

        Builder(boolean tls) {
            this.a = tls;
        }

        public Builder(ConnectionSpec connectionSpec) {
            this.a = connectionSpec.a;
            this.b = connectionSpec.c;
            this.c = connectionSpec.d;
            this.d = connectionSpec.b;
        }

        public final Builder allEnabledCipherSuites() {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            this.b = null;
            return this;
        }

        public final Builder cipherSuites(CipherSuite... cipherSuites) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            String[] strArr = new String[cipherSuites.length];
            for (int i = 0; i < cipherSuites.length; i++) {
                strArr[i] = cipherSuites[i].b;
            }
            return cipherSuites(strArr);
        }

        public final Builder cipherSuites(String... cipherSuites) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            }
            if (cipherSuites.length == 0) {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
            this.b = (String[]) cipherSuites.clone();
            return this;
        }

        public final Builder allEnabledTlsVersions() {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            this.c = null;
            return this;
        }

        public final Builder tlsVersions(TlsVersion... tlsVersions) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            String[] strArr = new String[tlsVersions.length];
            for (int i = 0; i < tlsVersions.length; i++) {
                strArr[i] = tlsVersions[i].a;
            }
            return tlsVersions(strArr);
        }

        public final Builder tlsVersions(String... tlsVersions) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            }
            if (tlsVersions.length == 0) {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
            this.c = (String[]) tlsVersions.clone();
            return this;
        }

        public final Builder supportsTlsExtensions(boolean supportsTlsExtensions) {
            if (!this.a) {
                throw new IllegalStateException("no TLS extensions for cleartext connections");
            }
            this.d = supportsTlsExtensions;
            return this;
        }

        public final ConnectionSpec build() {
            return new ConnectionSpec(this);
        }
    }
}
