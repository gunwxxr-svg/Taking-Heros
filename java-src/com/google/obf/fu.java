package com.google.obf;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fu implements ex {
    final boolean a;
    private final ff b;

    public fu(ff ffVar, boolean z) {
        this.b = ffVar;
        this.a = z;
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    private final class a<K, V> extends ew<Map<K, V>> {
        private final ew<K> b;
        private final ew<V> c;
        private final fk<? extends Map<K, V>> d;

        public a(eg egVar, Type type, ew<K> ewVar, Type type2, ew<V> ewVar2, fk<? extends Map<K, V>> fkVar) {
            this.b = new ga(egVar, ewVar, type);
            this.c = new ga(egVar, ewVar2, type2);
            this.d = fkVar;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<K, V> read(ge geVar) throws IOException {
            gf gfVarF = geVar.f();
            if (gfVarF == gf.NULL) {
                geVar.j();
                return null;
            }
            Map<K, V> mapA = this.d.a();
            if (gfVarF == gf.BEGIN_ARRAY) {
                geVar.a();
                while (geVar.e()) {
                    geVar.a();
                    K k = this.b.read(geVar);
                    if (mapA.put(k, this.c.read(geVar)) != null) {
                        throw new eu("duplicate key: " + k);
                    }
                    geVar.b();
                }
                geVar.b();
                return mapA;
            }
            geVar.c();
            while (geVar.e()) {
                fh.a.a(geVar);
                K k2 = this.b.read(geVar);
                if (mapA.put(k2, this.c.read(geVar)) != null) {
                    throw new eu("duplicate key: " + k2);
                }
            }
            geVar.d();
            return mapA;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Map<K, V> map) throws IOException {
            int i = 0;
            if (map == null) {
                ggVar.f();
                return;
            }
            if (!fu.this.a) {
                ggVar.d();
                for (Map.Entry<K, V> entry : map.entrySet()) {
                    ggVar.a(String.valueOf(entry.getKey()));
                    this.c.write(ggVar, entry.getValue());
                }
                ggVar.e();
                return;
            }
            ArrayList arrayList = new ArrayList(map.size());
            ArrayList arrayList2 = new ArrayList(map.size());
            boolean z = false;
            for (Map.Entry<K, V> entry2 : map.entrySet()) {
                em jsonTree = this.b.toJsonTree(entry2.getKey());
                arrayList.add(jsonTree);
                arrayList2.add(entry2.getValue());
                z = (jsonTree.g() || jsonTree.h()) | z;
            }
            if (z) {
                ggVar.b();
                while (i < arrayList.size()) {
                    ggVar.b();
                    fm.a((em) arrayList.get(i), ggVar);
                    this.c.write(ggVar, (V) arrayList2.get(i));
                    ggVar.c();
                    i++;
                }
                ggVar.c();
                return;
            }
            ggVar.d();
            while (i < arrayList.size()) {
                ggVar.a(a((em) arrayList.get(i)));
                this.c.write(ggVar, (V) arrayList2.get(i));
                i++;
            }
            ggVar.e();
        }

        private String a(em emVar) {
            if (emVar.i()) {
                er erVarM = emVar.m();
                if (erVarM.p()) {
                    return String.valueOf(erVarM.a());
                }
                if (erVarM.o()) {
                    return Boolean.toString(erVarM.f());
                }
                if (erVarM.q()) {
                    return erVarM.b();
                }
                throw new AssertionError();
            }
            if (emVar.j()) {
                return "null";
            }
            throw new AssertionError();
        }
    }

    @Override // com.google.obf.ex
    public <T> ew<T> a(eg egVar, gd<T> gdVar) {
        Type typeB = gdVar.b();
        if (!Map.class.isAssignableFrom(gdVar.a())) {
            return null;
        }
        Type[] typeArrB = fe.b(typeB, fe.e(typeB));
        return new a(egVar, typeArrB[0], a(egVar, typeArrB[0]), typeArrB[1], egVar.a((gd) gd.a(typeArrB[1])), this.b.a(gdVar));
    }

    private ew<?> a(eg egVar, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? gb.f : egVar.a((gd) gd.a(type));
    }
}
