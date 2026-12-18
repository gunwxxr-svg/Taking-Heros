package iqzone;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RequestCreator.java */
/* JADX INFO: loaded from: classes4.dex */
public class km {
    private static final AtomicInteger a = null;
    private final ki b;
    private final kl.a c;
    private boolean d;
    private boolean e;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private Drawable k;
    private Drawable l;
    private Object m;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/km;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/km;-><clinit>()V");
            safedk_km_clinit_a256a6d968303669f8124867ffbc3d2c();
            startTimeStats.stopMeasure("Liqzone/km;-><clinit>()V");
        }
    }

    static void safedk_km_clinit_a256a6d968303669f8124867ffbc3d2c() {
        a = new AtomicInteger();
    }

    km(ki picasso, Uri uri, int resourceId) {
        this.f = true;
        if (picasso.m) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.b = picasso;
        this.c = new kl.a(uri, resourceId, picasso.j);
    }

    km() {
        this.f = true;
        this.b = null;
        this.c = new kl.a(null, 0, null);
    }

    km a() {
        this.e = false;
        return this;
    }

    public km a(int targetWidth, int targetHeight) {
        this.c.a(targetWidth, targetHeight);
        return this;
    }

    public void a(js callback) {
        long started = System.nanoTime();
        if (this.e) {
            throw new IllegalStateException("Fit cannot be used with fetch.");
        }
        if (this.c.a()) {
            if (!this.c.c()) {
                this.c.a(ki.e.a);
            }
            kl request = a(started);
            String key = kt.a(request, new StringBuilder());
            Bitmap bitmap = this.b.b(key);
            if (bitmap != null) {
                if (this.b.l) {
                    kt.a("Main", "completed", request.b(), "from " + ki.d.a);
                }
                if (callback != null) {
                    callback.a();
                    return;
                }
                return;
            }
            jo action = new jy(this.b, request, this.i, this.j, this.m, key, callback);
            this.b.b(action);
        }
    }

    public void a(ImageView target, js callback) {
        Bitmap bitmap;
        long started = System.nanoTime();
        kt.a();
        if (target == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (!this.c.a()) {
            this.b.a(target);
            if (this.f) {
                kj.a(target, b());
                return;
            }
            return;
        }
        if (this.e) {
            if (this.c.b()) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = target.getWidth();
            int height = target.getHeight();
            if (width == 0 || height == 0) {
                if (this.f) {
                    kj.a(target, b());
                }
                this.b.a(target, new jv(this, target, callback));
                return;
            }
            this.c.a(width, height);
        }
        kl request = a(started);
        String requestKey = kt.a(request);
        if (ke.a(this.i) && (bitmap = this.b.b(requestKey)) != null) {
            this.b.a(target);
            kj.a(target, this.b.c, bitmap, ki.d.a, this.d, this.b.k);
            if (this.b.l) {
                kt.a("Main", "completed", request.b(), "from " + ki.d.a);
            }
            if (callback != null) {
                callback.a();
                return;
            }
            return;
        }
        if (this.f) {
            kj.a(target, b());
        }
        jo action = new ka(this.b, target, request, this.i, this.j, this.h, this.l, requestKey, this.m, callback, this.d);
        this.b.a(action);
    }

    private Drawable b() {
        return this.g != 0 ? this.b.c.getResources().getDrawable(this.g) : this.k;
    }

    private kl a(long started) {
        int id = a.getAndIncrement();
        kl request = this.c.d();
        request.a = id;
        request.b = started;
        boolean loggingEnabled = this.b.l;
        if (loggingEnabled) {
            kt.a("Main", "created", request.b(), request.toString());
        }
        kl transformed = this.b.a(request);
        if (transformed != request) {
            transformed.a = id;
            transformed.b = started;
            if (loggingEnabled) {
                kt.a("Main", "changed", transformed.a(), "into " + transformed);
            }
        }
        return transformed;
    }
}
