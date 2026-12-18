package iqzone;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ListCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class mm<Key, Value> implements mb<Key, Value> {
    private final List<mb<Key, Value>> a;
    private final boolean b;

    public mm(List<mb<Key, Value>> caches, boolean pullThrough) {
        if (caches == null) {
            throw new NullPointerException("<ListCache><1>, Caches cannot be null");
        }
        if (caches.contains(null)) {
            throw new NullPointerException("<ListCache><2>, caches cannot contain null");
        }
        this.b = pullThrough;
        this.a = new ArrayList(caches);
    }

    @Override // iqzone.mt
    public boolean b(Key key) throws lp {
        if (key == null) {
            throw new NullPointerException("<ListCache><3>, key cannot be null");
        }
        for (mb<Key, Value> cache : this.a) {
            if (cache.b(key)) {
                return true;
            }
        }
        return false;
    }

    @Override // iqzone.mt
    public Value a(Key key) throws lp {
        if (key == null) {
            throw new NullPointerException("<ListCache><4>, key cannot be null");
        }
        int i = 0;
        int size = this.a.size();
        Value returnVal = null;
        while (i < size) {
            mb<Key, Value> cache = this.a.get(i);
            Value fromCache = cache.a(key);
            if (fromCache == null) {
                i++;
            } else {
                returnVal = fromCache;
                break;
            }
        }
        if (returnVal != null && this.b) {
            for (int i2 = i - 1; i2 >= 0; i2--) {
                mb<Key, Value> cache2 = this.a.get(i2);
                cache2.a(key, returnVal);
            }
        }
        return returnVal;
    }

    @Override // iqzone.mb
    public void a() throws lp {
        for (mb<Key, Value> cache : this.a) {
            cache.a();
        }
    }

    @Override // iqzone.mb
    public void c(Key key) throws lp {
        if (key == null) {
            throw new NullPointerException("<ListCache><8>, key cannot be null");
        }
        for (mb<Key, Value> cache : this.a) {
            cache.c(key);
        }
    }

    @Override // iqzone.mb
    public void a(Key key, Value value) throws lp {
        if (key == null) {
            throw new NullPointerException("<ListCache><9>, key cannot be null");
        }
        for (mb<Key, Value> cache : this.a) {
            cache.a(key, value);
        }
    }
}
