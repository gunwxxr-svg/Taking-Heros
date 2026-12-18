package com.tapjoy.internal;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class dx extends dl {
    public static final dn c = null;
    public static final Integer d = null;
    public final String e;
    public final Integer f;
    public final String g;
    public final String h;
    public final String i;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/dx;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/dx;-><clinit>()V");
            safedk_dx_clinit_1204e561225d3e103fd67a0714900125();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/dx;-><clinit>()V");
        }
    }

    static void safedk_dx_clinit_1204e561225d3e103fd67a0714900125() {
        c = new b();
        d = 0;
    }

    public dx(String str, Integer num, String str2, String str3, String str4, hw hwVar) {
        super(c, hwVar);
        this.e = str;
        this.f = num;
        this.g = str2;
        this.h = str3;
        this.i = str4;
    }

    public final boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (!(other instanceof dx)) {
            return false;
        }
        dx dxVar = (dx) other;
        return a().equals(dxVar.a()) && ds.a(this.e, dxVar.e) && ds.a(this.f, dxVar.f) && ds.a(this.g, dxVar.g) && ds.a(this.h, dxVar.h) && ds.a(this.i, dxVar.i);
    }

    public final int hashCode() {
        int i = this.b;
        if (i == 0) {
            int iHashCode = (((this.h != null ? this.h.hashCode() : 0) + (((this.g != null ? this.g.hashCode() : 0) + (((this.f != null ? this.f.hashCode() : 0) + (((this.e != null ? this.e.hashCode() : 0) + (a().hashCode() * 37)) * 37)) * 37)) * 37)) * 37) + (this.i != null ? this.i.hashCode() : 0);
            this.b = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.tapjoy.internal.dl
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.e != null) {
            sb.append(", pkgVer=").append(this.e);
        }
        if (this.f != null) {
            sb.append(", pkgRev=").append(this.f);
        }
        if (this.g != null) {
            sb.append(", dataVer=").append(this.g);
        }
        if (this.h != null) {
            sb.append(", installer=").append(this.h);
        }
        if (this.i != null) {
            sb.append(", store=").append(this.i);
        }
        return sb.replace(0, 2, "App{").append('}').toString();
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends dl.a {
        public String c;
        public Integer d;
        public String e;
        public String f;
        public String g;

        public final dx b() {
            return new dx(this.c, this.d, this.e, this.f, this.g, super.a());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    static final class b extends dn {
        @Override // com.tapjoy.internal.dn
        public final /* synthetic */ int a(Object obj) {
            dx dxVar = (dx) obj;
            return (dxVar.h != null ? dn.p.a(4, dxVar.h) : 0) + (dxVar.f != null ? dn.d.a(2, dxVar.f) : 0) + (dxVar.e != null ? dn.p.a(1, dxVar.e) : 0) + (dxVar.g != null ? dn.p.a(3, dxVar.g) : 0) + (dxVar.i != null ? dn.p.a(5, dxVar.i) : 0) + dxVar.a().c();
        }

        @Override // com.tapjoy.internal.dn
        public final /* bridge */ /* synthetic */ void a(dp dpVar, Object obj) {
            dx dxVar = (dx) obj;
            if (dxVar.e != null) {
                dn.p.a(dpVar, 1, dxVar.e);
            }
            if (dxVar.f != null) {
                dn.d.a(dpVar, 2, dxVar.f);
            }
            if (dxVar.g != null) {
                dn.p.a(dpVar, 3, dxVar.g);
            }
            if (dxVar.h != null) {
                dn.p.a(dpVar, 4, dxVar.h);
            }
            if (dxVar.i != null) {
                dn.p.a(dpVar, 5, dxVar.i);
            }
            dpVar.a(dxVar.a());
        }

        b() {
            super(dk.c, dx.class);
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
                        aVar.d = (Integer) dn.d.a(cdo);
                        break;
                    case 3:
                        aVar.e = (String) dn.p.a(cdo);
                        break;
                    case 4:
                        aVar.f = (String) dn.p.a(cdo);
                        break;
                    case 5:
                        aVar.g = (String) dn.p.a(cdo);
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
