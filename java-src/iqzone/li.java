package iqzone;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: compiled from: DefaultEntry.java */
/* JADX INFO: loaded from: classes4.dex */
public class li<Key, Value> implements Serializable, Map.Entry<Key, Value> {
    private static final long serialVersionUID = 1450937660141010085L;
    private final Key a;
    private volatile Value b;

    public li(Key key, Value value) {
        this.a = key;
        this.b = value;
    }

    @Override // java.util.Map.Entry
    public Key getKey() {
        return this.a;
    }

    @Override // java.util.Map.Entry
    public Value getValue() {
        return this.b;
    }

    @Override // java.util.Map.Entry
    public Value setValue(Value value) {
        this.b = value;
        return value;
    }
}
