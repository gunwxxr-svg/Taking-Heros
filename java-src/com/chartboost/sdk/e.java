package com.chartboost.sdk;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.CBUtility;
import com.chartboost.sdk.Model.CBError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchConst;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public final Handler a;
    public final c b;
    protected JSONObject d;
    public final com.chartboost.sdk.Model.c e;
    public boolean c = false;
    public final Map<View, Runnable> g = new IdentityHashMap();
    protected boolean h = true;
    protected boolean i = true;
    private a k = null;
    protected int f = CBUtility.a();
    private boolean j = false;

    protected abstract a b(Context context);

    /* JADX INFO: loaded from: classes4.dex */
    public abstract class a extends RelativeLayout {
        Integer a;
        final /* synthetic */ e b;
        private boolean c;
        private int d;
        private int e;
        private int f;
        private int g;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(e eVar, Context context) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;-><init>(Lcom/chartboost/sdk/e;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(eVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;-><init>(Lcom/chartboost/sdk/e;Landroid/content/Context;)V");
        }

        private boolean b(int i, int i2) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->b(II)Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->b(II)Z");
            boolean zSafedk_e$a_b_e343f1d84fd7e0efc66b24b76618c4a4 = safedk_e$a_b_e343f1d84fd7e0efc66b24b76618c4a4(i, i2);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->b(II)Z");
            return zSafedk_e$a_b_e343f1d84fd7e0efc66b24b76618c4a4;
        }

        public final void a() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->a()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->a()V");
                safedk_e$a_a_9d68220539bbf4d1309c9b94c52ef274();
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->a()V");
            }
        }

        protected abstract void a(int i, int i2);

        public final void a(View view) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->a(Landroid/view/View;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->a(Landroid/view/View;)V");
                safedk_e$a_a_ab85418c37166f4944dcbb3c253ddfe4(view);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->a(Landroid/view/View;)V");
            }
        }

        public final void a(boolean z) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->a(Z)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->a(Z)V");
                safedk_e$a_a_932e7f304706914344346bb1a4b4ddff(z);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->a(Z)V");
            }
        }

        public boolean a(Activity activity) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->a(Landroid/app/Activity;)Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->a(Landroid/app/Activity;)Z");
            boolean zSafedk_e$a_a_799d58903fc59f92369ea351ce25421a = safedk_e$a_a_799d58903fc59f92369ea351ce25421a(activity);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->a(Landroid/app/Activity;)Z");
            return zSafedk_e$a_a_799d58903fc59f92369ea351ce25421a;
        }

        public void b() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->b()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->b()V");
                safedk_e$a_b_14808622898184ea2b98c9ae200b81d3();
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->b()V");
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->onDetachedFromWindow()V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onDetachedFromWindow();
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->onDetachedFromWindow()V");
            safedk_e$a_onDetachedFromWindow_c315feaa37069a75ab625fe943c9ef42();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->onDetachedFromWindow()V");
        }

        @Override // android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // android.view.View
        protected void onSizeChanged(int w, int h, int oldw, int oldh) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;->onSizeChanged(IIII)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onSizeChanged(w, h, oldw, oldh);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/e$a;->onSizeChanged(IIII)V");
            safedk_e$a_onSizeChanged_dd89f7dcffe6736ef35ffb0b314dd975(w, h, oldw, oldh);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/e$a;->onSizeChanged(IIII)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(e p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/e$a;-><init>(Lcom/chartboost/sdk/e;Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/e$a;-><init>(Lcom/chartboost/sdk/e;Landroid/content/Context;)V")) {
                this.b = p1;
                return;
            }
            this.b = p1;
            super(p2);
            this.c = false;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.a = null;
            setFocusableInTouchMode(true);
            requestFocus();
        }

        protected void safedk_e$a_onSizeChanged_dd89f7dcffe6736ef35ffb0b314dd975(int p0, int p1, int p2, int p3) {
            super.onSizeChanged(p0, p1, p2, p3);
            this.f = p0;
            this.g = p1;
            if (this.d != -1 && this.e != -1 && this.b.e != null && this.b.e.p.b == 0) {
                a();
            }
        }

        private boolean safedk_e$a_b_e343f1d84fd7e0efc66b24b76618c4a4(int p0, int p1) {
            boolean z = true;
            if (this.b.e != null && this.b.e.p.b == 1) {
                return true;
            }
            if (this.c) {
                return false;
            }
            int iA = CBUtility.a();
            if (this.d == p0 && this.e == p1 && this.a != null && this.a.intValue() == iA) {
                return true;
            }
            this.c = true;
            try {
                if (this.b.h && CBUtility.a(iA)) {
                    this.b.f = iA;
                } else if (this.b.i && CBUtility.b(iA)) {
                    this.b.f = iA;
                }
                a(p0, p1);
                post(new Runnable() { // from class: com.chartboost.sdk.e.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.requestLayout();
                    }
                });
                this.d = p0;
                this.e = p1;
                this.a = Integer.valueOf(iA);
            } catch (Exception e) {
                CBLogging.a("CBViewProtocol", "Exception raised while layouting Subviews", e);
                com.chartboost.sdk.Tracking.a.a(getClass(), "tryLayout", e);
                z = false;
            }
            this.c = false;
            return z;
        }

        public void safedk_e$a_a_9d68220539bbf4d1309c9b94c52ef274() {
            a(false);
        }

        public void safedk_e$a_a_932e7f304706914344346bb1a4b4ddff(boolean p0) {
            if (p0) {
                this.a = null;
            }
            a((Activity) getContext());
        }

        public void safedk_e$a_b_14808622898184ea2b98c9ae200b81d3() {
        }

        public boolean safedk_e$a_a_799d58903fc59f92369ea351ce25421a(Activity p0) {
            int height;
            int width;
            if (this.f == -1 || this.g == -1) {
                try {
                    width = getWidth();
                    height = getHeight();
                    if (width == 0 || height == 0) {
                        View viewFindViewById = p0.getWindow().findViewById(R.id.content);
                        if (viewFindViewById == null) {
                            viewFindViewById = p0.getWindow().getDecorView();
                        }
                        width = viewFindViewById.getWidth();
                        height = viewFindViewById.getHeight();
                    }
                } catch (Exception e) {
                    height = 0;
                    width = 0;
                }
                if (width == 0 || height == 0) {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    p0.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                    width = displayMetrics.widthPixels;
                    height = displayMetrics.heightPixels;
                }
                this.f = width;
                this.g = height;
            }
            return b(this.f, this.g);
        }

        public void safedk_e$a_onDetachedFromWindow_c315feaa37069a75ab625fe943c9ef42() {
            super.onDetachedFromWindow();
            synchronized (this.b.g) {
                Iterator<Runnable> it = this.b.g.values().iterator();
                while (it.hasNext()) {
                    this.b.a.removeCallbacks(it.next());
                }
                this.b.g.clear();
            }
        }

        public void safedk_e$a_a_ab85418c37166f4944dcbb3c253ddfe4(View p0) {
            int i = 200;
            if (200 == getId()) {
                i = FetchConst.NETWORK_WIFI;
            }
            View viewFindViewById = findViewById(i);
            int i2 = i;
            while (viewFindViewById != null) {
                i2++;
                viewFindViewById = findViewById(i2);
            }
            p0.setId(i2);
            p0.setSaveEnabled(false);
        }
    }

    public static boolean a(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 4;
    }

    public e(com.chartboost.sdk.Model.c cVar, Handler handler, c cVar2) {
        this.a = handler;
        this.b = cVar2;
        this.e = cVar;
    }

    public int a() {
        return this.f;
    }

    public boolean a(JSONObject jSONObject) {
        this.d = com.chartboost.sdk.Libraries.e.a(jSONObject, "assets");
        if (this.d != null) {
            return true;
        }
        this.d = new JSONObject();
        CBLogging.b("CBViewProtocol", "Media got from the response is null or empty");
        a(CBError.CBImpressionError.INVALID_RESPONSE);
        return false;
    }

    public void b() {
        i();
    }

    public CBError.CBImpressionError c() {
        Activity activityB = this.b.b();
        if (activityB == null) {
            this.k = null;
            return CBError.CBImpressionError.NO_HOST_ACTIVITY;
        }
        if (!this.i && !this.h) {
            return CBError.CBImpressionError.WRONG_ORIENTATION;
        }
        if (this.k == null) {
            this.k = b(activityB);
        }
        if (this.e.p.b != 0 || this.k.a(activityB)) {
            return null;
        }
        this.k = null;
        return CBError.CBImpressionError.ERROR_CREATING_VIEW;
    }

    public void d() {
        f();
        synchronized (this.g) {
            Iterator<Runnable> it = this.g.values().iterator();
            while (it.hasNext()) {
                this.a.removeCallbacks(it.next());
            }
            this.g.clear();
        }
    }

    public a e() {
        return this.k;
    }

    public void f() {
        if (this.k != null) {
            this.k.b();
        }
        this.k = null;
    }

    public JSONObject g() {
        return this.d;
    }

    public void a(CBError.CBImpressionError cBImpressionError) {
        this.e.a(cBImpressionError);
    }

    public void h() {
        if (!this.j) {
            this.j = true;
            this.e.c();
        }
    }

    protected void i() {
        this.e.d();
    }

    public boolean b(JSONObject jSONObject) {
        return this.e.a(jSONObject);
    }

    public void a(boolean z, View view) {
        a(z, view, true);
    }

    public void a(final boolean z, final View view, boolean z2) {
        if ((z && view.getVisibility() == 0) || (!z && view.getVisibility() == 8)) {
            synchronized (this.g) {
                if (!this.g.containsKey(view)) {
                    return;
                }
            }
        }
        if (!z2) {
            view.setVisibility(z ? 0 : 8);
            view.setClickable(z);
        } else {
            Runnable runnable = new Runnable() { // from class: com.chartboost.sdk.e.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!z) {
                        view.setVisibility(8);
                        view.setClickable(false);
                    }
                    synchronized (e.this.g) {
                        e.this.g.remove(view);
                    }
                }
            };
            if (this.e.p.b == 1) {
            }
            this.e.i.a.a(z, view, 500L);
            a(view, runnable, 500L);
        }
    }

    public void a(View view, Runnable runnable, long j) {
        synchronized (this.g) {
            Runnable runnable2 = this.g.get(view);
            if (runnable2 != null) {
                this.a.removeCallbacks(runnable2);
            }
            this.g.put(view, runnable);
        }
        this.a.postDelayed(runnable, j);
    }

    public static int a(String str) {
        if (str == null) {
            return 0;
        }
        if (!str.startsWith("#")) {
            try {
                return Color.parseColor(str);
            } catch (IllegalArgumentException e) {
                str = "#" + str;
            }
        }
        if (str.length() == 4 || str.length() == 5) {
            StringBuilder sb = new StringBuilder((str.length() * 2) + 1);
            sb.append("#");
            for (int i = 0; i < str.length() - 1; i++) {
                sb.append(str.charAt(i + 1));
                sb.append(str.charAt(i + 1));
            }
            str = sb.toString();
        }
        try {
            return Color.parseColor(str);
        } catch (IllegalArgumentException e2) {
            CBLogging.c("CBViewProtocol", "error parsing color " + str, e2);
            return 0;
        }
    }

    public float j() {
        return 0.0f;
    }

    public float k() {
        return 0.0f;
    }

    public boolean l() {
        return false;
    }

    public void m() {
        if (this.c) {
            this.c = false;
        }
        a aVarE = e();
        if (aVarE != null) {
            if (aVarE.a == null || CBUtility.a() != aVarE.a.intValue()) {
                aVarE.a(false);
            }
        }
    }

    public void n() {
        this.c = true;
    }
}
