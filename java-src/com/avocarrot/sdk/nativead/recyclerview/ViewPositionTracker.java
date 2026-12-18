package com.avocarrot.sdk.nativead.recyclerview;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.v7.widget.OrientationHelper;
import android.support.v7.widget.RecyclerView;
import android.util.Printer;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
class ViewPositionTracker implements GenericRecyclerViewScrollListener.Listener {

    @NonNull
    private final LayoutManagerHolder layoutManagerHolder;

    @NonNull
    private final Listener listener;

    @Nullable
    private RecyclerView recyclerView;

    @Nullable
    private GenericRecyclerViewScrollListener recyclerViewScrollListener;

    /* JADX INFO: loaded from: classes2.dex */
    interface Listener {
        void onVisibleRangeChanged(@NonNull VisibleRange visibleRange);
    }

    ViewPositionTracker(@NonNull Listener listener) {
        this(new LayoutManagerHolder(), listener);
    }

    @VisibleForTesting
    ViewPositionTracker(@NonNull LayoutManagerHolder layoutManagerHolder, @NonNull Listener listener) {
        this.layoutManagerHolder = layoutManagerHolder;
        this.listener = listener;
    }

    void addRecyclerViewForTracking(@NonNull RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
        this.recyclerViewScrollListener = GenericRecyclerViewScrollListener.createAndAttachScrollListener(recyclerView, this);
    }

    void removeRecyclerViewFromTracking() {
        if (this.recyclerView != null && this.recyclerViewScrollListener != null) {
            this.recyclerViewScrollListener.clear(this.recyclerView);
        }
        this.recyclerView = null;
    }

    @Nullable
    VisibleRange getVisibleRange() {
        if (this.recyclerView == null) {
            return null;
        }
        return updateVisibleRange(this.recyclerView);
    }

    void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + "ViewPositionTracker {" + Integer.toHexString(System.identityHashCode(this)) + "}");
    }

    @VisibleForTesting
    @Nullable
    VisibleRange updateVisibleRange(@NonNull RecyclerView recyclerView) {
        this.layoutManagerHolder.setLayoutManager(recyclerView.getLayoutManager());
        View startVisibleView = this.layoutManagerHolder.getStartVisibleView();
        View endVisibleView = this.layoutManagerHolder.getEndVisibleView();
        if (startVisibleView == null || endVisibleView == null) {
            return null;
        }
        int start = recyclerView.getChildAdapterPosition(startVisibleView);
        int end = recyclerView.getChildAdapterPosition(endVisibleView);
        if (start == -1 || end == -1) {
            return null;
        }
        return new VisibleRange(start, end);
    }

    @Override // com.avocarrot.sdk.nativead.recyclerview.GenericRecyclerViewScrollListener.Listener
    public void onScrollChanged(boolean isScrolling) {
        VisibleRange visibleRange;
        if (this.recyclerView != null && !isScrolling && (visibleRange = getVisibleRange()) != null) {
            this.listener.onVisibleRangeChanged(visibleRange);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static class LayoutManagerHolder {

        @Nullable
        private RecyclerView.LayoutManager layoutManager;

        @Nullable
        private VisibleViewHelper visibleViewHelper;

        LayoutManagerHolder() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLayoutManager(@Nullable RecyclerView.LayoutManager newLayoutManager) {
            if (this.layoutManager != newLayoutManager) {
                this.layoutManager = newLayoutManager;
                this.visibleViewHelper = null;
            }
        }

        @Nullable
        View getStartVisibleView() {
            if (this.layoutManager == null) {
                return null;
            }
            return getVisibleViewHelper(this.layoutManager).getStartVisibleView();
        }

        @Nullable
        View getEndVisibleView() {
            if (this.layoutManager == null) {
                return null;
            }
            return getVisibleViewHelper(this.layoutManager).getEndVisibleView();
        }

        @NonNull
        private VisibleViewHelper getVisibleViewHelper(@NonNull RecyclerView.LayoutManager layoutManager) {
            if (this.visibleViewHelper == null) {
                this.visibleViewHelper = new VisibleViewHelper(layoutManager);
            }
            return this.visibleViewHelper;
        }
    }

    @VisibleForTesting
    static final class VisibleViewHelper {

        @NonNull
        private final RecyclerView.LayoutManager layoutManager;

        @VisibleForTesting
        @Nullable
        final OrientationHelper orientationHelper;

        VisibleViewHelper(@NonNull RecyclerView.LayoutManager layoutManager) {
            this(layoutManager, build(layoutManager));
        }

        @VisibleForTesting
        VisibleViewHelper(@NonNull RecyclerView.LayoutManager layoutManager, @Nullable OrientationHelper orientationHelper) {
            this.layoutManager = layoutManager;
            this.orientationHelper = orientationHelper;
        }

        @Nullable
        private static OrientationHelper build(@NonNull RecyclerView.LayoutManager layoutManager) {
            if (layoutManager.canScrollVertically() && layoutManager.canScrollHorizontally()) {
                return null;
            }
            if (layoutManager.canScrollVertically()) {
                return OrientationHelper.createVerticalHelper(layoutManager);
            }
            return OrientationHelper.createHorizontalHelper(layoutManager);
        }

        @VisibleForTesting
        @Nullable
        View getStartVisibleView() {
            return getFirstVisibleView(0, this.layoutManager.getChildCount());
        }

        @VisibleForTesting
        @Nullable
        View getEndVisibleView() {
            return getFirstVisibleView(this.layoutManager.getChildCount() - 1, -1);
        }

        @Nullable
        private View getFirstVisibleView(int from, int to) {
            if (this.orientationHelper == null) {
                return null;
            }
            int layoutStart = this.orientationHelper.getStartAfterPadding();
            int layoutEnd = this.orientationHelper.getEndAfterPadding();
            int step = to > from ? 1 : -1;
            for (int index = from; index != to; index += step) {
                View child = this.layoutManager.getChildAt(index);
                int childStart = this.orientationHelper.getDecoratedStart(child);
                int childEnd = this.orientationHelper.getDecoratedEnd(child);
                if (childStart < layoutEnd && childEnd > layoutStart) {
                    return child;
                }
            }
            return null;
        }
    }
}
