package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class DummyDataSource implements DataSource {
    public static final DataSource.Factory FACTORY = null;
    public static final DummyDataSource INSTANCE = null;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/DummyDataSource;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/upstream/DummyDataSource;-><clinit>()V");
            safedk_DummyDataSource_clinit_c5008097f6691c76fcae490e6c47faf7();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/DummyDataSource;-><clinit>()V");
        }
    }

    static void safedk_DummyDataSource_clinit_c5008097f6691c76fcae490e6c47faf7() {
        INSTANCE = new DummyDataSource();
        FACTORY = new DataSource.Factory() { // from class: com.google.android.exoplayer2.upstream.DummyDataSource.1
            @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
            public DataSource createDataSource() {
                return new DummyDataSource();
            }
        };
    }

    private DummyDataSource() {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws IOException {
        throw new IOException("Dummy source");
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public void close() throws IOException {
    }
}
