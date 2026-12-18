package com.google.obf;

import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fm {
    public static em a(ge geVar) throws eq {
        boolean z = true;
        try {
            geVar.f();
            z = false;
            return gb.X.read(geVar);
        } catch (gh e) {
            throw new eu(e);
        } catch (EOFException e2) {
            if (z) {
                return eo.a;
            }
            throw new eu(e2);
        } catch (IOException e3) {
            throw new en(e3);
        } catch (NumberFormatException e4) {
            throw new eu(e4);
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    private static final class a extends Writer {
        private final Appendable a;
        private final C0079a b = new C0079a();

        /* JADX INFO: renamed from: com.google.obf.fm$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: IMASDK */
        /* JADX INFO: loaded from: classes4.dex */
        static class C0079a implements CharSequence {
            char[] a;

            C0079a() {
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.a.length;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i) {
                return this.a[i];
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i, int i2) {
                return new String(this.a, i, i2 - i);
            }
        }

        a(Appendable appendable) {
            this.a = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) throws IOException {
            this.b.a = cArr;
            this.a.append(this.b, i, i + i2);
        }

        @Override // java.io.Writer
        public void write(int i) throws IOException {
            this.a.append((char) i);
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public static void a(em emVar, gg ggVar) throws IOException {
        gb.X.write(ggVar, emVar);
    }

    public static Writer a(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new a(appendable);
    }
}
