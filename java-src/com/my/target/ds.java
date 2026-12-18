package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: InterstitialSliderAdFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ds extends c<dw> {

    /* JADX INFO: loaded from: classes3.dex */
    public interface b extends c.b {
    }

    @NonNull
    public static c<dw> newFactory(@NonNull com.my.target.b adConfig) {
        return new ds(adConfig);
    }

    private ds(@NonNull com.my.target.b bVar) {
        super(new a((byte) 0), bVar);
    }

    /* JADX INFO: compiled from: InterstitialSliderAdFactory.java */
    /* JADX INFO: loaded from: classes3.dex */
    private static class a implements c.a<dw> {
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
        public final d<dw> b() {
            return dt.newParser();
        }

        @Override // com.my.target.c.a
        @Nullable
        public final e<dw> c() {
            return du.f();
        }

        @Override // com.my.target.c.a
        @NonNull
        public final f d() {
            return f.e();
        }
    }
}
