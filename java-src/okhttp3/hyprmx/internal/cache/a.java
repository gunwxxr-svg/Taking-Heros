package okhttp3.hyprmx.internal.cache;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import okio.hyprmx.Buffer;
import okio.hyprmx.ForwardingSink;
import okio.hyprmx.Sink;

/* JADX INFO: loaded from: classes5.dex */
class a extends ForwardingSink {
    private boolean a;

    public static void safedk_Buffer_skip_b019d3e28f64759abec4e7061117ed61(Buffer p0, long p1) throws EOFException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/Buffer;->skip(J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/Buffer;->skip(J)V");
            p0.skip(p1);
            startTimeStats.stopMeasure("Lokio/hyprmx/Buffer;->skip(J)V");
        }
    }

    public static void safedk_ForwardingSink_close_c6e076c5607dbe71d38c366bdc90e4d4(ForwardingSink p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingSink;->close()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingSink;->close()V");
            super.close();
            startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingSink;->close()V");
        }
    }

    public static void safedk_ForwardingSink_flush_117180e612d30ba0c4eb77f1d8bc1af4(ForwardingSink p0) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingSink;->flush()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingSink;->flush()V");
            super.flush();
            startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingSink;->flush()V");
        }
    }

    public static void safedk_ForwardingSink_write_c2e7e3f3996933d3a2b41e07c90223af(ForwardingSink p0, Buffer p1, long p2) throws IOException {
        Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/ForwardingSink;->write(Lokio/hyprmx/Buffer;J)V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/ForwardingSink;->write(Lokio/hyprmx/Buffer;J)V");
            super.write(p1, p2);
            startTimeStats.stopMeasure("Lokio/hyprmx/ForwardingSink;->write(Lokio/hyprmx/Buffer;J)V");
        }
    }

    a(Sink sink) {
        super(sink);
    }

    @Override // okio.hyprmx.ForwardingSink, okio.hyprmx.Sink
    public void write(Buffer source, long byteCount) throws IOException {
        if (this.a) {
            safedk_Buffer_skip_b019d3e28f64759abec4e7061117ed61(source, byteCount);
            return;
        }
        try {
            safedk_ForwardingSink_write_c2e7e3f3996933d3a2b41e07c90223af(this, source, byteCount);
        } catch (IOException e) {
            this.a = true;
            a();
        }
    }

    @Override // okio.hyprmx.ForwardingSink, okio.hyprmx.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.a) {
            try {
                safedk_ForwardingSink_flush_117180e612d30ba0c4eb77f1d8bc1af4(this);
            } catch (IOException e) {
                this.a = true;
                a();
            }
        }
    }

    @Override // okio.hyprmx.ForwardingSink, okio.hyprmx.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.a) {
            try {
                safedk_ForwardingSink_close_c6e076c5607dbe71d38c366bdc90e4d4(this);
            } catch (IOException e) {
                this.a = true;
                a();
            }
        }
    }

    protected void a() {
    }
}
