package okhttp3.hyprmx.internal.http2;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.List;
import okio.hyprmx.BufferedSource;

/* JADX INFO: loaded from: classes3.dex */
public interface PushObserver {
    public static final PushObserver CANCEL = new PushObserver() { // from class: okhttp3.hyprmx.internal.http2.PushObserver.1
        public static void safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(BufferedSource p0, long p1) throws IOException {
            Logger.d("HyprMX|SafeDK: Call> Lokio/hyprmx/BufferedSource;->skip(J)V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lokio/hyprmx/BufferedSource;->skip(J)V");
                p0.skip(p1);
                startTimeStats.stopMeasure("Lokio/hyprmx/BufferedSource;->skip(J)V");
            }
        }

        @Override // okhttp3.hyprmx.internal.http2.PushObserver
        public final boolean onRequest(int streamId, List<Header> requestHeaders) {
            return true;
        }

        @Override // okhttp3.hyprmx.internal.http2.PushObserver
        public final boolean onHeaders(int streamId, List<Header> responseHeaders, boolean last) {
            return true;
        }

        @Override // okhttp3.hyprmx.internal.http2.PushObserver
        public final boolean onData(int streamId, BufferedSource source, int byteCount, boolean last) throws IOException {
            safedk_BufferedSource_skip_97d3ca1051b3f4ed252584a02377f553(source, byteCount);
            return true;
        }

        @Override // okhttp3.hyprmx.internal.http2.PushObserver
        public final void onReset(int streamId, ErrorCode errorCode) {
        }
    };

    boolean onData(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException;

    boolean onHeaders(int i, List<Header> list, boolean z);

    boolean onRequest(int i, List<Header> list);

    void onReset(int i, ErrorCode errorCode);
}
