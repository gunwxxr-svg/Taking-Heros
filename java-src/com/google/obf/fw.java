package com.google.obf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fw implements ex {
    private final ff a;
    private final ef b;
    private final fg c;
    private final fr d;

    /* JADX INFO: compiled from: IMASDK */
    static abstract class b {
        final String h;
        final boolean i;
        final boolean j;

        protected b(String str, boolean z, boolean z2) {
            this.h = str;
            this.i = z;
            this.j = z2;
        }

        abstract void a(ge geVar, Object obj) throws IllegalAccessException, IOException;

        abstract void a(gg ggVar, Object obj) throws IllegalAccessException, IOException;

        abstract boolean a(Object obj) throws IllegalAccessException, IOException;
    }

    public fw(ff ffVar, ef efVar, fg fgVar, fr frVar) {
        this.a = ffVar;
        this.b = efVar;
        this.c = fgVar;
        this.d = frVar;
    }

    /* JADX INFO: compiled from: IMASDK */
    public static final class a<T> extends ew<T> {
        private final fk<T> a;
        private final Map<String, b> b;

        a(fk<T> fkVar, Map<String, b> map) {
            this.a = fkVar;
            this.b = map;
        }

        @Override // com.google.obf.ew
        public T read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            T tA = this.a.a();
            try {
                geVar.c();
                while (geVar.e()) {
                    b bVar = this.b.get(geVar.g());
                    if (bVar == null || !bVar.j) {
                        geVar.n();
                    } else {
                        bVar.a(geVar, tA);
                    }
                }
                geVar.d();
                return tA;
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (IllegalStateException e2) {
                throw new eu(e2);
            }
        }

        @Override // com.google.obf.ew
        public void write(gg ggVar, T t) throws IOException {
            if (t == null) {
                ggVar.f();
                return;
            }
            ggVar.d();
            try {
                for (b bVar : this.b.values()) {
                    if (bVar.a(t)) {
                        ggVar.a(bVar.h);
                        bVar.a(ggVar, t);
                    }
                }
                ggVar.e();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    public boolean a(Field field, boolean z) {
        return a(field, z, this.c);
    }

    static boolean a(Field field, boolean z, fg fgVar) {
        return (fgVar.a(field.getType(), z) || fgVar.a(field, z)) ? false : true;
    }

    private List<String> a(Field field) {
        fa faVar = (fa) field.getAnnotation(fa.class);
        if (faVar == null) {
            return Collections.singletonList(this.b.a(field));
        }
        String strA = faVar.a();
        String[] strArrB = faVar.b();
        if (strArrB.length == 0) {
            return Collections.singletonList(strA);
        }
        ArrayList arrayList = new ArrayList(strArrB.length + 1);
        arrayList.add(strA);
        for (String str : strArrB) {
            arrayList.add(str);
        }
        return arrayList;
    }

    @Override // com.google.obf.ex
    public <T> ew<T> a(eg egVar, gd<T> gdVar) {
        Class<? super T> clsA = gdVar.a();
        if (!Object.class.isAssignableFrom(clsA)) {
            return null;
        }
        return new a(this.a.a(gdVar), a(egVar, (gd<?>) gdVar, (Class<?>) clsA));
    }

    private b a(final eg egVar, final Field field, String str, final gd<?> gdVar, boolean z, boolean z2) {
        final boolean zA = fl.a((Type) gdVar.a());
        ez ezVar = (ez) field.getAnnotation(ez.class);
        final ew<?> ewVarA = null;
        if (ezVar != null) {
            ewVarA = this.d.a(this.a, egVar, gdVar, ezVar);
        }
        final boolean z3 = ewVarA != null;
        if (ewVarA == null) {
            ewVarA = egVar.a((gd) gdVar);
        }
        return new b(str, z, z2) { // from class: com.google.obf.fw.1
            @Override // com.google.obf.fw.b
            void a(gg ggVar, Object obj) throws IllegalAccessException, IOException {
                (z3 ? ewVarA : new ga(egVar, ewVarA, gdVar.b())).write(ggVar, field.get(obj));
            }

            @Override // com.google.obf.fw.b
            void a(ge geVar, Object obj) throws IllegalAccessException, IOException {
                Object obj2 = ewVarA.read(geVar);
                if (obj2 != null || !zA) {
                    field.set(obj, obj2);
                }
            }

            @Override // com.google.obf.fw.b
            public boolean a(Object obj) throws IllegalAccessException, IOException {
                return this.i && field.get(obj) != obj;
            }
        };
    }

    private Map<String, b> a(eg egVar, gd<?> gdVar, Class<?> cls) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type typeB = gdVar.b();
        while (cls != Object.class) {
            for (Field field : cls.getDeclaredFields()) {
                boolean zA = a(field, true);
                boolean zA2 = a(field, false);
                if (zA || zA2) {
                    field.setAccessible(true);
                    Type typeA = fe.a(gdVar.b(), cls, field.getGenericType());
                    List<String> listA = a(field);
                    b bVar = null;
                    int i = 0;
                    while (i < listA.size()) {
                        String str = listA.get(i);
                        if (i != 0) {
                            zA = false;
                        }
                        b bVar2 = (b) linkedHashMap.put(str, a(egVar, field, str, gd.a(typeA), zA, zA2));
                        if (bVar != null) {
                            bVar2 = bVar;
                        }
                        i++;
                        bVar = bVar2;
                    }
                    if (bVar != null) {
                        throw new IllegalArgumentException(typeB + " declares multiple JSON fields named " + bVar.h);
                    }
                }
            }
            gdVar = gd.a(fe.a(gdVar.b(), cls, cls.getGenericSuperclass()));
            cls = gdVar.a();
        }
        return linkedHashMap;
    }
}
