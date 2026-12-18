package com.tapjoy.internal;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJConnectListener;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.LinkedList;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fe {
    b c;
    a e;
    private a h;
    private final ReentrantLock a = new ReentrantLock();
    private final Condition f = this.a.newCondition();
    volatile int b = c.a;
    private final LinkedList g = new LinkedList();
    long d = 1000;

    public abstract boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener);

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    static final class c {
        public static final int a = 0;
        public static final int b = 0;
        public static final int c = 0;
        public static final int d = 0;
        public static final int e = 0;
        private static final /* synthetic */ int[] f = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fe$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fe$c;-><clinit>()V");
                safedk_fe$c_clinit_a43c2ba86cf4abca63ce1cac403c04e3();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/fe$c;-><clinit>()V");
            }
        }

        public static int[] a() {
            return (int[]) f.clone();
        }

        static void safedk_fe$c_clinit_a43c2ba86cf4abca63ce1cac403c04e3() {
            a = 1;
            b = 2;
            c = 3;
            d = 4;
            e = 5;
            f = new int[]{a, b, c, d, e};
        }
    }

    public final boolean b(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        this.a.lock();
        if (tJConnectListener != null) {
            try {
                this.g.addLast(eq.a(tJConnectListener, TJConnectListener.class));
            } finally {
                this.a.unlock();
            }
        }
        a aVar = new a(context, str, hashtable);
        switch (AnonymousClass3.a[this.b - 1]) {
            case 1:
                a(true);
                return true;
            case 2:
                this.e = aVar;
                ev.b.addObserver(new Observer() { // from class: com.tapjoy.internal.fe.1
                    @Override // java.util.Observer
                    public final void update(Observable observable, Object data) {
                        ev.b.deleteObserver(this);
                        if (!Boolean.valueOf(Boolean.TRUE.equals(data)).booleanValue() && fe.this.e != null && fe.this.e.a != null) {
                            fe.this.c = new b(fe.this, (byte) 0);
                            fe.this.c.e();
                        }
                    }
                });
                if (!a(aVar.a, aVar.b, aVar.c, new TJConnectListener() { // from class: com.tapjoy.internal.fe.2
                    @Override // com.tapjoy.TJConnectListener
                    public final void onConnectSuccess() {
                        fe feVar = fe.this;
                        int i = c.e;
                        int i2 = c.b;
                        feVar.a(i);
                        fe.this.a(true);
                    }

                    @Override // com.tapjoy.TJConnectListener
                    public final void onConnectFailure() {
                        fe.this.a(false);
                    }
                })) {
                    this.g.clear();
                    return false;
                }
                int i = c.b;
                int i2 = c.a;
                a(i);
                return true;
            case 3:
            case 4:
                this.h = aVar;
                return true;
            case 5:
                this.h = aVar;
                b();
                return true;
            default:
                a(c.a);
                return false;
        }
    }

    /* JADX INFO: renamed from: com.tapjoy.internal.fe$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fe$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fe$3;-><clinit>()V");
                safedk_fe$3_clinit_5dd1abd31a01b30975c11269456fcf4f();
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/fe$3;-><clinit>()V");
            }
        }

        static void safedk_fe$3_clinit_5dd1abd31a01b30975c11269456fcf4f() {
            a = new int[c.a().length];
            try {
                a[c.e - 1] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[c.a - 1] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[c.b - 1] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[c.c - 1] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[c.d - 1] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    final void a(int i) {
        this.a.lock();
        try {
            int i2 = this.b;
            this.b = i;
        } finally {
            this.a.unlock();
        }
    }

    final a a() {
        this.a.lock();
        try {
            if (this.h != null) {
                this.e = this.h;
                this.h = null;
            }
            return this.e;
        } finally {
            this.a.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(boolean z) {
        this.a.lock();
        try {
            if (this.g.size() != 0) {
                ArrayList<TJConnectListener> arrayList = new ArrayList(this.g);
                this.g.clear();
                this.a.unlock();
                for (TJConnectListener tJConnectListener : arrayList) {
                    if (z) {
                        tJConnectListener.onConnectSuccess();
                    } else {
                        tJConnectListener.onConnectFailure();
                    }
                }
                return;
            }
            this.a.unlock();
        } catch (Throwable th) {
            this.a.unlock();
            throw th;
        }
    }

    final void b() {
        this.a.lock();
        try {
            this.d = 1000L;
            this.f.signal();
        } finally {
            this.a.unlock();
        }
    }

    final boolean a(long j) {
        this.a.lock();
        try {
            int i = c.d;
            int i2 = c.c;
            a(i);
            if (this.f.await(j, TimeUnit.MILLISECONDS)) {
                this.d = 1000L;
            }
        } catch (InterruptedException e) {
        } finally {
            int i3 = c.c;
            int i4 = c.d;
            a(i3);
            this.a.unlock();
        }
        return false;
    }

    /* JADX INFO: loaded from: classes.dex */
    class a {
        public final Context a;
        public final String b;
        public final Hashtable c;

        public a(Context context, String str, Hashtable hashtable) {
            Context applicationContext = null;
            if (context != null) {
                applicationContext = context instanceof Application ? context : context.getApplicationContext();
            }
            this.a = applicationContext != null ? applicationContext : context;
            this.b = str;
            this.c = hashtable;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    class b extends dd {
        private boolean b;
        private boolean c;
        private Context d;
        private BroadcastReceiver e;

        private b() {
            this.e = new AnonymousClass2(this);
        }

        /* synthetic */ b(fe feVar, byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.tapjoy.internal.dd
        public final void d() {
            this.b = true;
            fe.this.b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.tapjoy.internal.dd
        public final void a() {
            fe feVar = fe.this;
            int i = c.c;
            int i2 = c.b;
            feVar.a(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.tapjoy.internal.dd
        public final void c() {
            if (fe.this.c == this) {
                fe.this.c = null;
            }
            if (fe.this.b == c.c) {
                fe feVar = fe.this;
                int i = c.a;
                int i2 = c.c;
                feVar.a(i);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.tapjoy.internal.dd
        public final void b() {
            this.d = fe.this.a().a;
            this.d.registerReceiver(this.e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            while (!this.b) {
                try {
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    ev.b.addObserver(new Observer() { // from class: com.tapjoy.internal.fe.b.1
                        @Override // java.util.Observer
                        public final void update(Observable observable, Object data) {
                            ev.b.deleteObserver(this);
                            b.this.c = Boolean.TRUE.equals(data);
                            countDownLatch.countDown();
                        }
                    });
                    a aVarA = fe.this.a();
                    if (!fe.this.a(aVarA.a, aVarA.b, aVarA.c, null)) {
                        fe.this.a(false);
                        h();
                        return;
                    }
                    try {
                        countDownLatch.await();
                    } catch (InterruptedException e) {
                    }
                    if (!this.c) {
                        fe.this.a(false);
                        long jMax = Math.max(fe.this.d, 1000L);
                        fe.this.d = Math.min(jMax << 2, 3600000L);
                        fe.this.a(jMax);
                    } else {
                        fe feVar = fe.this;
                        int i = c.e;
                        int i2 = c.c;
                        feVar.a(i);
                        fe.this.a(true);
                        h();
                        return;
                    }
                } catch (Throwable th) {
                    h();
                    throw th;
                }
            }
            h();
        }

        /* JADX INFO: renamed from: com.tapjoy.internal.fe$b$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        final class AnonymousClass2 extends BroadcastReceiver {
            final /* synthetic */ b a;

            /* JADX WARN: Illegal instructions before constructor call */
            AnonymousClass2(b bVar) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fe$b$2;-><init>(Lcom/tapjoy/internal/fe$b;)V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                this(bVar, startTimeStats);
                startTimeStats.stopMeasure("Lcom/tapjoy/internal/fe$b$2;-><init>(Lcom/tapjoy/internal/fe$b;)V");
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fe$b$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/fe$b$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                    safedk_fe$b$2_onReceive_9d2eb606df459a2743f2bc5cad59930c(context, intent);
                    startTimeStats.stopMeasure("Lcom/tapjoy/internal/fe$b$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                }
            }

            private AnonymousClass2(b p1, StartTimeStats p2) {
                Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/fe$b$2;-><init>(Lcom/tapjoy/internal/fe$b;)V");
                if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/fe$b$2;-><init>(Lcom/tapjoy/internal/fe$b;)V")) {
                    this.a = p1;
                } else {
                    this.a = p1;
                }
            }

            public void safedk_fe$b$2_onReceive_9d2eb606df459a2743f2bc5cad59930c(Context p0, Intent p1) {
                fe.this.b();
            }
        }

        private void h() {
            this.d.unregisterReceiver(this.e);
        }
    }
}
