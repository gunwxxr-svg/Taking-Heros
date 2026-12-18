package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class ListNativeAdView extends NativeAdView {

    @NonNull
    public static final NativeAdView.Builder BUILDER = null;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><clinit>()V");
            safedk_ListNativeAdView_clinit_484e7beff66b5a6014c84c9b025070dd();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ListNativeAdView(@NonNull Context context) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ListNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ListNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // com.avocarrot.sdk.nativead.NativeAdView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static void safedk_ListNativeAdView_clinit_484e7beff66b5a6014c84c9b025070dd() {
        BUILDER = new NativeAdView.Builder() { // from class: com.avocarrot.sdk.nativead.ListNativeAdView.1
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Builder
            @NonNull
            public ListNativeAdView createAdView(@NonNull Context context, @Nullable ViewGroup parent) {
                ListNativeAdView adView = (ListNativeAdView) LayoutInflater.from(context).inflate(R.layout.avo_nativead_list, parent, false);
                adView.setIconView(R.id.native_ad_icon);
                adView.setTextView(R.id.native_ad_text);
                adView.setTitleView(R.id.native_ad_title);
                adView.setCallToActionView(R.id.native_ad_call_to_action);
                adView.setStarRatingView(R.id.native_ad_star_rating);
                adView.setAdChoiceContainerView(R.id.native_ad_choices_container);
                adView.setAdChoiceIconView(R.id.native_ad_choices_icon);
                adView.setAdAttributionView(R.id.native_ad_attribution);
                return adView;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ListNativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ListNativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ListNativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/ListNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }
}
