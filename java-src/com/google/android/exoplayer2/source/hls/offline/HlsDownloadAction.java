package com.google.android.exoplayer2.source.hls.offline;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloadAction;
import com.google.android.exoplayer2.source.hls.playlist.RenditionKey;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class HlsDownloadAction extends SegmentDownloadAction<RenditionKey> {
    public static final DownloadAction.Deserializer DESERIALIZER = null;
    private static final String TYPE = "hls";
    private static final int VERSION = 0;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/source/hls/offline/HlsDownloadAction;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/source/hls/offline/HlsDownloadAction;-><clinit>()V");
            safedk_HlsDownloadAction_clinit_5bf0cac5334da4777db8092dbc153b72();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/hls/offline/HlsDownloadAction;-><clinit>()V");
        }
    }

    static void safedk_HlsDownloadAction_clinit_5bf0cac5334da4777db8092dbc153b72() {
        DESERIALIZER = new SegmentDownloadAction.SegmentDownloadActionDeserializer<RenditionKey>(TYPE, 0) { // from class: com.google.android.exoplayer2.source.hls.offline.HlsDownloadAction.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.SegmentDownloadActionDeserializer
            public RenditionKey readKey(DataInputStream input) throws IOException {
                int renditionGroup = input.readInt();
                int trackIndex = input.readInt();
                return new RenditionKey(renditionGroup, trackIndex);
            }

            @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.SegmentDownloadActionDeserializer
            protected DownloadAction createDownloadAction(Uri uri, boolean isRemoveAction, byte[] data, List<RenditionKey> keys) {
                return new HlsDownloadAction(uri, isRemoveAction, data, keys);
            }
        };
    }

    public HlsDownloadAction(Uri uri, boolean isRemoveAction, @Nullable byte[] data, List<RenditionKey> keys) {
        super(TYPE, 0, uri, isRemoveAction, data, keys);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public HlsDownloader createDownloader(DownloaderConstructorHelper constructorHelper) {
        return new HlsDownloader(this.uri, this.keys, constructorHelper);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction
    public void writeKey(DataOutputStream output, RenditionKey key) throws IOException {
        output.writeInt(key.type);
        output.writeInt(key.trackIndex);
    }
}
