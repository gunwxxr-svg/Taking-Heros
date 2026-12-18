package com.inmobi.ads;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.support.v4.view.PagerAdapter;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: NativeDataSource.java */
/* JADX INFO: loaded from: classes.dex */
final class al extends PagerAdapter implements au {
    private static final String a = null;
    private static Handler e;
    private boolean b;

    @NonNull
    private final ak c;
    private aq d;

    @NonNull
    private SparseArray<Runnable> f = new SparseArray<>();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/al;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/al;-><clinit>()V");
            safedk_al_clinit_4b93a7a0d4c56181cff11292e3565e93();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/al;-><clinit>()V");
        }
    }

    static void safedk_al_clinit_4b93a7a0d4c56181cff11292e3565e93() {
        a = al.class.getSimpleName();
        e = new Handler(Looper.getMainLooper());
    }

    al(@NonNull ak akVar, @NonNull aq aqVar) {
        this.c = akVar;
        this.d = aqVar;
    }

    @Override // android.support.v4.view.PagerAdapter
    public final int getItemPosition(Object obj) {
        Object tag = obj == null ? null : ((View) obj).getTag();
        if (tag != null && (tag instanceof Integer)) {
            return ((Integer) tag).intValue();
        }
        return -2;
    }

    @Override // android.support.v4.view.PagerAdapter
    public final int getCount() {
        return this.c.b();
    }

    @Override // android.support.v4.view.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        return view.equals(obj);
    }

    @Override // android.support.v4.view.PagerAdapter
    @TargetApi(21)
    public final Object instantiateItem(final ViewGroup viewGroup, final int i) {
        final ai aiVarA = this.c.a(i);
        if (aiVarA == null) {
            return null;
        }
        final ViewGroup viewGroupA = this.d.a(viewGroup, aiVarA);
        int iAbs = Math.abs(this.d.b - i);
        Runnable runnable = new Runnable() { // from class: com.inmobi.ads.al.2
            @Override // java.lang.Runnable
            public final void run() {
                if (!al.this.b) {
                    al.this.f.remove(i);
                    al.this.d.b(viewGroupA, aiVarA);
                }
            }
        };
        this.f.put(i, runnable);
        e.postDelayed(runnable, iAbs * 50);
        viewGroupA.setLayoutParams(NativeViewFactory.a(aiVarA, viewGroup));
        viewGroupA.setTag(Integer.valueOf(i));
        if (viewGroupA != null) {
            viewGroup.addView(viewGroupA);
            return viewGroupA;
        }
        return viewGroupA;
    }

    @Override // android.support.v4.view.PagerAdapter
    public final void destroyItem(ViewGroup viewGroup, int i, final Object obj) {
        viewGroup.removeView((View) obj);
        Runnable runnable = this.f.get(i);
        if (runnable != null) {
            e.removeCallbacks(runnable);
            NativeViewFactory.class.getSimpleName();
        }
        e.post(new Runnable() { // from class: com.inmobi.ads.al.1
            @Override // java.lang.Runnable
            public final void run() {
                aq aqVar = al.this.d;
                aqVar.d.a((View) obj);
            }
        });
    }

    @Override // com.inmobi.ads.au
    public final void destroy() {
        this.b = true;
        int size = this.f.size();
        for (int i = 0; i < size; i++) {
            e.removeCallbacks(this.f.get(this.f.keyAt(i)));
        }
        this.f.clear();
    }
}
