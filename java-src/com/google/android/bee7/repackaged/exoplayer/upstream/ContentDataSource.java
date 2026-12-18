package com.google.android.bee7.repackaged.exoplayer.upstream;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import com.google.android.bee7.repackaged.exoplayer.util.Assertions;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentDataSource implements UriDataSource {
    private long bytesRemaining;
    private InputStream inputStream;
    private final TransferListener listener;
    private boolean opened;
    private final ContentResolver resolver;
    private String uriString;

    /* JADX INFO: loaded from: classes5.dex */
    public static class ContentDataSourceException extends IOException {
        public ContentDataSourceException(IOException cause) {
            super(cause);
        }
    }

    public ContentDataSource(Context context, TransferListener listener) {
        this.resolver = context.getContentResolver();
        this.listener = listener;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.DataSource
    public long open(DataSpec dataSpec) throws ContentDataSourceException {
        try {
            this.uriString = dataSpec.uri.toString();
            AssetFileDescriptor assetFd = this.resolver.openAssetFileDescriptor(dataSpec.uri, CampaignEx.JSON_KEY_AD_R);
            this.inputStream = new FileInputStream(assetFd.getFileDescriptor());
            long skipped = this.inputStream.skip(dataSpec.position);
            Assertions.checkState(skipped == dataSpec.position);
            this.bytesRemaining = dataSpec.length == -1 ? this.inputStream.available() : dataSpec.length;
            if (this.bytesRemaining < 0) {
                throw new EOFException();
            }
            this.opened = true;
            if (this.listener != null) {
                this.listener.onTransferStart();
            }
            return this.bytesRemaining;
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.DataSource
    public int read(byte[] buffer, int offset, int readLength) throws ContentDataSourceException {
        if (this.bytesRemaining == 0) {
            return -1;
        }
        try {
            int bytesRead = this.inputStream.read(buffer, offset, (int) Math.min(this.bytesRemaining, readLength));
            if (bytesRead > 0) {
                this.bytesRemaining -= (long) bytesRead;
                if (this.listener != null) {
                    this.listener.onBytesTransferred(bytesRead);
                    return bytesRead;
                }
                return bytesRead;
            }
            return bytesRead;
        } catch (IOException e) {
            throw new ContentDataSourceException(e);
        }
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.UriDataSource
    public String getUri() {
        return this.uriString;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.upstream.DataSource
    public void close() throws ContentDataSourceException {
        this.uriString = null;
        try {
            if (this.inputStream != null) {
                try {
                    this.inputStream.close();
                    this.inputStream = null;
                    if (this.opened) {
                        this.opened = false;
                        if (this.listener != null) {
                            this.listener.onTransferEnd();
                        }
                    }
                } catch (IOException e) {
                    throw new ContentDataSourceException(e);
                }
            }
        } catch (Throwable th) {
            this.inputStream = null;
            if (this.opened) {
                this.opened = false;
                if (this.listener != null) {
                    this.listener.onTransferEnd();
                }
            }
            throw th;
        }
    }
}
