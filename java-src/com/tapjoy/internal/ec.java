package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class ec extends dl {
    public static final dn c = null;
    public static final Long d = null;
    public final String e;
    public final Long f;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ec;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ec;-><clinit>()V");
            safedk_ec_clinit_7d1797b25105d5268bad8d7c1d538253();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ec;-><clinit>()V");
        }
    }

    static void safedk_ec_clinit_7d1797b25105d5268bad8d7c1d538253() {
        c = new b();
        d = 0L;
    }

    public ec(String str, Long l) {
        this(str, l, hw.b);
    }

    public ec(String str, Long l, hw hwVar) {
        super(c, hwVar);
        this.e = str;
        this.f = l;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ec)) {
            return false;
        }
        ec ecVar = (ec) other;
        return a().equals(ecVar.a()) && this.e.equals(ecVar.e) && this.f.equals(ecVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (((a().hashCode() * 37) + this.e.hashCode()) * 37) + this.f.hashCode();
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.tapjoy.internal.dl
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", name=").append(this.e);
        sb.append(", value=").append(this.f);
        return sb.replace(0, 2, "EventValue{").append('}').toString();
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends dl.a {
        public String c;
        public Long d;

        public final ec b() {
            if (this.c == null || this.d == null) {
                throw ds.a(this.c, "name", this.d, "value");
            }
            return new ec(this.c, this.d, super.a());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class b extends dn {
        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ int a(Object obj) {
            ec ecVar = (ec) obj;
            return dn.p.a(1, ecVar.e) + dn.i.a(2, ecVar.f) + ecVar.a().c();
        }

        @Override // com.tapjoy.internal.dn
        public final /* bridge */ /* synthetic */ void a(dp dpVar, Object obj) {
            ec ecVar = (ec) obj;
            dn.p.a(dpVar, 1, ecVar.e);
            dn.i.a(dpVar, 2, ecVar.f);
            dpVar.a(ecVar.a());
        }

        b() {
            super(dk.c, ec.class);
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
                    default:
                        dk dkVarC = cdo.c();
                        aVar.a(iB, dkVarC, dkVarC.a().a(cdo));
                        break;
                }
            }
        }
    }
}
