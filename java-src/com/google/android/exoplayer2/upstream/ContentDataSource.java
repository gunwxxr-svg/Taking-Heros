package com.google.android.exoplayer2.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ExoPlayerFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentDataSource implements DataSource {
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private FileInputStream inputStream;
    private final TransferListener<? super ContentDataSource> listener;
    private boolean opened;
    private final ContentResolver resolver;
    private Uri uri;

    /* JADX INFO: loaded from: classes2.dex */
    public static class ContentDataSourceException extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        public ContentDataSourceException(IOException cause) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException;-><init>(Ljava/io/IOException;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(cause, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException;-><init>(Ljava/io/IOException;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private ContentDataSourceException(IOException p1, StartTimeStats p2) {
            super("SafeDK: SDK com.google.android.exoplayer has been disabled");
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException;-><init>(Ljava/io/IOException;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/upstream/ContentDataSource$ContentDataSourceException;-><init>(Ljava/io/IOException;)V")) {
                super(p1);
            }
        }
    }

    public ContentDataSource(Context context) {
        this(context, null);
    }

    public ContentDataSource(Context context, TransferListener<? super ContentDataSource> listener) {
        this.resolver = context.getContentResolver();
        this.listener = listener;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws ContentDataSourceException {
        try {
            this.uri = dataSpec.uri;
            this.assetFileDescriptor = this.resolver.openAssetFileDescriptor(this.uri, CampaignEx.JSON_KEY_AD_R);
            if (this.assetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.uri);
            }
            this.inputStream = ExoPlayerFilesBridge.fileInputStreamCtor(this.assetFileDescriptor.getFileDescriptor());
            long assetStartOffset = this.assetFileDescriptor.getStartOffset();
            long skipped = this.inputStream.skip(dataSpec.position + assetStartOffset) - assetStartOffset;
            if (skipped != dataSpec.position) {
                throw new EOFException();
            }
            if (dataSpec.length != -1) {
                this.bytesRemaining = dataSpec.length;
            } else {
                long assetFileDescriptorLength = this.assetFileDescriptor.getLength();
                if (assetFileDescriptorLength == -1) {
                    FileChannel channel = this.inputStream.getChannel();
                    long channelSize = channel.size();
                    this.bytesRemaining = channelSize == 0 ? -1L : channelSize - channel.position();
                } else {
                    this.bytesRemaining = assetFileDescriptorLength - skipped;
                }
            }
            this.opened = true;
            if (this.listener != null) {
                this.listener.onTransferStart(this, dataSpec);
            }
            return this.bytesRemaining;
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) throws ContentDataSourceException {
        if (readLength == 0) {
            return 0;
        }
        if (this.bytesRemaining == 0) {
            return -1;
        }
        try {
            int bytesToRead = this.bytesRemaining == -1 ? readLength : (int) Math.min(this.bytesRemaining, readLength);
            int bytesRead = ExoPlayerFilesBridge.fileInputStreamRead(this.inputStream, buffer, offset, bytesToRead);
            if (bytesRead == -1) {
                if (this.bytesRemaining != -1) {
                    throw new ContentDataSourceException(new EOFException());
                }
                return -1;
            }
            if (this.bytesRemaining != -1) {
                this.bytesRemaining -= (long) bytesRead;
            }
            if (this.listener != null) {
                this.listener.onBytesTransferred(this, bytesRead);
                return bytesRead;
            }
            return bytesRead;
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public Uri getUri() {
        return this.uri;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004b */
    @Override // com.google.android.exoplayer2.upstream.DataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void close() throws com.google.android.exoplayer2.upstream.ContentDataSource.ContentDataSourceException {
        /*
            r5 = this;
            r4 = 0
            r3 = 0
            r5.uri = r3
            java.io.FileInputStream r1 = r5.inputStream     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
            if (r1 == 0) goto Ld
            java.io.FileInputStream r1 = r5.inputStream     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
            r1.close()     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
        Ld:
            r5.inputStream = r3
            android.content.res.AssetFileDescriptor r1 = r5.assetFileDescriptor     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L31
            if (r1 == 0) goto L18
            android.content.res.AssetFileDescriptor r1 = r5.assetFileDescriptor     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L31
            r1.close()     // Catch: java.io.IOException -> L2a java.lang.Throwable -> L31
        L18:
            r5.assetFileDescriptor = r3
            boolean r1 = r5.opened
            if (r1 == 0) goto L29
            r5.opened = r4
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r1 = r5.listener
            if (r1 == 0) goto L29
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r1 = r5.listener
            r1.onTransferEnd(r5)
        L29:
            return
        L2a:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r1 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L31
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L31
            throw r1     // Catch: java.lang.Throwable -> L31
        L31:
            r1 = move-exception
            r5.assetFileDescriptor = r3
            boolean r2 = r5.opened
            if (r2 == 0) goto L43
            r5.opened = r4
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r2 = r5.listener
            if (r2 == 0) goto L43
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r2 = r5.listener
            r2.onTransferEnd(r5)
        L43:
            throw r1
        L44:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r1 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L4b
            throw r1     // Catch: java.lang.Throwable -> L4b
        L4b:
            r1 = move-exception
            r5.inputStream = r3
            android.content.res.AssetFileDescriptor r2 = r5.assetFileDescriptor     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L70
            if (r2 == 0) goto L57
            android.content.res.AssetFileDescriptor r2 = r5.assetFileDescriptor     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L70
            r2.close()     // Catch: java.io.IOException -> L69 java.lang.Throwable -> L70
        L57:
            r5.assetFileDescriptor = r3
            boolean r2 = r5.opened
            if (r2 == 0) goto L68
            r5.opened = r4
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r2 = r5.listener
            if (r2 == 0) goto L68
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r2 = r5.listener
            r2.onTransferEnd(r5)
        L68:
            throw r1
        L69:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException r1 = new com.google.android.exoplayer2.upstream.ContentDataSource$ContentDataSourceException     // Catch: java.lang.Throwable -> L70
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L70
            throw r1     // Catch: java.lang.Throwable -> L70
        L70:
            r1 = move-exception
            r5.assetFileDescriptor = r3
            boolean r2 = r5.opened
            if (r2 == 0) goto L82
            r5.opened = r4
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r2 = r5.listener
            if (r2 == 0) goto L82
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.ContentDataSource> r2 = r5.listener
            r2.onTransferEnd(r5)
        L82:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.ContentDataSource.close():void");
    }
}
