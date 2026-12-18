package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ej extends dl {
    public static final dn c = null;
    public final List d;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ej;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ej;-><clinit>()V");
            safedk_ej_clinit_8f904d34978fe84cb1d3ba3673ff5a9e();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ej;-><clinit>()V");
        }
    }

    static void safedk_ej_clinit_8f904d34978fe84cb1d3ba3673ff5a9e() {
        c = new b();
    }

    public ej(List list) {
        this(list, hw.b);
    }

    public ej(List list, hw hwVar) {
        super(c, hwVar);
        this.d = ds.a("elements", list);
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ej)) {
            return false;
        }
        ej ejVar = (ej) other;
        return a().equals(ejVar.a()) && this.d.equals(ejVar.d);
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
            sb.append(", elements=").append(this.d);
        }
        return sb.replace(0, 2, "StringList{").append('}').toString();
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static final class a extends dl.a {
        public List c = ds.a();

        public final ej b() {
            return new ej(this.c, super.a());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class b extends dn {
        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ int a(Object obj) {
            ej ejVar = (ej) obj;
            return dn.p.a().a(1, ejVar.d) + ejVar.a().c();
        }

        @Override // com.tapjoy.internal.dn
        public final /* bridge */ /* synthetic */ void a(dp dpVar, Object obj) {
            ej ejVar = (ej) obj;
            dn.p.a().a(dpVar, 1, ejVar.d);
            dpVar.a(ejVar.a());
        }

        b() {
            super(dk.c, ej.class);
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
                            aVar.c.add(dn.p.a(cdo));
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
