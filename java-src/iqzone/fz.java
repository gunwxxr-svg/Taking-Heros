package iqzone;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: SolicitRequest.java */
/* JADX INFO: loaded from: classes3.dex */
public class fz implements Serializable {
    private static final long serialVersionUID = 8769973769685784054L;
    private final String a;
    private final Map<String, String> b;
    private final String c;
    private final String d;
    private final Map<String, String> e;

    public fz(String URL, String body, String method, Map<String, String> requestProperties, Map<String, String> headers) {
        this.c = body;
        this.d = method;
        this.a = URL;
        this.e = new HashMap(requestProperties);
        this.b = new HashMap(headers);
    }

    public String a() {
        return this.a;
    }

    public Map<String, String> b() {
        return new HashMap(this.b);
    }

    public Map<String, String> c() {
        return new HashMap(this.e);
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }
}
