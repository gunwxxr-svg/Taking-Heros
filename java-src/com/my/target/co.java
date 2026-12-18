package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: NativeAdFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class co extends c<cs> {

    /* JADX INFO: loaded from: classes2.dex */
    public interface b extends c.b {
    }

    @NonNull
    public static c<cs> newFactory(@NonNull com.my.target.b adConfig) {
        return new co(adConfig);
    }

    private co(@NonNull com.my.target.b bVar) {
        super(new a((byte) 0), bVar);
    }

    /* JADX INFO: compiled from: NativeAdFactory.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class a implements c.a<cs> {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.my.target.c.a
        public final boolean a() {
            return false;
        }

        @Override // com.my.target.c.a
        @NonNull
        public final d<cs> b() {
            return cp.newParser();
        }

        @Override // com.my.target.c.a
        @Nullable
        public final e<cs> c() {
            return cq.e();
        }

        @Override // com.my.target.c.a
        @NonNull
        public final f d() {
            return cr.f();
        }
    }
}
