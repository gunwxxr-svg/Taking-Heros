package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: StandardAdFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class db extends c<dh> {

    public interface a extends c.b {
    }

    @NonNull
    public static c<dh> newFactory(@NonNull com.my.target.b adConfig) {
        return new db(adConfig);
    }

    private db(@NonNull com.my.target.b bVar) {
        super(new b((byte) 0), bVar);
    }

    /* JADX INFO: compiled from: StandardAdFactory.java */
    private static class b implements c.a<dh> {
        private b() {
        }

        /* synthetic */ b(byte b) {
            this();
        }

        @Override // com.my.target.c.a
        public final boolean a() {
            return false;
        }

        @Override // com.my.target.c.a
        @NonNull
        public final d<dh> b() {
            return dc.newParser();
        }

        @Override // com.my.target.c.a
        @Nullable
        public final e<dh> c() {
            return dd.e();
        }

        @Override // com.my.target.c.a
        @NonNull
        public final f d() {
            return f.e();
        }
    }
}
