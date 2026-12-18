package com.tapjoy.internal;

import com.safedk.android.internal.partials.TapJoyThreadBridge;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class fj extends fi {
    private final ThreadPoolExecutor b;

    public fj(File file, ga gaVar) {
        super(file, gaVar);
        this.b = new ThreadPoolExecutor(0, 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
    }

    @Override // com.tapjoy.internal.fi
    protected final void finalize() {
        try {
            this.b.shutdown();
            this.b.awaitTermination(1L, TimeUnit.SECONDS);
        } finally {
            super.finalize();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class a implements Runnable {
        private int b;
        private long c;
        private String d;
        private String e;
        private Map f;

        a(int i, long j, String str, String str2, Map map) {
            this.b = i;
            this.c = j;
            this.d = str;
            this.e = str2;
            this.f = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                switch (this.b) {
                    case 1:
                        fj.super.a(this.c);
                        break;
                    case 2:
                        fj.super.a();
                        break;
                    case 3:
                        fj.super.a(this.c, this.d, this.e, this.f);
                        break;
                }
            } catch (Throwable th) {
                fj.super.a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.fi, com.tapjoy.internal.fh
    public final void a(long j) {
        try {
            TapJoyThreadBridge.executorExecute(this.b, new a(1, j, null, null, null));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.fi, com.tapjoy.internal.fh
    public final void a() {
        try {
            TapJoyThreadBridge.executorExecute(this.b, new a(2, 0L, null, null, null));
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tapjoy.internal.fi, com.tapjoy.internal.fh
    public final void a(long j, String str, String str2, Map map) {
        try {
            TapJoyThreadBridge.executorExecute(this.b, new a(3, j, str, str2, map != null ? new HashMap(map) : null));
        } catch (Throwable th) {
        }
    }
}
