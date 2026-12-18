package okhttp3.internal.http2;

import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.logger.ServerLogger;
import com.mopub.common.Constants;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.events.NetworkStatsEvent;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Source;

/* JADX INFO: loaded from: classes2.dex */
final class Hpack {
    static final Map<ByteString, Integer> NAME_TO_FIRST_INDEX = null;
    private static final int PREFIX_4_BITS = 15;
    private static final int PREFIX_5_BITS = 31;
    private static final int PREFIX_6_BITS = 63;
    private static final int PREFIX_7_BITS = 127;
    static final Header[] STATIC_HEADER_TABLE = null;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/internal/http2/Hpack;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/internal/http2/Hpack;-><clinit>()V");
            safedk_Hpack_clinit_aac9d1cfb052eaf0138858c7f8b2efa2();
            startTimeStats.stopMeasure("Lokhttp3/internal/http2/Hpack;-><clinit>()V");
        }
    }

    public static byte safedk_ByteString_getByte_a38f39eb45ef2afd8a432d849bdd027a(ByteString p0, int p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->getByte(I)B");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (byte) 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->getByte(I)B");
        byte b = p0.getByte(p1);
        startTimeStats.stopMeasure("Lokio/ByteString;->getByte(I)B");
        return b;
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

    public static String safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(ByteString p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->utf8()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/ByteString;->utf8()Ljava/lang/String;");
        String strUtf8 = p0.utf8();
        startTimeStats.stopMeasure("Lokio/ByteString;->utf8()Ljava/lang/String;");
        return strUtf8;
    }

    static void safedk_Hpack_clinit_aac9d1cfb052eaf0138858c7f8b2efa2() {
        STATIC_HEADER_TABLE = new Header[]{new Header(Header.TARGET_AUTHORITY, ""), new Header(Header.TARGET_METHOD, Values.GET), new Header(Header.TARGET_METHOD, Values.POST), new Header(Header.TARGET_PATH, "/"), new Header(Header.TARGET_PATH, "/index.html"), new Header(Header.TARGET_SCHEME, Constants.HTTP), new Header(Header.TARGET_SCHEME, "https"), new Header(Header.RESPONSE_STATUS, "200"), new Header(Header.RESPONSE_STATUS, "204"), new Header(Header.RESPONSE_STATUS, "206"), new Header(Header.RESPONSE_STATUS, "304"), new Header(Header.RESPONSE_STATUS, "400"), new Header(Header.RESPONSE_STATUS, "404"), new Header(Header.RESPONSE_STATUS, "500"), new Header("accept-charset", ""), new Header("accept-encoding", "gzip, deflate"), new Header("accept-language", ""), new Header("accept-ranges", ""), new Header("accept", ""), new Header("access-control-allow-origin", ""), new Header(IronSourceSegment.AGE, ""), new Header("allow", ""), new Header("authorization", ""), new Header("cache-control", ""), new Header("content-disposition", ""), new Header("content-encoding", ""), new Header("content-language", ""), new Header("content-length", ""), new Header("content-location", ""), new Header("content-range", ""), new Header("content-type", ""), new Header("cookie", ""), new Header(SchemaSymbols.ATTVAL_DATE, ""), new Header("etag", ""), new Header("expect", ""), new Header("expires", ""), new Header("from", ""), new Header(NetworkStatsEvent.a, ""), new Header("if-match", ""), new Header("if-modified-since", ""), new Header("if-none-match", ""), new Header("if-range", ""), new Header("if-unmodified-since", ""), new Header("last-modified", ""), new Header("link", ""), new Header(i.LOCATION, ""), new Header("max-forwards", ""), new Header("proxy-authenticate", ""), new Header("proxy-authorization", ""), new Header("range", ""), new Header("referer", ""), new Header("refresh", ""), new Header("retry-after", ""), new Header(ServerLogger.NAME, ""), new Header("set-cookie", ""), new Header("strict-transport-security", ""), new Header("transfer-encoding", ""), new Header("user-agent", ""), new Header("vary", ""), new Header("via", ""), new Header("www-authenticate", "")};
        NAME_TO_FIRST_INDEX = nameToFirstIndex();
    }

    private Hpack() {
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class Reader {
        Header[] dynamicTable;
        int dynamicTableByteCount;
        int headerCount;
        private final List<Header> headerList;
        private final int headerTableSizeSetting;
        private int maxDynamicTableByteCount;
        int nextHeaderIndex;
        private final BufferedSource source;

        public static boolean safedk_BufferedSource_exhausted_43b5fd7ab2756518d86d9cbb6feb177d(BufferedSource p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->exhausted()Z");
            if (!DexBridge.isSDKEnabled("okio")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->exhausted()Z");
            boolean zExhausted = p0.exhausted();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->exhausted()Z");
            return zExhausted;
        }

        public static byte[] safedk_BufferedSource_readByteArray_88bf2d2f8c0b990b23aeeb56491fa3ec(BufferedSource p0, long p1) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByteArray(J)[B");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (byte[]) DexBridge.generateEmptyObject("[B");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByteArray(J)[B");
            byte[] byteArray = p0.readByteArray(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readByteArray(J)[B");
            return byteArray;
        }

        public static ByteString safedk_BufferedSource_readByteString_45b4e4a57751b579f4b587bbf19e005d(BufferedSource p0, long p1) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByteString(J)Lokio/ByteString;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByteString(J)Lokio/ByteString;");
            ByteString byteString = p0.readByteString(p1);
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readByteString(J)Lokio/ByteString;");
            return byteString;
        }

        public static byte safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(BufferedSource p0) throws IOException {
            Logger.d("Okio|SafeDK: Call> Lokio/BufferedSource;->readByte()B");
            if (!DexBridge.isSDKEnabled("okio")) {
                return (byte) 0;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/BufferedSource;->readByte()B");
            byte b = p0.readByte();
            startTimeStats.stopMeasure("Lokio/BufferedSource;->readByte()B");
            return b;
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

        public static BufferedSource safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(Source p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            BufferedSource bufferedSourceBuffer = Okio.buffer(p0);
            startTimeStats.stopMeasure("Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;");
            return bufferedSourceBuffer;
        }

        Reader(int headerTableSizeSetting, Source source) {
            this(headerTableSizeSetting, headerTableSizeSetting, source);
        }

        Reader(int headerTableSizeSetting, int maxDynamicTableByteCount, Source source) {
            this.headerList = new ArrayList();
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
            this.headerTableSizeSetting = headerTableSizeSetting;
            this.maxDynamicTableByteCount = maxDynamicTableByteCount;
            this.source = safedk_Okio_buffer_ecd2ddb3d45755b3f9cb35c22e8fbe61(source);
        }

        int maxDynamicTableByteCount() {
            return this.maxDynamicTableByteCount;
        }

        private void adjustDynamicTableByteCount() {
            if (this.maxDynamicTableByteCount < this.dynamicTableByteCount) {
                if (this.maxDynamicTableByteCount == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(this.dynamicTableByteCount - this.maxDynamicTableByteCount);
                }
            }
        }

        private void clearDynamicTable() {
            Arrays.fill(this.dynamicTable, (Object) null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private int evictToRecoverBytes(int bytesToRecover) {
            int entriesToEvict = 0;
            if (bytesToRecover > 0) {
                for (int j = this.dynamicTable.length - 1; j >= this.nextHeaderIndex && bytesToRecover > 0; j--) {
                    bytesToRecover -= this.dynamicTable[j].hpackSize;
                    this.dynamicTableByteCount -= this.dynamicTable[j].hpackSize;
                    this.headerCount--;
                    entriesToEvict++;
                }
                System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + entriesToEvict, this.headerCount);
                this.nextHeaderIndex += entriesToEvict;
            }
            return entriesToEvict;
        }

        void readHeaders() throws IOException {
            while (!safedk_BufferedSource_exhausted_43b5fd7ab2756518d86d9cbb6feb177d(this.source)) {
                int b = safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255;
                if (b == 128) {
                    throw new IOException("index == 0");
                }
                if ((b & 128) == 128) {
                    int index = readInt(b, Hpack.PREFIX_7_BITS);
                    readIndexedHeader(index - 1);
                } else if (b == 64) {
                    readLiteralHeaderWithIncrementalIndexingNewName();
                } else if ((b & 64) == 64) {
                    int index2 = readInt(b, 63);
                    readLiteralHeaderWithIncrementalIndexingIndexedName(index2 - 1);
                } else if ((b & 32) == 32) {
                    this.maxDynamicTableByteCount = readInt(b, 31);
                    if (this.maxDynamicTableByteCount < 0 || this.maxDynamicTableByteCount > this.headerTableSizeSetting) {
                        throw new IOException("Invalid dynamic table size update " + this.maxDynamicTableByteCount);
                    }
                    adjustDynamicTableByteCount();
                } else if (b == 16 || b == 0) {
                    readLiteralHeaderWithoutIndexingNewName();
                } else {
                    int index3 = readInt(b, 15);
                    readLiteralHeaderWithoutIndexingIndexedName(index3 - 1);
                }
            }
        }

        public List<Header> getAndResetHeaderList() {
            List<Header> result = new ArrayList<>(this.headerList);
            this.headerList.clear();
            return result;
        }

        private void readIndexedHeader(int index) throws IOException {
            if (isStaticHeader(index)) {
                Header staticEntry = Hpack.STATIC_HEADER_TABLE[index];
                this.headerList.add(staticEntry);
                return;
            }
            int dynamicTableIndex = dynamicTableIndex(index - Hpack.STATIC_HEADER_TABLE.length);
            if (dynamicTableIndex < 0 || dynamicTableIndex > this.dynamicTable.length - 1) {
                throw new IOException("Header index too large " + (index + 1));
            }
            this.headerList.add(this.dynamicTable[dynamicTableIndex]);
        }

        private int dynamicTableIndex(int index) {
            return this.nextHeaderIndex + 1 + index;
        }

        private void readLiteralHeaderWithoutIndexingIndexedName(int index) throws IOException {
            ByteString name = getName(index);
            ByteString value = readByteString();
            this.headerList.add(new Header(name, value));
        }

        private void readLiteralHeaderWithoutIndexingNewName() throws IOException {
            ByteString name = Hpack.checkLowercase(readByteString());
            ByteString value = readByteString();
            this.headerList.add(new Header(name, value));
        }

        private void readLiteralHeaderWithIncrementalIndexingIndexedName(int nameIndex) throws IOException {
            ByteString name = getName(nameIndex);
            ByteString value = readByteString();
            insertIntoDynamicTable(-1, new Header(name, value));
        }

        private void readLiteralHeaderWithIncrementalIndexingNewName() throws IOException {
            ByteString name = Hpack.checkLowercase(readByteString());
            ByteString value = readByteString();
            insertIntoDynamicTable(-1, new Header(name, value));
        }

        private ByteString getName(int index) {
            return isStaticHeader(index) ? Hpack.STATIC_HEADER_TABLE[index].name : this.dynamicTable[dynamicTableIndex(index - Hpack.STATIC_HEADER_TABLE.length)].name;
        }

        private boolean isStaticHeader(int index) {
            return index >= 0 && index <= Hpack.STATIC_HEADER_TABLE.length + (-1);
        }

        private void insertIntoDynamicTable(int index, Header entry) {
            this.headerList.add(entry);
            int delta = entry.hpackSize;
            if (index != -1) {
                delta -= this.dynamicTable[dynamicTableIndex(index)].hpackSize;
            }
            if (delta > this.maxDynamicTableByteCount) {
                clearDynamicTable();
                return;
            }
            int bytesToRecover = (this.dynamicTableByteCount + delta) - this.maxDynamicTableByteCount;
            int entriesEvicted = evictToRecoverBytes(bytesToRecover);
            if (index == -1) {
                if (this.headerCount + 1 > this.dynamicTable.length) {
                    Header[] doubled = new Header[this.dynamicTable.length * 2];
                    System.arraycopy(this.dynamicTable, 0, doubled, this.dynamicTable.length, this.dynamicTable.length);
                    this.nextHeaderIndex = this.dynamicTable.length - 1;
                    this.dynamicTable = doubled;
                }
                int index2 = this.nextHeaderIndex;
                this.nextHeaderIndex = index2 - 1;
                this.dynamicTable[index2] = entry;
                this.headerCount++;
            } else {
                this.dynamicTable[index + dynamicTableIndex(index) + entriesEvicted] = entry;
            }
            this.dynamicTableByteCount += delta;
        }

        private int readByte() throws IOException {
            return safedk_BufferedSource_readByte_1fa188537c926bdc428e95f1db9242d7(this.source) & 255;
        }

        int readInt(int firstByte, int prefixMask) throws IOException {
            int prefix = firstByte & prefixMask;
            if (prefix >= prefixMask) {
                int result = prefixMask;
                int shift = 0;
                while (true) {
                    int b = readByte();
                    if ((b & 128) != 0) {
                        result += (b & Hpack.PREFIX_7_BITS) << shift;
                        shift += 7;
                    } else {
                        return result + (b << shift);
                    }
                }
            } else {
                return prefix;
            }
        }

        ByteString readByteString() throws IOException {
            int firstByte = readByte();
            boolean huffmanDecode = (firstByte & 128) == 128;
            int length = readInt(firstByte, Hpack.PREFIX_7_BITS);
            if (huffmanDecode) {
                return safedk_ByteString_of_d6ec6d16ea4bb9ef1d5506ad2d3b9f2b(Huffman.get().decode(safedk_BufferedSource_readByteArray_88bf2d2f8c0b990b23aeeb56491fa3ec(this.source, length)));
            }
            return safedk_BufferedSource_readByteString_45b4e4a57751b579f4b587bbf19e005d(this.source, length);
        }
    }

    private static Map<ByteString, Integer> nameToFirstIndex() {
        Map<ByteString, Integer> result = new LinkedHashMap<>(STATIC_HEADER_TABLE.length);
        for (int i = 0; i < STATIC_HEADER_TABLE.length; i++) {
            if (!result.containsKey(STATIC_HEADER_TABLE[i].name)) {
                result.put(STATIC_HEADER_TABLE[i].name, Integer.valueOf(i));
            }
        }
        return Collections.unmodifiableMap(result);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class Writer {
        private static final int SETTINGS_HEADER_TABLE_SIZE = 4096;
        private static final int SETTINGS_HEADER_TABLE_SIZE_LIMIT = 16384;
        Header[] dynamicTable;
        int dynamicTableByteCount;
        private boolean emitDynamicTableSizeUpdate;
        int headerCount;
        int headerTableSizeSetting;
        int maxDynamicTableByteCount;
        int nextHeaderIndex;
        private final Buffer out;
        private int smallestHeaderTableSizeSetting;
        private final boolean useCompression;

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

        public static ByteString safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(Buffer p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->readByteString()Lokio/ByteString;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->readByteString()Lokio/ByteString;");
            ByteString byteString = p0.readByteString();
            startTimeStats.stopMeasure("Lokio/Buffer;->readByteString()Lokio/ByteString;");
            return byteString;
        }

        public static Buffer safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(Buffer p0, int p1) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
            Buffer bufferWriteByte = p0.writeByte(p1);
            startTimeStats.stopMeasure("Lokio/Buffer;->writeByte(I)Lokio/Buffer;");
            return bufferWriteByte;
        }

        public static Buffer safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(Buffer p0, ByteString p1) {
            Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;");
            Buffer bufferWrite = p0.write(p1);
            startTimeStats.stopMeasure("Lokio/Buffer;->write(Lokio/ByteString;)Lokio/Buffer;");
            return bufferWrite;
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

        public static boolean safedk_ByteString_startsWith_57857098873d9bcd8b48ccad3cb9fe18(ByteString p0, ByteString p1) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->startsWith(Lokio/ByteString;)Z");
            if (!DexBridge.isSDKEnabled("okio")) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->startsWith(Lokio/ByteString;)Z");
            boolean zStartsWith = p0.startsWith(p1);
            startTimeStats.stopMeasure("Lokio/ByteString;->startsWith(Lokio/ByteString;)Z");
            return zStartsWith;
        }

        public static ByteString safedk_ByteString_toAsciiLowercase_6042488b8fc0e9f101cfa5e9f4f78b3f(ByteString p0) {
            Logger.d("Okio|SafeDK: Call> Lokio/ByteString;->toAsciiLowercase()Lokio/ByteString;");
            if (!DexBridge.isSDKEnabled("okio")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ByteString;->toAsciiLowercase()Lokio/ByteString;");
            ByteString asciiLowercase = p0.toAsciiLowercase();
            startTimeStats.stopMeasure("Lokio/ByteString;->toAsciiLowercase()Lokio/ByteString;");
            return asciiLowercase;
        }

        Writer(Buffer out) {
            this(4096, true, out);
        }

        Writer(int headerTableSizeSetting, boolean useCompression, Buffer out) {
            this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
            this.dynamicTable = new Header[8];
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
            this.headerTableSizeSetting = headerTableSizeSetting;
            this.maxDynamicTableByteCount = headerTableSizeSetting;
            this.useCompression = useCompression;
            this.out = out;
        }

        private void clearDynamicTable() {
            Arrays.fill(this.dynamicTable, (Object) null);
            this.nextHeaderIndex = this.dynamicTable.length - 1;
            this.headerCount = 0;
            this.dynamicTableByteCount = 0;
        }

        private int evictToRecoverBytes(int bytesToRecover) {
            int entriesToEvict = 0;
            if (bytesToRecover > 0) {
                for (int j = this.dynamicTable.length - 1; j >= this.nextHeaderIndex && bytesToRecover > 0; j--) {
                    bytesToRecover -= this.dynamicTable[j].hpackSize;
                    this.dynamicTableByteCount -= this.dynamicTable[j].hpackSize;
                    this.headerCount--;
                    entriesToEvict++;
                }
                System.arraycopy(this.dynamicTable, this.nextHeaderIndex + 1, this.dynamicTable, this.nextHeaderIndex + 1 + entriesToEvict, this.headerCount);
                Arrays.fill(this.dynamicTable, this.nextHeaderIndex + 1, this.nextHeaderIndex + 1 + entriesToEvict, (Object) null);
                this.nextHeaderIndex += entriesToEvict;
            }
            return entriesToEvict;
        }

        private void insertIntoDynamicTable(Header entry) {
            int delta = entry.hpackSize;
            if (delta > this.maxDynamicTableByteCount) {
                clearDynamicTable();
                return;
            }
            int bytesToRecover = (this.dynamicTableByteCount + delta) - this.maxDynamicTableByteCount;
            evictToRecoverBytes(bytesToRecover);
            if (this.headerCount + 1 > this.dynamicTable.length) {
                Header[] doubled = new Header[this.dynamicTable.length * 2];
                System.arraycopy(this.dynamicTable, 0, doubled, this.dynamicTable.length, this.dynamicTable.length);
                this.nextHeaderIndex = this.dynamicTable.length - 1;
                this.dynamicTable = doubled;
            }
            int index = this.nextHeaderIndex;
            this.nextHeaderIndex = index - 1;
            this.dynamicTable[index] = entry;
            this.headerCount++;
            this.dynamicTableByteCount += delta;
        }

        void writeHeaders(List<Header> headerBlock) throws IOException {
            if (this.emitDynamicTableSizeUpdate) {
                if (this.smallestHeaderTableSizeSetting < this.maxDynamicTableByteCount) {
                    writeInt(this.smallestHeaderTableSizeSetting, 31, 32);
                }
                this.emitDynamicTableSizeUpdate = false;
                this.smallestHeaderTableSizeSetting = Integer.MAX_VALUE;
                writeInt(this.maxDynamicTableByteCount, 31, 32);
            }
            int size = headerBlock.size();
            for (int i = 0; i < size; i++) {
                Header header = headerBlock.get(i);
                ByteString name = safedk_ByteString_toAsciiLowercase_6042488b8fc0e9f101cfa5e9f4f78b3f(header.name);
                ByteString value = header.value;
                int headerIndex = -1;
                int headerNameIndex = -1;
                Integer staticIndex = Hpack.NAME_TO_FIRST_INDEX.get(name);
                if (staticIndex != null && (headerNameIndex = staticIndex.intValue() + 1) > 1 && headerNameIndex < 8) {
                    if (Util.equal(Hpack.STATIC_HEADER_TABLE[headerNameIndex - 1].value, value)) {
                        headerIndex = headerNameIndex;
                    } else if (Util.equal(Hpack.STATIC_HEADER_TABLE[headerNameIndex].value, value)) {
                        headerIndex = headerNameIndex + 1;
                    }
                }
                if (headerIndex == -1) {
                    int length = this.dynamicTable.length;
                    for (int j = this.nextHeaderIndex + 1; j < length; j++) {
                        if (Util.equal(this.dynamicTable[j].name, name)) {
                            if (Util.equal(this.dynamicTable[j].value, value)) {
                                headerIndex = (j - this.nextHeaderIndex) + Hpack.STATIC_HEADER_TABLE.length;
                                break;
                            } else if (headerNameIndex == -1) {
                                headerNameIndex = (j - this.nextHeaderIndex) + Hpack.STATIC_HEADER_TABLE.length;
                            }
                        }
                    }
                }
                if (headerIndex != -1) {
                    writeInt(headerIndex, Hpack.PREFIX_7_BITS, 128);
                } else if (headerNameIndex == -1) {
                    safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(this.out, 64);
                    writeByteString(name);
                    writeByteString(value);
                    insertIntoDynamicTable(header);
                } else if (safedk_ByteString_startsWith_57857098873d9bcd8b48ccad3cb9fe18(name, Header.PSEUDO_PREFIX) && !safedk_ByteString_equals_befdc1dea4d17d2b552d14cd4a848a26(Header.TARGET_AUTHORITY, name)) {
                    writeInt(headerNameIndex, 15, 0);
                    writeByteString(value);
                } else {
                    writeInt(headerNameIndex, 63, 64);
                    writeByteString(value);
                    insertIntoDynamicTable(header);
                }
            }
        }

        void writeInt(int value, int prefixMask, int bits) {
            if (value < prefixMask) {
                safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(this.out, bits | value);
                return;
            }
            safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(this.out, bits | prefixMask);
            int value2 = value - prefixMask;
            while (value2 >= 128) {
                int b = value2 & Hpack.PREFIX_7_BITS;
                safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(this.out, b | 128);
                value2 >>>= 7;
            }
            safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(this.out, value2);
        }

        void writeByteString(ByteString data) throws IOException {
            if (this.useCompression && Huffman.get().encodedLength(data) < safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(data)) {
                Buffer huffmanBuffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
                Huffman.get().encode(data, huffmanBuffer);
                ByteString huffmanBytes = safedk_Buffer_readByteString_ab5fc7c8cc8b49c348c75fce0d031ac8(huffmanBuffer);
                writeInt(safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(huffmanBytes), Hpack.PREFIX_7_BITS, 128);
                safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(this.out, huffmanBytes);
                return;
            }
            writeInt(safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(data), Hpack.PREFIX_7_BITS, 0);
            safedk_Buffer_write_150c9892b349ef6de733b819d9f89f0b(this.out, data);
        }

        void setHeaderTableSizeSetting(int headerTableSizeSetting) {
            this.headerTableSizeSetting = headerTableSizeSetting;
            int effectiveHeaderTableSize = Math.min(headerTableSizeSetting, 16384);
            if (this.maxDynamicTableByteCount != effectiveHeaderTableSize) {
                if (effectiveHeaderTableSize < this.maxDynamicTableByteCount) {
                    this.smallestHeaderTableSizeSetting = Math.min(this.smallestHeaderTableSizeSetting, effectiveHeaderTableSize);
                }
                this.emitDynamicTableSizeUpdate = true;
                this.maxDynamicTableByteCount = effectiveHeaderTableSize;
                adjustDynamicTableByteCount();
            }
        }

        private void adjustDynamicTableByteCount() {
            if (this.maxDynamicTableByteCount < this.dynamicTableByteCount) {
                if (this.maxDynamicTableByteCount == 0) {
                    clearDynamicTable();
                } else {
                    evictToRecoverBytes(this.dynamicTableByteCount - this.maxDynamicTableByteCount);
                }
            }
        }
    }

    static ByteString checkLowercase(ByteString name) throws IOException {
        int length = safedk_ByteString_size_f16d4cb4173b99111552a2bb86d50cea(name);
        for (int i = 0; i < length; i++) {
            byte c = safedk_ByteString_getByte_a38f39eb45ef2afd8a432d849bdd027a(name, i);
            if (c >= 65 && c <= 90) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + safedk_ByteString_utf8_cd06e3979dc3c5f69187d97f6e1ae4fb(name));
            }
        }
        return name;
    }
}
