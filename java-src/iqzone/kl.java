package iqzone;

import android.graphics.Bitmap;
import android.net.Uri;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes4.dex */
public final class kl {
    private static final long s = 0;
    int a;
    long b;
    int c;
    public final Uri d;
    public final int e;
    public final String f;
    public final List<kr> g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final float m;
    public final float n;
    public final float o;
    public final boolean p;
    public final Bitmap.Config q;
    public final ki.e r;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/kl;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/kl;-><clinit>()V");
            safedk_kl_clinit_4c0e1e13384d7e4a36caf86971339301();
            startTimeStats.stopMeasure("Liqzone/kl;-><clinit>()V");
        }
    }

    static void safedk_kl_clinit_4c0e1e13384d7e4a36caf86971339301() {
        s = TimeUnit.SECONDS.toNanos(5L);
    }

    private kl(Uri uri, int resourceId, String stableKey, List<kr> transformations, int targetWidth, int targetHeight, boolean centerCrop, boolean centerInside, boolean onlyScaleDown, float rotationDegrees, float rotationPivotX, float rotationPivotY, boolean hasRotationPivot, Bitmap.Config config, ki.e priority) {
        this.d = uri;
        this.e = resourceId;
        this.f = stableKey;
        if (transformations == null) {
            this.g = null;
        } else {
            this.g = Collections.unmodifiableList(transformations);
        }
        this.h = targetWidth;
        this.i = targetHeight;
        this.j = centerCrop;
        this.k = centerInside;
        this.l = onlyScaleDown;
        this.m = rotationDegrees;
        this.n = rotationPivotX;
        this.o = rotationPivotY;
        this.p = hasRotationPivot;
        this.q = config;
        this.r = priority;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{");
        if (this.e > 0) {
            sb.append(this.e);
        } else {
            sb.append(this.d);
        }
        if (this.g != null && !this.g.isEmpty()) {
            for (kr transformation : this.g) {
                sb.append(' ').append(transformation.a());
            }
        }
        if (this.f != null) {
            sb.append(" stableKey(").append(this.f).append(')');
        }
        if (this.h > 0) {
            sb.append(" resize(").append(this.h).append(',').append(this.i).append(')');
        }
        if (this.j) {
            sb.append(" centerCrop");
        }
        if (this.k) {
            sb.append(" centerInside");
        }
        if (this.m != 0.0f) {
            sb.append(" rotation(").append(this.m);
            if (this.p) {
                sb.append(" @ ").append(this.n).append(',').append(this.o);
            }
            sb.append(')');
        }
        if (this.q != null) {
            sb.append(' ').append(this.q);
        }
        sb.append('}');
        return sb.toString();
    }

    String a() {
        long delta = System.nanoTime() - this.b;
        return delta > s ? b() + '+' + TimeUnit.NANOSECONDS.toSeconds(delta) + 's' : b() + '+' + TimeUnit.NANOSECONDS.toMillis(delta) + "ms";
    }

    String b() {
        return "[R" + this.a + ']';
    }

    String c() {
        return this.d != null ? String.valueOf(this.d.getPath()) : Integer.toHexString(this.e);
    }

    public boolean d() {
        return (this.h == 0 && this.i == 0) ? false : true;
    }

    boolean e() {
        return f() || g();
    }

    boolean f() {
        return d() || this.m != 0.0f;
    }

    boolean g() {
        return this.g != null;
    }

    /* JADX INFO: compiled from: Request.java */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class a {
        private Uri a;
        private int b;
        private String c;
        private int d;
        private int e;
        private boolean f;
        private boolean g;
        private boolean h;
        private float i;
        private float j;
        private float k;
        private boolean l;
        private List<kr> m;
        private Bitmap.Config n;
        private ki.e o;

        a(Uri uri, int resourceId, Bitmap.Config bitmapConfig) {
            this.a = uri;
            this.b = resourceId;
            this.n = bitmapConfig;
        }

        boolean a() {
            return (this.a == null && this.b == 0) ? false : true;
        }

        boolean b() {
            return (this.d == 0 && this.e == 0) ? false : true;
        }

        boolean c() {
            return this.o != null;
        }

        public a a(int targetWidth, int targetHeight) {
            if (targetWidth < 0) {
                throw new IllegalArgumentException("Width must be positive number or 0.");
            }
            if (targetHeight < 0) {
                throw new IllegalArgumentException("Height must be positive number or 0.");
            }
            if (targetHeight == 0 && targetWidth == 0) {
                throw new IllegalArgumentException("At least one dimension has to be positive number.");
            }
            this.d = targetWidth;
            this.e = targetHeight;
            return this;
        }

        public a a(ki.e priority) {
            if (priority == null) {
                throw new IllegalArgumentException("Priority invalid.");
            }
            if (this.o != null) {
                throw new IllegalStateException("Priority already set.");
            }
            this.o = priority;
            return this;
        }

        public kl d() {
            if (this.g && this.f) {
                throw new IllegalStateException("Center crop and center inside can not be used together.");
            }
            if (this.f && this.d == 0 && this.e == 0) {
                throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
            }
            if (this.g && this.d == 0 && this.e == 0) {
                throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
            }
            if (this.o == null) {
                this.o = ki.e.b;
            }
            return new kl(this.a, this.b, this.c, this.m, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.n, this.o);
        }
    }
}
