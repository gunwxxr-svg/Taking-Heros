package com.my.target;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;

/* JADX INFO: compiled from: PromoLayoutManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class es extends LinearLayoutManager {
    int dn;

    /* JADX INFO: renamed from: do, reason: not valid java name */
    @Nullable
    private a f679do;

    /* JADX INFO: compiled from: PromoLayoutManager.java */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void onLayoutCompleted();
    }

    public es(Context context) {
        super(context, 0, false);
    }

    public final void a(@Nullable a aVar) {
        this.f679do = aVar;
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (this.f679do != null) {
            this.f679do.onLayoutCompleted();
        }
    }
}
