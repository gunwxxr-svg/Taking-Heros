package com.my.target.nativeads.views;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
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
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class NewsFeedAdView extends RelativeLayout {
    private static final int AD_ID = 0;
    private static final int AGE_ID = 0;
    private static final int COLOR_PLACEHOLDER_GRAY = -1118482;
    private static final int CTA_ID = 0;
    private static final int ICON_ID = 0;
    private static final int LABELS_ID = 0;
    private static final int RATING_ID = 0;
    private static final int STANDARD_BLUE = -16748844;
    private static final int STANDARD_GREY = -6710887;
    private static final int STARS_ID = 0;
    private static final int TITLE_2_ID = 0;
    private static final int TITLE_ID = 0;
    private static final int URL_ID = 0;
    private static final int VOTES_ID = 0;

    @NonNull
    private final TextView advertisingLabel;

    @NonNull
    private final bu ageRestrictionLabel;

    @Nullable
    private NativePromoBanner banner;

    @NonNull
    private final Button ctaButton;

    @Nullable
    private RelativeLayout.LayoutParams ctaParams;

    @NonNull
    private final TextView disclaimerLabel;

    @Nullable
    private RelativeLayout.LayoutParams disclaimerParams;

    @NonNull
    private final bv iconImageView;

    @NonNull
    private final LinearLayout labelsLayout;

    @NonNull
    private final LinearLayout ratingLayout;

    @NonNull
    private final ca starsView;

    @NonNull
    private final TextView titleLabel;

    @NonNull
    private final cm uiUtils;

    @NonNull
    private final TextView urlLabel;

    @Nullable
    private RelativeLayout.LayoutParams urlLabelParams;

    @NonNull
    private final TextView votesLabel;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;-><clinit>()V");
            safedk_NewsFeedAdView_clinit_79ef13ba3b51fb45027777070bd74f76();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewsFeedAdView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewsFeedAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NewsFeedAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void initView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->initView()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->initView()V");
            safedk_NewsFeedAdView_initView_88619eb5a03cedfe9373ddd8e2c66e23();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->initView()V");
        }
    }

    private void updateDefaultParams() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->updateDefaultParams()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->updateDefaultParams()V");
            safedk_NewsFeedAdView_updateDefaultParams_945874179973175e4747772984de9691();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->updateDefaultParams()V");
        }
    }

    @NonNull
    public TextView getAdvertisingTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_NewsFeedAdView_getAdvertisingTextView_93c5c302e17cc48d63258b6cc14b977e = safedk_NewsFeedAdView_getAdvertisingTextView_93c5c302e17cc48d63258b6cc14b977e();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        return textViewSafedk_NewsFeedAdView_getAdvertisingTextView_93c5c302e17cc48d63258b6cc14b977e;
    }

    @NonNull
    public TextView getAgeRestrictionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_NewsFeedAdView_getAgeRestrictionTextView_5f763e461a75f59be22de413bd74ea61 = safedk_NewsFeedAdView_getAgeRestrictionTextView_5f763e461a75f59be22de413bd74ea61();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        return textViewSafedk_NewsFeedAdView_getAgeRestrictionTextView_5f763e461a75f59be22de413bd74ea61;
    }

    @NonNull
    public Button getCtaButtonView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getCtaButtonView()Landroid/widget/Button;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getCtaButtonView()Landroid/widget/Button;");
        Button buttonSafedk_NewsFeedAdView_getCtaButtonView_275becd9b7d7a2acee6538241035bcae = safedk_NewsFeedAdView_getCtaButtonView_275becd9b7d7a2acee6538241035bcae();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getCtaButtonView()Landroid/widget/Button;");
        return buttonSafedk_NewsFeedAdView_getCtaButtonView_275becd9b7d7a2acee6538241035bcae;
    }

    @NonNull
    public TextView getDisclaimerTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_NewsFeedAdView_getDisclaimerTextView_3de2bfb4826d2bff5c2342e1302a2ada = safedk_NewsFeedAdView_getDisclaimerTextView_3de2bfb4826d2bff5c2342e1302a2ada();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        return textViewSafedk_NewsFeedAdView_getDisclaimerTextView_3de2bfb4826d2bff5c2342e1302a2ada;
    }

    @NonNull
    public TextView getDomainOrCategoryTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_NewsFeedAdView_getDomainOrCategoryTextView_eec8e34c2c2987f1b646e7839651a16d = safedk_NewsFeedAdView_getDomainOrCategoryTextView_eec8e34c2c2987f1b646e7839651a16d();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        return textViewSafedk_NewsFeedAdView_getDomainOrCategoryTextView_eec8e34c2c2987f1b646e7839651a16d;
    }

    @NonNull
    public ImageView getIconImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getIconImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getIconImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_NewsFeedAdView_getIconImageView_de27690370e53afd31ba24fa387d7753 = safedk_NewsFeedAdView_getIconImageView_de27690370e53afd31ba24fa387d7753();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getIconImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_NewsFeedAdView_getIconImageView_de27690370e53afd31ba24fa387d7753;
    }

    @NonNull
    public ca getStarsRatingView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getStarsRatingView()Lcom/my/target/ca;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ca) DexBridge.generateEmptyObject("Lcom/my/target/ca;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getStarsRatingView()Lcom/my/target/ca;");
        ca caVarSafedk_NewsFeedAdView_getStarsRatingView_2a2b8d87a749cfd67026f3afa3c9d99a = safedk_NewsFeedAdView_getStarsRatingView_2a2b8d87a749cfd67026f3afa3c9d99a();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getStarsRatingView()Lcom/my/target/ca;");
        return caVarSafedk_NewsFeedAdView_getStarsRatingView_2a2b8d87a749cfd67026f3afa3c9d99a;
    }

    @NonNull
    public TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_NewsFeedAdView_getTitleTextView_e6339884632ff446c9320a4d64664d18 = safedk_NewsFeedAdView_getTitleTextView_e6339884632ff446c9320a4d64664d18();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_NewsFeedAdView_getTitleTextView_e6339884632ff446c9320a4d64664d18;
    }

    @NonNull
    public TextView getVotesTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->getVotesTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->getVotesTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_NewsFeedAdView_getVotesTextView_8260288a205fbaa0d7626ef42d32882c = safedk_NewsFeedAdView_getVotesTextView_8260288a205fbaa0d7626ef42d32882c();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->getVotesTextView()Landroid/widget/TextView;");
        return textViewSafedk_NewsFeedAdView_getVotesTextView_8260288a205fbaa0d7626ef42d32882c;
    }

    public void loadImages() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->loadImages()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->loadImages()V");
            safedk_NewsFeedAdView_loadImages_a2f702e20c685a2d7ecb81964ce2a895();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->loadImages()V");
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/NewsFeedAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
            safedk_NewsFeedAdView_setupView_b24bc4802a15e3011d69d6625f2e27c9(banner);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/NewsFeedAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        }
    }

    static void safedk_NewsFeedAdView_clinit_79ef13ba3b51fb45027777070bd74f76() {
        AGE_ID = cm.bE();
        ICON_ID = cm.bE();
        LABELS_ID = cm.bE();
        TITLE_ID = cm.bE();
        URL_ID = cm.bE();
        AD_ID = cm.bE();
        TITLE_2_ID = cm.bE();
        CTA_ID = cm.bE();
        STARS_ID = cm.bE();
        VOTES_ID = cm.bE();
        RATING_ID = cm.bE();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NewsFeedAdView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NewsFeedAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NewsFeedAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/NewsFeedAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.ageRestrictionLabel = new bu(p1);
        this.advertisingLabel = new TextView(p1);
        this.iconImageView = new bv(p1);
        this.labelsLayout = new LinearLayout(p1);
        this.titleLabel = new TextView(p1);
        this.urlLabel = new TextView(p1);
        this.ratingLayout = new LinearLayout(p1);
        this.starsView = new ca(p1);
        this.votesLabel = new TextView(p1);
        this.disclaimerLabel = new TextView(p1);
        this.ctaButton = new Button(p1);
        this.uiUtils = cm.x(p1);
        initView();
    }

    @NonNull
    public TextView safedk_NewsFeedAdView_getAgeRestrictionTextView_5f763e461a75f59be22de413bd74ea61() {
        return this.ageRestrictionLabel;
    }

    @NonNull
    public TextView safedk_NewsFeedAdView_getAdvertisingTextView_93c5c302e17cc48d63258b6cc14b977e() {
        return this.advertisingLabel;
    }

    @NonNull
    public ImageView safedk_NewsFeedAdView_getIconImageView_de27690370e53afd31ba24fa387d7753() {
        return this.iconImageView;
    }

    @NonNull
    public TextView safedk_NewsFeedAdView_getTitleTextView_e6339884632ff446c9320a4d64664d18() {
        return this.titleLabel;
    }

    @NonNull
    public TextView safedk_NewsFeedAdView_getDomainOrCategoryTextView_eec8e34c2c2987f1b646e7839651a16d() {
        return this.urlLabel;
    }

    @NonNull
    public Button safedk_NewsFeedAdView_getCtaButtonView_275becd9b7d7a2acee6538241035bcae() {
        return this.ctaButton;
    }

    @NonNull
    public TextView safedk_NewsFeedAdView_getVotesTextView_8260288a205fbaa0d7626ef42d32882c() {
        return this.votesLabel;
    }

    @NonNull
    public ca safedk_NewsFeedAdView_getStarsRatingView_2a2b8d87a749cfd67026f3afa3c9d99a() {
        return this.starsView;
    }

    @NonNull
    public TextView safedk_NewsFeedAdView_getDisclaimerTextView_3de2bfb4826d2bff5c2342e1302a2ada() {
        return this.disclaimerLabel;
    }

    public void safedk_NewsFeedAdView_setupView_b24bc4802a15e3011d69d6625f2e27c9(NativePromoBanner p0) {
        boolean z;
        if (p0 != null) {
            this.banner = p0;
            g.a("Setup banner");
            if (NavigationType.WEB.equals(p0.getNavigationType())) {
                this.urlLabel.setVisibility(0);
                this.ratingLayout.setVisibility(8);
                this.urlLabel.setText(p0.getDomain());
                cm.a(this.urlLabel, "domain_text");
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
                if (p0.getRating() > 0.0f && p0.getRating() <= 5.0f && p0.getVotes() > 0) {
                    this.urlLabel.setVisibility(8);
                    ViewParent parent = this.ratingLayout.getParent();
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(this.ratingLayout);
                    }
                    LinearLayout linearLayout = this.labelsLayout;
                    LinearLayout linearLayout2 = this.ratingLayout;
                    if (linearLayout2 != null) {
                        linearLayout.addView(linearLayout2, 1);
                    }
                    this.ratingLayout.setVisibility(0);
                    this.starsView.setRating(p0.getRating());
                    this.votesLabel.setText(String.valueOf(p0.getVotes()));
                    cm.a(this.votesLabel, "votes_text");
                    cm.a(this.starsView, "rating_view");
                } else {
                    this.urlLabel.setVisibility(0);
                    this.urlLabel.setText(str);
                    cm.a(this.urlLabel, "category_text");
                    this.ratingLayout.setVisibility(8);
                }
            }
            ImageData icon = p0.getIcon();
            if (icon == null) {
                z = false;
            } else if (icon.getData() != null) {
                this.iconImageView.setImageBitmap(icon.getData());
                z = true;
            } else {
                this.iconImageView.setBackgroundColor(-1118482);
                this.iconImageView.setPlaceholderWidth(icon.getWidth());
                this.iconImageView.setPlaceholderHeight(icon.getHeight());
                z = false;
            }
            if (!z) {
                this.iconImageView.setImageData(null);
                this.iconImageView.setContentDescription("");
            }
            this.titleLabel.setText(p0.getTitle());
            this.advertisingLabel.setText(p0.getAdvertisingLabel());
            this.ctaButton.setText(p0.getCtaText());
            cm.a(this.ctaButton, "cta_button");
            if (!TextUtils.isEmpty(p0.getAgeRestrictions())) {
                this.ageRestrictionLabel.setText(p0.getAgeRestrictions());
                cm.a(this.ageRestrictionLabel, "age_bordered");
            } else {
                this.ageRestrictionLabel.setVisibility(8);
            }
            String disclaimer = p0.getDisclaimer();
            ViewParent parent2 = this.ctaButton.getParent();
            if (!TextUtils.isEmpty(disclaimer)) {
                ViewParent parent3 = this.disclaimerLabel.getParent();
                if (parent3 != null) {
                    ((ViewGroup) parent3).removeView(this.disclaimerLabel);
                }
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(this.ctaButton);
                }
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                this.disclaimerLabel.setText(disclaimer);
                this.disclaimerParams = new RelativeLayout.LayoutParams(-2, -2);
                this.disclaimerParams.addRule(9);
                this.disclaimerParams.addRule(0, this.ctaButton.getId());
                this.disclaimerParams.rightMargin = this.uiUtils.n(3);
                this.disclaimerLabel.setLayoutParams(this.disclaimerParams);
                cm.a(this.disclaimerLabel, "disclaimer_text");
                this.ctaParams = new RelativeLayout.LayoutParams(-2, this.uiUtils.n(30));
                this.ctaParams.addRule(11);
                this.ctaButton.setLayoutParams(this.ctaParams);
                TextView textView = this.disclaimerLabel;
                if (textView != null) {
                    relativeLayout.addView(textView);
                }
                Button button = this.ctaButton;
                if (button != null) {
                    relativeLayout.addView(button);
                }
                LinearLayout linearLayout3 = this.labelsLayout;
                if (relativeLayout != null) {
                    linearLayout3.addView(relativeLayout, 2);
                    return;
                }
                return;
            }
            this.disclaimerLabel.setVisibility(8);
            if (NavigationType.WEB.equals(p0.getNavigationType()) && !TextUtils.isEmpty(p0.getDomain())) {
                ViewParent parent4 = this.urlLabel.getParent();
                if (parent4 != null) {
                    ((ViewGroup) parent4).removeView(this.urlLabel);
                }
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(this.ctaButton);
                }
                RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
                relativeLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                this.urlLabelParams = new RelativeLayout.LayoutParams(-2, -2);
                this.urlLabelParams.addRule(9);
                this.urlLabelParams.addRule(0, this.ctaButton.getId());
                this.urlLabelParams.rightMargin = this.uiUtils.n(3);
                this.urlLabel.setLayoutParams(this.urlLabelParams);
                this.ctaParams = new RelativeLayout.LayoutParams(-2, this.uiUtils.n(30));
                this.ctaParams.addRule(11);
                this.ctaParams.topMargin = this.uiUtils.n(9);
                this.ctaButton.setLayoutParams(this.ctaParams);
                TextView textView2 = this.urlLabel;
                if (textView2 != null) {
                    relativeLayout2.addView(textView2);
                }
                Button button2 = this.ctaButton;
                if (button2 != null) {
                    relativeLayout2.addView(button2);
                }
                LinearLayout linearLayout4 = this.labelsLayout;
                if (relativeLayout2 != null) {
                    linearLayout4.addView(relativeLayout2, 1);
                }
            }
        }
    }

    public void safedk_NewsFeedAdView_loadImages_a2f702e20c685a2d7ecb81964ce2a895() {
        ImageData icon;
        if (this.banner != null && (icon = this.banner.getIcon()) != null) {
            if (icon.getData() == null) {
                ch.a(icon, this.iconImageView);
            } else {
                this.iconImageView.setImageBitmap(icon.getData());
            }
        }
    }

    private void safedk_NewsFeedAdView_initView_88619eb5a03cedfe9373ddd8e2c66e23() {
        cm.a(this, "ad_view");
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
        cm.a(this.advertisingLabel, "advertising_label");
        this.iconImageView.setId(ICON_ID);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.uiUtils.n(54), this.uiUtils.n(54));
        layoutParams3.addRule(3, AD_ID);
        layoutParams3.topMargin = this.uiUtils.n(9);
        this.iconImageView.setLayoutParams(layoutParams3);
        cm.a(this.iconImageView, "icon_image");
        this.labelsLayout.setId(LABELS_ID);
        this.labelsLayout.setOrientation(1);
        this.labelsLayout.setMinimumHeight(this.uiUtils.n(54));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams4.addRule(3, AD_ID);
        layoutParams4.addRule(1, ICON_ID);
        layoutParams4.leftMargin = this.uiUtils.n(9);
        layoutParams4.topMargin = this.uiUtils.n(3);
        this.labelsLayout.setLayoutParams(layoutParams4);
        this.titleLabel.setId(TITLE_ID);
        cm.a(this.titleLabel, "title_text");
        this.titleLabel.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.urlLabel.setId(URL_ID);
        this.urlLabelParams = new RelativeLayout.LayoutParams(-2, -2);
        this.urlLabelParams.topMargin = this.uiUtils.n(2);
        this.urlLabel.setLayoutParams(this.urlLabelParams);
        this.ratingLayout.setId(RATING_ID);
        this.ratingLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(3, TITLE_2_ID);
        this.ratingLayout.setLayoutParams(layoutParams5);
        this.starsView.setId(STARS_ID);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(this.uiUtils.n(73), this.uiUtils.n(12));
        layoutParams6.topMargin = this.uiUtils.n(4);
        layoutParams6.rightMargin = this.uiUtils.n(4);
        this.starsView.setLayoutParams(layoutParams6);
        this.votesLabel.setId(VOTES_ID);
        this.disclaimerParams = new RelativeLayout.LayoutParams(-2, -2);
        this.disclaimerParams.addRule(3, RATING_ID);
        this.disclaimerLabel.setLayoutParams(this.disclaimerParams);
        this.ctaButton.setId(CTA_ID);
        this.ctaButton.setPadding(this.uiUtils.n(10), 0, this.uiUtils.n(10), 0);
        this.ctaButton.setTransformationMethod(null);
        this.ctaButton.setMaxEms(8);
        this.ctaButton.setLines(1);
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaParams = new RelativeLayout.LayoutParams(-2, this.uiUtils.n(30));
        this.ctaParams.addRule(3, LABELS_ID);
        this.ctaParams.addRule(11);
        this.ctaParams.topMargin = -this.uiUtils.n(23);
        this.ctaButton.setLayoutParams(this.ctaParams);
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
        if (Build.VERSION.SDK_INT >= 16) {
            this.ctaButton.setBackground(stateListDrawable);
        } else {
            this.ctaButton.setBackgroundDrawable(stateListDrawable);
        }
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
        Button button = this.ctaButton;
        if (button != null) {
            addView(button);
        }
        LinearLayout linearLayout4 = this.ratingLayout;
        if (linearLayout4 != null) {
            addView(linearLayout4);
        }
        TextView textView4 = this.disclaimerLabel;
        if (textView4 != null) {
            addView(textView4);
        }
        LinearLayout linearLayout5 = this.ratingLayout;
        ca caVar = this.starsView;
        if (caVar != null) {
            linearLayout5.addView(caVar);
        }
        LinearLayout linearLayout6 = this.ratingLayout;
        TextView textView5 = this.votesLabel;
        if (textView5 != null) {
            linearLayout6.addView(textView5);
        }
        updateDefaultParams();
    }

    private void safedk_NewsFeedAdView_updateDefaultParams_945874179973175e4747772984de9691() {
        this.ageRestrictionLabel.setTextColor(STANDARD_GREY);
        this.ageRestrictionLabel.c(1, STANDARD_GREY);
        this.ageRestrictionLabel.setBackgroundColor(0);
        this.advertisingLabel.setTextSize(2, 14.0f);
        this.advertisingLabel.setTextColor(STANDARD_GREY);
        this.titleLabel.setTextColor(-16777216);
        this.titleLabel.setTextSize(2, 16.0f);
        this.titleLabel.setTypeface(null, 1);
        this.urlLabel.setTextColor(STANDARD_GREY);
        this.urlLabel.setTextSize(2, 14.0f);
        this.votesLabel.setTextColor(STANDARD_GREY);
        this.votesLabel.setTextSize(2, 14.0f);
        this.disclaimerLabel.setTextColor(STANDARD_GREY);
        this.disclaimerLabel.setTextSize(2, 12.0f);
        this.ctaButton.setTextColor(STANDARD_BLUE);
    }
}
