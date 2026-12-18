package com.inmobi.ads;

import android.os.SystemClock;
import android.text.TextUtils;
import com.inmobi.commons.core.network.NetworkError;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: VastResponse.java */
/* JADX INFO: loaded from: classes.dex */
public final class bt implements bu {
    List<br> a;
    String b;
    String c;
    List<NativeTracker> d;
    List<bp> e;
    int f;
    private String g;
    private bp h;
    private b.j i;
    private br j;

    public bt(b.j jVar) {
        this.j = null;
        this.a = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.i = jVar;
        this.f = 0;
    }

    private bt(List<NativeTracker> list, b.j jVar) {
        this(jVar);
        if (list.size() != 0) {
            this.d = new ArrayList(list);
        }
    }

    public bt(String str, String str2, String str3, List<NativeTracker> list, List<bp> list2, b.j jVar) {
        this(list, jVar);
        if (list2.size() != 0) {
            this.e = new ArrayList(list2);
        }
        this.g = str;
        this.a.add(new br(str));
        this.b = str2;
        this.c = str3;
    }

    @Override // com.inmobi.ads.bu
    public final String a() {
        return this.c;
    }

    @Override // com.inmobi.ads.bu
    public final String b() {
        br next;
        int i;
        if (this.g != null) {
            return this.g;
        }
        com.inmobi.ads.cache.d.a();
        List<String> listD = com.inmobi.ads.cache.d.d();
        if (!listD.isEmpty()) {
            Iterator<br> it = this.a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!listD.contains(next.a));
        } else {
            next = null;
            break;
        }
        if (next != null) {
            this.j = next;
            this.g = next.a;
            return this.g;
        }
        br brVarB = null;
        double d = (2.0d * this.i.b) / 1048576.0d;
        double d2 = (1.0d * this.i.c) / 1048576.0d;
        br brVarA = next;
        for (br brVar : this.a) {
            String[] strArrSplit = this.b.split(":");
            try {
                i = Integer.parseInt(strArrSplit[2]) + (Integer.parseInt(strArrSplit[1]) * 60);
            } catch (ArrayIndexOutOfBoundsException e) {
                i = 0;
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            }
            double d3 = (((double) i) * (1.0d * ((double) brVar.b))) / 8192.0d;
            brVar.c = d3;
            if (a(0.0d, d, d3)) {
                brVarA = a(brVarA, brVar, d3);
            } else {
                brVarB = a(d, d2, d3) ? b(brVarB, brVar, d3) : brVarB;
            }
        }
        a(brVarA, brVarB);
        if (TextUtils.isEmpty(this.g)) {
            b.c cVar = this.i.d;
            if (cVar.a || this.a.size() == 0) {
                return this.g;
            }
            CountDownLatch countDownLatch = new CountDownLatch(this.a.size());
            try {
                a(cVar, countDownLatch);
                countDownLatch.await(cVar.b, TimeUnit.MILLISECONDS);
            } catch (Exception e2) {
                new StringBuilder("SDK encountered an unexpected error in getting vast header response; ").append(e2.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            } finally {
                for (br brVar2 : this.a) {
                    double d4 = brVar2.c;
                    if (a(0.0d, d, d4)) {
                        brVarA = a(brVarA, brVar2, d4);
                    } else if (a(d, d2, d4)) {
                        brVarB = b(brVarB, brVar2, d4);
                    }
                }
                a(brVarA, brVarB);
            }
        }
        return this.g;
    }

    private void a(b.c cVar, CountDownLatch countDownLatch) {
        Iterator<br> it = this.a.iterator();
        while (it.hasNext()) {
            final bs bsVar = new bs(it.next(), cVar.b, countDownLatch);
            bsVar.c = SystemClock.elapsedRealtime();
            inMobiThreadBridge.executorExecute(bs.d, new Runnable() { // from class: com.inmobi.ads.bs.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.inmobi.commons.core.network.d dVarA = new com.inmobi.commons.core.network.f(bs.this.a).a();
                        if (dVarA != null) {
                            if (dVarA.a()) {
                                bs.this.a(dVarA);
                                return;
                            }
                            bs bsVar2 = bs.this;
                            try {
                                com.inmobi.signals.o.a().a(bsVar2.a.e());
                                com.inmobi.signals.o.a().b(dVarA.c());
                                com.inmobi.signals.o.a().c(SystemClock.elapsedRealtime() - bsVar2.c);
                                if (bsVar2.b.get() != null) {
                                    bsVar2.b.get().c = dVarA.c / 1048576;
                                }
                            } catch (Exception e) {
                                new StringBuilder("Handling Vast Media Header Request success encountered an unexpected error: ").append(e.getMessage());
                                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                            } finally {
                                bsVar2.a();
                            }
                        }
                    } catch (Exception e2) {
                        String unused = bs.e;
                        new StringBuilder("Network request failed with unexpected error: ").append(e2.getMessage());
                        NetworkError networkError = new NetworkError(NetworkError.ErrorCode.UNKNOWN_ERROR, "Network request failed with unknown error");
                        com.inmobi.commons.core.network.d dVar = new com.inmobi.commons.core.network.d(bs.this.a);
                        dVar.b = networkError;
                        bs.this.a(dVar);
                    }
                }
            });
        }
    }

    private static boolean a(double d, double d2, double d3) {
        return d3 > d && d3 <= d2;
    }

    private static br a(br brVar, br brVar2, double d) {
        return (brVar != null && d <= brVar.c) ? brVar : brVar2;
    }

    private static br b(br brVar, br brVar2, double d) {
        return (brVar != null && d >= brVar.c) ? brVar : brVar2;
    }

    private void a(br brVar, br brVar2) {
        if (brVar != null) {
            this.j = brVar;
            this.g = brVar.a;
        } else if (brVar2 != null) {
            this.j = brVar2;
            this.g = brVar2.a;
        }
    }

    @Override // com.inmobi.ads.bu
    public final List<br> c() {
        return this.a;
    }

    @Override // com.inmobi.ads.bu
    public final List<NativeTracker> d() {
        return this.d;
    }

    @Override // com.inmobi.ads.bu
    public final List<bp> e() {
        return this.e;
    }

    @Override // com.inmobi.ads.bu
    public final void a(bp bpVar) {
        this.h = bpVar;
    }

    @Override // com.inmobi.ads.bu
    public final bp f() {
        return this.h;
    }

    final void a(NativeTracker nativeTracker) {
        this.d.add(nativeTracker);
    }
}
