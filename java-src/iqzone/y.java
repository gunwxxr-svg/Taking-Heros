package iqzone;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: PropertyStates.java */
/* JADX INFO: loaded from: classes5.dex */
public class y {
    private final Map<String, String> a;
    private Set<z> b = new HashSet();

    public y(Map<String, String> initialValues) {
        this.a = new HashMap(initialValues);
    }

    public synchronized void a(String property, String updatedState) {
        String previousState = this.a.get(property);
        this.a.put(property, updatedState);
        for (z listener : this.b) {
            listener.a(property, updatedState, previousState);
        }
    }

    public synchronized void a(z listener) {
        this.b.add(listener);
        for (Map.Entry<String, String> entry : this.a.entrySet()) {
            listener.a(entry.getKey(), entry.getValue(), null);
        }
    }

    public synchronized String a(String key) {
        return this.a.get(key);
    }

    public synchronized Map<String, String> a() {
        return new HashMap(this.a);
    }
}
