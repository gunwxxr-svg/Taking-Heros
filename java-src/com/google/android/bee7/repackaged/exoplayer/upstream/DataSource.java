package com.google.android.bee7.repackaged.exoplayer.upstream;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface DataSource {
    void close() throws IOException;

    long open(DataSpec dataSpec) throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;
}
