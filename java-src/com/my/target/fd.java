package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;

/* JADX INFO: compiled from: NativeAppwallAdFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fd extends c<fg> {

    public interface b extends c.b {
    }

    @NonNull
    public static c<fg> newFactory(@NonNull com.my.target.b adConfig) {
        return new fd(adConfig);
    }

    private fd(@NonNull com.my.target.b bVar) {
        super(new a((byte) 0), bVar);
    }

    @Override // com.my.target.c
    @Nullable
    protected final String a(@NonNull ae adService, @NonNull at request, @NonNull Context context) {
        if (this.adConfig.getCachePeriod() > 0) {
            g.a("NativeAppwallAdFactory: check cached data");
            String strA = null;
            cf cfVarT = cf.t(context);
            if (cfVarT != null) {
                strA = cfVarT.a(this.adConfig.getSlotId(), this.adConfig.getCachePeriod());
            }
            if (strA != null) {
                g.a("NativeAppwallAdFactory: cached data loaded successfully");
                adService.d(true);
                return strA;
            }
            g.a("NativeAppwallAdFactory: no cached data");
        }
        return super.a(adService, request, context);
    }

    /* JADX INFO: compiled from: NativeAppwallAdFactory.java */
    private static class a implements c.a<fg> {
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
        public final d<fg> b() {
            return fe.newParser();
        }

        @Override // com.my.target.c.a
        @Nullable
        public final e<fg> c() {
            return ff.e();
        }

        @Override // com.my.target.c.a
        @NonNull
        public final f d() {
            return f.e();
        }
    }
}
