package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.util.VisibleForTesting;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
public interface zzsd {
    void close();

    InputStream zzev(String str) throws IOException;
}
