package com.google.android.bee7.repackaged.exoplayer.metadata;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public interface MetadataParser<T> {
    boolean canParse(String str);

    T parse(byte[] bArr, int i) throws IOException;
}
