package com.tapjoy.internal;

import java.io.IOException;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dl implements Serializable {
    transient int a = 0;
    protected transient int b = 0;
    private final transient dn c;
    private final transient hw d;

    protected dl(dn dnVar, hw hwVar) {
        if (dnVar == null) {
            throw new NullPointerException("adapter == null");
        }
        if (hwVar == null) {
            throw new NullPointerException("unknownFields == null");
        }
        this.c = dnVar;
        this.d = hwVar;
    }

    public final hw a() {
        hw hwVar = this.d;
        return hwVar != null ? hwVar : hw.b;
    }

    public String toString() {
        return dn.c(this);
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class a {
        ht a;
        dp b;

        protected a() {
        }

        public final a a(hw hwVar) {
            if (hwVar.c() > 0) {
                if (this.b == null) {
                    this.a = new ht();
                    this.b = new dp(this.a);
                }
                try {
                    this.b.a(hwVar);
                } catch (IOException e) {
                    throw new AssertionError();
                }
            }
            return this;
        }

        public final a a(int i, dk dkVar, Object obj) {
            if (this.b == null) {
                this.a = new ht();
                this.b = new dp(this.a);
            }
            try {
                dkVar.a().a(this.b, i, obj);
                return this;
            } catch (IOException e) {
                throw new AssertionError();
            }
        }

        public final hw a() {
            return this.a != null ? new hw(this.a.clone().g()) : hw.b;
        }
    }
}
