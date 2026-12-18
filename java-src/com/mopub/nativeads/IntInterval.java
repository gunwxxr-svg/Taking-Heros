package com.mopub.nativeads;

import android.support.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class IntInterval implements Comparable<IntInterval> {
    private int length;
    private int start;

    public IntInterval(int start, int length) {
        this.start = start;
        this.length = length;
    }

    public int getStart() {
        return this.start;
    }

    public int getLength() {
        return this.length;
    }

    public void setStart(int start) {
        this.start = start;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public boolean equals(int start, int length) {
        return this.start == start && this.length == length;
    }

    public String toString() {
        return "{start : " + this.start + ", length : " + this.length + "}";
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IntInterval)) {
            return false;
        }
        IntInterval other = (IntInterval) o;
        return this.start == other.start && this.length == other.length;
    }

    public int hashCode() {
        int result = this.start + 899;
        return (result * 31) + this.length;
    }

    @Override // java.lang.Comparable
    public int compareTo(@Nullable IntInterval another) {
        return this.start == another.start ? this.length - another.length : this.start - another.start;
    }
}
