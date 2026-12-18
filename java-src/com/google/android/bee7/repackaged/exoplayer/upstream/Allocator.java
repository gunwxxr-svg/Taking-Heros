package com.google.android.bee7.repackaged.exoplayer.upstream;

/* JADX INFO: loaded from: classes2.dex */
public interface Allocator {
    Allocation allocate();

    int getIndividualAllocationLength();

    int getTotalBytesAllocated();

    void release(Allocation allocation);

    void trim(int i);
}
