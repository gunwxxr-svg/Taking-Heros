package com.my.target.nativeads.views;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PorterDuff;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.my.target.bv;
import com.my.target.cm;
import com.my.target.core.resources.a;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class MediaAdView extends RelativeLayout {
    private static final int BUTTON_ID = 0;
    public static final int COLOR_PLACEHOLDER_GRAY = -1118482;
    private static final int IMAGE_ID = 0;
    private static final int PROGRESS_ID = 0;

    @NonNull
    private final bv imageView;
    private int placeholderHeight;
    private int placeholderWidth;

    @NonNull
    private final bv playButton;

    @NonNull
    private final ProgressBar progressBar;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;-><clinit>()V");
            safedk_MediaAdView_clinit_e9b3ea8cf87bf96b23bfb80b348fdf9e();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaAdView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaAdView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaAdView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    private void initViews(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;->initViews(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;->initViews(Landroid/content/Context;)V");
            safedk_MediaAdView_initViews_7f151659e9b652050cb5dc560a240268(context);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;->initViews(Landroid/content/Context;)V");
        }
    }

    @NonNull
    public ImageView getImageView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;->getImageView()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;->getImageView()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_MediaAdView_getImageView_06ec4347b898e9e9e29828301fbde538 = safedk_MediaAdView_getImageView_06ec4347b898e9e9e29828301fbde538();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;->getImageView()Landroid/widget/ImageView;");
        return imageViewSafedk_MediaAdView_getImageView_06ec4347b898e9e9e29828301fbde538;
    }

    @NonNull
    public View getPlayButtonView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;->getPlayButtonView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;->getPlayButtonView()Landroid/view/View;");
        View viewSafedk_MediaAdView_getPlayButtonView_8d678887dab132a2fa16b1e607dd72d0 = safedk_MediaAdView_getPlayButtonView_8d678887dab132a2fa16b1e607dd72d0();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;->getPlayButtonView()Landroid/view/View;");
        return viewSafedk_MediaAdView_getPlayButtonView_8d678887dab132a2fa16b1e607dd72d0;
    }

    @NonNull
    public ProgressBar getProgressBarView() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;->getProgressBarView()Landroid/widget/ProgressBar;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return new ProgressBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;->getProgressBarView()Landroid/widget/ProgressBar;");
        ProgressBar progressBarSafedk_MediaAdView_getProgressBarView_5ef5c31c83ef7e1a8d0016ac38921b73 = safedk_MediaAdView_getProgressBarView_5ef5c31c83ef7e1a8d0016ac38921b73();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;->getProgressBarView()Landroid/widget/ProgressBar;");
        return progressBarSafedk_MediaAdView_getProgressBarView_5ef5c31c83ef7e1a8d0016ac38921b73;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;->onMeasure(II)V");
            safedk_MediaAdView_onMeasure_c4388864f5438a9bc346fa82f8e669e9(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_MediaAdView_onTouchEvent_45a52003e76d49c272ab650e6873830d = safedk_MediaAdView_onTouchEvent_45a52003e76d49c272ab650e6873830d(event);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_MediaAdView_onTouchEvent_45a52003e76d49c272ab650e6873830d;
    }

    public void setPlaceHolderDimension(int placeholderWidth, int placeholderHeight) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;->setPlaceHolderDimension(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/MediaAdView;->setPlaceHolderDimension(II)V");
            safedk_MediaAdView_setPlaceHolderDimension_6b0cafe1c021a394d7cb1b8b754ae7e3(placeholderWidth, placeholderHeight);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/MediaAdView;->setPlaceHolderDimension(II)V");
        }
    }

    static void safedk_MediaAdView_clinit_e9b3ea8cf87bf96b23bfb80b348fdf9e() {
        IMAGE_ID = cm.bE();
        BUTTON_ID = cm.bE();
        PROGRESS_ID = cm.bE();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.imageView = new bv(p1);
        this.playButton = new bv(p1);
        this.progressBar = new ProgressBar(p1, null, R.attr.progressBarStyle);
        initViews(p1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaAdView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.imageView = new bv(p1);
        this.playButton = new bv(p1);
        this.progressBar = new ProgressBar(p1, null, R.attr.progressBarStyle);
        initViews(p1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaAdView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/MediaAdView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.imageView = new bv(p1);
        this.playButton = new bv(p1);
        this.progressBar = new ProgressBar(p1, null, R.attr.progressBarStyle);
        initViews(p1);
    }

    @NonNull
    public ProgressBar safedk_MediaAdView_getProgressBarView_5ef5c31c83ef7e1a8d0016ac38921b73() {
        return this.progressBar;
    }

    @NonNull
    public ImageView safedk_MediaAdView_getImageView_06ec4347b898e9e9e29828301fbde538() {
        return this.imageView;
    }

    @NonNull
    public View safedk_MediaAdView_getPlayButtonView_8d678887dab132a2fa16b1e607dd72d0() {
        return this.playButton;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean safedk_MediaAdView_onTouchEvent_45a52003e76d49c272ab650e6873830d(MotionEvent p0) {
        super.onTouchEvent(p0);
        return true;
    }

    public void safedk_MediaAdView_setPlaceHolderDimension_6b0cafe1c021a394d7cb1b8b754ae7e3(int p0, int p1) {
        this.placeholderWidth = p0;
        this.placeholderHeight = p1;
    }

    protected void safedk_MediaAdView_onMeasure_c4388864f5438a9bc346fa82f8e669e9(int p0, int p1) {
        int iRound;
        int iRound2;
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        int mode2 = View.MeasureSpec.getMode(p1);
        int size2 = View.MeasureSpec.getSize(p1);
        int i = mode == 0 ? Integer.MIN_VALUE : mode;
        if (mode2 == 0) {
            mode2 = Integer.MIN_VALUE;
        }
        if (this.placeholderHeight == 0 || this.placeholderWidth == 0) {
            super.onMeasure(p0, p1);
            return;
        }
        float f = this.placeholderWidth / this.placeholderHeight;
        float f2 = 0.0f;
        if (size2 != 0) {
            f2 = size / size2;
        }
        if (i == 1073741824 && mode2 == 1073741824) {
            iRound = size;
            iRound2 = size2;
        } else if (i == Integer.MIN_VALUE && mode2 == Integer.MIN_VALUE) {
            if (f < f2) {
                iRound = Math.round(size2 * f);
                if (size <= 0 || iRound <= size) {
                    iRound2 = size2;
                } else {
                    iRound = size;
                    iRound2 = Math.round(size / f);
                }
            } else {
                int iRound3 = Math.round(size / f);
                if (size2 <= 0 || iRound3 <= size2) {
                    iRound = size;
                    iRound2 = iRound3;
                } else {
                    iRound = Math.round(size2 * f);
                    iRound2 = size2;
                }
            }
        } else if (i == Integer.MIN_VALUE && mode2 == 1073741824) {
            iRound = Math.round(size2 * f);
            if (size <= 0 || iRound <= size) {
                iRound2 = size2;
            } else {
                iRound = size;
                iRound2 = Math.round(size / f);
            }
        } else if (i == 1073741824 && mode2 == Integer.MIN_VALUE) {
            int iRound4 = Math.round(size / f);
            if (size2 <= 0 || iRound4 <= size2) {
                iRound = size;
                iRound2 = iRound4;
            } else {
                iRound = Math.round(size2 * f);
                iRound2 = size2;
            }
        } else {
            iRound = 0;
            iRound2 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(iRound, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824));
    }

    private void safedk_MediaAdView_initViews_7f151659e9b652050cb5dc560a240268(Context p0) {
        cm.a(this.imageView, "media_image");
        this.imageView.setId(IMAGE_ID);
        cm.a(this.progressBar, "progress_bar");
        this.progressBar.setId(PROGRESS_ID);
        cm.a(this.playButton, "play_button");
        this.playButton.setId(BUTTON_ID);
        setBackgroundColor(COLOR_PLACEHOLDER_GRAY);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        View view = this.imageView;
        if (view != null) {
            addView(view, layoutParams);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        this.progressBar.setVisibility(8);
        this.progressBar.getIndeterminateDrawable().setColorFilter(-16733198, PorterDuff.Mode.SRC_ATOP);
        View view2 = this.progressBar;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        cm cmVarX = cm.x(p0);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13, -1);
        this.playButton.setImageBitmap(a.getPlayIcon(cmVarX.n(64)));
        this.playButton.setVisibility(8);
        View view3 = this.playButton;
        if (view3 != null) {
            addView(view3, layoutParams3);
        }
    }
}
