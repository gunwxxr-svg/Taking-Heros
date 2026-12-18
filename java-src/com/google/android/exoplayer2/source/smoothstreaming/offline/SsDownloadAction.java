package com.google.android.exoplayer2.source.smoothstreaming.offline;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloadAction;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.StreamKey;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class SsDownloadAction extends SegmentDownloadAction<StreamKey> {
    public static final DownloadAction.Deserializer DESERIALIZER = null;
    private static final String TYPE = "ss";
    private static final int VERSION = 0;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/source/smoothstreaming/offline/SsDownloadAction;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/source/smoothstreaming/offline/SsDownloadAction;-><clinit>()V");
            safedk_SsDownloadAction_clinit_6de920922c691c976aea78b3b0c12997();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/smoothstreaming/offline/SsDownloadAction;-><clinit>()V");
        }
    }

    static void safedk_SsDownloadAction_clinit_6de920922c691c976aea78b3b0c12997() {
        DESERIALIZER = new SegmentDownloadAction.SegmentDownloadActionDeserializer<StreamKey>(TYPE, 0) { // from class: com.google.android.exoplayer2.source.smoothstreaming.offline.SsDownloadAction.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.SegmentDownloadActionDeserializer
            public StreamKey readKey(DataInputStream input) throws IOException {
                return new StreamKey(input.readInt(), input.readInt());
            }

            @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.SegmentDownloadActionDeserializer
            protected DownloadAction createDownloadAction(Uri uri, boolean isRemoveAction, byte[] data, List<StreamKey> keys) {
                return new SsDownloadAction(uri, isRemoveAction, data, keys);
            }
        };
    }

    public SsDownloadAction(Uri uri, boolean isRemoveAction, @Nullable byte[] data, List<StreamKey> keys) {
        super(TYPE, 0, uri, isRemoveAction, data, keys);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public SsDownloader createDownloader(DownloaderConstructorHelper constructorHelper) {
        return new SsDownloader(this.uri, this.keys, constructorHelper);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction
    public void writeKey(DataOutputStream output, StreamKey key) throws IOException {
        output.writeInt(key.streamElementIndex);
        output.writeInt(key.trackIndex);
    }
}
