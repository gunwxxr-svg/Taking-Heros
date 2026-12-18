package okhttp3.hyprmx.internal.http2;

import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.logger.ServerLogger;
import com.mopub.common.Constants;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSource;
import okio.hyprmx.ByteString;
import okio.hyprmx.Okio;
import okio.hyprmx.Source;

/* JADX INFO: loaded from: classes3.dex */
final class a {
    static final Header[] a = null;
    static final Map<ByteString, Integer> b = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/internal/http2/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/internal/http2/a;-><clinit>()V");
            safedk_a_clinit_869292c571f79f16d34cd9a33e3b71c1();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/internal/http2/a;-><clinit>()V");
        }
    }

    public static byte safedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb(ByteString p0, int p1) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->getByte(I)B");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->getByte(I)B");
        byte b2 = p0.getByte(p1);
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->getByte(I)B");
        return b2;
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

    public static String safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(ByteString p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
    }

    static void safedk_a_clinit_869292c571f79f16d34cd9a33e3b71c1() {
        a = new Header[]{new Header(Header.TARGET_AUTHORITY, ""), new Header(Header.TARGET_METHOD, Values.GET), new Header(Header.TARGET_METHOD, Values.POST), new Header(Header.TARGET_PATH, "/"), new Header(Header.TARGET_PATH, "/index.html"), new Header(Header.TARGET_SCHEME, Constants.HTTP), new Header(Header.TARGET_SCHEME, "https"), new Header(Header.RESPONSE_STATUS, "200"), new Header(Header.RESPONSE_STATUS, "204"), new Header(Header.RESPONSE_STATUS, "206"), new Header(Header.RESPONSE_STATUS, "304"), new Header(Header.RESPONSE_STATUS, "400"), new Header(Header.RESPONSE_STATUS, "404"), new Header(Header.RESPONSE_STATUS, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header(IronSourceSegment.AGE, ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header(SchemaSymbols.ATTVAL_DATE, ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header(NetworkStatsEvent.a, ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header(i.LOCATION, ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header(ServerLogger.NAME, ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        for (int i = 0; i < a.length; i++) {
            if (!linkedHashMap.containsKey(a[i].name)) {
                linkedHashMap.put(a[i].name, Integer.valueOf(i));
            }
        }
        b = Collections.unmodifiableMap(linkedHashMap);
    }

    /* JADX INFO: renamed from: okhttp3.hyprmx.internal.http2.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C0325a {
        final List<Header> a;
        final BufferedSource b;
        final int c;
        int d;
        Header[] e;
        int f;
        int g;
        int h;

        public static byte[] safedk_BufferedSource_readByteArray_d28b10838b8521824c6e689379377b78(BufferedSource p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByteArray(J)[B");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (byte[]) DexBridge.generateEmptyObject("[B");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByteArray(J)[B");
            byte[] byteArray = p0.readByteArray(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByteArray(J)[B");
            return byteArray;
        }

        public static ByteString safedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b(BufferedSource p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
            ByteString byteString = p0.readByteString(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByteString(J)Lokio/hyprmx/ByteString;");
            return byteString;
        }

        public static byte safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(BufferedSource p0) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->readByte()B");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return (byte) 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->readByte()B");
            byte b = p0.readByte();
            startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->readByte()B");
            return b;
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

        public static BufferedSource safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(Source p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/hyprmx/Okio;->buffer(Lokio/hyprmx/Source;)Lokio/hyprmx/BufferedSource;");
            return bufferedSourceBuffer;
        }

        C0325a(Source source) {
            this(source, (byte) 0);
        }

        private C0325a(Source source, byte b) {
            this.a = new ArrayList();
            this.e = new Header[8];
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            this.c = 4096;
            this.d = 4096;
            this.b = safedk_Okio_buffer_449dd847d996df27084aaefef31ab389(source);
        }

        final void a() {
            if (this.d < this.h) {
                if (this.d == 0) {
                    c();
                } else {
                    d(this.h - this.d);
                }
            }
        }

        private void c() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        private int d(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    if (length < this.f || i <= 0) {
                        break;
                    }
                    i -= this.e[length].a;
                    this.h -= this.e[length].a;
                    this.g--;
                    i2++;
                }
                System.arraycopy(this.e, this.f + 1, this.e, this.f + 1 + i2, this.g);
                this.f += i2;
            }
            return i2;
        }

        final int a(int i) {
            return this.f + 1 + i;
        }

        final ByteString b(int i) {
            return c(i) ? a.a[i].name : this.e[a(i - a.a.length)].name;
        }

        static boolean c(int i) {
            return i >= 0 && i <= a.a.length + (-1);
        }

        final void a(Header header) {
            this.a.add(header);
            int i = header.a;
            if (i > this.d) {
                c();
                return;
            }
            d((this.h + i) - this.d);
            if (this.g + 1 > this.e.length) {
                Header[] headerArr = new Header[this.e.length * 2];
                System.arraycopy(this.e, 0, headerArr, this.e.length, this.e.length);
                this.f = this.e.length - 1;
                this.e = headerArr;
            }
            int i2 = this.f;
            this.f = i2 - 1;
            this.e[i2] = header;
            this.g++;
            this.h = i + this.h;
        }

        private int d() throws IOException {
            return safedk_BufferedSource_readByte_84e92be3b5708a25a09318cc21754f31(this.b) & 255;
        }

        final int a(int i, int i2) throws IOException {
            int i3 = i & i2;
            if (i3 >= i2) {
                int i4 = 0;
                while (true) {
                    int iD = d();
                    if ((iD & 128) != 0) {
                        i2 += (iD & 127) << i4;
                        i4 += 7;
                    } else {
                        return (iD << i4) + i2;
                    }
                }
            } else {
                return i3;
            }
        }

        final ByteString b() throws IOException {
            int iD = d();
            boolean z = (iD & 128) == 128;
            int iA = a(iD, 127);
            if (!z) {
                return safedk_BufferedSource_readByteString_d5ddbc4449e601aa5d95bab2ef11660b(this.b, iA);
            }
            d dVarA = d.a();
            byte[] bArrSafedk_BufferedSource_readByteArray_d28b10838b8521824c6e689379377b78 = safedk_BufferedSource_readByteArray_d28b10838b8521824c6e689379377b78(this.b, iA);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            d.a aVar = dVarA.a;
            int i = 0;
            int i2 = 0;
            for (byte b : bArrSafedk_BufferedSource_readByteArray_d28b10838b8521824c6e689379377b78) {
                i2 = (i2 << 8) | (b & 255);
                i += 8;
                while (i >= 8) {
                    aVar = aVar.a[(i2 >>> (i - 8)) & 255];
                    if (aVar.a == null) {
                        byteArrayOutputStream.write(aVar.b);
                        i -= aVar.c;
                        aVar = dVarA.a;
                    } else {
                        i -= 8;
                    }
                }
            }
            while (i > 0) {
                d.a aVar2 = aVar.a[(i2 << (8 - i)) & 255];
                if (aVar2.a != null || aVar2.c > i) {
                    break;
                }
                byteArrayOutputStream.write(aVar2.b);
                i -= aVar2.c;
                aVar = dVarA.a;
            }
            return safedk_ByteString_of_70df1b1975001f5c5611354fa69a4440(byteArrayOutputStream.toByteArray());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class b {
        int a;
        int b;
        Header[] c;
        int d;
        int e;
        int f;
        private final Buffer g;
        private final boolean h;
        private int i;
        private boolean j;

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

        public static ByteString safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(Buffer p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
            ByteString byteString = p0.readByteString();
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->readByteString()Lokio/hyprmx/ByteString;");
            return byteString;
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

        public static Buffer safedk_Buffer_write_8078225e0bdcdcd93e71fa5a03d7e198(Buffer p0, ByteString p1) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
            Buffer bufferWrite = p0.write(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->write(Lokio/hyprmx/ByteString;)Lokio/hyprmx/Buffer;");
            return bufferWrite;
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

        public static boolean safedk_ByteString_startsWith_dfd091fae6f71d42d6804c9fb0fb3481(ByteString p0, ByteString p1) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->startsWith(Lokio/hyprmx/ByteString;)Z");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->startsWith(Lokio/hyprmx/ByteString;)Z");
            boolean zStartsWith = p0.startsWith(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->startsWith(Lokio/hyprmx/ByteString;)Z");
            return zStartsWith;
        }

        public static ByteString safedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6(ByteString p0) {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ByteString;->toAsciiLowercase()Lokio/hyprmx/ByteString;");
            if (!DexBridge.isSDKEnabled("com.hyprmx")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ByteString;->toAsciiLowercase()Lokio/hyprmx/ByteString;");
            ByteString asciiLowercase = p0.toAsciiLowercase();
            startTimeStats.stopMeasure("Lokio/hyprmx/ByteString;->toAsciiLowercase()Lokio/hyprmx/ByteString;");
            return asciiLowercase;
        }

        b(Buffer buffer) {
            this(buffer, (byte) 0);
        }

        private b(Buffer buffer, byte b) {
            this.i = Integer.MAX_VALUE;
            this.c = new Header[8];
            this.d = this.c.length - 1;
            this.e = 0;
            this.f = 0;
            this.a = 4096;
            this.b = 4096;
            this.h = true;
            this.g = buffer;
        }

        private void a() {
            Arrays.fill(this.c, (Object) null);
            this.d = this.c.length - 1;
            this.e = 0;
            this.f = 0;
        }

        private int b(int i) {
            int i2 = 0;
            if (i > 0) {
                int length = this.c.length;
                while (true) {
                    length--;
                    if (length < this.d || i <= 0) {
                        break;
                    }
                    i -= this.c[length].a;
                    this.f -= this.c[length].a;
                    this.e--;
                    i2++;
                }
                System.arraycopy(this.c, this.d + 1, this.c, this.d + 1 + i2, this.e);
                Arrays.fill(this.c, this.d + 1, this.d + 1 + i2, (Object) null);
                this.d += i2;
            }
            return i2;
        }

        private void a(Header header) {
            int i = header.a;
            if (i > this.b) {
                a();
                return;
            }
            b((this.f + i) - this.b);
            if (this.e + 1 > this.c.length) {
                Header[] headerArr = new Header[this.c.length * 2];
                System.arraycopy(this.c, 0, headerArr, this.c.length, this.c.length);
                this.d = this.c.length - 1;
                this.c = headerArr;
            }
            int i2 = this.d;
            this.d = i2 - 1;
            this.c[i2] = header;
            this.e++;
            this.f = i + this.f;
        }

        /* JADX WARN: Code duplicated, block: B:45:0x00eb  */
        final void a(List<Header> list) throws IOException {
            int length;
            int length2;
            if (this.j) {
                if (this.i < this.b) {
                    a(this.i, 31, 32);
                }
                this.j = false;
                this.i = Integer.MAX_VALUE;
                a(this.b, 31, 32);
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Header header = list.get(i);
                ByteString byteStringSafedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6 = safedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6(header.name);
                ByteString byteString = header.value;
                Integer num = a.b.get(byteStringSafedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6);
                if (num != null) {
                    int iIntValue = num.intValue() + 1;
                    if (iIntValue <= 1 || iIntValue >= 8) {
                        length = iIntValue;
                        length2 = -1;
                    } else if (Util.equal(a.a[iIntValue - 1].value, byteString)) {
                        length = iIntValue;
                        length2 = iIntValue;
                    } else if (Util.equal(a.a[iIntValue].value, byteString)) {
                        length2 = iIntValue + 1;
                        length = iIntValue;
                    } else {
                        length = iIntValue;
                        length2 = -1;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.c.length;
                    for (int i2 = this.d + 1; i2 < length3; i2++) {
                        if (Util.equal(this.c[i2].name, byteStringSafedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6)) {
                            if (Util.equal(this.c[i2].value, byteString)) {
                                length2 = (i2 - this.d) + a.a.length;
                                break;
                            } else if (length == -1) {
                                length = (i2 - this.d) + a.a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    a(length2, 127, 128);
                } else if (length == -1) {
                    safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(this.g, 64);
                    a(byteStringSafedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6);
                    a(byteString);
                    a(header);
                } else if (safedk_ByteString_startsWith_dfd091fae6f71d42d6804c9fb0fb3481(byteStringSafedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6, Header.PSEUDO_PREFIX) && !safedk_ByteString_equals_2f482ab6666541c57ed69d713799f8bc(Header.TARGET_AUTHORITY, byteStringSafedk_ByteString_toAsciiLowercase_0faa218957fefdbe443a2cf69d8b7bb6)) {
                    a(length, 15, 0);
                    a(byteString);
                } else {
                    a(length, 63, 64);
                    a(byteString);
                    a(header);
                }
            }
        }

        private void a(int i, int i2, int i3) {
            if (i < i2) {
                safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(this.g, i3 | i);
                return;
            }
            safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(this.g, i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(this.g, (i4 & 127) | 128);
                i4 >>>= 7;
            }
            safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(this.g, i4);
        }

        private void a(ByteString byteString) throws IOException {
            if (this.h) {
                d.a();
                if (d.a(byteString) < safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString)) {
                    Buffer bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740 = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
                    d.a();
                    d.a(byteString, bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
                    ByteString byteStringSafedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306 = safedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306(bufferSafedk_Buffer_init_c9449b1820444d37ced900168b184740);
                    a(safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteStringSafedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306), 127, 128);
                    safedk_Buffer_write_8078225e0bdcdcd93e71fa5a03d7e198(this.g, byteStringSafedk_Buffer_readByteString_2328ba0e7d95ca1e6a9f1e94a26f2306);
                    return;
                }
            }
            a(safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString), 127, 0);
            safedk_Buffer_write_8078225e0bdcdcd93e71fa5a03d7e198(this.g, byteString);
        }

        final void a(int i) {
            this.a = i;
            int iMin = Math.min(i, 16384);
            if (this.b != iMin) {
                if (iMin < this.b) {
                    this.i = Math.min(this.i, iMin);
                }
                this.j = true;
                this.b = iMin;
                if (this.b < this.f) {
                    if (this.b == 0) {
                        a();
                    } else {
                        b(this.f - this.b);
                    }
                }
            }
        }
    }

    static ByteString a(ByteString byteString) throws IOException {
        int iSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3 = safedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3(byteString);
        for (int i = 0; i < iSafedk_ByteString_size_b06bf27acbf6453c1c5cc267440a59e3; i++) {
            byte bSafedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb = safedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb(byteString, i);
            if (bSafedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb >= 65 && bSafedk_ByteString_getByte_0d1b7538478f790ed72a7da96c5c81eb <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + safedk_ByteString_utf8_97dbe53b4a771fa5d298b312d2d8f701(byteString));
            }
        }
        return byteString;
    }
}
