package com.mopub.common;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.StateListDrawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Drawables;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class CloseableLayout extends FrameLayout {

    @VisibleForTesting
    static final float CLOSE_BUTTON_PADDING_DP = 8.0f;

    @VisibleForTesting
    static final float CLOSE_BUTTON_SIZE_DP = 30.0f;
    static final float CLOSE_REGION_SIZE_DP = 50.0f;
    private final Rect mClosableLayoutRect;
    private boolean mCloseAlwaysInteractable;
    private boolean mCloseBoundChanged;
    private final Rect mCloseButtonBounds;
    private final int mCloseButtonPadding;
    private final int mCloseButtonSize;

    @NonNull
    private final StateListDrawable mCloseDrawable;

    @NonNull
    private ClosePosition mClosePosition;
    private final Rect mCloseRegionBounds;
    private final int mCloseRegionSize;
    private final Rect mInsetCloseRegionBounds;

    @Nullable
    private OnCloseListener mOnCloseListener;
    private final int mTouchSlop;

    @Nullable
    private UnsetPressedState mUnsetPressedState;

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnCloseListener {
        void onClose();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CloseableLayout(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ void access$100(CloseableLayout x0, boolean x1) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->access$100(Lcom/mopub/common/CloseableLayout;Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->access$100(Lcom/mopub/common/CloseableLayout;Z)V");
            x0.setClosePressed(x1);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->access$100(Lcom/mopub/common/CloseableLayout;Z)V");
        }
    }

    private void applyCloseBoundsWithSize(ClosePosition closePosition, int size, Rect bounds, Rect outBounds) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->applyCloseBoundsWithSize(Lcom/mopub/common/CloseableLayout$ClosePosition;ILandroid/graphics/Rect;Landroid/graphics/Rect;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->applyCloseBoundsWithSize(Lcom/mopub/common/CloseableLayout$ClosePosition;ILandroid/graphics/Rect;Landroid/graphics/Rect;)V");
            safedk_CloseableLayout_applyCloseBoundsWithSize_a8ddb92d081ef5e5050b4b054b4cffaf(closePosition, size, bounds, outBounds);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->applyCloseBoundsWithSize(Lcom/mopub/common/CloseableLayout$ClosePosition;ILandroid/graphics/Rect;Landroid/graphics/Rect;)V");
        }
    }

    private void applyCloseButtonBounds(ClosePosition closePosition, Rect bounds, Rect outBounds) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->applyCloseButtonBounds(Lcom/mopub/common/CloseableLayout$ClosePosition;Landroid/graphics/Rect;Landroid/graphics/Rect;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->applyCloseButtonBounds(Lcom/mopub/common/CloseableLayout$ClosePosition;Landroid/graphics/Rect;Landroid/graphics/Rect;)V");
            safedk_CloseableLayout_applyCloseButtonBounds_447a7e358f5cae0343ee2368678dac43(closePosition, bounds, outBounds);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->applyCloseButtonBounds(Lcom/mopub/common/CloseableLayout$ClosePosition;Landroid/graphics/Rect;Landroid/graphics/Rect;)V");
        }
    }

    private void performClose() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->performClose()V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->performClose()V");
            safedk_CloseableLayout_performClose_6fe84c809ec73b668b2126f67a5d57ab();
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->performClose()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClosePressed(boolean pressed) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->setClosePressed(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->setClosePressed(Z)V");
            safedk_CloseableLayout_setClosePressed_d83a054d9c1887a8de542730aef9d547(pressed);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->setClosePressed(Z)V");
        }
    }

    public void applyCloseRegionBounds(ClosePosition closePosition, Rect bounds, Rect closeBounds) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->applyCloseRegionBounds(Lcom/mopub/common/CloseableLayout$ClosePosition;Landroid/graphics/Rect;Landroid/graphics/Rect;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->applyCloseRegionBounds(Lcom/mopub/common/CloseableLayout$ClosePosition;Landroid/graphics/Rect;Landroid/graphics/Rect;)V");
            safedk_CloseableLayout_applyCloseRegionBounds_cc81f98e8609da05854fc80eeab94adb(closePosition, bounds, closeBounds);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->applyCloseRegionBounds(Lcom/mopub/common/CloseableLayout$ClosePosition;Landroid/graphics/Rect;Landroid/graphics/Rect;)V");
        }
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->draw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.draw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->draw(Landroid/graphics/Canvas;)V");
        safedk_CloseableLayout_draw_b4483f2c164b926f0012cbe22d845465(canvas);
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->draw(Landroid/graphics/Canvas;)V");
    }

    @VisibleForTesting
    Rect getCloseBounds() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->getCloseBounds()Landroid/graphics/Rect;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (Rect) DexBridge.generateEmptyObject("Landroid/graphics/Rect;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->getCloseBounds()Landroid/graphics/Rect;");
        Rect rectSafedk_CloseableLayout_getCloseBounds_55137ea2b865df5ea2f7a58b0b3219cf = safedk_CloseableLayout_getCloseBounds_55137ea2b865df5ea2f7a58b0b3219cf();
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->getCloseBounds()Landroid/graphics/Rect;");
        return rectSafedk_CloseableLayout_getCloseBounds_55137ea2b865df5ea2f7a58b0b3219cf;
    }

    @VisibleForTesting
    boolean isClosePressed() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->isClosePressed()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->isClosePressed()Z");
        boolean zSafedk_CloseableLayout_isClosePressed_ec03f4f8c90ed15d504bbf9d1ffd85fc = safedk_CloseableLayout_isClosePressed_ec03f4f8c90ed15d504bbf9d1ffd85fc();
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->isClosePressed()Z");
        return zSafedk_CloseableLayout_isClosePressed_ec03f4f8c90ed15d504bbf9d1ffd85fc;
    }

    @VisibleForTesting
    public boolean isCloseVisible() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->isCloseVisible()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->isCloseVisible()Z");
        boolean zSafedk_CloseableLayout_isCloseVisible_191b25a2cc46049faeeeeedfb8305c73 = safedk_CloseableLayout_isCloseVisible_191b25a2cc46049faeeeeedfb8305c73();
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->isCloseVisible()Z");
        return zSafedk_CloseableLayout_isCloseVisible_191b25a2cc46049faeeeeedfb8305c73;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(@NonNull MotionEvent event) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onInterceptTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_CloseableLayout_onInterceptTouchEvent_8a78a6fd6a10a61409ac2020ec4650a9 = safedk_CloseableLayout_onInterceptTouchEvent_8a78a6fd6a10a61409ac2020ec4650a9(event);
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_CloseableLayout_onInterceptTouchEvent_8a78a6fd6a10a61409ac2020ec4650a9;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int width, int height, int oldWidth, int oldHeight) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->onSizeChanged(IIII)V");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onSizeChanged(width, height, oldWidth, oldHeight);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->onSizeChanged(IIII)V");
        safedk_CloseableLayout_onSizeChanged_54c7bb629cfd8a5969d6fdfacaf01be0(width, height, oldWidth, oldHeight);
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->onSizeChanged(IIII)V");
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent event) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            super.onTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_CloseableLayout_onTouchEvent_97c8f02924a1a2f49c8d1812036b43c4 = safedk_CloseableLayout_onTouchEvent_97c8f02924a1a2f49c8d1812036b43c4(event);
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_CloseableLayout_onTouchEvent_97c8f02924a1a2f49c8d1812036b43c4;
    }

    @VisibleForTesting
    boolean pointInCloseBounds(int x, int y, int slop) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->pointInCloseBounds(III)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->pointInCloseBounds(III)Z");
        boolean zSafedk_CloseableLayout_pointInCloseBounds_ae6191f96618ee15f63976c2fb6c4580 = safedk_CloseableLayout_pointInCloseBounds_ae6191f96618ee15f63976c2fb6c4580(x, y, slop);
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->pointInCloseBounds(III)Z");
        return zSafedk_CloseableLayout_pointInCloseBounds_ae6191f96618ee15f63976c2fb6c4580;
    }

    public void setCloseAlwaysInteractable(boolean closeAlwaysInteractable) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->setCloseAlwaysInteractable(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->setCloseAlwaysInteractable(Z)V");
            safedk_CloseableLayout_setCloseAlwaysInteractable_47a74bff5d3ce7b35bfebd679e819f5c(closeAlwaysInteractable);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->setCloseAlwaysInteractable(Z)V");
        }
    }

    @VisibleForTesting
    void setCloseBoundChanged(boolean changed) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->setCloseBoundChanged(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->setCloseBoundChanged(Z)V");
            safedk_CloseableLayout_setCloseBoundChanged_8a635bbb98cb3d8614d137aa91612626(changed);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->setCloseBoundChanged(Z)V");
        }
    }

    @VisibleForTesting
    void setCloseBounds(Rect closeBounds) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->setCloseBounds(Landroid/graphics/Rect;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->setCloseBounds(Landroid/graphics/Rect;)V");
            safedk_CloseableLayout_setCloseBounds_d286d5d5a4aa072a0188a4fac99cf0c0(closeBounds);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->setCloseBounds(Landroid/graphics/Rect;)V");
        }
    }

    public void setClosePosition(@NonNull ClosePosition closePosition) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->setClosePosition(Lcom/mopub/common/CloseableLayout$ClosePosition;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->setClosePosition(Lcom/mopub/common/CloseableLayout$ClosePosition;)V");
            safedk_CloseableLayout_setClosePosition_90411b7a0ac45e8a6804de04e55559b9(closePosition);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->setClosePosition(Lcom/mopub/common/CloseableLayout$ClosePosition;)V");
        }
    }

    public void setCloseVisible(boolean visible) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->setCloseVisible(Z)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->setCloseVisible(Z)V");
            safedk_CloseableLayout_setCloseVisible_0d0ead0ad587617113102ff38d342e7e(visible);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->setCloseVisible(Z)V");
        }
    }

    public void setOnCloseListener(@Nullable OnCloseListener onCloseListener) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->setOnCloseListener(Lcom/mopub/common/CloseableLayout$OnCloseListener;)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->setOnCloseListener(Lcom/mopub/common/CloseableLayout$OnCloseListener;)V");
            safedk_CloseableLayout_setOnCloseListener_b6272f4798814ec23bd0fbb41f958593(onCloseListener);
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->setOnCloseListener(Lcom/mopub/common/CloseableLayout$OnCloseListener;)V");
        }
    }

    @VisibleForTesting
    boolean shouldAllowPress() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;->shouldAllowPress()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout;->shouldAllowPress()Z");
        boolean zSafedk_CloseableLayout_shouldAllowPress_fe6640cd8ae26f9fb7dc0fc90eb8a7b9 = safedk_CloseableLayout_shouldAllowPress_fe6640cd8ae26f9fb7dc0fc90eb8a7b9();
        startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout;->shouldAllowPress()Z");
        return zSafedk_CloseableLayout_shouldAllowPress_fe6640cd8ae26f9fb7dc0fc90eb8a7b9;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class ClosePosition {
        private static final /* synthetic */ ClosePosition[] $VALUES = null;
        public static final ClosePosition BOTTOM_CENTER = null;
        public static final ClosePosition BOTTOM_LEFT = null;
        public static final ClosePosition BOTTOM_RIGHT = null;
        public static final ClosePosition CENTER = null;
        public static final ClosePosition TOP_CENTER = null;
        public static final ClosePosition TOP_LEFT = null;
        public static final ClosePosition TOP_RIGHT = null;
        private final int mGravity;

        static {
            Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout$ClosePosition;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/CloseableLayout$ClosePosition;-><clinit>()V");
            safedk_CloseableLayout$ClosePosition_clinit_c4fb10a5b7abb8979513ce886a452636();
            startTimeStats.stopMeasure("Lcom/mopub/common/CloseableLayout$ClosePosition;-><clinit>()V");
        }

        public static ClosePosition valueOf(String name) {
            return (ClosePosition) Enum.valueOf(ClosePosition.class, name);
        }

        public static ClosePosition[] values() {
            return (ClosePosition[]) $VALUES.clone();
        }

        static void safedk_CloseableLayout$ClosePosition_clinit_c4fb10a5b7abb8979513ce886a452636() {
            TOP_LEFT = new ClosePosition("TOP_LEFT", 0, 51);
            TOP_CENTER = new ClosePosition("TOP_CENTER", 1, 49);
            TOP_RIGHT = new ClosePosition("TOP_RIGHT", 2, 53);
            CENTER = new ClosePosition("CENTER", 3, 17);
            BOTTOM_LEFT = new ClosePosition("BOTTOM_LEFT", 4, 83);
            BOTTOM_CENTER = new ClosePosition("BOTTOM_CENTER", 5, 81);
            BOTTOM_RIGHT = new ClosePosition("BOTTOM_RIGHT", 6, 85);
            $VALUES = new ClosePosition[]{TOP_LEFT, TOP_CENTER, TOP_RIGHT, CENTER, BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT};
        }

        private ClosePosition(String str, int i, int mGravity) {
            super(str, i);
            this.mGravity = mGravity;
        }

        int getGravity() {
            return this.mGravity;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CloseableLayout(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/CloseableLayout;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/common/CloseableLayout;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.mClosableLayoutRect = new Rect();
        this.mCloseRegionBounds = new Rect();
        this.mCloseButtonBounds = new Rect();
        this.mInsetCloseRegionBounds = new Rect();
        this.mCloseDrawable = new StateListDrawable();
        this.mClosePosition = ClosePosition.TOP_RIGHT;
        this.mCloseDrawable.addState(SELECTED_STATE_SET, Drawables.INTERSTITIAL_CLOSE_BUTTON_PRESSED.createDrawable(p1));
        this.mCloseDrawable.addState(EMPTY_STATE_SET, Drawables.INTERSTITIAL_CLOSE_BUTTON_NORMAL.createDrawable(p1));
        this.mCloseDrawable.setState(EMPTY_STATE_SET);
        this.mCloseDrawable.setCallback(this);
        this.mTouchSlop = ViewConfiguration.get(p1).getScaledTouchSlop();
        this.mCloseRegionSize = Dips.asIntPixels(50.0f, p1);
        this.mCloseButtonSize = Dips.asIntPixels(30.0f, p1);
        this.mCloseButtonPadding = Dips.asIntPixels(8.0f, p1);
        setWillNotDraw(false);
        this.mCloseAlwaysInteractable = true;
    }

    public void safedk_CloseableLayout_setOnCloseListener_b6272f4798814ec23bd0fbb41f958593(OnCloseListener p0) {
        this.mOnCloseListener = p0;
    }

    public void safedk_CloseableLayout_setClosePosition_90411b7a0ac45e8a6804de04e55559b9(ClosePosition p0) {
        Preconditions.checkNotNull(p0);
        this.mClosePosition = p0;
        this.mCloseBoundChanged = true;
        invalidate();
    }

    public void safedk_CloseableLayout_setCloseVisible_0d0ead0ad587617113102ff38d342e7e(boolean p0) {
        if (this.mCloseDrawable.setVisible(p0, false)) {
            invalidate(this.mCloseRegionBounds);
        }
    }

    protected void safedk_CloseableLayout_onSizeChanged_54c7bb629cfd8a5969d6fdfacaf01be0(int p0, int p1, int p2, int p3) {
        super.onSizeChanged(p0, p1, p2, p3);
        this.mCloseBoundChanged = true;
    }

    public void safedk_CloseableLayout_draw_b4483f2c164b926f0012cbe22d845465(Canvas p0) {
        super.draw(p0);
        if (this.mCloseBoundChanged) {
            this.mCloseBoundChanged = false;
            this.mClosableLayoutRect.set(0, 0, getWidth(), getHeight());
            applyCloseRegionBounds(this.mClosePosition, this.mClosableLayoutRect, this.mCloseRegionBounds);
            this.mInsetCloseRegionBounds.set(this.mCloseRegionBounds);
            this.mInsetCloseRegionBounds.inset(this.mCloseButtonPadding, this.mCloseButtonPadding);
            applyCloseButtonBounds(this.mClosePosition, this.mInsetCloseRegionBounds, this.mCloseButtonBounds);
            this.mCloseDrawable.setBounds(this.mCloseButtonBounds);
        }
        if (this.mCloseDrawable.isVisible()) {
            this.mCloseDrawable.draw(p0);
        }
    }

    public void safedk_CloseableLayout_applyCloseRegionBounds_cc81f98e8609da05854fc80eeab94adb(ClosePosition p0, Rect p1, Rect p2) {
        applyCloseBoundsWithSize(p0, this.mCloseRegionSize, p1, p2);
    }

    private void safedk_CloseableLayout_applyCloseButtonBounds_447a7e358f5cae0343ee2368678dac43(ClosePosition p0, Rect p1, Rect p2) {
        applyCloseBoundsWithSize(p0, this.mCloseButtonSize, p1, p2);
    }

    private void safedk_CloseableLayout_applyCloseBoundsWithSize_a8ddb92d081ef5e5050b4b054b4cffaf(ClosePosition p0, int p1, Rect p2, Rect p3) {
        Gravity.apply(p0.getGravity(), p1, p1, p2, p3);
    }

    public boolean safedk_CloseableLayout_onInterceptTouchEvent_8a78a6fd6a10a61409ac2020ec4650a9(MotionEvent p0) {
        if (p0.getAction() != 0) {
            return false;
        }
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        return pointInCloseBounds(x, y, 0);
    }

    public boolean safedk_CloseableLayout_onTouchEvent_97c8f02924a1a2f49c8d1812036b43c4(MotionEvent p0) {
        int x = (int) p0.getX();
        int y = (int) p0.getY();
        if (!pointInCloseBounds(x, y, this.mTouchSlop) || !shouldAllowPress()) {
            setClosePressed(false);
            super.onTouchEvent(p0);
            return false;
        }
        switch (p0.getAction()) {
            case 0:
                setClosePressed(true);
                return true;
            case 1:
                if (!isClosePressed()) {
                    return true;
                }
                if (this.mUnsetPressedState == null) {
                    this.mUnsetPressedState = new UnsetPressedState();
                }
                postDelayed(this.mUnsetPressedState, ViewConfiguration.getPressedStateDuration());
                performClose();
                return true;
            case 2:
            default:
                return true;
            case 3:
                setClosePressed(false);
                return true;
        }
    }

    public void safedk_CloseableLayout_setCloseAlwaysInteractable_47a74bff5d3ce7b35bfebd679e819f5c(boolean p0) {
        this.mCloseAlwaysInteractable = p0;
    }

    @VisibleForTesting
    boolean safedk_CloseableLayout_shouldAllowPress_fe6640cd8ae26f9fb7dc0fc90eb8a7b9() {
        return this.mCloseAlwaysInteractable || this.mCloseDrawable.isVisible();
    }

    private void safedk_CloseableLayout_setClosePressed_d83a054d9c1887a8de542730aef9d547(boolean p0) {
        if (p0 != isClosePressed()) {
            this.mCloseDrawable.setState(p0 ? SELECTED_STATE_SET : EMPTY_STATE_SET);
            invalidate(this.mCloseRegionBounds);
        }
    }

    @VisibleForTesting
    boolean safedk_CloseableLayout_isClosePressed_ec03f4f8c90ed15d504bbf9d1ffd85fc() {
        return this.mCloseDrawable.getState() == SELECTED_STATE_SET;
    }

    @VisibleForTesting
    boolean safedk_CloseableLayout_pointInCloseBounds_ae6191f96618ee15f63976c2fb6c4580(int p0, int p1, int p2) {
        return p0 >= this.mCloseRegionBounds.left - p2 && p1 >= this.mCloseRegionBounds.top - p2 && p0 < this.mCloseRegionBounds.right + p2 && p1 < this.mCloseRegionBounds.bottom + p2;
    }

    private void safedk_CloseableLayout_performClose_6fe84c809ec73b668b2126f67a5d57ab() {
        playSoundEffect(0);
        if (this.mOnCloseListener != null) {
            this.mOnCloseListener.onClose();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private final class UnsetPressedState implements Runnable {
        private UnsetPressedState() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CloseableLayout.access$100(CloseableLayout.this, false);
        }
    }

    @VisibleForTesting
    void safedk_CloseableLayout_setCloseBounds_d286d5d5a4aa072a0188a4fac99cf0c0(Rect p0) {
        this.mCloseRegionBounds.set(p0);
    }

    @VisibleForTesting
    Rect safedk_CloseableLayout_getCloseBounds_55137ea2b865df5ea2f7a58b0b3219cf() {
        return this.mCloseRegionBounds;
    }

    @VisibleForTesting
    void safedk_CloseableLayout_setCloseBoundChanged_8a635bbb98cb3d8614d137aa91612626(boolean p0) {
        this.mCloseBoundChanged = p0;
    }

    @VisibleForTesting
    public boolean safedk_CloseableLayout_isCloseVisible_191b25a2cc46049faeeeeedfb8305c73() {
        return this.mCloseDrawable.isVisible();
    }
}
