package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dz extends dl {
    public static final dn c = null;
    public final List d;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dz;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dz;-><clinit>()V");
            safedk_dz_clinit_a6a9f9aeaa98a19c707122ae9d561d69();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/dz;-><clinit>()V");
        }
    }

    static void safedk_dz_clinit_a6a9f9aeaa98a19c707122ae9d561d69() {
        c = new b();
    }

    public dz(List list, hw hwVar) {
        super(c, hwVar);
        this.d = ds.a("events", list);
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof dz)) {
            return false;
        }
        dz dzVar = (dz) other;
        return a().equals(dzVar.a()) && this.d.equals(dzVar.d);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (a().hashCode() * 37) + this.d.hashCode();
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.tapjoy.internal.dl
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.d.isEmpty()) {
            sb.append(", events=").append(this.d);
        }
        return sb.replace(0, 2, "EventBatch{").append('}').toString();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class a extends dl.a {
        public List c = ds.a();

        public final dz b() {
            return new dz(this.c, super.a());
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class b extends dn {
        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ int a(Object obj) {
            dz dzVar = (dz) obj;
            return dy.c.a().a(1, dzVar.d) + dzVar.a().c();
        }

        @Override // com.tapjoy.internal.dn
        public final /* bridge */ /* synthetic */ void a(dp dpVar, Object obj) {
            dz dzVar = (dz) obj;
            dy.c.a().a(dpVar, 1, dzVar.d);
            dpVar.a(dzVar.a());
        }

        b() {
            super(dk.c, dz.class);
        }

        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ Object a(Cdo cdo) throws IOException {
            a aVar = new a();
            long jA = cdo.a();
            while (true) {
                int iB = cdo.b();
                if (iB != -1) {
                    switch (iB) {
                        case 1:
                            aVar.c.add(dy.c.a(cdo));
                            break;
                        default:
                            dk dkVarC = cdo.c();
                            aVar.a(iB, dkVarC, dkVarC.a().a(cdo));
                            break;
                    }
                } else {
                    cdo.a(jA);
                    return aVar.b();
                }
            }
        }
    }
}
