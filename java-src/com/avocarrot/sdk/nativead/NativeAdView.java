package com.avocarrot.sdk.nativead;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.support.annotation.CallSuper;
import android.support.annotation.ColorInt;
import android.support.annotation.DimenRes;
import android.support.annotation.DrawableRes;
import android.support.annotation.IdRes;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.StringRes;
import android.support.annotation.StyleableRes;
import android.support.annotation.VisibleForTesting;
import android.support.v4.view.GravityCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.avocarrot.sdk.internal.listeners.OpenUrlClickListener;
import com.avocarrot.sdk.mediation.Dumpable;
import com.avocarrot.sdk.nativeassets.model.NativeAdData;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class NativeAdView extends FrameLayout implements Dumpable {

    @Nullable
    private TextView adAttributionView;

    @Nullable
    private ViewGroup adChoiceContainerView;

    @Nullable
    private ImageView adChoiceIconView;

    @Nullable
    public String adId;

    @Nullable
    private Attributes attributes;

    @Nullable
    private TextView callToActionView;

    @Nullable
    private ImageView coverImageView;

    @Nullable
    private ImageView iconView;
    private boolean mediaClickable;

    @Nullable
    private ViewGroup mediaContainerView;

    @Nullable
    private RatingBar starRatingView;

    @Nullable
    private TextView textView;

    @Nullable
    private TextView titleView;

    /* JADX INFO: loaded from: classes.dex */
    public interface Builder {
        @NonNull
        NativeAdView createAdView(@NonNull Context context, @Nullable ViewGroup viewGroup);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdView(@NonNull Context context) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    protected static void renderImageView(@Nullable ImageView view, @Nullable NativeAdData.AdData.Image image) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderImageView(Landroid/widget/ImageView;Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData$Image;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderImageView(Landroid/widget/ImageView;Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData$Image;)V");
            safedk_NativeAdView_renderImageView_f01c34fb3a82cede1961949ca0392c68(view, image);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderImageView(Landroid/widget/ImageView;Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData$Image;)V");
        }
    }

    public static void renderRatingBarView(RatingBar view, @Nullable NativeAdData.AdData.Rating starRating) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderRatingBarView(Landroid/widget/RatingBar;Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData$Rating;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderRatingBarView(Landroid/widget/RatingBar;Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData$Rating;)V");
            safedk_NativeAdView_renderRatingBarView_423792ff76015f73c20ed0b662240f68(view, starRating);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderRatingBarView(Landroid/widget/RatingBar;Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData$Rating;)V");
        }
    }

    protected static void renderTextView(@Nullable TextView view, @Nullable CharSequence text) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderTextView(Landroid/widget/TextView;Ljava/lang/CharSequence;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderTextView(Landroid/widget/TextView;Ljava/lang/CharSequence;)V");
            safedk_NativeAdView_renderTextView_f6d438dcf211e8cf9afdeff06467a887(view, text);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderTextView(Landroid/widget/TextView;Ljava/lang/CharSequence;)V");
        }
    }

    public void dump(@NonNull Printer pw, @NonNull String prefix) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->dump(Landroid/util/Printer;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->dump(Landroid/util/Printer;Ljava/lang/String;)V");
            safedk_NativeAdView_dump_95ef6dbba397542c788ed25c92ff84b2(pw, prefix);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->dump(Landroid/util/Printer;Ljava/lang/String;)V");
        }
    }

    @Nullable
    public TextView getAdAttributionView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdAttributionView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdAttributionView()Landroid/widget/TextView;");
        TextView textViewSafedk_NativeAdView_getAdAttributionView_0edb3bb9a0f8f91b089f0518543039a1 = safedk_NativeAdView_getAdAttributionView_0edb3bb9a0f8f91b089f0518543039a1();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdAttributionView()Landroid/widget/TextView;");
        return textViewSafedk_NativeAdView_getAdAttributionView_0edb3bb9a0f8f91b089f0518543039a1;
    }

    @Nullable
    public ViewGroup getAdChoiceContainerView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdChoiceContainerView()Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdChoiceContainerView()Landroid/view/ViewGroup;");
        ViewGroup viewGroupSafedk_NativeAdView_getAdChoiceContainerView_917717fc80a3bb6da529e056529df80f = safedk_NativeAdView_getAdChoiceContainerView_917717fc80a3bb6da529e056529df80f();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdChoiceContainerView()Landroid/view/ViewGroup;");
        return viewGroupSafedk_NativeAdView_getAdChoiceContainerView_917717fc80a3bb6da529e056529df80f;
    }

    @Nullable
    public ImageView getAdChoiceIconView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdChoiceIconView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdChoiceIconView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_NativeAdView_getAdChoiceIconView_e69c5a23013bc3d918386aa8f476abbb = safedk_NativeAdView_getAdChoiceIconView_e69c5a23013bc3d918386aa8f476abbb();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getAdChoiceIconView()Landroid/widget/ImageView;");
        return imageViewSafedk_NativeAdView_getAdChoiceIconView_e69c5a23013bc3d918386aa8f476abbb;
    }

    @Nullable
    public Attributes getAttributes() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getAttributes()Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getAttributes()Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes;");
        Attributes attributesSafedk_NativeAdView_getAttributes_760b1a27f0c0c925fcacdbd6cc3ed48e = safedk_NativeAdView_getAttributes_760b1a27f0c0c925fcacdbd6cc3ed48e();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getAttributes()Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes;");
        return attributesSafedk_NativeAdView_getAttributes_760b1a27f0c0c925fcacdbd6cc3ed48e;
    }

    @Nullable
    public TextView getCallToActionView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getCallToActionView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getCallToActionView()Landroid/widget/TextView;");
        TextView textViewSafedk_NativeAdView_getCallToActionView_c838172e277740d9e63ebddd9f1e1f37 = safedk_NativeAdView_getCallToActionView_c838172e277740d9e63ebddd9f1e1f37();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getCallToActionView()Landroid/widget/TextView;");
        return textViewSafedk_NativeAdView_getCallToActionView_c838172e277740d9e63ebddd9f1e1f37;
    }

    @NonNull
    public List<View> getClickableViews() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getClickableViews()Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getClickableViews()Ljava/util/List;");
        List<View> listSafedk_NativeAdView_getClickableViews_0929d6c0af40b2eca87edc465864c053 = safedk_NativeAdView_getClickableViews_0929d6c0af40b2eca87edc465864c053();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getClickableViews()Ljava/util/List;");
        return listSafedk_NativeAdView_getClickableViews_0929d6c0af40b2eca87edc465864c053;
    }

    @Nullable
    public ImageView getCoverImageView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getCoverImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getCoverImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_NativeAdView_getCoverImageView_0a09b0b99ae364a885a8c6637c9552bd = safedk_NativeAdView_getCoverImageView_0a09b0b99ae364a885a8c6637c9552bd();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getCoverImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_NativeAdView_getCoverImageView_0a09b0b99ae364a885a8c6637c9552bd;
    }

    @Nullable
    public ImageView getIconView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getIconView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getIconView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_NativeAdView_getIconView_dce38e26cec0cb6eb41d8cd17d7f4ec8 = safedk_NativeAdView_getIconView_dce38e26cec0cb6eb41d8cd17d7f4ec8();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getIconView()Landroid/widget/ImageView;");
        return imageViewSafedk_NativeAdView_getIconView_dce38e26cec0cb6eb41d8cd17d7f4ec8;
    }

    @Nullable
    public ViewGroup getMediaContainerView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getMediaContainerView()Landroid/view/ViewGroup;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return (ViewGroup) DexBridge.generateEmptyObject("Landroid/view/ViewGroup;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getMediaContainerView()Landroid/view/ViewGroup;");
        ViewGroup viewGroupSafedk_NativeAdView_getMediaContainerView_c3462d8142f8ad7ea9c35995da5a7d16 = safedk_NativeAdView_getMediaContainerView_c3462d8142f8ad7ea9c35995da5a7d16();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getMediaContainerView()Landroid/view/ViewGroup;");
        return viewGroupSafedk_NativeAdView_getMediaContainerView_c3462d8142f8ad7ea9c35995da5a7d16;
    }

    @Nullable
    public RatingBar getStarRatingView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getStarRatingView()Landroid/widget/RatingBar;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new RatingBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getStarRatingView()Landroid/widget/RatingBar;");
        RatingBar ratingBarSafedk_NativeAdView_getStarRatingView_0aea8fcfbffd179b7c2cc1723e77c5d5 = safedk_NativeAdView_getStarRatingView_0aea8fcfbffd179b7c2cc1723e77c5d5();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getStarRatingView()Landroid/widget/RatingBar;");
        return ratingBarSafedk_NativeAdView_getStarRatingView_0aea8fcfbffd179b7c2cc1723e77c5d5;
    }

    @Nullable
    public TextView getTextView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_NativeAdView_getTextView_a24ed1d661a467fbad94882711f3b788 = safedk_NativeAdView_getTextView_a24ed1d661a467fbad94882711f3b788();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getTextView()Landroid/widget/TextView;");
        return textViewSafedk_NativeAdView_getTextView_a24ed1d661a467fbad94882711f3b788;
    }

    @Nullable
    public TextView getTitleView() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->getTitleView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->getTitleView()Landroid/widget/TextView;");
        TextView textViewSafedk_NativeAdView_getTitleView_1c979420553d606c6f0c52df9f042fc8 = safedk_NativeAdView_getTitleView_1c979420553d606c6f0c52df9f042fc8();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->getTitleView()Landroid/widget/TextView;");
        return textViewSafedk_NativeAdView_getTitleView_1c979420553d606c6f0c52df9f042fc8;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void renderAdData(@NonNull NativeAdData.AdData adData) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;)V");
            safedk_NativeAdView_renderAdData_87194e5ea95b66667f0b30346d986b56(adData);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;)V");
        }
    }

    public void renderAdData(@NonNull NativeAdData.AdData adData, @Nullable View adChoiceView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;)V");
            safedk_NativeAdView_renderAdData_4f7703613ec9a7f0c804a7962fa35612(adData, adChoiceView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;)V");
        }
    }

    public void renderAdData(@NonNull NativeAdData.AdData adData, @Nullable View adChoiceView, @Nullable View mediaView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;Landroid/view/View;)V");
            safedk_NativeAdView_renderAdData_ce55060a8bcb2c4a813c7fc3082112cd(adData, adChoiceView, mediaView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;Landroid/view/View;)V");
        }
    }

    public void renderAdData(@NonNull NativeAdData.AdData adData, @Nullable View adChoiceView, @Nullable MediaParams mediaParams) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;Lcom/avocarrot/sdk/nativead/NativeAdView$MediaParams;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;Lcom/avocarrot/sdk/nativead/NativeAdView$MediaParams;)V");
            safedk_NativeAdView_renderAdData_69222b021289a8475d8bf7d065b7c300(adData, adChoiceView, mediaParams);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Landroid/view/View;Lcom/avocarrot/sdk/nativead/NativeAdView$MediaParams;)V");
        }
    }

    public void renderAdData(@NonNull NativeAdData.AdData adData, boolean mediaClickable) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Z)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Z)V");
            safedk_NativeAdView_renderAdData_b6e8bf38f20aad256e977084ccb685c6(adData, mediaClickable);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->renderAdData(Lcom/avocarrot/sdk/nativeassets/model/NativeAdData$AdData;Z)V");
        }
    }

    public void setAdAttributionView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdAttributionView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdAttributionView(I)V");
            safedk_NativeAdView_setAdAttributionView_29bf9ef3cfd4ef1e3db88d1dfa1d4d7c(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdAttributionView(I)V");
        }
    }

    public void setAdAttributionView(@Nullable TextView adAttributionView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdAttributionView(Landroid/widget/TextView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdAttributionView(Landroid/widget/TextView;)V");
            safedk_NativeAdView_setAdAttributionView_a557c3a6233c43c3cefad94e90bc918b(adAttributionView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdAttributionView(Landroid/widget/TextView;)V");
        }
    }

    public void setAdChoiceContainerView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceContainerView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceContainerView(I)V");
            safedk_NativeAdView_setAdChoiceContainerView_bc650f6d5c87c1081b063c3cb2284266(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceContainerView(I)V");
        }
    }

    public void setAdChoiceContainerView(@Nullable ViewGroup adChoiceContainerView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceContainerView(Landroid/view/ViewGroup;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceContainerView(Landroid/view/ViewGroup;)V");
            safedk_NativeAdView_setAdChoiceContainerView_d0b9fe149dd77abeddf722ef8fd51acd(adChoiceContainerView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceContainerView(Landroid/view/ViewGroup;)V");
        }
    }

    public void setAdChoiceIconView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceIconView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceIconView(I)V");
            safedk_NativeAdView_setAdChoiceIconView_fbce5e7356f7c31c20897c86f724e149(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceIconView(I)V");
        }
    }

    public void setAdChoiceIconView(@Nullable ImageView adChoiceIconView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceIconView(Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceIconView(Landroid/widget/ImageView;)V");
            safedk_NativeAdView_setAdChoiceIconView_ab09ba4852d8cf0e369e2c62db847ceb(adChoiceIconView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setAdChoiceIconView(Landroid/widget/ImageView;)V");
        }
    }

    public void setAttributes(@Nullable Attributes attributes) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setAttributes(Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setAttributes(Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes;)V");
            safedk_NativeAdView_setAttributes_8a159799050c783e3077fbc0adfe4af6(attributes);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setAttributes(Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes;)V");
        }
    }

    public void setCallToActionView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setCallToActionView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setCallToActionView(I)V");
            safedk_NativeAdView_setCallToActionView_d3c7f8d8af51f0b6e829912ca416f2bd(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setCallToActionView(I)V");
        }
    }

    public void setCallToActionView(@Nullable TextView callToActionView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setCallToActionView(Landroid/widget/TextView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setCallToActionView(Landroid/widget/TextView;)V");
            safedk_NativeAdView_setCallToActionView_2a4730efd5f5d7d55042c8f6ebc08630(callToActionView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setCallToActionView(Landroid/widget/TextView;)V");
        }
    }

    public void setCoverImageView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setCoverImageView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setCoverImageView(I)V");
            safedk_NativeAdView_setCoverImageView_e6efe55931e79198215b85bc4b7ef146(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setCoverImageView(I)V");
        }
    }

    public void setCoverImageView(@Nullable ImageView coverImageView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setCoverImageView(Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setCoverImageView(Landroid/widget/ImageView;)V");
            safedk_NativeAdView_setCoverImageView_395fe262d07d84c7b121230ed74cedb8(coverImageView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setCoverImageView(Landroid/widget/ImageView;)V");
        }
    }

    public void setIconView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setIconView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setIconView(I)V");
            safedk_NativeAdView_setIconView_3528c5583dde130a1ccf2015196ad93e(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setIconView(I)V");
        }
    }

    public void setIconView(@Nullable ImageView iconView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setIconView(Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setIconView(Landroid/widget/ImageView;)V");
            safedk_NativeAdView_setIconView_64e2fd9e2535fde06e747d22d4fd563b(iconView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setIconView(Landroid/widget/ImageView;)V");
        }
    }

    public void setMediaContainerView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setMediaContainerView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setMediaContainerView(I)V");
            safedk_NativeAdView_setMediaContainerView_dae1e4c6d0cf6437a4ccb0c76adc375d(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setMediaContainerView(I)V");
        }
    }

    public void setMediaContainerView(@Nullable ViewGroup mediaContainerView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setMediaContainerView(Landroid/view/ViewGroup;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setMediaContainerView(Landroid/view/ViewGroup;)V");
            safedk_NativeAdView_setMediaContainerView_d5559b462e00f16a612c56fa2b4caa00(mediaContainerView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setMediaContainerView(Landroid/view/ViewGroup;)V");
        }
    }

    public void setStarRatingView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setStarRatingView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setStarRatingView(I)V");
            safedk_NativeAdView_setStarRatingView_5abc6688a2404a4f5d17fef48eebbe54(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setStarRatingView(I)V");
        }
    }

    public void setStarRatingView(@Nullable RatingBar starRatingView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setStarRatingView(Landroid/widget/RatingBar;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setStarRatingView(Landroid/widget/RatingBar;)V");
            safedk_NativeAdView_setStarRatingView_9c369c70c053536e2342980e0782f077(starRatingView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setStarRatingView(Landroid/widget/RatingBar;)V");
        }
    }

    public void setTextView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setTextView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setTextView(I)V");
            safedk_NativeAdView_setTextView_2f7e7b3e96f33aaae0849d310744db4f(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setTextView(I)V");
        }
    }

    public void setTextView(@Nullable TextView textView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setTextView(Landroid/widget/TextView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setTextView(Landroid/widget/TextView;)V");
            safedk_NativeAdView_setTextView_5b567579c9bdecf8ca08a079fa7b1d3c(textView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setTextView(Landroid/widget/TextView;)V");
        }
    }

    public void setTitleView(@IdRes int id) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setTitleView(I)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setTitleView(I)V");
            safedk_NativeAdView_setTitleView_181fab0455f4d4a518c178ebb0baf5ab(id);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setTitleView(I)V");
        }
    }

    public void setTitleView(@Nullable TextView titleView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->setTitleView(Landroid/widget/TextView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->setTitleView(Landroid/widget/TextView;)V");
            safedk_NativeAdView_setTitleView_b2acfc74163019de828b98ece667f43b(titleView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->setTitleView(Landroid/widget/TextView;)V");
        }
    }

    @Override // android.view.View
    @NonNull
    public String toString() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;->toString()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            super.toString();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView;->toString()Ljava/lang/String;");
        String strSafedk_NativeAdView_toString_005c8a7e2729c6b79eb8e52adc4ac5fd = safedk_NativeAdView_toString_005c8a7e2729c6b79eb8e52adc4ac5fd();
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView;->toString()Ljava/lang/String;");
        return strSafedk_NativeAdView_toString_005c8a7e2729c6b79eb8e52adc4ac5fd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            this.attributes = new Attributes(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/NativeAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            this.attributes = new Attributes(p1, p2);
        }
    }

    protected static void safedk_NativeAdView_renderImageView_f01c34fb3a82cede1961949ca0392c68(ImageView p0, NativeAdData.AdData.Image p1) {
        if (p0 != null) {
            if (p1 != null) {
                p0.setVisibility(0);
                if (p1.sizePixels != null) {
                    p0.setMaxWidth(p1.sizePixels.width);
                    p0.setMaxHeight(p1.sizePixels.height);
                }
                p0.setImageDrawable(p1.drawable);
                return;
            }
            p0.setImageDrawable(null);
            p0.setVisibility(8);
        }
    }

    protected static void safedk_NativeAdView_renderTextView_f6d438dcf211e8cf9afdeff06467a887(TextView p0, CharSequence p1) {
        if (p0 != null) {
            p0.setText(p1);
            p0.setVisibility(TextUtils.isEmpty(p1) ? 8 : 0);
        }
    }

    public static void safedk_NativeAdView_renderRatingBarView_423792ff76015f73c20ed0b662240f68(RatingBar p0, NativeAdData.AdData.Rating p1) {
        if (p0 != null) {
            p0.setStepSize(0.1f);
            p0.setIsIndicator(true);
            if (p1 != null) {
                p0.setNumStars((int) p1.scale);
                p0.setRating((float) p1.value);
                p0.setVisibility(0);
                return;
            }
            p0.setVisibility(8);
        }
    }

    @Nullable
    public Attributes safedk_NativeAdView_getAttributes_760b1a27f0c0c925fcacdbd6cc3ed48e() {
        return this.attributes;
    }

    public void safedk_NativeAdView_setAttributes_8a159799050c783e3077fbc0adfe4af6(Attributes p0) {
        if (p0 != null) {
            if (this.attributes == null) {
                this.attributes = p0;
            } else {
                this.attributes.setAttributes(p0);
            }
        }
    }

    @Nullable
    public ImageView safedk_NativeAdView_getIconView_dce38e26cec0cb6eb41d8cd17d7f4ec8() {
        return this.iconView;
    }

    public void safedk_NativeAdView_setIconView_64e2fd9e2535fde06e747d22d4fd563b(ImageView p0) {
        this.iconView = p0;
    }

    public void safedk_NativeAdView_setIconView_3528c5583dde130a1ccf2015196ad93e(int p0) {
        this.iconView = (ImageView) findViewById(p0);
    }

    @Nullable
    public ImageView safedk_NativeAdView_getCoverImageView_0a09b0b99ae364a885a8c6637c9552bd() {
        return this.coverImageView;
    }

    public void safedk_NativeAdView_setCoverImageView_395fe262d07d84c7b121230ed74cedb8(ImageView p0) {
        this.coverImageView = p0;
    }

    public void safedk_NativeAdView_setCoverImageView_e6efe55931e79198215b85bc4b7ef146(int p0) {
        this.coverImageView = (ImageView) findViewById(p0);
    }

    @Nullable
    public ViewGroup safedk_NativeAdView_getMediaContainerView_c3462d8142f8ad7ea9c35995da5a7d16() {
        return this.mediaContainerView;
    }

    public void safedk_NativeAdView_setMediaContainerView_d5559b462e00f16a612c56fa2b4caa00(ViewGroup p0) {
        this.mediaContainerView = p0;
    }

    public void safedk_NativeAdView_setMediaContainerView_dae1e4c6d0cf6437a4ccb0c76adc375d(int p0) {
        this.mediaContainerView = (ViewGroup) findViewById(p0);
    }

    @Nullable
    public TextView safedk_NativeAdView_getTitleView_1c979420553d606c6f0c52df9f042fc8() {
        return this.titleView;
    }

    public void safedk_NativeAdView_setTitleView_b2acfc74163019de828b98ece667f43b(TextView p0) {
        this.titleView = p0;
    }

    public void safedk_NativeAdView_setTitleView_181fab0455f4d4a518c178ebb0baf5ab(int p0) {
        this.titleView = (TextView) findViewById(p0);
    }

    @Nullable
    public TextView safedk_NativeAdView_getTextView_a24ed1d661a467fbad94882711f3b788() {
        return this.textView;
    }

    public void safedk_NativeAdView_setTextView_5b567579c9bdecf8ca08a079fa7b1d3c(TextView p0) {
        this.textView = p0;
    }

    public void safedk_NativeAdView_setTextView_2f7e7b3e96f33aaae0849d310744db4f(int p0) {
        this.textView = (TextView) findViewById(p0);
    }

    @Nullable
    public RatingBar safedk_NativeAdView_getStarRatingView_0aea8fcfbffd179b7c2cc1723e77c5d5() {
        return this.starRatingView;
    }

    public void safedk_NativeAdView_setStarRatingView_9c369c70c053536e2342980e0782f077(RatingBar p0) {
        this.starRatingView = p0;
    }

    public void safedk_NativeAdView_setStarRatingView_5abc6688a2404a4f5d17fef48eebbe54(int p0) {
        this.starRatingView = (RatingBar) findViewById(p0);
    }

    @Nullable
    public TextView safedk_NativeAdView_getCallToActionView_c838172e277740d9e63ebddd9f1e1f37() {
        return this.callToActionView;
    }

    public void safedk_NativeAdView_setCallToActionView_2a4730efd5f5d7d55042c8f6ebc08630(TextView p0) {
        this.callToActionView = p0;
    }

    public void safedk_NativeAdView_setCallToActionView_d3c7f8d8af51f0b6e829912ca416f2bd(int p0) {
        this.callToActionView = (TextView) findViewById(p0);
    }

    @Nullable
    public ViewGroup safedk_NativeAdView_getAdChoiceContainerView_917717fc80a3bb6da529e056529df80f() {
        return this.adChoiceContainerView;
    }

    public void safedk_NativeAdView_setAdChoiceContainerView_bc650f6d5c87c1081b063c3cb2284266(int p0) {
        this.adChoiceContainerView = (ViewGroup) findViewById(p0);
    }

    public void safedk_NativeAdView_setAdChoiceContainerView_d0b9fe149dd77abeddf722ef8fd51acd(ViewGroup p0) {
        this.adChoiceContainerView = p0;
    }

    @Nullable
    public ImageView safedk_NativeAdView_getAdChoiceIconView_e69c5a23013bc3d918386aa8f476abbb() {
        return this.adChoiceIconView;
    }

    public void safedk_NativeAdView_setAdChoiceIconView_ab09ba4852d8cf0e369e2c62db847ceb(ImageView p0) {
        this.adChoiceIconView = p0;
    }

    public void safedk_NativeAdView_setAdChoiceIconView_fbce5e7356f7c31c20897c86f724e149(int p0) {
        this.adChoiceIconView = (ImageView) findViewById(p0);
    }

    @Nullable
    public TextView safedk_NativeAdView_getAdAttributionView_0edb3bb9a0f8f91b089f0518543039a1() {
        return this.adAttributionView;
    }

    public void safedk_NativeAdView_setAdAttributionView_29bf9ef3cfd4ef1e3db88d1dfa1d4d7c(int p0) {
        this.adAttributionView = (TextView) findViewById(p0);
    }

    public void safedk_NativeAdView_setAdAttributionView_a557c3a6233c43c3cefad94e90bc918b(TextView p0) {
        this.adAttributionView = p0;
    }

    public void safedk_NativeAdView_renderAdData_69222b021289a8475d8bf7d065b7c300(NativeAdData.AdData p0, View p1, MediaParams p2) {
        renderAdData(p0, p2 != null && p2.clickable);
        if (this.adChoiceContainerView != null) {
            if (p1 != null) {
                this.adChoiceContainerView.setVisibility(0);
                this.adChoiceContainerView.removeAllViews();
                ViewGroup viewGroup = this.adChoiceContainerView;
                if (p1 != null) {
                    viewGroup.addView(p1);
                }
                if (this.adChoiceIconView != null) {
                    this.adChoiceIconView.setVisibility(8);
                }
            } else {
                this.adChoiceContainerView.setVisibility(8);
                this.adChoiceContainerView.removeAllViews();
            }
        }
        if (this.mediaContainerView != null) {
            if (p2 != null) {
                this.mediaContainerView.setVisibility(0);
                this.mediaContainerView.removeAllViews();
                ViewGroup viewGroup2 = this.mediaContainerView;
                View view = p2.mediaView;
                if (view != null) {
                    viewGroup2.addView(view);
                }
                if (this.coverImageView != null) {
                    this.coverImageView.setImageDrawable(null);
                    this.coverImageView.setVisibility(8);
                    return;
                }
                return;
            }
            this.mediaContainerView.setVisibility(8);
            this.mediaContainerView.removeAllViews();
            renderImageView(this.coverImageView, p0.image);
            return;
        }
        if (p2 != null) {
            com.avocarrot.sdk.logger.Logger.error("Media for native ad loaded, but layout has no media container to show it!", new String[0]);
        }
    }

    public void safedk_NativeAdView_renderAdData_ce55060a8bcb2c4a813c7fc3082112cd(NativeAdData.AdData p0, View p1, View p2) {
        renderAdData(p0, p1, new MediaParams.Builder().setMediaView(p2).build());
    }

    public void safedk_NativeAdView_renderAdData_4f7703613ec9a7f0c804a7962fa35612(NativeAdData.AdData p0, View p1) {
        renderAdData(p0, p1, (MediaParams) null);
    }

    public void safedk_NativeAdView_renderAdData_87194e5ea95b66667f0b30346d986b56(NativeAdData.AdData p0) {
        renderAdData(p0, false);
    }

    public void safedk_NativeAdView_renderAdData_b6e8bf38f20aad256e977084ccb685c6(NativeAdData.AdData p0, boolean p1) {
        String adDataSubString;
        String textDescription;
        this.mediaClickable = p1;
        if (this.attributes != null) {
            this.attributes.apply(this);
        }
        renderImageView(this.iconView, p0.icon);
        renderImageView(this.coverImageView, p0.image);
        if (!TextUtils.isEmpty(p0.text)) {
            String textDescription2 = p0.text;
            if (textDescription2.length() > 100) {
                textDescription = p0.text.substring(0, 100) + "…";
            } else {
                textDescription = p0.text;
            }
            renderTextView(this.textView, textDescription);
        }
        renderTextView(this.titleView, p0.title);
        renderRatingBarView(this.starRatingView, p0.starRating);
        if (this.adChoiceIconView != null) {
            if (p0.adChoice != null) {
                this.adChoiceIconView.setImageDrawable(p0.adChoice.icon.drawable);
                this.adChoiceIconView.setOnClickListener(new OpenUrlClickListener(p0.adChoice.clickUrl));
                this.adChoiceIconView.setVisibility(0);
            } else {
                this.adChoiceIconView.setImageDrawable(null);
                this.adChoiceIconView.setOnClickListener(null);
                this.adChoiceIconView.setVisibility(8);
            }
        }
        if (this.adChoiceContainerView != null) {
            this.adChoiceContainerView.setVisibility(8);
            this.adChoiceContainerView.removeAllViews();
        }
        if (this.mediaContainerView != null) {
            this.mediaContainerView.setVisibility(8);
            this.mediaContainerView.removeAllViews();
        }
        if (this.callToActionView != null) {
            if (!TextUtils.isEmpty(p0.callToAction)) {
                if (p0.callToAction.length() > 25) {
                    adDataSubString = p0.callToAction.substring(0, 25) + "…";
                } else {
                    adDataSubString = p0.callToAction;
                }
                this.callToActionView.setText(adDataSubString);
            } else if (TextUtils.isEmpty(this.callToActionView.getText())) {
                this.callToActionView.setText(R.string.avo_nativead_default_call_to_action_text);
            }
            this.callToActionView.setEllipsize(TextUtils.TruncateAt.END);
            this.callToActionView.setMaxLines(1);
            this.callToActionView.setMaxEms(25);
        }
        if (this.adAttributionView != null) {
            if (TextUtils.isEmpty(this.adAttributionView.getText())) {
                this.adAttributionView.setText(R.string.avo_nativead_default_ad_attribution_text);
            }
            this.adAttributionView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    @NonNull
    public List<View> safedk_NativeAdView_getClickableViews_0929d6c0af40b2eca87edc465864c053() {
        List<View> views = new ArrayList<>();
        if (this.iconView != null) {
            views.add(this.iconView);
        }
        if (this.coverImageView != null) {
            views.add(this.coverImageView);
        }
        if (this.titleView != null) {
            views.add(this.titleView);
        }
        if (this.callToActionView != null) {
            views.add(this.callToActionView);
        }
        if (this.mediaClickable && this.mediaContainerView != null) {
            views.add(this.mediaContainerView);
        }
        return views;
    }

    public void safedk_NativeAdView_dump_95ef6dbba397542c788ed25c92ff84b2(Printer p0, String p1) {
        p0.println(p1 + "NativeAdView (" + toString() + ") {" + Integer.toHexString(System.identityHashCode(this)) + "}");
    }

    @NonNull
    public String safedk_NativeAdView_toString_005c8a7e2729c6b79eb8e52adc4ac5fd() {
        return "adId: " + this.adId;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class MediaParams {
        final boolean clickable;

        @NonNull
        final View mediaView;

        private MediaParams(@NonNull View mediaView, boolean clickable) {
            this.mediaView = mediaView;
            this.clickable = clickable;
        }

        /* JADX INFO: loaded from: classes.dex */
        public static class Builder {
            boolean clickable;

            @Nullable
            View mediaView;

            @NonNull
            public Builder setClickable(boolean clickable) {
                this.clickable = clickable;
                return this;
            }

            @NonNull
            public Builder setMediaView(@Nullable View mediaView) {
                this.mediaView = mediaView;
                return this;
            }

            @Nullable
            public MediaParams build() {
                if (this.mediaView == null) {
                    return null;
                }
                return new MediaParams(this.mediaView, this.clickable);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class Attributes {

        @VisibleForTesting
        @Nullable
        AdAttribution adAttribution;

        @VisibleForTesting
        @Nullable
        CallToAction callToAction;

        @VisibleForTesting
        @Nullable
        CoverImage coverImage;

        @VisibleForTesting
        @Nullable
        Description description;

        @VisibleForTesting
        @Nullable
        Icon icon;

        @VisibleForTesting
        @Nullable
        StarRating starRating;

        @VisibleForTesting
        @Nullable
        Title title;

        /* JADX INFO: loaded from: classes4.dex */
        public interface Setter<T> {
            T set(@NonNull T t);
        }

        public Attributes() {
        }

        public Attributes(@NonNull Context context, @Nullable AttributeSet attrs) {
            SafeTypedArray a = new SafeTypedArray(context.obtainStyledAttributes(attrs, R.styleable.NativeAdView));
            try {
                this.starRating = new StarRating(a);
                this.icon = new Icon(a);
                this.coverImage = new CoverImage(a);
                this.adAttribution = new AdAttribution(a);
                this.title = new Title(a);
                this.description = new Description(a);
                this.callToAction = new CallToAction(a);
            } finally {
                a.recycle();
            }
        }

        @NonNull
        public Attributes setStarRating(@NonNull Setter<StarRating> starRating) {
            if (this.starRating == null) {
                this.starRating = new StarRating();
            }
            starRating.set(this.starRating);
            return this;
        }

        @NonNull
        public Attributes setAdAttribution(@NonNull Setter<AdAttribution> adAttribution) {
            if (this.adAttribution == null) {
                this.adAttribution = new AdAttribution();
            }
            adAttribution.set(this.adAttribution);
            return this;
        }

        @NonNull
        public Attributes setTitle(@NonNull Setter<Title> title) {
            if (this.title == null) {
                this.title = new Title();
            }
            title.set(this.title);
            return this;
        }

        @NonNull
        public Attributes setIcon(@NonNull Setter<Icon> icon) {
            if (this.icon == null) {
                this.icon = new Icon();
            }
            icon.set(this.icon);
            return this;
        }

        @NonNull
        public Attributes setCoverImage(@NonNull Setter<CoverImage> coverImage) {
            if (this.coverImage == null) {
                this.coverImage = new CoverImage();
            }
            coverImage.set(this.coverImage);
            return this;
        }

        @NonNull
        public Attributes setDescription(@NonNull Setter<Description> description) {
            if (this.description == null) {
                this.description = new Description();
            }
            description.set(this.description);
            return this;
        }

        @NonNull
        public Attributes setCallToAction(@NonNull Setter<CallToAction> callToAction) {
            if (this.callToAction == null) {
                this.callToAction = new CallToAction();
            }
            callToAction.set(this.callToAction);
            return this;
        }

        public void apply(@NonNull NativeAdView adView) {
            if (adView.getStarRatingView() != null && this.starRating != null) {
                this.starRating.apply(adView.getStarRatingView());
            }
            if (adView.getAdAttributionView() != null && this.adAttribution != null) {
                this.adAttribution.apply(adView.getAdAttributionView());
            }
            if (adView.getTitleView() != null && this.title != null) {
                this.title.apply(adView.getTitleView());
            }
            if (adView.getIconView() != null && this.icon != null) {
                this.icon.apply(adView.getIconView());
            }
            if (adView.getCoverImageView() != null && this.coverImage != null) {
                this.coverImage.apply(adView.getCoverImageView());
            }
            if (adView.getTextView() != null && this.description != null) {
                this.description.apply(adView.getTextView());
            }
            if (adView.getCallToActionView() != null && this.callToAction != null) {
                this.callToAction.apply(adView.getCallToActionView());
            }
        }

        public void setAttributes(@NonNull Attributes adViewAttributes) {
            if (adViewAttributes.icon != null) {
                if (this.icon == null) {
                    this.icon = new Icon();
                }
                this.icon.setFields(adViewAttributes.icon);
            }
            if (adViewAttributes.coverImage != null) {
                if (this.coverImage == null) {
                    this.coverImage = new CoverImage();
                }
                this.coverImage.setFields(adViewAttributes.coverImage);
            }
            if (adViewAttributes.starRating != null) {
                if (this.starRating == null) {
                    this.starRating = new StarRating();
                }
                this.starRating.setFields(adViewAttributes.starRating);
            }
            if (adViewAttributes.adAttribution != null) {
                if (this.adAttribution == null) {
                    this.adAttribution = new AdAttribution();
                }
                this.adAttribution.setFields(adViewAttributes.adAttribution);
            }
            if (adViewAttributes.title != null) {
                if (this.title == null) {
                    this.title = new Title();
                }
                this.title.setFields(adViewAttributes.title);
            }
            if (adViewAttributes.description != null) {
                if (this.description == null) {
                    this.description = new Description();
                }
                this.description.setFields(adViewAttributes.description);
            }
            if (adViewAttributes.callToAction != null) {
                if (this.callToAction == null) {
                    this.callToAction = new CallToAction();
                }
                this.callToAction.setFields(adViewAttributes.callToAction);
            }
        }

        public static class Icon extends Image<Icon> {

            @Nullable
            protected Integer height;

            @Nullable
            protected Integer width;

            public Icon() {
            }

            public Icon(@Nullable SafeTypedArray a) {
                super(new Margin.Builder().setLeft(Integer.valueOf(R.styleable.NativeAdView_avoIconMarginLeft)).setRight(Integer.valueOf(R.styleable.NativeAdView_avoIconMarginRight)).build(a));
                if (a == null) {
                    return;
                }
                this.width = a.getDimensionPixelSize(Integer.valueOf(R.styleable.NativeAdView_avoIconWidth));
                this.height = a.getDimensionPixelSize(Integer.valueOf(R.styleable.NativeAdView_avoIconHeight));
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Image
            @NonNull
            public Icon self() {
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Image
            protected void apply(@NonNull ImageView view) {
                super.apply(view);
                if (this.width != null || this.height != null) {
                    ViewGroup.LayoutParams params = view.getLayoutParams();
                    if (this.width != null) {
                        params.width = this.width.intValue();
                    }
                    if (this.height != null) {
                        params.height = this.height.intValue();
                    }
                    view.setLayoutParams(params);
                }
            }

            @NonNull
            public Icon setWidth(@Nullable Integer width) {
                this.width = width;
                return this;
            }

            @NonNull
            public Icon setHeight(@Nullable Integer height) {
                this.height = height;
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Image
            public void setFields(@Nullable Icon source) {
                if (source != null) {
                    if (source.width != null) {
                        this.width = source.width;
                    }
                    if (source.height != null) {
                        this.height = source.height;
                    }
                }
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        public static class CoverImage extends Image<CoverImage> {

            @Nullable
            private Integer backgroundColor;

            @Nullable
            private Integer backgroundResource;

            @Nullable
            private Integer position;

            public CoverImage() {
            }

            public CoverImage(@Nullable SafeTypedArray a) {
                super(new Margin.Builder().setLeft(Integer.valueOf(R.styleable.NativeAdView_avoCoverImageMarginLeft)).setRight(Integer.valueOf(R.styleable.NativeAdView_avoCoverImageMarginRight)).setTop(Integer.valueOf(R.styleable.NativeAdView_avoCoverImageMarginTop)).setBottom(Integer.valueOf(R.styleable.NativeAdView_avoCoverImageMarginBottom)).build(a));
                if (a == null) {
                    return;
                }
                this.backgroundColor = a.getColor(R.styleable.NativeAdView_avoCoverImageBackgroundColor);
                this.backgroundResource = a.getResourceId(R.styleable.NativeAdView_avoCoverImageBackgroundResource);
                this.position = a.getPositiveInt(R.styleable.NativeAdView_avoCoverImageAlignment);
            }

            private static void setGravity(@NonNull ViewGroup.LayoutParams params, int gravity) {
                if (params instanceof RelativeLayout.LayoutParams) {
                    ((RelativeLayout.LayoutParams) params).addRule(gravity, -1);
                }
                if (params instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) params).gravity = gravity;
                }
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Image
            @NonNull
            public CoverImage self() {
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Image
            protected void apply(@NonNull ImageView view) {
                super.apply(view);
                if (this.position != null) {
                    ViewGroup.LayoutParams params = view.getLayoutParams();
                    if ((this.position.intValue() & 1) > 0) {
                        setGravity(params, 48);
                    }
                    if ((this.position.intValue() & 2) > 0) {
                        setGravity(params, 80);
                    }
                    if ((this.position.intValue() & 4) > 0) {
                        setGravity(params, GravityCompat.START);
                    }
                    if ((this.position.intValue() & 8) > 0) {
                        setGravity(params, GravityCompat.END);
                    }
                    if ((this.position.intValue() & 16) > 0) {
                        setGravity(params, 17);
                    }
                    if ((this.position.intValue() & 32) > 0) {
                        setGravity(params, 16);
                    }
                    if ((this.position.intValue() & 64) > 0) {
                        setGravity(params, 1);
                    }
                    view.setLayoutParams(params);
                }
                if (this.backgroundColor != null) {
                    view.setBackgroundColor(this.backgroundColor.intValue());
                }
                if (this.backgroundResource != null) {
                    view.setBackgroundResource(this.backgroundResource.intValue());
                }
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Image
            public void setFields(@Nullable CoverImage source) {
                if (source != null) {
                    if (source.backgroundColor != null) {
                        this.backgroundColor = source.backgroundColor;
                    }
                    if (source.backgroundResource != null) {
                        this.backgroundResource = source.backgroundResource;
                    }
                    if (source.position != null) {
                        this.position = source.position;
                    }
                }
            }

            @NonNull
            public CoverImage setBackgroundColor(int backgroundColor) {
                this.backgroundColor = Integer.valueOf(backgroundColor);
                return this;
            }

            @NonNull
            public CoverImage setBackgroundResource(int backgroundResource) {
                this.backgroundResource = Integer.valueOf(backgroundResource);
                return this;
            }

            @NonNull
            public CoverImage setPosition(int position) {
                this.position = Integer.valueOf(position);
                return this;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        public static class StarRating {
            private static final float[] ROUNDED_CORNERS = null;

            @Nullable
            private Drawable drawable;

            @VisibleForTesting
            @Nullable
            Style style;

            static {
                Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes$StarRating;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.avocarrot")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes$StarRating;-><clinit>()V");
                    safedk_NativeAdView$Attributes$StarRating_clinit_4d3f08beec0bc7a5bae1f37565bd04d4();
                    startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes$StarRating;-><clinit>()V");
                }
            }

            static void safedk_NativeAdView$Attributes$StarRating_clinit_4d3f08beec0bc7a5bae1f37565bd04d4() {
                ROUNDED_CORNERS = new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f};
            }

            public StarRating() {
            }

            public StarRating(@Nullable SafeTypedArray a) {
                Integer style;
                if (a != null && (style = a.getPositiveInt(R.styleable.NativeAdView_avoStarRatingStyle)) != null) {
                    switch (style.intValue()) {
                        case 1:
                            this.style = Style.MEDIUM;
                            break;
                        case 2:
                            this.style = Style.LARGE;
                            break;
                        default:
                            this.style = Style.SMALL;
                            break;
                    }
                    this.drawable = buildRatingBarDrawables(a.getResources(), this.style.getIds());
                }
            }

            @NonNull
            private static Drawable buildRatingBarDrawables(@NonNull Resources resources, @DrawableRes int[] resIds) {
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{buildShapeDrawable(resources.getDrawable(resIds[0])), buildClipDrawable(resources.getDrawable(resIds[1])), buildClipDrawable(resources.getDrawable(resIds[2]))});
                layerDrawable.setId(0, android.R.id.secondaryProgress);
                layerDrawable.setId(1, android.R.id.background);
                layerDrawable.setId(2, android.R.id.progress);
                return layerDrawable;
            }

            @Nullable
            private static ClipDrawable buildClipDrawable(@Nullable Drawable drawable) {
                if (drawable == null) {
                    return null;
                }
                return new ClipDrawable(buildShapeDrawable(getBitmap(drawable)), GravityCompat.START, 1);
            }

            @Nullable
            private static ShapeDrawable buildShapeDrawable(@Nullable Drawable drawable) {
                if (drawable == null) {
                    return null;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(ROUNDED_CORNERS, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(getBitmap(drawable), Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                return shapeDrawable;
            }

            @NonNull
            private static ShapeDrawable buildShapeDrawable(@NonNull Bitmap image) {
                ShapeDrawable drawable = new ShapeDrawable(new RoundRectShape(ROUNDED_CORNERS, null, null));
                drawable.getPaint().setShader(new BitmapShader(image, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                return drawable;
            }

            @NonNull
            private static Bitmap getBitmap(@NonNull Drawable drawable) {
                if (drawable instanceof BitmapDrawable) {
                    BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                    if (bitmapDrawable.getBitmap() != null) {
                        return bitmapDrawable.getBitmap();
                    }
                }
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                int width = intrinsicWidth <= 0 ? 1 : intrinsicWidth;
                int height = intrinsicHeight > 0 ? intrinsicHeight : 1;
                Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmap);
                drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                drawable.draw(canvas);
                return bitmap;
            }

            public StarRating setStarRatingStyle(@NonNull Style style) {
                this.style = style;
                return this;
            }

            public void apply(@NonNull RatingBar view) {
                if (this.style != null) {
                    if (this.drawable == null) {
                        this.drawable = buildRatingBarDrawables(view.getResources(), this.style.getIds());
                    }
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    int starSize = this.style.getPixelSize(view.getContext());
                    layoutParams.width = view.getNumStars() * starSize;
                    layoutParams.height = starSize;
                    view.setLayoutParams(layoutParams);
                    view.setProgressDrawable(this.drawable);
                }
            }

            public void setFields(@Nullable StarRating source) {
                if (source != null) {
                    if (source.style != null) {
                        this.style = source.style;
                    }
                    if (source.drawable != null) {
                        this.drawable = source.drawable;
                    }
                }
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX INFO: loaded from: classes2.dex */
            public static final class Style {
                private static final /* synthetic */ Style[] $VALUES = null;
                public static final Style LARGE = null;
                public static final Style MEDIUM = null;
                public static final Style SMALL = null;

                @DimenRes
                private final int dimenId;

                @NonNull
                private final int[] ids;

                static {
                    Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes$StarRating$Style;-><clinit>()V");
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes$StarRating$Style;-><clinit>()V");
                    safedk_NativeAdView$Attributes$StarRating$Style_clinit_1f6ddd02fd280c24cbb80cf09094e07b();
                    startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/NativeAdView$Attributes$StarRating$Style;-><clinit>()V");
                }

                public static Style valueOf(String name) {
                    return (Style) Enum.valueOf(Style.class, name);
                }

                public static Style[] values() {
                    return (Style[]) $VALUES.clone();
                }

                static void safedk_NativeAdView$Attributes$StarRating$Style_clinit_1f6ddd02fd280c24cbb80cf09094e07b() {
                    SMALL = new Style("SMALL", 0, R.dimen.avo_nativead_rating_star_small, R.drawable.avo_nativead_star_empty_10dp, R.drawable.avo_nativead_star_half_fill_10dp, R.drawable.avo_nativead_star_fill_10dp);
                    MEDIUM = new Style("MEDIUM", 1, R.dimen.avo_nativead_rating_star_medium, R.drawable.avo_nativead_star_empty_16dp, R.drawable.avo_nativead_star_half_fill_16dp, R.drawable.avo_nativead_star_fill_16dp);
                    LARGE = new Style("LARGE", 2, R.dimen.avo_nativead_rating_star_large, R.drawable.avo_nativead_star_empty_22dp, R.drawable.avo_nativead_star_half_fill_22dp, R.drawable.avo_nativead_star_fill_22dp);
                    $VALUES = new Style[]{SMALL, MEDIUM, LARGE};
                }

                private Style(@DimenRes String str, @NonNull int i, int dimenId, int... ids) {
                    super(str, i);
                    this.dimenId = dimenId;
                    this.ids = ids;
                }

                @NonNull
                public int[] getIds() {
                    return this.ids;
                }

                public int getPixelSize(@NonNull Context context) {
                    return context.getResources().getDimensionPixelSize(this.dimenId);
                }
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        public static class AdAttribution extends Text<AdAttribution> {

            @Nullable
            private CharSequence defaultText;

            @StringRes
            @Nullable
            private Integer defaultTextResId;

            public AdAttribution() {
            }

            public AdAttribution(@Nullable SafeTypedArray a) {
                super(a, new Text.Indexes().setTypeface(R.styleable.NativeAdView_avoAdAttributionTypeface).setTextSize(R.styleable.NativeAdView_avoAdAttributionTextSize).setTextColor(R.styleable.NativeAdView_avoAdAttributionTextColor));
                if (a == null) {
                    return;
                }
                this.defaultText = a.getText(R.styleable.NativeAdView_avoAdAttributionDefaultText);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            @NonNull
            public AdAttribution self() {
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void apply(@NonNull TextView view) {
                super.apply(view);
                if (TextUtils.isEmpty(view.getText())) {
                    if (this.defaultTextResId != null) {
                        view.setText(this.defaultTextResId.intValue());
                    } else if (this.defaultText != null) {
                        view.setText(this.defaultText);
                    }
                }
            }

            @NonNull
            public AdAttribution setDefaultText(@StringRes int defaultTextResId) {
                this.defaultTextResId = Integer.valueOf(defaultTextResId);
                return this;
            }

            @NonNull
            public AdAttribution setDefaultText(@NonNull CharSequence defaultText) {
                this.defaultText = defaultText;
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void setFields(@Nullable AdAttribution source) {
                if (source != null) {
                    if (source.textColor != null) {
                        this.textColor = source.textColor;
                    }
                    if (source.typeface != null) {
                        this.typeface = source.typeface;
                    }
                    if (source.textSizePixels != null) {
                        this.textSizePixels = source.textSizePixels;
                    }
                    if (source.defaultText != null) {
                        this.defaultText = source.defaultText;
                    }
                    if (source.defaultTextResId != null) {
                        this.defaultTextResId = source.defaultTextResId;
                    }
                }
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        public static class Title extends SizedText<Title> {
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.SizedText, com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public /* bridge */ /* synthetic */ void apply(@NonNull TextView textView) {
                super.apply(textView);
            }

            public Title() {
            }

            public Title(@Nullable SafeTypedArray a) {
                super(a, new SizedText.Indexes().setTypeface(R.styleable.NativeAdView_avoTitleTypeface).setTextSize(R.styleable.NativeAdView_avoTitleTextSize).setTextColor(R.styleable.NativeAdView_avoTitleTextColor).setMaxLengthEms(R.styleable.NativeAdView_avoTitleTextColor));
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            @NonNull
            public Title self() {
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void setFields(@Nullable Title source) {
                if (source != null) {
                    if (source.textColor != null) {
                        this.textColor = source.textColor;
                    }
                    if (source.typeface != null) {
                        this.typeface = source.typeface;
                    }
                    if (source.textSizePixels != null) {
                        this.textSizePixels = source.textSizePixels;
                    }
                }
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        public static class Description extends SizedText<Description> {

            @NonNull
            private final Margin margin;

            public Description() {
                this.margin = new Margin();
            }

            public Description(@Nullable SafeTypedArray a) {
                super(a, new SizedText.Indexes().setTypeface(R.styleable.NativeAdView_avoDescriptionTypeface).setTextSize(R.styleable.NativeAdView_avoDescriptionTextSize).setTextColor(R.styleable.NativeAdView_avoDescriptionTextColor).setMaxLengthEms(R.styleable.NativeAdView_avoDescriptionMaxLengthEms));
                this.margin = new Margin.Builder().setLeft(Integer.valueOf(R.styleable.NativeAdView_avoDescriptionMarginLeft)).setRight(Integer.valueOf(R.styleable.NativeAdView_avoDescriptionMarginRight)).build(a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            @NonNull
            public Description self() {
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void setFields(@Nullable Description source) {
                if (source != null) {
                    if (source.textColor != null) {
                        this.textColor = source.textColor;
                    }
                    if (source.typeface != null) {
                        this.typeface = source.typeface;
                    }
                    if (source.textSizePixels != null) {
                        this.textSizePixels = source.textSizePixels;
                    }
                    if (source.margin.bottom != null) {
                        this.margin.bottom = source.margin.bottom;
                    }
                    if (source.margin.bottom != null) {
                        this.margin.top = source.margin.top;
                    }
                    if (source.margin.right != null) {
                        this.margin.right = source.margin.right;
                    }
                    if (source.margin.left != null) {
                        this.margin.left = source.margin.left;
                    }
                }
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.SizedText, com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void apply(@NonNull TextView view) {
                super.apply(view);
                this.margin.apply(view);
            }

            @NonNull
            public Description setMarginLeft(int marginLeft) {
                this.margin.left = Integer.valueOf(marginLeft);
                return this;
            }

            @NonNull
            public Description setMarginRight(int marginRight) {
                this.margin.right = Integer.valueOf(marginRight);
                return this;
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        public static class CallToAction extends SizedText<CallToAction> {

            @Nullable
            private Integer backgroundColor;

            @Nullable
            private Integer backgroundResource;

            @Nullable
            private CharSequence defaultText;

            @StringRes
            @Nullable
            private Integer defaultTextResId;

            @NonNull
            private final Margin margin;

            public CallToAction() {
                this.margin = new Margin();
            }

            public CallToAction(@Nullable SafeTypedArray a) {
                super(a, new SizedText.Indexes().setTypeface(R.styleable.NativeAdView_avoCallToActionTypeface).setTextSize(R.styleable.NativeAdView_avoCallToActionTextSize).setTextColor(R.styleable.NativeAdView_avoCallToActionTextColor).setMaxLengthEms(R.styleable.NativeAdView_avoCallToActionMaxLengthEms));
                this.margin = new Margin.Builder().setLeft(Integer.valueOf(R.styleable.NativeAdView_avoCallToActionMarginLeft)).setRight(Integer.valueOf(R.styleable.NativeAdView_avoCallToActionMarginRight)).setTop(Integer.valueOf(R.styleable.NativeAdView_avoCallToActionMarginTop)).setBottom(Integer.valueOf(R.styleable.NativeAdView_avoCallToActionMarginBottom)).build(a);
                if (a == null) {
                    return;
                }
                this.backgroundColor = a.getColor(R.styleable.NativeAdView_avoCallToActionBackgroundColor);
                this.backgroundResource = a.getResourceId(R.styleable.NativeAdView_avoCallToActionBackgroundResource);
                this.defaultText = a.getText(R.styleable.NativeAdView_avoCallToActionDefaultText);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            @NonNull
            public CallToAction self() {
                return this;
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void setFields(@Nullable CallToAction source) {
                if (source != null) {
                    if (source.textColor != null) {
                        this.textColor = source.textColor;
                    }
                    if (source.typeface != null) {
                        this.typeface = source.typeface;
                    }
                    if (source.textSizePixels != null) {
                        this.textSizePixels = source.textSizePixels;
                    }
                    if (source.defaultText != null) {
                        this.defaultText = source.defaultText;
                    }
                    if (source.defaultTextResId != null) {
                        this.defaultTextResId = source.defaultTextResId;
                    }
                    if (source.backgroundColor != null) {
                        this.backgroundColor = source.backgroundColor;
                    }
                    if (source.backgroundResource != null) {
                        this.backgroundResource = source.backgroundResource;
                    }
                    if (source.margin.bottom != null) {
                        this.margin.bottom = source.margin.bottom;
                    }
                    if (source.margin.bottom != null) {
                        this.margin.top = source.margin.top;
                    }
                    if (source.margin.right != null) {
                        this.margin.right = source.margin.right;
                    }
                    if (source.margin.left != null) {
                        this.margin.left = source.margin.left;
                    }
                }
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.SizedText, com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void apply(@NonNull TextView view) {
                super.apply(view);
                this.margin.apply(view);
                if (this.backgroundColor != null) {
                    view.setBackgroundColor(this.backgroundColor.intValue());
                }
                if (this.backgroundResource != null) {
                    view.setBackgroundResource(this.backgroundResource.intValue());
                }
                if (TextUtils.isEmpty(view.getText())) {
                    if (this.defaultTextResId != null) {
                        view.setText(this.defaultTextResId.intValue());
                    } else if (this.defaultText != null) {
                        view.setText(this.defaultText);
                    }
                }
            }

            @NonNull
            public CallToAction setBackgroundColor(int backgroundColor) {
                this.backgroundColor = Integer.valueOf(backgroundColor);
                return this;
            }

            @NonNull
            public CallToAction setBackgroundResource(int backgroundResource) {
                this.backgroundResource = Integer.valueOf(backgroundResource);
                return this;
            }

            @NonNull
            public CallToAction setMarginLeft(int marginLeft) {
                this.margin.left = Integer.valueOf(marginLeft);
                return this;
            }

            @NonNull
            public CallToAction setMarginRight(int marginRight) {
                this.margin.right = Integer.valueOf(marginRight);
                return this;
            }

            @NonNull
            public CallToAction setMarginTop(int marginTop) {
                this.margin.top = Integer.valueOf(marginTop);
                return this;
            }

            @NonNull
            public CallToAction setMarginBottom(int marginBottom) {
                this.margin.bottom = Integer.valueOf(marginBottom);
                return this;
            }

            @NonNull
            public CallToAction setMargin(int margin) {
                this.margin.set(Integer.valueOf(margin));
                return this;
            }

            @NonNull
            public CallToAction setDefaultText(@StringRes int defaultTextResId) {
                this.defaultTextResId = Integer.valueOf(defaultTextResId);
                return this;
            }

            @NonNull
            public CallToAction setDefaultText(@NonNull CharSequence defaultText) {
                this.defaultText = defaultText;
                return this;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        protected static abstract class Image<T extends Image<T>> {

            @NonNull
            protected Margin margin;

            @NonNull
            protected abstract T self();

            public abstract void setFields(@Nullable T t);

            protected Image() {
                this.margin = new Margin();
            }

            protected Image(@NonNull Margin margin) {
                this.margin = margin;
            }

            @CallSuper
            protected void apply(@NonNull ImageView view) {
                this.margin.apply(view);
            }

            @NonNull
            public T setMarginLeft(int i) {
                this.margin.left = Integer.valueOf(i);
                return (T) self();
            }

            @NonNull
            public T setMarginRight(int i) {
                this.margin.right = Integer.valueOf(i);
                return (T) self();
            }

            @NonNull
            public T setMarginTop(int i) {
                this.margin.top = Integer.valueOf(i);
                return (T) self();
            }

            @NonNull
            public T setMarginBottom(int i) {
                this.margin.bottom = Integer.valueOf(i);
                return (T) self();
            }

            @NonNull
            public T setMargin(int i) {
                this.margin.set(Integer.valueOf(i));
                return (T) self();
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        protected static abstract class SizedText<T extends SizedText<T>> extends Text<T> {

            @Nullable
            private Integer maxLengthEms;

            protected SizedText() {
            }

            protected SizedText(@Nullable SafeTypedArray a, @NonNull Indexes indexes) {
                super(a, new Text.Indexes().setTypeface(indexes.typeface).setTextSize(indexes.textSize).setTextColor(indexes.textColor));
                if (a == null) {
                    return;
                }
                this.maxLengthEms = a.getPositiveInt(indexes.maxLengthEms);
            }

            @Override // com.avocarrot.sdk.nativead.NativeAdView.Attributes.Text
            public void apply(@NonNull TextView view) {
                super.apply(view);
                if (this.maxLengthEms != null) {
                    view.setMaxEms(this.maxLengthEms.intValue());
                }
            }

            @NonNull
            public T setMaxLengthEms(int maxLengthEms) {
                this.maxLengthEms = Integer.valueOf(maxLengthEms);
                return self();
            }

            /* JADX INFO: loaded from: classes2.dex */
            protected static class Indexes {
                protected int maxLengthEms;
                protected int textColor;
                protected int textSize;
                protected int typeface;

                protected Indexes() {
                }

                @NonNull
                protected Indexes setTypeface(int typeface) {
                    this.typeface = typeface;
                    return this;
                }

                @NonNull
                protected Indexes setTextSize(int textSize) {
                    this.textSize = textSize;
                    return this;
                }

                @NonNull
                protected Indexes setTextColor(int textColor) {
                    this.textColor = textColor;
                    return this;
                }

                @NonNull
                protected Indexes setMaxLengthEms(int maxLengthEms) {
                    this.maxLengthEms = maxLengthEms;
                    return this;
                }
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        protected static abstract class Text<T extends Text<T>> {

            @Nullable
            protected Integer textColor;

            @Nullable
            protected Integer textSizePixels;

            @Nullable
            protected Typeface typeface;

            @NonNull
            abstract T self();

            public abstract void setFields(@Nullable T t);

            protected Text() {
            }

            protected Text(@Nullable SafeTypedArray a, @NonNull Indexes indexes) {
                if (a == null) {
                    return;
                }
                this.typeface = a.getTypeface(indexes.typeface);
                this.textSizePixels = a.getDimensionPixelSize(Integer.valueOf(indexes.textSize));
                this.textColor = a.getColor(indexes.textColor);
            }

            @CallSuper
            public void apply(@NonNull TextView view) {
                if (this.typeface != null) {
                    view.setTypeface(this.typeface);
                }
                if (this.textSizePixels != null && this.textSizePixels.intValue() > 0) {
                    view.setTextSize(0, this.textSizePixels.intValue());
                }
                if (this.textColor != null) {
                    view.setTextColor(this.textColor.intValue());
                }
            }

            @NonNull
            public T setTypeface(@Nullable Typeface typeface) {
                this.typeface = typeface;
                return (T) self();
            }

            @NonNull
            public T setTextSizePixels(int i) {
                this.textSizePixels = Integer.valueOf(i);
                return (T) self();
            }

            @NonNull
            public T setTextColor(@ColorInt int i) {
                this.textColor = Integer.valueOf(i);
                return (T) self();
            }

            /* JADX INFO: loaded from: classes2.dex */
            protected static class Indexes {
                protected int textColor;
                protected int textSize;
                protected int typeface;

                protected Indexes() {
                }

                @NonNull
                protected Indexes setTypeface(int typeface) {
                    this.typeface = typeface;
                    return this;
                }

                @NonNull
                protected Indexes setTextSize(int textSize) {
                    this.textSize = textSize;
                    return this;
                }

                @NonNull
                protected Indexes setTextColor(int textColor) {
                    this.textColor = textColor;
                    return this;
                }
            }
        }

        /* JADX INFO: loaded from: classes4.dex */
        @VisibleForTesting
        static class Margin {

            @VisibleForTesting
            @Nullable
            Integer bottom;

            @VisibleForTesting
            @Nullable
            Integer left;

            @VisibleForTesting
            @Nullable
            Integer right;

            @VisibleForTesting
            @Nullable
            Integer top;

            private Margin() {
            }

            @VisibleForTesting
            Margin(@Nullable Integer left, @Nullable Integer right, @Nullable Integer top, @Nullable Integer bottom) {
                this.left = left;
                this.right = right;
                this.top = top;
                this.bottom = bottom;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void apply(@NonNull View view) {
                ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                if (this.left != null) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        params.setMarginStart(this.left.intValue());
                    } else {
                        params.leftMargin = this.left.intValue();
                    }
                }
                if (this.top != null) {
                    params.topMargin = this.top.intValue();
                }
                if (this.right != null) {
                    if (Build.VERSION.SDK_INT >= 17) {
                        params.setMarginEnd(this.right.intValue());
                    } else {
                        params.rightMargin = this.right.intValue();
                    }
                }
                if (this.bottom != null) {
                    params.bottomMargin = this.bottom.intValue();
                }
                view.setLayoutParams(params);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void set(@Nullable Integer margin) {
                this.left = margin;
                this.right = margin;
                this.top = margin;
                this.bottom = margin;
            }

            public static class Builder {

                @Nullable
                private Integer bottom;

                @Nullable
                private Integer left;

                @Nullable
                private Integer right;

                @Nullable
                private Integer top;

                /* JADX INFO: Access modifiers changed from: private */
                @NonNull
                public Builder setLeft(@Nullable Integer left) {
                    this.left = left;
                    return this;
                }

                /* JADX INFO: Access modifiers changed from: private */
                @NonNull
                public Builder setRight(@Nullable Integer right) {
                    this.right = right;
                    return this;
                }

                /* JADX INFO: Access modifiers changed from: private */
                @NonNull
                public Builder setTop(@Nullable Integer top) {
                    this.top = top;
                    return this;
                }

                /* JADX INFO: Access modifiers changed from: private */
                @NonNull
                public Builder setBottom(@Nullable Integer bottom) {
                    this.bottom = bottom;
                    return this;
                }

                /* JADX INFO: Access modifiers changed from: private */
                @NonNull
                public Margin build(@Nullable SafeTypedArray a) {
                    if (a == null) {
                        return new Margin();
                    }
                    return new Margin(a.getDimensionPixelSize(this.left), a.getDimensionPixelSize(this.right), a.getDimensionPixelSize(this.top), a.getDimensionPixelSize(this.bottom));
                }
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        private static final class SafeTypedArray {
            private static final int DEFAULT_VALUE = -1;

            @NonNull
            private final TypedArray a;

            private SafeTypedArray(@NonNull TypedArray a) {
                this.a = a;
            }

            @Nullable
            private static Typeface buildTypeface(int position) {
                switch (position) {
                    case 1:
                        return Typeface.DEFAULT_BOLD;
                    case 2:
                        return Typeface.defaultFromStyle(2);
                    case 3:
                        return Typeface.defaultFromStyle(3);
                    case 4:
                        return Typeface.SANS_SERIF;
                    case 5:
                        return Typeface.SERIF;
                    case 6:
                        return Typeface.MONOSPACE;
                    default:
                        return Typeface.DEFAULT;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void recycle() {
                this.a.recycle();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @NonNull
            public Resources getResources() {
                return this.a.getResources();
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Nullable
            public Integer getResourceId(@StyleableRes int index) {
                if (!this.a.hasValue(index)) {
                    return null;
                }
                try {
                    int value = this.a.getResourceId(index, 0);
                    if (value != 0) {
                        return Integer.valueOf(value);
                    }
                    return null;
                } catch (Exception e) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Nullable
            public Integer getColor(@StyleableRes int index) {
                if (!this.a.hasValue(index)) {
                    return null;
                }
                try {
                    int value = this.a.getColor(index, 0);
                    if (value != 0) {
                        return Integer.valueOf(value);
                    }
                    return null;
                } catch (Exception e) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Nullable
            public CharSequence getText(@StyleableRes int index) {
                if (!this.a.hasValue(index)) {
                    return null;
                }
                try {
                    return this.a.getText(index);
                } catch (Exception e) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Nullable
            public Integer getDimensionPixelSize(@StyleableRes @Nullable Integer index) {
                if (index == null || !this.a.hasValue(index.intValue())) {
                    return null;
                }
                try {
                    int value = this.a.getDimensionPixelSize(index.intValue(), -1);
                    if (value != -1) {
                        return Integer.valueOf(value);
                    }
                    return null;
                } catch (Exception e) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Nullable
            public Typeface getTypeface(int index) {
                if (!this.a.hasValue(index)) {
                    return null;
                }
                try {
                    return buildTypeface(this.a.getInt(index, -1));
                } catch (Exception e) {
                    return null;
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Nullable
            public Integer getPositiveInt(int index) {
                if (!this.a.hasValue(index)) {
                    return null;
                }
                try {
                    int value = this.a.getInt(index, -1);
                    if (value != -1) {
                        return Integer.valueOf(value);
                    }
                    return null;
                } catch (Exception e) {
                    return null;
                }
            }
        }
    }
}
