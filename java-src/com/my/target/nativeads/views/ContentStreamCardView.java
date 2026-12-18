package com.my.target.nativeads.views;

import android.R;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.cm;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ContentStreamCardView extends LinearLayout implements PromoCardView {
    private static final int CTA_ID = 0;
    private static final int MARGIN_DP = 12;
    private static final int MEDIA_ID = 0;
    private static final int STANDARD_BLUE = -16748844;

    @Nullable
    private View.OnClickListener cardClickListener;

    @NonNull
    private final RelativeLayout containerLayout;

    @NonNull
    private final Button ctaButton;

    @NonNull
    private final TextView descriptionView;

    @NonNull
    private final View.OnClickListener elementClickListener;

    @NonNull
    private final MediaAdView mediaAdView;

    @NonNull
    private final LinearLayout textContainerLayout;

    @NonNull
    private final TextView titleView;

    @NonNull
    private final cm uiUtils;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;-><clinit>()V");
            safedk_ContentStreamCardView_clinit_16e9f84eee5ca40c3edc266d8153ca1c();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ContentStreamCardView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ View.OnClickListener access$000(ContentStreamCardView x0) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->access$000(Lcom/my/target/nativeads/views/ContentStreamCardView;)Landroid/view/View$OnClickListener;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (View.OnClickListener) DexBridge.generateEmptyObject("Landroid/view/View$OnClickListener;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->access$000(Lcom/my/target/nativeads/views/ContentStreamCardView;)Landroid/view/View$OnClickListener;");
        View.OnClickListener onClickListener = x0.cardClickListener;
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->access$000(Lcom/my/target/nativeads/views/ContentStreamCardView;)Landroid/view/View$OnClickListener;");
        return onClickListener;
    }

    private void initView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->initView()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->initView()V");
            safedk_ContentStreamCardView_initView_1f291c8a9bcbd1316e4772a17ea765cb();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->initView()V");
        }
    }

    @Override // com.my.target.nativeads.views.PromoCardView
    @NonNull
    public Button getCtaButtonView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->getCtaButtonView()Landroid/widget/Button;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new Button(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->getCtaButtonView()Landroid/widget/Button;");
        Button buttonSafedk_ContentStreamCardView_getCtaButtonView_92a36755c57c2cc0cf82d0d4362a8014 = safedk_ContentStreamCardView_getCtaButtonView_92a36755c57c2cc0cf82d0d4362a8014();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->getCtaButtonView()Landroid/widget/Button;");
        return buttonSafedk_ContentStreamCardView_getCtaButtonView_92a36755c57c2cc0cf82d0d4362a8014;
    }

    @Override // com.my.target.nativeads.views.PromoCardView
    @NonNull
    public TextView getDescriptionTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->getDescriptionTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->getDescriptionTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamCardView_getDescriptionTextView_d0bf83eba8f7ba6917fd434c14dca92d = safedk_ContentStreamCardView_getDescriptionTextView_d0bf83eba8f7ba6917fd434c14dca92d();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->getDescriptionTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamCardView_getDescriptionTextView_d0bf83eba8f7ba6917fd434c14dca92d;
    }

    @Override // com.my.target.nativeads.views.PromoCardView
    @NonNull
    public MediaAdView getMediaAdView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (MediaAdView) DexBridge.generateEmptyObject("Lcom/my/target/nativeads/views/MediaAdView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        MediaAdView mediaAdViewSafedk_ContentStreamCardView_getMediaAdView_72ab0f9a679c3e771502433cf2da4d42 = safedk_ContentStreamCardView_getMediaAdView_72ab0f9a679c3e771502433cf2da4d42();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->getMediaAdView()Lcom/my/target/nativeads/views/MediaAdView;");
        return mediaAdViewSafedk_ContentStreamCardView_getMediaAdView_72ab0f9a679c3e771502433cf2da4d42;
    }

    @Override // com.my.target.nativeads.views.PromoCardView
    @NonNull
    public TextView getTitleTextView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->getTitleTextView()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->getTitleTextView()Landroid/widget/TextView;");
        TextView textViewSafedk_ContentStreamCardView_getTitleTextView_1c8b5ae4e476f4266b7700513fcbd306 = safedk_ContentStreamCardView_getTitleTextView_1c8b5ae4e476f4266b7700513fcbd306();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->getTitleTextView()Landroid/widget/TextView;");
        return textViewSafedk_ContentStreamCardView_getTitleTextView_1c8b5ae4e476f4266b7700513fcbd306;
    }

    @Override // com.my.target.nativeads.views.PromoCardView
    @NonNull
    public View getView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->getView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->getView()Landroid/view/View;");
        View viewSafedk_ContentStreamCardView_getView_4c0a0f1261c27443a231b7bb4e710215 = safedk_ContentStreamCardView_getView_4c0a0f1261c27443a231b7bb4e710215();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->getView()Landroid/view/View;");
        return viewSafedk_ContentStreamCardView_getView_4c0a0f1261c27443a231b7bb4e710215;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onInterceptTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_ContentStreamCardView_onInterceptTouchEvent_15082a22ed9e551e38922afe12b1c9ae = safedk_ContentStreamCardView_onInterceptTouchEvent_15082a22ed9e551e38922afe12b1c9ae(ev);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_ContentStreamCardView_onInterceptTouchEvent_15082a22ed9e551e38922afe12b1c9ae;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener l) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setOnClickListener(l);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/ContentStreamCardView;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
        safedk_ContentStreamCardView_setOnClickListener_3958bb0bf0a1aff957c6c5c99fb20a68(l);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/ContentStreamCardView;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
    }

    static void safedk_ContentStreamCardView_clinit_16e9f84eee5ca40c3edc266d8153ca1c() {
        CTA_ID = cm.bE();
        MEDIA_ID = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ContentStreamCardView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/ContentStreamCardView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/ContentStreamCardView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.elementClickListener = new View.OnClickListener() { // from class: com.my.target.nativeads.views.ContentStreamCardView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ContentStreamCardView.access$000(ContentStreamCardView.this) != null) {
                    ContentStreamCardView.access$000(ContentStreamCardView.this).onClick(ContentStreamCardView.this);
                }
            }
        };
        this.mediaAdView = new MediaAdView(p1);
        this.titleView = new TextView(p1);
        this.descriptionView = new TextView(p1);
        this.containerLayout = new RelativeLayout(p1);
        this.ctaButton = new Button(p1);
        this.uiUtils = cm.x(p1);
        this.textContainerLayout = new LinearLayout(p1);
        cm.a(this, "card_view");
        cm.a(this.mediaAdView, "card_media_view");
        cm.a(this.titleView, "card_title_text");
        cm.a(this.descriptionView, "card_description_text");
        cm.a(this.ctaButton, "card_cta_text");
        initView();
    }

    @NonNull
    public MediaAdView safedk_ContentStreamCardView_getMediaAdView_72ab0f9a679c3e771502433cf2da4d42() {
        return this.mediaAdView;
    }

    @NonNull
    public TextView safedk_ContentStreamCardView_getTitleTextView_1c8b5ae4e476f4266b7700513fcbd306() {
        return this.titleView;
    }

    public void safedk_ContentStreamCardView_setOnClickListener_3958bb0bf0a1aff957c6c5c99fb20a68(View.OnClickListener p0) {
        this.cardClickListener = p0;
        super.setOnClickListener(p0);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setOnClickListener(this.elementClickListener);
        }
    }

    @NonNull
    public TextView safedk_ContentStreamCardView_getDescriptionTextView_d0bf83eba8f7ba6917fd434c14dca92d() {
        return this.descriptionView;
    }

    @NonNull
    public Button safedk_ContentStreamCardView_getCtaButtonView_92a36755c57c2cc0cf82d0d4362a8014() {
        return this.ctaButton;
    }

    @NonNull
    public View safedk_ContentStreamCardView_getView_4c0a0f1261c27443a231b7bb4e710215() {
        return this;
    }

    public boolean safedk_ContentStreamCardView_onInterceptTouchEvent_15082a22ed9e551e38922afe12b1c9ae(MotionEvent p0) {
        float x = p0.getX();
        float y = p0.getY();
        return x > ((float) this.mediaAdView.getLeft()) && x < ((float) this.mediaAdView.getRight()) && y > ((float) this.mediaAdView.getTop()) && y < ((float) this.mediaAdView.getBottom());
    }

    private void safedk_ContentStreamCardView_initView_1f291c8a9bcbd1316e4772a17ea765cb() {
        this.mediaAdView.setId(MEDIA_ID);
        setOrientation(1);
        setPadding(this.uiUtils.n(8), this.uiUtils.n(8), this.uiUtils.n(8), this.uiUtils.n(8));
        setClickable(true);
        cm.a(this, 0, -3806472);
        cm.a(this.containerLayout, 0, -3806472, -3355444, this.uiUtils.n(1), 0);
        this.ctaButton.setId(CTA_ID);
        this.ctaButton.setMaxEms(10);
        this.ctaButton.setLines(1);
        this.ctaButton.setEllipsize(TextUtils.TruncateAt.END);
        this.ctaButton.setPadding(this.uiUtils.n(10), 0, this.uiUtils.n(10), 0);
        this.ctaButton.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, this.uiUtils.n(30));
        layoutParams.addRule(11, -1);
        layoutParams.addRule(15, -1);
        layoutParams.setMargins(this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12), this.uiUtils.n(12));
        this.ctaButton.setLayoutParams(layoutParams);
        this.ctaButton.setTransformationMethod(null);
        if (Build.VERSION.SDK_INT >= 21) {
            this.ctaButton.setStateListAnimator(null);
        }
        this.ctaButton.setTextColor(STANDARD_BLUE);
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
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(0, CTA_ID);
        this.textContainerLayout.setLayoutParams(layoutParams2);
        this.textContainerLayout.setGravity(16);
        this.textContainerLayout.setOrientation(1);
        this.titleView.setTextColor(-16777216);
        this.titleView.setTextSize(2, 14.0f);
        this.titleView.setTypeface(null, 1);
        this.titleView.setLines(2);
        this.titleView.setEllipsize(TextUtils.TruncateAt.END);
        this.titleView.setPadding(this.uiUtils.n(12), this.uiUtils.n(6), this.uiUtils.n(1), this.uiUtils.n(1));
        this.descriptionView.setTextColor(-16777216);
        this.descriptionView.setTextSize(2, 12.0f);
        this.descriptionView.setLines(1);
        this.descriptionView.setEllipsize(TextUtils.TruncateAt.END);
        this.descriptionView.setPadding(this.uiUtils.n(12), this.uiUtils.n(1), this.uiUtils.n(1), this.uiUtils.n(12));
        MediaAdView mediaAdView = this.mediaAdView;
        if (mediaAdView != null) {
            addView(mediaAdView);
        }
        RelativeLayout relativeLayout = this.containerLayout;
        if (relativeLayout != null) {
            addView(relativeLayout);
        }
        RelativeLayout relativeLayout2 = this.containerLayout;
        Button button = this.ctaButton;
        if (button != null) {
            relativeLayout2.addView(button);
        }
        RelativeLayout relativeLayout3 = this.containerLayout;
        LinearLayout linearLayout = this.textContainerLayout;
        if (linearLayout != null) {
            relativeLayout3.addView(linearLayout);
        }
        LinearLayout linearLayout2 = this.textContainerLayout;
        TextView textView = this.titleView;
        if (textView != null) {
            linearLayout2.addView(textView);
        }
        LinearLayout linearLayout3 = this.textContainerLayout;
        TextView textView2 = this.descriptionView;
        if (textView2 != null) {
            linearLayout3.addView(textView2);
        }
    }
}
