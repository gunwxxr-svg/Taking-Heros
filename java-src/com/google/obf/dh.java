package com.google.obf;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class dh {
    private final ExecutorService a;
    private b b;
    private boolean c;

    /* JADX INFO: compiled from: IMASDK */
    public interface a {
        void a(c cVar);

        void a(c cVar, IOException iOException);

        void b(c cVar);
    }

    /* JADX INFO: compiled from: IMASDK */
    public interface c {
        void a();

        boolean b();

        void c() throws InterruptedException, IOException;
    }

    /* JADX INFO: compiled from: IMASDK */
    public static final class d extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        public d(Exception exc) {
            String simpleName = exc.getClass().getSimpleName();
            String message = exc.getMessage();
            super(new StringBuilder(String.valueOf(simpleName).length() + 13 + String.valueOf(message).length()).append("Unexpected ").append(simpleName).append(": ").append(message).toString(), exc);
        }
    }

    public dh(String str) {
        this.a = ea.a(str);
    }

    public void a(c cVar, a aVar) {
        Looper looperMyLooper = Looper.myLooper();
        dl.b(looperMyLooper != null);
        a(looperMyLooper, cVar, aVar);
    }

    /* JADX INFO: compiled from: IMASDK */
    @SuppressLint({"HandlerLeak"})
    private final class b extends Handler implements Runnable {
        private final c b;
        private final a c;
        private volatile Thread d;

        public b(Looper looper, c cVar, a aVar) {
            super(looper);
            this.b = cVar;
            this.c = aVar;
        }

        public void a() {
            this.b.a();
            if (this.d != null) {
                this.d.interrupt();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.d = Thread.currentThread();
                if (!this.b.b()) {
                    dz.a(String.valueOf(this.b.getClass().getSimpleName()).concat(".load()"));
                    this.b.c();
                    dz.a();
                }
                sendEmptyMessage(0);
            } catch (IOException e) {
                obtainMessage(1, e).sendToTarget();
            } catch (Error e2) {
                Log.e("LoadTask", "Unexpected error loading stream", e2);
                obtainMessage(2, e2).sendToTarget();
                throw e2;
            } catch (InterruptedException e3) {
                dl.b(this.b.b());
                sendEmptyMessage(0);
            } catch (Exception e4) {
                Log.e("LoadTask", "Unexpected exception loading stream", e4);
                obtainMessage(1, new d(e4)).sendToTarget();
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 2) {
                throw ((Error) message.obj);
            }
            b();
            if (this.b.b()) {
                this.c.b(this.b);
                return;
            }
            switch (message.what) {
                case 0:
                    this.c.a(this.b);
                    return;
                case 1:
                    this.c.a(this.b, (IOException) message.obj);
                    return;
                default:
                    return;
            }
        }

        private void b() {
            dh.this.c = false;
            dh.this.b = null;
        }
    }

    public void a(Looper looper, c cVar, a aVar) {
        dl.b(!this.c);
        this.c = true;
        this.b = new b(looper, cVar, aVar);
        this.a.submit(this.b);
    }

    public boolean a() {
        return this.c;
    }

    public void b() {
        dl.b(this.c);
        this.b.a();
    }

    public void a(Runnable runnable) {
        if (this.c) {
            b();
        }
        if (runnable != null) {
            this.a.submit(runnable);
        }
        this.a.shutdown();
    }
}
