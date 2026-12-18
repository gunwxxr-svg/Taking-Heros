package com.google.obf;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fg implements ex, Cloneable {
    public static final fg a = new fg();
    private boolean e;
    private double b = -1.0d;
    private int c = 136;
    private boolean d = true;
    private List<ec> f = Collections.emptyList();
    private List<ec> g = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fg clone() {
        try {
            return (fg) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public fg a(ec ecVar, boolean z, boolean z2) {
        fg fgVarClone = clone();
        if (z) {
            fgVarClone.f = new ArrayList(this.f);
            fgVarClone.f.add(ecVar);
        }
        if (z2) {
            fgVarClone.g = new ArrayList(this.g);
            fgVarClone.g.add(ecVar);
        }
        return fgVarClone;
    }

    @Override // com.google.obf.ex
    public <T> ew<T> a(final eg egVar, final gd<T> gdVar) {
        Class<? super T> clsA = gdVar.a();
        final boolean zA = a((Class<?>) clsA, true);
        final boolean zA2 = a((Class<?>) clsA, false);
        if (zA || zA2) {
            return new ew<T>() { // from class: com.google.obf.fg.1
                private ew<T> f;

                @Override // com.google.obf.ew
                public T read(ge geVar) throws IOException {
                    if (!zA2) {
                        return a().read(geVar);
                    }
                    geVar.n();
                    return null;
                }

                @Override // com.google.obf.ew
                public void write(gg ggVar, T t) throws IOException {
                    if (zA) {
                        ggVar.f();
                    } else {
                        a().write(ggVar, t);
                    }
                }

                private ew<T> a() {
                    ew<T> ewVar = this.f;
                    if (ewVar != null) {
                        return ewVar;
                    }
                    ew<T> ewVarA = egVar.a(fg.this, gdVar);
                    this.f = ewVarA;
                    return ewVarA;
                }
            };
        }
        return null;
    }

    public boolean a(Field field, boolean z) {
        ey eyVar;
        if ((this.c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.b == -1.0d || a((fb) field.getAnnotation(fb.class), (fc) field.getAnnotation(fc.class))) && !field.isSynthetic()) {
            if (this.e && ((eyVar = (ey) field.getAnnotation(ey.class)) == null || (!z ? eyVar.b() : eyVar.a()))) {
                return true;
            }
            if ((this.d || !b(field.getType())) && !a(field.getType())) {
                List<ec> list = z ? this.f : this.g;
                if (!list.isEmpty()) {
                    ed edVar = new ed(field);
                    Iterator<ec> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next().a(edVar)) {
                            return true;
                        }
                    }
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean a(Class<?> cls, boolean z) {
        if (this.b != -1.0d && !a((fb) cls.getAnnotation(fb.class), (fc) cls.getAnnotation(fc.class))) {
            return true;
        }
        if ((this.d || !b(cls)) && !a(cls)) {
            Iterator<ec> it = (z ? this.f : this.g).iterator();
            while (it.hasNext()) {
                if (it.next().a(cls)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    private boolean a(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    private boolean b(Class<?> cls) {
        return cls.isMemberClass() && !c(cls);
    }

    private boolean c(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean a(fb fbVar, fc fcVar) {
        return a(fbVar) && a(fcVar);
    }

    private boolean a(fb fbVar) {
        return fbVar == null || fbVar.a() <= this.b;
    }

    private boolean a(fc fcVar) {
        return fcVar == null || fcVar.a() > this.b;
    }
}
