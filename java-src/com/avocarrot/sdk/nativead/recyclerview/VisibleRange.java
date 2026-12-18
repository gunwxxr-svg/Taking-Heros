package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.annotation.VisibleForTesting;
import android.util.Printer;

/* JADX INFO: loaded from: classes3.dex */
final class VisibleRange {
    private static final int MIN = 0;

    @VisibleForTesting
    int end;

    @VisibleForTesting
    int start;

    VisibleRange() {
        this.start = -1;
        this.end = -1;
    }

    VisibleRange(int start, int end) {
        this.start = -1;
        this.end = -1;
        this.start = Math.max(start, 0);
        this.end = Math.max(end, this.start);
    }

    boolean set(int start, int end) {
        return set(new VisibleRange(start, end));
    }

    private boolean set(@NonNull VisibleRange visibleRange) {
        if (this.start == visibleRange.start && this.end == visibleRange.end) {
            return false;
        }
        this.start = visibleRange.start;
        this.end = visibleRange.end;
        return true;
    }

    void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + toString());
    }

    public String toString() {
        return "VisibleRange{start=" + this.start + ", end=" + this.end + '}';
    }
}
