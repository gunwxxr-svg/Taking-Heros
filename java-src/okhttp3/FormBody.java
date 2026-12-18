package okhttp3;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes.dex */
public final class FormBody extends RequestBody {
    private static final MediaType CONTENT_TYPE = null;
    private final List<String> encodedNames;
    private final List<String> encodedValues;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/FormBody;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/FormBody;-><clinit>()V");
            safedk_FormBody_clinit_91037247ba4a099bcb4a8b43c35e3870();
            startTimeStats.stopMeasure("Lokhttp3/FormBody;-><clinit>()V");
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

    public static long safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(Buffer p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->size()J");
        if (!DexBridge.isSDKEnabled("okio")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->size()J");
        long size = p0.size();
        startTimeStats.stopMeasure("Lokio/Buffer;->size()J");
        return size;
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

    public static Buffer safedk_Buffer_writeUtf8_0628e094c8639929b3cbf4cff4af8d8f(Buffer p0, String p1) {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;");
        Buffer bufferWriteUtf8 = p0.writeUtf8(p1);
        startTimeStats.stopMeasure("Lokio/Buffer;->writeUtf8(Ljava/lang/String;)Lokio/Buffer;");
        return bufferWriteUtf8;
    }

    public static Buffer safedk_BufferedSink_buffer_57624714f89e885af1276ea397632a5f(BufferedSink p0) {
        Logger.d("Okio|SafeDK: Call> Lokio/BufferedSink;->buffer()Lokio/Buffer;");
        if (!DexBridge.isSDKEnabled("okio")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("okio", "Lokio/BufferedSink;->buffer()Lokio/Buffer;");
        Buffer buffer = p0.buffer();
        startTimeStats.stopMeasure("Lokio/BufferedSink;->buffer()Lokio/Buffer;");
        return buffer;
    }

    static void safedk_FormBody_clinit_91037247ba4a099bcb4a8b43c35e3870() {
        CONTENT_TYPE = MediaType.parse("application/x-www-form-urlencoded");
    }

    FormBody(List<String> encodedNames, List<String> encodedValues) {
        this.encodedNames = Util.immutableList(encodedNames);
        this.encodedValues = Util.immutableList(encodedValues);
    }

    public int size() {
        return this.encodedNames.size();
    }

    public String encodedName(int index) {
        return this.encodedNames.get(index);
    }

    public String name(int index) {
        return HttpUrl.percentDecode(encodedName(index), true);
    }

    public String encodedValue(int index) {
        return this.encodedValues.get(index);
    }

    public String value(int index) {
        return HttpUrl.percentDecode(encodedValue(index), true);
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return CONTENT_TYPE;
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return writeOrCountBytes(null, true);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink sink) throws IOException {
        writeOrCountBytes(sink, false);
    }

    private long writeOrCountBytes(BufferedSink sink, boolean countBytes) {
        Buffer buffer;
        if (countBytes) {
            buffer = safedk_Buffer_init_2b02022f691f7beb3b3db23c5e938465();
        } else {
            buffer = safedk_BufferedSink_buffer_57624714f89e885af1276ea397632a5f(sink);
        }
        int size = this.encodedNames.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(buffer, 38);
            }
            safedk_Buffer_writeUtf8_0628e094c8639929b3cbf4cff4af8d8f(buffer, this.encodedNames.get(i));
            safedk_Buffer_writeByte_4126c0a8cdc667e4f5feab6a42c67422(buffer, 61);
            safedk_Buffer_writeUtf8_0628e094c8639929b3cbf4cff4af8d8f(buffer, this.encodedValues.get(i));
        }
        if (!countBytes) {
            return 0L;
        }
        long byteCount = safedk_Buffer_size_e353619400440f33f43bc2d37a637cb9(buffer);
        safedk_Buffer_clear_537d598a6f7e6d3d25691bc98b1755b5(buffer);
        return byteCount;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder {
        private final List<String> names = new ArrayList();
        private final List<String> values = new ArrayList();

        public Builder add(String name, String value) {
            this.names.add(HttpUrl.canonicalize(name, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            this.values.add(HttpUrl.canonicalize(value, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, true));
            return this;
        }

        public Builder addEncoded(String name, String value) {
            this.names.add(HttpUrl.canonicalize(name, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true));
            this.values.add(HttpUrl.canonicalize(value, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, true));
            return this;
        }

        public FormBody build() {
            return new FormBody(this.names, this.values);
        }
    }
}
