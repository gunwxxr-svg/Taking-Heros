package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.avocarrot.sdk.nativead.vast.NativeVastPlayerView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class GridNativeAdView extends NativeAdView {

    @NonNull
    public static final NativeAdView.Builder BUILDER = null;
    public static final int MIN_CELL_SIZE_IN_DP = 160;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><clinit>()V");
            safedk_GridNativeAdView_clinit_00d9f858b57c870425aaeae3b61a1256();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GridNativeAdView(@NonNull Context context) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GridNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GridNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void measureChildrenWithSpec(int spec) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;->measureChildrenWithSpec(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/GridNativeAdView;->measureChildrenWithSpec(I)V");
            safedk_GridNativeAdView_measureChildrenWithSpec_3b901aba6b0f2c30eb6bdaa7e711e283(spec);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/GridNativeAdView;->measureChildrenWithSpec(I)V");
        }
    }

    @Override // com.avocarrot.sdk.nativead.NativeAdView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/GridNativeAdView;->onMeasure(II)V");
            safedk_GridNativeAdView_onMeasure_388090d53934fa4cd033fc8216df0004(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/GridNativeAdView;->onMeasure(II)V");
        }
    }

    static void safedk_GridNativeAdView_clinit_00d9f858b57c870425aaeae3b61a1256() {
        BUILDER = new NativeAdView.Builder() { // from class: com.avocarrot.sdk.nativead.GridNativeAdView.1
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Builder
            @NonNull
            public GridNativeAdView createAdView(@NonNull Context context, @Nullable ViewGroup parent) {
                GridNativeAdView adView = (GridNativeAdView) LayoutInflater.from(context).inflate(R.layout.avo_nativead_grid, parent, false);
                adView.setMediaContainerView(R.id.native_ad_media_container);
                adView.setTitleView(R.id.native_ad_title);
                adView.setCallToActionView(R.id.native_ad_call_to_action);
                adView.setAdChoiceContainerView(R.id.native_ad_choices_container);
                adView.setAdChoiceIconView(R.id.native_ad_choices_icon);
                adView.setAdAttributionView(R.id.native_ad_attribution);
                ImageView adImage = (ImageView) adView.findViewById(R.id.native_ad_image);
                adImage.setAdjustViewBounds(false);
                adView.setCoverImageView(adImage);
                if (parent != null) {
                    float density = parent.getResources().getDisplayMetrics().density;
                    int sizeInPx = Math.min(parent.getMeasuredWidth(), parent.getMeasuredHeight()) / 2;
                    int minSizeInPx = (int) (160.0f * density);
                    if (sizeInPx < minSizeInPx) {
                        com.avocarrot.sdk.logger.Logger.warn("Your grid cell is too small for this template. Size will be set to minimal appropriate.", new String[0]);
                        sizeInPx = minSizeInPx;
                    }
                    ViewGroup.LayoutParams layoutParams = adView.getLayoutParams();
                    layoutParams.width = sizeInPx;
                    layoutParams.height = sizeInPx;
                    adView.setLayoutParams(layoutParams);
                }
                return adView;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GridNativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GridNativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GridNativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/GridNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    protected void safedk_GridNativeAdView_onMeasure_388090d53934fa4cd033fc8216df0004(int p0, int p1) {
        int parentWidth = View.MeasureSpec.getSize(p0);
        int parentHeight = View.MeasureSpec.getSize(p1);
        int size = parentWidth > parentHeight ? parentWidth : parentHeight;
        if (size > 0) {
            getLayoutParams().height = size;
            getLayoutParams().width = size;
            setMeasuredDimension(size, size);
            int spec = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
            measureChildrenWithSpec(spec);
            super.onMeasure(spec, spec);
            return;
        }
        super.onMeasure(p0, p1);
    }

    private void safedk_GridNativeAdView_measureChildrenWithSpec_3b901aba6b0f2c30eb6bdaa7e711e283(int p0) {
        NativeVastPlayerView vastView;
        for (int i = 0; i < getChildCount(); i++) {
            View childView = getChildAt(i);
            childView.measure(p0, p0);
        }
        ViewGroup mediaView = getMediaContainerView();
        if (mediaView != null && (vastView = (NativeVastPlayerView) mediaView.findViewById(R.id.avo_nativead_vast_player_view)) != null) {
            vastView.measure(p0, p0);
        }
    }
}
