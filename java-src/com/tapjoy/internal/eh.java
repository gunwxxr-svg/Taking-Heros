package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class eh extends dl {
    public static final dn c = null;
    public static final Long d = null;
    public static final Long e = null;
    public final String f;
    public final Long g;
    public final Long h;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/eh;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/eh;-><clinit>()V");
            safedk_eh_clinit_054f61259307515646e4f26743435b5a();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/eh;-><clinit>()V");
        }
    }

    static void safedk_eh_clinit_054f61259307515646e4f26743435b5a() {
        c = new b();
        d = 0L;
        e = 0L;
    }

    public eh(String str, Long l) {
        this(str, l, null, hw.b);
    }

    public eh(String str, Long l, Long l2, hw hwVar) {
        super(c, hwVar);
        this.f = str;
        this.g = l;
        this.h = l2;
    }

    public final a b() {
        a aVar = new a();
        aVar.c = this.f;
        aVar.d = this.g;
        aVar.e = this.h;
        aVar.a(a());
        return aVar;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof eh)) {
            return false;
        }
        eh ehVar = (eh) other;
        return a().equals(ehVar.a()) && this.f.equals(ehVar.f) && this.g.equals(ehVar.g) && ds.a(this.h, ehVar.h);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (this.h != null ? this.h.hashCode() : 0) + (((((a().hashCode() * 37) + this.f.hashCode()) * 37) + this.g.hashCode()) * 37);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.tapjoy.internal.dl
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", id=").append(this.f);
        sb.append(", received=").append(this.g);
        if (this.h != null) {
            sb.append(", clicked=").append(this.h);
        }
        return sb.replace(0, 2, "Push{").append('}').toString();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends dl.a {
        public String c;
        public Long d;
        public Long e;

        public final eh b() {
            if (this.c == null || this.d == null) {
                throw ds.a(this.c, "id", this.d, "received");
            }
            return new eh(this.c, this.d, this.e, super.a());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class b extends dn {
        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ int a(Object obj) {
            eh ehVar = (eh) obj;
            return (ehVar.h != null ? dn.i.a(3, ehVar.h) : 0) + dn.i.a(2, ehVar.g) + dn.p.a(1, ehVar.f) + ehVar.a().c();
        }

        @Override // com.tapjoy.internal.dn
        public final /* bridge */ /* synthetic */ void a(dp dpVar, Object obj) {
            eh ehVar = (eh) obj;
            dn.p.a(dpVar, 1, ehVar.f);
            dn.i.a(dpVar, 2, ehVar.g);
            if (ehVar.h != null) {
                dn.i.a(dpVar, 3, ehVar.h);
            }
            dpVar.a(ehVar.a());
        }

        b() {
            super(dk.c, eh.class);
        }

        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ Object a(Cdo cdo) throws IOException {
            a aVar = new a();
            long jA = cdo.a();
            while (true) {
                int iB = cdo.b();
                if (iB == -1) {
                    cdo.a(jA);
                    return aVar.b();
                }
                switch (iB) {
                    case 1:
                        aVar.c = (String) dn.p.a(cdo);
                        break;
                    case 2:
                        aVar.d = (Long) dn.i.a(cdo);
                        break;
                    case 3:
                        aVar.e = (Long) dn.i.a(cdo);
                        break;
                    default:
                        dk dkVarC = cdo.c();
                        aVar.a(iB, dkVarC, dkVarC.a().a(cdo));
                        break;
                }
            }
        }
    }
}
