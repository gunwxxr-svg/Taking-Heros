package okhttp3.hyprmx;

import com.mopub.common.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.publicsuffix.PublicSuffixDatabase;
import okio.hyprmx.Buffer;
import org.springframework.util.ClassUtils;

/* JADX INFO: loaded from: classes.dex */
public final class HttpUrl {
    private static final char[] d = null;
    final String a;
    final String b;
    final int c;
    private final String e;
    private final String f;
    private final List<String> g;

    @Nullable
    private final List<String> h;

    @Nullable
    private final String i;
    private final String j;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/HttpUrl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/HttpUrl;-><clinit>()V");
            safedk_HttpUrl_clinit_705138e03bb4943762e5daccbc5fbe8c();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/HttpUrl;-><clinit>()V");
        }
    }

    public static boolean safedk_Buffer_exhausted_f180324c33f79c7faaee9217c3eca567(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->exhausted()Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->exhausted()Z");
        boolean zExhausted = p0.exhausted();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->exhausted()Z");
        return zExhausted;
    }

    public static Buffer safedk_Buffer_init_c9449b1820444d37ced900168b184740() {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;-><init>()V");
        return buffer;
    }

    public static byte safedk_Buffer_readByte_6205fcbf6f542168db9998dd2795026a(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readByte()B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readByte()B");
        byte b = p0.readByte();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readByte()B");
        return b;
    }

    public static String safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        String utf8 = p0.readUtf8();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readUtf8()Ljava/lang/String;");
        return utf8;
    }

    public static Buffer safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(Buffer p0, int p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeByte(I)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeByte(I)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteByte = p0.writeByte(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeByte(I)Lokio/hyprmx/Buffer;");
        return bufferWriteByte;
    }

    public static Buffer safedk_Buffer_writeString_71c39c905324b070698b2c0b90de9226(Buffer p0, String p1, int p2, int p3, Charset p4) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeString(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeString(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteString = p0.writeString(p1, p2, p3, p4);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeString(Ljava/lang/String;IILjava/nio/charset/Charset;)Lokio/hyprmx/Buffer;");
        return bufferWriteString;
    }

    public static Buffer safedk_Buffer_writeUtf8CodePoint_a10c2e1d6a13df67a9665f6fa808867d(Buffer p0, int p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeUtf8CodePoint(I)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeUtf8CodePoint(I)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteUtf8CodePoint = p0.writeUtf8CodePoint(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeUtf8CodePoint(I)Lokio/hyprmx/Buffer;");
        return bufferWriteUtf8CodePoint;
    }

    public static Buffer safedk_Buffer_writeUtf8_2f7661c5707939eee3fe519f27655b0f(Buffer p0, String p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/hyprmx/Buffer;");
        return bufferWriteUtf8;
    }

    public static Buffer safedk_Buffer_writeUtf8_bde1ed8853a9d678f9199366e65359db(Buffer p0, String p1, int p2, int p3) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteUtf8 = p0.writeUtf8(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/hyprmx/Buffer;");
        return bufferWriteUtf8;
    }

    static void safedk_HttpUrl_clinit_705138e03bb4943762e5daccbc5fbe8c() {
        d = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    HttpUrl(Builder builder) {
        this.a = builder.a;
        this.e = a(builder.b, false);
        this.f = a(builder.c, false);
        this.b = builder.d;
        this.c = builder.a();
        this.g = a(builder.f, false);
        this.h = builder.g != null ? a(builder.g, true) : null;
        this.i = builder.h != null ? a(builder.h, false) : null;
        this.j = builder.toString();
    }

    public final URL url() {
        try {
            return new URL(this.j);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public final URI uri() {
        Builder builderNewBuilder = newBuilder();
        int size = builderNewBuilder.f.size();
        for (int i = 0; i < size; i++) {
            builderNewBuilder.f.set(i, a(builderNewBuilder.f.get(i), ClassUtils.ARRAY_SUFFIX, true, true, false, true));
        }
        if (builderNewBuilder.g != null) {
            int size2 = builderNewBuilder.g.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str = builderNewBuilder.g.get(i2);
                if (str != null) {
                    builderNewBuilder.g.set(i2, a(str, "\\^`{|}", true, true, true, true));
                }
            }
        }
        if (builderNewBuilder.h != null) {
            builderNewBuilder.h = a(builderNewBuilder.h, " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = builderNewBuilder.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception e2) {
                throw new RuntimeException(e);
            }
        }
    }

    public final String scheme() {
        return this.a;
    }

    public final boolean isHttps() {
        return this.a.equals("https");
    }

    public final String encodedUsername() {
        if (this.e.isEmpty()) {
            return "";
        }
        int length = this.a.length() + 3;
        return this.j.substring(length, Util.delimiterOffset(this.j, length, this.j.length(), ":@"));
    }

    public final String username() {
        return this.e;
    }

    public final String encodedPassword() {
        if (this.f.isEmpty()) {
            return "";
        }
        return this.j.substring(this.j.indexOf(58, this.a.length() + 3) + 1, this.j.indexOf(64));
    }

    public final String password() {
        return this.f;
    }

    public final String host() {
        return this.b;
    }

    public final int port() {
        return this.c;
    }

    public static int defaultPort(String scheme) {
        if (scheme.equals(Constants.HTTP)) {
            return 80;
        }
        if (scheme.equals("https")) {
            return 443;
        }
        return -1;
    }

    public final int pathSize() {
        return this.g.size();
    }

    public final String encodedPath() {
        int iIndexOf = this.j.indexOf(47, this.a.length() + 3);
        return this.j.substring(iIndexOf, Util.delimiterOffset(this.j, iIndexOf, this.j.length(), "?#"));
    }

    static void a(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public final List<String> encodedPathSegments() {
        int iIndexOf = this.j.indexOf(47, this.a.length() + 3);
        int iDelimiterOffset = Util.delimiterOffset(this.j, iIndexOf, this.j.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iDelimiterOffset) {
            int i = iIndexOf + 1;
            iIndexOf = Util.delimiterOffset(this.j, i, iDelimiterOffset, '/');
            arrayList.add(this.j.substring(i, iIndexOf));
        }
        return arrayList;
    }

    public final List<String> pathSegments() {
        return this.g;
    }

    @Nullable
    public final String encodedQuery() {
        if (this.h == null) {
            return null;
        }
        int iIndexOf = this.j.indexOf(63) + 1;
        return this.j.substring(iIndexOf, Util.delimiterOffset(this.j, iIndexOf + 1, this.j.length(), '#'));
    }

    static void b(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    static List<String> a(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    @Nullable
    public final String query() {
        if (this.h == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        b(sb, this.h);
        return sb.toString();
    }

    public final int querySize() {
        if (this.h != null) {
            return this.h.size() / 2;
        }
        return 0;
    }

    @Nullable
    public final String queryParameter(String name) {
        if (this.h == null) {
            return null;
        }
        int size = this.h.size();
        for (int i = 0; i < size; i += 2) {
            if (name.equals(this.h.get(i))) {
                return this.h.get(i + 1);
            }
        }
        return null;
    }

    public final Set<String> queryParameterNames() {
        if (this.h == null) {
            return Collections.emptySet();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = this.h.size();
        for (int i = 0; i < size; i += 2) {
            linkedHashSet.add(this.h.get(i));
        }
        return Collections.unmodifiableSet(linkedHashSet);
    }

    public final List<String> queryParameterValues(String name) {
        if (this.h == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = this.h.size();
        for (int i = 0; i < size; i += 2) {
            if (name.equals(this.h.get(i))) {
                arrayList.add(this.h.get(i + 1));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final String queryParameterName(int index) {
        if (this.h == null) {
            throw new IndexOutOfBoundsException();
        }
        return this.h.get(index * 2);
    }

    public final String queryParameterValue(int index) {
        if (this.h == null) {
            throw new IndexOutOfBoundsException();
        }
        return this.h.get((index * 2) + 1);
    }

    @Nullable
    public final String encodedFragment() {
        if (this.i == null) {
            return null;
        }
        return this.j.substring(this.j.indexOf(35) + 1);
    }

    @Nullable
    public final String fragment() {
        return this.i;
    }

    public final String redact() {
        return newBuilder("/...").username("").password("").build().toString();
    }

    @Nullable
    public final HttpUrl resolve(String link) {
        Builder builderNewBuilder = newBuilder(link);
        if (builderNewBuilder != null) {
            return builderNewBuilder.build();
        }
        return null;
    }

    public final Builder newBuilder() {
        Builder builder = new Builder();
        builder.a = this.a;
        builder.b = encodedUsername();
        builder.c = encodedPassword();
        builder.d = this.b;
        builder.e = this.c != defaultPort(this.a) ? this.c : -1;
        builder.f.clear();
        builder.f.addAll(encodedPathSegments());
        builder.encodedQuery(encodedQuery());
        builder.h = encodedFragment();
        return builder;
    }

    @Nullable
    public final Builder newBuilder(String link) {
        Builder builder = new Builder();
        if (builder.a(this, link) == Builder.a.a) {
            return builder;
        }
        return null;
    }

    @Nullable
    public static HttpUrl parse(String url) {
        Builder builder = new Builder();
        if (builder.a((HttpUrl) null, url) == Builder.a.a) {
            return builder.build();
        }
        return null;
    }

    @Nullable
    public static HttpUrl get(URL url) {
        return parse(url.toString());
    }

    static HttpUrl b(String str) throws MalformedURLException, UnknownHostException {
        Builder builder = new Builder();
        Builder.a aVarA = builder.a((HttpUrl) null, str);
        switch (AnonymousClass1.a[aVarA.ordinal()]) {
            case 1:
                return builder.build();
            case 2:
                throw new UnknownHostException("Invalid host: " + str);
            default:
                throw new MalformedURLException("Invalid URL: " + aVarA + " for " + str);
        }
    }

    /* JADX INFO: renamed from: okhttp3.hyprmx.HttpUrl$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/HttpUrl$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("okhttp3")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/HttpUrl$1;-><clinit>()V");
                safedk_HttpUrl$1_clinit_513d459b542ff0b83013dd412c9c611b();
                startTimeStats.stopMeasure("Lokhttp3/hyprmx/HttpUrl$1;-><clinit>()V");
            }
        }

        static void safedk_HttpUrl$1_clinit_513d459b542ff0b83013dd412c9c611b() {
            a = new int[Builder.a.values().length];
            try {
                a[Builder.a.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[Builder.a.e.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[Builder.a.c.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[Builder.a.b.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[Builder.a.d.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    @Nullable
    public static HttpUrl get(URI uri) {
        return parse(uri.toString());
    }

    public final boolean equals(@Nullable Object other) {
        return (other instanceof HttpUrl) && ((HttpUrl) other).j.equals(this.j);
    }

    public final int hashCode() {
        return this.j.hashCode();
    }

    public final String toString() {
        return this.j;
    }

    @Nullable
    public final String topPrivateDomain() {
        if (Util.verifyAsIpAddress(this.b)) {
            return null;
        }
        return PublicSuffixDatabase.get().getEffectiveTldPlusOne(this.b);
    }

    public static final class Builder {

        @Nullable
        String a;

        @Nullable
        String d;

        @Nullable
        List<String> g;

        @Nullable
        String h;
        String b = "";
        String c = "";
        int e = -1;
        final List<String> f = new ArrayList();

        public Builder() {
            this.f.add("");
        }

        public final Builder scheme(String scheme) {
            if (scheme == null) {
                throw new NullPointerException("scheme == null");
            }
            if (scheme.equalsIgnoreCase(Constants.HTTP)) {
                this.a = Constants.HTTP;
            } else if (scheme.equalsIgnoreCase("https")) {
                this.a = "https";
            } else {
                throw new IllegalArgumentException("unexpected scheme: " + scheme);
            }
            return this;
        }

        public final Builder username(String username) {
            if (username == null) {
                throw new NullPointerException("username == null");
            }
            this.b = HttpUrl.a(username, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public final Builder encodedUsername(String encodedUsername) {
            if (encodedUsername == null) {
                throw new NullPointerException("encodedUsername == null");
            }
            this.b = HttpUrl.a(encodedUsername, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
            return this;
        }

        public final Builder password(String password) {
            if (password == null) {
                throw new NullPointerException("password == null");
            }
            this.c = HttpUrl.a(password, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
            return this;
        }

        public final Builder encodedPassword(String encodedPassword) {
            if (encodedPassword == null) {
                throw new NullPointerException("encodedPassword == null");
            }
            this.c = HttpUrl.a(encodedPassword, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
            return this;
        }

        public final Builder host(String host) {
            if (host == null) {
                throw new NullPointerException("host == null");
            }
            String strC = c(host, 0, host.length());
            if (strC == null) {
                throw new IllegalArgumentException("unexpected host: " + host);
            }
            this.d = strC;
            return this;
        }

        public final Builder port(int port) {
            if (port <= 0 || port > 65535) {
                throw new IllegalArgumentException("unexpected port: " + port);
            }
            this.e = port;
            return this;
        }

        final int a() {
            return this.e != -1 ? this.e : HttpUrl.defaultPort(this.a);
        }

        public final Builder addPathSegment(String pathSegment) {
            if (pathSegment == null) {
                throw new NullPointerException("pathSegment == null");
            }
            a(pathSegment, 0, pathSegment.length(), false, false);
            return this;
        }

        public final Builder addPathSegments(String pathSegments) {
            if (pathSegments == null) {
                throw new NullPointerException("pathSegments == null");
            }
            return a(pathSegments, false);
        }

        public final Builder addEncodedPathSegment(String encodedPathSegment) {
            if (encodedPathSegment == null) {
                throw new NullPointerException("encodedPathSegment == null");
            }
            a(encodedPathSegment, 0, encodedPathSegment.length(), false, true);
            return this;
        }

        public final Builder addEncodedPathSegments(String encodedPathSegments) {
            if (encodedPathSegments == null) {
                throw new NullPointerException("encodedPathSegments == null");
            }
            return a(encodedPathSegments, true);
        }

        private Builder a(String str, boolean z) {
            int i = 0;
            do {
                int iDelimiterOffset = Util.delimiterOffset(str, i, str.length(), "/\\");
                a(str, i, iDelimiterOffset, iDelimiterOffset < str.length(), z);
                i = iDelimiterOffset + 1;
            } while (i <= str.length());
            return this;
        }

        public final Builder setPathSegment(int index, String pathSegment) {
            if (pathSegment == null) {
                throw new NullPointerException("pathSegment == null");
            }
            String strA = HttpUrl.a(pathSegment, 0, pathSegment.length(), " \"<>^`{}|/\\?#", false, false, false, true, null);
            if (b(strA) || c(strA)) {
                throw new IllegalArgumentException("unexpected path segment: " + pathSegment);
            }
            this.f.set(index, strA);
            return this;
        }

        public final Builder setEncodedPathSegment(int index, String encodedPathSegment) {
            if (encodedPathSegment == null) {
                throw new NullPointerException("encodedPathSegment == null");
            }
            String strA = HttpUrl.a(encodedPathSegment, 0, encodedPathSegment.length(), " \"<>^`{}|/\\?#", true, false, false, true, null);
            this.f.set(index, strA);
            if (b(strA) || c(strA)) {
                throw new IllegalArgumentException("unexpected path segment: " + encodedPathSegment);
            }
            return this;
        }

        public final Builder removePathSegment(int index) {
            this.f.remove(index);
            if (this.f.isEmpty()) {
                this.f.add("");
            }
            return this;
        }

        public final Builder encodedPath(String encodedPath) {
            if (encodedPath == null) {
                throw new NullPointerException("encodedPath == null");
            }
            if (!encodedPath.startsWith("/")) {
                throw new IllegalArgumentException("unexpected encodedPath: " + encodedPath);
            }
            a(encodedPath, 0, encodedPath.length());
            return this;
        }

        public final Builder query(@Nullable String query) {
            List<String> listA;
            if (query != null) {
                listA = HttpUrl.a(HttpUrl.a(query, " \"'<>#", false, false, true, true));
            } else {
                listA = null;
            }
            this.g = listA;
            return this;
        }

        public final Builder encodedQuery(@Nullable String encodedQuery) {
            List<String> listA;
            if (encodedQuery != null) {
                listA = HttpUrl.a(HttpUrl.a(encodedQuery, " \"'<>#", true, false, true, true));
            } else {
                listA = null;
            }
            this.g = listA;
            return this;
        }

        public final Builder addQueryParameter(String name, @Nullable String value) {
            String strA;
            if (name == null) {
                throw new NullPointerException("name == null");
            }
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add(HttpUrl.a(name, " \"'<>#&=", false, false, true, true));
            List<String> list = this.g;
            if (value != null) {
                strA = HttpUrl.a(value, " \"'<>#&=", false, false, true, true);
            } else {
                strA = null;
            }
            list.add(strA);
            return this;
        }

        public final Builder addEncodedQueryParameter(String encodedName, @Nullable String encodedValue) {
            String strA;
            if (encodedName == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.g == null) {
                this.g = new ArrayList();
            }
            this.g.add(HttpUrl.a(encodedName, " \"'<>#&=", true, false, true, true));
            List<String> list = this.g;
            if (encodedValue != null) {
                strA = HttpUrl.a(encodedValue, " \"'<>#&=", true, false, true, true);
            } else {
                strA = null;
            }
            list.add(strA);
            return this;
        }

        public final Builder setQueryParameter(String name, @Nullable String value) {
            removeAllQueryParameters(name);
            addQueryParameter(name, value);
            return this;
        }

        public final Builder setEncodedQueryParameter(String encodedName, @Nullable String encodedValue) {
            removeAllEncodedQueryParameters(encodedName);
            addEncodedQueryParameter(encodedName, encodedValue);
            return this;
        }

        public final Builder removeAllQueryParameters(String name) {
            if (name == null) {
                throw new NullPointerException("name == null");
            }
            if (this.g != null) {
                a(HttpUrl.a(name, " \"'<>#&=", false, false, true, true));
            }
            return this;
        }

        public final Builder removeAllEncodedQueryParameters(String encodedName) {
            if (encodedName == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.g != null) {
                a(HttpUrl.a(encodedName, " \"'<>#&=", true, false, true, true));
            }
            return this;
        }

        private void a(String str) {
            for (int size = this.g.size() - 2; size >= 0; size -= 2) {
                if (str.equals(this.g.get(size))) {
                    this.g.remove(size + 1);
                    this.g.remove(size);
                    if (this.g.isEmpty()) {
                        this.g = null;
                        return;
                    }
                }
            }
        }

        public final Builder fragment(@Nullable String fragment) {
            String strA;
            if (fragment != null) {
                strA = HttpUrl.a(fragment, "", false, false, false, false);
            } else {
                strA = null;
            }
            this.h = strA;
            return this;
        }

        public final Builder encodedFragment(@Nullable String encodedFragment) {
            String strA;
            if (encodedFragment != null) {
                strA = HttpUrl.a(encodedFragment, "", true, false, false, false);
            } else {
                strA = null;
            }
            this.h = strA;
            return this;
        }

        public final HttpUrl build() {
            if (this.a == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.d == null) {
                throw new IllegalStateException("host == null");
            }
            return new HttpUrl(this);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.a);
            sb.append("://");
            if (!this.b.isEmpty() || !this.c.isEmpty()) {
                sb.append(this.b);
                if (!this.c.isEmpty()) {
                    sb.append(':');
                    sb.append(this.c);
                }
                sb.append('@');
            }
            if (this.d.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
            int iA = a();
            if (iA != HttpUrl.defaultPort(this.a)) {
                sb.append(':');
                sb.append(iA);
            }
            HttpUrl.a(sb, this.f);
            if (this.g != null) {
                sb.append('?');
                HttpUrl.b(sb, this.g);
            }
            if (this.h != null) {
                sb.append('#');
                sb.append(this.h);
            }
            return sb.toString();
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX INFO: loaded from: classes2.dex */
        static final class a {
            public static final a a = null;
            public static final a b = null;
            public static final a c = null;
            public static final a d = null;
            public static final a e = null;
            private static final /* synthetic */ a[] f = null;

            static {
                Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/HttpUrl$Builder$a;-><clinit>()V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/HttpUrl$Builder$a;-><clinit>()V");
                safedk_HttpUrl$Builder$a_clinit_11d739708993dc7a8d3925a863711764();
                startTimeStats.stopMeasure("Lokhttp3/hyprmx/HttpUrl$Builder$a;-><clinit>()V");
            }

            private a(String str, int i) {
                super(str, i);
            }

            public static a valueOf(String name) {
                return (a) Enum.valueOf(a.class, name);
            }

            public static a[] values() {
                return (a[]) f.clone();
            }

            static void safedk_HttpUrl$Builder$a_clinit_11d739708993dc7a8d3925a863711764() {
                a = new a("SUCCESS", 0);
                b = new a("MISSING_SCHEME", 1);
                c = new a("UNSUPPORTED_SCHEME", 2);
                d = new a("INVALID_PORT", 3);
                e = new a("INVALID_HOST", 4);
                f = new a[]{a, b, c, d, e};
            }
        }

        final a a(@Nullable HttpUrl httpUrl, String str) {
            int i;
            byte bCharAt;
            boolean z;
            boolean z2;
            int iDelimiterOffset;
            char cCharAt;
            int iSkipLeadingAsciiWhitespace = Util.skipLeadingAsciiWhitespace(str, 0, str.length());
            int iSkipTrailingAsciiWhitespace = Util.skipTrailingAsciiWhitespace(str, iSkipLeadingAsciiWhitespace, str.length());
            if (iSkipTrailingAsciiWhitespace - iSkipLeadingAsciiWhitespace >= 2 && (((cCharAt = str.charAt(iSkipLeadingAsciiWhitespace)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                i = iSkipLeadingAsciiWhitespace + 1;
                while (true) {
                    if (i < iSkipTrailingAsciiWhitespace) {
                        char cCharAt2 = str.charAt(i);
                        if ((cCharAt2 >= 'a' && cCharAt2 <= 'z') || ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || ((cCharAt2 >= '0' && cCharAt2 <= '9') || cCharAt2 == '+' || cCharAt2 == '-' || cCharAt2 == '.'))) {
                            i++;
                        } else {
                            if (cCharAt2 == ':') {
                                break;
                            }
                            i = -1;
                            break;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
            } else {
                i = -1;
            }
            if (i != -1) {
                if (str.regionMatches(true, iSkipLeadingAsciiWhitespace, "https:", 0, 6)) {
                    this.a = "https";
                    iSkipLeadingAsciiWhitespace += 6;
                } else if (str.regionMatches(true, iSkipLeadingAsciiWhitespace, "http:", 0, 5)) {
                    this.a = Constants.HTTP;
                    iSkipLeadingAsciiWhitespace += 5;
                } else {
                    return a.c;
                }
            } else if (httpUrl != null) {
                this.a = httpUrl.a;
            } else {
                return a.b;
            }
            int i2 = 0;
            for (int i3 = iSkipLeadingAsciiWhitespace; i3 < iSkipTrailingAsciiWhitespace; i3++) {
                char cCharAt3 = str.charAt(i3);
                if (cCharAt3 != '\\' && cCharAt3 != '/') {
                    break;
                }
                i2++;
            }
            if (i2 >= 2 || httpUrl == null || !httpUrl.a.equals(this.a)) {
                int i4 = i2 + iSkipLeadingAsciiWhitespace;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    int iDelimiterOffset2 = Util.delimiterOffset(str, i4, iSkipTrailingAsciiWhitespace, "@/\\?#");
                    if (iDelimiterOffset2 != iSkipTrailingAsciiWhitespace) {
                        bCharAt = str.charAt(iDelimiterOffset2);
                    } else {
                        bCharAt = -1;
                    }
                    switch (bCharAt) {
                        case -1:
                        case 35:
                        case 47:
                        case 63:
                        case 92:
                            int iB = b(str, i4, iDelimiterOffset2);
                            if (iB + 1 < iDelimiterOffset2) {
                                this.d = c(str, i4, iB);
                                this.e = d(str, iB + 1, iDelimiterOffset2);
                                if (this.e == -1) {
                                    return a.d;
                                }
                            } else {
                                this.d = c(str, i4, iB);
                                this.e = HttpUrl.defaultPort(this.a);
                            }
                            if (this.d == null) {
                                return a.e;
                            }
                            iSkipLeadingAsciiWhitespace = iDelimiterOffset2;
                            break;
                            break;
                        case 64:
                            if (!z3) {
                                int iDelimiterOffset3 = Util.delimiterOffset(str, i4, iDelimiterOffset2, ':');
                                String strA = HttpUrl.a(str, i4, iDelimiterOffset3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                if (z4) {
                                    strA = this.b + "%40" + strA;
                                }
                                this.b = strA;
                                if (iDelimiterOffset3 != iDelimiterOffset2) {
                                    z3 = true;
                                    this.c = HttpUrl.a(str, iDelimiterOffset3 + 1, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                }
                                z2 = true;
                                z = z3;
                            } else {
                                this.c += "%40" + HttpUrl.a(str, i4, iDelimiterOffset2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = z3;
                                z2 = z4;
                            }
                            i4 = iDelimiterOffset2 + 1;
                            z3 = z;
                            z4 = z2;
                            continue;
                        default:
                            continue;
                    }
                }
            } else {
                this.b = httpUrl.encodedUsername();
                this.c = httpUrl.encodedPassword();
                this.d = httpUrl.b;
                this.e = httpUrl.c;
                this.f.clear();
                this.f.addAll(httpUrl.encodedPathSegments());
                if (iSkipLeadingAsciiWhitespace == iSkipTrailingAsciiWhitespace || str.charAt(iSkipLeadingAsciiWhitespace) == '#') {
                    encodedQuery(httpUrl.encodedQuery());
                }
            }
            int iDelimiterOffset4 = Util.delimiterOffset(str, iSkipLeadingAsciiWhitespace, iSkipTrailingAsciiWhitespace, "?#");
            a(str, iSkipLeadingAsciiWhitespace, iDelimiterOffset4);
            if (iDelimiterOffset4 >= iSkipTrailingAsciiWhitespace || str.charAt(iDelimiterOffset4) != '?') {
                iDelimiterOffset = iDelimiterOffset4;
            } else {
                iDelimiterOffset = Util.delimiterOffset(str, iDelimiterOffset4, iSkipTrailingAsciiWhitespace, '#');
                this.g = HttpUrl.a(HttpUrl.a(str, iDelimiterOffset4 + 1, iDelimiterOffset, " \"'<>#", true, false, true, true, null));
            }
            if (iDelimiterOffset < iSkipTrailingAsciiWhitespace && str.charAt(iDelimiterOffset) == '#') {
                this.h = HttpUrl.a(str, iDelimiterOffset + 1, iSkipTrailingAsciiWhitespace, "", true, false, false, false, null);
            }
            return a.a;
        }

        private void a(String str, int i, int i2) {
            if (i != i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == '/' || cCharAt == '\\') {
                    this.f.clear();
                    this.f.add("");
                    i++;
                } else {
                    this.f.set(this.f.size() - 1, "");
                }
                int i3 = i;
                while (i3 < i2) {
                    int iDelimiterOffset = Util.delimiterOffset(str, i3, i2, "/\\");
                    boolean z = iDelimiterOffset < i2;
                    a(str, i3, iDelimiterOffset, z, true);
                    if (z) {
                        iDelimiterOffset++;
                    }
                    i3 = iDelimiterOffset;
                }
            }
        }

        private void a(String str, int i, int i2, boolean z, boolean z2) {
            String strA = HttpUrl.a(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (!b(strA)) {
                if (!c(strA)) {
                    if (this.f.get(this.f.size() - 1).isEmpty()) {
                        this.f.set(this.f.size() - 1, strA);
                    } else {
                        this.f.add(strA);
                    }
                    if (z) {
                        this.f.add("");
                        return;
                    }
                    return;
                }
                if (this.f.remove(this.f.size() - 1).isEmpty() && !this.f.isEmpty()) {
                    this.f.set(this.f.size() - 1, "");
                } else {
                    this.f.add("");
                }
            }
        }

        private static boolean b(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private static boolean c(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private static int b(String str, int i, int i2) {
            int i3 = i;
            while (i3 < i2) {
                switch (str.charAt(i3)) {
                    case ':':
                        return i3;
                    case '[':
                        break;
                    default:
                        continue;
                        i3++;
                        break;
                }
                do {
                    i3++;
                    if (i3 >= i2) {
                        break;
                    }
                } while (str.charAt(i3) != ']');
                i3++;
            }
            return i2;
        }

        private static String c(String str, int i, int i2) {
            return Util.canonicalizeHost(HttpUrl.a(str, i, i2, false));
        }

        private static int d(String str, int i, int i2) {
            try {
                int i3 = Integer.parseInt(HttpUrl.a(str, i, i2, "", false, false, false, true, null));
                if (i3 <= 0 || i3 > 65535) {
                    return -1;
                }
                return i3;
            } catch (NumberFormatException e) {
                return -1;
            }
        }
    }

    static String a(String str, boolean z) {
        return a(str, 0, str.length(), z);
    }

    private static List<String> a(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? a(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0055  */
    static String a(String str, int i, int i2, boolean z) {
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt != '%' && (cCharAt != '+' || !z)) {
                iCharCount++;
            } else {
                Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                safedk_Buffer_writeUtf8_bde1ed8853a9d678f9199366e65359db(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, str, i, iCharCount);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && iCharCount + 2 < i2) {
                        int iDecodeHexDigit = Util.decodeHexDigit(str.charAt(iCharCount + 1));
                        int iDecodeHexDigit2 = Util.decodeHexDigit(str.charAt(iCharCount + 2));
                        if (iDecodeHexDigit != -1 && iDecodeHexDigit2 != -1) {
                            safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, (iDecodeHexDigit << 4) + iDecodeHexDigit2);
                            iCharCount += 2;
                        } else {
                            safedk_Buffer_writeUtf8CodePoint_a10c2e1d6a13df67a9665f6fa808867d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, iCodePointAt);
                        }
                    } else if (iCodePointAt == 43 && z) {
                        safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, 32);
                    } else {
                        safedk_Buffer_writeUtf8CodePoint_a10c2e1d6a13df67a9665f6fa808867d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, iCodePointAt);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                return safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
            }
        }
        return str.substring(i, i2);
    }

    private static boolean a(String str, int i, int i2) {
        return i + 2 < i2 && str.charAt(i) == '%' && Util.decodeHexDigit(str.charAt(i + 1)) != -1 && Util.decodeHexDigit(str.charAt(i + 2)) != -1;
    }

    static String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || a(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                safedk_Buffer_writeUtf8_bde1ed8853a9d678f9199366e65359db(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, str, i, iCharCount);
                Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184741 = null;
                int iCharCount2 = iCharCount;
                while (iCharCount2 < i2) {
                    int iCodePointAt2 = str.codePointAt(iCharCount2);
                    if (!z || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z3) {
                            safedk_Buffer_writeUtf8_2f7661c5707939eee3fe519f27655b0f(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, z ? "+" : "%2B");
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z4) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z || (z2 && !a(str, iCharCount2, i2)))))) {
                            if (bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184741 == null) {
                                bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184741 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                            }
                            if (charset == null || charset.equals(Util.UTF_8)) {
                                safedk_Buffer_writeUtf8CodePoint_a10c2e1d6a13df67a9665f6fa808867d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184741, iCodePointAt2);
                            } else {
                                safedk_Buffer_writeString_71c39c905324b070698b2c0b90de9226(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184741, str, iCharCount2, Character.charCount(iCodePointAt2) + iCharCount2, charset);
                            }
                            while (!safedk_Buffer_exhausted_f180324c33f79c7faaee9217c3eca567(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184741)) {
                                int iSafedk_Buffer_readByte_6205fcbf6f542168db9998dd2795026a = safedk_Buffer_readByte_6205fcbf6f542168db9998dd2795026a(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184741) & 255;
                                safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, 37);
                                safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, d[(iSafedk_Buffer_readByte_6205fcbf6f542168db9998dd2795026a >> 4) & 15]);
                                safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, d[iSafedk_Buffer_readByte_6205fcbf6f542168db9998dd2795026a & 15]);
                            }
                        } else {
                            safedk_Buffer_writeUtf8CodePoint_a10c2e1d6a13df67a9665f6fa808867d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, iCodePointAt2);
                        }
                    }
                    iCharCount2 = Character.charCount(iCodePointAt2) + iCharCount2;
                }
                return safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
            }
        }
        return str.substring(i, i2);
    }

    static String a(String str, String str2, boolean z, Charset charset) {
        return a(str, 0, str.length(), str2, z, false, true, true, charset);
    }

    static String a(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return a(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
