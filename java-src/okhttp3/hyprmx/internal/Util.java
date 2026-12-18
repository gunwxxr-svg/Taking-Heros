package okhttp3.hyprmx.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;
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
import javax.annotation.Nullable;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.MediaType;
import okhttp3.hyprmx.RequestBody;
import okhttp3.hyprmx.ResponseBody;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.Source;
import okio.hyprmx.Timeout;

/* JADX INFO: loaded from: classes.dex */
public final class Util {
    public static final byte[] EMPTY_BYTE_ARRAY = null;
    public static final RequestBody EMPTY_REQUEST = null;
    public static final ResponseBody EMPTY_RESPONSE = null;
    public static final String[] EMPTY_STRING_ARRAY = null;
    public static final Charset ISO_8859_1 = null;
    public static final Comparator<String> NATURAL_ORDER = null;
    public static final TimeZone UTC = null;
    public static final Charset UTF_8 = null;
    private static final ByteString a = null;
    private static final ByteString b = null;
    private static final ByteString c = null;
    private static final ByteString d = null;
    private static final ByteString e = null;
    private static final Charset f = null;
    private static final Charset g = null;
    private static final Charset h = null;
    private static final Charset i = null;
    private static final Pattern j = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/Util;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/Util;-><clinit>()V");
            safedk_Util_clinit_3eaab824ca7387dc185fa06fca6c76eb();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/Util;-><clinit>()V");
        }
    }

    public static void safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->clear()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->clear()V");
            p0.clear();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->clear()V");
        }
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

    public static Buffer safedk_Buffer_writeHexadecimalUnsignedLong_16d14496085b6c60917dcd633e177b4f(Buffer p0, long p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->writeHexadecimalUnsignedLong(J)Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->writeHexadecimalUnsignedLong(J)Lokio/hyprmx/Buffer;");
        Buffer bufferWriteHexadecimalUnsignedLong = p0.writeHexadecimalUnsignedLong(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->writeHexadecimalUnsignedLong(J)Lokio/hyprmx/Buffer;");
        return bufferWriteHexadecimalUnsignedLong;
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

    public static boolean safedk_BufferedSource_rangeEquals_efee04761a41bcce2dfd05e0df85716b(BufferedSource p0, long p1, ByteString p2) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->rangeEquals(JLokio/hyprmx/ByteString;)Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->rangeEquals(JLokio/hyprmx/ByteString;)Z");
        boolean zRangeEquals = p0.rangeEquals(p1, p2);
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->rangeEquals(JLokio/hyprmx/ByteString;)Z");
        return zRangeEquals;
    }

    public static void safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(BufferedSource p0, long p1) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->skip(J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->skip(J)V");
            p0.skip(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->skip(J)V");
        }
    }

    public static ByteString safedk_ByteString_decodeHex_c392dd3efb9d94debe3ca44238ea108f(String p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->decodeHex(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->decodeHex(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        ByteString byteStringDecodeHex = ByteString.decodeHex(p0);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->decodeHex(Ljava/lang/String;)Lokio/hyprmx/ByteString;");
        return byteStringDecodeHex;
    }

    public static int safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->size()I");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->size()I");
        int size = p0.size();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->size()I");
        return size;
    }

    public static long safedk_Source_read_38d840ddefa370fd4b1e307742abda26(Source p0, Buffer p1, long p2) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Source;->read(Lokio/hyprmx/Buffer;J)J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Source;->read(Lokio/hyprmx/Buffer;J)J");
        long j2 = p0.read(p1, p2);
        startTimeStats.stopMeasure("Lokio/hyprmx/Source;->read(Lokio/hyprmx/Buffer;J)J");
        return j2;
    }

    public static Timeout safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(Source p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Source;->timeout()Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Source;->timeout()Lokio/hyprmx/Timeout;");
        Timeout timeout = p0.timeout();
        startTimeStats.stopMeasure("Lokio/hyprmx/Source;->timeout()Lokio/hyprmx/Timeout;");
        return timeout;
    }

    public static Timeout safedk_Timeout_clearDeadline_559f766478e6496643f7638668eee21a(Timeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->clearDeadline()Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->clearDeadline()Lokio/hyprmx/Timeout;");
        Timeout timeoutClearDeadline = p0.clearDeadline();
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->clearDeadline()Lokio/hyprmx/Timeout;");
        return timeoutClearDeadline;
    }

    public static Timeout safedk_Timeout_deadlineNanoTime_02d155195ff47a55c3a1d59c766e35eb(Timeout p0, long p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->deadlineNanoTime(J)Lokio/hyprmx/Timeout;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->deadlineNanoTime(J)Lokio/hyprmx/Timeout;");
        Timeout timeoutDeadlineNanoTime = p0.deadlineNanoTime(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->deadlineNanoTime(J)Lokio/hyprmx/Timeout;");
        return timeoutDeadlineNanoTime;
    }

    public static long safedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41(Timeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->deadlineNanoTime()J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->deadlineNanoTime()J");
        long jDeadlineNanoTime = p0.deadlineNanoTime();
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->deadlineNanoTime()J");
        return jDeadlineNanoTime;
    }

    public static boolean safedk_Timeout_hasDeadline_9df01d46b11b4f86476c52a46e3eac37(Timeout p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Timeout;->hasDeadline()Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Timeout;->hasDeadline()Z");
        boolean zHasDeadline = p0.hasDeadline();
        startTimeStats.stopMeasure("Lokio/hyprmx/Timeout;->hasDeadline()Z");
        return zHasDeadline;
    }

    static void safedk_Util_clinit_3eaab824ca7387dc185fa06fca6c76eb() {
        EMPTY_BYTE_ARRAY = new byte[0];
        EMPTY_STRING_ARRAY = new String[0];
        EMPTY_RESPONSE = ResponseBody.create((MediaType) null, EMPTY_BYTE_ARRAY);
        EMPTY_REQUEST = RequestBody.create((MediaType) null, EMPTY_BYTE_ARRAY);
        a = safedk_ByteString_decodeHex_c392dd3efb9d94debe3ca44238ea108f("efbbbf");
        b = safedk_ByteString_decodeHex_c392dd3efb9d94debe3ca44238ea108f("feff");
        c = safedk_ByteString_decodeHex_c392dd3efb9d94debe3ca44238ea108f("fffe");
        d = safedk_ByteString_decodeHex_c392dd3efb9d94debe3ca44238ea108f("0000ffff");
        e = safedk_ByteString_decodeHex_c392dd3efb9d94debe3ca44238ea108f("ffff0000");
        UTF_8 = Charset.forName("UTF-8");
        ISO_8859_1 = Charset.forName("ISO-8859-1");
        f = Charset.forName("UTF-16BE");
        g = Charset.forName("UTF-16LE");
        h = Charset.forName("UTF-32BE");
        i = Charset.forName("UTF-32LE");
        UTC = TimeZone.getTimeZone("GMT");
        NATURAL_ORDER = new Comparator<String>() { // from class: okhttp3.hyprmx.internal.Util.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(String str, String str2) {
                return str.compareTo(str2);
            }
        };
        j = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    private Util() {
    }

    public static void checkOffsetAndCount(long arrayLength, long offset, long count) {
        if ((offset | count) < 0 || offset > arrayLength || arrayLength - offset < count) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static boolean equal(Object a2, Object b2) {
        return a2 == b2 || (a2 != null && a2.equals(b2));
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception e3) {
            }
        }
    }

    public static void closeQuietly(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e2) {
                if (!isAndroidGetsocknameError(e2)) {
                    throw e2;
                }
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception e4) {
            }
        }
    }

    public static void closeQuietly(ServerSocket serverSocket) {
        if (serverSocket != null) {
            try {
                serverSocket.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception e3) {
            }
        }
    }

    public static boolean discard(Source source, int timeout, TimeUnit timeUnit) {
        try {
            return skipAll(source, timeout, timeUnit);
        } catch (IOException e2) {
            return false;
        }
    }

    public static boolean skipAll(Source source, int duration, TimeUnit timeUnit) throws IOException {
        long jNanoTime = System.nanoTime();
        long jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41 = safedk_Timeout_hasDeadline_9df01d46b11b4f86476c52a46e3eac37(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source)) ? safedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source)) - jNanoTime : Long.MAX_VALUE;
        safedk_Timeout_deadlineNanoTime_02d155195ff47a55c3a1d59c766e35eb(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source), Math.min(jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41, timeUnit.toNanos(duration)) + jNanoTime);
        try {
            Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
            while (safedk_Source_read_38d840ddefa370fd4b1e307742abda26(source, bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
            }
            if (jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41 == Long.MAX_VALUE) {
                safedk_Timeout_clearDeadline_559f766478e6496643f7638668eee21a(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source));
            } else {
                safedk_Timeout_deadlineNanoTime_02d155195ff47a55c3a1d59c766e35eb(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source), jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41 + jNanoTime);
            }
            return true;
        } catch (InterruptedIOException e2) {
            if (jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41 == Long.MAX_VALUE) {
                safedk_Timeout_clearDeadline_559f766478e6496643f7638668eee21a(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source));
            } else {
                safedk_Timeout_deadlineNanoTime_02d155195ff47a55c3a1d59c766e35eb(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source), jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41 + jNanoTime);
            }
            return false;
        } catch (Throwable th) {
            if (jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41 == Long.MAX_VALUE) {
                safedk_Timeout_clearDeadline_559f766478e6496643f7638668eee21a(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source));
            } else {
                safedk_Timeout_deadlineNanoTime_02d155195ff47a55c3a1d59c766e35eb(safedk_Source_timeout_fe5a5b964ea29591f9bc0b32018e20de(source), jSafedk_Timeout_deadlineNanoTime_168fb84ed8d6bac63f5f7df5ed506e41 + jNanoTime);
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
        return new ThreadFactory() { // from class: okhttp3.hyprmx.internal.Util.2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, name);
                thread.setDaemon(daemon);
                return thread;
            }
        };
    }

    public static String[] intersect(Comparator<? super String> comparator, String[] first, String[] second) {
        ArrayList arrayList = new ArrayList();
        for (String str : first) {
            for (String str2 : second) {
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean nonEmptyIntersection(Comparator<String> comparator, String[] first, String[] second) {
        if (first == null || second == null || first.length == 0 || second.length == 0) {
            return false;
        }
        for (String str : first) {
            for (String str2 : second) {
                if (comparator.compare(str, str2) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String hostHeader(HttpUrl url, boolean includeDefaultPort) {
        String strHost;
        if (url.host().contains(":")) {
            strHost = Constants.RequestParameters.LEFT_BRACKETS + url.host() + Constants.RequestParameters.RIGHT_BRACKETS;
        } else {
            strHost = url.host();
        }
        return (includeDefaultPort || url.port() != HttpUrl.defaultPort(url.scheme())) ? strHost + ":" + url.port() : strHost;
    }

    public static String toHumanReadableAscii(String s) {
        int length = s.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = s.codePointAt(iCharCount);
            if (iCodePointAt > 31 && iCodePointAt < 127) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                safedk_Buffer_writeUtf8_bde1ed8853a9d678f9199366e65359db(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, s, 0, iCharCount);
                int iCharCount2 = iCharCount;
                while (iCharCount2 < length) {
                    int iCodePointAt2 = s.codePointAt(iCharCount2);
                    safedk_Buffer_writeUtf8CodePoint_a10c2e1d6a13df67a9665f6fa808867d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, (iCodePointAt2 <= 31 || iCodePointAt2 >= 127) ? 63 : iCodePointAt2);
                    iCharCount2 = Character.charCount(iCodePointAt2) + iCharCount2;
                }
                return safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
            }
        }
        return s;
    }

    public static boolean isAndroidGetsocknameError(AssertionError e2) {
        return (e2.getCause() == null || e2.getMessage() == null || !e2.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int indexOf(Comparator<String> comparator, String[] array, String value) {
        int length = array.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (comparator.compare(array[i2], value) == 0) {
                return i2;
            }
        }
        return -1;
    }

    public static String[] concat(String[] array, String value) {
        String[] strArr = new String[array.length + 1];
        System.arraycopy(array, 0, strArr, 0, array.length);
        strArr[strArr.length - 1] = value;
        return strArr;
    }

    public static int skipLeadingAsciiWhitespace(String input, int pos, int limit) {
        for (int limit2 = pos; limit2 < limit; limit2++) {
            switch (input.charAt(limit2)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    break;
                default:
                    return limit2;
            }
        }
        return limit;
    }

    public static int skipTrailingAsciiWhitespace(String input, int pos, int limit) {
        for (int i2 = limit - 1; i2 >= pos; i2--) {
            switch (input.charAt(i2)) {
                case '\t':
                case '\n':
                case '\f':
                case '\r':
                case ' ':
                    break;
                default:
                    return i2 + 1;
            }
        }
        return pos;
    }

    public static String trimSubstring(String string, int pos, int limit) {
        int iSkipLeadingAsciiWhitespace = skipLeadingAsciiWhitespace(string, pos, limit);
        return string.substring(iSkipLeadingAsciiWhitespace, skipTrailingAsciiWhitespace(string, iSkipLeadingAsciiWhitespace, limit));
    }

    public static int delimiterOffset(String input, int pos, int limit, String delimiters) {
        for (int limit2 = pos; limit2 < limit; limit2++) {
            if (delimiters.indexOf(input.charAt(limit2)) != -1) {
                return limit2;
            }
        }
        return limit;
    }

    public static int delimiterOffset(String input, int pos, int limit, char delimiter) {
        for (int limit2 = pos; limit2 < limit; limit2++) {
            if (input.charAt(limit2) == delimiter) {
                return limit2;
            }
        }
        return limit;
    }

    public static String canonicalizeHost(String host) {
        InetAddress inetAddressA;
        int i2 = 0;
        if (host.contains(":")) {
            if (host.startsWith(Constants.RequestParameters.LEFT_BRACKETS) && host.endsWith(Constants.RequestParameters.RIGHT_BRACKETS)) {
                inetAddressA = a(host, 1, host.length() - 1);
            } else {
                inetAddressA = a(host, 0, host.length());
            }
            if (inetAddressA == null) {
                return null;
            }
            byte[] address = inetAddressA.getAddress();
            if (address.length != 16) {
                throw new AssertionError("Invalid IPv6 address: '" + host + "'");
            }
            int i3 = -1;
            int i4 = 0;
            int i5 = 0;
            while (i4 < address.length) {
                int i6 = i4;
                while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                    i6 += 2;
                }
                int i7 = i6 - i4;
                if (i7 > i5 && i7 >= 4) {
                    i5 = i7;
                    i3 = i4;
                }
                i4 = i6 + 2;
            }
            Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
            while (i2 < address.length) {
                if (i2 == i3) {
                    safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, 58);
                    i2 += i5;
                    if (i2 == 16) {
                        safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, 58);
                    }
                } else {
                    if (i2 > 0) {
                        safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, 58);
                    }
                    safedk_Buffer_writeHexadecimalUnsignedLong_16d14496085b6c60917dcd633e177b4f(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740, ((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                    i2 += 2;
                }
            }
            return safedk_Buffer_readUtf8_ebf7e1e3b8df1ca89b8ea20129245e82(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
        }
        try {
            String lowerCase = IDN.toASCII(host).toLowerCase(Locale.US);
            if (lowerCase.isEmpty() || a(lowerCase)) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException e2) {
            return null;
        }
    }

    private static boolean a(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return true;
            }
            if (" #%/:?@[\\]".indexOf(cCharAt) != -1) {
                return true;
            }
        }
        return false;
    }

    public static int indexOfControlOrNonAscii(String input) {
        int i2 = 0;
        int length = input.length();
        while (i2 < length) {
            char cCharAt = input.charAt(i2);
            if (cCharAt > 31 && cCharAt < 127) {
                i2++;
            } else {
                return i2;
            }
        }
        return -1;
    }

    public static boolean verifyAsIpAddress(String host) {
        return j.matcher(host).matches();
    }

    public static String format(String format, Object... args) {
        return String.format(Locale.US, format, args);
    }

    public static Charset bomAwareCharset(BufferedSource source, Charset charset) throws IOException {
        if (safedk_BufferedSource_rangeEquals_efee04761a41bcce2dfd05e0df85716b(source, 0L, a)) {
            safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(source, safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(a));
            Charset charset2 = UTF_8;
            return charset2;
        }
        if (safedk_BufferedSource_rangeEquals_efee04761a41bcce2dfd05e0df85716b(source, 0L, b)) {
            safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(source, safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(b));
            Charset charset3 = f;
            return charset3;
        }
        if (safedk_BufferedSource_rangeEquals_efee04761a41bcce2dfd05e0df85716b(source, 0L, c)) {
            safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(source, safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(c));
            Charset charset4 = g;
            return charset4;
        }
        if (safedk_BufferedSource_rangeEquals_efee04761a41bcce2dfd05e0df85716b(source, 0L, d)) {
            safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(source, safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(d));
            Charset charset5 = h;
            return charset5;
        }
        if (safedk_BufferedSource_rangeEquals_efee04761a41bcce2dfd05e0df85716b(source, 0L, e)) {
            safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(source, safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(e));
            Charset charset6 = i;
            return charset6;
        }
        return charset;
    }

    public static int checkDuration(String name, long duration, TimeUnit unit) {
        if (duration < 0) {
            throw new IllegalArgumentException(name + " < 0");
        }
        if (unit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = unit.toMillis(duration);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(name + " too large.");
        }
        if (millis != 0 || duration <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(name + " too small.");
    }

    public static AssertionError assertionError(String message, Exception e2) {
        return (AssertionError) new AssertionError(message).initCause(e2);
    }

    public static int decodeHexDigit(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'a' && c2 <= 'f') {
            return (c2 - 'a') + 10;
        }
        if (c2 < 'A' || c2 > 'F') {
            return -1;
        }
        return (c2 - 'A') + 10;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0046  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051 A[LOOP:1: B:28:0x0044->B:31:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7 A[LOOP:2: B:35:0x0064->B:62:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:93:0x00bf A[EDGE_INSN: B:93:0x00bf->B:69:0x00bf BREAK  A[LOOP:1: B:28:0x0044->B:31:0x0051], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x00a5 A[SYNTHETIC] */
    @Nullable
    private static InetAddress a(String str, int i2, int i3) {
        boolean z;
        int i4;
        int i5;
        char cCharAt;
        int i6;
        int i7;
        int i8;
        int iDecodeHexDigit;
        byte[] bArr = new byte[16];
        int i9 = 0;
        int i10 = -1;
        int i11 = -1;
        int i12 = i2;
        while (i12 < i3) {
            if (i9 == 16) {
                return null;
            }
            if (i12 + 2 <= i3 && str.regionMatches(i12, "::", 0, 2)) {
                if (i10 != -1) {
                    return null;
                }
                i11 = i12 + 2;
                int i13 = i9 + 2;
                if (i11 == i3) {
                    i10 = i13;
                    i9 = i13;
                    break;
                }
                i10 = i13;
                i9 = i13;
                i6 = 0;
                i7 = i11;
                while (i7 < i3) {
                    iDecodeHexDigit = decodeHexDigit(str.charAt(i7));
                    if (iDecodeHexDigit != -1) {
                        break;
                        break;
                    }
                    i6 = (i6 << 4) + iDecodeHexDigit;
                    i7++;
                }
                i8 = i7 - i11;
                if (i8 != 0) {
                }
                return null;
            }
            if (i9 == 0) {
                i11 = i12;
            } else if (str.regionMatches(i12, ":", 0, 1)) {
                i11 = i12 + 1;
            } else {
                if (str.regionMatches(i12, ".", 0, 1)) {
                    int i14 = i9 - 2;
                    int i15 = i14;
                    loop2: while (true) {
                        if (i11 < i3) {
                            if (i15 == 16) {
                                z = false;
                                break;
                            }
                            if (i15 != i14) {
                                if (str.charAt(i11) != '.') {
                                    z = false;
                                    break;
                                }
                                i11++;
                                i4 = 0;
                                i5 = i11;
                                while (i5 < i3) {
                                    cCharAt = str.charAt(i5);
                                    if (cCharAt >= '0') {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                if (i5 - i11 == 0) {
                                    z = false;
                                    break;
                                }
                                bArr[i15] = (byte) i4;
                                i11 = i5;
                                i15++;
                            } else {
                                i4 = 0;
                                i5 = i11;
                                while (i5 < i3) {
                                    cCharAt = str.charAt(i5);
                                    if (cCharAt >= '0' && cCharAt <= '9') {
                                        if (i4 == 0 && i11 != i5) {
                                            z = false;
                                            break loop2;
                                        }
                                        i4 = ((i4 * 10) + cCharAt) - 48;
                                        if (i4 > 255) {
                                            z = false;
                                            break loop2;
                                        }
                                        i5++;
                                    } else {
                                        break;
                                    }
                                }
                                if (i5 - i11 == 0) {
                                    z = false;
                                    break;
                                }
                                bArr[i15] = (byte) i4;
                                i11 = i5;
                                i15++;
                            }
                        } else {
                            if (i15 == i14 + 4) {
                                z = true;
                                break;
                            }
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        return null;
                    }
                    i9 += 2;
                    break;
                }
                return null;
            }
            i6 = 0;
            i7 = i11;
            while (i7 < i3) {
                iDecodeHexDigit = decodeHexDigit(str.charAt(i7));
                if (iDecodeHexDigit != -1) {
                    break;
                }
                i6 = (i6 << 4) + iDecodeHexDigit;
                i7++;
            }
            i8 = i7 - i11;
            if (i8 != 0 || i8 > 4) {
                return null;
            }
            int i16 = i9 + 1;
            bArr[i9] = (byte) ((i6 >>> 8) & 255);
            i9 = i16 + 1;
            bArr[i16] = (byte) (i6 & 255);
            i12 = i7;
        }
        if (i9 != 16) {
            if (i10 == -1) {
                return null;
            }
            System.arraycopy(bArr, i10, bArr, 16 - (i9 - i10), i9 - i10);
            Arrays.fill(bArr, i10, (16 - i9) + i10, (byte) 0);
        }
        try {
            return InetAddress.getByAddress(bArr);
        } catch (UnknownHostException e2) {
            throw new AssertionError();
        }
    }
}
