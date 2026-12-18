package okhttp3.hyprmx;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okhttp3.hyprmx.internal.http.HttpDate;
import okhttp3.hyprmx.internal.publicsuffix.PublicSuffixDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class Cookie {
    private static final Pattern a = null;
    private static final Pattern b = null;
    private static final Pattern c = null;
    private static final Pattern d = null;
    private final String e;
    private final String f;
    private final long g;
    private final String h;
    private final String i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final boolean m;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/Cookie;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Cookie;-><clinit>()V");
            safedk_Cookie_clinit_51a5a9c7f8738fb04edde9ee97750bbd();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/Cookie;-><clinit>()V");
        }
    }

    static void safedk_Cookie_clinit_51a5a9c7f8738fb04edde9ee97750bbd() {
        a = Pattern.compile("(\\d{2,4})[^\\d]*");
        b = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");
        c = Pattern.compile("(\\d{1,2})[^\\d]*");
        d = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");
    }

    private Cookie(String name, String value, long expiresAt, String domain, String path, boolean secure, boolean httpOnly, boolean hostOnly, boolean persistent) {
        this.e = name;
        this.f = value;
        this.g = expiresAt;
        this.h = domain;
        this.i = path;
        this.j = secure;
        this.k = httpOnly;
        this.m = hostOnly;
        this.l = persistent;
    }

    Cookie(Builder builder) {
        if (builder.a == null) {
            throw new NullPointerException("builder.name == null");
        }
        if (builder.b == null) {
            throw new NullPointerException("builder.value == null");
        }
        if (builder.d == null) {
            throw new NullPointerException("builder.domain == null");
        }
        this.e = builder.a;
        this.f = builder.b;
        this.g = builder.c;
        this.h = builder.d;
        this.i = builder.e;
        this.j = builder.f;
        this.k = builder.g;
        this.l = builder.h;
        this.m = builder.i;
    }

    public final String name() {
        return this.e;
    }

    public final String value() {
        return this.f;
    }

    public final boolean persistent() {
        return this.l;
    }

    public final long expiresAt() {
        return this.g;
    }

    public final boolean hostOnly() {
        return this.m;
    }

    public final String domain() {
        return this.h;
    }

    public final String path() {
        return this.i;
    }

    public final boolean httpOnly() {
        return this.k;
    }

    public final boolean secure() {
        return this.j;
    }

    public final boolean matches(HttpUrl url) {
        boolean zA;
        boolean z;
        if (this.m) {
            zA = url.host().equals(this.h);
        } else {
            zA = a(url.host(), this.h);
        }
        if (!zA) {
            return false;
        }
        String str = this.i;
        String strEncodedPath = url.encodedPath();
        if (strEncodedPath.equals(str)) {
            z = true;
        } else {
            z = strEncodedPath.startsWith(str) && (str.endsWith("/") || strEncodedPath.charAt(str.length()) == '/');
        }
        if (z) {
            return !this.j || url.isHttps();
        }
        return false;
    }

    private static boolean a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return str.endsWith(str2) && str.charAt((str.length() - str2.length()) + (-1)) == '.' && !Util.verifyAsIpAddress(str);
    }

    @Nullable
    public static Cookie parse(HttpUrl url, String setCookie) {
        return a(System.currentTimeMillis(), url, setCookie);
    }

    @Nullable
    private static Cookie a(long j, HttpUrl httpUrl, String str) {
        long j2;
        long j3;
        String strSubstring;
        String strSubstring2;
        String str2;
        int length = str.length();
        int iDelimiterOffset = Util.delimiterOffset(str, 0, length, ';');
        int iDelimiterOffset2 = Util.delimiterOffset(str, 0, iDelimiterOffset, '=');
        if (iDelimiterOffset2 == iDelimiterOffset) {
            return null;
        }
        String strTrimSubstring = Util.trimSubstring(str, 0, iDelimiterOffset2);
        if (strTrimSubstring.isEmpty() || Util.indexOfControlOrNonAscii(strTrimSubstring) != -1) {
            return null;
        }
        String strTrimSubstring2 = Util.trimSubstring(str, iDelimiterOffset2 + 1, iDelimiterOffset);
        if (Util.indexOfControlOrNonAscii(strTrimSubstring2) != -1) {
            return null;
        }
        long timeInMillis = 253402300799999L;
        long jA = -1;
        String str3 = null;
        String str4 = null;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = false;
        int i = iDelimiterOffset + 1;
        while (i < length) {
            int iDelimiterOffset3 = Util.delimiterOffset(str, i, length, ';');
            int iDelimiterOffset4 = Util.delimiterOffset(str, i, iDelimiterOffset3, '=');
            String strTrimSubstring3 = Util.trimSubstring(str, i, iDelimiterOffset4);
            if (iDelimiterOffset4 < iDelimiterOffset3) {
                strSubstring2 = Util.trimSubstring(str, iDelimiterOffset4 + 1, iDelimiterOffset3);
            } else {
                strSubstring2 = "";
            }
            if (strTrimSubstring3.equalsIgnoreCase("expires")) {
                try {
                    int length2 = strSubstring2.length();
                    int iA = a(strSubstring2, 0, length2, false);
                    int i2 = -1;
                    int i3 = -1;
                    int i4 = -1;
                    int i5 = -1;
                    int iIndexOf = -1;
                    int i6 = -1;
                    Matcher matcher = d.matcher(strSubstring2);
                    while (iA < length2) {
                        int iA2 = a(strSubstring2, iA + 1, length2, true);
                        matcher.region(iA, iA2);
                        if (i2 == -1 && matcher.usePattern(d).matches()) {
                            i2 = Integer.parseInt(matcher.group(1));
                            i3 = Integer.parseInt(matcher.group(2));
                            i4 = Integer.parseInt(matcher.group(3));
                        } else if (i5 == -1 && matcher.usePattern(c).matches()) {
                            i5 = Integer.parseInt(matcher.group(1));
                        } else if (iIndexOf == -1 && matcher.usePattern(b).matches()) {
                            iIndexOf = b.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                        } else if (i6 == -1 && matcher.usePattern(a).matches()) {
                            i6 = Integer.parseInt(matcher.group(1));
                        }
                        iA = a(strSubstring2, iA2 + 1, length2, false);
                    }
                    int i7 = (i6 < 70 || i6 > 99) ? i6 : i6 + 1900;
                    if (i7 >= 0 && i7 <= 69) {
                        i7 += 2000;
                    }
                    if (i7 < 1601) {
                        throw new IllegalArgumentException();
                    }
                    if (iIndexOf == -1) {
                        throw new IllegalArgumentException();
                    }
                    if (i5 <= 0 || i5 > 31) {
                        throw new IllegalArgumentException();
                    }
                    if (i2 < 0 || i2 > 23) {
                        throw new IllegalArgumentException();
                    }
                    if (i3 < 0 || i3 > 59) {
                        throw new IllegalArgumentException();
                    }
                    if (i4 < 0 || i4 > 59) {
                        throw new IllegalArgumentException();
                    }
                    GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.UTC);
                    gregorianCalendar.setLenient(false);
                    gregorianCalendar.set(1, i7);
                    gregorianCalendar.set(2, iIndexOf - 1);
                    gregorianCalendar.set(5, i5);
                    gregorianCalendar.set(11, i2);
                    gregorianCalendar.set(12, i3);
                    gregorianCalendar.set(13, i4);
                    gregorianCalendar.set(14, 0);
                    timeInMillis = gregorianCalendar.getTimeInMillis();
                    z4 = true;
                    str2 = str3;
                } catch (IllegalArgumentException e) {
                    str2 = str3;
                }
            } else if (strTrimSubstring3.equalsIgnoreCase("max-age")) {
                try {
                    jA = a(strSubstring2);
                    z4 = true;
                    str2 = str3;
                } catch (NumberFormatException e2) {
                    str2 = str3;
                }
            } else if (!strTrimSubstring3.equalsIgnoreCase("domain")) {
                if (strTrimSubstring3.equalsIgnoreCase("path")) {
                    str4 = strSubstring2;
                    str2 = str3;
                } else if (strTrimSubstring3.equalsIgnoreCase("secure")) {
                    z = true;
                    str2 = str3;
                } else if (strTrimSubstring3.equalsIgnoreCase("httponly")) {
                    z2 = true;
                    str2 = str3;
                } else {
                    str2 = str3;
                }
            } else {
                try {
                    if (strSubstring2.endsWith(".")) {
                        throw new IllegalArgumentException();
                    }
                    if (strSubstring2.startsWith(".")) {
                        strSubstring2 = strSubstring2.substring(1);
                    }
                    String strCanonicalizeHost = Util.canonicalizeHost(strSubstring2);
                    if (strCanonicalizeHost != null) {
                        z3 = false;
                        str2 = strCanonicalizeHost;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } catch (IllegalArgumentException e3) {
                    str2 = str3;
                }
            }
            i = iDelimiterOffset3 + 1;
            str3 = str2;
        }
        if (jA == Long.MIN_VALUE) {
            j2 = Long.MIN_VALUE;
        } else if (jA != -1) {
            if (jA <= 9223372036854775L) {
                j3 = 1000 * jA;
            } else {
                j3 = Long.MAX_VALUE;
            }
            j2 = j3 + j;
            if (j2 < j || j2 > 253402300799999L) {
                j2 = 253402300799999L;
            }
        } else {
            j2 = timeInMillis;
        }
        String strHost = httpUrl.host();
        if (str3 == null) {
            str3 = strHost;
        } else if (!a(strHost, str3)) {
            return null;
        }
        if (strHost.length() != str3.length() && PublicSuffixDatabase.get().getEffectiveTldPlusOne(str3) == null) {
            return null;
        }
        if (str4 == null || !str4.startsWith("/")) {
            String strEncodedPath = httpUrl.encodedPath();
            int iLastIndexOf = strEncodedPath.lastIndexOf(47);
            strSubstring = iLastIndexOf != 0 ? strEncodedPath.substring(0, iLastIndexOf) : "/";
        } else {
            strSubstring = str4;
        }
        return new Cookie(strTrimSubstring, strTrimSubstring2, j2, str3, strSubstring, z, z2, z3, z4);
    }

    private static int a(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z)) {
                return i3;
            }
        }
        return i2;
    }

    private static long a(String str) {
        try {
            long j = Long.parseLong(str);
            if (j <= 0) {
                return Long.MIN_VALUE;
            }
            return j;
        } catch (NumberFormatException e) {
            if (str.matches("-?\\d+")) {
                return !str.startsWith("-") ? Long.MAX_VALUE : Long.MIN_VALUE;
            }
            throw e;
        }
    }

    public static List<Cookie> parseAll(HttpUrl url, Headers headers) {
        ArrayList arrayList;
        List<String> listValues = headers.values("Set-Cookie");
        ArrayList arrayList2 = null;
        int size = listValues.size();
        int i = 0;
        while (i < size) {
            Cookie cookie = parse(url, listValues.get(i));
            if (cookie != null) {
                arrayList = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList.add(cookie);
            } else {
                arrayList = arrayList2;
            }
            i++;
            arrayList2 = arrayList;
        }
        if (arrayList2 != null) {
            return Collections.unmodifiableList(arrayList2);
        }
        return Collections.emptyList();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {
        String a;
        String b;
        String d;
        boolean f;
        boolean g;
        boolean h;
        boolean i;
        long c = 253402300799999L;
        String e = "/";

        public final Builder name(String name) {
            if (name == null) {
                throw new NullPointerException("name == null");
            }
            if (!name.trim().equals(name)) {
                throw new IllegalArgumentException("name is not trimmed");
            }
            this.a = name;
            return this;
        }

        public final Builder value(String value) {
            if (value == null) {
                throw new NullPointerException("value == null");
            }
            if (!value.trim().equals(value)) {
                throw new IllegalArgumentException("value is not trimmed");
            }
            this.b = value;
            return this;
        }

        public final Builder expiresAt(long expiresAt) {
            if (expiresAt <= 0) {
                expiresAt = Long.MIN_VALUE;
            }
            if (expiresAt > 253402300799999L) {
                expiresAt = 253402300799999L;
            }
            this.c = expiresAt;
            this.h = true;
            return this;
        }

        public final Builder domain(String domain) {
            return a(domain, false);
        }

        public final Builder hostOnlyDomain(String domain) {
            return a(domain, true);
        }

        private Builder a(String str, boolean z) {
            if (str == null) {
                throw new NullPointerException("domain == null");
            }
            String strCanonicalizeHost = Util.canonicalizeHost(str);
            if (strCanonicalizeHost == null) {
                throw new IllegalArgumentException("unexpected domain: " + str);
            }
            this.d = strCanonicalizeHost;
            this.i = z;
            return this;
        }

        public final Builder path(String path) {
            if (!path.startsWith("/")) {
                throw new IllegalArgumentException("path must start with '/'");
            }
            this.e = path;
            return this;
        }

        public final Builder secure() {
            this.f = true;
            return this;
        }

        public final Builder httpOnly() {
            this.g = true;
            return this;
        }

        public final Cookie build() {
            return new Cookie(this);
        }
    }

    public final boolean equals(@Nullable Object other) {
        if (!(other instanceof Cookie)) {
            return false;
        }
        Cookie cookie = (Cookie) other;
        return cookie.e.equals(this.e) && cookie.f.equals(this.f) && cookie.h.equals(this.h) && cookie.i.equals(this.i) && cookie.g == this.g && cookie.j == this.j && cookie.k == this.k && cookie.l == this.l && cookie.m == this.m;
    }

    public final int hashCode() {
        return (((this.l ? 0 : 1) + (((this.k ? 0 : 1) + (((this.j ? 0 : 1) + ((((((((((this.e.hashCode() + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + ((int) (this.g ^ (this.g >>> 32)))) * 31)) * 31)) * 31)) * 31) + (this.m ? 0 : 1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.e);
        sb.append('=');
        sb.append(this.f);
        if (this.l) {
            if (this.g == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=").append(HttpDate.format(new Date(this.g)));
            }
        }
        if (!this.m) {
            sb.append("; domain=");
            sb.append(this.h);
        }
        sb.append("; path=").append(this.i);
        if (this.j) {
            sb.append("; secure");
        }
        if (this.k) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
