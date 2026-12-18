package com.inmobi.ads;

import android.app.Activity;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewTreeObserver;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: DecorViewVisibilityTracker.java */
/* JADX INFO: loaded from: classes2.dex */
final class p extends ca {
    private static final String d = null;

    @NonNull
    private ViewTreeObserver.OnPreDrawListener e;

    @NonNull
    private final WeakReference<View> f;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/p;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/p;-><clinit>()V");
            safedk_p_clinit_cdb1b5a28819223541d927ef7078f15e();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/p;-><clinit>()V");
        }
    }

    static void safedk_p_clinit_cdb1b5a28819223541d927ef7078f15e() {
        d = p.class.getSimpleName();
    }

    p(@NonNull ca.a aVar, @NonNull Activity activity) {
        super(aVar);
        View decorView = activity.getWindow().getDecorView();
        this.f = new WeakReference<>(decorView);
        ViewTreeObserver viewTreeObserver = decorView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            this.e = new ViewTreeObserver.OnPreDrawListener() { // from class: com.inmobi.ads.p.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    p.this.g();
                    return true;
                }
            };
            viewTreeObserver.addOnPreDrawListener(this.e);
        }
    }

    @Override // com.inmobi.ads.ca
    protected final int a() {
        return 100;
    }

    @Override // com.inmobi.ads.ca
    protected final void b() {
    }

    private void h() {
        View view = this.f.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.e);
            }
        }
    }

    @Override // com.inmobi.ads.ca
    protected final void e() {
        h();
        super.e();
    }

    @Override // com.inmobi.ads.ca
    public final void c() {
        if (!this.a) {
            h();
            super.c();
        }
    }

    @Override // com.inmobi.ads.ca
    public final void d() {
        if (!this.a) {
            return;
        }
        View view = this.f.get();
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnPreDrawListener(this.e);
            }
        }
        super.d();
    }
}
