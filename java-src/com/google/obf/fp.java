package com.google.obf;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fp implements ex {
    private final ff a;

    public fp(ff ffVar) {
        this.a = ffVar;
    }

    /* JADX INFO: compiled from: IMASDK */
    private static final class a<E> extends ew<Collection<E>> {
        private final ew<E> a;
        private final fk<? extends Collection<E>> b;

        public a(eg egVar, Type type, ew<E> ewVar, fk<? extends Collection<E>> fkVar) {
            this.a = new ga(egVar, ewVar, type);
            this.b = fkVar;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<E> read(ge geVar) throws IOException {
            if (geVar.f() == gf.NULL) {
                geVar.j();
                return null;
            }
            Collection<E> collectionA = this.b.a();
            geVar.a();
            while (geVar.e()) {
                collectionA.add(this.a.read(geVar));
            }
            geVar.b();
            return collectionA;
        }

        @Override // com.google.obf.ew
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(gg ggVar, Collection<E> collection) throws IOException {
            if (collection == null) {
                ggVar.f();
                return;
            }
            ggVar.b();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.a.write(ggVar, it.next());
            }
            ggVar.c();
        }
    }

    @Override // com.google.obf.ex
    public <T> ew<T> a(eg egVar, gd<T> gdVar) {
        Type typeB = gdVar.b();
        Class<? super T> clsA = gdVar.a();
        if (!Collection.class.isAssignableFrom(clsA)) {
            return null;
        }
        Type typeA = fe.a(typeB, (Class<?>) clsA);
        return new a(egVar, typeA, egVar.a((gd) gd.a(typeA)), this.a.a(gdVar));
    }
}
