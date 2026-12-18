package okhttp3.hyprmx.internal.http;

import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.hyprmx.Challenge;
import okhttp3.hyprmx.Cookie;
import okhttp3.hyprmx.CookieJar;
import okhttp3.hyprmx.Headers;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.internal.Util;

/* JADX INFO: loaded from: classes4.dex */
public final class HttpHeaders {
    private static final Pattern a = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http/HttpHeaders;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http/HttpHeaders;-><clinit>()V");
            safedk_HttpHeaders_clinit_4574a7fd7271090ffdc328ddd03d20cc();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http/HttpHeaders;-><clinit>()V");
        }
    }

    static void safedk_HttpHeaders_clinit_4574a7fd7271090ffdc328ddd03d20cc() {
        a = Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");
    }

    private HttpHeaders() {
    }

    public static long contentLength(Response response) {
        return contentLength(response.headers());
    }

    public static long contentLength(Headers headers) {
        return a(headers.get("Content-Length"));
    }

    private static long a(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    public static boolean hasVaryAll(Response response) {
        return hasVaryAll(response.headers());
    }

    public static boolean hasVaryAll(Headers responseHeaders) {
        return varyFields(responseHeaders).contains(InterstitialTransitionScene.SCENE_WILDCARD);
    }

    public static Set<String> varyFields(Headers responseHeaders) {
        Set<String> setEmptySet = Collections.emptySet();
        int size = responseHeaders.size();
        for (int i = 0; i < size; i++) {
            if ("Vary".equalsIgnoreCase(responseHeaders.name(i))) {
                String strValue = responseHeaders.value(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                String[] strArrSplit = strValue.split(",");
                for (String str : strArrSplit) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    public static Headers varyHeaders(Response response) {
        return varyHeaders(response.networkResponse().request().headers(), response.headers());
    }

    public static Headers varyHeaders(Headers requestHeaders, Headers responseHeaders) {
        Set<String> setVaryFields = varyFields(responseHeaders);
        if (setVaryFields.isEmpty()) {
            return new Headers.Builder().build();
        }
        Headers.Builder builder = new Headers.Builder();
        int size = requestHeaders.size();
        for (int i = 0; i < size; i++) {
            String strName = requestHeaders.name(i);
            if (setVaryFields.contains(strName)) {
                builder.add(strName, requestHeaders.value(i));
            }
        }
        return builder.build();
    }

    public static List<Challenge> parseChallenges(Headers responseHeaders, String challengeHeader) {
        String strGroup;
        String strGroup2;
        ArrayList arrayList = new ArrayList();
        for (String str : responseHeaders.values(challengeHeader)) {
            int iIndexOf = str.indexOf(32);
            if (iIndexOf != -1) {
                String strSubstring = str.substring(0, iIndexOf);
                Matcher matcher = a.matcher(str);
                String str2 = null;
                String str3 = null;
                while (true) {
                    if (!matcher.find(iIndexOf)) {
                        strGroup = str2;
                        strGroup2 = str3;
                        break;
                    }
                    if (str.regionMatches(true, matcher.start(1), "realm", 0, 5)) {
                        strGroup = str2;
                        strGroup2 = matcher.group(3);
                    } else if (str.regionMatches(true, matcher.start(1), "charset", 0, 7)) {
                        strGroup = matcher.group(3);
                        strGroup2 = str3;
                    } else {
                        strGroup = str2;
                        strGroup2 = str3;
                    }
                    if (strGroup2 != null && strGroup != null) {
                        break;
                    }
                    iIndexOf = matcher.end();
                    str2 = strGroup;
                    str3 = strGroup2;
                }
                if (strGroup2 != null) {
                    Challenge challenge = new Challenge(strSubstring, strGroup2);
                    if (strGroup != null) {
                        if (strGroup.equalsIgnoreCase("UTF-8")) {
                            challenge = challenge.withCharset(Util.UTF_8);
                        }
                    }
                    arrayList.add(challenge);
                }
            }
        }
        return arrayList;
    }

    public static void receiveHeaders(CookieJar cookieJar, HttpUrl url, Headers headers) {
        if (cookieJar != CookieJar.NO_COOKIES) {
            List<Cookie> all = Cookie.parseAll(url, headers);
            if (!all.isEmpty()) {
                cookieJar.saveFromResponse(url, all);
            }
        }
    }

    public static boolean hasBody(Response response) {
        if (response.request().method().equals("HEAD")) {
            return false;
        }
        int iCode = response.code();
        if ((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) {
            return contentLength(response) != -1 || "chunked".equalsIgnoreCase(response.header("Transfer-Encoding"));
        }
        return true;
    }

    public static int skipUntil(String input, int pos, String characters) {
        while (pos < input.length() && characters.indexOf(input.charAt(pos)) == -1) {
            pos++;
        }
        return pos;
    }

    public static int skipWhitespace(String input, int pos) {
        char cCharAt;
        while (pos < input.length() && ((cCharAt = input.charAt(pos)) == ' ' || cCharAt == '\t')) {
            pos++;
        }
        return pos;
    }

    public static int parseSeconds(String value, int defaultValue) {
        try {
            long j = Long.parseLong(value);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            int defaultValue2 = (int) j;
            return defaultValue2;
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static boolean varyMatches(Response cachedResponse, Headers cachedRequest, Request newRequest) {
        for (String str : varyFields(cachedResponse.headers())) {
            if (!Util.equal(cachedRequest.values(str), newRequest.headers(str))) {
                return false;
            }
        }
        return true;
    }
}
