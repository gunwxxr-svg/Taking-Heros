package iqzone;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: classes3.dex */
class jw {
    final b a = new b();
    final Context b;
    final ExecutorService c;
    final jx d;
    final Map<String, jq> e;
    final Map<Object, jo> f;
    final Map<Object, jo> g;
    final Set<Object> h;
    final Handler i;
    final Handler j;
    final jr k;
    final kp l;
    final List<jq> m;
    final c n;
    final boolean o;
    boolean p;

    jw(Context context, ExecutorService service, Handler mainThreadHandler, jx downloader, jr cache, kp stats) {
        IQzoneThreadBridge.threadStart(this.a);
        kt.a(this.a.getLooper());
        this.b = context;
        this.c = service;
        this.e = new LinkedHashMap();
        this.f = new WeakHashMap();
        this.g = new WeakHashMap();
        this.h = new HashSet();
        this.i = new a(this.a.getLooper(), this);
        this.d = downloader;
        this.j = mainThreadHandler;
        this.k = cache;
        this.l = stats;
        this.m = new ArrayList(4);
        this.p = kt.d(this.b);
        this.o = kt.b(context, "android.permission.ACCESS_NETWORK_STATE");
        this.n = new c(this);
        this.n.a();
    }

    void a(jo action) {
        this.i.sendMessage(this.i.obtainMessage(1, action));
    }

    void b(jo action) {
        this.i.sendMessage(this.i.obtainMessage(2, action));
    }

    void a(jq hunter) {
        this.i.sendMessage(this.i.obtainMessage(4, hunter));
    }

    void b(jq hunter) {
        this.i.sendMessageDelayed(this.i.obtainMessage(5, hunter), 500L);
    }

    void c(jq hunter) {
        this.i.sendMessage(this.i.obtainMessage(6, hunter));
    }

    void a(NetworkInfo info) {
        this.i.sendMessage(this.i.obtainMessage(9, info));
    }

    void a(boolean airplaneMode) {
        this.i.sendMessage(this.i.obtainMessage(10, airplaneMode ? 1 : 0, 0));
    }

    void c(jo action) {
        a(action, true);
    }

    void a(jo action, boolean dismissFailed) {
        if (this.h.contains(action.l())) {
            this.g.put(action.d(), action);
            if (action.j().l) {
                kt.a("Dispatcher", "paused", action.b.a(), "because tag '" + action.l() + "' is paused");
                return;
            }
            return;
        }
        jq hunter = this.e.get(action.e());
        if (hunter != null) {
            hunter.a(action);
            return;
        }
        if (this.c.isShutdown()) {
            if (action.j().l) {
                kt.a("Dispatcher", "ignored", action.b.a(), "because shut down");
                return;
            }
            return;
        }
        jq hunter2 = jq.a(action.j(), this, this.k, this.l, action);
        hunter2.n = this.c.submit(hunter2);
        this.e.put(action.e(), hunter2);
        if (dismissFailed) {
            this.f.remove(action.d());
        }
        if (action.j().l) {
            kt.a("Dispatcher", "enqueued", action.b.a());
        }
    }

    void d(jo action) {
        String key = action.e();
        jq hunter = this.e.get(key);
        if (hunter != null) {
            hunter.b(action);
            if (hunter.b()) {
                this.e.remove(key);
                if (action.j().l) {
                    kt.a("Dispatcher", "canceled", action.c().a());
                }
            }
        }
        if (this.h.contains(action.l())) {
            this.g.remove(action.d());
            if (action.j().l) {
                kt.a("Dispatcher", "canceled", action.c().a(), "because paused request got canceled");
            }
        }
        jo remove = this.f.remove(action.d());
        if (remove != null && remove.j().l) {
            kt.a("Dispatcher", "canceled", remove.c().a(), "from replaying");
        }
    }

    void a(Object tag) {
        if (this.h.add(tag)) {
            Iterator<jq> it = this.e.values().iterator();
            while (it.hasNext()) {
                jq hunter = it.next();
                boolean loggingEnabled = hunter.j().l;
                jo single = hunter.i();
                List<jo> joined = hunter.k();
                boolean hasMultiple = (joined == null || joined.isEmpty()) ? false : true;
                if (single != null || hasMultiple) {
                    if (single != null && single.l().equals(tag)) {
                        hunter.b(single);
                        this.g.put(single.d(), single);
                        if (loggingEnabled) {
                            kt.a("Dispatcher", "paused", single.b.a(), "because tag '" + tag + "' was paused");
                        }
                    }
                    if (hasMultiple) {
                        for (int i = joined.size() - 1; i >= 0; i--) {
                            jo action = joined.get(i);
                            if (action.l().equals(tag)) {
                                hunter.b(action);
                                this.g.put(action.d(), action);
                                if (loggingEnabled) {
                                    kt.a("Dispatcher", "paused", action.b.a(), "because tag '" + tag + "' was paused");
                                }
                            }
                        }
                    }
                    if (hunter.b()) {
                        it.remove();
                        if (loggingEnabled) {
                            kt.a("Dispatcher", "canceled", kt.a(hunter), "all actions paused");
                        }
                    }
                }
            }
        }
    }

    void b(Object tag) {
        if (this.h.remove(tag)) {
            List<jo> batch = null;
            Iterator<jo> i = this.g.values().iterator();
            while (i.hasNext()) {
                jo action = i.next();
                if (action.l().equals(tag)) {
                    if (batch == null) {
                        batch = new ArrayList<>();
                    }
                    batch.add(action);
                    i.remove();
                }
            }
            if (batch != null) {
                this.j.sendMessage(this.j.obtainMessage(13, batch));
            }
        }
    }

    void d(jq hunter) {
        if (!hunter.c()) {
            if (this.c.isShutdown()) {
                a(hunter, false);
                return;
            }
            NetworkInfo networkInfo = null;
            if (this.o) {
                ConnectivityManager connectivityManager = (ConnectivityManager) kt.a(this.b, "connectivity");
                networkInfo = IQzoneNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager);
            }
            boolean hasConnectivity = networkInfo != null && IQzoneNetworkBridge.networkInfoIsConnected(networkInfo);
            boolean shouldRetryHunter = hunter.a(this.p, networkInfo);
            boolean supportsReplay = hunter.d();
            if (!shouldRetryHunter) {
                boolean willReplay = this.o && supportsReplay;
                a(hunter, willReplay);
                if (willReplay) {
                    f(hunter);
                    return;
                }
                return;
            }
            if (!this.o || hasConnectivity) {
                if (hunter.j().l) {
                    kt.a("Dispatcher", "retrying", kt.a(hunter));
                }
                if (hunter.l() instanceof kg.a) {
                    hunter.i |= kf.a.d;
                }
                hunter.n = this.c.submit(hunter);
                return;
            }
            a(hunter, supportsReplay);
            if (supportsReplay) {
                f(hunter);
            }
        }
    }

    void e(jq hunter) {
        if (ke.b(hunter.g())) {
            this.k.a(hunter.f(), hunter.e());
        }
        this.e.remove(hunter.f());
        g(hunter);
        if (hunter.j().l) {
            kt.a("Dispatcher", "batched", kt.a(hunter), "for completion");
        }
    }

    void a() {
        List<jq> copy = new ArrayList<>(this.m);
        this.m.clear();
        this.j.sendMessage(this.j.obtainMessage(8, copy));
        a(copy);
    }

    void a(jq hunter, boolean willReplay) {
        if (hunter.j().l) {
            kt.a("Dispatcher", "batched", kt.a(hunter), "for error" + (willReplay ? " (will replay)" : ""));
        }
        this.e.remove(hunter.f());
        g(hunter);
    }

    void b(boolean airplaneMode) {
        this.p = airplaneMode;
    }

    void b(NetworkInfo info) {
        if (this.c instanceof kk) {
            ((kk) this.c).a(info);
        }
        if (info != null && IQzoneNetworkBridge.networkInfoIsConnected(info)) {
            b();
        }
    }

    private void b() {
        if (!this.f.isEmpty()) {
            Iterator<jo> iterator = this.f.values().iterator();
            while (iterator.hasNext()) {
                jo action = iterator.next();
                iterator.remove();
                if (action.j().l) {
                    kt.a("Dispatcher", "replaying", action.c().a());
                }
                a(action, false);
            }
        }
    }

    private void f(jq hunter) {
        jo action = hunter.i();
        if (action != null) {
            e(action);
        }
        List<jo> joined = hunter.k();
        if (joined != null) {
            int n = joined.size();
            for (int i = 0; i < n; i++) {
                jo join = joined.get(i);
                e(join);
            }
        }
    }

    private void e(jo action) {
        Object target = action.d();
        if (target != null) {
            action.k = true;
            this.f.put(target, action);
        }
    }

    private void g(jq hunter) {
        if (!hunter.c()) {
            this.m.add(hunter);
            if (!this.i.hasMessages(7)) {
                this.i.sendEmptyMessageDelayed(7, 200L);
            }
        }
    }

    private void a(List<jq> copy) {
        if (copy != null && !copy.isEmpty()) {
            jq hunter = copy.get(0);
            ki picasso = hunter.j();
            if (picasso.l) {
                StringBuilder builder = new StringBuilder();
                for (jq bitmapHunter : copy) {
                    if (builder.length() > 0) {
                        builder.append(", ");
                    }
                    builder.append(kt.a(bitmapHunter));
                }
                kt.a("Dispatcher", "delivered", builder.toString());
            }
        }
    }

    /* JADX INFO: compiled from: Dispatcher.java */
    static class a extends Handler {
        private final jw a;

        public a(Looper looper, jw dispatcher) {
            super(looper);
            this.a = dispatcher;
        }

        @Override // android.os.Handler
        public void handleMessage(final Message msg) {
            switch (msg.what) {
                case 1:
                    jo action = (jo) msg.obj;
                    this.a.c(action);
                    break;
                case 2:
                    jo action2 = (jo) msg.obj;
                    this.a.d(action2);
                    break;
                case 3:
                case 8:
                default:
                    ki.a.post(new Runnable() { // from class: iqzone.jw.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new AssertionError("Unknown handler message received: " + msg.what);
                        }
                    });
                    break;
                case 4:
                    jq hunter = (jq) msg.obj;
                    this.a.e(hunter);
                    break;
                case 5:
                    jq hunter2 = (jq) msg.obj;
                    this.a.d(hunter2);
                    break;
                case 6:
                    jq hunter3 = (jq) msg.obj;
                    this.a.a(hunter3, false);
                    break;
                case 7:
                    this.a.a();
                    break;
                case 9:
                    NetworkInfo info = (NetworkInfo) msg.obj;
                    this.a.b(info);
                    break;
                case 10:
                    this.a.b(msg.arg1 == 1);
                    break;
                case 11:
                    Object tag = msg.obj;
                    this.a.a(tag);
                    break;
                case 12:
                    Object tag2 = msg.obj;
                    this.a.b(tag2);
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: Dispatcher.java */
    static class b extends HandlerThread {
        b() {
            super("Picasso-Dispatcher", 10);
        }
    }

    /* JADX INFO: compiled from: Dispatcher.java */
    static class c extends BroadcastReceiver {
        private final jw a;

        /* JADX WARN: Illegal instructions before constructor call */
        c(jw dispatcher) {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/jw$c;-><init>(Liqzone/jw;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(dispatcher, startTimeStats);
            startTimeStats.stopMeasure("Liqzone/jw$c;-><init>(Liqzone/jw;)V");
        }

        public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
            if (p0 == null) {
                return;
            }
            p0.addAction(p1);
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
            if (p0 == null) {
                return false;
            }
            return p0.getBooleanExtra(p1, p2);
        }

        public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
            if (p0 == null) {
                return false;
            }
            return p0.hasExtra(p1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/jw$c;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/jw$c;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_jw$c_onReceive_dfe445914de9a027e57562f1a030ae31(context, intent);
                startTimeStats.stopMeasure("Liqzone/jw$c;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private c(jw p1, StartTimeStats p2) {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/jw$c;-><init>(Liqzone/jw;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/jw$c;-><init>(Liqzone/jw;)V")) {
                this.a = p1;
            }
        }

        void a() {
            IntentFilter filter = new IntentFilter();
            safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.intent.action.AIRPLANE_MODE");
            if (this.a.o) {
                safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(filter, "android.net.conn.CONNECTIVITY_CHANGE");
            }
            this.a.b.registerReceiver(this, filter);
        }

        public void safedk_jw$c_onReceive_dfe445914de9a027e57562f1a030ae31(Context p0, Intent p1) {
            if (p1 != null) {
                String action = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1);
                if ("android.intent.action.AIRPLANE_MODE".equals(action)) {
                    if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(p1, "state")) {
                        this.a.a(safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(p1, "state", false));
                    }
                } else if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
                    ConnectivityManager connectivityManager = (ConnectivityManager) kt.a(p0, "connectivity");
                    this.a.a(IQzoneNetworkBridge.connectivityManagerGetActiveNetworkInfo(connectivityManager));
                }
            }
        }
    }
}
