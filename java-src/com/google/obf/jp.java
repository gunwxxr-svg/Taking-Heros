package com.google.obf;

import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public final class jp {

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: com.google.obf.jp$1, reason: invalid class name */
    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass1<K, V> extends jw<Map.Entry<K, V>, K> {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.obf.jw
        public K a(Map.Entry<K, V> entry) {
            return entry.getKey();
        }
    }

    static <V> ix<Map.Entry<?, V>, V> a() {
        return a.VALUE;
    }

    static boolean a(Map<?, ?> map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes4.dex */
    private enum a implements ix<Map.Entry<?, ?>, Object> {
        KEY { // from class: com.google.obf.jp.a.1
            @Override // com.google.obf.ix
            public Object a(Map.Entry<?, ?> entry) {
                return entry.getKey();
            }
        },
        VALUE { // from class: com.google.obf.jp.a.2
            @Override // com.google.obf.ix
            public Object a(Map.Entry<?, ?> entry) {
                return entry.getValue();
            }
        };

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }
    }

    static String a(Map<?, ?> map) {
        StringBuilder sbAppend = jg.a(map.size()).append('{');
        boolean z = true;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            if (!z) {
                sbAppend.append(", ");
            }
            z = false;
            sbAppend.append(entry.getKey()).append('=').append(entry.getValue());
        }
        return sbAppend.append('}').toString();
    }
}
