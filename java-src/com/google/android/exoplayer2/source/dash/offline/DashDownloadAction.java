package com.google.android.exoplayer2.source.dash.offline;

import android.net.Uri;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.offline.DownloadAction;
import com.google.android.exoplayer2.offline.DownloaderConstructorHelper;
import com.google.android.exoplayer2.offline.SegmentDownloadAction;
import com.google.android.exoplayer2.source.dash.manifest.RepresentationKey;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DashDownloadAction extends SegmentDownloadAction<RepresentationKey> {
    public static final DownloadAction.Deserializer DESERIALIZER = null;
    private static final String TYPE = "dash";
    private static final int VERSION = 0;

    static {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/source/dash/offline/DashDownloadAction;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/source/dash/offline/DashDownloadAction;-><clinit>()V");
            safedk_DashDownloadAction_clinit_69e84210f8a6fe2e6d1954772702b5ed();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/source/dash/offline/DashDownloadAction;-><clinit>()V");
        }
    }

    static void safedk_DashDownloadAction_clinit_69e84210f8a6fe2e6d1954772702b5ed() {
        DESERIALIZER = new SegmentDownloadAction.SegmentDownloadActionDeserializer<RepresentationKey>(TYPE, 0) { // from class: com.google.android.exoplayer2.source.dash.offline.DashDownloadAction.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.SegmentDownloadActionDeserializer
            public RepresentationKey readKey(DataInputStream input) throws IOException {
                return new RepresentationKey(input.readInt(), input.readInt(), input.readInt());
            }

            @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction.SegmentDownloadActionDeserializer
            protected DownloadAction createDownloadAction(Uri uri, boolean isRemoveAction, byte[] data, List<RepresentationKey> keys) {
                return new DashDownloadAction(uri, isRemoveAction, data, keys);
            }
        };
    }

    public DashDownloadAction(Uri uri, boolean isRemoveAction, @Nullable byte[] data, List<RepresentationKey> keys) {
        super(TYPE, 0, uri, isRemoveAction, data, keys);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.DownloadAction
    public DashDownloader createDownloader(DownloaderConstructorHelper constructorHelper) {
        return new DashDownloader(this.uri, this.keys, constructorHelper);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.offline.SegmentDownloadAction
    public void writeKey(DataOutputStream output, RepresentationKey key) throws IOException {
        output.writeInt(key.periodIndex);
        output.writeInt(key.adaptationSetIndex);
        output.writeInt(key.representationIndex);
    }
}
