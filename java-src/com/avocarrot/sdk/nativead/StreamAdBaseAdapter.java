package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresPermission;
import android.support.annotation.UiThread;
import android.support.annotation.VisibleForTesting;
import android.text.TextUtils;
import android.util.Log;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.avocarrot.sdk.base.AdUnitStorage;
import com.avocarrot.sdk.consts.AdType;
import com.avocarrot.sdk.mediation.StandaloneVisibilityChecker;
import com.avocarrot.sdk.mediation.VisibilityOptions;
import com.avocarrot.sdk.mediation.VisibilityTracker;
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
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class StreamAdBaseAdapter extends PlacedBaseAdapter implements Loader.Callback {

    @NonNull
    private static final StandaloneVisibilityChecker VISIBILITY_CHECKER = null;

    @NonNull
    private static final VisibilityOptions VISIBILITY_OPTIONS = null;

    @Nullable
    private final NativeAdView.Attributes adViewAttributes;

    @NonNull
    private final NativeAdView.Builder adViewBuilder;

    @Nullable
    private StreamNativeAdCallback callback;

    @NonNull
    private final Context context;

    @NonNull
    private final DataSetObservable dataSetObservable;

    @NonNull
    private final Loader.Loadable loadable;

    @Nullable
    private Loader loader;

    @NonNull
    private final StreamAdPlacement placementAd;

    @NonNull
    private final WeakHashMap<View, Integer> viewPositions;

    @NonNull
    private final VisibilityTracker visibilityTracker;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/StreamAdBaseAdapter;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/StreamAdBaseAdapter;-><clinit>()V");
            safedk_StreamAdBaseAdapter_clinit_0b873703a8f41740338463edc24b69c2();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/StreamAdBaseAdapter;-><clinit>()V");
        }
    }

    static void safedk_StreamAdBaseAdapter_clinit_0b873703a8f41740338463edc24b69c2() {
        VISIBILITY_OPTIONS = new VisibilityOptions(1);
        VISIBILITY_CHECKER = new StandaloneVisibilityChecker();
    }

    @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
    protected StreamAdBaseAdapter(@NonNull Context context, @NonNull BaseAdapter adapter, @NonNull String adUnitId, @NonNull NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes, @Nullable StreamNativeAdCallback adCallback, @Nullable NativeAdConfig nativeAdConfig) {
        this(context, adapter, adUnitId, adViewBuilder, adViewAttributes, VisibilityTracker.build(context), new StreamAdPlacement(StreamAdSource.getInstance(context, adUnitId), adCallback, adViewBuilder == DynamicNativeAdView.BUILDER, nativeAdConfig), adCallback);
    }

    @VisibleForTesting
    StreamAdBaseAdapter(@NonNull Context context, @NonNull BaseAdapter adapter, @NonNull String adUnitId, @NonNull NativeAdView.Builder adViewBuilder, @Nullable NativeAdView.Attributes adViewAttributes, @NonNull VisibilityTracker visibilityTracker, @NonNull StreamAdPlacement placementAd, @Nullable StreamNativeAdCallback callback) {
        super(adapter);
        this.dataSetObservable = new DataSetObservable();
        this.context = context;
        this.adViewBuilder = adViewBuilder;
        this.adViewAttributes = adViewAttributes;
        this.visibilityTracker = visibilityTracker;
        this.placementAd = placementAd;
        this.callback = callback;
        this.viewPositions = new WeakHashMap<>();
        AdUnitStorage adUnitStorage = AdUnitStorage.getInstance(adUnitId, AdType.NATIVE);
        this.loadable = new StreamAdSettingsLoadable(context, adUnitStorage, new HandshakeCall(adUnitId, NativeMediationAdapterRegistry.getAvailableAdapters(), AdType.NATIVE, adUnitStorage, new HttpClient()));
        visibilityTracker.setListener(new VisibilityTracker.Listener() { // from class: com.avocarrot.sdk.nativead.StreamAdBaseAdapter.1
            public void onVisibilityChanged(@NonNull List<View> visibleViews, @NonNull List<View> invisibleViews) {
                StreamAdBaseAdapter.this.handleVisibilityChange(visibleViews);
            }
        });
        placementAd.setListener(new StreamAdPlacement.Listener() { // from class: com.avocarrot.sdk.nativead.StreamAdBaseAdapter.2
            @Override // com.avocarrot.sdk.nativead.StreamAdPlacement.Listener
            public void onAdSetChanged() {
                StreamAdBaseAdapter.this.dataSetObservable.notifyChanged();
            }
        });
        init();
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
    public void destroy() {
        if (this.loader != null) {
            this.loader.release();
            this.loader = null;
        }
        this.visibilityTracker.destroy();
        this.placementAd.destroy();
    }

    @UiThread
    @RequiresPermission("android.permission.INTERNET")
    public void loadAd() {
        getLoader().startLoading(this.loadable, this);
    }

    public void onLoadCompleted(@NonNull Loader.Loadable loadable) {
        StreamAdSettingsLoadable streamAdSettingsLoadable = (StreamAdSettingsLoadable) loadable;
        this.placementAd.setPositionTranslator(streamAdSettingsLoadable.getStreamAdPositioning());
        this.placementAd.setAdPoolSettings(streamAdSettingsLoadable.getInFeedAdPoolSettings());
        this.placementAd.loadAd();
    }

    public void onLoadCanceled(@NonNull Loader.Loadable loadable) {
    }

    public void onLoadError(@NonNull Loader.Loadable loadable, @NonNull IOException exception) {
        if (exception instanceof ServerException) {
            com.avocarrot.sdk.logger.Logger.error(exception.getMessage(), new String[0]);
        } else {
            com.avocarrot.sdk.logger.Logger.error(exception.getMessage(), exception, new String[0]);
        }
        if (this.callback != null) {
            this.callback.onStreamAdLoadFailed();
        }
    }

    @NonNull
    private Loader getLoader() {
        if (this.loader == null) {
            this.loader = new Loader("Avocarrot_StreamAdAdapter_Loader");
        }
        return this.loader;
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public void registerPlacedDataSetObserver(@NonNull DataSetObserver observer) {
        this.dataSetObservable.registerObserver(observer);
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public void setOriginalCount(int originalCount) {
        this.placementAd.setCount(originalCount);
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public int getAdjustedCount() {
        return this.placementAd.getAdjustedCount();
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public int getOriginalPosition(int position) {
        return this.placementAd.getOriginalPosition(position);
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public boolean isPlacedPosition(int position) {
        return this.placementAd.isPlacedPosition(position);
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    @Nullable
    public Object getPlacedItem(int position) {
        return this.placementAd.getPlacedAd(position);
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public long getPlacedItemId(int position) {
        Object adData = getPlacedItem(position);
        if (adData != null) {
            return -System.identityHashCode(adData);
        }
        return 0L;
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    @Nullable
    public View getPlacedView(int position, @Nullable View convertView, @Nullable ViewGroup parent) {
        NativeAdImpl nativeAd = this.placementAd.getPlacedAd(position);
        if (nativeAd == null) {
            return null;
        }
        NativeAdView nativeAdView = null;
        if (convertView instanceof NativeAdView) {
            nativeAdView = (NativeAdView) convertView;
            if (nativeAd.id.equals(nativeAdView.adId)) {
                return nativeAdView;
            }
        }
        if (nativeAdView == null) {
            nativeAdView = this.adViewBuilder.createAdView(this.context, parent);
            if (this.adViewAttributes != null) {
                nativeAdView.setAttributes(this.adViewAttributes);
            }
        } else {
            clearClickListeners(nativeAdView);
        }
        nativeAd.renderAdView(nativeAdView);
        nativeAdView.adId = nativeAd.id;
        return nativeAdView;
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public void onBindView(@NonNull View resultView, int position) {
        this.viewPositions.put(resultView, Integer.valueOf(position));
        this.visibilityTracker.addView(resultView, VISIBILITY_CHECKER, VISIBILITY_OPTIONS);
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public boolean isViewInstantiated(@Nullable View view) {
        return view instanceof NativeAdView;
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public int getPlacedItemViewType(int position) {
        NativeAdImpl nativeAd = this.placementAd.getPlacedAd(position);
        if (nativeAd == null) {
            return -1;
        }
        return nativeAd.adapterId;
    }

    @Override // com.avocarrot.sdk.nativead.PlacedBaseAdapterDelegate
    public int getPlacedViewTypeCount() {
        return 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleVisibilityChange(@NonNull List<View> visibleViews) {
        int min = Integer.MAX_VALUE;
        int max = 0;
        for (View view : visibleViews) {
            Integer pos = this.viewPositions.get(view);
            if (pos != null) {
                min = Math.min(pos.intValue(), min);
                max = Math.max(pos.intValue(), max);
            }
        }
        this.placementAd.setVisibleRange(min, max + 1);
    }

    public void setStreamNativeAdCallback(@Nullable StreamNativeAdCallback callback) {
        this.callback = callback;
    }

    public void dump() {
        dump(new DumpPrinter(), "  ");
    }

    private void dump(@NonNull Printer pw, @NonNull String prefix) {
        pw.println(prefix + this + " @ " + SystemClock.elapsedRealtime());
        this.visibilityTracker.dump(pw, prefix + "  ");
        this.placementAd.dump(pw, prefix + "  ");
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        @Nullable
        private String adUnitId;

        @Nullable
        private NativeAdView.Attributes adViewAttributes;

        @Nullable
        private NativeAdView.Builder adViewBuilder;

        @Nullable
        private BaseAdapter adapter;

        @Nullable
        private StreamNativeAdCallback callback;

        @Nullable
        private NativeAdConfig.Builder nativeAdConfig;

        @NonNull
        public Builder setAdapter(@Nullable BaseAdapter adapter) {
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
        public Builder setAdViewAttributes(@Nullable NativeAdView.Attributes adViewAttributes) {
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
        public Builder setNativeAdCallback(@Nullable StreamNativeAdCallback callback) {
            this.callback = callback;
            return this;
        }

        @NonNull
        public Builder setNativeAdConfig(@Nullable NativeAdConfig.Builder nativeAdConfig) {
            this.nativeAdConfig = nativeAdConfig;
            return this;
        }

        @NonNull
        @RequiresPermission("android.permission.ACCESS_NETWORK_STATE")
        public StreamAdBaseAdapter build(@NonNull Context context) {
            if (this.adapter == null) {
                throw new IllegalArgumentException("adapter");
            }
            if (TextUtils.isEmpty(this.adUnitId)) {
                throw new IllegalArgumentException("adUnitId");
            }
            if (this.adViewBuilder == null || this.adViewBuilder == FullscreenNativeAdView.BUILDER) {
                throw new IllegalArgumentException("adViewBuilder");
            }
            return new StreamAdBaseAdapter(context, this.adapter, this.adUnitId, this.adViewBuilder, this.adViewAttributes, this.callback, this.nativeAdConfig == null ? null : this.nativeAdConfig.build());
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class DumpPrinter implements Printer {
        private DumpPrinter() {
        }

        @Override // android.util.Printer
        public void println(String x) {
            Log.d("Dump", x);
        }
    }
}
