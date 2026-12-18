package com.my.target.nativeads.views;

import android.content.Context;
import android.graphics.Color;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.bu;
import com.my.target.ca;
import com.my.target.cm;
import com.my.target.g;
import com.my.target.nativeads.banners.NativePromoBanner;
import com.my.target.nativeads.factories.NativeViewsFactory;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ContentWallAdView extends RelativeLayout {
    private static final int AD_ID = 0;
    private static final int AGE_ID = 0;
    private static final int IMAGE_ID = 0;
    private static final int STARS_ID = 0;
    private static final int VOTES_ID = 0;

    @NonNull
    private final TextView advertisingLabel;

    @NonNull
    private final bu ageRestrictionLabel;

    @Nullable
    private NativePromoBanner banner;

    @NonNull
    private final MediaAdView mediaAdView;

    @NonNull
    private final ca starsView;

    @NonNull
    private final cm uiUtils;

    @NonNull
    private final TextView votesLabel;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentWallAdView;-><clinit>()V");
            safedk_ContentWallAdView_clinit_0a087a7f7abcbcd6ba0ccb69cac580b9();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentWallAdView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentWallAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentWallAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void initView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;->initView()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentWallAdView;->initView()V");
            safedk_ContentWallAdView_initView_6570a17ddb7840c0fb03861bcce1215f();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;->initView()V");
        }
    }

    @NonNull
    public TextView getAdvertisingTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentWallAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentWallAdView_getAdvertisingTextView_856b305bdf3245cb4a15c4f06e7793b3 = safedk_ContentWallAdView_getAdvertisingTextView_856b305bdf3245cb4a15c4f06e7793b3();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;->getAdvertisingTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentWallAdView_getAdvertisingTextView_856b305bdf3245cb4a15c4f06e7793b3;
    }

    @NonNull
    public TextView getAgeRestrictionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentWallAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentWallAdView_getAgeRestrictionTextView_f049293c5db28c92fad1fa476ca0267f = safedk_ContentWallAdView_getAgeRestrictionTextView_f049293c5db28c92fad1fa476ca0267f();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;->getAgeRestrictionTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentWallAdView_getAgeRestrictionTextView_f049293c5db28c92fad1fa476ca0267f;
    }

    @NonNull
    public MediaAdView getMediaAdView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (MediaAdView) DexBridge.generateEmptyObject("Lcom/my/target/nativeads/views/MediaAdView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentWallAdView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        MediaAdView mediaAdViewSafedk_ContentWallAdView_getMediaAdView_161fb4bb123b2d1a5d34a02545730403 = safedk_ContentWallAdView_getMediaAdView_161fb4bb123b2d1a5d34a02545730403();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        return mediaAdViewSafedk_ContentWallAdView_getMediaAdView_161fb4bb123b2d1a5d34a02545730403;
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentWallAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
            safedk_ContentWallAdView_setupView_767a980450adbb3d6c4ef4931deeb806(banner);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentWallAdView;->setupView(Lcom/my/target/nativeads/banners/NativePromoBanner;)V");
        }
    }

    static void safedk_ContentWallAdView_clinit_0a087a7f7abcbcd6ba0ccb69cac580b9() {
        AGE_ID = cm.bE();
        AD_ID = cm.bE();
        IMAGE_ID = cm.bE();
        STARS_ID = cm.bE();
        VOTES_ID = cm.bE();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ContentWallAdView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ContentWallAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ContentWallAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ContentWallAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.ageRestrictionLabel = new bu(p1);
        this.advertisingLabel = new TextView(p1);
        this.mediaAdView = NativeViewsFactory.getMediaAdView(p1);
        this.starsView = new ca(p1);
        this.votesLabel = new TextView(p1);
        this.uiUtils = cm.x(p1);
        cm.a(this, "ad_view");
        cm.a(this.ageRestrictionLabel, "age_border");
        cm.a(this.advertisingLabel, "advertising_label");
        cm.a(this.mediaAdView, "media_view");
        cm.a(this.starsView, "rating_view");
        cm.a(this.votesLabel, "votes_text");
        initView();
    }

    @NonNull
    public TextView safedk_ContentWallAdView_getAdvertisingTextView_856b305bdf3245cb4a15c4f06e7793b3() {
        return this.advertisingLabel;
    }

    @NonNull
    public TextView safedk_ContentWallAdView_getAgeRestrictionTextView_f049293c5db28c92fad1fa476ca0267f() {
        return this.ageRestrictionLabel;
    }

    @NonNull
    public MediaAdView safedk_ContentWallAdView_getMediaAdView_161fb4bb123b2d1a5d34a02545730403() {
        return this.mediaAdView;
    }

    public void safedk_ContentWallAdView_setupView_767a980450adbb3d6c4ef4931deeb806(NativePromoBanner p0) {
        if (p0 != null) {
            this.banner = p0;
            g.a("Setup banner");
            String ageRestrictions = p0.getAgeRestrictions();
            if (ageRestrictions != null) {
                if (ageRestrictions.length() > 0) {
                    this.ageRestrictionLabel.setText(ageRestrictions);
                } else {
                    this.ageRestrictionLabel.setVisibility(8);
                    this.advertisingLabel.setPadding(0, 0, 0, 0);
                }
            }
            this.ageRestrictionLabel.setText(ageRestrictions);
            this.advertisingLabel.setText(p0.getAdvertisingLabel());
        }
    }

    private void safedk_ContentWallAdView_initView_6570a17ddb7840c0fb03861bcce1215f() {
        setPadding(this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12));
        this.ageRestrictionLabel.setId(AGE_ID);
        this.ageRestrictionLabel.setPadding(this.uiUtils.n(2), 0, 0, 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = this.uiUtils.n(9);
        this.ageRestrictionLabel.setLayoutParams(layoutParams);
        this.ageRestrictionLabel.setTextColor(-1);
        this.ageRestrictionLabel.c(1, -1);
        this.advertisingLabel.setId(AD_ID);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(1, AGE_ID);
        this.advertisingLabel.setLayoutParams(layoutParams2);
        this.advertisingLabel.setTextColor(-1);
        this.advertisingLabel.setPadding(this.uiUtils.n(3), 0, 0, 0);
        this.mediaAdView.setId(IMAGE_ID);
        this.mediaAdView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        this.starsView.setId(STARS_ID);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(this.uiUtils.n(73), this.uiUtils.n(12));
        layoutParams3.topMargin = this.uiUtils.n(4);
        layoutParams3.rightMargin = this.uiUtils.n(4);
        this.starsView.setLayoutParams(layoutParams3);
        this.votesLabel.setId(VOTES_ID);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setPadding(this.uiUtils.n(3), this.uiUtils.n(3), this.uiUtils.n(3), this.uiUtils.n(3));
        linearLayout.setBackgroundColor(Color.parseColor("#55000000"));
        linearLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        cm.a(this, 0, -3806472);
        setClickable(true);
        View view = this.mediaAdView;
        if (view != null) {
            addView(view);
        }
        bu buVar = this.ageRestrictionLabel;
        if (buVar != null) {
            linearLayout.addView(buVar);
        }
        TextView textView = this.advertisingLabel;
        if (textView != null) {
            linearLayout.addView(textView);
            if (linearLayout == null) {
                return;
            }
        }
        addView(linearLayout);
    }
}
