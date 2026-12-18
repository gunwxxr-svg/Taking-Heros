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
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class FeedNativeAdView extends NativeAdView {

    @NonNull
    public static final NativeAdView.Builder BUILDER = null;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><clinit>()V");
            safedk_FeedNativeAdView_clinit_25d446e52c567cde99bd09cc967dfedc();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedNativeAdView(@NonNull Context context) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FeedNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // com.avocarrot.sdk.nativead.NativeAdView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/FeedNativeAdView;->onMeasure(II)V");
            safedk_FeedNativeAdView_onMeasure_8a3ab4c047789ae3b1a896ab1efd92e9(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FeedNativeAdView;->onMeasure(II)V");
        }
    }

    static void safedk_FeedNativeAdView_clinit_25d446e52c567cde99bd09cc967dfedc() {
        BUILDER = new NativeAdView.Builder() { // from class: com.avocarrot.sdk.nativead.FeedNativeAdView.1
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Builder
            @NonNull
            public FeedNativeAdView createAdView(@NonNull Context context, @Nullable ViewGroup parent) {
                FeedNativeAdView adView = (FeedNativeAdView) LayoutInflater.from(context).inflate(R.layout.avo_nativead_feed, parent, false);
                adView.setIconView(R.id.native_ad_icon);
                adView.setMediaContainerView(R.id.native_ad_media_container);
                adView.setTextView(R.id.native_ad_text);
                adView.setTitleView(R.id.native_ad_title);
                adView.setCallToActionView(R.id.native_ad_call_to_action);
                adView.setStarRatingView(R.id.native_ad_star_rating);
                adView.setAdChoiceContainerView(R.id.native_ad_choices_container);
                adView.setAdChoiceIconView(R.id.native_ad_choices_icon);
                adView.setAdAttributionView(R.id.native_ad_attribution);
                ImageView adImage = (ImageView) adView.findViewById(R.id.native_ad_image);
                adImage.setAdjustViewBounds(true);
                adView.setCoverImageView(adImage);
                return adView;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FeedNativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FeedNativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FeedNativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/FeedNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    protected void safedk_FeedNativeAdView_onMeasure_8a3ab4c047789ae3b1a896ab1efd92e9(int p0, int p1) {
        int parentWidth = View.MeasureSpec.getSize(p0);
        ImageView coverImageView = getCoverImageView();
        if (coverImageView != null && parentWidth > 0) {
            int imageHeight = (int) (0.5625f * parentWidth);
            int imageMaxHeight = coverImageView.getResources().getDimensionPixelSize(R.dimen.avo_nativead_feed_media_max_height);
            if (imageHeight > imageMaxHeight) {
                imageHeight = imageMaxHeight;
            }
            coverImageView.getLayoutParams().width = parentWidth;
            coverImageView.getLayoutParams().height = imageHeight;
            coverImageView.measure(View.MeasureSpec.makeMeasureSpec(parentWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(imageHeight, 1073741824));
        }
        super.onMeasure(p0, p1);
    }
}
