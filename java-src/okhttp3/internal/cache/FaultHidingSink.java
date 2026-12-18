package okhttp3.internal.cache;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* JADX INFO: loaded from: classes2.dex */
class FaultHidingSink extends ForwardingSink {
    private boolean hasErrors;

    public static void safedk_Buffer_skip_8153ae3c10ef8c9f76e8c76a4d1bb81c(Buffer p0, long p1) throws EOFException {
        Logger.d("Okio|SafeDK: Call> Lokio/Buffer;->skip(J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/Buffer;->skip(J)V");
            p0.skip(p1);
            startTimeStats.stopMeasure("Lokio/Buffer;->skip(J)V");
        }
    }

    public static void safedk_ForwardingSink_close_5d1a55062805865e7f01d28f71e05fbd(ForwardingSink p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/ForwardingSink;->close()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ForwardingSink;->close()V");
            super.close();
            startTimeStats.stopMeasure("Lokio/ForwardingSink;->close()V");
        }
    }

    public static void safedk_ForwardingSink_flush_c400c7912390be83161db01e4fb3ea6a(ForwardingSink p0) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/ForwardingSink;->flush()V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ForwardingSink;->flush()V");
            super.flush();
            startTimeStats.stopMeasure("Lokio/ForwardingSink;->flush()V");
        }
    }

    public static void safedk_ForwardingSink_write_fade0e452932dc7cf90a1753373ebee1(ForwardingSink p0, Buffer p1, long p2) throws IOException {
        Logger.d("Okio|SafeDK: Call> Lokio/ForwardingSink;->write(Lokio/Buffer;J)V");
        if (DexBridge.isSDKEnabled("okio")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("okio", "Lokio/ForwardingSink;->write(Lokio/Buffer;J)V");
            super.write(p1, p2);
            startTimeStats.stopMeasure("Lokio/ForwardingSink;->write(Lokio/Buffer;J)V");
        }
    }

    public FaultHidingSink(Sink delegate) {
        super(delegate);
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(Buffer source, long byteCount) throws IOException {
        if (this.hasErrors) {
            safedk_Buffer_skip_8153ae3c10ef8c9f76e8c76a4d1bb81c(source, byteCount);
            return;
        }
        try {
            safedk_ForwardingSink_write_fade0e452932dc7cf90a1753373ebee1(this, source, byteCount);
        } catch (IOException e) {
            this.hasErrors = true;
            onException(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.hasErrors) {
            try {
                safedk_ForwardingSink_flush_c400c7912390be83161db01e4fb3ea6a(this);
            } catch (IOException e) {
                this.hasErrors = true;
                onException(e);
            }
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.hasErrors) {
            try {
                safedk_ForwardingSink_close_5d1a55062805865e7f01d28f71e05fbd(this);
            } catch (IOException e) {
                this.hasErrors = true;
                onException(e);
            }
        }
    }

    protected void onException(IOException e) {
    }
}
