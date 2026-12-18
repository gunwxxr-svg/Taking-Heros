package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: InstreamAdFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fn extends c<fq> {

    @Nullable
    private final List<ae> a;

    @NonNull
    private final ck b;

    @Nullable
    private Runnable c;

    /* JADX INFO: loaded from: classes3.dex */
    public interface b extends c.b {
    }

    @NonNull
    public static c<fq> newFactory(@NonNull com.my.target.b adConfig, int loadingTimeoutSeconds) {
        return new fn(adConfig, loadingTimeoutSeconds);
    }

    @NonNull
    public static c<fq> newFactoryForAdService(@NonNull ae adService, @NonNull com.my.target.b adConfig, int loadingTimeoutSeconds) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adService);
        return new fn(arrayList, adConfig, loadingTimeoutSeconds);
    }

    @NonNull
    public static c<fq> newFactoryForAdServices(@NonNull List<ae> adServices, @NonNull com.my.target.b adConfig, int loadingTimeoutSeconds) {
        return new fn(adServices, adConfig, loadingTimeoutSeconds);
    }

    private fn(@NonNull com.my.target.b bVar, int i) {
        this(null, bVar, i);
    }

    private fn(@Nullable List<ae> list, @NonNull com.my.target.b bVar, int i) {
        super(new a((byte) 0), bVar);
        this.a = list;
        this.b = ck.k(i * 1000);
    }

    /* JADX INFO: compiled from: InstreamAdFactory.java */
    /* JADX INFO: loaded from: classes3.dex */
    private static class a implements c.a<fq> {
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
        public final d<fq> b() {
            return fo.newParser();
        }

        @Override // com.my.target.c.a
        @Nullable
        public final e<fq> c() {
            return fp.e();
        }

        @Override // com.my.target.c.a
        @NonNull
        public final f d() {
            return f.e();
        }
    }

    @Override // com.my.target.c
    @Nullable
    protected final /* synthetic */ ak c(@NonNull Context context) {
        e eVarC;
        if (this.c == null) {
            this.c = new Runnable() { // from class: com.my.target.fn.1
                @Override // java.lang.Runnable
                public final void run() {
                    fn.this.b.e(fn.this.c);
                    fn.this.a((ak) null, "ad loading timeout");
                }
            };
        }
        this.b.d(this.c);
        if (this.a != null) {
            fq fqVarA = a(this.a, (ak) null, (d<ak>) this.r.b(), at.ah(), context);
            if (fqVarA != null && (eVarC = this.r.c()) != null) {
                return (fq) eVarC.a(fqVarA, this.adConfig, context);
            }
            return fqVarA;
        }
        return (fq) super.c(context);
    }
}
