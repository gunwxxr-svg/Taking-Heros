package com.avocarrot.sdk.nativead.json2view;

import android.content.Context;
import android.support.annotation.Keep;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;
import com.avocarrot.sdk.json2view.DynamicLayoutTemplate;
import com.avocarrot.sdk.nativead.NativeAdView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class DynamicNativeAdView extends NativeAdView {

    @NonNull
    public static final NativeAdView.Builder BUILDER = null;

    @Nullable
    private ViewGroup parent;

    /* JADX INFO: loaded from: classes.dex */
    private static class DynamicViewItems {

        @DynamicViewId(id = "native_ad_attribution")
        @Nullable
        public TextView adAttributionView;

        @DynamicViewId(id = "native_ad_choices_container")
        @Nullable
        public ViewGroup adChoiceContainerView;

        @DynamicViewId(id = "native_ad_choices_icon")
        @Nullable
        public ImageView adChoiceIconView;

        @DynamicViewId(id = "native_ad_call_to_action")
        @Nullable
        public TextView callToActionView;

        @DynamicViewId(id = "native_ad_image")
        @Nullable
        public ImageView coverImageView;

        @DynamicViewId(id = "native_ad_icon")
        @Nullable
        public ImageView iconView;

        @DynamicViewId(id = "native_ad_media_container")
        @Nullable
        public ViewGroup mediaContainerView;

        @DynamicViewId(id = "native_ad_star_rating")
        @Nullable
        public RatingBar starRatingView;

        @DynamicViewId(id = "native_ad_text")
        @Nullable
        public TextView textView;

        @DynamicViewId(id = "native_ad_title")
        @Nullable
        public TextView titleView;
    }

    static {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><clinit>()V");
            safedk_DynamicNativeAdView_clinit_563885f34165857d87f875ebd3481bde();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DynamicNativeAdView(@NonNull Context context) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DynamicNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DynamicNativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DynamicNativeAdView(@NonNull Context context, @Nullable ViewGroup parent) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, parent, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;)V");
    }

    private void inflate(@NonNull Context context, @NonNull JSONObject templateJson) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;->inflate(Landroid/content/Context;Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;->inflate(Landroid/content/Context;Lorg/json/JSONObject;)V");
            safedk_DynamicNativeAdView_inflate_5ccd61b57df4d2060246de5f771f9800(context, templateJson);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;->inflate(Landroid/content/Context;Lorg/json/JSONObject;)V");
        }
    }

    public void inflate(@NonNull Context context, @NonNull DynamicLayoutTemplate template) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;->inflate(Landroid/content/Context;Lcom/avocarrot/sdk/json2view/DynamicLayoutTemplate;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;->inflate(Landroid/content/Context;Lcom/avocarrot/sdk/json2view/DynamicLayoutTemplate;)V");
            safedk_DynamicNativeAdView_inflate_25cbf42535aff237ff9d68c2592547cd(context, template);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;->inflate(Landroid/content/Context;Lcom/avocarrot/sdk/json2view/DynamicLayoutTemplate;)V");
        }
    }

    @Override // com.avocarrot.sdk.nativead.NativeAdView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static void safedk_DynamicNativeAdView_clinit_563885f34165857d87f875ebd3481bde() {
        BUILDER = new NativeAdView.Builder() { // from class: com.avocarrot.sdk.nativead.json2view.DynamicNativeAdView.1
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Builder
            @NonNull
            public NativeAdView createAdView(@NonNull Context context, @Nullable ViewGroup parent) {
                return new DynamicNativeAdView(context, parent);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DynamicNativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DynamicNativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DynamicNativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DynamicNativeAdView(Context p1, ViewGroup p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/json2view/DynamicNativeAdView;-><init>(Landroid/content/Context;Landroid/view/ViewGroup;)V")) {
        } else {
            super(p1);
            this.parent = p2;
        }
    }

    public void safedk_DynamicNativeAdView_inflate_25cbf42535aff237ff9d68c2592547cd(Context p0, DynamicLayoutTemplate p1) {
        JSONObject templateJson = p1.getLayout(p0.getResources().getConfiguration().orientation);
        if (templateJson == null) {
            com.avocarrot.sdk.logger.Logger.error("No template found for DynamicNativeAdView", new String[0]);
        } else {
            inflate(p0, templateJson);
        }
    }

    private void safedk_DynamicNativeAdView_inflate_5ccd61b57df4d2060246de5f771f9800(Context p0, JSONObject p1) {
        View view = DynamicView.createView(p0, p1, this.parent, DynamicViewItems.class);
        if (!(view instanceof NativeAdView) || !(view.getTag() instanceof DynamicViewItems)) {
            com.avocarrot.sdk.logger.Logger.error("Fail to create DynamicNativeView", new String[0]);
            return;
        }
        NativeAdView nativeAdView = (NativeAdView) view;
        setLayoutParams(nativeAdView.getLayoutParams());
        int count = nativeAdView.getChildCount();
        for (int i = 0; i < count; i++) {
            View childView = nativeAdView.getChildAt(i);
            if (childView != null) {
                nativeAdView.removeView(childView);
                if (childView != null) {
                    addView(childView);
                }
            }
        }
        DynamicViewItems items = (DynamicViewItems) view.getTag();
        setIconView(items.iconView);
        setMediaContainerView(items.mediaContainerView);
        setCoverImageView(items.coverImageView);
        setTextView(items.textView);
        setTitleView(items.titleView);
        setCallToActionView(items.callToActionView);
        setStarRatingView(items.starRatingView);
        setAdChoiceContainerView(items.adChoiceContainerView);
        setAdChoiceIconView(items.adChoiceIconView);
        setAdAttributionView(items.adAttributionView);
    }
}
