package iqzone;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: compiled from: KeyEncodingCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class ml<Value> implements mb<String, Value> {
    private final mb<String, Value> a;
    private final String b = "UTF-8";

    public ml(mb<String, Value> internal) {
        this.a = internal;
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean b(String key) throws lp {
        return this.a.b(key);
    }

    @Override // iqzone.mt
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Value a(String key) throws lp {
        try {
            return this.a.a(URLEncoder.encode(key, this.b));
        } catch (UnsupportedEncodingException e) {
            throw new lp("<KeyEncodingCache><1>, " + e);
        }
    }

    @Override // iqzone.mb
    public void a() throws lp {
        this.a.a();
    }

    @Override // iqzone.mb
    public void c(String key) throws lp {
        this.a.c(key);
    }

    @Override // iqzone.mb
    public void a(String key, Value value) throws lp {
        this.a.a(key, value);
    }
}
