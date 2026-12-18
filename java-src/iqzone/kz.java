package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LimitingExecutorServiceFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class kz {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/kz;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kz;-><clinit>()V");
            safedk_kz_clinit_54dd70f43676fae442fcb13485a58590();
            startTimeStats.stopMeasure("Liqzone/kz;-><clinit>()V");
        }
    }

    static void safedk_kz_clinit_54dd70f43676fae442fcb13485a58590() {
        a = LoggerFactory.getLogger(kz.class);
    }

    public static ky a(final ExecutorService internal, Executor callbackThreads, int limit) {
        Executor scheduler = new lb(Executors.newSingleThreadExecutor());
        mz<Integer> idProvider = new mz<Integer>() { // from class: iqzone.kz.1
            private int a = 0;

            @Override // iqzone.mz
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public synchronized Integer b() {
                int i;
                i = this.a;
                this.a = i + 1;
                return Integer.valueOf(i);
            }
        };
        final le states = new le(callbackThreads, limit, idProvider);
        final Runnable cleaner = new Runnable() { // from class: iqzone.kz.2
            @Override // java.lang.Runnable
            public void run() {
                states.a();
            }
        };
        IQzoneThreadBridge.executorExecute(scheduler, new Runnable() { // from class: iqzone.kz.3
            @Override // java.lang.Runnable
            public void run() {
                while (true) {
                    try {
                        cleaner.run();
                        final le.a next = states.b();
                        Future<Void> future = internal.submit(new Callable<Void>() { // from class: iqzone.kz.3.1
                            @Override // java.util.concurrent.Callable
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public Void call() throws Exception {
                                try {
                                    if (states.b(next)) {
                                        try {
                                            try {
                                                next.a().run();
                                            } catch (Throwable t) {
                                                kz.a.error("<LimitingExecutorServiceFactory><1>, ERROR:", t);
                                            }
                                            return null;
                                        } finally {
                                            states.c(next);
                                        }
                                    }
                                    return null;
                                } catch (Throwable t2) {
                                    kz.a.error("<LimitingExecutorServiceFactory><2>, ERROR:", t2);
                                    return null;
                                }
                            }
                        });
                        states.a(future, next);
                    } catch (InterruptedException e) {
                        kz.a.error("<LimitingExecutorServiceFactory><2>, FATAL ERROR:", (Throwable) e);
                        return;
                    }
                }
            }
        });
        ClassLoader classloader = ky.class.getClassLoader();
        InvocationHandler handler = new InvocationHandler() { // from class: iqzone.kz.4
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                Class<?>[] paramTypes = method.getParameterTypes();
                if (method.getDeclaringClass().equals(Executor.class) && paramTypes.length == 1 && paramTypes[0].equals(Runnable.class)) {
                    states.a((Runnable) args[0], new kw<Void, Void>() { // from class: iqzone.kz.4.1
                        @Override // iqzone.kw
                        public Void a(Void value) {
                            return null;
                        }
                    });
                    cleaner.run();
                    return null;
                }
                if (method.getDeclaringClass().equals(ky.class) && paramTypes.length == 2 && paramTypes[0].equals(Runnable.class) && paramTypes[1].equals(kw.class) && method.getReturnType().equals(mr.class)) {
                    mr control = states.a((Runnable) args[0], (kw<Void, Void>) args[1]);
                    cleaner.run();
                    return control;
                }
                return method.invoke(internal, args);
            }
        };
        return (ky) Proxy.newProxyInstance(classloader, new Class[]{ky.class}, handler);
    }
}
