package okhttp3.hyprmx;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import okhttp3.hyprmx.internal.Util;
import okio.hyprmx.Buffer;
import okio.hyprmx.BufferedSink;

/* JADX INFO: loaded from: classes3.dex */
public final class FormBody extends RequestBody {
    private static final MediaType a = null;
    private final List<String> b;
    private final List<String> c;

    static {
        Logger.d("OkHttp|SafeDK: Execution> Lokhttp3/hyprmx/FormBody;-><clinit>()V");
        if (DexBridge.isSDKEnabled("okhttp3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/FormBody;-><clinit>()V");
            safedk_FormBody_clinit_13ebce0a68a453ab907516ff60ee66d9();
            startTimeStats.stopMeasure("Lokhttp3/hyprmx/FormBody;-><clinit>()V");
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

    public static long safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(Buffer p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->size()J");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->size()J");
        long size = p0.size();
        startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->size()J");
        return size;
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

    public static Buffer safedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e(BufferedSink p0) {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSink;->buffer()Lokio/hyprmx/Buffer;");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSink;->buffer()Lokio/hyprmx/Buffer;");
        Buffer buffer = p0.buffer();
        startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSink;->buffer()Lokio/hyprmx/Buffer;");
        return buffer;
    }

    static void safedk_FormBody_clinit_13ebce0a68a453ab907516ff60ee66d9() {
        a = MediaType.parse("application/x-www-form-urlencoded");
    }

    FormBody(List<String> encodedNames, List<String> encodedValues) {
        this.b = Util.immutableList(encodedNames);
        this.c = Util.immutableList(encodedValues);
    }

    public final int size() {
        return this.b.size();
    }

    public final String encodedName(int index) {
        return this.b.get(index);
    }

    public final String name(int index) {
        return HttpUrl.a(encodedName(index), true);
    }

    public final String encodedValue(int index) {
        return this.c.get(index);
    }

    public final String value(int index) {
        return HttpUrl.a(encodedValue(index), true);
    }

    @Override // okhttp3.hyprmx.RequestBody
    public final MediaType contentType() {
        return a;
    }

    @Override // okhttp3.hyprmx.RequestBody
    public final long contentLength() {
        return a(null, true);
    }

    @Override // okhttp3.hyprmx.RequestBody
    public final void writeTo(BufferedSink sink) throws IOException {
        a(sink, false);
    }

    private long a(@Nullable BufferedSink bufferedSink, boolean z) {
        Buffer bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e;
        long jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a = 0;
        if (z) {
            bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e = safedk_Buffer_init_c9449b1820444d37ced900168b184740();
        } else {
            bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e = safedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e(bufferedSink);
        }
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e, 38);
            }
            safedk_Buffer_writeUtf8_2f7661c5707939eee3fe519f27655b0f(bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e, this.b.get(i));
            safedk_Buffer_writeByte_360a36a049983a0e15dc3e963fdacf4d(bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e, 61);
            safedk_Buffer_writeUtf8_2f7661c5707939eee3fe519f27655b0f(bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e, this.c.get(i));
        }
        if (z) {
            jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a = safedk_Buffer_size_04215fe48114f0560094b4f728012c9a(bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e);
            safedk_Buffer_clear_ec4295697a45b41ae589bf0a8ea27752(bufferSafedk_BufferedSink_buffer_9efc2e0f562782d0c0ab152af9435f1e);
        }
        return jSafedk_Buffer_size_04215fe48114f0560094b4f728012c9a;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Builder {
        private final List<String> a;
        private final List<String> b;
        private final Charset c;

        public Builder() {
            this(null);
        }

        public Builder(Charset charset) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = charset;
        }

        public final Builder add(String name, String value) {
            this.a.add(HttpUrl.a(name, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, this.c));
            this.b.add(HttpUrl.a(value, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, this.c));
            return this;
        }

        public final Builder addEncoded(String name, String value) {
            this.a.add(HttpUrl.a(name, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, this.c));
            this.b.add(HttpUrl.a(value, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, this.c));
            return this;
        }

        public final FormBody build() {
            return new FormBody(this.a, this.b);
        }
    }
}
