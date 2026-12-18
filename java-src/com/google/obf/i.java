package com.google.obf;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
final class i implements h {
    private final Handler a;
    private final j b;
    private final CopyOnWriteArraySet<h.c> c;
    private final q[][] d;
    private final int[] e;
    private boolean f;
    private int g;
    private int h;

    @SuppressLint({"HandlerLeak"})
    public i(int i, int i2, int i3) {
        Log.i("ExoPlayerImpl", "Init ExoPlayerLib/1.5.16");
        this.f = false;
        this.g = 1;
        this.c = new CopyOnWriteArraySet<>();
        this.d = new q[i][];
        this.e = new int[i];
        this.a = new Handler() { // from class: com.google.obf.i.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                i.this.a(message);
            }
        };
        this.b = new j(this.a, this.f, this.e, i2, i3);
    }

    @Override // com.google.obf.h
    public void a(h.c cVar) {
        this.c.add(cVar);
    }

    @Override // com.google.obf.h
    public void b(h.c cVar) {
        this.c.remove(cVar);
    }

    @Override // com.google.obf.h
    public int a() {
        return this.g;
    }

    @Override // com.google.obf.h
    public void a(x... xVarArr) {
        Arrays.fill(this.d, (Object) null);
        this.b.a(xVarArr);
    }

    @Override // com.google.obf.h
    public void a(boolean z) {
        if (this.f != z) {
            this.f = z;
            this.h++;
            this.b.a(z);
            Iterator<h.c> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().a(z, this.g);
            }
        }
    }

    @Override // com.google.obf.h
    public void a(long j) {
        this.b.a(j);
    }

    @Override // com.google.obf.h
    public void b() {
        this.b.c();
    }

    @Override // com.google.obf.h
    public void c() {
        this.b.d();
        this.a.removeCallbacksAndMessages(null);
    }

    @Override // com.google.obf.h
    public void a(h.a aVar, int i, Object obj) {
        this.b.a(aVar, i, obj);
    }

    @Override // com.google.obf.h
    public void b(h.a aVar, int i, Object obj) {
        this.b.b(aVar, i, obj);
    }

    @Override // com.google.obf.h
    public long d() {
        return this.b.b();
    }

    @Override // com.google.obf.h
    public long e() {
        return this.b.a();
    }

    void a(Message message) {
        switch (message.what) {
            case 1:
                System.arraycopy(message.obj, 0, this.d, 0, this.d.length);
                this.g = message.arg1;
                Iterator<h.c> it = this.c.iterator();
                while (it.hasNext()) {
                    it.next().a(this.f, this.g);
                }
                break;
            case 2:
                this.g = message.arg1;
                Iterator<h.c> it2 = this.c.iterator();
                while (it2.hasNext()) {
                    it2.next().a(this.f, this.g);
                }
                break;
            case 3:
                this.h--;
                if (this.h == 0) {
                    Iterator<h.c> it3 = this.c.iterator();
                    while (it3.hasNext()) {
                        it3.next().a();
                    }
                }
                break;
            case 4:
                g gVar = (g) message.obj;
                Iterator<h.c> it4 = this.c.iterator();
                while (it4.hasNext()) {
                    it4.next().a(gVar);
                }
                break;
        }
    }
}
