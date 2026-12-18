package iqzone;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CollectionUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class jm {
    public static final <Key, Value> Map<Key, Value> a(Map<Key, Value> properties) {
        Map<Key, Value> returnVal = new HashMap<>(properties.size());
        Set<Key> keys = properties.keySet();
        for (Key key : keys) {
            returnVal.put(key, properties.get(key));
        }
        return returnVal;
    }
}
