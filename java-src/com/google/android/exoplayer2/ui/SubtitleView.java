package com.google.android.exoplayer2.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.text.CaptionStyleCompat;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class SubtitleView extends View implements TextOutput {
    public static final float DEFAULT_BOTTOM_PADDING_FRACTION = 0.08f;
    public static final float DEFAULT_TEXT_SIZE_FRACTION = 0.0533f;
    private boolean applyEmbeddedFontSizes;
    private boolean applyEmbeddedStyles;
    private float bottomPaddingFraction;
    private List<Cue> cues;
    private final List<SubtitlePainter> painters;
    private CaptionStyleCompat style;
    private float textSize;
    private int textSizeType;

    /* JADX WARN: Illegal instructions before constructor call */
    public SubtitleView(Context context) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SubtitleView(Context context, AttributeSet attrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    @TargetApi(19)
    private float getUserCaptionFontScaleV19() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->getUserCaptionFontScaleV19()F");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->getUserCaptionFontScaleV19()F");
        float fSafedk_SubtitleView_getUserCaptionFontScaleV19_82f19611b2a5a8add7d275a99a9ea4a5 = safedk_SubtitleView_getUserCaptionFontScaleV19_82f19611b2a5a8add7d275a99a9ea4a5();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->getUserCaptionFontScaleV19()F");
        return fSafedk_SubtitleView_getUserCaptionFontScaleV19_82f19611b2a5a8add7d275a99a9ea4a5;
    }

    @TargetApi(19)
    private CaptionStyleCompat getUserCaptionStyleV19() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->getUserCaptionStyleV19()Lcom/google/android/exoplayer2/text/CaptionStyleCompat;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->getUserCaptionStyleV19()Lcom/google/android/exoplayer2/text/CaptionStyleCompat;");
        CaptionStyleCompat captionStyleCompatSafedk_SubtitleView_getUserCaptionStyleV19_b2a9f27e25fd96132729d7891a87e0d2 = safedk_SubtitleView_getUserCaptionStyleV19_b2a9f27e25fd96132729d7891a87e0d2();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->getUserCaptionStyleV19()Lcom/google/android/exoplayer2/text/CaptionStyleCompat;");
        return captionStyleCompatSafedk_SubtitleView_getUserCaptionStyleV19_b2a9f27e25fd96132729d7891a87e0d2;
    }

    private float resolveCueTextSize(Cue cue, int rawViewHeight, int viewHeightMinusPadding) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->resolveCueTextSize(Lcom/google/android/exoplayer2/text/Cue;II)F");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->resolveCueTextSize(Lcom/google/android/exoplayer2/text/Cue;II)F");
        float fSafedk_SubtitleView_resolveCueTextSize_31baa639ab2cef334a44c26b64090be2 = safedk_SubtitleView_resolveCueTextSize_31baa639ab2cef334a44c26b64090be2(cue, rawViewHeight, viewHeightMinusPadding);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->resolveCueTextSize(Lcom/google/android/exoplayer2/text/Cue;II)F");
        return fSafedk_SubtitleView_resolveCueTextSize_31baa639ab2cef334a44c26b64090be2;
    }

    private float resolveTextSize(int textSizeType, float textSize, int rawViewHeight, int viewHeightMinusPadding) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->resolveTextSize(IFII)F");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->resolveTextSize(IFII)F");
        float fSafedk_SubtitleView_resolveTextSize_d543eb86a9c4ddc4a0e71fc3e1a0f7b3 = safedk_SubtitleView_resolveTextSize_d543eb86a9c4ddc4a0e71fc3e1a0f7b3(textSizeType, textSize, rawViewHeight, viewHeightMinusPadding);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->resolveTextSize(IFII)F");
        return fSafedk_SubtitleView_resolveTextSize_d543eb86a9c4ddc4a0e71fc3e1a0f7b3;
    }

    private void setTextSize(int textSizeType, float textSize) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setTextSize(IF)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setTextSize(IF)V");
            safedk_SubtitleView_setTextSize_203e1b0876dc6c1a6e4e80c9af1ea3b4(textSizeType, textSize);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setTextSize(IF)V");
        }
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->dispatchDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.dispatchDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->dispatchDraw(Landroid/graphics/Canvas;)V");
        safedk_SubtitleView_dispatchDraw_9036777feede6ced68bd3bc4a174c0b0(canvas);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->dispatchDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public void onCues(List<Cue> list) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->onCues(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->onCues(Ljava/util/List;)V");
            safedk_SubtitleView_onCues_2dab51ea0b21fa729d816959b289fe61(list);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->onCues(Ljava/util/List;)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setApplyEmbeddedFontSizes(boolean applyEmbeddedFontSizes) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setApplyEmbeddedFontSizes(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setApplyEmbeddedFontSizes(Z)V");
            safedk_SubtitleView_setApplyEmbeddedFontSizes_3213a9de2aa2e97c50eb58d05779f571(applyEmbeddedFontSizes);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setApplyEmbeddedFontSizes(Z)V");
        }
    }

    public void setApplyEmbeddedStyles(boolean applyEmbeddedStyles) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setApplyEmbeddedStyles(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setApplyEmbeddedStyles(Z)V");
            safedk_SubtitleView_setApplyEmbeddedStyles_5b8c63f963a746e2e350f29ef555a4d6(applyEmbeddedStyles);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setApplyEmbeddedStyles(Z)V");
        }
    }

    public void setBottomPaddingFraction(float bottomPaddingFraction) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setBottomPaddingFraction(F)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setBottomPaddingFraction(F)V");
            safedk_SubtitleView_setBottomPaddingFraction_e318af9af07c823bfd6ac775ec300e62(bottomPaddingFraction);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setBottomPaddingFraction(F)V");
        }
    }

    public void setCues(@Nullable List<Cue> list) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setCues(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setCues(Ljava/util/List;)V");
            safedk_SubtitleView_setCues_ad0280626c3eea34b23308c062aa62e9(list);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setCues(Ljava/util/List;)V");
        }
    }

    public void setFixedTextSize(int unit, float size) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setFixedTextSize(IF)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setFixedTextSize(IF)V");
            safedk_SubtitleView_setFixedTextSize_0491098915a6122099ea8ba11484bc97(unit, size);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setFixedTextSize(IF)V");
        }
    }

    public void setFractionalTextSize(float fractionOfHeight) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setFractionalTextSize(F)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setFractionalTextSize(F)V");
            safedk_SubtitleView_setFractionalTextSize_55fb72232532ea384300b189a087c75d(fractionOfHeight);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setFractionalTextSize(F)V");
        }
    }

    public void setFractionalTextSize(float fractionOfHeight, boolean ignorePadding) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setFractionalTextSize(FZ)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setFractionalTextSize(FZ)V");
            safedk_SubtitleView_setFractionalTextSize_f0a99aeb60aa4264d38341f15d395400(fractionOfHeight, ignorePadding);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setFractionalTextSize(FZ)V");
        }
    }

    public void setStyle(CaptionStyleCompat style) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setStyle(Lcom/google/android/exoplayer2/text/CaptionStyleCompat;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setStyle(Lcom/google/android/exoplayer2/text/CaptionStyleCompat;)V");
            safedk_SubtitleView_setStyle_677a3a1fef3ff8ed25ebc0b3c81797cc(style);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setStyle(Lcom/google/android/exoplayer2/text/CaptionStyleCompat;)V");
        }
    }

    public void setUserDefaultStyle() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setUserDefaultStyle()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setUserDefaultStyle()V");
            safedk_SubtitleView_setUserDefaultStyle_84d221d39b3b8bd732b39d33f6598871();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setUserDefaultStyle()V");
        }
    }

    public void setUserDefaultTextSize() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;->setUserDefaultTextSize()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/SubtitleView;->setUserDefaultTextSize()V");
            safedk_SubtitleView_setUserDefaultTextSize_6ddeb3f27702fa180fdbfc5db4f88af8();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/SubtitleView;->setUserDefaultTextSize()V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SubtitleView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SubtitleView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/SubtitleView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.painters = new ArrayList();
        this.textSizeType = 0;
        this.textSize = 0.0533f;
        this.applyEmbeddedStyles = true;
        this.applyEmbeddedFontSizes = true;
        this.style = CaptionStyleCompat.DEFAULT;
        this.bottomPaddingFraction = 0.08f;
    }

    public void safedk_SubtitleView_onCues_2dab51ea0b21fa729d816959b289fe61(List<Cue> cues) {
        setCues(cues);
    }

    public void safedk_SubtitleView_setCues_ad0280626c3eea34b23308c062aa62e9(List<Cue> cues) {
        if (this.cues != cues) {
            this.cues = cues;
            int cueCount = cues == null ? 0 : cues.size();
            while (this.painters.size() < cueCount) {
                this.painters.add(new SubtitlePainter(getContext()));
            }
            invalidate();
        }
    }

    public void safedk_SubtitleView_setFixedTextSize_0491098915a6122099ea8ba11484bc97(int p0, float p1) {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        setTextSize(2, TypedValue.applyDimension(p0, p1, resources.getDisplayMetrics()));
    }

    public void safedk_SubtitleView_setUserDefaultTextSize_6ddeb3f27702fa180fdbfc5db4f88af8() {
        float fontScale = (Util.SDK_INT < 19 || isInEditMode()) ? 1.0f : getUserCaptionFontScaleV19();
        setFractionalTextSize(0.0533f * fontScale);
    }

    public void safedk_SubtitleView_setFractionalTextSize_55fb72232532ea384300b189a087c75d(float p0) {
        setFractionalTextSize(p0, false);
    }

    public void safedk_SubtitleView_setFractionalTextSize_f0a99aeb60aa4264d38341f15d395400(float p0, boolean p1) {
        setTextSize(p1 ? 1 : 0, p0);
    }

    private void safedk_SubtitleView_setTextSize_203e1b0876dc6c1a6e4e80c9af1ea3b4(int p0, float p1) {
        if (this.textSizeType != p0 || this.textSize != p1) {
            this.textSizeType = p0;
            this.textSize = p1;
            invalidate();
        }
    }

    public void safedk_SubtitleView_setApplyEmbeddedStyles_5b8c63f963a746e2e350f29ef555a4d6(boolean p0) {
        if (this.applyEmbeddedStyles != p0 || this.applyEmbeddedFontSizes != p0) {
            this.applyEmbeddedStyles = p0;
            this.applyEmbeddedFontSizes = p0;
            invalidate();
        }
    }

    public void safedk_SubtitleView_setApplyEmbeddedFontSizes_3213a9de2aa2e97c50eb58d05779f571(boolean p0) {
        if (this.applyEmbeddedFontSizes != p0) {
            this.applyEmbeddedFontSizes = p0;
            invalidate();
        }
    }

    public void safedk_SubtitleView_setUserDefaultStyle_84d221d39b3b8bd732b39d33f6598871() {
        setStyle((Util.SDK_INT < 19 || isInEditMode()) ? CaptionStyleCompat.DEFAULT : getUserCaptionStyleV19());
    }

    public void safedk_SubtitleView_setStyle_677a3a1fef3ff8ed25ebc0b3c81797cc(CaptionStyleCompat p0) {
        if (this.style != p0) {
            this.style = p0;
            invalidate();
        }
    }

    public void safedk_SubtitleView_setBottomPaddingFraction_e318af9af07c823bfd6ac775ec300e62(float p0) {
        if (this.bottomPaddingFraction != p0) {
            this.bottomPaddingFraction = p0;
            invalidate();
        }
    }

    public void safedk_SubtitleView_dispatchDraw_9036777feede6ced68bd3bc4a174c0b0(Canvas p0) {
        int cueCount = this.cues == null ? 0 : this.cues.size();
        int rawTop = getTop();
        int rawBottom = getBottom();
        int left = getLeft() + getPaddingLeft();
        int top = rawTop + getPaddingTop();
        int right = getRight() - getPaddingRight();
        int bottom = rawBottom - getPaddingBottom();
        if (bottom > top && right > left) {
            int rawViewHeight = rawBottom - rawTop;
            int viewHeightMinusPadding = bottom - top;
            float defaultViewTextSizePx = resolveTextSize(this.textSizeType, this.textSize, rawViewHeight, viewHeightMinusPadding);
            if (defaultViewTextSizePx > 0.0f) {
                for (int i = 0; i < cueCount; i++) {
                    Cue cue = this.cues.get(i);
                    float cueTextSizePx = resolveCueTextSize(cue, rawViewHeight, viewHeightMinusPadding);
                    SubtitlePainter painter = this.painters.get(i);
                    painter.draw(cue, this.applyEmbeddedStyles, this.applyEmbeddedFontSizes, this.style, defaultViewTextSizePx, cueTextSizePx, this.bottomPaddingFraction, p0, left, top, right, bottom);
                }
            }
        }
    }

    private float safedk_SubtitleView_resolveCueTextSize_31baa639ab2cef334a44c26b64090be2(Cue p0, int p1, int p2) {
        if (p0.textSizeType == Integer.MIN_VALUE || p0.textSize == Float.MIN_VALUE) {
            return 0.0f;
        }
        float defaultCueTextSizePx = resolveTextSize(p0.textSizeType, p0.textSize, p1, p2);
        return Math.max(defaultCueTextSizePx, 0.0f);
    }

    private float safedk_SubtitleView_resolveTextSize_d543eb86a9c4ddc4a0e71fc3e1a0f7b3(int p0, float p1, int p2, int p3) {
        switch (p0) {
            case 0:
                return p1 * p3;
            case 1:
                return p1 * p2;
            case 2:
                return p1;
            default:
                return Float.MIN_VALUE;
        }
    }

    @TargetApi(19)
    private float safedk_SubtitleView_getUserCaptionFontScaleV19_82f19611b2a5a8add7d275a99a9ea4a5() {
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return captioningManager.getFontScale();
    }

    @TargetApi(19)
    private CaptionStyleCompat safedk_SubtitleView_getUserCaptionStyleV19_b2a9f27e25fd96132729d7891a87e0d2() {
        CaptioningManager captioningManager = (CaptioningManager) getContext().getSystemService("captioning");
        return CaptionStyleCompat.createFromCaptionStyle(captioningManager.getUserStyle());
    }
}
