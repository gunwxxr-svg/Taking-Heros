package com.google.android.bee7.repackaged.exoplayer.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.bee7.repackaged.exoplayer.ExoPlaybackException;
import com.google.android.bee7.repackaged.exoplayer.MediaFormatHolder;
import com.google.android.bee7.repackaged.exoplayer.SampleHolder;
import com.google.android.bee7.repackaged.exoplayer.SampleSource;
import com.google.android.bee7.repackaged.exoplayer.TrackRenderer;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class MetadataTrackRenderer<T> extends TrackRenderer implements Handler.Callback {
    private static final int MSG_INVOKE_RENDERER = 0;
    private long currentPositionUs;
    private final MediaFormatHolder formatHolder;
    private boolean inputStreamEnded;
    private final Handler metadataHandler;
    private final MetadataParser<T> metadataParser;
    private final MetadataRenderer<T> metadataRenderer;
    private T pendingMetadata;
    private long pendingMetadataTimestamp;
    private final SampleHolder sampleHolder;
    private final SampleSource source;
    private int trackIndex;

    /* JADX INFO: loaded from: classes3.dex */
    public interface MetadataRenderer<T> {
        void onMetadata(T t);
    }

    public MetadataTrackRenderer(SampleSource source, MetadataParser<T> metadataParser, MetadataRenderer<T> metadataRenderer, Looper metadataRendererLooper) {
        this.source = (SampleSource) Assertions.checkNotNull(source);
        this.metadataParser = (MetadataParser) Assertions.checkNotNull(metadataParser);
        this.metadataRenderer = (MetadataRenderer) Assertions.checkNotNull(metadataRenderer);
        this.metadataHandler = metadataRendererLooper == null ? null : new Handler(metadataRendererLooper, this);
        this.formatHolder = new MediaFormatHolder();
        this.sampleHolder = new SampleHolder(1);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected int doPrepare(long positionUs) throws ExoPlaybackException {
        try {
            boolean sourcePrepared = this.source.prepare(positionUs);
            if (!sourcePrepared) {
                return 0;
            }
            for (int i = 0; i < this.source.getTrackCount(); i++) {
                if (this.metadataParser.canParse(this.source.getTrackInfo(i).mimeType)) {
                    this.trackIndex = i;
                    return 1;
                }
            }
            return -1;
        } catch (IOException e) {
            throw new ExoPlaybackException(e);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected void onEnabled(long positionUs, boolean joining) {
        this.source.enable(this.trackIndex, positionUs);
        seekToInternal(positionUs);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected void seekTo(long positionUs) throws ExoPlaybackException {
        this.source.seekToUs(positionUs);
        seekToInternal(positionUs);
    }

    private void seekToInternal(long positionUs) {
        this.currentPositionUs = positionUs;
        this.pendingMetadata = null;
        this.inputStreamEnded = false;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected void doSomeWork(long positionUs, long elapsedRealtimeUs) throws ExoPlaybackException {
        this.currentPositionUs = positionUs;
        try {
            this.source.continueBuffering(positionUs);
            if (!this.inputStreamEnded && this.pendingMetadata == null) {
                try {
                    int result = this.source.readData(this.trackIndex, positionUs, this.formatHolder, this.sampleHolder, false);
                    if (result == -3) {
                        this.pendingMetadataTimestamp = this.sampleHolder.timeUs;
                        this.pendingMetadata = this.metadataParser.parse(this.sampleHolder.data.array(), this.sampleHolder.size);
                        this.sampleHolder.data.clear();
                    } else if (result == -1) {
                        this.inputStreamEnded = true;
                    }
                } catch (IOException e) {
                    throw new ExoPlaybackException(e);
                }
            }
            if (this.pendingMetadata != null && this.pendingMetadataTimestamp <= this.currentPositionUs) {
                invokeRenderer(this.pendingMetadata);
                this.pendingMetadata = null;
            }
        } catch (IOException e2) {
            throw new ExoPlaybackException(e2);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected void onDisabled() {
        this.pendingMetadata = null;
        this.source.disable(this.trackIndex);
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected long getDurationUs() {
        return this.source.getTrackInfo(this.trackIndex).durationUs;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected long getCurrentPositionUs() {
        return this.currentPositionUs;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected long getBufferedPositionUs() {
        return -3L;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected boolean isEnded() {
        return this.inputStreamEnded;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.TrackRenderer
    protected boolean isReady() {
        return true;
    }

    private void invokeRenderer(T metadata) {
        if (this.metadataHandler != null) {
            this.metadataHandler.obtainMessage(0, metadata).sendToTarget();
        } else {
            invokeRendererInternal(metadata);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        switch (msg.what) {
            case 0:
                invokeRendererInternal(msg.obj);
                return true;
            default:
                return false;
        }
    }

    private void invokeRendererInternal(T metadata) {
        this.metadataRenderer.onMetadata(metadata);
    }
}
