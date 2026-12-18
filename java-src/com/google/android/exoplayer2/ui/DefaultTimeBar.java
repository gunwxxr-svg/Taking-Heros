package com.google.android.exoplayer2.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.annotation.ColorInt;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Formatter;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultTimeBar extends View implements TimeBar {
    private static final String ACCESSIBILITY_CLASS_NAME = "android.widget.SeekBar";
    public static final int DEFAULT_AD_MARKER_COLOR = -1291845888;
    public static final int DEFAULT_AD_MARKER_WIDTH_DP = 4;
    public static final int DEFAULT_BAR_HEIGHT_DP = 4;
    private static final int DEFAULT_INCREMENT_COUNT = 20;
    public static final int DEFAULT_PLAYED_COLOR = -1;
    public static final int DEFAULT_SCRUBBER_DISABLED_SIZE_DP = 0;
    public static final int DEFAULT_SCRUBBER_DRAGGED_SIZE_DP = 16;
    public static final int DEFAULT_SCRUBBER_ENABLED_SIZE_DP = 12;
    public static final int DEFAULT_TOUCH_TARGET_HEIGHT_DP = 26;
    private static final int FINE_SCRUB_RATIO = 3;
    private static final int FINE_SCRUB_Y_THRESHOLD_DP = -50;
    private static final long STOP_SCRUBBING_TIMEOUT_MS = 1000;
    private int adGroupCount;

    @Nullable
    private long[] adGroupTimesMs;
    private final Paint adMarkerPaint;
    private final int adMarkerWidth;
    private final int barHeight;
    private final Rect bufferedBar;
    private final Paint bufferedPaint;
    private long bufferedPosition;
    private long duration;
    private final int fineScrubYThreshold;
    private final StringBuilder formatBuilder;
    private final Formatter formatter;
    private int keyCountIncrement;
    private long keyTimeIncrement;
    private int lastCoarseScrubXPosition;
    private final CopyOnWriteArraySet<TimeBar.OnScrubListener> listeners;
    private final int[] locationOnScreen;

    @Nullable
    private boolean[] playedAdGroups;
    private final Paint playedAdMarkerPaint;
    private final Paint playedPaint;
    private long position;
    private final Rect progressBar;
    private long scrubPosition;
    private final Rect scrubberBar;
    private final int scrubberDisabledSize;
    private final int scrubberDraggedSize;

    @Nullable
    private final Drawable scrubberDrawable;
    private final int scrubberEnabledSize;
    private final int scrubberPadding;
    private final Paint scrubberPaint;
    private boolean scrubbing;
    private final Rect seekBounds;
    private final Runnable stopScrubbingRunnable;
    private final Point touchPosition;
    private final int touchTargetHeight;
    private final Paint unplayedPaint;

    /* JADX WARN: Illegal instructions before constructor call */
    public DefaultTimeBar(Context context, AttributeSet attrs) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    static /* synthetic */ void access$000(DefaultTimeBar x0, boolean x1) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->access$000(Lcom/google/android/exoplayer2/ui/DefaultTimeBar;Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->access$000(Lcom/google/android/exoplayer2/ui/DefaultTimeBar;Z)V");
            x0.stopScrubbing(x1);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->access$000(Lcom/google/android/exoplayer2/ui/DefaultTimeBar;Z)V");
        }
    }

    private static int dpToPx(DisplayMetrics displayMetrics, int dps) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->dpToPx(Landroid/util/DisplayMetrics;I)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->dpToPx(Landroid/util/DisplayMetrics;I)I");
        int iSafedk_DefaultTimeBar_dpToPx_3d68fad228d007dce5643e72e162151f = safedk_DefaultTimeBar_dpToPx_3d68fad228d007dce5643e72e162151f(displayMetrics, dps);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->dpToPx(Landroid/util/DisplayMetrics;I)I");
        return iSafedk_DefaultTimeBar_dpToPx_3d68fad228d007dce5643e72e162151f;
    }

    private void drawPlayhead(Canvas canvas) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawPlayhead(Landroid/graphics/Canvas;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawPlayhead(Landroid/graphics/Canvas;)V");
            safedk_DefaultTimeBar_drawPlayhead_6a7e9f5654264a8ffa1eba8922fa1956(canvas);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawPlayhead(Landroid/graphics/Canvas;)V");
        }
    }

    private void drawTimeBar(Canvas canvas) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawTimeBar(Landroid/graphics/Canvas;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawTimeBar(Landroid/graphics/Canvas;)V");
            safedk_DefaultTimeBar_drawTimeBar_d22cae086b85ea5c677676758ec068e2(canvas);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawTimeBar(Landroid/graphics/Canvas;)V");
        }
    }

    public static int getDefaultBufferedColor(int playedColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultBufferedColor(I)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultBufferedColor(I)I");
        int iSafedk_DefaultTimeBar_getDefaultBufferedColor_c8ca51e43fba6dbc53b46efb5c923024 = safedk_DefaultTimeBar_getDefaultBufferedColor_c8ca51e43fba6dbc53b46efb5c923024(playedColor);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultBufferedColor(I)I");
        return iSafedk_DefaultTimeBar_getDefaultBufferedColor_c8ca51e43fba6dbc53b46efb5c923024;
    }

    public static int getDefaultPlayedAdMarkerColor(int adMarkerColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultPlayedAdMarkerColor(I)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultPlayedAdMarkerColor(I)I");
        int iSafedk_DefaultTimeBar_getDefaultPlayedAdMarkerColor_77e31e54d8994a29831bdb24f0b0ec7d = safedk_DefaultTimeBar_getDefaultPlayedAdMarkerColor_77e31e54d8994a29831bdb24f0b0ec7d(adMarkerColor);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultPlayedAdMarkerColor(I)I");
        return iSafedk_DefaultTimeBar_getDefaultPlayedAdMarkerColor_77e31e54d8994a29831bdb24f0b0ec7d;
    }

    public static int getDefaultScrubberColor(int playedColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultScrubberColor(I)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultScrubberColor(I)I");
        int iSafedk_DefaultTimeBar_getDefaultScrubberColor_a6d57b6944cd1dcaeec040c707163402 = safedk_DefaultTimeBar_getDefaultScrubberColor_a6d57b6944cd1dcaeec040c707163402(playedColor);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultScrubberColor(I)I");
        return iSafedk_DefaultTimeBar_getDefaultScrubberColor_a6d57b6944cd1dcaeec040c707163402;
    }

    public static int getDefaultUnplayedColor(int playedColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultUnplayedColor(I)I");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultUnplayedColor(I)I");
        int iSafedk_DefaultTimeBar_getDefaultUnplayedColor_9a770ec2810a7932e520f240467d47c8 = safedk_DefaultTimeBar_getDefaultUnplayedColor_9a770ec2810a7932e520f240467d47c8(playedColor);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getDefaultUnplayedColor(I)I");
        return iSafedk_DefaultTimeBar_getDefaultUnplayedColor_9a770ec2810a7932e520f240467d47c8;
    }

    private long getPositionIncrement() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getPositionIncrement()J");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getPositionIncrement()J");
        long jSafedk_DefaultTimeBar_getPositionIncrement_dfe24db3a012a335c11279d6982d7a53 = safedk_DefaultTimeBar_getPositionIncrement_dfe24db3a012a335c11279d6982d7a53();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getPositionIncrement()J");
        return jSafedk_DefaultTimeBar_getPositionIncrement_dfe24db3a012a335c11279d6982d7a53;
    }

    private String getProgressText() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getProgressText()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getProgressText()Ljava/lang/String;");
        String strSafedk_DefaultTimeBar_getProgressText_f1be5e4a13de740b5f3c062aa91ab770 = safedk_DefaultTimeBar_getProgressText_f1be5e4a13de740b5f3c062aa91ab770();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getProgressText()Ljava/lang/String;");
        return strSafedk_DefaultTimeBar_getProgressText_f1be5e4a13de740b5f3c062aa91ab770;
    }

    private long getScrubberPosition() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getScrubberPosition()J");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getScrubberPosition()J");
        long jSafedk_DefaultTimeBar_getScrubberPosition_7e6c77dc057304de735d558950d2d1d8 = safedk_DefaultTimeBar_getScrubberPosition_7e6c77dc057304de735d558950d2d1d8();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->getScrubberPosition()J");
        return jSafedk_DefaultTimeBar_getScrubberPosition_7e6c77dc057304de735d558950d2d1d8;
    }

    private boolean isInSeekBar(float x, float y) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->isInSeekBar(FF)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->isInSeekBar(FF)Z");
        boolean zSafedk_DefaultTimeBar_isInSeekBar_82ea2ca52b0afe2f8b4bc2fab3c6836b = safedk_DefaultTimeBar_isInSeekBar_82ea2ca52b0afe2f8b4bc2fab3c6836b(x, y);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->isInSeekBar(FF)Z");
        return zSafedk_DefaultTimeBar_isInSeekBar_82ea2ca52b0afe2f8b4bc2fab3c6836b;
    }

    @TargetApi(16)
    private void maybeSetImportantForAccessibilityV16() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->maybeSetImportantForAccessibilityV16()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->maybeSetImportantForAccessibilityV16()V");
            safedk_DefaultTimeBar_maybeSetImportantForAccessibilityV16_f7015eab94c5d574306a9aefdd82fc09();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->maybeSetImportantForAccessibilityV16()V");
        }
    }

    private void positionScrubber(float xPosition) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->positionScrubber(F)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->positionScrubber(F)V");
            safedk_DefaultTimeBar_positionScrubber_3274944a00ccd4df83031f773f04a182(xPosition);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->positionScrubber(F)V");
        }
    }

    private Point resolveRelativeTouchPosition(MotionEvent motionEvent) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->resolveRelativeTouchPosition(Landroid/view/MotionEvent;)Landroid/graphics/Point;");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return (Point) DexBridge.generateEmptyObject("Landroid/graphics/Point;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->resolveRelativeTouchPosition(Landroid/view/MotionEvent;)Landroid/graphics/Point;");
        Point pointSafedk_DefaultTimeBar_resolveRelativeTouchPosition_210f767c1929be36185811c050d35388 = safedk_DefaultTimeBar_resolveRelativeTouchPosition_210f767c1929be36185811c050d35388(motionEvent);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->resolveRelativeTouchPosition(Landroid/view/MotionEvent;)Landroid/graphics/Point;");
        return pointSafedk_DefaultTimeBar_resolveRelativeTouchPosition_210f767c1929be36185811c050d35388;
    }

    private boolean scrubIncrementally(long positionChange) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->scrubIncrementally(J)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->scrubIncrementally(J)Z");
        boolean zSafedk_DefaultTimeBar_scrubIncrementally_315ca9433148dd3581a26b53f970130a = safedk_DefaultTimeBar_scrubIncrementally_315ca9433148dd3581a26b53f970130a(positionChange);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->scrubIncrementally(J)Z");
        return zSafedk_DefaultTimeBar_scrubIncrementally_315ca9433148dd3581a26b53f970130a;
    }

    private boolean setDrawableLayoutDirection(Drawable drawable) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDrawableLayoutDirection(Landroid/graphics/drawable/Drawable;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDrawableLayoutDirection(Landroid/graphics/drawable/Drawable;)Z");
        boolean zSafedk_DefaultTimeBar_setDrawableLayoutDirection_f77985b20df78adfd24e0f52a50a9a2f = safedk_DefaultTimeBar_setDrawableLayoutDirection_f77985b20df78adfd24e0f52a50a9a2f(drawable);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDrawableLayoutDirection(Landroid/graphics/drawable/Drawable;)Z");
        return zSafedk_DefaultTimeBar_setDrawableLayoutDirection_f77985b20df78adfd24e0f52a50a9a2f;
    }

    private static boolean setDrawableLayoutDirection(Drawable drawable, int layoutDirection) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDrawableLayoutDirection(Landroid/graphics/drawable/Drawable;I)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDrawableLayoutDirection(Landroid/graphics/drawable/Drawable;I)Z");
        boolean zSafedk_DefaultTimeBar_setDrawableLayoutDirection_e5a66d5bbb090b9a76a8d3bfc27c799f = safedk_DefaultTimeBar_setDrawableLayoutDirection_e5a66d5bbb090b9a76a8d3bfc27c799f(drawable, layoutDirection);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDrawableLayoutDirection(Landroid/graphics/drawable/Drawable;I)Z");
        return zSafedk_DefaultTimeBar_setDrawableLayoutDirection_e5a66d5bbb090b9a76a8d3bfc27c799f;
    }

    private void startScrubbing() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->startScrubbing()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->startScrubbing()V");
            safedk_DefaultTimeBar_startScrubbing_4f5e578cc5d98a0ee6bb800de7f7d74c();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->startScrubbing()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopScrubbing(boolean canceled) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->stopScrubbing(Z)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->stopScrubbing(Z)V");
            safedk_DefaultTimeBar_stopScrubbing_744b355d6257d96328cace11a09e6776(canceled);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->stopScrubbing(Z)V");
        }
    }

    private void update() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->update()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->update()V");
            safedk_DefaultTimeBar_update_5f262c668fddf7e9e8f3d6ee5a76c6ce();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->update()V");
        }
    }

    private void updateDrawableState() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->updateDrawableState()V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->updateDrawableState()V");
            safedk_DefaultTimeBar_updateDrawableState_842010731b84db568bc6b43cec32abc8();
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->updateDrawableState()V");
        }
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void addListener(TimeBar.OnScrubListener listener) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->addListener(Lcom/google/android/exoplayer2/ui/TimeBar$OnScrubListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->addListener(Lcom/google/android/exoplayer2/ui/TimeBar$OnScrubListener;)V");
            safedk_DefaultTimeBar_addListener_b77c061599afc051b90cc6a87776b132(listener);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->addListener(Lcom/google/android/exoplayer2/ui/TimeBar$OnScrubListener;)V");
        }
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawableStateChanged()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.drawableStateChanged();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawableStateChanged()V");
        safedk_DefaultTimeBar_drawableStateChanged_f2d14e75377733f81c3a81f6675d39f9();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->drawableStateChanged()V");
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->jumpDrawablesToCurrentState()V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.jumpDrawablesToCurrentState();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->jumpDrawablesToCurrentState()V");
        safedk_DefaultTimeBar_jumpDrawablesToCurrentState_7876771dc5e7761cf270babec22b7a25();
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->jumpDrawablesToCurrentState()V");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_DefaultTimeBar_onDraw_1a4403789b737c0ab5e541b72fa12523(canvas);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent event) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onInitializeAccessibilityEvent(event);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V");
        safedk_DefaultTimeBar_onInitializeAccessibilityEvent_10da489cfabf52466af141ee10537ded(event);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V");
    }

    @Override // android.view.View
    @TargetApi(21)
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onInitializeAccessibilityNodeInfo(info);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V");
        safedk_DefaultTimeBar_onInitializeAccessibilityNodeInfo_4b4be5341ee0e207d9a41737b3e38c9a(info);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onKeyDown(keyCode, event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        boolean zSafedk_DefaultTimeBar_onKeyDown_b51495d48c62b704afd66c0f2b77874b = safedk_DefaultTimeBar_onKeyDown_b51495d48c62b704afd66c0f2b77874b(keyCode, event);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        return zSafedk_DefaultTimeBar_onKeyDown_b51495d48c62b704afd66c0f2b77874b;
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onLayout(changed, left, top, right, bottom);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onLayout(ZIIII)V");
        safedk_DefaultTimeBar_onLayout_42101cfa0c141076630e954d1a86923f(changed, left, top, right, bottom);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onLayout(ZIIII)V");
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onMeasure(II)V");
            safedk_DefaultTimeBar_onMeasure_33c1dac737e8eb15439e3b02e31228f4(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int layoutDirection) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onRtlPropertiesChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onRtlPropertiesChanged(layoutDirection);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onRtlPropertiesChanged(I)V");
        safedk_DefaultTimeBar_onRtlPropertiesChanged_fde8b6af5929c4489fc5539db98b2ea9(layoutDirection);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onRtlPropertiesChanged(I)V");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_DefaultTimeBar_onTouchEvent_48e041453c7927a11a97a8216513fde2 = safedk_DefaultTimeBar_onTouchEvent_48e041453c7927a11a97a8216513fde2(event);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_DefaultTimeBar_onTouchEvent_48e041453c7927a11a97a8216513fde2;
    }

    @Override // android.view.View
    @TargetApi(16)
    public boolean performAccessibilityAction(int action, @Nullable Bundle args) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->performAccessibilityAction(ILandroid/os/Bundle;)Z");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.performAccessibilityAction(action, args);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->performAccessibilityAction(ILandroid/os/Bundle;)Z");
        boolean zSafedk_DefaultTimeBar_performAccessibilityAction_011f5a3a35aca004cd5c64fbe163e844 = safedk_DefaultTimeBar_performAccessibilityAction_011f5a3a35aca004cd5c64fbe163e844(action, args);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->performAccessibilityAction(ILandroid/os/Bundle;)Z");
        return zSafedk_DefaultTimeBar_performAccessibilityAction_011f5a3a35aca004cd5c64fbe163e844;
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void removeListener(TimeBar.OnScrubListener listener) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->removeListener(Lcom/google/android/exoplayer2/ui/TimeBar$OnScrubListener;)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->removeListener(Lcom/google/android/exoplayer2/ui/TimeBar$OnScrubListener;)V");
            safedk_DefaultTimeBar_removeListener_b857b0cdb3c401f6f3259b94479f247f(listener);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->removeListener(Lcom/google/android/exoplayer2/ui/TimeBar$OnScrubListener;)V");
        }
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void setAdGroupTimesMs(@Nullable long[] adGroupTimesMs, @Nullable boolean[] playedAdGroups, int adGroupCount) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setAdGroupTimesMs([J[ZI)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setAdGroupTimesMs([J[ZI)V");
            safedk_DefaultTimeBar_setAdGroupTimesMs_871cdd9a66126a17fdb25ae58098525f(adGroupTimesMs, playedAdGroups, adGroupCount);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setAdGroupTimesMs([J[ZI)V");
        }
    }

    public void setAdMarkerColor(@ColorInt int adMarkerColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setAdMarkerColor(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setAdMarkerColor(I)V");
            safedk_DefaultTimeBar_setAdMarkerColor_069e72261ef210da7d137b2188ba483b(adMarkerColor);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setAdMarkerColor(I)V");
        }
    }

    public void setBufferedColor(@ColorInt int bufferedColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setBufferedColor(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setBufferedColor(I)V");
            safedk_DefaultTimeBar_setBufferedColor_6deaaa6b47499399713dd3e24ae28d92(bufferedColor);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setBufferedColor(I)V");
        }
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void setBufferedPosition(long bufferedPosition) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setBufferedPosition(J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setBufferedPosition(J)V");
            safedk_DefaultTimeBar_setBufferedPosition_e538cd5f2f92ef0a6e385be405e3c648(bufferedPosition);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setBufferedPosition(J)V");
        }
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void setDuration(long duration) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDuration(J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDuration(J)V");
            safedk_DefaultTimeBar_setDuration_01a4a3f263c104e168b3b23fcfd6359f(duration);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setDuration(J)V");
        }
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.TimeBar
    public void setEnabled(boolean enabled) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setEnabled(Z)V");
        if (!DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            super.setEnabled(enabled);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setEnabled(Z)V");
        safedk_DefaultTimeBar_setEnabled_c9e24c3ab2463405530b917687ccd559(enabled);
        startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setEnabled(Z)V");
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void setKeyCountIncrement(int count) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setKeyCountIncrement(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setKeyCountIncrement(I)V");
            safedk_DefaultTimeBar_setKeyCountIncrement_5d4dee7af8f77b3555e8eb82ea79c850(count);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setKeyCountIncrement(I)V");
        }
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void setKeyTimeIncrement(long time) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setKeyTimeIncrement(J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setKeyTimeIncrement(J)V");
            safedk_DefaultTimeBar_setKeyTimeIncrement_f25f8b4199c4bad8dc6abcdc7d41a71d(time);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setKeyTimeIncrement(J)V");
        }
    }

    public void setPlayedAdMarkerColor(@ColorInt int playedAdMarkerColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPlayedAdMarkerColor(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPlayedAdMarkerColor(I)V");
            safedk_DefaultTimeBar_setPlayedAdMarkerColor_8aa6dce79764cb66cae1fdf41d951fb2(playedAdMarkerColor);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPlayedAdMarkerColor(I)V");
        }
    }

    public void setPlayedColor(@ColorInt int playedColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPlayedColor(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPlayedColor(I)V");
            safedk_DefaultTimeBar_setPlayedColor_c444dd35c9b863d5e7e4cfa2b5b68b7b(playedColor);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPlayedColor(I)V");
        }
    }

    @Override // com.google.android.exoplayer2.ui.TimeBar
    public void setPosition(long position) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPosition(J)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPosition(J)V");
            safedk_DefaultTimeBar_setPosition_c3a8be8b6b00c0c1ace91af14ec7c81f(position);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setPosition(J)V");
        }
    }

    public void setScrubberColor(@ColorInt int scrubberColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setScrubberColor(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setScrubberColor(I)V");
            safedk_DefaultTimeBar_setScrubberColor_ba0155df9692f128ea5438218f6f4515(scrubberColor);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setScrubberColor(I)V");
        }
    }

    public void setUnplayedColor(@ColorInt int unplayedColor) {
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setUnplayedColor(I)V");
        if (DexBridge.isSDKEnabled("com.google.android.exoplayer")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.exoplayer", "Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setUnplayedColor(I)V");
            safedk_DefaultTimeBar_setUnplayedColor_ea9a2ff3ea2228e4c64054a4e937adcf(unplayedColor);
            startTimeStats.stopMeasure("Lcom/google/android/exoplayer2/ui/DefaultTimeBar;->setUnplayedColor(I)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private DefaultTimeBar(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("ExoPlayer|SafeDK: Execution> Lcom/google/android/exoplayer2/ui/DefaultTimeBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.exoplayer|Lcom/google/android/exoplayer2/ui/DefaultTimeBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.seekBounds = new Rect();
        this.progressBar = new Rect();
        this.bufferedBar = new Rect();
        this.scrubberBar = new Rect();
        this.playedPaint = new Paint();
        this.bufferedPaint = new Paint();
        this.unplayedPaint = new Paint();
        this.adMarkerPaint = new Paint();
        this.playedAdMarkerPaint = new Paint();
        this.scrubberPaint = new Paint();
        this.scrubberPaint.setAntiAlias(true);
        this.listeners = new CopyOnWriteArraySet<>();
        this.locationOnScreen = new int[2];
        this.touchPosition = new Point();
        Resources res = p1.getResources();
        DisplayMetrics displayMetrics = res.getDisplayMetrics();
        this.fineScrubYThreshold = dpToPx(displayMetrics, FINE_SCRUB_Y_THRESHOLD_DP);
        int defaultBarHeight = dpToPx(displayMetrics, 4);
        int defaultTouchTargetHeight = dpToPx(displayMetrics, 26);
        int defaultAdMarkerWidth = dpToPx(displayMetrics, 4);
        int defaultScrubberEnabledSize = dpToPx(displayMetrics, 12);
        int defaultScrubberDisabledSize = dpToPx(displayMetrics, 0);
        int defaultScrubberDraggedSize = dpToPx(displayMetrics, 16);
        if (p2 != null) {
            TypedArray a = p1.getTheme().obtainStyledAttributes(p2, R.styleable.DefaultTimeBar, 0, 0);
            try {
                this.scrubberDrawable = a.getDrawable(R.styleable.DefaultTimeBar_scrubber_drawable);
                if (this.scrubberDrawable != null) {
                    setDrawableLayoutDirection(this.scrubberDrawable);
                    defaultTouchTargetHeight = Math.max(this.scrubberDrawable.getMinimumHeight(), defaultTouchTargetHeight);
                }
                this.barHeight = a.getDimensionPixelSize(R.styleable.DefaultTimeBar_bar_height, defaultBarHeight);
                this.touchTargetHeight = a.getDimensionPixelSize(R.styleable.DefaultTimeBar_touch_target_height, defaultTouchTargetHeight);
                this.adMarkerWidth = a.getDimensionPixelSize(R.styleable.DefaultTimeBar_ad_marker_width, defaultAdMarkerWidth);
                this.scrubberEnabledSize = a.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_enabled_size, defaultScrubberEnabledSize);
                this.scrubberDisabledSize = a.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_disabled_size, defaultScrubberDisabledSize);
                this.scrubberDraggedSize = a.getDimensionPixelSize(R.styleable.DefaultTimeBar_scrubber_dragged_size, defaultScrubberDraggedSize);
                int playedColor = a.getInt(R.styleable.DefaultTimeBar_played_color, -1);
                int scrubberColor = a.getInt(R.styleable.DefaultTimeBar_scrubber_color, getDefaultScrubberColor(playedColor));
                int bufferedColor = a.getInt(R.styleable.DefaultTimeBar_buffered_color, getDefaultBufferedColor(playedColor));
                int unplayedColor = a.getInt(R.styleable.DefaultTimeBar_unplayed_color, getDefaultUnplayedColor(playedColor));
                int adMarkerColor = a.getInt(R.styleable.DefaultTimeBar_ad_marker_color, DEFAULT_AD_MARKER_COLOR);
                int playedAdMarkerColor = a.getInt(R.styleable.DefaultTimeBar_played_ad_marker_color, getDefaultPlayedAdMarkerColor(adMarkerColor));
                this.playedPaint.setColor(playedColor);
                this.scrubberPaint.setColor(scrubberColor);
                this.bufferedPaint.setColor(bufferedColor);
                this.unplayedPaint.setColor(unplayedColor);
                this.adMarkerPaint.setColor(adMarkerColor);
                this.playedAdMarkerPaint.setColor(playedAdMarkerColor);
                a.recycle();
            } catch (Throwable th) {
                a.recycle();
                throw th;
            }
        } else {
            this.barHeight = defaultBarHeight;
            this.touchTargetHeight = defaultTouchTargetHeight;
            this.adMarkerWidth = defaultAdMarkerWidth;
            this.scrubberEnabledSize = defaultScrubberEnabledSize;
            this.scrubberDisabledSize = defaultScrubberDisabledSize;
            this.scrubberDraggedSize = defaultScrubberDraggedSize;
            this.playedPaint.setColor(-1);
            this.scrubberPaint.setColor(getDefaultScrubberColor(-1));
            this.bufferedPaint.setColor(getDefaultBufferedColor(-1));
            this.unplayedPaint.setColor(getDefaultUnplayedColor(-1));
            this.adMarkerPaint.setColor(DEFAULT_AD_MARKER_COLOR);
            this.scrubberDrawable = null;
        }
        this.formatBuilder = new StringBuilder();
        this.formatter = new Formatter(this.formatBuilder, Locale.getDefault());
        this.stopScrubbingRunnable = new Runnable() { // from class: com.google.android.exoplayer2.ui.DefaultTimeBar.1
            @Override // java.lang.Runnable
            public void run() {
                DefaultTimeBar.access$000(DefaultTimeBar.this, false);
            }
        };
        if (this.scrubberDrawable != null) {
            this.scrubberPadding = (this.scrubberDrawable.getMinimumWidth() + 1) / 2;
        } else {
            this.scrubberPadding = (Math.max(this.scrubberDisabledSize, Math.max(this.scrubberEnabledSize, this.scrubberDraggedSize)) + 1) / 2;
        }
        this.duration = C.TIME_UNSET;
        this.keyTimeIncrement = C.TIME_UNSET;
        this.keyCountIncrement = 20;
        setFocusable(true);
        if (Util.SDK_INT >= 16) {
            maybeSetImportantForAccessibilityV16();
        }
    }

    public void safedk_DefaultTimeBar_setPlayedColor_c444dd35c9b863d5e7e4cfa2b5b68b7b(int p0) {
        this.playedPaint.setColor(p0);
        invalidate(this.seekBounds);
    }

    public void safedk_DefaultTimeBar_setScrubberColor_ba0155df9692f128ea5438218f6f4515(int p0) {
        this.scrubberPaint.setColor(p0);
        invalidate(this.seekBounds);
    }

    public void safedk_DefaultTimeBar_setBufferedColor_6deaaa6b47499399713dd3e24ae28d92(int p0) {
        this.bufferedPaint.setColor(p0);
        invalidate(this.seekBounds);
    }

    public void safedk_DefaultTimeBar_setUnplayedColor_ea9a2ff3ea2228e4c64054a4e937adcf(int p0) {
        this.unplayedPaint.setColor(p0);
        invalidate(this.seekBounds);
    }

    public void safedk_DefaultTimeBar_setAdMarkerColor_069e72261ef210da7d137b2188ba483b(int p0) {
        this.adMarkerPaint.setColor(p0);
        invalidate(this.seekBounds);
    }

    public void safedk_DefaultTimeBar_setPlayedAdMarkerColor_8aa6dce79764cb66cae1fdf41d951fb2(int p0) {
        this.playedAdMarkerPaint.setColor(p0);
        invalidate(this.seekBounds);
    }

    public void safedk_DefaultTimeBar_addListener_b77c061599afc051b90cc6a87776b132(TimeBar.OnScrubListener p0) {
        this.listeners.add(p0);
    }

    public void safedk_DefaultTimeBar_removeListener_b857b0cdb3c401f6f3259b94479f247f(TimeBar.OnScrubListener p0) {
        this.listeners.remove(p0);
    }

    public void safedk_DefaultTimeBar_setKeyTimeIncrement_f25f8b4199c4bad8dc6abcdc7d41a71d(long p0) {
        Assertions.checkArgument(p0 > 0);
        this.keyCountIncrement = -1;
        this.keyTimeIncrement = p0;
    }

    public void safedk_DefaultTimeBar_setKeyCountIncrement_5d4dee7af8f77b3555e8eb82ea79c850(int p0) {
        Assertions.checkArgument(p0 > 0);
        this.keyCountIncrement = p0;
        this.keyTimeIncrement = C.TIME_UNSET;
    }

    public void safedk_DefaultTimeBar_setPosition_c3a8be8b6b00c0c1ace91af14ec7c81f(long p0) {
        this.position = p0;
        setContentDescription(getProgressText());
        update();
    }

    public void safedk_DefaultTimeBar_setBufferedPosition_e538cd5f2f92ef0a6e385be405e3c648(long p0) {
        this.bufferedPosition = p0;
        update();
    }

    public void safedk_DefaultTimeBar_setDuration_01a4a3f263c104e168b3b23fcfd6359f(long p0) {
        this.duration = p0;
        if (this.scrubbing && p0 == C.TIME_UNSET) {
            stopScrubbing(true);
        }
        update();
    }

    public void safedk_DefaultTimeBar_setAdGroupTimesMs_871cdd9a66126a17fdb25ae58098525f(long[] p0, boolean[] p1, int p2) {
        Assertions.checkArgument(p2 == 0 || !(p0 == null || p1 == null));
        this.adGroupCount = p2;
        this.adGroupTimesMs = p0;
        this.playedAdGroups = p1;
        update();
    }

    public void safedk_DefaultTimeBar_setEnabled_c9e24c3ab2463405530b917687ccd559(boolean p0) {
        super.setEnabled(p0);
        if (this.scrubbing && !p0) {
            stopScrubbing(true);
        }
    }

    public void safedk_DefaultTimeBar_onDraw_1a4403789b737c0ab5e541b72fa12523(Canvas p0) {
        p0.save();
        drawTimeBar(p0);
        drawPlayhead(p0);
        p0.restore();
    }

    public boolean safedk_DefaultTimeBar_onTouchEvent_48e041453c7927a11a97a8216513fde2(MotionEvent p0) {
        if (!isEnabled() || this.duration <= 0) {
            return false;
        }
        Point touchPosition = resolveRelativeTouchPosition(p0);
        int x = touchPosition.x;
        int y = touchPosition.y;
        switch (p0.getAction()) {
            case 0:
                if (!isInSeekBar(x, y)) {
                    return false;
                }
                positionScrubber(x);
                startScrubbing();
                this.scrubPosition = getScrubberPosition();
                update();
                invalidate();
                return true;
            case 1:
            case 3:
                if (!this.scrubbing) {
                    return false;
                }
                stopScrubbing(p0.getAction() == 3);
                return true;
            case 2:
                if (!this.scrubbing) {
                    return false;
                }
                if (y < this.fineScrubYThreshold) {
                    int relativeX = x - this.lastCoarseScrubXPosition;
                    positionScrubber(this.lastCoarseScrubXPosition + (relativeX / 3));
                } else {
                    this.lastCoarseScrubXPosition = x;
                    positionScrubber(x);
                }
                this.scrubPosition = getScrubberPosition();
                for (TimeBar.OnScrubListener listener : this.listeners) {
                    listener.onScrubMove(this, this.scrubPosition);
                }
                update();
                invalidate();
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean safedk_DefaultTimeBar_onKeyDown_b51495d48c62b704afd66c0f2b77874b(int p0, KeyEvent p1) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            switch (p0) {
                case 21:
                    positionIncrement = -positionIncrement;
                    break;
                case 22:
                    break;
                case 23:
                case 66:
                    if (this.scrubbing) {
                        removeCallbacks(this.stopScrubbingRunnable);
                        this.stopScrubbingRunnable.run();
                        return true;
                    }
                    break;
            }
            if (scrubIncrementally(positionIncrement)) {
                removeCallbacks(this.stopScrubbingRunnable);
                postDelayed(this.stopScrubbingRunnable, 1000L);
                return true;
            }
        }
        return super.onKeyDown(p0, p1);
    }

    protected void safedk_DefaultTimeBar_drawableStateChanged_f2d14e75377733f81c3a81f6675d39f9() {
        super.drawableStateChanged();
        updateDrawableState();
    }

    public void safedk_DefaultTimeBar_jumpDrawablesToCurrentState_7876771dc5e7761cf270babec22b7a25() {
        super.jumpDrawablesToCurrentState();
        if (this.scrubberDrawable != null) {
            this.scrubberDrawable.jumpToCurrentState();
        }
    }

    protected void safedk_DefaultTimeBar_onMeasure_33c1dac737e8eb15439e3b02e31228f4(int p0, int p1) {
        int height;
        int heightMode = View.MeasureSpec.getMode(p1);
        int heightSize = View.MeasureSpec.getSize(p1);
        if (heightMode == 0) {
            height = this.touchTargetHeight;
        } else {
            height = heightMode == 1073741824 ? heightSize : Math.min(this.touchTargetHeight, heightSize);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(p0), height);
        updateDrawableState();
    }

    protected void safedk_DefaultTimeBar_onLayout_42101cfa0c141076630e954d1a86923f(boolean p0, int p1, int p2, int p3, int p4) {
        int width = p3 - p1;
        int height = p4 - p2;
        int barY = (height - this.touchTargetHeight) / 2;
        int seekLeft = getPaddingLeft();
        int seekRight = width - getPaddingRight();
        int progressY = barY + ((this.touchTargetHeight - this.barHeight) / 2);
        this.seekBounds.set(seekLeft, barY, seekRight, this.touchTargetHeight + barY);
        this.progressBar.set(this.seekBounds.left + this.scrubberPadding, progressY, this.seekBounds.right - this.scrubberPadding, this.barHeight + progressY);
        update();
    }

    public void safedk_DefaultTimeBar_onRtlPropertiesChanged_fde8b6af5929c4489fc5539db98b2ea9(int p0) {
        if (this.scrubberDrawable != null && setDrawableLayoutDirection(this.scrubberDrawable, p0)) {
            invalidate();
        }
    }

    public void safedk_DefaultTimeBar_onInitializeAccessibilityEvent_10da489cfabf52466af141ee10537ded(AccessibilityEvent p0) {
        super.onInitializeAccessibilityEvent(p0);
        if (p0.getEventType() == 4) {
            p0.getText().add(getProgressText());
        }
        p0.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @TargetApi(21)
    public void safedk_DefaultTimeBar_onInitializeAccessibilityNodeInfo_4b4be5341ee0e207d9a41737b3e38c9a(AccessibilityNodeInfo p0) {
        super.onInitializeAccessibilityNodeInfo(p0);
        p0.setClassName(ACCESSIBILITY_CLASS_NAME);
        p0.setContentDescription(getProgressText());
        if (this.duration > 0) {
            if (Util.SDK_INT >= 21) {
                p0.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                p0.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            } else if (Util.SDK_INT >= 16) {
                p0.addAction(4096);
                p0.addAction(8192);
            }
        }
    }

    @TargetApi(16)
    public boolean safedk_DefaultTimeBar_performAccessibilityAction_011f5a3a35aca004cd5c64fbe163e844(int p0, Bundle p1) {
        if (super.performAccessibilityAction(p0, p1)) {
            return true;
        }
        if (this.duration <= 0) {
            return false;
        }
        if (p0 == 8192) {
            if (scrubIncrementally(-getPositionIncrement())) {
                stopScrubbing(false);
            }
        } else {
            if (p0 != 4096) {
                return false;
            }
            if (scrubIncrementally(getPositionIncrement())) {
                stopScrubbing(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    @TargetApi(16)
    private void safedk_DefaultTimeBar_maybeSetImportantForAccessibilityV16_f7015eab94c5d574306a9aefdd82fc09() {
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    private void safedk_DefaultTimeBar_startScrubbing_4f5e578cc5d98a0ee6bb800de7f7d74c() {
        this.scrubbing = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        for (TimeBar.OnScrubListener listener : this.listeners) {
            listener.onScrubStart(this, getScrubberPosition());
        }
    }

    private void safedk_DefaultTimeBar_stopScrubbing_744b355d6257d96328cace11a09e6776(boolean p0) {
        this.scrubbing = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        for (TimeBar.OnScrubListener listener : this.listeners) {
            listener.onScrubStop(this, getScrubberPosition(), p0);
        }
    }

    private void safedk_DefaultTimeBar_update_5f262c668fddf7e9e8f3d6ee5a76c6ce() {
        this.bufferedBar.set(this.progressBar);
        this.scrubberBar.set(this.progressBar);
        long newScrubberTime = this.scrubbing ? this.scrubPosition : this.position;
        if (this.duration > 0) {
            int bufferedPixelWidth = (int) ((((long) this.progressBar.width()) * this.bufferedPosition) / this.duration);
            this.bufferedBar.right = Math.min(this.progressBar.left + bufferedPixelWidth, this.progressBar.right);
            int scrubberPixelPosition = (int) ((((long) this.progressBar.width()) * newScrubberTime) / this.duration);
            this.scrubberBar.right = Math.min(this.progressBar.left + scrubberPixelPosition, this.progressBar.right);
        } else {
            this.bufferedBar.right = this.progressBar.left;
            this.scrubberBar.right = this.progressBar.left;
        }
        invalidate(this.seekBounds);
    }

    private void safedk_DefaultTimeBar_positionScrubber_3274944a00ccd4df83031f773f04a182(float p0) {
        this.scrubberBar.right = Util.constrainValue((int) p0, this.progressBar.left, this.progressBar.right);
    }

    private Point safedk_DefaultTimeBar_resolveRelativeTouchPosition_210f767c1929be36185811c050d35388(MotionEvent p0) {
        getLocationOnScreen(this.locationOnScreen);
        this.touchPosition.set(((int) p0.getRawX()) - this.locationOnScreen[0], ((int) p0.getRawY()) - this.locationOnScreen[1]);
        return this.touchPosition;
    }

    private long safedk_DefaultTimeBar_getScrubberPosition_7e6c77dc057304de735d558950d2d1d8() {
        if (this.progressBar.width() <= 0 || this.duration == C.TIME_UNSET) {
            return 0L;
        }
        return (((long) this.scrubberBar.width()) * this.duration) / ((long) this.progressBar.width());
    }

    private boolean safedk_DefaultTimeBar_isInSeekBar_82ea2ca52b0afe2f8b4bc2fab3c6836b(float p0, float p1) {
        return this.seekBounds.contains((int) p0, (int) p1);
    }

    private void safedk_DefaultTimeBar_drawTimeBar_d22cae086b85ea5c677676758ec068e2(Canvas p0) {
        int progressBarHeight = this.progressBar.height();
        int barTop = this.progressBar.centerY() - (progressBarHeight / 2);
        int barBottom = barTop + progressBarHeight;
        if (this.duration <= 0) {
            p0.drawRect(this.progressBar.left, barTop, this.progressBar.right, barBottom, this.unplayedPaint);
            return;
        }
        int bufferedLeft = this.bufferedBar.left;
        int bufferedRight = this.bufferedBar.right;
        int progressLeft = Math.max(Math.max(this.progressBar.left, bufferedRight), this.scrubberBar.right);
        if (progressLeft < this.progressBar.right) {
            p0.drawRect(progressLeft, barTop, this.progressBar.right, barBottom, this.unplayedPaint);
        }
        int bufferedLeft2 = Math.max(bufferedLeft, this.scrubberBar.right);
        if (bufferedRight > bufferedLeft2) {
            p0.drawRect(bufferedLeft2, barTop, bufferedRight, barBottom, this.bufferedPaint);
        }
        if (this.scrubberBar.width() > 0) {
            p0.drawRect(this.scrubberBar.left, barTop, this.scrubberBar.right, barBottom, this.playedPaint);
        }
        if (this.adGroupCount != 0) {
            long[] adGroupTimesMs = (long[]) Assertions.checkNotNull(this.adGroupTimesMs);
            boolean[] playedAdGroups = (boolean[]) Assertions.checkNotNull(this.playedAdGroups);
            int adMarkerOffset = this.adMarkerWidth / 2;
            for (int i = 0; i < this.adGroupCount; i++) {
                long adGroupTimeMs = Util.constrainValue(adGroupTimesMs[i], 0L, this.duration);
                int markerPositionOffset = ((int) ((((long) this.progressBar.width()) * adGroupTimeMs) / this.duration)) - adMarkerOffset;
                int markerLeft = this.progressBar.left + Math.min(this.progressBar.width() - this.adMarkerWidth, Math.max(0, markerPositionOffset));
                Paint paint = playedAdGroups[i] ? this.playedAdMarkerPaint : this.adMarkerPaint;
                p0.drawRect(markerLeft, barTop, this.adMarkerWidth + markerLeft, barBottom, paint);
            }
        }
    }

    private void safedk_DefaultTimeBar_drawPlayhead_6a7e9f5654264a8ffa1eba8922fa1956(Canvas p0) {
        int scrubberSize;
        if (this.duration > 0) {
            int playheadX = Util.constrainValue(this.scrubberBar.right, this.scrubberBar.left, this.progressBar.right);
            int playheadY = this.scrubberBar.centerY();
            if (this.scrubberDrawable == null) {
                if (this.scrubbing || isFocused()) {
                    scrubberSize = this.scrubberDraggedSize;
                } else {
                    scrubberSize = isEnabled() ? this.scrubberEnabledSize : this.scrubberDisabledSize;
                }
                int playheadRadius = scrubberSize / 2;
                p0.drawCircle(playheadX, playheadY, playheadRadius, this.scrubberPaint);
                return;
            }
            int scrubberDrawableWidth = this.scrubberDrawable.getIntrinsicWidth();
            int scrubberDrawableHeight = this.scrubberDrawable.getIntrinsicHeight();
            this.scrubberDrawable.setBounds(playheadX - (scrubberDrawableWidth / 2), playheadY - (scrubberDrawableHeight / 2), (scrubberDrawableWidth / 2) + playheadX, (scrubberDrawableHeight / 2) + playheadY);
            this.scrubberDrawable.draw(p0);
        }
    }

    private void safedk_DefaultTimeBar_updateDrawableState_842010731b84db568bc6b43cec32abc8() {
        if (this.scrubberDrawable != null && this.scrubberDrawable.isStateful() && this.scrubberDrawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    private String safedk_DefaultTimeBar_getProgressText_f1be5e4a13de740b5f3c062aa91ab770() {
        return Util.getStringForTime(this.formatBuilder, this.formatter, this.position);
    }

    private long safedk_DefaultTimeBar_getPositionIncrement_dfe24db3a012a335c11279d6982d7a53() {
        if (this.keyTimeIncrement != C.TIME_UNSET) {
            return this.keyTimeIncrement;
        }
        if (this.duration == C.TIME_UNSET) {
            return 0L;
        }
        return this.duration / ((long) this.keyCountIncrement);
    }

    private boolean safedk_DefaultTimeBar_scrubIncrementally_315ca9433148dd3581a26b53f970130a(long p0) {
        if (this.duration <= 0) {
            return false;
        }
        long scrubberPosition = getScrubberPosition();
        this.scrubPosition = Util.constrainValue(scrubberPosition + p0, 0L, this.duration);
        if (this.scrubPosition == scrubberPosition) {
            return false;
        }
        if (!this.scrubbing) {
            startScrubbing();
        }
        for (TimeBar.OnScrubListener listener : this.listeners) {
            listener.onScrubMove(this, this.scrubPosition);
        }
        update();
        return true;
    }

    private boolean safedk_DefaultTimeBar_setDrawableLayoutDirection_f77985b20df78adfd24e0f52a50a9a2f(Drawable p0) {
        return Util.SDK_INT >= 23 && setDrawableLayoutDirection(p0, getLayoutDirection());
    }

    private static boolean safedk_DefaultTimeBar_setDrawableLayoutDirection_e5a66d5bbb090b9a76a8d3bfc27c799f(Drawable p0, int p1) {
        return Util.SDK_INT >= 23 && p0.setLayoutDirection(p1);
    }

    public static int safedk_DefaultTimeBar_getDefaultScrubberColor_a6d57b6944cd1dcaeec040c707163402(int p0) {
        return (-16777216) | p0;
    }

    public static int safedk_DefaultTimeBar_getDefaultUnplayedColor_9a770ec2810a7932e520f240467d47c8(int p0) {
        return 855638016 | (16777215 & p0);
    }

    public static int safedk_DefaultTimeBar_getDefaultBufferedColor_c8ca51e43fba6dbc53b46efb5c923024(int p0) {
        return (-872415232) | (16777215 & p0);
    }

    public static int safedk_DefaultTimeBar_getDefaultPlayedAdMarkerColor_77e31e54d8994a29831bdb24f0b0ec7d(int p0) {
        return 855638016 | (16777215 & p0);
    }

    private static int safedk_DefaultTimeBar_dpToPx_3d68fad228d007dce5643e72e162151f(DisplayMetrics p0, int p1) {
        return (int) ((p1 * p0.density) + 0.5f);
    }
}
