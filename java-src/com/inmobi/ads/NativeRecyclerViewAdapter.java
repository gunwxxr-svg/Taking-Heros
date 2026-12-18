package com.inmobi.ads;

import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class NativeRecyclerViewAdapter extends RecyclerView.Adapter<a> implements au {
    private static final String a = null;
    private final ak b;
    private aq c;
    private boolean e = false;
    private SparseArray<WeakReference<View>> d = new SparseArray<>();

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeRecyclerViewAdapter;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeRecyclerViewAdapter;-><clinit>()V");
            safedk_NativeRecyclerViewAdapter_clinit_d3aab63b004ed2088226dc34913ca448();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeRecyclerViewAdapter;-><clinit>()V");
        }
    }

    static void safedk_NativeRecyclerViewAdapter_clinit_d3aab63b004ed2088226dc34913ca448() {
        a = NativeRecyclerViewAdapter.class.getSimpleName();
    }

    NativeRecyclerViewAdapter(@NonNull ak akVar, @NonNull aq aqVar) {
        this.b = akVar;
        this.c = aqVar;
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a extends RecyclerView.ViewHolder {
        private ViewGroup b;

        a(View view) {
            super(view);
            this.b = (ViewGroup) view;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(new FrameLayout(this.c.a()));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(a aVar, int i) {
        View viewBuildScrollableView;
        ai aiVarA = this.b.a(i);
        WeakReference<View> weakReference = this.d.get(i);
        if (weakReference == null || (viewBuildScrollableView = weakReference.get()) == null) {
            viewBuildScrollableView = buildScrollableView(i, aVar.b, aiVarA);
        }
        if (viewBuildScrollableView != null) {
            if (i != getItemCount() - 1) {
                aVar.b.setPadding(0, 0, 16, 0);
            }
            ViewGroup viewGroup = aVar.b;
            if (viewBuildScrollableView != null) {
                viewGroup.addView(viewBuildScrollableView);
            }
            this.d.put(i, new WeakReference<>(viewBuildScrollableView));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(a aVar) {
        aVar.b.removeAllViews();
        super.onViewRecycled(aVar);
    }

    public ViewGroup buildScrollableView(int i, @NonNull ViewGroup viewGroup, @NonNull ai aiVar) {
        ViewGroup viewGroupA = this.c.a(viewGroup, aiVar);
        this.c.b(viewGroupA, aiVar);
        viewGroupA.setLayoutParams(NativeViewFactory.a(aiVar, viewGroup));
        return viewGroupA;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.b.b();
    }

    @Override // com.inmobi.ads.au
    public void destroy() {
        this.e = true;
    }
}
