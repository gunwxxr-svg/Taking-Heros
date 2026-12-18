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

/* JADX INFO: loaded from: classes4.dex */
public class ChatListAdView extends RelativeLayout {
    private static final int AD_ID = 0;
    private static final int AGE_ID = 0;
    private static final int COLOR_PLACEHOLDER_GRAY = -1118482;
    private static final int DESC_ID = 0;
    private static final int ICON_ID = 0;
    private static final int LABELS_ID = 0;
    private static final int LETTERS_GREY = -6710887;
    private static final int RATING_ID = 0;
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
    private final TextView descriptionLabel;

    @NonNull
    private final TextView disclaimerLabel;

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

    @NonNull
    private final TextView votesLabel;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;-><clinit>()V");
            safedk_ChatListAdView_clinit_2bde9d99066e2fdca09842e6c5e627f6();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChatListAdView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChatListAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChatListAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void initView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->initView()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->initView()V");
            safedk_ChatListAdView_initView_7665c946e374d69a15d762833e516f35();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->initView()V");
        }
    }

    @NonNull
    public TextView getAdvertisingTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ChatListAdView_getAdvertisingTextView_e9587bf77134f468ca9bd5eea79589c6 = safedk_ChatListAdView_getAdvertisingTextView_e9587bf77134f468ca9bd5eea79589c6();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        return textViewSafedk_ChatListAdView_getAdvertisingTextView_e9587bf77134f468ca9bd5eea79589c6;
    }

    @NonNull
    public TextView getAgeRestrictionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ChatListAdView_getAgeRestrictionTextView_6361f20d217b5acbf2ed5b8371029bd1 = safedk_ChatListAdView_getAgeRestrictionTextView_6361f20d217b5acbf2ed5b8371029bd1();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        return textViewSafedk_ChatListAdView_getAgeRestrictionTextView_6361f20d217b5acbf2ed5b8371029bd1;
    }

    @NonNull
    public TextView getDescriptionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ChatListAdView_getDescriptionTextView_caeecea05b9a169afd52e52fb579b809 = safedk_ChatListAdView_getDescriptionTextView_caeecea05b9a169afd52e52fb579b809();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_ChatListAdView_getDescriptionTextView_caeecea05b9a169afd52e52fb579b809;
    }

    @NonNull
    public TextView getDisclaimerTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ChatListAdView_getDisclaimerTextView_708621e7a56fc46b2981c5937a2e92c3 = safedk_ChatListAdView_getDisclaimerTextView_708621e7a56fc46b2981c5937a2e92c3();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getDisclaimerTextView()Landroid/widget/TextView;");
        return textViewSafedk_ChatListAdView_getDisclaimerTextView_708621e7a56fc46b2981c5937a2e92c3;
    }

    @NonNull
    public TextView getDomainOrCategoryTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ChatListAdView_getDomainOrCategoryTextView_81dc5940f733e6a0772269e26a18f03b = safedk_ChatListAdView_getDomainOrCategoryTextView_81dc5940f733e6a0772269e26a18f03b();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getDomainOrCategoryTextView()Landroid/widget/TextView;");
        return textViewSafedk_ChatListAdView_getDomainOrCategoryTextView_81dc5940f733e6a0772269e26a18f03b;
    }

    @NonNull
    public ImageView getIconImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getIconImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getIconImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_ChatListAdView_getIconImageView_8af4512619356a1af039cf539405ea6f = safedk_ChatListAdView_getIconImageView_8af4512619356a1af039cf539405ea6f();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getIconImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_ChatListAdView_getIconImageView_8af4512619356a1af039cf539405ea6f;
    }

    @NonNull
    public ca getStarsRatingView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getStarsRatingView()Lcom/my/target/ca;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ca) DexBridge.generateEmptyObject("Lcom/my/target/ca;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getStarsRatingView()Lcom/my/target/ca;");
        ca caVarSafedk_ChatListAdView_getStarsRatingView_f2993a67a9dab9ad80268152676b163e = safedk_ChatListAdView_getStarsRatingView_f2993a67a9dab9ad80268152676b163e();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getStarsRatingView()Lcom/my/target/ca;");
        return caVarSafedk_ChatListAdView_getStarsRatingView_f2993a67a9dab9ad80268152676b163e;
    }

    @NonNull
    public TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ChatListAdView_getTitleTextView_237c24833cab11bf0cef44da7aa60411 = safedk_ChatListAdView_getTitleTextView_237c24833cab11bf0cef44da7aa60411();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_ChatListAdView_getTitleTextView_237c24833cab11bf0cef44da7aa60411;
    }

    @NonNull
    public TextView getVotesTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->getVotesTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->getVotesTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ChatListAdView_getVotesTextView_09538345b4b4f27faf2373b6672b407d = safedk_ChatListAdView_getVotesTextView_09538345b4b4f27faf2373b6672b407d();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->getVotesTextView()Landroid/widget/TextView;");
        return textViewSafedk_ChatListAdView_getVotesTextView_09538345b4b4f27faf2373b6672b407d;
    }

    public void loadImages() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->loadImages()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->loadImages()V");
            safedk_ChatListAdView_loadImages_06db2dddbe59f0dcaa7519754bd9b1f9();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->loadImages()V");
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ChatListAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
            safedk_ChatListAdView_setupView_f0279ab871e620fd43b720c21dc46077(banner);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ChatListAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        }
    }

    static void safedk_ChatListAdView_clinit_2bde9d99066e2fdca09842e6c5e627f6() {
        AGE_ID = cm.bE();
        ICON_ID = cm.bE();
        LABELS_ID = cm.bE();
        TITLE_ID = cm.bE();
        URL_ID = cm.bE();
        DESC_ID = cm.bE();
        AD_ID = cm.bE();
        TITLE_2_ID = cm.bE();
        STARS_ID = cm.bE();
        VOTES_ID = cm.bE();
        RATING_ID = cm.bE();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ChatListAdView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ChatListAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ChatListAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ChatListAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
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
        this.ratingLayout = new LinearLayout(p1);
        this.starsView = new ca(p1);
        this.votesLabel = new TextView(p1);
        this.disclaimerLabel = new TextView(p1);
        cm.a(this, "ad_view");
        cm.a(this.titleLabel, "title_text");
        cm.a(this.descriptionLabel, "description_text");
        cm.a(this.disclaimerLabel, "disclaimer_text");
        this.uiUtils = cm.x(p1);
        initView();
    }

    @NonNull
    public TextView safedk_ChatListAdView_getAdvertisingTextView_e9587bf77134f468ca9bd5eea79589c6() {
        return this.advertisingLabel;
    }

    @NonNull
    public TextView safedk_ChatListAdView_getAgeRestrictionTextView_6361f20d217b5acbf2ed5b8371029bd1() {
        return this.ageRestrictionLabel;
    }

    @NonNull
    public TextView safedk_ChatListAdView_getDescriptionTextView_caeecea05b9a169afd52e52fb579b809() {
        return this.descriptionLabel;
    }

    @NonNull
    public TextView safedk_ChatListAdView_getDisclaimerTextView_708621e7a56fc46b2981c5937a2e92c3() {
        return this.disclaimerLabel;
    }

    @NonNull
    public TextView safedk_ChatListAdView_getDomainOrCategoryTextView_81dc5940f733e6a0772269e26a18f03b() {
        return this.urlLabel;
    }

    @NonNull
    public ImageView safedk_ChatListAdView_getIconImageView_8af4512619356a1af039cf539405ea6f() {
        return this.iconImageView;
    }

    @NonNull
    public ca safedk_ChatListAdView_getStarsRatingView_f2993a67a9dab9ad80268152676b163e() {
        return this.starsView;
    }

    @NonNull
    public TextView safedk_ChatListAdView_getTitleTextView_237c24833cab11bf0cef44da7aa60411() {
        return this.titleLabel;
    }

    @NonNull
    public TextView safedk_ChatListAdView_getVotesTextView_09538345b4b4f27faf2373b6672b407d() {
        return this.votesLabel;
    }

    public void safedk_ChatListAdView_setupView_f0279ab871e620fd43b720c21dc46077(NativePromoBanner p0) {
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
                    this.ratingLayout.setVisibility(8);
                    cm.a(this.urlLabel, "category_text");
                }
            }
            ImageData icon = p0.getIcon();
            if (icon != null) {
                if (icon.getData() != null) {
                    this.iconImageView.setImageBitmap(icon.getData());
                } else {
                    this.iconImageView.setBackgroundColor(-1118482);
                    this.iconImageView.setPlaceholderWidth(icon.getWidth());
                    this.iconImageView.setPlaceholderHeight(icon.getHeight());
                }
            }
            this.titleLabel.setText(p0.getTitle());
            this.descriptionLabel.setText(p0.getDescription());
            this.advertisingLabel.setText(p0.getAdvertisingLabel());
            if (!TextUtils.isEmpty(p0.getAgeRestrictions())) {
                this.ageRestrictionLabel.setText(p0.getAgeRestrictions());
                cm.a(this.ageRestrictionLabel, "age_bordered");
            } else {
                this.ageRestrictionLabel.setVisibility(8);
            }
            String disclaimer = p0.getDisclaimer();
            if (!TextUtils.isEmpty(disclaimer)) {
                this.disclaimerLabel.setText(disclaimer);
            } else {
                this.disclaimerLabel.setVisibility(8);
            }
        }
    }

    public void safedk_ChatListAdView_loadImages_06db2dddbe59f0dcaa7519754bd9b1f9() {
        ImageData icon;
        if (this.banner != null && (icon = this.banner.getIcon()) != null) {
            if (icon.getData() == null) {
                ch.a(icon, this.iconImageView);
            } else {
                this.iconImageView.setImageBitmap(icon.getData());
            }
        }
    }

    private void safedk_ChatListAdView_initView_7665c946e374d69a15d762833e516f35() {
        setPadding(this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12));
        this.ageRestrictionLabel.setId(AGE_ID);
        this.ageRestrictionLabel.c(1, -7829368);
        this.ageRestrictionLabel.setPadding(this.uiUtils.n(2), 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = this.uiUtils.n(9);
        this.ageRestrictionLabel.setLayoutParams(layoutParams);
        this.ageRestrictionLabel.setTextColor(LETTERS_GREY);
        this.ageRestrictionLabel.c(1, LETTERS_GREY);
        this.ageRestrictionLabel.setBackgroundColor(0);
        this.advertisingLabel.setId(AD_ID);
        cm.a(this.advertisingLabel, "advertising_label");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, AGE_ID);
        this.advertisingLabel.setLayoutParams(layoutParams2);
        this.advertisingLabel.setTextSize(2, 14.0f);
        this.advertisingLabel.setTextColor(LETTERS_GREY);
        this.iconImageView.setId(ICON_ID);
        cm.a(this.iconImageView, "icon_image");
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(this.uiUtils.n(54), this.uiUtils.n(54));
        layoutParams3.addRule(3, AD_ID);
        layoutParams3.topMargin = this.uiUtils.n(2);
        this.iconImageView.setLayoutParams(layoutParams3);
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
        cm.a(this, "ad_view");
        cm.a(this.titleLabel, "title_text");
        this.titleLabel.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        this.titleLabel.setTextColor(-16777216);
        this.titleLabel.setTextSize(2, 16.0f);
        this.titleLabel.setTypeface(null, 1);
        this.urlLabel.setId(URL_ID);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = this.uiUtils.n(2);
        this.urlLabel.setLayoutParams(layoutParams5);
        this.urlLabel.setTextColor(LETTERS_GREY);
        this.urlLabel.setTextSize(2, 14.0f);
        this.descriptionLabel.setId(DESC_ID);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = this.uiUtils.n(2);
        this.descriptionLabel.setLayoutParams(layoutParams6);
        this.descriptionLabel.setTextColor(-16777216);
        this.descriptionLabel.setTextSize(2, 14.0f);
        this.ratingLayout.setId(RATING_ID);
        this.ratingLayout.setOrientation(0);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(3, TITLE_2_ID);
        this.ratingLayout.setLayoutParams(layoutParams7);
        this.starsView.setId(STARS_ID);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(this.uiUtils.n(73), this.uiUtils.n(12));
        layoutParams8.topMargin = this.uiUtils.n(4);
        layoutParams8.rightMargin = this.uiUtils.n(4);
        this.starsView.setLayoutParams(layoutParams8);
        this.votesLabel.setId(VOTES_ID);
        this.votesLabel.setTextColor(LETTERS_GREY);
        this.votesLabel.setTextSize(2, 14.0f);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(3, RATING_ID);
        this.disclaimerLabel.setLayoutParams(layoutParams9);
        this.disclaimerLabel.setTextColor(LETTERS_GREY);
        this.disclaimerLabel.setTextSize(2, 12.0f);
        cm.a(this, 0, -3806472);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, 0});
        gradientDrawable.setStroke(this.uiUtils.n(1), -3355444);
        gradientDrawable.setCornerRadius(this.uiUtils.n(1));
        GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3806472, -3806472});
        gradientDrawable2.setStroke(this.uiUtils.n(1), -3355444);
        gradientDrawable2.setCornerRadius(this.uiUtils.n(1));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
        stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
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
        LinearLayout linearLayout5 = this.labelsLayout;
        TextView textView5 = this.disclaimerLabel;
        if (textView5 != null) {
            linearLayout5.addView(textView5);
        }
        LinearLayout linearLayout6 = this.ratingLayout;
        if (linearLayout6 != null) {
            addView(linearLayout6);
        }
        LinearLayout linearLayout7 = this.ratingLayout;
        ca caVar = this.starsView;
        if (caVar != null) {
            linearLayout7.addView(caVar);
        }
        LinearLayout linearLayout8 = this.ratingLayout;
        TextView textView6 = this.votesLabel;
        if (textView6 != null) {
            linearLayout8.addView(textView6);
        }
    }
}
