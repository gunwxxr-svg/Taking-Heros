package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogEventRunnerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class hr {
    private static final Logger a = null;
    private final hq b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hr;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hr;-><clinit>()V");
            safedk_hr_clinit_83e8477f3ff3160ae4d8ccbcc47c002b();
            startTimeStats.stopMeasure("Liqzone/hr;-><clinit>()V");
        }
    }

    static void safedk_hr_clinit_83e8477f3ff3160ae4d8ccbcc47c002b() {
        a = LoggerFactory.getLogger(hr.class);
    }

    public hr(final fj context, final Executor threads, String applicationToken, jg serviceDAO, hm.a states, n fileNames) {
        File cacheDir = n.a(fileNames.n, context);
        lt<ia, byte[]> valueConvertJobToBytes = new lu<>(new lz(new ij()), new lz(new ls()));
        lt<byte[], InputStream> valueConvertBytesToStream = new lz<>(new lx());
        lt<Long, String> keyConvertLongToString = new ly();
        mb<Long, ia> converted = mc.a(cacheDir, keyConvertLongToString, valueConvertBytesToStream, keyConvertLongToString, valueConvertJobToBytes);
        File listCacheDir = n.a(fileNames.o, context);
        lt<LinkedList<Long>, byte[]> valueConvertListToBytes = new ih();
        lt<byte[], InputStream> valueConvertBytesToStream2 = new lz<>(new lx());
        mb<String, LinkedList<Long>> listCache = mc.a(listCacheDir, valueConvertBytesToStream2, valueConvertListToBytes);
        mz<LinkedList<Long>> rootProvider = new mx<LinkedList<Long>>() { // from class: iqzone.hr.1
            @Override // iqzone.mz
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LinkedList<Long> b() throws lp {
                return new LinkedList<>();
            }
        };
        my<LinkedList<Long>> provider = new nb<>(new mv("postitial-LogEventRunnerQueue", listCache, rootProvider));
        md<ia> fifo = new md<>(provider, converted);
        this.b = new hq(threads, fifo, applicationToken, serviceDAO, states) { // from class: iqzone.hr.2
            @Override // iqzone.hq, iqzone.kv
            protected void b(List<ia> next) {
                super.b(next);
                if (c() && context.f()) {
                    IQzoneThreadBridge.executorExecute(threads, new Runnable() { // from class: iqzone.hr.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(120000L);
                            } catch (InterruptedException e) {
                                hr.a.error("<LogImpressionRunnerFactory><1>, ERROR:", (Throwable) e);
                            }
                            hr.a.info("Restarting impression job pool.");
                            hr.this.b.a(false);
                        }
                    });
                }
            }
        };
    }

    public kv<ia> a() {
        return this.b;
    }
}
