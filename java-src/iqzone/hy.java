package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: UpdateConfigRunnerFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class hy {
    private static final Logger a = null;
    private final hx b;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hy;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hy;-><clinit>()V");
            safedk_hy_clinit_d4ea5d6735eb33f7b29e45527d44c61b();
            startTimeStats.stopMeasure("Liqzone/hy;-><clinit>()V");
        }
    }

    static void safedk_hy_clinit_d4ea5d6735eb33f7b29e45527d44c61b() {
        a = LoggerFactory.getLogger(hy.class);
    }

    public hy(final fj context, final Executor threads, String applicationToken, jg serviceDAO, hm.a states, kw<Void, Set<fq>> newTypesCallback, n fileNames) {
        File cacheDir = n.a(fileNames.l, context);
        lt<ig, byte[]> valueConvertJobToBytes = new lu<>(new lz(new iq()), new lz(new ls()));
        lt<byte[], InputStream> valueConvertBytesToStream = new lz<>(new lx());
        lt<Long, String> keyConvertLongToString = new ly();
        mb<Long, ig> converted = mc.a(cacheDir, keyConvertLongToString, valueConvertBytesToStream, keyConvertLongToString, valueConvertJobToBytes);
        File listCacheDir = n.a(fileNames.m, context);
        lt<LinkedList<Long>, byte[]> valueConvertListToBytes = new ih();
        lt<byte[], InputStream> valueConvertBytesToStream2 = new lz<>(new lx());
        mb<String, LinkedList<Long>> listCache = mc.a(listCacheDir, valueConvertBytesToStream2, valueConvertListToBytes);
        mz<LinkedList<Long>> rootProvider = new mz<LinkedList<Long>>() { // from class: iqzone.hy.1
            @Override // iqzone.mz
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public LinkedList<Long> b() throws lp {
                return new LinkedList<>();
            }
        };
        my<LinkedList<Long>> provider = new nb<>(new mv("postitial-UpdateConfigRunnerQueue", listCache, rootProvider));
        md<ig> fifo = new md<>(provider, converted);
        this.b = new hx(threads, fifo, applicationToken, serviceDAO, states, newTypesCallback) { // from class: iqzone.hy.2
            @Override // iqzone.hx, iqzone.kv
            protected void b() {
                super.b();
                if (c() && context.f()) {
                    IQzoneThreadBridge.executorExecute(threads, new Runnable() { // from class: iqzone.hy.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                Thread.sleep(120000L);
                            } catch (InterruptedException e) {
                                hy.a.error("<UpdateConfigRunnerFactory><1>, ERROR:", (Throwable) e);
                            }
                            hy.a.info("Restarting update config job pool.");
                            hy.this.b.a(false);
                        }
                    });
                }
            }
        };
    }

    public hx a() {
        return this.b;
    }
}
