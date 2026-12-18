package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class ee extends dl {
    public static final dn c = null;
    public final ed d;
    public final dx e;
    public final ek f;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/ee;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/ee;-><clinit>()V");
            safedk_ee_clinit_f519dc646c720515755a4a29f1ef7fd1();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/ee;-><clinit>()V");
        }
    }

    static void safedk_ee_clinit_f519dc646c720515755a4a29f1ef7fd1() {
        c = new b();
    }

    public ee(ed edVar, dx dxVar, ek ekVar) {
        this(edVar, dxVar, ekVar, hw.b);
    }

    public ee(ed edVar, dx dxVar, ek ekVar, hw hwVar) {
        super(c, hwVar);
        this.d = edVar;
        this.e = dxVar;
        this.f = ekVar;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof ee)) {
            return false;
        }
        ee eeVar = (ee) other;
        return a().equals(eeVar.a()) && ds.a(this.d, eeVar.d) && ds.a(this.e, eeVar.e) && ds.a(this.f, eeVar.f);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (((this.e != null ? this.e.hashCode() : 0) + (((this.d != null ? this.d.hashCode() : 0) + (a().hashCode() * 37)) * 37)) * 37) + (this.f != null ? this.f.hashCode() : 0);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.tapjoy.internal.dl
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d != null) {
            sb.append(", info=").append(this.d);
        }
        if (this.e != null) {
            sb.append(", app=").append(this.e);
        }
        if (this.f != null) {
            sb.append(", user=").append(this.f);
        }
        return sb.replace(0, 2, "InfoSet{").append('}').toString();
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static final class a extends dl.a {
        public ed c;
        public dx d;
        public ek e;

        public final ee b() {
            return new ee(this.c, this.d, this.e, super.a());
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class b extends dn {
        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ int a(Object obj) {
            ee eeVar = (ee) obj;
            return (eeVar.d != null ? ed.c.a(1, eeVar.d) : 0) + (eeVar.e != null ? dx.c.a(2, eeVar.e) : 0) + (eeVar.f != null ? ek.c.a(3, eeVar.f) : 0) + eeVar.a().c();
        }

        @Override // com.tapjoy.internal.dn
        public final /* bridge */ /* synthetic */ void a(dp dpVar, Object obj) {
            ee eeVar = (ee) obj;
            if (eeVar.d != null) {
                ed.c.a(dpVar, 1, eeVar.d);
            }
            if (eeVar.e != null) {
                dx.c.a(dpVar, 2, eeVar.e);
            }
            if (eeVar.f != null) {
                ek.c.a(dpVar, 3, eeVar.f);
            }
            dpVar.a(eeVar.a());
        }

        b() {
            super(dk.c, ee.class);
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
                        aVar.c = (ed) ed.c.a(cdo);
                        break;
                    case 2:
                        aVar.d = (dx) dx.c.a(cdo);
                        break;
                    case 3:
                        aVar.e = (ek) ek.c.a(cdo);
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
