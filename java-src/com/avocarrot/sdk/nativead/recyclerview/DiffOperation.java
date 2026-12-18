package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.annotation.UiThread;
import android.support.v7.widget.RecyclerView;

/* JADX INFO: loaded from: classes5.dex */
abstract class DiffOperation {
    @UiThread
    abstract void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter);

    DiffOperation() {
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class Add extends DiffOperation {
        final int position;

        Add(int position) {
            this.position = position;
        }

        @Override // com.avocarrot.sdk.nativead.recyclerview.DiffOperation
        @UiThread
        void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter) {
            if (this.position > 0) {
                adapter.notifyItemInserted(this.position);
            } else {
                adapter.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class Remove extends DiffOperation {
        final int position;

        Remove(int position) {
            this.position = position;
        }

        @Override // com.avocarrot.sdk.nativead.recyclerview.DiffOperation
        @UiThread
        void dispatchUpdatesTo(@NonNull RecyclerView.Adapter adapter) {
            adapter.notifyItemRemoved(this.position);
        }
    }
}
