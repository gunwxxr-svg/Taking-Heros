package iqzone;

import java.io.PrintWriter;

/* JADX INFO: compiled from: StatsSnapshot.java */
/* JADX INFO: loaded from: classes4.dex */
public class kq {
    public final int a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;
    public final long n;

    public kq(int maxSize, int size, long cacheHits, long cacheMisses, long totalDownloadSize, long totalOriginalBitmapSize, long totalTransformedBitmapSize, long averageDownloadSize, long averageOriginalBitmapSize, long averageTransformedBitmapSize, int downloadCount, int originalBitmapCount, int transformedBitmapCount, long timeStamp) {
        this.a = maxSize;
        this.b = size;
        this.c = cacheHits;
        this.d = cacheMisses;
        this.e = totalDownloadSize;
        this.f = totalOriginalBitmapSize;
        this.g = totalTransformedBitmapSize;
        this.h = averageDownloadSize;
        this.i = averageOriginalBitmapSize;
        this.j = averageTransformedBitmapSize;
        this.k = downloadCount;
        this.l = originalBitmapCount;
        this.m = transformedBitmapCount;
        this.n = timeStamp;
    }

    public void a(PrintWriter writer) {
        writer.println("===============BEGIN PICASSO STATS ===============");
        writer.println("Memory Cache Stats");
        writer.print("  Max Cache Size: ");
        writer.println(this.a);
        writer.print("  Cache Size: ");
        writer.println(this.b);
        writer.print("  Cache % Full: ");
        writer.println((int) Math.ceil((this.b / this.a) * 100.0f));
        writer.print("  Cache Hits: ");
        writer.println(this.c);
        writer.print("  Cache Misses: ");
        writer.println(this.d);
        writer.println("Network Stats");
        writer.print("  Download Count: ");
        writer.println(this.k);
        writer.print("  Total Download Size: ");
        writer.println(this.e);
        writer.print("  Average Download Size: ");
        writer.println(this.h);
        writer.println("Bitmap Stats");
        writer.print("  Total Bitmaps Decoded: ");
        writer.println(this.l);
        writer.print("  Total Bitmap Size: ");
        writer.println(this.f);
        writer.print("  Total Transformed Bitmaps: ");
        writer.println(this.m);
        writer.print("  Total Transformed Bitmap Size: ");
        writer.println(this.g);
        writer.print("  Average Bitmap Size: ");
        writer.println(this.i);
        writer.print("  Average Transformed Bitmap Size: ");
        writer.println(this.j);
        writer.println("===============END PICASSO STATS ===============");
        writer.flush();
    }

    public String toString() {
        return "StatsSnapshot{maxSize=" + this.a + ", size=" + this.b + ", cacheHits=" + this.c + ", cacheMisses=" + this.d + ", downloadCount=" + this.k + ", totalDownloadSize=" + this.e + ", averageDownloadSize=" + this.h + ", totalOriginalBitmapSize=" + this.f + ", totalTransformedBitmapSize=" + this.g + ", averageOriginalBitmapSize=" + this.i + ", averageTransformedBitmapSize=" + this.j + ", originalBitmapCount=" + this.l + ", transformedBitmapCount=" + this.m + ", timeStamp=" + this.n + '}';
    }
}
