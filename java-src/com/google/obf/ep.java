package com.google.obf;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class ep extends em {
    private final fj<String, em> a = new fj<>();

    public void a(String str, em emVar) {
        if (emVar == null) {
            emVar = eo.a;
        }
        this.a.put(str, emVar);
    }

    public Set<Map.Entry<String, em>> o() {
        return this.a.entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || ((obj instanceof ep) && ((ep) obj).a.equals(this.a));
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
