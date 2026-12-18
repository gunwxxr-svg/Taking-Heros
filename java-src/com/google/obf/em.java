package com.google.obf;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public abstract class em {
    public boolean g() {
        return this instanceof ej;
    }

    public boolean h() {
        return this instanceof ep;
    }

    public boolean i() {
        return this instanceof er;
    }

    public boolean j() {
        return this instanceof eo;
    }

    public ep k() {
        if (h()) {
            return (ep) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    public ej l() {
        if (g()) {
            return (ej) this;
        }
        throw new IllegalStateException("This is not a JSON Array.");
    }

    public er m() {
        if (i()) {
            return (er) this;
        }
        throw new IllegalStateException("This is not a JSON Primitive.");
    }

    public boolean f() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    Boolean n() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public Number a() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String b() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public double c() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public long d() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public int e() {
        throw new UnsupportedOperationException(getClass().getSimpleName());
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            gg ggVar = new gg(stringWriter);
            ggVar.b(true);
            fm.a(this, ggVar);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
