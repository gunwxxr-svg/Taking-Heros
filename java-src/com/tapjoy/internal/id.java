package com.tapjoy.internal;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes2.dex */
public interface id extends Closeable, Flushable {
    void a(ht htVar, long j);

    @Override // java.io.Closeable, java.lang.AutoCloseable, com.tapjoy.internal.ie
    void close();

    void flush();
}
