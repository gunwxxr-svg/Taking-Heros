package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.database.DataSetObserver;
import android.support.annotation.CallSuper;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Adapter;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import com.avocarrot.sdk.logger.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PlacedBaseAdapter extends BaseAdapter implements PlacedBaseAdapterDelegate {

    @NonNull
    private final Adapter adapter;

    @Nullable
    private View stubView;

    @UiThread
    public PlacedBaseAdapter(@NonNull BaseAdapter adapter) {
        this.adapter = adapter;
    }

    @VisibleForTesting
    @NonNull
    static View buildStubView(@NonNull Context context) {
        View stubView = new View(context);
        stubView.setBackgroundResource(android.R.color.transparent);
        return stubView;
    }

    @CallSuper
    protected void init() {
        this.adapter.registerDataSetObserver(new DataSetObserver() { // from class: com.avocarrot.sdk.nativead.PlacedBaseAdapter.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                PlacedBaseAdapter.this.setOriginalCount(PlacedBaseAdapter.this.adapter.getCount());
                PlacedBaseAdapter.this.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                PlacedBaseAdapter.this.setOriginalCount(0);
                PlacedBaseAdapter.this.notifyDataSetInvalidated();
            }
        });
        setOriginalCount(this.adapter.getCount());
        registerPlacedDataSetObserver(new DataSetObserver() { // from class: com.avocarrot.sdk.nativead.PlacedBaseAdapter.2
            @Override // android.database.DataSetObserver
            public void onChanged() {
                PlacedBaseAdapter.this.notifyDataSetChanged();
            }
        });
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return getAdjustedCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean isEmpty() {
        return this.adapter.isEmpty();
    }

    @Override // android.widget.Adapter
    @Nullable
    public Object getItem(int position) {
        return isPlacedPosition(position) ? getPlacedItem(position) : this.adapter.getItem(getOriginalPosition(position));
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return isPlacedPosition(position) ? getPlacedItemId(position) : this.adapter.getItemId(getOriginalPosition(position));
    }

    @Override // android.widget.Adapter
    @UiThread
    @Nullable
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View resultView;
        boolean viewInstantiated = isViewInstantiated(convertView);
        View placedView = getPlacedView(position, viewInstantiated ? convertView : null, parent);
        if (placedView != null) {
            resultView = placedView;
        } else {
            resultView = getOriginalAdapterView(position, viewInstantiated ? null : convertView, parent);
        }
        if (resultView != null) {
            onBindView(resultView, position);
            return resultView;
        }
        View resultView2 = getStubView(parent.getContext());
        return resultView2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return isPlacedPosition(position) ? (getPlacedItemViewType(position) + this.adapter.getViewTypeCount()) - 1 : this.adapter.getItemViewType(getOriginalPosition(position));
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return getPlacedViewTypeCount() + this.adapter.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return (this.adapter instanceof ListAdapter) && ((ListAdapter) this.adapter).areAllItemsEnabled();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        if (isPlacedPosition(position)) {
            return true;
        }
        if (this.adapter instanceof ListAdapter) {
            ListAdapter listAdapter = (ListAdapter) this.adapter;
            return listAdapter.isEnabled(getOriginalPosition(position));
        }
        return false;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return this.adapter.hasStableIds();
    }

    @UiThread
    @VisibleForTesting
    @Nullable
    View getOriginalAdapterView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        int originalPosition = getOriginalPosition(position);
        int count = this.adapter.getCount();
        if (originalPosition < count) {
            return this.adapter.getView(originalPosition, convertView, parent);
        }
        Logger.error("Adapter content has unsynchronized updates: unable to clarify original view to return for position = " + originalPosition + ", with total adapter content size = " + count, new String[0]);
        return null;
    }

    @UiThread
    @VisibleForTesting
    @NonNull
    View getStubView(@NonNull Context context) {
        if (this.stubView == null) {
            this.stubView = buildStubView(context);
        }
        return this.stubView;
    }
}
