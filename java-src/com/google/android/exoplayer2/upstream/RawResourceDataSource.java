package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ExoPlayerFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class RawResourceDataSource implements DataSource {
    public static final String RAW_RESOURCE_SCHEME = "rawresource";
    private AssetFileDescriptor assetFileDescriptor;
    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener<? super RawResourceDataSource> listener;
    private boolean opened;
    private final Resources resources;
    private Uri uri;

    /* JADX INFO: loaded from: classes4.dex */
    public static class RawResourceDataSourceException extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        public RawResourceDataSourceException(IOException e) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/io/IOException;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(e, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/io/IOException;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public RawResourceDataSourceException(String message) {
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(message, startTimeStats);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/lang/String;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private RawResourceDataSourceException(String p1, StartTimeStats p2) {
            super("SafeDK: SDK com.google.android.exoplayer has been disabled");
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/lang/String;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/lang/String;)V")) {
                super(p1);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private RawResourceDataSourceException(IOException p1, StartTimeStats p2) {
            super("SafeDK: SDK com.google.android.exoplayer has been disabled");
            Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/io/IOException;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/upstream/RawResourceDataSource$RawResourceDataSourceException;-><init>(Ljava/io/IOException;)V")) {
                super(p1);
            }
        }
    }

    public static Uri buildRawResourceUri(int rawResourceId) {
        return Uri.parse("rawresource:///" + rawResourceId);
    }

    public RawResourceDataSource(Context context) {
        this(context, null);
    }

    public RawResourceDataSource(Context context, TransferListener<? super RawResourceDataSource> listener) {
        this.resources = context.getResources();
        this.listener = listener;
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public long open(DataSpec dataSpec) throws RawResourceDataSourceException {
        try {
            this.uri = dataSpec.uri;
            if (!TextUtils.equals(RAW_RESOURCE_SCHEME, this.uri.getScheme())) {
                throw new RawResourceDataSourceException("URI must use scheme rawresource");
            }
            try {
                int resourceId = Integer.parseInt(this.uri.getLastPathSegment());
                this.assetFileDescriptor = this.resources.openRawResourceFd(resourceId);
                this.inputStream = ExoPlayerFilesBridge.fileInputStreamCtor(this.assetFileDescriptor.getFileDescriptor());
                this.inputStream.skip(this.assetFileDescriptor.getStartOffset());
                long skipped = this.inputStream.skip(dataSpec.position);
                if (skipped < dataSpec.position) {
                    throw new EOFException();
                }
                if (dataSpec.length != -1) {
                    this.bytesRemaining = dataSpec.length;
                } else {
                    long assetFileDescriptorLength = this.assetFileDescriptor.getLength();
                    this.bytesRemaining = assetFileDescriptorLength != -1 ? assetFileDescriptorLength - dataSpec.position : -1L;
                }
                this.opened = true;
                if (this.listener != null) {
                    this.listener.onTransferStart(this, dataSpec);
                }
                return this.bytesRemaining;
            } catch (NumberFormatException e) {
                throw new RawResourceDataSourceException("Resource identifier must be an integer.");
            }
        } catch (IOException e2) {
            throw new RawResourceDataSourceException(e2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) throws RawResourceDataSourceException {
        if (readLength == 0) {
            return 0;
        }
        if (this.bytesRemaining == 0) {
            return -1;
        }
        try {
            int bytesToRead = this.bytesRemaining == -1 ? readLength : (int) Math.min(this.bytesRemaining, readLength);
            int bytesRead = this.inputStream.read(buffer, offset, bytesToRead);
            if (bytesRead == -1) {
                if (this.bytesRemaining != -1) {
                    throw new RawResourceDataSourceException(new EOFException());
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
            throw new RawResourceDataSourceException(e);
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
    public void close() throws com.google.android.exoplayer2.upstream.RawResourceDataSource.RawResourceDataSourceException {
        /*
            r5 = this;
            r4 = 0
            r3 = 0
            r5.uri = r3
            java.io.InputStream r1 = r5.inputStream     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
            if (r1 == 0) goto Ld
            java.io.InputStream r1 = r5.inputStream     // Catch: java.io.IOException -> L44 java.lang.Throwable -> L4b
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
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r1 = r5.listener
            if (r1 == 0) goto L29
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r1 = r5.listener
            r1.onTransferEnd(r5)
        L29:
            return
        L2a:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r1 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L31
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L31
            throw r1     // Catch: java.lang.Throwable -> L31
        L31:
            r1 = move-exception
            r5.assetFileDescriptor = r3
            boolean r2 = r5.opened
            if (r2 == 0) goto L43
            r5.opened = r4
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r2 = r5.listener
            if (r2 == 0) goto L43
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r2 = r5.listener
            r2.onTransferEnd(r5)
        L43:
            throw r1
        L44:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r1 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L4b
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
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r2 = r5.listener
            if (r2 == 0) goto L68
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r2 = r5.listener
            r2.onTransferEnd(r5)
        L68:
            throw r1
        L69:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException r1 = new com.google.android.exoplayer2.upstream.RawResourceDataSource$RawResourceDataSourceException     // Catch: java.lang.Throwable -> L70
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L70
            throw r1     // Catch: java.lang.Throwable -> L70
        L70:
            r1 = move-exception
            r5.assetFileDescriptor = r3
            boolean r2 = r5.opened
            if (r2 == 0) goto L82
            r5.opened = r4
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r2 = r5.listener
            if (r2 == 0) goto L82
            com.google.android.exoplayer2.upstream.TransferListener<? super com.google.android.exoplayer2.upstream.RawResourceDataSource> r2 = r5.listener
            r2.onTransferEnd(r5)
        L82:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.RawResourceDataSource.close():void");
    }
}
