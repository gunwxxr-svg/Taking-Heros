package com.facebook.ads.internal.x;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.support.annotation.VisibleForTesting;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.facebook.ads.internal.w.b.v;
import com.facebook.ads.internal.w.b.x;
import com.facebook.ads.internal.w.b.y;
import com.facebook.ads.internal.w.b.z;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Vector;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final String a = null;
    private final View b;
    private final int c;
    private final int d;
    private final WeakReference<AbstractC0070a> e;
    private final Handler f;
    private final boolean g;
    private Runnable h;
    private int i;
    private int j;
    private boolean k;
    private com.facebook.ads.internal.x.b l;
    private Map<String, Integer> m;
    private long n;
    private int o;

    /* JADX INFO: renamed from: com.facebook.ads.internal.x.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes5.dex */
    public static abstract class AbstractC0070a {
        public abstract void a();

        public void b() {
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class b extends y<a> {
        b(a aVar) {
            super(aVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVarA = a();
            if (aVarA == null) {
                return;
            }
            View view = aVarA.b;
            AbstractC0070a abstractC0070a = (AbstractC0070a) aVarA.e.get();
            if (view == null || abstractC0070a == null) {
                return;
            }
            com.facebook.ads.internal.x.b bVarA = a.a(view, aVarA.c);
            if (bVarA.a()) {
                a.d(aVarA);
            } else {
                aVarA.o = 0;
            }
            boolean z = aVarA.o > aVarA.d;
            boolean z2 = aVarA.l != null && aVarA.l.a();
            if (z || !bVarA.a()) {
                aVarA.l = bVarA;
            }
            String strValueOf = String.valueOf(bVarA.b());
            synchronized (aVarA) {
                aVarA.m.put(strValueOf, Integer.valueOf((aVarA.m.containsKey(strValueOf) ? ((Integer) aVarA.m.get(strValueOf)).intValue() : 0) + 1));
            }
            if (z && !z2) {
                aVarA.n = System.currentTimeMillis();
                abstractC0070a.a();
                if (!aVarA.g) {
                    return;
                }
            } else if (!z && z2) {
                abstractC0070a.b();
            }
            if (aVarA.k || aVarA.h == null) {
                return;
            }
            aVarA.f.postDelayed(aVarA.h, aVarA.j);
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/x/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/x/a;-><clinit>()V");
            safedk_a_clinit_b6a6409248b52f0bae3f54cfe5266461();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/x/a;-><clinit>()V");
        }
    }

    public a(View view, int i, int i2, boolean z, AbstractC0070a abstractC0070a) {
        this.f = new Handler();
        this.i = 0;
        this.j = 1000;
        this.k = true;
        this.l = new com.facebook.ads.internal.x.b(c.a);
        this.m = new HashMap();
        this.n = 0L;
        this.o = 0;
        this.b = view;
        if (this.b.getId() == -1) {
            x.a(this.b);
        }
        this.c = i;
        this.e = new WeakReference<>(abstractC0070a);
        this.g = z;
        this.d = i2 < 0 ? 0 : i2;
    }

    public a(View view, int i, AbstractC0070a abstractC0070a) {
        this(view, i, 0, false, abstractC0070a);
    }

    public a(View view, int i, boolean z, AbstractC0070a abstractC0070a) {
        this(view, i, 0, z, abstractC0070a);
    }

    @VisibleForTesting
    static float a(View view) {
        float alpha = view.getAlpha();
        while (view.getParent() instanceof ViewGroup) {
            View view2 = (View) view.getParent();
            float alpha2 = view2.getAlpha();
            if (alpha2 < 0.0f) {
                alpha2 = 0.0f;
            }
            if (alpha2 > 1.0f) {
                alpha2 = 1.0f;
            }
            alpha *= alpha2;
            view = view2;
        }
        return alpha;
    }

    private static int a(Vector<Rect> vector) {
        int size = vector.size();
        int[] iArr = new int[size * 2];
        int[] iArr2 = new int[size * 2];
        boolean[][] zArr = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, size * 2, size * 2);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Rect rectElementAt = vector.elementAt(i3);
            int i4 = i2 + 1;
            iArr[i2] = rectElementAt.left;
            int i5 = i + 1;
            iArr2[i] = rectElementAt.bottom;
            i2 = i4 + 1;
            iArr[i4] = rectElementAt.right;
            i = i5 + 1;
            iArr2[i5] = rectElementAt.top;
        }
        Arrays.sort(iArr);
        Arrays.sort(iArr2);
        for (int i6 = 0; i6 < size; i6++) {
            Rect rectElementAt2 = vector.elementAt(i6);
            int iA = a(iArr, rectElementAt2.left);
            int iA2 = a(iArr, rectElementAt2.right);
            int iA3 = a(iArr2, rectElementAt2.top);
            int iA4 = a(iArr2, rectElementAt2.bottom);
            for (int i7 = iA + 1; i7 <= iA2; i7++) {
                for (int i8 = iA3 + 1; i8 <= iA4; i8++) {
                    zArr[i7][i8] = true;
                }
            }
        }
        int i9 = 0;
        int i10 = 0;
        while (i9 < size * 2) {
            int i11 = i10;
            for (int i12 = 0; i12 < size * 2; i12++) {
                i11 += zArr[i9][i12] ? (iArr[i9] - iArr[i9 - 1]) * (iArr2[i12] - iArr2[i12 - 1]) : 0;
            }
            i9++;
            i10 = i11;
        }
        return i10;
    }

    private static int a(int[] iArr, int i) {
        int i2 = 0;
        int length = iArr.length;
        while (i2 < length) {
            int i3 = ((length - i2) / 2) + i2;
            if (iArr[i3] == i) {
                return i3;
            }
            if (iArr[i3] <= i) {
                i2 = i3 + 1;
                i3 = length;
            }
            length = i3;
        }
        return -1;
    }

    public static com.facebook.ads.internal.x.b a(View view, int i) {
        DisplayMetrics displayMetrics;
        if (view == null) {
            return new com.facebook.ads.internal.x.b(c.c);
        }
        if (view.getParent() != null && view.isShown()) {
            if (view.getWindowVisibility() != 0) {
                return new com.facebook.ads.internal.x.b(c.e);
            }
            if (view.getMeasuredWidth() <= 0 || view.getMeasuredHeight() <= 0) {
                String str = "mAdView has invisible dimensions (w=" + view.getMeasuredWidth() + ", h=" + view.getMeasuredHeight();
                return new com.facebook.ads.internal.x.b(c.g);
            }
            if (a(view) < 0.9f) {
                return new com.facebook.ads.internal.x.b(c.h);
            }
            int width = view.getWidth();
            int height = view.getHeight();
            int[] iArr = new int[2];
            try {
                view.getLocationOnScreen(iArr);
                Rect rect = new Rect();
                if (!view.getGlobalVisibleRect(rect)) {
                    return new com.facebook.ads.internal.x.b(c.f);
                }
                Context context = view.getContext();
                if (Build.VERSION.SDK_INT >= 17) {
                    Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
                    displayMetrics = new DisplayMetrics();
                    defaultDisplay.getRealMetrics(displayMetrics);
                } else {
                    displayMetrics = context.getResources().getDisplayMetrics();
                }
                Vector<Rect> vectorB = b(view);
                int iA = a(vectorB);
                vectorB.add(rect);
                float fA = ((a(vectorB) - iA) * 1.0f) / (view.getMeasuredHeight() * view.getMeasuredWidth());
                boolean zL = com.facebook.ads.internal.r.a.L(context);
                int width2 = view.getWidth() * view.getHeight();
                int iMax = (int) Math.max(i, Math.ceil(width2 > 0 ? 100.0f / width2 : 100.0f));
                float f = iMax / 100.0f;
                if (zL) {
                    if (fA < f) {
                        String.format(Locale.US, "mAdView visible area is too small [%.2f%% visible, current threshold %.2f%%]", Float.valueOf(fA), Float.valueOf(f));
                        return new com.facebook.ads.internal.x.b(c.n, fA);
                    }
                } else {
                    if (iArr[0] < 0 || displayMetrics.widthPixels - iArr[0] < width) {
                        return new com.facebook.ads.internal.x.b(c.j, fA);
                    }
                    int i2 = (int) (((100.0d - ((double) iMax)) * ((double) height)) / 100.0d);
                    if (rect.top - iArr[1] > i2) {
                        return new com.facebook.ads.internal.x.b(c.k, fA);
                    }
                    if ((iArr[1] + height) - rect.bottom > i2) {
                        return new com.facebook.ads.internal.x.b(c.l, fA);
                    }
                }
                if (!com.facebook.ads.internal.w.i.a.b(context)) {
                    return new com.facebook.ads.internal.x.b(c.m, fA);
                }
                Map<String, String> mapA = com.facebook.ads.internal.w.i.b.a(context);
                if (z.b(mapA)) {
                    return new com.facebook.ads.internal.x.b(c.p, fA);
                }
                if (com.facebook.ads.internal.r.a.j(context) && z.a(mapA)) {
                    return new com.facebook.ads.internal.x.b(c.q, fA, mapA);
                }
                Float fValueOf = null;
                if (com.facebook.ads.internal.r.a.H(context)) {
                    Activity activityA = com.facebook.ads.internal.w.a.b.a();
                    if (activityA == null) {
                        fValueOf = null;
                    } else {
                        View viewFindViewById = activityA.findViewById(R.id.content);
                        if (viewFindViewById == null) {
                            viewFindViewById = activityA.getWindow().getDecorView().findViewById(R.id.content);
                        }
                        if (viewFindViewById == null || view == null || view.getId() == -1) {
                            fValueOf = null;
                        } else {
                            fValueOf = viewFindViewById.findViewById(view.getId()) == null ? Float.valueOf(-1.0f) : d.a(viewFindViewById, view);
                        }
                    }
                }
                if (fValueOf != null) {
                    if (fValueOf.floatValue() == -1.0f) {
                        return new com.facebook.ads.internal.x.b(c.r);
                    }
                    if (fValueOf.floatValue() == 0.0f) {
                        return new com.facebook.ads.internal.x.b(c.f);
                    }
                }
                if (!com.facebook.ads.internal.r.a.I(context) || fValueOf == null || fValueOf.floatValue() >= f) {
                    return new com.facebook.ads.internal.x.b(c.b, fA, mapA);
                }
                String.format(Locale.US, "mAdView visible area is too small [%.2f%% visible, current threshold %.2f%%]", fValueOf, Float.valueOf(f));
                return new com.facebook.ads.internal.x.b(c.n, fA, mapA);
            } catch (NullPointerException e) {
                return new com.facebook.ads.internal.x.b(c.g);
            }
        }
        return new com.facebook.ads.internal.x.b(c.d);
    }

    private static Vector<Rect> b(View view) {
        Vector<Rect> vector = new Vector<>();
        if (!(view.getParent() instanceof ViewGroup)) {
            return vector;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int iIndexOfChild = viewGroup.indexOfChild(view);
        while (true) {
            iIndexOfChild++;
            if (iIndexOfChild >= viewGroup.getChildCount()) {
                vector.addAll(b(viewGroup));
                return vector;
            }
            vector.addAll(c(viewGroup.getChildAt(iIndexOfChild)));
        }
    }

    private static Vector<Rect> c(View view) {
        Vector<Rect> vector = new Vector<>();
        if (!view.isShown() || (Build.VERSION.SDK_INT >= 11 && view.getAlpha() <= 0.0f)) {
            return vector;
        }
        if (view instanceof ViewGroup) {
            if (view.getBackground() == null || (Build.VERSION.SDK_INT >= 19 && view.getBackground().getAlpha() <= 0)) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    vector.addAll(c(viewGroup.getChildAt(i)));
                }
                return vector;
            }
        }
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            vector.add(rect);
        }
        return vector;
    }

    static /* synthetic */ int d(a aVar) {
        int i = aVar.o;
        aVar.o = i + 1;
        return i;
    }

    static void safedk_a_clinit_b6a6409248b52f0bae3f54cfe5266461() {
        a = a.class.getSimpleName();
    }

    public synchronized void a() {
        if (this.h != null) {
            c();
        }
        this.h = new b(this);
        this.f.postDelayed(this.h, this.i);
        this.k = false;
        this.o = 0;
        this.l = new com.facebook.ads.internal.x.b(c.a);
        this.m = new HashMap();
    }

    public void a(int i) {
        this.i = i;
    }

    public synchronized void a(Map<String, String> map) {
        map.put("vrc", String.valueOf(this.l.b()));
        map.put("vp", String.valueOf(this.l.c()));
        map.put("vh", new JSONObject(this.m).toString());
        map.put("vt", v.b(this.n));
        map.putAll(this.l.d());
    }

    public void b(int i) {
        this.j = i;
    }

    public synchronized boolean b() {
        return this.k;
    }

    public synchronized void c() {
        this.f.removeCallbacks(this.h);
        this.h = null;
        this.k = true;
        this.o = 0;
    }

    public synchronized String d() {
        return c.values()[this.l.b()].toString() + String.format(Locale.US, " (%.1f%%)", Float.valueOf(this.l.c() * 100.0f));
    }
}
