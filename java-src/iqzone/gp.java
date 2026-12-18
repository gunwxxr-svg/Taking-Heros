package iqzone;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DefaultRenderEngine.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class gp implements gq {
    private final Map<String, String> a;

    public gp(Map<String, String> properties) {
        this.a = new HashMap(properties);
    }

    public Map<String, String> d() {
        return jm.a(this.a);
    }
}
