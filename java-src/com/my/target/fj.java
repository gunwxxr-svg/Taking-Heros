package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: InstreamAudioAdFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fj extends c<fm> {

    @Nullable
    private final List<ae> a;

    @NonNull
    private final ck b;

    @Nullable
    private Runnable c;

    /* JADX INFO: loaded from: classes2.dex */
    public interface b extends c.b {
    }

    @NonNull
    public static c<fm> newFactory(@NonNull com.my.target.b adConfig, int loadingTimeoutSeconds) {
        return new fj(adConfig, loadingTimeoutSeconds);
    }

    @NonNull
    public static c<fm> newFactoryForAdService(@NonNull ae adService, @NonNull com.my.target.b adConfig, int loadingTimeoutSeconds) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adService);
        return new fj(arrayList, adConfig, loadingTimeoutSeconds);
    }

    @NonNull
    public static c<fm> newFactoryForAdServices(@NonNull List<ae> adServices, @NonNull com.my.target.b adConfig, int loadingTimeoutSeconds) {
        return new fj(adServices, adConfig, loadingTimeoutSeconds);
    }

    private fj(@NonNull com.my.target.b bVar, int i) {
        this(null, bVar, i);
    }

    private fj(@Nullable List<ae> list, @NonNull com.my.target.b bVar, int i) {
        super(new a((byte) 0), bVar);
        this.a = list;
        this.b = ck.k(i * 1000);
    }

    /* JADX INFO: compiled from: InstreamAudioAdFactory.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class a implements c.a<fm> {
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
        public final d<fm> b() {
            return fk.newParser();
        }

        @Override // com.my.target.c.a
        @Nullable
        public final e<fm> c() {
            return fl.e();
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
        if (this.c == null) {
            this.c = new Runnable() { // from class: com.my.target.fj.1
                @Override // java.lang.Runnable
                public final void run() {
                    fj.this.b.e(fj.this.c);
                    fj.this.a((ak) null, "ad loading timeout");
                }
            };
        }
        this.b.d(this.c);
        if (this.a != null) {
            return a(this.a, (ak) null, (d<ak>) this.r.b(), at.ah(), context);
        }
        return (fm) super.c(context);
    }
}
