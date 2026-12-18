package com.google.obf;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ew<T> {
    public abstract T read(ge geVar) throws IOException;

    public abstract void write(gg ggVar, T t) throws IOException;

    public final void toJson(Writer writer, T t) throws IOException {
        write(new gg(writer), t);
    }

    public final ew<T> nullSafe() {
        return new ew<T>() { // from class: com.google.obf.ew.1
            @Override // com.google.obf.ew
            public void write(gg ggVar, T t) throws IOException {
                if (t == null) {
                    ggVar.f();
                } else {
                    ew.this.write(ggVar, t);
                }
            }

            @Override // com.google.obf.ew
            public T read(ge geVar) throws IOException {
                if (geVar.f() != gf.NULL) {
                    return (T) ew.this.read(geVar);
                }
                geVar.j();
                return null;
            }
        };
    }

    public final String toJson(T t) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, t);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final em toJsonTree(T t) {
        try {
            ft ftVar = new ft();
            write(ftVar, t);
            return ftVar.a();
        } catch (IOException e) {
            throw new en(e);
        }
    }

    public final T fromJson(Reader reader) throws IOException {
        return read(new ge(reader));
    }

    public final T fromJson(String str) throws IOException {
        return fromJson(new StringReader(str));
    }

    public final T fromJsonTree(em emVar) {
        try {
            return read(new fs(emVar));
        } catch (IOException e) {
            throw new en(e);
        }
    }
}
