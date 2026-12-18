package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.Serializable;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AdStatesMachine.java */
/* JADX INFO: loaded from: classes3.dex */
public class iv {
    private static final Logger a = null;
    private final hm.a b;
    private final mb<String, Serializable> c;
    private final Executor d;
    private final Map<String, Boolean> e = new HashMap();
    private volatile long f;
    private volatile int g;
    private volatile int h;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/iv;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/iv;-><clinit>()V");
            safedk_iv_clinit_167f1c97c277c98635fcc2fc23422417();
            startTimeStats.stopMeasure("Liqzone/iv;-><clinit>()V");
        }
    }

    static void safedk_iv_clinit_167f1c97c277c98635fcc2fc23422417() {
        a = LoggerFactory.getLogger(iv.class);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: AdStatesMachine.java */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        private static final /* synthetic */ a[] c = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/iv$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/iv$a;-><clinit>()V");
            safedk_iv$a_clinit_0ea4418e8863449afe0c13fb3272c8ef();
            startTimeStats.stopMeasure("Liqzone/iv$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_iv$a_clinit_0ea4418e8863449afe0c13fb3272c8ef() {
            a = new a("FIRST_POSSIBILITY", 0);
            b = new a("SUBSEQUENT_POSSIBILITY", 1);
            c = new a[]{a, b};
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }
    }

    public iv(hm.a stateMachine, mb<String, Serializable> properties, Executor bulk) {
        this.g = Integer.MIN_VALUE;
        this.h = 0;
        this.b = stateMachine;
        this.d = bulk;
        this.c = properties;
        try {
            String lastAdString = (String) properties.a("postitial-adstates-last-ad");
            if (lastAdString == null) {
                this.f = 0L;
            } else {
                this.f = Long.parseLong(lastAdString);
            }
        } catch (lp e) {
            this.f = 0L;
            try {
                properties.c("postitial-adstates-last-ad");
            } catch (lp e2) {
                a.error("ERROR", (Throwable) e);
                try {
                    properties.a();
                } catch (lp e3) {
                    a.debug("MAJOR PROBLEM", (Throwable) e3);
                }
            }
            a.debug("<AdStatesMachine><1>, Error pulling lastAd from cache" + e.getMessage(), (Throwable) e);
        }
        a.info("LastAd:" + this.f);
        try {
            String lastDateString = (String) properties.a("postitial-adstates-last-date");
            if (lastDateString == null) {
                this.g = Integer.MIN_VALUE;
            } else {
                this.g = Integer.parseInt(lastDateString);
            }
        } catch (lp e4) {
            this.g = Integer.MIN_VALUE;
            try {
                properties.c("postitial-adstates-last-date");
            } catch (lp e5) {
                a.error("ERROR", (Throwable) e4);
                try {
                    properties.a();
                } catch (lp e6) {
                    a.debug("MAJOR PROBLEM", (Throwable) e6);
                }
            }
            a.debug("<AdStatesMachine><2>, Error pulling date from cache " + e4.getMessage(), (Throwable) e4);
        }
        a.info("LastDate:" + this.g);
        try {
            String adsTodayString = (String) properties.a("postitial-adstates-ads-today");
            if (adsTodayString == null) {
                this.h = 0;
            } else {
                this.h = Integer.parseInt(adsTodayString);
            }
        } catch (lp e7) {
            this.h = 0;
            try {
                properties.c("postitial-adstates-ads-today");
            } catch (lp e8) {
                a.error("ERROR", (Throwable) e7);
                try {
                    properties.a();
                } catch (lp e9) {
                    a.debug("MAJOR PROBLEM", (Throwable) e9);
                }
            }
            a.debug("<AdStatesMachine><3>, Error pulling ads today from cache " + e7.getMessage(), (Throwable) e7);
        }
        a.info("adsTodayString:" + this.h);
    }

    private void c() {
        final long lastAd = this.f;
        final int lastDate = this.g;
        final int adsToday = this.h;
        IQzoneThreadBridge.executorExecute(this.d, new Runnable() { // from class: iqzone.iv.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    synchronized (iv.this.c) {
                        iv.this.c.a("postitial-adstates-last-ad", String.valueOf(lastAd));
                        iv.this.c.a("postitial-adstates-last-date", String.valueOf(lastDate));
                        iv.this.c.a("postitial-adstates-ads-today", String.valueOf(adsToday));
                    }
                } catch (lp e) {
                    iv.a.error("ERROR", (Throwable) e);
                    try {
                        iv.this.c.a();
                    } catch (lp e2) {
                        iv.a.debug("MAJOR PROBLEM", (Throwable) e2);
                    }
                }
            }
        });
    }

    public synchronized long a() {
        boolean needMoreAdsToday;
        long returnLong;
        long total;
        long currentTime = System.currentTimeMillis();
        long delta = currentTime - this.f;
        Calendar cal = Calendar.getInstance();
        int date = cal.get(5);
        long timeBetween = this.b.h() * 1000;
        if (date != this.g) {
            this.g = date;
            this.h = 0;
            needMoreAdsToday = true;
        } else if (this.h < this.b.i()) {
            needMoreAdsToday = true;
        } else {
            needMoreAdsToday = false;
        }
        boolean returnVal = delta > timeBetween && this.b.f() && needMoreAdsToday;
        a.info("canShowAfterExit: " + returnVal);
        c();
        if (returnVal) {
            returnLong = 0;
        } else {
            long timeTillNext = timeBetween - delta;
            if (timeTillNext <= 0) {
                int hour = cal.get(10);
                int amPm = cal.get(9);
                if (amPm == 0) {
                    total = hour * 60 * 60 * 1000;
                } else {
                    total = (hour * 60 * 60 * 1000) + 43200000;
                }
                returnLong = total;
            } else {
                returnLong = timeTillNext;
            }
        }
        return returnLong;
    }

    public a a(fq terminationType) {
        a aVar;
        try {
            String lastTime = (String) this.c.a("postitial-adstates-last-type-" + terminationType.c());
            if (lastTime == null) {
                this.c.a("postitial-adstates-last-type-" + terminationType.c(), String.valueOf("1"));
                aVar = a.a;
            } else {
                aVar = a.b;
            }
            return aVar;
        } catch (lp e) {
            a.error("Really wierd error, defaulting to first possibility:", (Throwable) e);
            return a.a;
        }
    }

    public void b(fq terminationType) {
        this.e.put("postitial-adstates-skip-type-" + terminationType.c(), true);
    }
}
