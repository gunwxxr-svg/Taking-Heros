package com.applovin.impl.sdk;

/* JADX INFO: loaded from: classes4.dex */
final class ac {
    private long a;
    private long b;
    private long c;
    private long d;

    ac() {
    }

    long a() {
        return this.a;
    }

    void a(long j) {
        this.a += j;
    }

    long b() {
        return this.b;
    }

    void b(long j) {
        this.b += j;
    }

    void c() {
        this.c++;
    }

    void d() {
        this.d++;
    }

    long e() {
        return this.c;
    }

    long f() {
        return this.d;
    }

    public String toString() {
        return "CacheStatsTracker{totalDownloadedBytes=" + this.a + ", totalCachedBytes=" + this.b + ", htmlResourceCacheSuccessCount=" + this.c + ", htmlResourceCacheFailureCount=" + this.d + '}';
    }
}
