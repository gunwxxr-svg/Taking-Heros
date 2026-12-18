package okhttp3.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes2.dex */
public final class Util {
    public static final byte[] EMPTY_BYTE_ARRAY = null;
    public static final RequestBody EMPTY_REQUEST = null;
    public static final ResponseBody EMPTY_RESPONSE = null;
    public static final String[] EMPTY_STRING_ARRAY = null;
    public static final Comparator<String> NATURAL_ORDER = null;
    public static final TimeZone UTC = null;
    private static final Charset UTF_16_BE = null;
    private static final ByteString UTF_16_BE_BOM = null;
    private static final Charset UTF_16_LE = null;
    private static final ByteString UTF_16_LE_BOM = null;
    private static final Charset UTF_32_BE = null;
    private static final ByteString UTF_32_BE_BOM = null;
    private static final Charset UTF_32_LE = null;
    private static final ByteString UTF_32_LE_BOM = null;
    public static final Charset UTF_8 = null;
    private static final ByteString UTF_8_BOM = null;
    private static final Pattern VERIFY_AS_IP_ADDRESS = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/Util;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/Util;-><clinit>()V");
            safedk_Util_clinit_8588b65d80e2f871ad3060c2ff6ff71f();
            startTimeStats.stopMeasure("Lokhttp3/internal/Util;-><clinit>()V");
        }
    }

    public static void safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->clear()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->clear()V");
            p0.clear();
            startTimeStats.stopMeasure("Lokio/Buffer;->clear()V");
        }
    }

    public static Buffer safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465() {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;-><init>()V");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;-><init>()V");
        Buffer buffer = new Buffer();
        startTimeStats.stopMeasure("Lokio/Buffer;-><init>()V");
        return buffer;
    }

    public static String safedk_Buffer_readUtf8_2e00d7b42ceb6a69503235f3c8eb0f8c(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        String utf8 = p0.readUtf8();
        startTimeStats.stopMeasure("Lokio/Buffer;->readUtf8()Ljava/lang/String;");
        return utf8;
    }

    public static Buffer safedk_Buffer_writeUtf8CodePoint_a6fbcefdcd795817e55f048e805c1572(Buffer p0, int p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeUtf8CodePoint(I)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeUtf8CodePoint(I)Lokio/Buffer;");
        Buffer bufferWriteUtf8CodePoint = p0.writeUtf8CodePoint(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeUtf8CodePoint(I)Lokio/Buffer;");
        return bufferWriteUtf8CodePoint;
    }

    public static Buffer safedk_Buffer_writeUtf8_158d501b719c5ab8a0b9f5969af10475(Buffer p0, String p1, int p2, int p3) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;");
        Buffer bufferWriteUtf8 = p0.writeUtf8(p1, p2, p3);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeUtf8(Ljava/lang/String;II)Lokio/Buffer;");
        return bufferWriteUtf8;
    }

    public static boolean safedk_BufferedSource_rangeEquals_96e24b4e1e193843eabf4a622dd6c7d8(BufferedSource p0, long p1, ByteString p2) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->rangeEquals(JLokio/ByteString;)Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->rangeEquals(JLokio/ByteString;)Z");
        boolean zRangeEquals = p0.rangeEquals(p1, p2);
        startTimeStats.stopMeasure("Lokio/BufferedSource;->rangeEquals(JLokio/ByteString;)Z");
        return zRangeEquals;
    }

    public static void safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(BufferedSource p0, long p1) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->skip(J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->skip(J)V");
            p0.skip(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->skip(J)V");
        }
    }

    public static ByteString safedk_ByteString_decodeHex_fe0af89ae0df2383ebde746aeeb737bb(String p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->decodeHex(Ljava/lang/String;)Lokio/ByteString;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->decodeHex(Ljava/lang/String;)Lokio/ByteString;");
        ByteString byteStringDecodeHex = ByteString.decodeHex(p0);
        startTimeStats.stopMeasure("Lokio/ByteString;->decodeHex(Ljava/lang/String;)Lokio/ByteString;");
        return byteStringDecodeHex;
    }

    public static int safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->size()I");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->size()I");
        int size = p0.size();
        startTimeStats.stopMeasure("Lokio/ByteString;->size()I");
        return size;
    }

    public static long safedk_Source_read_92ea302c031e5d777e04a139f02c8068(Source p0, Buffer p1, long p2) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/Source;->read(Lokio/Buffer;J)J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Source;->read(Lokio/Buffer;J)J");
        long j = p0.read(p1, p2);
        startTimeStats.stopMeasure("Lokio/Source;->read(Lokio/Buffer;J)J");
        return j;
    }

    public static Timeout safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(Source p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Source;->timeout()Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Source;->timeout()Lokio/Timeout;");
        Timeout timeout = p0.timeout();
        startTimeStats.stopMeasure("Lokio/Source;->timeout()Lokio/Timeout;");
        return timeout;
    }

    public static Timeout safedk_Timeout_clearDeadline_12cabcbdd0e589fc8064c9dee102113b(Timeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->clearDeadline()Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->clearDeadline()Lokio/Timeout;");
        Timeout timeoutClearDeadline = p0.clearDeadline();
        startTimeStats.stopMeasure("Lokio/Timeout;->clearDeadline()Lokio/Timeout;");
        return timeoutClearDeadline;
    }

    public static long safedk_Timeout_deadlineNanoTime_bfcc20aed6d0c9b5e141964430e77fcd(Timeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->deadlineNanoTime()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->deadlineNanoTime()J");
        long jDeadlineNanoTime = p0.deadlineNanoTime();
        startTimeStats.stopMeasure("Lokio/Timeout;->deadlineNanoTime()J");
        return jDeadlineNanoTime;
    }

    public static Timeout safedk_Timeout_deadlineNanoTime_df90484c01dec241123d3b016bd42715(Timeout p0, long p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->deadlineNanoTime(J)Lokio/Timeout;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->deadlineNanoTime(J)Lokio/Timeout;");
        Timeout timeoutDeadlineNanoTime = p0.deadlineNanoTime(p1);
        startTimeStats.stopMeasure("Lokio/Timeout;->deadlineNanoTime(J)Lokio/Timeout;");
        return timeoutDeadlineNanoTime;
    }

    public static boolean safedk_Timeout_hasDeadline_d646a184820bca33e8b6ab92d2c437e5(Timeout p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Timeout;->hasDeadline()Z");
        if (!DexBridge.isSDKEnabled("okio")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Timeout;->hasDeadline()Z");
        boolean zHasDeadline = p0.hasDeadline();
        startTimeStats.stopMeasure("Lokio/Timeout;->hasDeadline()Z");
        return zHasDeadline;
    }

    static void safedk_Util_clinit_8588b65d80e2f871ad3060c2ff6ff71f() {
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY_STRING_ARRAY = new String[0];
        EMPTY_RESPONSE = ResponseBody.create((MediaType) null, EMPTY_BYTE_ARRAY);
        EMPTY_REQUEST = RequestBody.create((MediaType) null, EMPTY_BYTE_ARRAY);
        UTF_8_BOM = safedk_ByteString_decodeHex_fe0af89ae0df2383ebde746aeeb737bb("efbbbf");
        UTF_16_BE_BOM = safedk_ByteString_decodeHex_fe0af89ae0df2383ebde746aeeb737bb("feff");
        UTF_16_LE_BOM = safedk_ByteString_decodeHex_fe0af89ae0df2383ebde746aeeb737bb("fffe");
        UTF_32_BE_BOM = safedk_ByteString_decodeHex_fe0af89ae0df2383ebde746aeeb737bb("0000ffff");
        UTF_32_LE_BOM = safedk_ByteString_decodeHex_fe0af89ae0df2383ebde746aeeb737bb("ffff0000");
        UTF_8 = Charset.forName("UTF-8");
        UTF_16_BE = Charset.forName("UTF-16BE");
        UTF_16_LE = Charset.forName("UTF-16LE");
        UTF_32_BE = Charset.forName("UTF-32BE");
        UTF_32_LE = Charset.forName("UTF-32LE");
        UTC = TimeZone.getTimeZone("GMT");
        NATURAL_ORDER = new Comparator<String>() { // from class: okhttp3.internal.Util.1
            @Override // java.util.Comparator
            public int compare(String a, String b) {
                return a.compareTo(b);
            }
        };
        VERIFY_AS_IP_ADDRESS = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    private Util() {
    }

    public static void checkOffsetAndCount(long arrayLength, long offset, long count) {
        if ((offset | count) < 0 || offset > arrayLength || arrayLength - offset < count) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static boolean equal(Object a, Object b) {
        return a == b || (a != null && a.equals(b));
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException rethrown) {
                throw rethrown;
            } catch (Exception e) {
            }
        }
    }

    public static void closeQuietly(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!isAndroidGetsocknameError(e)) {
                    throw e;
                }
            } catch (RuntimeException rethrown) {
                throw rethrown;
            } catch (Exception e2) {
            }
        }
    }

    public static void closeQuietly(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException rethrown) {
                throw rethrown;
            } catch (Exception e) {
            }
        }
    }

    public static boolean discard(Source source, int timeout, TimeUnit timeUnit) {
        try {
            return skipAll(source, timeout, timeUnit);
        } catch (IOException e) {
            return false;
        }
    }

    public static boolean skipAll(Source source, int duration, TimeUnit timeUnit) throws IOException {
        long now = System.nanoTime();
        long originalDuration = safedk_Timeout_hasDeadline_d646a184820bca33e8b6ab92d2c437e5(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source)) ? safedk_Timeout_deadlineNanoTime_bfcc20aed6d0c9b5e141964430e77fcd(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source)) - now : Long.MAX_VALUE;
        safedk_Timeout_deadlineNanoTime_df90484c01dec241123d3b016bd42715(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source), Math.min(originalDuration, timeUnit.toNanos(duration)) + now);
        try {
            Buffer skipBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
            while (safedk_Source_read_92ea302c031e5d777e04a139f02c8068(source, skipBuffer, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(skipBuffer);
            }
            if (originalDuration == Long.MAX_VALUE) {
                safedk_Timeout_clearDeadline_12cabcbdd0e589fc8064c9dee102113b(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source));
            } else {
                safedk_Timeout_deadlineNanoTime_df90484c01dec241123d3b016bd42715(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source), now + originalDuration);
            }
            return true;
        } catch (InterruptedIOException e) {
            if (originalDuration == Long.MAX_VALUE) {
                safedk_Timeout_clearDeadline_12cabcbdd0e589fc8064c9dee102113b(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source));
            } else {
                safedk_Timeout_deadlineNanoTime_df90484c01dec241123d3b016bd42715(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source), now + originalDuration);
            }
            return false;
        } catch (Throwable th) {
            if (originalDuration == Long.MAX_VALUE) {
                safedk_Timeout_clearDeadline_12cabcbdd0e589fc8064c9dee102113b(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source));
            } else {
                safedk_Timeout_deadlineNanoTime_df90484c01dec241123d3b016bd42715(safedk_Source_timeout_2f17a88b19dd1d7f0973566919975c5d(source), now + originalDuration);
            }
            throw th;
        }
    }

    public static <T> List<T> immutableList(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <T> List<T> immutableList(T... elements) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) elements.clone()));
    }

    public static ThreadFactory threadFactory(final String name, final boolean daemon) {
        return new ThreadFactory() { // from class: okhttp3.internal.Util.2
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread result = new Thread(runnable, name);
                result.setDaemon(daemon);
                return result;
            }
        };
    }

    public static String[] intersect(Comparator<? super String> comparator, String[] first, String[] second) {
        List<String> result = new ArrayList<>();
        for (String a : first) {
            for (String b : second) {
                if (comparator.compare(a, b) == 0) {
                    result.add(a);
                    break;
                }
            }
        }
        return (String[]) result.toArray(new String[result.size()]);
    }

    public static boolean nonEmptyIntersection(Comparator<String> comparator, String[] first, String[] second) {
        if (first == null || second == null || first.length == 0 || second.length == 0) {
            return false;
        }
        for (String a : first) {
            for (String b : second) {
                if (comparator.compare(a, b) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String hostHeader(HttpUrl url, boolean includeDefaultPort) {
        String host;
        if (url.host().contains(":")) {
            host = Constants.RequestParameters.LEFT_BRACKETS + url.host() + Constants.RequestParameters.RIGHT_BRACKETS;
        } else {
            host = url.host();
        }
        if (!includeDefaultPort && url.port() == HttpUrl.defaultPort(url.scheme())) {
            return host;
        }
        return host + ":" + url.port();
    }

    public static String toHumanReadableAscii(String s) {
        int i = 0;
        int length = s.length();
        while (i < length) {
            int c = s.codePointAt(i);
            if (c > 31 && c < 127) {
                i += Character.charCount(c);
            } else {
                Buffer buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
                safedk_Buffer_writeUtf8_158d501b719c5ab8a0b9f5969af10475(buffer, s, 0, i);
                int j = i;
                while (j < length) {
                    int c2 = s.codePointAt(j);
                    safedk_Buffer_writeUtf8CodePoint_a6fbcefdcd795817e55f048e805c1572(buffer, (c2 <= 31 || c2 >= 127) ? 63 : c2);
                    j += Character.charCount(c2);
                }
                return safedk_Buffer_readUtf8_2e00d7b42ceb6a69503235f3c8eb0f8c(buffer);
            }
        }
        return s;
    }

    public static boolean isAndroidGetsocknameError(AssertionError e) {
        return (e.getCause() == null || e.getMessage() == null || !e.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int indexOf(Comparator<String> comparator, String[] array, String value) {
        int size = array.length;
        for (int i = 0; i < size; i++) {
            if (comparator.compare(array[i], value) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static String[] concat(String[] array, String value) {
        String[] result = new String[array.length + 1];
        System.arraycopy(array, 0, result, 0, array.length);
        result[result.length - 1] = value;
        return result;
    }

    public static int skipLeadingAsciiWhitespace(String input, int pos, int limit) {
        for (int i = pos; i < limit; i++) {
            switch (input.charAt(i)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    break;
                default:
                    return i;
            }
        }
        return limit;
    }

    public static int skipTrailingAsciiWhitespace(String input, int pos, int limit) {
        for (int i = limit - 1; i >= pos; i--) {
            switch (input.charAt(i)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    break;
                default:
                    return i + 1;
            }
        }
        return pos;
    }

    public static String trimSubstring(String string, int pos, int limit) {
        int start = skipLeadingAsciiWhitespace(string, pos, limit);
        int end = skipTrailingAsciiWhitespace(string, start, limit);
        return string.substring(start, end);
    }

    public static int delimiterOffset(String input, int pos, int limit, String delimiters) {
        for (int i = pos; i < limit; i++) {
            if (delimiters.indexOf(input.charAt(i)) != -1) {
                return i;
            }
        }
        return limit;
    }

    public static int delimiterOffset(String input, int pos, int limit, char delimiter) {
        for (int i = pos; i < limit; i++) {
            if (input.charAt(i) == delimiter) {
                return i;
            }
        }
        return limit;
    }

    public static String domainToAscii(String input) {
        try {
            String result = IDN.toASCII(input).toLowerCase(Locale.US);
            if (result.isEmpty() || containsInvalidHostnameAsciiCodes(result)) {
                return null;
            }
            return result;
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static boolean containsInvalidHostnameAsciiCodes(String hostnameAscii) {
        for (int i = 0; i < hostnameAscii.length(); i++) {
            char c = hostnameAscii.charAt(i);
            if (c <= 31 || c >= 127 || " #%/:?@[\\]".indexOf(c) != -1) {
                return true;
            }
        }
        return false;
    }

    public static int indexOfControlOrNonAscii(String input) {
        int i = 0;
        int length = input.length();
        while (i < length) {
            char c = input.charAt(i);
            if (c > 31 && c < 127) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    public static boolean verifyAsIpAddress(String host) {
        return VERIFY_AS_IP_ADDRESS.matcher(host).matches();
    }

    public static String format(String format, Object... args) {
        return String.format(Locale.US, format, args);
    }

    public static Charset bomAwareCharset(BufferedSource source, Charset charset) throws IOException {
        if (safedk_BufferedSource_rangeEquals_96e24b4e1e193843eabf4a622dd6c7d8(source, 0L, UTF_8_BOM)) {
            safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(source, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(UTF_8_BOM));
            Charset charset2 = UTF_8;
            return charset2;
        }
        if (safedk_BufferedSource_rangeEquals_96e24b4e1e193843eabf4a622dd6c7d8(source, 0L, UTF_16_BE_BOM)) {
            safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(source, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(UTF_16_BE_BOM));
            Charset charset3 = UTF_16_BE;
            return charset3;
        }
        if (safedk_BufferedSource_rangeEquals_96e24b4e1e193843eabf4a622dd6c7d8(source, 0L, UTF_16_LE_BOM)) {
            safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(source, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(UTF_16_LE_BOM));
            Charset charset4 = UTF_16_LE;
            return charset4;
        }
        if (safedk_BufferedSource_rangeEquals_96e24b4e1e193843eabf4a622dd6c7d8(source, 0L, UTF_32_BE_BOM)) {
            safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(source, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(UTF_32_BE_BOM));
            Charset charset5 = UTF_32_BE;
            return charset5;
        }
        if (safedk_BufferedSource_rangeEquals_96e24b4e1e193843eabf4a622dd6c7d8(source, 0L, UTF_32_LE_BOM)) {
            safedk_BufferedSource_skip_3d032452306969b3d0f9ff23e3239555(source, safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(UTF_32_LE_BOM));
            Charset charset6 = UTF_32_LE;
            return charset6;
        }
        return charset;
    }
}
