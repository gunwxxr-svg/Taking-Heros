package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.RecyclerView.ViewHolder;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: PromoAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class er<T extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<T> {

    @NonNull
    final Context context;

    @Nullable
    View.OnClickListener dl;
    View.OnClickListener dm;

    @NonNull
    final List<com.my.target.core.models.banners.e> interstitialAdCards;

    er(@NonNull List<com.my.target.core.models.banners.e> list, @NonNull Context context) {
        this.interstitialAdCards = list;
        this.context = context;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (position == 0) {
            return 1;
        }
        if (position == getItemCount() - 1) {
            return 2;
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.interstitialAdCards.size();
    }
}
