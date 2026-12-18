package com.google.android.bee7.repackaged.exoplayer.extractor;

import com.google.android.bee7.repackaged.exoplayer.upstream.DataSource;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class DefaultExtractorInput implements ExtractorInput {
    private static final byte[] SCRATCH_SPACE = new byte[4096];
    private final DataSource dataSource;
    private long length;
    private long position;

    public DefaultExtractorInput(DataSource dataSource, long position, long length) {
        this.dataSource = dataSource;
        this.position = position;
        this.length = length;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput
    public int read(byte[] target, int offset, int length) throws InterruptedException, IOException {
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        int bytesRead = this.dataSource.read(target, offset, length);
        if (bytesRead == -1) {
            return -1;
        }
        this.position += (long) bytesRead;
        return bytesRead;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput
    public boolean readFully(byte[] target, int offset, int length, boolean allowEndOfInput) throws InterruptedException, IOException {
        int remaining = length;
        while (remaining > 0) {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            int bytesRead = this.dataSource.read(target, offset, remaining);
            if (bytesRead == -1) {
                if (allowEndOfInput && remaining == length) {
                    return false;
                }
                throw new EOFException();
            }
            offset += bytesRead;
            remaining -= bytesRead;
        }
        this.position += (long) length;
        return true;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput
    public void skipFully(int length) throws InterruptedException, IOException {
        int remaining = length;
        while (remaining > 0) {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            int bytesRead = this.dataSource.read(SCRATCH_SPACE, 0, Math.min(SCRATCH_SPACE.length, remaining));
            if (bytesRead == -1) {
                throw new EOFException();
            }
            remaining -= bytesRead;
        }
        this.position += (long) length;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput
    public long getPosition() {
        return this.position;
    }

    @Override // com.google.android.bee7.repackaged.exoplayer.extractor.ExtractorInput
    public long getLength() {
        return this.length;
    }
}
