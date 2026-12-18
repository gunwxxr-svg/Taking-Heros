package com.google.obf;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class eg {
    private static final gd<?> a = new gd<Object>() { // from class: com.google.obf.eg.1
    };
    private final ThreadLocal<Map<gd<?>, a<?>>> b;
    private final Map<gd<?>, ew<?>> c;
    private final List<ex> d;
    private final ff e;
    private final fg f;
    private final ef g;
    private final boolean h;
    private final boolean i;
    private final boolean j;
    private final boolean k;
    private final boolean l;
    private final fr m;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes2.dex */
    static class a<T> extends ew<T> {
        private ew<T> a;

        a() {
        }

        public void a(ew<T> ewVar) {
            if (this.a != null) {
                throw new AssertionError();
            }
            this.a = ewVar;
        }

        @Override // com.google.obf.ew
        public T read(ge geVar) throws IOException {
            if (this.a == null) {
                throw new IllegalStateException();
            }
            return this.a.read(geVar);
        }

        @Override // com.google.obf.ew
        public void write(gg ggVar, T t) throws IOException {
            if (this.a == null) {
                throw new IllegalStateException();
            }
            this.a.write(ggVar, t);
        }
    }

    public eg() {
        this(fg.a, ee.IDENTITY, Collections.emptyMap(), false, false, false, true, false, false, false, ev.DEFAULT, Collections.emptyList());
    }

    eg(fg fgVar, ef efVar, Map<Type, ei<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, ev evVar, List<ex> list) {
        this.b = new ThreadLocal<>();
        this.c = new ConcurrentHashMap();
        this.e = new ff(map);
        this.f = fgVar;
        this.g = efVar;
        this.h = z;
        this.j = z3;
        this.i = z4;
        this.k = z5;
        this.l = z6;
        ArrayList arrayList = new ArrayList();
        arrayList.add(gb.Y);
        arrayList.add(fv.a);
        arrayList.add(fgVar);
        arrayList.addAll(list);
        arrayList.add(gb.D);
        arrayList.add(gb.m);
        arrayList.add(gb.g);
        arrayList.add(gb.i);
        arrayList.add(gb.k);
        ew<Number> ewVarA = a(evVar);
        arrayList.add(gb.a(Long.TYPE, Long.class, ewVarA));
        arrayList.add(gb.a(Double.TYPE, Double.class, a(z7)));
        arrayList.add(gb.a(Float.TYPE, Float.class, b(z7)));
        arrayList.add(gb.x);
        arrayList.add(gb.o);
        arrayList.add(gb.q);
        arrayList.add(gb.a(AtomicLong.class, a(ewVarA)));
        arrayList.add(gb.a(AtomicLongArray.class, b(ewVarA)));
        arrayList.add(gb.s);
        arrayList.add(gb.z);
        arrayList.add(gb.F);
        arrayList.add(gb.H);
        arrayList.add(gb.a(BigDecimal.class, gb.B));
        arrayList.add(gb.a(BigInteger.class, gb.C));
        arrayList.add(gb.J);
        arrayList.add(gb.L);
        arrayList.add(gb.P);
        arrayList.add(gb.R);
        arrayList.add(gb.W);
        arrayList.add(gb.N);
        arrayList.add(gb.d);
        arrayList.add(fq.a);
        arrayList.add(gb.U);
        arrayList.add(fy.a);
        arrayList.add(fx.a);
        arrayList.add(gb.S);
        arrayList.add(fo.a);
        arrayList.add(gb.b);
        arrayList.add(new fp(this.e));
        arrayList.add(new fu(this.e, z2));
        this.m = new fr(this.e);
        arrayList.add(this.m);
        arrayList.add(gb.Z);
        arrayList.add(new fw(this.e, efVar, fgVar, this.m));
        this.d = Collections.unmodifiableList(arrayList);
    }

    private ew<Number> a(boolean z) {
        return z ? gb.v : new ew<Number>() { // from class: com.google.obf.eg.2
            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Double read(ge geVar) throws IOException {
                if (geVar.f() != gf.NULL) {
                    return Double.valueOf(geVar.k());
                }
                geVar.j();
                return null;
            }

            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void write(gg ggVar, Number number) throws IOException {
                if (number == null) {
                    ggVar.f();
                } else {
                    eg.a(number.doubleValue());
                    ggVar.a(number);
                }
            }
        };
    }

    private ew<Number> b(boolean z) {
        return z ? gb.u : new ew<Number>() { // from class: com.google.obf.eg.3
            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float read(ge geVar) throws IOException {
                if (geVar.f() != gf.NULL) {
                    return Float.valueOf((float) geVar.k());
                }
                geVar.j();
                return null;
            }

            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void write(gg ggVar, Number number) throws IOException {
                if (number == null) {
                    ggVar.f();
                } else {
                    eg.a(number.floatValue());
                    ggVar.a(number);
                }
            }
        };
    }

    static void a(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private static ew<Number> a(ev evVar) {
        return evVar == ev.DEFAULT ? gb.t : new ew<Number>() { // from class: com.google.obf.eg.4
            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Number read(ge geVar) throws IOException {
                if (geVar.f() != gf.NULL) {
                    return Long.valueOf(geVar.l());
                }
                geVar.j();
                return null;
            }

            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void write(gg ggVar, Number number) throws IOException {
                if (number == null) {
                    ggVar.f();
                } else {
                    ggVar.b(number.toString());
                }
            }
        };
    }

    private static ew<AtomicLong> a(final ew<Number> ewVar) {
        return new ew<AtomicLong>() { // from class: com.google.obf.eg.5
            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void write(gg ggVar, AtomicLong atomicLong) throws IOException {
                ewVar.write(ggVar, Long.valueOf(atomicLong.get()));
            }

            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AtomicLong read(ge geVar) throws IOException {
                return new AtomicLong(((Number) ewVar.read(geVar)).longValue());
            }
        }.nullSafe();
    }

    private static ew<AtomicLongArray> b(final ew<Number> ewVar) {
        return new ew<AtomicLongArray>() { // from class: com.google.obf.eg.6
            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void write(gg ggVar, AtomicLongArray atomicLongArray) throws IOException {
                ggVar.b();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    ewVar.write(ggVar, Long.valueOf(atomicLongArray.get(i)));
                }
                ggVar.c();
            }

            @Override // com.google.obf.ew
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AtomicLongArray read(ge geVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                geVar.a();
                while (geVar.e()) {
                    arrayList.add(Long.valueOf(((Number) ewVar.read(geVar)).longValue()));
                }
                geVar.b();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }
        }.nullSafe();
    }

    public <T> ew<T> a(gd<T> gdVar) {
        Map<gd<?>, a<?>> map;
        ew<T> ewVarA = (ew) this.c.get(gdVar == null ? a : gdVar);
        if (ewVarA == null) {
            Map<gd<?>, a<?>> map2 = this.b.get();
            boolean z = false;
            if (map2 == null) {
                map = new HashMap<>();
                this.b.set(map);
                z = true;
            } else {
                map = map2;
            }
            ewVarA = (a) map.get(gdVar);
            if (ewVarA == null) {
                try {
                    a<?> aVar = new a<>();
                    map.put(gdVar, aVar);
                    Iterator<ex> it = this.d.iterator();
                    while (it.hasNext()) {
                        ewVarA = it.next().a(this, gdVar);
                        if (ewVarA != null) {
                            aVar.a(ewVarA);
                            this.c.put(gdVar, ewVarA);
                            map.remove(gdVar);
                            if (z) {
                                this.b.remove();
                            }
                        }
                    }
                    throw new IllegalArgumentException("GSON cannot handle " + gdVar);
                } catch (Throwable th) {
                    map.remove(gdVar);
                    if (z) {
                        this.b.remove();
                    }
                    throw th;
                }
            }
        }
        return ewVarA;
    }

    public <T> ew<T> a(ex exVar, gd<T> gdVar) {
        if (!this.d.contains(exVar)) {
            exVar = this.m;
        }
        boolean z = false;
        for (ex exVar2 : this.d) {
            if (!z) {
                if (exVar2 == exVar) {
                    z = true;
                }
            } else {
                ew<T> ewVarA = exVar2.a(this, gdVar);
                if (ewVarA != null) {
                    return ewVarA;
                }
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + gdVar);
    }

    public <T> ew<T> a(Class<T> cls) {
        return a((gd) gd.b(cls));
    }

    public String a(Object obj) {
        return obj == null ? a((em) eo.a) : a(obj, obj.getClass());
    }

    public String a(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        a(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void a(Object obj, Type type, Appendable appendable) throws en {
        try {
            a(obj, type, a(fm.a(appendable)));
        } catch (IOException e) {
            throw new en(e);
        }
    }

    public void a(Object obj, Type type, gg ggVar) throws en {
        ew ewVarA = a((gd) gd.a(type));
        boolean zG = ggVar.g();
        ggVar.b(true);
        boolean zH = ggVar.h();
        ggVar.c(this.i);
        boolean zI = ggVar.i();
        ggVar.d(this.h);
        try {
            try {
                ewVarA.write(ggVar, obj);
                ggVar.b(zG);
                ggVar.c(zH);
                ggVar.d(zI);
            } catch (IOException e) {
                throw new en(e);
            }
        } catch (Throwable th) {
            ggVar.b(zG);
            ggVar.c(zH);
            ggVar.d(zI);
            throw th;
        }
    }

    public String a(em emVar) {
        StringWriter stringWriter = new StringWriter();
        a(emVar, stringWriter);
        return stringWriter.toString();
    }

    public void a(em emVar, Appendable appendable) throws en {
        try {
            a(emVar, a(fm.a(appendable)));
        } catch (IOException e) {
            throw new en(e);
        }
    }

    public gg a(Writer writer) throws IOException {
        if (this.j) {
            writer.write(")]}'\n");
        }
        gg ggVar = new gg(writer);
        if (this.k) {
            ggVar.c("  ");
        }
        ggVar.d(this.h);
        return ggVar;
    }

    public ge a(Reader reader) {
        ge geVar = new ge(reader);
        geVar.a(this.l);
        return geVar;
    }

    public void a(em emVar, gg ggVar) throws en {
        boolean zG = ggVar.g();
        ggVar.b(true);
        boolean zH = ggVar.h();
        ggVar.c(this.i);
        boolean zI = ggVar.i();
        ggVar.d(this.h);
        try {
            try {
                fm.a(emVar, ggVar);
                ggVar.b(zG);
                ggVar.c(zH);
                ggVar.d(zI);
            } catch (IOException e) {
                throw new en(e);
            }
        } catch (Throwable th) {
            ggVar.b(zG);
            ggVar.c(zH);
            ggVar.d(zI);
            throw th;
        }
    }

    public <T> T a(String str, Class<T> cls) throws eu {
        return (T) fl.a((Class) cls).cast(a(str, (Type) cls));
    }

    public <T> T a(String str, Type type) throws eu {
        if (str == null) {
            return null;
        }
        return (T) a((Reader) new StringReader(str), type);
    }

    public <T> T a(Reader reader, Type type) throws en, eu {
        ge geVarA = a(reader);
        T t = (T) a(geVarA, type);
        a(t, geVarA);
        return t;
    }

    private static void a(Object obj, ge geVar) {
        if (obj != null) {
            try {
                if (geVar.f() != gf.END_DOCUMENT) {
                    throw new en("JSON document was not fully consumed.");
                }
            } catch (gh e) {
                throw new eu(e);
            } catch (IOException e2) {
                throw new en(e2);
            }
        }
    }

    public <T> T a(ge geVar, Type type) throws en, eu {
        boolean z = true;
        boolean zQ = geVar.q();
        geVar.a(true);
        try {
            try {
                geVar.f();
                z = false;
                T t = a((gd) gd.a(type)).read(geVar);
                geVar.a(zQ);
                return t;
            } catch (EOFException e) {
                if (z) {
                    geVar.a(zQ);
                    return null;
                }
                throw new eu(e);
            } catch (IOException e2) {
                throw new eu(e2);
            } catch (IllegalStateException e3) {
                throw new eu(e3);
            }
        } catch (Throwable th) {
            geVar.a(zQ);
            throw th;
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.h + "factories:" + this.d + ",instanceCreators:" + this.e + "}";
    }
}
