package com.avocarrot.sdk.nativead.recyclerview;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import com.avocarrot.sdk.base.AdUnitStorage;
import com.avocarrot.sdk.base.InFeedAdPoolSettings;
import com.avocarrot.sdk.consts.AdType;
import com.avocarrot.sdk.nativead.FullscreenNativeAdView;
import com.avocarrot.sdk.nativead.NativeAd;
import com.avocarrot.sdk.nativead.NativeAdConfig;
import com.avocarrot.sdk.nativead.NativeAdImpl;
import com.avocarrot.sdk.nativead.NativeAdView;
import com.avocarrot.sdk.nativead.StreamAdSource;
import com.avocarrot.sdk.nativead.json2view.DynamicNativeAdView;
import com.avocarrot.sdk.nativead.listeners.StreamNativeAdCallback;
import com.avocarrot.sdk.nativead.mediation.NativeMediationAdapterRegistry;
import com.avocarrot.sdk.network.HandshakeCall;
import com.avocarrot.sdk.network.Loader;
import com.avocarrot.sdk.network.ServerException;
import com.avocarrot.sdk.network.StreamAdSettingsLoadable;
import com.avocarrot.sdk.network.http.HttpClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class StreamAdRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements Loader.Callback {
    private static final int BASE_AD_TYPE = -99;
    private static final Handler UI_HANDLER = null;

    @Nullable
    private StreamNativeAdCallback adEventCallback;

    @NonNull
    private final StreamAdSource adSource;

    @Nullable
    private final NativeAdView.Attributes adViewAttributes;

    @NonNull
    private final NativeAdView.Builder adViewBuilder;

    @NonNull
    private final Loader.Loadable loadable;

    @Nullable
    private Loader loader;

    @NonNull
    private final PlacedAds placedAds;

    @NonNull
    private final UpdateDispatcher updateDispatcher;

    @NonNull
    private final ViewPositionTracker viewPositionTracker;

    @NonNull
    private final RecyclerView.Adapter wrappedAdapter;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/recyclerview/StreamAdRecyclerAdapter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/recyclerview/StreamAdRecyclerAdapter;-><clinit>()V");
            safedk_StreamAdRecyclerAdapter_clinit_60c532de7a58c339e4599ad2c15b92be();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/recyclerview/StreamAdRecyclerAdapter;-><clinit>()V");
        }
    }

    static void safedk_StreamAdRecyclerAdapter_clinit_60c532de7a58c339e4599ad2c15b92be() {
        UI_HANDLER = new Handler(Looper.getMainLooper());
    }

    @UiThread
    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    public StreamAdRecyclerAdapter(@NonNull Context context, @NonNull RecyclerView.Adapter adapter, @NonNull String adUnitId, @NonNull NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes, @Nullable StreamNativeAdCallback eventCallback, @Nullable NativeAdConfig nativeAdConfig) {
        this(adapter, new TargetAdsPositions(AdUnitStorage.getInstance(adUnitId, AdType.NATIVE)), StreamAdSource.getInstance(context, adUnitId), new StreamAdSettingsLoadable(context, AdUnitStorage.getInstance(adUnitId, AdType.NATIVE), new HandshakeCall(adUnitId, NativeMediationAdapterRegistry.getAvailableAdapters(), AdType.NATIVE, AdUnitStorage.getInstance(adUnitId, AdType.NATIVE), new HttpClient())), adViewBuilder, adViewAttributes, eventCallback, nativeAdConfig);
    }

    @UiThread
    @VisibleForTesting
    StreamAdRecyclerAdapter(@NonNull RecyclerView.Adapter adapter, @NonNull TargetAdsPositions targetAdsPositions, @NonNull StreamAdSource adSource, @NonNull Loader.Loadable loadable, @NonNull NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes, @Nullable StreamNativeAdCallback adEventCallback, @Nullable NativeAdConfig nativeAdConfig) {
        this.wrappedAdapter = adapter;
        adSource.setDynamicTemplate(adViewBuilder == DynamicNativeAdView.BUILDER);
        adSource.setNativeAdConfig(nativeAdConfig);
        this.adSource = adSource;
        this.placedAds = new PlacedAds(adSource, targetAdsPositions);
        this.updateDispatcher = new UpdateDispatcher();
        this.viewPositionTracker = new ViewPositionTracker(this.updateDispatcher);
        this.adViewAttributes = adViewAttributes;
        this.adViewBuilder = adViewBuilder;
        this.adEventCallback = adEventCallback;
        this.loadable = loadable;
        this.wrappedAdapter.registerAdapterDataObserver(this.updateDispatcher);
        setHasStableIdsInternal(this.wrappedAdapter.hasStableIds());
        this.placedAds.setCount(this.wrappedAdapter.getItemCount());
    }

    private static void clearClickListeners(@NonNull ViewGroup viewGroup) {
        clearClickListener(viewGroup);
        for (int i = viewGroup.getChildCount() - 1; i >= 0; i--) {
            View child = viewGroup.getChildAt(i);
            if (child instanceof ViewGroup) {
                clearClickListeners((ViewGroup) child);
            } else if (child != null) {
                clearClickListener(child);
            }
        }
    }

    private static void clearClickListener(@NonNull View view) {
        view.setOnClickListener(null);
        view.setClickable(false);
    }

    @UiThread
    @RequiresPermission("android.permission.INTERNET")
    public void loadAd() {
        getLoader().startLoading(this.loadable, this);
    }

    @UiThread
    public void destroy() {
        if (this.loader != null) {
            this.loader.release();
            this.loader = null;
        }
        this.wrappedAdapter.unregisterAdapterDataObserver(this.updateDispatcher);
        this.placedAds.destroy();
    }

    public void dump() {
        dump(new DumpPrinter(), "  ");
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(@NonNull RecyclerView recyclerView) {
        this.viewPositionTracker.addRecyclerViewForTracking(recyclerView);
        this.wrappedAdapter.onAttachedToRecyclerView(recyclerView);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(@NonNull RecyclerView recyclerView) {
        this.viewPositionTracker.removeRecyclerViewFromTracking();
        this.wrappedAdapter.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.placedAds.getAdjustedCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType < BASE_AD_TYPE || viewType > -90) {
            return this.wrappedAdapter.onCreateViewHolder(parent, viewType);
        }
        NativeAdView nativeAdView = this.adViewBuilder.createAdView(parent.getContext(), parent);
        if (this.adViewAttributes != null) {
            nativeAdView.setAttributes(this.adViewAttributes);
        }
        return new AdViewHolder(nativeAdView);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NativeAd nativeAd = this.placedAds.getAd(position);
        if (nativeAd != null) {
            NativeAdView nativeAdView = (NativeAdView) holder.itemView;
            clearClickListeners(nativeAdView);
            nativeAd.renderAdView(nativeAdView);
            return;
        }
        this.wrappedAdapter.onBindViewHolder(holder, this.placedAds.getOriginalPosition(position));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position, @NonNull List<Object> payloads) {
        if (this.placedAds.isPlacedPosition(position)) {
            onBindViewHolder(holder, position);
        } else {
            this.wrappedAdapter.onBindViewHolder(holder, this.placedAds.getOriginalPosition(position), payloads);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        NativeAdImpl nativeAd = this.placedAds.getAd(position);
        return nativeAd != null ? nativeAd.adapterId + BASE_AD_TYPE : this.wrappedAdapter.getItemViewType(this.placedAds.getOriginalPosition(position));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean hasStableIds) {
        setHasStableIdsInternal(hasStableIds);
        this.wrappedAdapter.unregisterAdapterDataObserver(this.updateDispatcher);
        this.wrappedAdapter.setHasStableIds(hasStableIds);
        this.wrappedAdapter.registerAdapterDataObserver(this.updateDispatcher);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        if (!this.wrappedAdapter.hasStableIds()) {
            return -1L;
        }
        NativeAd nativeAd = this.placedAds.getAd(position);
        if (nativeAd != null) {
            return -System.identityHashCode(nativeAd);
        }
        return this.wrappedAdapter.getItemId(this.placedAds.getOriginalPosition(position));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(RecyclerView.ViewHolder holder) {
        return holder instanceof AdViewHolder ? super.onFailedToRecycleView(holder) : this.wrappedAdapter.onFailedToRecycleView(holder);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder holder) {
        if (holder instanceof AdViewHolder) {
            super.onViewAttachedToWindow(holder);
        } else {
            this.wrappedAdapter.onViewAttachedToWindow(holder);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder holder) {
        if (holder instanceof AdViewHolder) {
            super.onViewDetachedFromWindow(holder);
        } else {
            this.wrappedAdapter.onViewDetachedFromWindow(holder);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(@NonNull RecyclerView.ViewHolder holder) {
        if (holder instanceof AdViewHolder) {
            super.onViewRecycled(holder);
        } else {
            this.wrappedAdapter.onViewRecycled(holder);
        }
    }

    private void setHasStableIdsInternal(boolean hasStableIds) {
        super.setHasStableIds(hasStableIds);
    }

    @NonNull
    private Loader getLoader() {
        if (this.loader == null) {
            this.loader = new Loader("Avocarrot_RecyclerAdAdapter_Loader");
        }
        return this.loader;
    }

    private void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + this + " @ " + SystemClock.elapsedRealtime());
        this.viewPositionTracker.dump(pw, prefix + "  ");
        this.adSource.dump(pw, prefix + "  ");
        this.placedAds.dump(pw, prefix + "  ");
    }

    public void onLoadCanceled(@NonNull Loader.Loadable loadable) {
    }

    public void onLoadCompleted(@NonNull Loader.Loadable loadable) {
        StreamAdSettingsLoadable streamAdSettingsLoadable = (StreamAdSettingsLoadable) loadable;
        InFeedAdPoolSettings inFeedAdPoolSettings = streamAdSettingsLoadable.getInFeedAdPoolSettings();
        if (inFeedAdPoolSettings != null) {
            this.adSource.setSettings(inFeedAdPoolSettings.adUnitTtlMillis, inFeedAdPoolSettings.capacity);
        }
        this.adSource.loadAd(this.adEventCallback, this.updateDispatcher);
    }

    public void onLoadError(@NonNull Loader.Loadable loadable, @NonNull IOException exception) {
        if (exception instanceof ServerException) {
            com.avocarrot.sdk.logger.Logger.error(exception.getMessage(), new String[0]);
        } else {
            com.avocarrot.sdk.logger.Logger.error(exception.getMessage(), exception, new String[0]);
        }
        if (this.adEventCallback != null) {
            this.adEventCallback.onStreamAdLoadFailed();
        }
    }

    public void setStreamNativeAdCallback(@Nullable StreamNativeAdCallback eventCallback) {
        this.adEventCallback = eventCallback;
    }

    public int getOriginalPosition(int position) {
        return this.placedAds.getOriginalPosition(position);
    }

    @VisibleForTesting
    static class AdViewHolder extends RecyclerView.ViewHolder {
        @VisibleForTesting
        AdViewHolder(@NonNull View itemView) {
            super(itemView);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Keep
    public static class Builder {

        @Nullable
        private String adUnitId;

        @Nullable
        private NativeAdView.Attributes adViewAttributes;

        @Nullable
        private NativeAdView.Builder adViewBuilder;

        @Nullable
        private RecyclerView.Adapter adapter;

        @Nullable
        private StreamNativeAdCallback callback;

        @Nullable
        private NativeAdConfig.Builder nativeAdConfig;

        @NonNull
        public Builder setAdapter(@Nullable RecyclerView.Adapter adapter) {
            this.adapter = adapter;
            return this;
        }

        @NonNull
        public Builder setAdUnitId(@Nullable String adUnitId) {
            this.adUnitId = adUnitId;
            return this;
        }

        @NonNull
        public Builder setViewBuilder(@Nullable NativeAdView.Builder adViewBuilder) {
            this.adViewBuilder = adViewBuilder;
            return this;
        }

        @NonNull
        public Builder setAdViewBuilder(@NonNull NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes) {
            this.adViewBuilder = adViewBuilder;
            this.adViewAttributes = adViewAttributes;
            return this;
        }

        @NonNull
        public Builder setStreamNativeAdCallback(@Nullable StreamNativeAdCallback callback) {
            this.callback = callback;
            return this;
        }

        @NonNull
        @Deprecated
        public Builder setEventCallback(@Nullable StreamNativeAdCallback eventCallback) {
            this.callback = eventCallback;
            return this;
        }

        @NonNull
        public Builder setNativeAdConfig(@Nullable NativeAdConfig.Builder nativeAdConfig) {
            this.nativeAdConfig = nativeAdConfig;
            return this;
        }

        @NonNull
        @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
        public StreamAdRecyclerAdapter build(@NonNull Context context) {
            if (this.adapter == null) {
                throw new IllegalArgumentException("adapter");
            }
            if (TextUtils.isEmpty(this.adUnitId)) {
                throw new IllegalArgumentException("adUnitId");
            }
            if (this.adViewBuilder == null || this.adViewBuilder == FullscreenNativeAdView.BUILDER) {
                throw new IllegalArgumentException("adViewBuilder");
            }
            AdUnitStorage adUnitStorage = AdUnitStorage.getInstance(this.adUnitId, AdType.NATIVE);
            return new StreamAdRecyclerAdapter(this.adapter, new TargetAdsPositions(adUnitStorage), StreamAdSource.getInstance(context, this.adUnitId), new StreamAdSettingsLoadable(context, adUnitStorage, new HandshakeCall(this.adUnitId, NativeMediationAdapterRegistry.getAvailableAdapters(), AdType.NATIVE, AdUnitStorage.getInstance(this.adUnitId, AdType.NATIVE), new HttpClient())), this.adViewBuilder, this.adViewAttributes, this.callback, this.nativeAdConfig == null ? null : this.nativeAdConfig.build());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class DumpPrinter implements Printer {
        private DumpPrinter() {
        }

        @Override // android.util.Printer
        public void println(String x) {
            Log.d("Dump", x);
        }
    }

    private class UpdateDispatcher extends RecyclerView.AdapterDataObserver implements StreamAdSource.Listener, ViewPositionTracker.Listener {
        private UpdateDispatcher() {
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            StreamAdRecyclerAdapter.this.placedAds.setCount(StreamAdRecyclerAdapter.this.wrappedAdapter.getItemCount());
            StreamAdRecyclerAdapter.this.placedAds.releasePositions();
            VisibleRange visibleRange = StreamAdRecyclerAdapter.this.viewPositionTracker.getVisibleRange();
            if (visibleRange != null) {
                StreamAdRecyclerAdapter.this.placedAds.update(visibleRange);
            }
            StreamAdRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            if (itemCount >= 1) {
                StreamAdRecyclerAdapter.this.placedAds.setCount(StreamAdRecyclerAdapter.this.wrappedAdapter.getItemCount());
                int adjustedEndPosition = StreamAdRecyclerAdapter.this.placedAds.getAdjustedPosition((positionStart + itemCount) - 1);
                int adjustedStartPosition = StreamAdRecyclerAdapter.this.placedAds.getAdjustedPosition(positionStart);
                int adjustedCount = (adjustedEndPosition - adjustedStartPosition) + 1;
                StreamAdRecyclerAdapter.this.notifyItemRangeChanged(adjustedStartPosition, adjustedCount);
                dispatchUpdatesTo(StreamAdRecyclerAdapter.this.viewPositionTracker.getVisibleRange());
            }
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            if (itemCount >= 1) {
                StreamAdRecyclerAdapter.this.placedAds.setCount(StreamAdRecyclerAdapter.this.wrappedAdapter.getItemCount());
                int adjustedStartPosition = StreamAdRecyclerAdapter.this.placedAds.getAdjustedPosition(positionStart);
                StreamAdRecyclerAdapter.this.notifyItemRangeInserted(adjustedStartPosition, itemCount);
                StreamAdRecyclerAdapter.this.notifyItemRangeChanged(adjustedStartPosition, StreamAdRecyclerAdapter.this.placedAds.getAdjustedCount());
                dispatchUpdatesTo(StreamAdRecyclerAdapter.this.viewPositionTracker.getVisibleRange());
            }
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            if (itemCount >= 1) {
                StreamAdRecyclerAdapter.this.placedAds.setCount(StreamAdRecyclerAdapter.this.wrappedAdapter.getItemCount());
                int adjustedStartPosition = StreamAdRecyclerAdapter.this.placedAds.getAdjustedPosition(positionStart);
                int diff = StreamAdRecyclerAdapter.this.placedAds.releasePositions();
                StreamAdRecyclerAdapter.this.notifyItemRangeRemoved(adjustedStartPosition, itemCount + diff);
                StreamAdRecyclerAdapter.this.notifyItemRangeChanged(adjustedStartPosition, StreamAdRecyclerAdapter.this.placedAds.getAdjustedCount());
                dispatchUpdatesTo(StreamAdRecyclerAdapter.this.viewPositionTracker.getVisibleRange());
            }
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            dispatchUpdatesTo(StreamAdRecyclerAdapter.this.viewPositionTracker.getVisibleRange());
            if (fromPosition != toPosition) {
                if (itemCount == 1) {
                    StreamAdRecyclerAdapter.this.notifyItemMoved(fromPosition, toPosition);
                } else {
                    StreamAdRecyclerAdapter.this.notifyDataSetChanged();
                }
            }
        }

        @Override // com.avocarrot.sdk.nativead.StreamAdSource.Listener
        public void onAdsAvailable() {
            dispatchUpdatesTo(StreamAdRecyclerAdapter.this.viewPositionTracker.getVisibleRange());
        }

        @Override // com.avocarrot.sdk.nativead.recyclerview.ViewPositionTracker.Listener
        public void onVisibleRangeChanged(@NonNull VisibleRange visibleRange) {
            dispatchUpdatesTo(visibleRange);
        }

        private void dispatchUpdatesTo(@Nullable final VisibleRange visibleRange) {
            if (visibleRange != null) {
                StreamAdRecyclerAdapter.UI_HANDLER.post(new Runnable() { // from class: com.avocarrot.sdk.nativead.recyclerview.StreamAdRecyclerAdapter.UpdateDispatcher.1
                    @Override // java.lang.Runnable
                    public void run() {
                        List<DiffOperation> list = StreamAdRecyclerAdapter.this.placedAds.update(visibleRange);
                        for (DiffOperation diffOperation : list) {
                            diffOperation.dispatchUpdatesTo(StreamAdRecyclerAdapter.this);
                        }
                    }
                });
            }
        }
    }
}
