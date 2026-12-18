package com.facebook.ads.internal.d;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class c implements Serializable {
    private a a;
    private a b;

    /* JADX INFO: loaded from: classes3.dex */
    public static class a implements Serializable {
        private double a;
        private double b;
        private double c;
        private double d;
        private double e;
        private double f;
        private double g;
        private int h;
        private double i;
        private double j;
        private double k;

        public a(double d) {
            this.e = d;
        }

        public void a() {
            this.a = 0.0d;
            this.c = 0.0d;
            this.d = 0.0d;
            this.f = 0.0d;
            this.h = 0;
            this.i = 0.0d;
            this.j = 1.0d;
            this.k = 0.0d;
        }

        public void a(double d, double d2) {
            this.h++;
            this.i += d;
            this.c = d2;
            this.k += d2 * d;
            this.a = this.k / this.i;
            this.j = Math.min(this.j, d2);
            this.f = Math.max(this.f, d2);
            if (d2 < this.e) {
                this.b = 0.0d;
                return;
            }
            this.d += d;
            this.b += d;
            this.g = Math.max(this.g, this.b);
        }

        public void b() {
            this.b = 0.0d;
        }

        public double c() {
            if (this.h == 0) {
                return 0.0d;
            }
            return this.j;
        }

        public double d() {
            return this.a;
        }

        public double e() {
            return this.f;
        }

        public double f() {
            return this.i;
        }

        public double g() {
            return this.d;
        }

        public double h() {
            return this.g;
        }
    }

    public c() {
        this(0.5d, 0.5d);
    }

    public c(double d) {
        this(d, 0.5d);
    }

    public c(double d, double d2) {
        this.a = new a(d);
        this.b = new a(d2);
        a();
    }

    void a() {
        this.a.a();
        this.b.a();
    }

    void a(double d, double d2) {
        this.a.a(d, d2);
    }

    void b() {
        this.a.b();
        this.b.b();
    }

    void b(double d, double d2) {
        this.b.a(d, d2);
    }

    public a c() {
        return this.a;
    }

    public a d() {
        return this.b;
    }
}
