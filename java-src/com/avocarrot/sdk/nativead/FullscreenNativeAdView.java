package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.support.annotation.IdRes;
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
public class FullscreenNativeAdView extends NativeAdView {

    @NonNull
    public static final NativeAdView.Builder BUILDER = null;

    @Nullable
    View closeBtn;

    @Nullable
    View.OnClickListener onCloseBtnListener;

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><clinit>()V");
            safedk_FullscreenNativeAdView_clinit_060661b2deb5b5f823e9f59fc26be735();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FullscreenNativeAdView(@NonNull Context context) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FullscreenNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FullscreenNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // com.avocarrot.sdk.nativead.NativeAdView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setCloseBtn(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;->setCloseBtn(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;->setCloseBtn(I)V");
            safedk_FullscreenNativeAdView_setCloseBtn_a637bccf392e4864e83f738cde2433ef(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;->setCloseBtn(I)V");
        }
    }

    void setCloseBtnListener(@NonNull View.OnClickListener onCloseBtnListener) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;->setCloseBtnListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;->setCloseBtnListener(Landroid/view/View$OnClickListener;)V");
            safedk_FullscreenNativeAdView_setCloseBtnListener_ac0d9fc4e8785f9ea57729b9ff89b367(onCloseBtnListener);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;->setCloseBtnListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    static void safedk_FullscreenNativeAdView_clinit_060661b2deb5b5f823e9f59fc26be735() {
        BUILDER = new NativeAdView.Builder() { // from class: com.avocarrot.sdk.nativead.FullscreenNativeAdView.1
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Builder
            @NonNull
            public FullscreenNativeAdView createAdView(@NonNull Context context, @Nullable ViewGroup parent) {
                FullscreenNativeAdView adView = (FullscreenNativeAdView) LayoutInflater.from(context).inflate(R.layout.avo_nativead_fullscreen, parent, false);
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
                adView.setCloseBtn(R.id.native_ad_self_close);
                return adView;
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FullscreenNativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FullscreenNativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FullscreenNativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/FullscreenNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    public void safedk_FullscreenNativeAdView_setCloseBtn_a637bccf392e4864e83f738cde2433ef(int p0) {
        this.closeBtn = findViewById(p0);
        if (this.closeBtn != null) {
            this.closeBtn.setOnClickListener(this.onCloseBtnListener);
        }
    }

    void safedk_FullscreenNativeAdView_setCloseBtnListener_ac0d9fc4e8785f9ea57729b9ff89b367(View.OnClickListener p0) {
        this.onCloseBtnListener = p0;
        if (this.closeBtn != null) {
            this.closeBtn.setOnClickListener(p0);
        }
    }
}
