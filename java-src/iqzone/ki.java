package iqzone;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.support.v4.internal.view.SupportMenu;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Picasso.java */
/* JADX INFO: loaded from: classes4.dex */
public class ki {
    static final Handler a = null;
    static volatile ki b;
    final Context c;
    final jw d;
    final jr e;
    final kp f;
    final Map<Object, jo> g;
    final Map<ImageView, jv> h;
    final ReferenceQueue<Object> i;
    final Bitmap.Config j;
    boolean k;
    volatile boolean l;
    boolean m;
    private final c n;
    private final f o;
    private final b p;
    private final List<kn> q;

    /* JADX INFO: compiled from: Picasso.java */
    /* JADX INFO: loaded from: classes5.dex */
    public interface c {
        void a(ki kiVar, Uri uri, Exception exc);
    }

    /* JADX INFO: compiled from: Picasso.java */
    /* JADX INFO: loaded from: classes5.dex */
    public interface f {
        public static final f a = new f() { // from class: iqzone.ki.f.1
            @Override // iqzone.ki.f
            public kl a(kl request) {
                return request;
            }
        };

        kl a(kl klVar);
    }

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/ki;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ki;-><clinit>()V");
            safedk_ki_clinit_01280fb765925f6178dc828bac6490dd();
            startTimeStats.stopMeasure("Liqzone/ki;-><clinit>()V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Picasso.java */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class e {
        public static final e a = null;
        public static final e b = null;
        public static final e c = null;
        private static final /* synthetic */ e[] d = null;

        static {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/ki$e;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ki$e;-><clinit>()V");
            safedk_ki$e_clinit_cc968d6f2ab86765389de347dda5a1b2();
            startTimeStats.stopMeasure("Liqzone/ki$e;-><clinit>()V");
        }

        private e(String str, int i) {
            super(str, i);
        }

        public static e valueOf(String name) {
            return (e) Enum.valueOf(e.class, name);
        }

        public static e[] values() {
            return (e[]) d.clone();
        }

        static void safedk_ki$e_clinit_cc968d6f2ab86765389de347dda5a1b2() {
            a = new e("LOW", 0);
            b = new e("NORMAL", 1);
            c = new e("HIGH", 2);
            d = new e[]{a, b, c};
        }
    }

    static void safedk_ki_clinit_01280fb765925f6178dc828bac6490dd() {
        a = new Handler(Looper.getMainLooper()) { // from class: iqzone.ki.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 3:
                        jo action = (jo) msg.obj;
                        if (action.j().l) {
                            kt.a("Main", "canceled", action.b.a(), "target got garbage collected");
                        }
                        action.a.a(action.d());
                        return;
                    case 8:
                        List<jq> batch = (List) msg.obj;
                        int n = batch.size();
                        for (int i = 0; i < n; i++) {
                            jq hunter = batch.get(i);
                            hunter.b.a(hunter);
                        }
                        return;
                    case 13:
                        List<jo> batch2 = (List) msg.obj;
                        int n2 = batch2.size();
                        for (int i2 = 0; i2 < n2; i2++) {
                            jo action2 = batch2.get(i2);
                            action2.a.c(action2);
                        }
                        return;
                    default:
                        throw new AssertionError("Unknown handler message received: " + msg.what);
                }
            }
        };
        b = null;
    }

    ki(Context context, jw dispatcher, jr cache, c listener, f requestTransformer, List<kn> extraRequestHandlers, kp stats, Bitmap.Config defaultBitmapConfig, boolean indicatorsEnabled, boolean loggingEnabled) {
        this.c = context;
        this.d = dispatcher;
        this.e = cache;
        this.n = listener;
        this.o = requestTransformer;
        this.j = defaultBitmapConfig;
        int extraCount = extraRequestHandlers != null ? extraRequestHandlers.size() : 0;
        List<kn> allRequestHandlers = new ArrayList<>(7 + extraCount);
        allRequestHandlers.add(new ko(context));
        if (extraRequestHandlers != null) {
            allRequestHandlers.addAll(extraRequestHandlers);
        }
        allRequestHandlers.add(new jt(context));
        allRequestHandlers.add(new kd(context));
        allRequestHandlers.add(new ju(context));
        allRequestHandlers.add(new jp(context));
        allRequestHandlers.add(new jz(context));
        allRequestHandlers.add(new kg(dispatcher.d, stats));
        this.q = Collections.unmodifiableList(allRequestHandlers);
        this.f = stats;
        this.g = new WeakHashMap();
        this.h = new WeakHashMap();
        this.k = indicatorsEnabled;
        this.l = loggingEnabled;
        this.i = new ReferenceQueue<>();
        this.p = new b(this.i, a);
        IQzoneThreadBridge.threadStart(this.p);
    }

    public void a(ImageView view) {
        a((Object) view);
    }

    public km a(Uri uri) {
        return new km(this, uri, 0);
    }

    public km a(String path) {
        if (path == null) {
            return new km(this, null, 0);
        }
        if (path.trim().length() == 0) {
            throw new IllegalArgumentException("Path must not be empty.");
        }
        return a(Uri.parse(path));
    }

    List<kn> a() {
        return this.q;
    }

    kl a(kl request) {
        kl transformed = this.o.a(request);
        if (transformed == null) {
            throw new IllegalStateException("Request transformer " + this.o.getClass().getCanonicalName() + " returned null for " + request);
        }
        return transformed;
    }

    void a(ImageView view, jv request) {
        this.h.put(view, request);
    }

    void a(jo action) {
        Object target = action.d();
        if (target != null && this.g.get(target) != action) {
            a(target);
            this.g.put(target, action);
        }
        b(action);
    }

    void b(jo action) {
        this.d.a(action);
    }

    Bitmap b(String key) {
        Bitmap cached = this.e.a(key);
        if (cached != null) {
            this.f.a();
        } else {
            this.f.b();
        }
        return cached;
    }

    void a(jq hunter) {
        jo single = hunter.i();
        List<jo> joined = hunter.k();
        boolean hasMultiple = (joined == null || joined.isEmpty()) ? false : true;
        boolean shouldDeliver = single != null || hasMultiple;
        if (shouldDeliver) {
            Uri uri = hunter.h().d;
            Exception exception = hunter.l();
            Bitmap result = hunter.e();
            d from = hunter.m();
            if (single != null) {
                a(result, from, single);
            }
            if (hasMultiple) {
                int n = joined.size();
                for (int i = 0; i < n; i++) {
                    jo join = joined.get(i);
                    a(result, from, join);
                }
            }
            if (this.n != null && exception != null) {
                this.n.a(this, uri, exception);
            }
        }
    }

    void c(jo action) {
        Bitmap bitmap = null;
        if (ke.a(action.e)) {
            bitmap = b(action.e());
        }
        if (bitmap != null) {
            a(bitmap, d.a, action);
            if (this.l) {
                kt.a("Main", "completed", action.b.a(), "from " + d.a);
                return;
            }
            return;
        }
        a(action);
        if (this.l) {
            kt.a("Main", "resumed", action.b.a());
        }
    }

    private void a(Bitmap result, d from, jo action) {
        if (!action.f()) {
            if (!action.g()) {
                this.g.remove(action.d());
            }
            if (result != null) {
                if (from == null) {
                    throw new AssertionError("LoadedFrom cannot be null.");
                }
                action.a(result, from);
                if (this.l) {
                    kt.a("Main", "completed", action.b.a(), "from " + from);
                    return;
                }
                return;
            }
            action.a();
            if (this.l) {
                kt.a("Main", "errored", action.b.a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Object target) {
        kt.a();
        jo action = this.g.remove(target);
        if (action != null) {
            action.b();
            this.d.b(action);
        }
        if (target instanceof ImageView) {
            ImageView targetImageView = (ImageView) target;
            jv deferredRequestCreator = this.h.remove(targetImageView);
            if (deferredRequestCreator != null) {
                deferredRequestCreator.a();
            }
        }
    }

    /* JADX INFO: compiled from: Picasso.java */
    /* JADX INFO: loaded from: classes5.dex */
    static class b extends Thread {
        private final ReferenceQueue<Object> a;
        private final Handler b;

        b(ReferenceQueue<Object> referenceQueue, Handler handler) {
            this.a = referenceQueue;
            this.b = handler;
            setDaemon(true);
            setName("Picasso-refQueue");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(10);
            while (true) {
                try {
                    jo.a<?> remove = (jo.a) this.a.remove(1000L);
                    Message message = this.b.obtainMessage();
                    if (remove != null) {
                        message.what = 3;
                        message.obj = remove.a;
                        this.b.sendMessage(message);
                    } else {
                        message.recycle();
                    }
                } catch (InterruptedException e) {
                    return;
                } catch (Exception e2) {
                    this.b.post(new Runnable() { // from class: iqzone.ki.b.1
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new RuntimeException(e2);
                        }
                    });
                    return;
                }
            }
        }
    }

    public static ki a(Context context) {
        if (b == null) {
            synchronized (ki.class) {
                if (b == null) {
                    b = new a(context).a();
                }
            }
        }
        return b;
    }

    /* JADX INFO: compiled from: Picasso.java */
    /* JADX INFO: loaded from: classes5.dex */
    public static class a {
        private final Context a;
        private jx b;
        private ExecutorService c;
        private jr d;
        private c e;
        private f f;
        private List<kn> g;
        private Bitmap.Config h;
        private boolean i;
        private boolean j;

        public a(Context context) {
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null.");
            }
            this.a = context.getApplicationContext();
        }

        public ki a() {
            Context context = this.a;
            if (this.b == null) {
                this.b = kt.a(context);
            }
            if (this.d == null) {
                this.d = new kb(context);
            }
            if (this.c == null) {
                this.c = new kk();
            }
            if (this.f == null) {
                this.f = f.a;
            }
            kp stats = new kp(this.d);
            jw dispatcher = new jw(context, this.c, ki.a, this.b, this.d, stats);
            return new ki(context, dispatcher, this.d, this.e, this.f, this.g, stats, this.h, this.i, this.j);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Picasso.java */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class d {
        public static final d a = null;
        public static final d b = null;
        public static final d c = null;
        private static final /* synthetic */ d[] e = null;
        final int d;

        static {
            Logger.d("IQzone|SafeDK: Execution> Liqzone/ki$d;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ki$d;-><clinit>()V");
            safedk_ki$d_clinit_7e84d3191d10e30b2ff45925b374bd38();
            startTimeStats.stopMeasure("Liqzone/ki$d;-><clinit>()V");
        }

        public static d valueOf(String name) {
            return (d) Enum.valueOf(d.class, name);
        }

        public static d[] values() {
            return (d[]) e.clone();
        }

        static void safedk_ki$d_clinit_7e84d3191d10e30b2ff45925b374bd38() {
            a = new d("MEMORY", 0, -16711936);
            b = new d("DISK", 1, -16776961);
            c = new d("NETWORK", 2, SupportMenu.CATEGORY_MASK);
            e = new d[]{a, b, c};
        }

        private d(String str, int i, int debugColor) {
            super(str, i);
            this.d = debugColor;
        }
    }
}
