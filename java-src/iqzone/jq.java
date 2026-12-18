package iqzone;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: BitmapHunter.java */
/* JADX INFO: loaded from: classes4.dex */
class jq implements Runnable {
    private static final Object t = null;
    private static final ThreadLocal<StringBuilder> u = null;
    private static final AtomicInteger v = null;
    private static final kn w = null;
    final int a = v.incrementAndGet();
    final ki b;
    final jw c;
    final jr d;
    final kp e;
    final String f;
    final kl g;
    final int h;
    int i;
    final kn j;
    jo k;
    List<jo> l;
    Bitmap m;
    Future<?> n;
    ki.d o;
    Exception p;
    int q;
    int r;
    ki.e s;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/jq;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jq;-><clinit>()V");
            safedk_jq_clinit_274fdd79aab8a1ab4e77ddd1808474c5();
            startTimeStats.stopMeasure("Liqzone/jq;-><clinit>()V");
        }
    }

    static void safedk_jq_clinit_274fdd79aab8a1ab4e77ddd1808474c5() {
        t = new Object();
        u = new ThreadLocal<StringBuilder>() { // from class: iqzone.jq.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // java.lang.ThreadLocal
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public StringBuilder initialValue() {
                return new StringBuilder("Picasso-");
            }
        };
        v = new AtomicInteger();
        w = new kn() { // from class: iqzone.jq.2
            @Override // iqzone.kn
            public boolean a(kl data) {
                return true;
            }

            @Override // iqzone.kn
            public kn.a a(kl request, int networkPolicy) throws IOException {
                throw new IllegalStateException("Unrecognized type of request: " + request);
            }
        };
    }

    jq(ki picasso, jw dispatcher, jr cache, kp stats, jo action, kn requestHandler) {
        this.b = picasso;
        this.c = dispatcher;
        this.d = cache;
        this.e = stats;
        this.k = action;
        this.f = action.e();
        this.g = action.c();
        this.s = action.k();
        this.h = action.h();
        this.i = action.i();
        this.j = requestHandler;
        this.r = requestHandler.a();
    }

    static Bitmap a(InputStream stream, kl request) throws IOException {
        kc markStream = new kc(stream);
        long mark = markStream.a(65536);
        BitmapFactory.Options options = kn.c(request);
        boolean calculateSize = kn.a(options);
        boolean isWebPFile = kt.c(markStream);
        markStream.a(mark);
        if (isWebPFile) {
            byte[] bytes = kt.b(markStream);
            if (calculateSize) {
                BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
                kn.a(request.h, request.i, options, request);
            }
            return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        }
        if (calculateSize) {
            BitmapFactory.decodeStream(markStream, null, options);
            kn.a(request.h, request.i, options, request);
            markStream.a(mark);
        }
        Bitmap bitmap = BitmapFactory.decodeStream(markStream, null, options);
        if (bitmap == null) {
            throw new IOException("Failed to decode stream.");
        }
        return bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            a(this.g);
            if (this.b.l) {
                kt.a("Hunter", "executing", kt.a(this));
            }
            this.m = a();
            if (this.m == null) {
                this.c.c(this);
            } else {
                this.c.a(this);
            }
        } catch (IOException e) {
            this.p = e;
            this.c.b(this);
        } catch (Exception e2) {
            this.p = e2;
            this.c.c(this);
        } catch (jx.b e3) {
            if (!e3.a || e3.b != 504) {
                this.p = e3;
            }
            this.c.c(this);
        } catch (kg.a e4) {
            this.p = e4;
            this.c.b(this);
        } catch (OutOfMemoryError e5) {
            StringWriter writer = new StringWriter();
            this.e.e().a(IQzoneFilesBridge.printWriterCtor(writer));
            this.p = new RuntimeException(writer.toString(), e5);
            this.c.c(this);
        } finally {
            Thread.currentThread().setName("Picasso-Idle");
        }
    }

    Bitmap a() throws IOException {
        Bitmap bitmap = null;
        if (ke.a(this.h) && (bitmap = this.d.a(this.f)) != null) {
            this.e.a();
            this.o = ki.d.a;
            if (this.b.l) {
                kt.a("Hunter", "decoded", this.g.a(), "from cache");
            }
            return bitmap;
        }
        this.g.c = this.r == 0 ? kf.c.d : this.i;
        kn.a result = this.j.a(this.g, this.i);
        if (result != null) {
            this.o = result.c();
            this.q = result.d();
            bitmap = result.a();
            if (bitmap == null) {
                InputStream is = result.b();
                try {
                    bitmap = a(is, this.g);
                    kt.a(is);
                } catch (Throwable th) {
                    kt.a(is);
                    throw th;
                }
            }
        }
        if (bitmap != null) {
            if (this.b.l) {
                kt.a("Hunter", "decoded", this.g.a());
            }
            this.e.a(bitmap);
            if (this.g.e() || this.q != 0) {
                synchronized (t) {
                    if (this.g.f() || this.q != 0) {
                        bitmap = a(this.g, bitmap, this.q);
                        if (this.b.l) {
                            kt.a("Hunter", "transformed", this.g.a());
                        }
                    }
                    if (this.g.g()) {
                        bitmap = a(this.g.g, bitmap);
                        if (this.b.l) {
                            kt.a("Hunter", "transformed", this.g.a(), "from custom transformations");
                        }
                    }
                }
                if (bitmap != null) {
                    this.e.b(bitmap);
                }
            }
        }
        return bitmap;
    }

    void a(jo action) {
        boolean loggingEnabled = this.b.l;
        kl request = action.b;
        if (this.k == null) {
            this.k = action;
            if (loggingEnabled) {
                if (this.l == null || this.l.isEmpty()) {
                    kt.a("Hunter", "joined", request.a(), "to empty hunter");
                    return;
                } else {
                    kt.a("Hunter", "joined", request.a(), kt.a(this, "to "));
                    return;
                }
            }
            return;
        }
        if (this.l == null) {
            this.l = new ArrayList(3);
        }
        this.l.add(action);
        if (loggingEnabled) {
            kt.a("Hunter", "joined", request.a(), kt.a(this, "to "));
        }
        ki.e actionPriority = action.k();
        if (actionPriority.ordinal() > this.s.ordinal()) {
            this.s = actionPriority;
        }
    }

    void b(jo action) {
        boolean detached = false;
        if (this.k == action) {
            this.k = null;
            detached = true;
        } else if (this.l != null) {
            detached = this.l.remove(action);
        }
        if (detached && action.k() == this.s) {
            this.s = o();
        }
        if (this.b.l) {
            kt.a("Hunter", "removed", action.b.a(), kt.a(this, "from "));
        }
    }

    private ki.e o() {
        ki.e newPriority = ki.e.a;
        boolean hasMultiple = (this.l == null || this.l.isEmpty()) ? false : true;
        boolean hasAny = this.k != null || hasMultiple;
        if (!hasAny) {
            return newPriority;
        }
        if (this.k != null) {
            newPriority = this.k.k();
        }
        if (hasMultiple) {
            int n = this.l.size();
            for (int i = 0; i < n; i++) {
                ki.e actionPriority = this.l.get(i).k();
                if (actionPriority.ordinal() > newPriority.ordinal()) {
                    newPriority = actionPriority;
                }
            }
        }
        return newPriority;
    }

    boolean b() {
        if (this.k == null) {
            return (this.l == null || this.l.isEmpty()) && this.n != null && this.n.cancel(false);
        }
        return false;
    }

    boolean c() {
        return this.n != null && this.n.isCancelled();
    }

    boolean a(boolean airplaneMode, NetworkInfo info) {
        boolean hasRetries = this.r > 0;
        if (!hasRetries) {
            return false;
        }
        this.r--;
        return this.j.a(airplaneMode, info);
    }

    boolean d() {
        return this.j.b();
    }

    Bitmap e() {
        return this.m;
    }

    String f() {
        return this.f;
    }

    int g() {
        return this.h;
    }

    kl h() {
        return this.g;
    }

    jo i() {
        return this.k;
    }

    ki j() {
        return this.b;
    }

    List<jo> k() {
        return this.l;
    }

    Exception l() {
        return this.p;
    }

    ki.d m() {
        return this.o;
    }

    ki.e n() {
        return this.s;
    }

    static void a(kl data) {
        String name = data.c();
        StringBuilder builder = u.get();
        builder.ensureCapacity("Picasso-".length() + name.length());
        builder.replace("Picasso-".length(), builder.length(), name);
        Thread.currentThread().setName(builder.toString());
    }

    static jq a(ki picasso, jw dispatcher, jr cache, kp stats, jo action) {
        kl request = action.c();
        List<kn> requestHandlers = picasso.a();
        int count = requestHandlers.size();
        for (int i = 0; i < count; i++) {
            kn requestHandler = requestHandlers.get(i);
            if (requestHandler.a(request)) {
                return new jq(picasso, dispatcher, cache, stats, action, requestHandler);
            }
        }
        return new jq(picasso, dispatcher, cache, stats, action, w);
    }

    static Bitmap a(List<kr> transformations, Bitmap result) {
        int count = transformations.size();
        for (int i = 0; i < count; i++) {
            final kr transformation = transformations.get(i);
            try {
                Bitmap newResult = transformation.a(result);
                if (newResult == null) {
                    final StringBuilder builder = new StringBuilder().append("Transformation ").append(transformation.a()).append(" returned null after ").append(i).append(" previous transformation(s).\n\nTransformation list:\n");
                    for (kr t2 : transformations) {
                        builder.append(t2.a()).append('\n');
                    }
                    ki.a.post(new Runnable() { // from class: iqzone.jq.4
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new NullPointerException(builder.toString());
                        }
                    });
                    return null;
                }
                if (newResult == result && result.isRecycled()) {
                    ki.a.post(new Runnable() { // from class: iqzone.jq.5
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.a() + " returned input Bitmap but recycled it.");
                        }
                    });
                    return null;
                }
                if (newResult != result && !result.isRecycled()) {
                    ki.a.post(new Runnable() { // from class: iqzone.jq.6
                        @Override // java.lang.Runnable
                        public void run() {
                            throw new IllegalStateException("Transformation " + transformation.a() + " mutated input Bitmap but failed to recycle the original.");
                        }
                    });
                    return null;
                }
                result = newResult;
            } catch (RuntimeException e) {
                ki.a.post(new Runnable() { // from class: iqzone.jq.3
                    @Override // java.lang.Runnable
                    public void run() {
                        throw new RuntimeException("Transformation " + transformation.a() + " crashed with exception.", e);
                    }
                });
                return null;
            }
        }
        return result;
    }

    static Bitmap a(kl data, Bitmap result, int exifRotation) {
        float scaleX;
        float scaleY;
        int inWidth = result.getWidth();
        int inHeight = result.getHeight();
        boolean onlyScaleDown = data.l;
        int drawX = 0;
        int drawY = 0;
        int drawWidth = inWidth;
        int drawHeight = inHeight;
        Matrix matrix = new Matrix();
        if (data.f()) {
            int targetWidth = data.h;
            int targetHeight = data.i;
            float targetRotation = data.m;
            if (targetRotation != 0.0f) {
                if (data.p) {
                    matrix.setRotate(targetRotation, data.n, data.o);
                } else {
                    matrix.setRotate(targetRotation);
                }
            }
            if (data.j) {
                float widthRatio = targetWidth / inWidth;
                float heightRatio = targetHeight / inHeight;
                if (widthRatio > heightRatio) {
                    int newSize = (int) Math.ceil(inHeight * (heightRatio / widthRatio));
                    drawY = (inHeight - newSize) / 2;
                    drawHeight = newSize;
                    scaleX = widthRatio;
                    scaleY = targetHeight / drawHeight;
                } else {
                    int newSize2 = (int) Math.ceil(inWidth * (widthRatio / heightRatio));
                    drawX = (inWidth - newSize2) / 2;
                    drawWidth = newSize2;
                    scaleX = targetWidth / drawWidth;
                    scaleY = heightRatio;
                }
                if (a(onlyScaleDown, inWidth, inHeight, targetWidth, targetHeight)) {
                    matrix.preScale(scaleX, scaleY);
                }
            } else if (data.k) {
                float widthRatio2 = targetWidth / inWidth;
                float heightRatio2 = targetHeight / inHeight;
                float scale = widthRatio2 < heightRatio2 ? widthRatio2 : heightRatio2;
                if (a(onlyScaleDown, inWidth, inHeight, targetWidth, targetHeight)) {
                    matrix.preScale(scale, scale);
                }
            } else if ((targetWidth != 0 || targetHeight != 0) && (targetWidth != inWidth || targetHeight != inHeight)) {
                float sx = targetWidth != 0 ? targetWidth / inWidth : targetHeight / inHeight;
                float sy = targetHeight != 0 ? targetHeight / inHeight : targetWidth / inWidth;
                if (a(onlyScaleDown, inWidth, inHeight, targetWidth, targetHeight)) {
                    matrix.preScale(sx, sy);
                }
            }
        }
        if (exifRotation != 0) {
            matrix.preRotate(exifRotation);
        }
        Bitmap newResult = Bitmap.createBitmap(result, drawX, drawY, drawWidth, drawHeight, matrix, true);
        if (newResult != result) {
            result.recycle();
            return newResult;
        }
        return result;
    }

    private static boolean a(boolean onlyScaleDown, int inWidth, int inHeight, int targetWidth, int targetHeight) {
        return !onlyScaleDown || inWidth > targetWidth || inHeight > targetHeight;
    }
}
