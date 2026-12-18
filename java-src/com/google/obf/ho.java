package com.google.obf;

import android.os.Handler;
import android.os.Message;
import com.google.ads.interactivemedia.v3.api.player.VideoProgressUpdate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ho implements Handler.Callback {
    private final a a;
    protected final long b;
    protected boolean c;
    private List<b> d;

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    public interface b {
        void a(VideoProgressUpdate videoProgressUpdate);
    }

    ho(long j) {
        this(null, j);
    }

    public abstract VideoProgressUpdate a();

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    protected static class a {
        private final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        protected void a(int i) {
            this.a.removeMessages(i);
        }

        protected boolean b(int i) {
            return this.a.sendEmptyMessage(i);
        }

        protected boolean a(int i, long j) {
            return this.a.sendEmptyMessageDelayed(i, j);
        }

        protected boolean c(int i) {
            return this.a.sendMessageAtFrontOfQueue(Message.obtain(this.a, i));
        }
    }

    ho(a aVar, long j) {
        this.c = false;
        this.d = new ArrayList(1);
        this.b = j;
        if (aVar != null) {
            this.a = aVar;
        } else {
            this.a = new a(new Handler(this));
        }
    }

    public void a(b bVar) {
        this.d.add(bVar);
    }

    public void b(b bVar) {
        this.d.remove(bVar);
    }

    public void b() {
        if (!this.c) {
            this.c = true;
            this.a.b(1);
        }
    }

    public void c() {
        if (this.c) {
            this.c = false;
            this.a.c(2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 1:
                VideoProgressUpdate videoProgressUpdateA = a();
                Iterator<b> it = this.d.iterator();
                while (it.hasNext()) {
                    it.next().a(videoProgressUpdateA);
                }
                this.a.a(1, this.b);
                return true;
            case 2:
                this.a.a(1);
                return true;
            default:
                return true;
        }
    }
}
