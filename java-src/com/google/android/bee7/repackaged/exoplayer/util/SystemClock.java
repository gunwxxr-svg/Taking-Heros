package com.google.android.bee7.repackaged.exoplayer.util;

/* JADX INFO: loaded from: classes2.dex */
public final class SystemClock implements Clock {
    @Override // com.google.android.bee7.repackaged.exoplayer.util.Clock
    public long elapsedRealtime() {
        return android.os.SystemClock.elapsedRealtime();
    }
}
