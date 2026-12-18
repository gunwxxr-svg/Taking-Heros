package com.google.obf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class kd {
    public static final String a = String.valueOf('.');
    public static final String b = String.valueOf('$');
    private static final Map<String, Class<?>> c = new HashMap();
    private static final Map<Class<?>, Class<?>> d;
    private static final Map<Class<?>, Class<?>> e;
    private static final Map<String, String> f;
    private static final Map<String, String> g;

    public static boolean a(Class<?> cls) {
        if (cls == null) {
            return false;
        }
        return cls.isPrimitive() || b(cls);
    }

    public static boolean b(Class<?> cls) {
        return e.containsKey(cls);
    }

    static {
        c.put(SchemaSymbols.ATTVAL_BOOLEAN, Boolean.TYPE);
        c.put(SchemaSymbols.ATTVAL_BYTE, Byte.TYPE);
        c.put("char", Character.TYPE);
        c.put(SchemaSymbols.ATTVAL_SHORT, Short.TYPE);
        c.put(SchemaSymbols.ATTVAL_INT, Integer.TYPE);
        c.put(SchemaSymbols.ATTVAL_LONG, Long.TYPE);
        c.put(SchemaSymbols.ATTVAL_DOUBLE, Double.TYPE);
        c.put(SchemaSymbols.ATTVAL_FLOAT, Float.TYPE);
        c.put("void", Void.TYPE);
        d = new HashMap();
        d.put(Boolean.TYPE, Boolean.class);
        d.put(Byte.TYPE, Byte.class);
        d.put(Character.TYPE, Character.class);
        d.put(Short.TYPE, Short.class);
        d.put(Integer.TYPE, Integer.class);
        d.put(Long.TYPE, Long.class);
        d.put(Double.TYPE, Double.class);
        d.put(Float.TYPE, Float.class);
        d.put(Void.TYPE, Void.TYPE);
        e = new HashMap();
        for (Map.Entry<Class<?>, Class<?>> entry : d.entrySet()) {
            Class<?> key = entry.getKey();
            Class<?> value = entry.getValue();
            if (!key.equals(value)) {
                e.put(value, key);
            }
        }
        HashMap map = new HashMap();
        map.put(SchemaSymbols.ATTVAL_INT, "I");
        map.put(SchemaSymbols.ATTVAL_BOOLEAN, "Z");
        map.put(SchemaSymbols.ATTVAL_FLOAT, "F");
        map.put(SchemaSymbols.ATTVAL_LONG, "J");
        map.put(SchemaSymbols.ATTVAL_SHORT, "S");
        map.put(SchemaSymbols.ATTVAL_BYTE, "B");
        map.put(SchemaSymbols.ATTVAL_DOUBLE, "D");
        map.put("char", "C");
        HashMap map2 = new HashMap();
        for (Map.Entry entry2 : map.entrySet()) {
            map2.put(entry2.getValue(), entry2.getKey());
        }
        f = Collections.unmodifiableMap(map);
        g = Collections.unmodifiableMap(map2);
    }
}
