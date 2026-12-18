package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: InterstitialAdFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class dp extends c<dv> {

    /* JADX INFO: loaded from: classes2.dex */
    public interface b extends c.b {
    }

    @NonNull
    public static c<dv> newFactory(@NonNull com.my.target.b adConfig) {
        return new dp(adConfig);
    }

    private dp(@NonNull com.my.target.b bVar) {
        super(new a((byte) 0), bVar);
    }

    /* JADX INFO: compiled from: InterstitialAdFactory.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class a implements c.a<dv> {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.my.target.c.a
        public final boolean a() {
            return true;
        }

        @Override // com.my.target.c.a
        @NonNull
        public final d<dv> b() {
            return dq.newParser();
        }

        @Override // com.my.target.c.a
        @Nullable
        public final e<dv> c() {
            return dr.e();
        }

        @Override // com.my.target.c.a
        @NonNull
        public final f d() {
            return f.e();
        }
    }
}
