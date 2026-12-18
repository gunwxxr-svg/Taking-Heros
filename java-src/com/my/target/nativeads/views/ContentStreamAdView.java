package com.my.target.nativeads.views;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.bu;
import com.my.target.bv;
import com.my.target.ca;
import com.my.target.ch;
import com.my.target.cm;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import com.my.target.g;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.banners.NativePromoCard;
import com.my.target.nativeads.factories.NativeViewsFactory;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ContentStreamAdView extends RelativeLayout {
    private static final int AD_ID = 0;
    private static final int AGE_ID = 0;
    private static final int COLOR_PLACEHOLDER_GRAY = -1118482;
    private static final int CTA_ID = 0;
    private static final int DESC_ID = 0;
    private static final int ICON_ID = 0;
    private static final int LABELS_ID = 0;
    private static final int MEDIA_ID = 0;
    private static final int RATING_ID = 0;
    private static final int STANDARD_BLUE = -16748844;
    private static final int STARS_ID = 0;
    private static final int TITLE_2_ID = 0;
    private static final int TITLE_ID = 0;
    private static final int URL_2_ID = 0;
    private static final int URL_ID = 0;
    private static final int VOTES_ID = 0;

    @NonNull
    private final TextView advertisingLabel;

    @NonNull
    private final bu ageRestrictionLabel;

    @Nullable
    private NativePromoBanner banner;
    private PromoCardRecyclerView.PromoCardAdapter cardAdapter;

    @NonNull
    private final Button ctaButton;

    @NonNull
    private final TextView descriptionLabel;

    @NonNull
    private final TextView disclaimerLabel;

    @Nullable
    private RelativeLayout.LayoutParams disclaimerParams;

    @NonNull
    private final bv iconImageView;

    @NonNull
    private final LinearLayout labelsLayout;

    @Nullable
    private MediaAdView mediaAdView;

    @Nullable
    private PromoCardRecyclerView promoCardRecyclerView;

    @NonNull
    private final LinearLayout ratingLayout;

    @NonNull
    private final ca starsView;

    @NonNull
    private final TextView title2Label;

    @NonNull
    private final TextView titleLabel;

    @NonNull
    private final cm uiUtils;

    @NonNull
    private final TextView url2Label;

    @NonNull
    private final TextView urlLabel;

    @NonNull
    private final TextView votesLabel;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;-><clinit>()V");
            safedk_ContentStreamAdView_clinit_600a05c3df186c74a6d31b10617a1f77();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentStreamAdView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentStreamAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentStreamAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void initView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->initView()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->initView()V");
            safedk_ContentStreamAdView_initView_e206460e4c3c1aa492662f6707a32cda();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->initView()V");
        }
    }

    private void updateDefaultParams() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->updateDefaultParams()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->updateDefaultParams()V");
            safedk_ContentStreamAdView_updateDefaultParams_8d80b0ee27ad13ed22d308dd1b78a9fc();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->updateDefaultParams()V");
        }
    }

    @NonNull
    private PromoCardRecyclerView.PromoCardAdapter useAdapter(@NonNull List<NativePromoCard> list) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->useAdapter(Ljava/util/List;)Lcom/my/target/nativeads/views/PromoCardRecyclerView$PromoCardAdapter;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (PromoCardRecyclerView.PromoCardAdapter) DexBridge.generateEmptyObject("Lcom/my/target/nativeads/views/PromoCardRecyclerView$PromoCardAdapter;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->useAdapter(Ljava/util/List;)Lcom/my/target/nativeads/views/PromoCardRecyclerView$PromoCardAdapter;");
        PromoCardRecyclerView.PromoCardAdapter promoCardAdapterSafedk_ContentStreamAdView_useAdapter_226ac9e5eb6707f8b467f63767f7641e = safedk_ContentStreamAdView_useAdapter_226ac9e5eb6707f8b467f63767f7641e(list);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->useAdapter(Ljava/util/List;)Lcom/my/target/nativeads/views/PromoCardRecyclerView$PromoCardAdapter;");
        return promoCardAdapterSafedk_ContentStreamAdView_useAdapter_226ac9e5eb6707f8b467f63767f7641e;
    }

    @NonNull
    public TextView getAdvertisingTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getAdvertisingTextView_bd53c56721eccb235c14d7f731c33c2a = safedk_ContentStreamAdView_getAdvertisingTextView_bd53c56721eccb235c14d7f731c33c2a();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getAdvertisingTextView_bd53c56721eccb235c14d7f731c33c2a;
    }

    @NonNull
    public TextView getAgeRestrictionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getAgeRestrictionTextView_1621ed3f818c7e8b9cfa2c884926a783 = safedk_ContentStreamAdView_getAgeRestrictionTextView_1621ed3f818c7e8b9cfa2c884926a783();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getAgeRestrictionTextView_1621ed3f818c7e8b9cfa2c884926a783;
    }

    @NonNull
    public Button getCtaButtonView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getCtaButtonView()Landroid/widget/Button;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getCtaButtonView()Landroid/widget/Button;");
        Button buttonSafedk_ContentStreamAdView_getCtaButtonView_3c343dd9bb77064913d493954e2c6469 = safedk_ContentStreamAdView_getCtaButtonView_3c343dd9bb77064913d493954e2c6469();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getCtaButtonView()Landroid/widget/Button;");
        return buttonSafedk_ContentStreamAdView_getCtaButtonView_3c343dd9bb77064913d493954e2c6469;
    }

    @NonNull
    public TextView getDescriptionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getDescriptionTextView_277646b6e85569225915c255afefb196 = safedk_ContentStreamAdView_getDescriptionTextView_277646b6e85569225915c255afefb196();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getDescriptionTextView_277646b6e85569225915c255afefb196;
    }

    @NonNull
    public TextView getDisclaimerTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getDisclaimerTextView_48b1d0a8efe483e493fc0bfbb44f6eb0 = safedk_ContentStreamAdView_getDisclaimerTextView_48b1d0a8efe483e493fc0bfbb44f6eb0();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getDisclaimerTextView_48b1d0a8efe483e493fc0bfbb44f6eb0;
    }

    @NonNull
    public TextView getDomainOrCategoryTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getDomainOrCategoryTextView_3f161de8bd9dce6deb12082a891e0d78 = safedk_ContentStreamAdView_getDomainOrCategoryTextView_3f161de8bd9dce6deb12082a891e0d78();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getDomainOrCategoryTextView_3f161de8bd9dce6deb12082a891e0d78;
    }

    @NonNull
    public ImageView getIconImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getIconImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getIconImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_ContentStreamAdView_getIconImageView_e07341c12c38c06422694b9417d1ed5c = safedk_ContentStreamAdView_getIconImageView_e07341c12c38c06422694b9417d1ed5c();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getIconImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_ContentStreamAdView_getIconImageView_e07341c12c38c06422694b9417d1ed5c;
    }

    @Nullable
    public MediaAdView getMediaAdView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (MediaAdView) DexBridge.generateEmptyObject("Lcom/my/target/nativeads/views/MediaAdView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        MediaAdView mediaAdViewSafedk_ContentStreamAdView_getMediaAdView_084f1d6174e6b97e63436bc5f286b971 = safedk_ContentStreamAdView_getMediaAdView_084f1d6174e6b97e63436bc5f286b971();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        return mediaAdViewSafedk_ContentStreamAdView_getMediaAdView_084f1d6174e6b97e63436bc5f286b971;
    }

    @Nullable
    public PromoCardRecyclerView getPromoCardRecyclerView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getPromoCardRecyclerView()Lcom/my/target/nativeads/views/PromoCardRecyclerView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (PromoCardRecyclerView) DexBridge.generateEmptyObject("Lcom/my/target/nativeads/views/PromoCardRecyclerView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getPromoCardRecyclerView()Lcom/my/target/nativeads/views/PromoCardRecyclerView;");
        PromoCardRecyclerView promoCardRecyclerViewSafedk_ContentStreamAdView_getPromoCardRecyclerView_7ddd77ab2a7d2e70d0f7d8a7e3bc05c3 = safedk_ContentStreamAdView_getPromoCardRecyclerView_7ddd77ab2a7d2e70d0f7d8a7e3bc05c3();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getPromoCardRecyclerView()Lcom/my/target/nativeads/views/PromoCardRecyclerView;");
        return promoCardRecyclerViewSafedk_ContentStreamAdView_getPromoCardRecyclerView_7ddd77ab2a7d2e70d0f7d8a7e3bc05c3;
    }

    @NonNull
    public TextView getSecondDomainOrCategoryTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getSecondDomainOrCategoryTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getSecondDomainOrCategoryTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getSecondDomainOrCategoryTextView_faaee7bc728d05970a63a50105c57a45 = safedk_ContentStreamAdView_getSecondDomainOrCategoryTextView_faaee7bc728d05970a63a50105c57a45();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getSecondDomainOrCategoryTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getSecondDomainOrCategoryTextView_faaee7bc728d05970a63a50105c57a45;
    }

    @NonNull
    public TextView getSecondTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getSecondTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getSecondTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getSecondTitleTextView_92ff2926fbc3125339289bb45d51b354 = safedk_ContentStreamAdView_getSecondTitleTextView_92ff2926fbc3125339289bb45d51b354();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getSecondTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getSecondTitleTextView_92ff2926fbc3125339289bb45d51b354;
    }

    @NonNull
    public ca getStarsRatingView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getStarsRatingView()Lcom/my/target/ca;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ca) DexBridge.generateEmptyObject("Lcom/my/target/ca;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getStarsRatingView()Lcom/my/target/ca;");
        ca caVarSafedk_ContentStreamAdView_getStarsRatingView_041c82e4157db28830e101d9452d529e = safedk_ContentStreamAdView_getStarsRatingView_041c82e4157db28830e101d9452d529e();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getStarsRatingView()Lcom/my/target/ca;");
        return caVarSafedk_ContentStreamAdView_getStarsRatingView_041c82e4157db28830e101d9452d529e;
    }

    @NonNull
    public TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getTitleTextView_10a2b916893274204c47c2961a23e145 = safedk_ContentStreamAdView_getTitleTextView_10a2b916893274204c47c2961a23e145();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getTitleTextView_10a2b916893274204c47c2961a23e145;
    }

    @NonNull
    public TextView getVotesTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->getVotesTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->getVotesTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamAdView_getVotesTextView_d4b0a2fb5ca34df547f215b43440c641 = safedk_ContentStreamAdView_getVotesTextView_d4b0a2fb5ca34df547f215b43440c641();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->getVotesTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamAdView_getVotesTextView_d4b0a2fb5ca34df547f215b43440c641;
    }

    public void loadImages() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->loadImages()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->loadImages()V");
            safedk_ContentStreamAdView_loadImages_5f0d29700e33cfeb903db7ef569dc589();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->loadImages()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setupView(@Nullable NativePromoBanner banner) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
            safedk_ContentStreamAdView_setupView_7d6e6840d1b14ba288af2bb04bd34ec9(banner);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        }
    }

    static void safedk_ContentStreamAdView_clinit_600a05c3df186c74a6d31b10617a1f77() {
        AGE_ID = cm.bE();
        ICON_ID = cm.bE();
        LABELS_ID = cm.bE();
        TITLE_ID = cm.bE();
        URL_ID = cm.bE();
        DESC_ID = cm.bE();
        AD_ID = cm.bE();
        MEDIA_ID = cm.bE();
        TITLE_2_ID = cm.bE();
        URL_2_ID = cm.bE();
        CTA_ID = cm.bE();
        STARS_ID = cm.bE();
        VOTES_ID = cm.bE();
        RATING_ID = cm.bE();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ContentStreamAdView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ContentStreamAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ContentStreamAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ContentStreamAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.ageRestrictionLabel = new bu(p1);
        this.advertisingLabel = new TextView(p1);
        this.iconImageView = new bv(p1);
        this.labelsLayout = new LinearLayout(p1);
        this.titleLabel = new TextView(p1);
        this.urlLabel = new TextView(p1);
        this.descriptionLabel = new TextView(p1);
        this.title2Label = new TextView(p1);
        this.url2Label = new TextView(p1);
        this.ratingLayout = new LinearLayout(p1);
        this.starsView = new ca(p1);
        this.votesLabel = new TextView(p1);
        this.disclaimerLabel = new TextView(p1);
        this.ctaButton = new Button(p1);
        this.uiUtils = cm.x(p1);
        cm.a(this, "ad_view");
        cm.a(this.ageRestrictionLabel, "age_bordered");
        cm.a(this.advertisingLabel, "advertising_label");
        cm.a(this.titleLabel, "title_text");
        cm.a(this.descriptionLabel, "description_text");
        cm.a(this.title2Label, "title_text_2");
        cm.a(this.starsView, "rating_view");
        cm.a(this.votesLabel, "votes_text");
        cm.a(this.disclaimerLabel, "disclaimer_text");
        cm.a(this.ctaButton, "cta_button");
        cm.a(this.iconImageView, "icon_image");
        initView();
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getAdvertisingTextView_bd53c56721eccb235c14d7f731c33c2a() {
        return this.advertisingLabel;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getAgeRestrictionTextView_1621ed3f818c7e8b9cfa2c884926a783() {
        return this.ageRestrictionLabel;
    }

    @NonNull
    public Button safedk_ContentStreamAdView_getCtaButtonView_3c343dd9bb77064913d493954e2c6469() {
        return this.ctaButton;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getDescriptionTextView_277646b6e85569225915c255afefb196() {
        return this.descriptionLabel;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getDisclaimerTextView_48b1d0a8efe483e493fc0bfbb44f6eb0() {
        return this.disclaimerLabel;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getDomainOrCategoryTextView_3f161de8bd9dce6deb12082a891e0d78() {
        return this.urlLabel;
    }

    @NonNull
    public ImageView safedk_ContentStreamAdView_getIconImageView_e07341c12c38c06422694b9417d1ed5c() {
        return this.iconImageView;
    }

    @Nullable
    public MediaAdView safedk_ContentStreamAdView_getMediaAdView_084f1d6174e6b97e63436bc5f286b971() {
        return this.mediaAdView;
    }

    @Nullable
    public PromoCardRecyclerView safedk_ContentStreamAdView_getPromoCardRecyclerView_7ddd77ab2a7d2e70d0f7d8a7e3bc05c3() {
        return this.promoCardRecyclerView;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getSecondDomainOrCategoryTextView_faaee7bc728d05970a63a50105c57a45() {
        return this.url2Label;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getSecondTitleTextView_92ff2926fbc3125339289bb45d51b354() {
        return this.title2Label;
    }

    @NonNull
    public ca safedk_ContentStreamAdView_getStarsRatingView_041c82e4157db28830e101d9452d529e() {
        return this.starsView;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getTitleTextView_10a2b916893274204c47c2961a23e145() {
        return this.titleLabel;
    }

    @NonNull
    public TextView safedk_ContentStreamAdView_getVotesTextView_d4b0a2fb5ca34df547f215b43440c641() {
        return this.votesLabel;
    }

    public void safedk_ContentStreamAdView_setupView_7d6e6840d1b14ba288af2bb04bd34ec9(NativePromoBanner p0) {
        ViewParent parent;
        if (p0 != null) {
            this.banner = p0;
            g.a("Setup banner");
            boolean z = !p0.getCards().isEmpty();
            if (z) {
                this.title2Label.setVisibility(8);
                this.url2Label.setVisibility(8);
                this.ctaButton.setVisibility(8);
                this.ratingLayout.setVisibility(8);
                this.disclaimerLabel.setVisibility(8);
                if (this.mediaAdView != null && this.mediaAdView.getParent() != null) {
                    ((ViewGroup) this.mediaAdView.getParent()).removeView(this.mediaAdView);
                    this.mediaAdView = null;
                }
                if (this.promoCardRecyclerView == null) {
                    this.promoCardRecyclerView = NativeViewsFactory.getPromoCardRecyclerView(getContext());
                    this.promoCardRecyclerView.setId(MEDIA_ID);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams.addRule(3, LABELS_ID);
                    layoutParams.topMargin = this.uiUtils.n(2);
                    this.promoCardRecyclerView.setLayoutParams(layoutParams);
                    PromoCardRecyclerView promoCardRecyclerView = this.promoCardRecyclerView;
                    if (promoCardRecyclerView != null) {
                        addView(promoCardRecyclerView);
                    }
                }
                this.promoCardRecyclerView.setPromoCardAdapter(useAdapter(p0.getCards()));
            } else {
                this.title2Label.setVisibility(0);
                this.ctaButton.setVisibility(0);
                if (this.promoCardRecyclerView != null && (parent = this.promoCardRecyclerView.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.promoCardRecyclerView);
                    this.promoCardRecyclerView = null;
                }
                if (this.mediaAdView == null) {
                    this.mediaAdView = NativeViewsFactory.getMediaAdView(getContext());
                    this.mediaAdView.setId(MEDIA_ID);
                    cm.a(this.mediaAdView, "media_view");
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                    layoutParams2.addRule(3, LABELS_ID);
                    layoutParams2.topMargin = this.uiUtils.n(2);
                    this.mediaAdView.setLayoutParams(layoutParams2);
                    MediaAdView mediaAdView = this.mediaAdView;
                    if (mediaAdView != null) {
                        addView(mediaAdView);
                    }
                }
            }
            if (NavigationType.WEB.equals(p0.getNavigationType())) {
                if (!z) {
                    this.url2Label.setVisibility(0);
                    this.ratingLayout.setVisibility(8);
                    this.urlLabel.setText(p0.getDomain());
                    this.url2Label.setText(p0.getDomain());
                    this.disclaimerParams = new RelativeLayout.LayoutParams(-2, -2);
                    this.disclaimerParams.addRule(3, URL_2_ID);
                    this.disclaimerLabel.setLayoutParams(this.disclaimerParams);
                    cm.a(this.urlLabel, "domain_text");
                    cm.a(this.url2Label, "domain_text_2");
                }
            } else if ("store".equals(p0.getNavigationType())) {
                String category = p0.getCategory();
                String subCategory = p0.getSubCategory();
                String str = TextUtils.isEmpty(category) ? "" : "" + category;
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(subCategory)) {
                    str = str + ", ";
                }
                if (!TextUtils.isEmpty(subCategory)) {
                    str = str + subCategory;
                }
                cm.a(this.urlLabel, "category_text");
                cm.a(this.url2Label, "category_text_2");
                if (!z) {
                    if (p0.getRating() > 0.0f && p0.getRating() <= 5.0f && p0.getVotes() > 0) {
                        this.url2Label.setVisibility(8);
                        this.ratingLayout.setVisibility(0);
                        this.urlLabel.setText(str);
                        this.starsView.setRating(p0.getRating());
                        this.votesLabel.setText(String.valueOf(p0.getVotes()));
                        this.disclaimerParams = new RelativeLayout.LayoutParams(-2, -2);
                        this.disclaimerParams.addRule(3, RATING_ID);
                        this.disclaimerParams.addRule(0, CTA_ID);
                        this.disclaimerParams.rightMargin = this.uiUtils.n(4);
                        this.disclaimerParams.addRule(9, -1);
                        this.disclaimerLabel.setLayoutParams(this.disclaimerParams);
                    } else {
                        this.url2Label.setVisibility(0);
                        this.ratingLayout.setVisibility(8);
                        this.url2Label.setText(str);
                        this.disclaimerParams = new RelativeLayout.LayoutParams(-2, -2);
                        this.disclaimerParams.addRule(3, URL_2_ID);
                        this.disclaimerParams.addRule(0, CTA_ID);
                        this.disclaimerParams.rightMargin = this.uiUtils.n(4);
                        this.disclaimerParams.addRule(9, -1);
                        this.disclaimerLabel.setLayoutParams(this.disclaimerParams);
                    }
                }
                this.urlLabel.setText(str);
            }
            String disclaimer = p0.getDisclaimer();
            if (!TextUtils.isEmpty(disclaimer)) {
                this.disclaimerLabel.setVisibility(0);
                this.disclaimerLabel.setText(disclaimer);
            } else {
                this.disclaimerLabel.setVisibility(8);
            }
            ImageData icon = p0.getIcon();
            this.iconImageView.setImageData(icon);
            if (icon == null || icon.getData() == null) {
                this.iconImageView.setBackgroundColor(-1118482);
            }
            this.titleLabel.setText(p0.getTitle());
            this.descriptionLabel.setText(p0.getDescription());
            this.advertisingLabel.setText(p0.getAdvertisingLabel());
            if (!TextUtils.isEmpty(p0.getAgeRestrictions())) {
                this.ageRestrictionLabel.setText(p0.getAgeRestrictions());
            } else {
                this.ageRestrictionLabel.setVisibility(8);
            }
            this.ctaButton.setText(p0.getCtaText());
            this.title2Label.setText(p0.getTitle());
        }
    }

    public void safedk_ContentStreamAdView_loadImages_5f0d29700e33cfeb903db7ef569dc589() {
        ImageData icon;
        if (this.banner != null && (icon = this.banner.getIcon()) != null) {
            if (icon.getData() == null) {
                ch.a(icon, this.iconImageView);
            } else {
                this.iconImageView.setImageBitmap(icon.getData());
            }
        }
    }

    private void safedk_ContentStreamAdView_initView_e206460e4c3c1aa492662f6707a32cda() {
        setPadding(this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12));
        this.ageRestrictionLabel.setId(AGE_ID);
        this.ageRestrictionLabel.c(1, -7829368);
        this.ageRestrictionLabel.setPadding(this.uiUtils.n(2), 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = this.uiUtils.n(9);
        this.ageRestrictionLabel.setLayoutParams(layoutParams);
        this.advertisingLabel.setId(AD_ID);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, AGE_ID);
        this.advertisingLabel.setLayoutParams(layoutParams2);
        this.iconImageView.setId(ICON_ID);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.uiUtils.n(54), this.uiUtils.n(54));
        layoutParams3.addRule(3, AD_ID);
        layoutParams3.topMargin = this.uiUtils.n(9);
        this.iconImageView.setLayoutParams(layoutParams3);
        this.labelsLayout.setId(LABELS_ID);
        this.labelsLayout.setOrientation(1);
        this.labelsLayout.setMinimumHeight(this.uiUtils.n(54));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(3, AD_ID);
        layoutParams4.addRule(1, ICON_ID);
        layoutParams4.leftMargin = this.uiUtils.n(9);
        layoutParams4.topMargin = this.uiUtils.n(2);
        this.labelsLayout.setLayoutParams(layoutParams4);
        this.titleLabel.setId(TITLE_ID);
        this.titleLabel.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.urlLabel.setId(URL_ID);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = this.uiUtils.n(2);
        this.urlLabel.setLayoutParams(layoutParams5);
        this.descriptionLabel.setId(DESC_ID);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = this.uiUtils.n(2);
        this.descriptionLabel.setLayoutParams(layoutParams6);
        this.title2Label.setId(TITLE_2_ID);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(3, MEDIA_ID);
        layoutParams7.topMargin = this.uiUtils.n(2);
        this.title2Label.setLayoutParams(layoutParams7);
        this.url2Label.setId(URL_2_ID);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams8.addRule(3, TITLE_2_ID);
        this.url2Label.setLayoutParams(layoutParams8);
        this.ratingLayout.setId(RATING_ID);
        this.ratingLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(3, TITLE_2_ID);
        this.ratingLayout.setLayoutParams(layoutParams9);
        this.starsView.setId(STARS_ID);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(this.uiUtils.n(73), this.uiUtils.n(12));
        layoutParams10.topMargin = this.uiUtils.n(4);
        layoutParams10.rightMargin = this.uiUtils.n(4);
        this.starsView.setLayoutParams(layoutParams10);
        this.votesLabel.setId(VOTES_ID);
        this.disclaimerParams = new RelativeLayout.LayoutParams(-2, -2);
        this.disclaimerParams.addRule(3, RATING_ID);
        this.disclaimerLabel.setLayoutParams(this.disclaimerParams);
        this.ctaButton.setId(CTA_ID);
        this.ctaButton.setPadding(this.uiUtils.n(10), 0, this.uiUtils.n(10), 0);
        this.ctaButton.setMaxEms(8);
        this.ctaButton.setLines(1);
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        RelativeLayout.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(-2, this.uiUtils.n(30));
        layoutParams11.addRule(3, TITLE_2_ID);
        layoutParams11.addRule(11);
        this.ctaButton.setLayoutParams(layoutParams11);
        this.ctaButton.setTransformationMethod(null);
        cm.a(this, 0, -3806472);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, 0});
        gradientDrawable.setStroke(this.uiUtils.n(1), STANDARD_BLUE);
        gradientDrawable.setCornerRadius(this.uiUtils.n(1));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3806472, -3806472});
        gradientDrawable2.setStroke(this.uiUtils.n(1), STANDARD_BLUE);
        gradientDrawable2.setCornerRadius(this.uiUtils.n(1));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
        this.ctaButton.setBackgroundDrawable(stateListDrawable);
        setClickable(true);
        bu buVar = this.ageRestrictionLabel;
        if (buVar != null) {
            addView(buVar);
        }
        TextView textView = this.advertisingLabel;
        if (textView != null) {
            addView(textView);
        }
        bv bvVar = this.iconImageView;
        if (bvVar != null) {
            addView(bvVar);
        }
        LinearLayout linearLayout = this.labelsLayout;
        if (linearLayout != null) {
            addView(linearLayout);
        }
        LinearLayout linearLayout2 = this.labelsLayout;
        TextView textView2 = this.titleLabel;
        if (textView2 != null) {
            linearLayout2.addView(textView2);
        }
        LinearLayout linearLayout3 = this.labelsLayout;
        TextView textView3 = this.urlLabel;
        if (textView3 != null) {
            linearLayout3.addView(textView3);
        }
        LinearLayout linearLayout4 = this.labelsLayout;
        TextView textView4 = this.descriptionLabel;
        if (textView4 != null) {
            linearLayout4.addView(textView4);
        }
        TextView textView5 = this.title2Label;
        if (textView5 != null) {
            addView(textView5);
        }
        TextView textView6 = this.url2Label;
        if (textView6 != null) {
            addView(textView6);
        }
        Button button = this.ctaButton;
        if (button != null) {
            addView(button);
        }
        LinearLayout linearLayout5 = this.ratingLayout;
        if (linearLayout5 != null) {
            addView(linearLayout5);
        }
        TextView textView7 = this.disclaimerLabel;
        if (textView7 != null) {
            addView(textView7);
        }
        LinearLayout linearLayout6 = this.ratingLayout;
        ca caVar = this.starsView;
        if (caVar != null) {
            linearLayout6.addView(caVar);
        }
        LinearLayout linearLayout7 = this.ratingLayout;
        TextView textView8 = this.votesLabel;
        if (textView8 != null) {
            linearLayout7.addView(textView8);
        }
        updateDefaultParams();
    }

    @NonNull
    private PromoCardRecyclerView.PromoCardAdapter safedk_ContentStreamAdView_useAdapter_226ac9e5eb6707f8b467f63767f7641e(List<NativePromoCard> cards) {
        if (this.cardAdapter == null) {
            this.cardAdapter = new PromoCardRecyclerView.PromoCardAdapter() { // from class: com.my.target.nativeads.views.ContentStreamAdView.1
                @Override // com.my.target.nativeads.views.PromoCardRecyclerView.PromoCardAdapter
                @NonNull
                public PromoCardView getPromoCardView() {
                    return NativeViewsFactory.getContentStreamCardView(ContentStreamAdView.this.getContext());
                }
            };
        }
        this.cardAdapter.setCards(cards);
        return this.cardAdapter;
    }

    private void safedk_ContentStreamAdView_updateDefaultParams_8d80b0ee27ad13ed22d308dd1b78a9fc() {
        this.ageRestrictionLabel.setTextColor(-6710887);
        this.ageRestrictionLabel.c(1, -6710887);
        this.ageRestrictionLabel.setBackgroundColor(0);
        this.advertisingLabel.setTextSize(2, 14.0f);
        this.advertisingLabel.setTextColor(-6710887);
        this.titleLabel.setTextColor(-16777216);
        this.titleLabel.setTextSize(2, 16.0f);
        this.titleLabel.setTypeface(null, 1);
        this.urlLabel.setTextColor(-6710887);
        this.urlLabel.setTextSize(2, 14.0f);
        this.descriptionLabel.setTextColor(-16777216);
        this.descriptionLabel.setTextSize(2, 14.0f);
        this.title2Label.setTextColor(-16777216);
        this.title2Label.setTextSize(2, 16.0f);
        this.title2Label.setTypeface(null, 1);
        this.url2Label.setTextColor(-6710887);
        this.url2Label.setTextSize(2, 14.0f);
        this.votesLabel.setTextColor(-6710887);
        this.votesLabel.setTextSize(2, 14.0f);
        this.disclaimerLabel.setTextColor(-6710887);
        this.disclaimerLabel.setTextSize(2, 12.0f);
        this.ctaButton.setTextColor(STANDARD_BLUE);
    }
}
