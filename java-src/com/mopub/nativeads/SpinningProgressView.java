package com.mopub.nativeads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.mopub.common.Preconditions;
import com.mopub.common.util.Dips;
import com.mopub.common.util.Views;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
class SpinningProgressView extends ViewGroup {

    @NonNull
    private final ProgressBar mProgressBar;
    private int mProgressIndicatorRadius;

    /* JADX WARN: Illegal instructions before constructor call */
    SpinningProgressView(@NonNull Context context) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/SpinningProgressView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/SpinningProgressView;-><init>(Landroid/content/Context;)V");
    }

    boolean addToRoot(@NonNull View view) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/SpinningProgressView;->addToRoot(Landroid/view/View;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/SpinningProgressView;->addToRoot(Landroid/view/View;)Z");
        boolean zSafedk_SpinningProgressView_addToRoot_17d0b072822f445c25ea72bb59a140ce = safedk_SpinningProgressView_addToRoot_17d0b072822f445c25ea72bb59a140ce(view);
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/SpinningProgressView;->addToRoot(Landroid/view/View;)Z");
        return zSafedk_SpinningProgressView_addToRoot_17d0b072822f445c25ea72bb59a140ce;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/SpinningProgressView;->onLayout(ZIIII)V");
        if (DexBridge.isSDKEnabled("com.mopub")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/SpinningProgressView;->onLayout(ZIIII)V");
            safedk_SpinningProgressView_onLayout_33a4f19c0974e594be50fb1f6f4a6ff6(changed, left, top, right, bottom);
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/SpinningProgressView;->onLayout(ZIIII)V");
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mopub")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    boolean removeFromRoot() {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/SpinningProgressView;->removeFromRoot()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/SpinningProgressView;->removeFromRoot()Z");
        boolean zSafedk_SpinningProgressView_removeFromRoot_7a64bae3ee91b1c7a240bd4db722a7fe = safedk_SpinningProgressView_removeFromRoot_7a64bae3ee91b1c7a240bd4db722a7fe();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/SpinningProgressView;->removeFromRoot()Z");
        return zSafedk_SpinningProgressView_removeFromRoot_7a64bae3ee91b1c7a240bd4db722a7fe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SpinningProgressView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/nativeads/SpinningProgressView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mopub|Lcom/mopub/nativeads/SpinningProgressView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(-1, -1);
        params.gravity = 17;
        setLayoutParams(params);
        setVisibility(8);
        setBackgroundColor(-16777216);
        getBackground().setAlpha(180);
        this.mProgressBar = new ProgressBar(p1);
        this.mProgressIndicatorRadius = Dips.asIntPixels(25.0f, getContext());
        this.mProgressBar.setIndeterminate(true);
        View view = this.mProgressBar;
        if (view != null) {
            addView(view);
        }
    }

    protected void safedk_SpinningProgressView_onLayout_33a4f19c0974e594be50fb1f6f4a6ff6(boolean p0, int p1, int p2, int p3, int p4) {
        if (p0) {
            int centerX = (p1 + p3) / 2;
            int centerY = (p2 + p4) / 2;
            this.mProgressBar.layout(centerX - this.mProgressIndicatorRadius, centerY - this.mProgressIndicatorRadius, this.mProgressIndicatorRadius + centerX, this.mProgressIndicatorRadius + centerY);
        }
    }

    boolean safedk_SpinningProgressView_addToRoot_17d0b072822f445c25ea72bb59a140ce(View p0) {
        Preconditions.checkNotNull(p0);
        View rootView = p0.getRootView();
        if (rootView == null || !(rootView instanceof ViewGroup)) {
            return false;
        }
        ViewGroup rootViewGroup = (ViewGroup) rootView;
        setVisibility(0);
        setMeasuredDimension(rootView.getWidth(), rootView.getHeight());
        if (this != null) {
            rootViewGroup.addView(this);
        }
        forceLayout();
        return true;
    }

    boolean safedk_SpinningProgressView_removeFromRoot_7a64bae3ee91b1c7a240bd4db722a7fe() {
        Views.removeFromParent(this);
        setVisibility(8);
        return true;
    }
}
