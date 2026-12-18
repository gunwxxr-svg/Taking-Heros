package iqzone;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class kb implements jr {
    final LinkedHashMap<String, Bitmap> b;
    private final int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;

    public kb(Context context) {
        this(kt.c(context));
    }

    public kb(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Max size must be positive.");
        }
        this.c = maxSize;
        this.b = new LinkedHashMap<>(0, 0.75f, true);
    }

    @Override // iqzone.jr
    public Bitmap a(String key) {
        if (key == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            Bitmap mapValue = this.b.get(key);
            if (mapValue != null) {
                this.g++;
                return mapValue;
            }
            this.h++;
            return null;
        }
    }

    @Override // iqzone.jr
    public void a(String key, Bitmap bitmap) {
        if (key == null || bitmap == null) {
            throw new NullPointerException("key == null || bitmap == null");
        }
        synchronized (this) {
            this.e++;
            this.d += kt.a(bitmap);
            Bitmap previous = this.b.put(key, bitmap);
            if (previous != null) {
                this.d -= kt.a(previous);
            }
        }
        a(this.c);
    }

    private void a(int maxSize) {
        while (true) {
            synchronized (this) {
                if (this.d < 0 || (this.b.isEmpty() && this.d != 0)) {
                    break;
                }
                if (this.d > maxSize && !this.b.isEmpty()) {
                    Map.Entry<String, Bitmap> toEvict = this.b.entrySet().iterator().next();
                    String key = toEvict.getKey();
                    Bitmap value = toEvict.getValue();
                    this.b.remove(key);
                    this.d -= kt.a(value);
                    this.f++;
                } else {
                    return;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    @Override // iqzone.jr
    public final synchronized int a() {
        return this.d;
    }

    @Override // iqzone.jr
    public final synchronized int b() {
        return this.c;
    }
}
