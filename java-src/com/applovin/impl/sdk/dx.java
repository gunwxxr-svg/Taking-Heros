package com.applovin.impl.sdk;

import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
class dx {
    private int a;
    private final Queue<cn> b;
    private final Object c;

    dx(int i) {
        a(i);
        this.b = new LinkedList();
        this.c = new Object();
    }

    int a() {
        int size;
        synchronized (this.c) {
            size = this.b.size();
        }
        return size;
    }

    void a(int i) {
        if (i > 25) {
            i = 25;
        }
        this.a = i;
    }

    void a(cn cnVar) {
        synchronized (this.c) {
            if (a() <= 25) {
                this.b.offer(cnVar);
            }
        }
    }

    int b() {
        return this.a;
    }

    boolean c() {
        boolean z;
        synchronized (this.c) {
            z = a() >= this.a;
        }
        return z;
    }

    boolean d() {
        boolean z;
        synchronized (this.c) {
            z = a() == 0;
        }
        return z;
    }

    cn e() {
        cn cnVarPoll;
        try {
            synchronized (this.c) {
                try {
                    cnVarPoll = !d() ? this.b.poll() : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return cnVarPoll;
        } catch (Exception e) {
            return null;
        }
    }

    cn f() {
        cn cnVarPeek;
        synchronized (this.c) {
            cnVarPeek = this.b.peek();
        }
        return cnVarPeek;
    }
}
