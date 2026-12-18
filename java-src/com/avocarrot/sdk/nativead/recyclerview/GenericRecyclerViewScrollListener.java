package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.v4.widget.NestedScrollView;
import android.support.v7.widget.RecyclerView;
import android.view.ViewTreeObserver;
import com.avocarrot.sdk.utils.ViewUtils;

/* JADX INFO: loaded from: classes3.dex */
class GenericRecyclerViewScrollListener {

    @VisibleForTesting
    @Nullable
    RecyclerViewOnScrollListener recyclerViewOnScrollListener;

    @VisibleForTesting
    @Nullable
    TreeObserverScrollListener treeObserverScrollListener;

    /* JADX INFO: loaded from: classes2.dex */
    interface Listener {
        void onScrollChanged(boolean z);
    }

    private GenericRecyclerViewScrollListener(@NonNull TreeObserverScrollListener treeObserverScrollListener) {
        this.treeObserverScrollListener = treeObserverScrollListener;
    }

    private GenericRecyclerViewScrollListener(@NonNull RecyclerViewOnScrollListener recyclerViewOnScrollListener) {
        this.recyclerViewOnScrollListener = recyclerViewOnScrollListener;
    }

    @Nullable
    static GenericRecyclerViewScrollListener createAndAttachScrollListener(@NonNull RecyclerView recyclerView, @NonNull Listener listener) {
        if (!recyclerView.isNestedScrollingEnabled()) {
            NestedScrollView nestedScrollView = (NestedScrollView) ViewUtils.getAncestor(recyclerView, NestedScrollView.class);
            if (nestedScrollView != null) {
                TreeObserverScrollListener treeObserverScrollListener = new TreeObserverScrollListener(listener, nestedScrollView);
                recyclerView.getViewTreeObserver().addOnScrollChangedListener(treeObserverScrollListener);
                return new GenericRecyclerViewScrollListener(treeObserverScrollListener);
            }
            return null;
        }
        RecyclerViewOnScrollListener recyclerViewOnScrollListener = new RecyclerViewOnScrollListener(listener);
        recyclerView.addOnScrollListener(recyclerViewOnScrollListener);
        return new GenericRecyclerViewScrollListener(recyclerViewOnScrollListener);
    }

    void clear(@NonNull RecyclerView recyclerView) {
        if (!recyclerView.isNestedScrollingEnabled()) {
            if (this.treeObserverScrollListener != null) {
                recyclerView.getViewTreeObserver().removeOnScrollChangedListener(this.treeObserverScrollListener);
            }
        } else if (this.recyclerViewOnScrollListener != null) {
            recyclerView.removeOnScrollListener(this.recyclerViewOnScrollListener);
        }
        this.treeObserverScrollListener = null;
        this.recyclerViewOnScrollListener = null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class TreeObserverScrollListener implements ViewTreeObserver.OnScrollChangedListener {

        @NonNull
        final Runnable isFinished = new Runnable() { // from class: com.avocarrot.sdk.nativead.recyclerview.GenericRecyclerViewScrollListener.TreeObserverScrollListener.1
            @Override // java.lang.Runnable
            public void run() {
                TreeObserverScrollListener.this.listener.onScrollChanged(TreeObserverScrollListener.this.lastScrollX - ((long) TreeObserverScrollListener.this.nestedScrollView.getScrollX()) == 0 && TreeObserverScrollListener.this.lastScrollY - ((long) TreeObserverScrollListener.this.nestedScrollView.getScrollY()) == 0);
            }
        };
        long lastScrollX;
        long lastScrollY;

        @NonNull
        final Listener listener;
        final NestedScrollView nestedScrollView;

        TreeObserverScrollListener(@NonNull Listener listener, @NonNull NestedScrollView scrollView) {
            this.lastScrollX = 0L;
            this.lastScrollY = 0L;
            this.listener = listener;
            this.nestedScrollView = scrollView;
            this.lastScrollX = scrollView.getScrollX();
            this.lastScrollY = scrollView.getScrollY();
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            this.nestedScrollView.removeCallbacks(this.isFinished);
            this.lastScrollX = this.nestedScrollView.getScrollX();
            this.lastScrollY = this.nestedScrollView.getScrollY();
            this.nestedScrollView.postDelayed(this.isFinished, 10L);
            this.listener.onScrollChanged(true);
        }
    }

    private static class RecyclerViewOnScrollListener extends RecyclerView.OnScrollListener {

        @NonNull
        final Listener listener;

        RecyclerViewOnScrollListener(@NonNull Listener listener) {
            this.listener = listener;
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
            this.listener.onScrollChanged(newState != 0);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
        }
    }
}
