package com.google.obf;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class ik extends ij {
    private static AdvertisingIdClient e = null;
    private static CountDownLatch f = new CountDownLatch(1);
    private static volatile boolean g;
    private boolean h;

    public static ik a(String str, Context context) {
        return a(str, context, true);
    }

    public static ik a(String str, Context context, boolean z) {
        Cif cif = new Cif();
        a(str, context, cif);
        if (z) {
            synchronized (ik.class) {
                if (e == null) {
                    new Thread(new b(context)).start();
                }
            }
        }
        return new ik(context, cif, new iq(239), z);
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    class a {
        private String b;
        private boolean c;

        public a(String str, boolean z) {
            this.b = str;
            this.c = z;
        }

        public String a() {
            return this.b;
        }

        public boolean b() {
            return this.c;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class b implements Runnable {
        private Context a;

        public b(Context context) {
            this.a = context.getApplicationContext();
            if (this.a == null) {
                this.a = context;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ik.class) {
                try {
                    try {
                        if (ik.e == null) {
                            AdvertisingIdClient advertisingIdClient = new AdvertisingIdClient(this.a);
                            advertisingIdClient.start();
                            AdvertisingIdClient unused = ik.e = advertisingIdClient;
                        }
                    } catch (GooglePlayServicesNotAvailableException e) {
                        boolean unused2 = ik.g = true;
                    } finally {
                        ik.f.countDown();
                    }
                } catch (GooglePlayServicesRepairableException e2) {
                    ik.f.countDown();
                } catch (IOException e3) {
                    ik.f.countDown();
                }
            }
        }
    }

    protected ik(Context context, in inVar, io ioVar, boolean z) {
        super(context, inVar, ioVar);
        this.h = z;
    }

    a e() throws IOException {
        a aVar;
        try {
            if (!f.await(2L, TimeUnit.SECONDS)) {
                return new a(null, false);
            }
            synchronized (ik.class) {
                if (e == null) {
                    aVar = new a(null, false);
                } else {
                    AdvertisingIdClient.Info info = e.getInfo();
                    aVar = new a(a(info.getId()), info.isLimitAdTrackingEnabled());
                }
            }
            return aVar;
        } catch (InterruptedException e2) {
            return new a(null, false);
        }
    }

    @Override // com.google.obf.ij, com.google.obf.ii
    protected void b(Context context) {
        super.b(context);
        try {
            if (g || !this.h) {
                a(24, d(context));
            } else {
                a aVarE = e();
                String strA = aVarE.a();
                if (strA != null) {
                    a(28, aVarE.b() ? 1L : 0L);
                    a(26, 5L);
                    a(24, strA);
                }
            }
        } catch (ij.a e2) {
        } catch (IOException e3) {
        }
    }
}
