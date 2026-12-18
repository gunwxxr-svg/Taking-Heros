package com.inmobi.commons.core.utilities;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ApplicationFocusChangeObserver.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String a = null;
    private static List<b> b;
    private static Object c;
    private static boolean d;
    private static HandlerThread e;
    private static final Object f = null;
    private static volatile a g;

    /* JADX INFO: compiled from: ApplicationFocusChangeObserver.java */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        void a(boolean z);
    }

    static {
        com.safedk.android.utils.Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/utilities/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/utilities/a;-><clinit>()V");
            safedk_a_clinit_7c789b23549cfdb940775099ec038892();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/utilities/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_7c789b23549cfdb940775099ec038892() {
        a = a.class.getSimpleName();
        b = new ArrayList();
        d = false;
        e = null;
        f = new Object();
    }

    public static a a() {
        a aVar = g;
        if (aVar == null) {
            synchronized (f) {
                aVar = g;
                if (aVar == null) {
                    aVar = new a();
                    g = aVar;
                }
            }
        }
        return aVar;
    }

    private a() {
    }

    public final void a(b bVar) {
        b.add(bVar);
        if (b.size() == 1 && com.inmobi.commons.a.a.a()) {
            HandlerThread handlerThread = new HandlerThread("ApplicationFocusChangeObserverHandler");
            e = handlerThread;
            inMobiThreadBridge.threadStart(handlerThread);
            Class<?>[] declaredClasses = Application.class.getDeclaredClasses();
            Class<?> cls = null;
            int length = declaredClasses.length;
            int i = 0;
            while (i < length) {
                Class<?> cls2 = declaredClasses[i];
                if (cls2.getSimpleName().equalsIgnoreCase("ActivityLifecycleCallbacks")) {
                    new Class[1][0] = cls2;
                } else {
                    cls2 = cls;
                }
                i++;
                cls = cls2;
            }
            c = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.inmobi.commons.core.utilities.a.1
                private final Handler b = new HandlerC0098a(a.e.getLooper());
                private WeakReference<Activity> c;

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                    if (objArr != null) {
                        switch (method.getName()) {
                            case "onActivityStarted":
                            case "onActivityResumed":
                                Activity activity = (Activity) objArr[0];
                                if (this.c == null || this.c.get() != activity) {
                                    this.c = new WeakReference<>(activity);
                                }
                                this.b.removeMessages(1001);
                                this.b.sendEmptyMessage(1002);
                                break;
                            case "onActivityStopped":
                                Activity activity2 = (Activity) objArr[0];
                                if (this.c != null && this.c.get() == activity2) {
                                    this.b.sendEmptyMessageDelayed(1001, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
                                    break;
                                }
                                break;
                        }
                        return null;
                    }
                    return null;
                }
            });
            Application application = (Application) com.inmobi.commons.a.a.b();
            if (c != null) {
                try {
                    Application.class.getMethod("registerActivityLifecycleCallbacks", cls).invoke(application, c);
                } catch (IllegalAccessException e2) {
                } catch (NoSuchMethodException e3) {
                } catch (InvocationTargetException e4) {
                } catch (Exception e5) {
                    try {
                        HashMap map = new HashMap();
                        map.put("type", "GenericException");
                        map.put("message", e5.getMessage());
                        com.inmobi.commons.core.e.b.a();
                        com.inmobi.commons.core.e.b.a("root", "ExceptionCaught", map);
                    } catch (Exception e6) {
                        new StringBuilder("Error in submitting telemetry event : (").append(e5.getMessage()).append(")");
                    }
                }
            }
        }
    }

    public static void b() {
        d = true;
    }

    public static void c() {
        d = false;
    }

    /* JADX INFO: renamed from: com.inmobi.commons.core.utilities.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApplicationFocusChangeObserver.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class HandlerC0098a extends Handler {
        boolean a;

        HandlerC0098a(Looper looper) {
            super(looper);
            this.a = true;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (!a.d) {
                if (message.what == 1001 && this.a) {
                    this.a = false;
                    a.a(false);
                    String unused = a.a;
                } else if (message.what == 1002 && !this.a) {
                    this.a = true;
                    a.a(true);
                    String unused2 = a.a;
                }
            }
        }
    }

    static /* synthetic */ void a(final boolean z) {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return;
        }
        new Handler(contextB.getMainLooper()).post(new Runnable() { // from class: com.inmobi.commons.core.utilities.a.2
            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = a.b.iterator();
                while (it.hasNext()) {
                    try {
                        ((b) it.next()).a(z);
                    } catch (Exception e2) {
                        String unused = a.a;
                        new StringBuilder("SDK encountered an unexpected error in handling focus change event; ").append(e2.getMessage());
                    }
                }
            }
        });
    }
}
