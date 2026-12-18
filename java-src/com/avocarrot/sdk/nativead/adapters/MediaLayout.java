package com.avocarrot.sdk.nativead.adapters;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.avocarrot.sdk.nativead.R;
import com.avocarrot.sdk.nativead.internal.listeners.MediaListener;
import com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener;
import com.avocarrot.sdk.nativead.vast.NativeVastPlayerView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class MediaLayout extends RelativeLayout implements NativeAdVastPlayerViewListener {

    @NonNull
    private final ImageView imageView;

    @Nullable
    private MediaListener listener;

    @Nullable
    private NativeVastPlayerView vastPlayerView;

    /* JADX WARN: Illegal instructions before constructor call */
    private MediaLayout(@NonNull Context context) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* synthetic */ MediaLayout(Context x0, AnonymousClass1 x1) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/nativead/adapters/MediaLayout$1;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(x0, x1, startTimeStats);
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/nativead/adapters/MediaLayout$1;)V");
    }

    static /* synthetic */ ImageView access$000(MediaLayout x0) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->access$000(Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;)Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->access$000(Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;)Landroid/widget/ImageView;");
        ImageView imageView = x0.imageView;
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->access$000(Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;)Landroid/widget/ImageView;");
        return imageView;
    }

    static /* synthetic */ NativeVastPlayerView access$100(MediaLayout x0) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->access$100(Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;)Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView;");
        if (!DexBridge.isSDKEnabled("com.avocarrot")) {
            return (NativeVastPlayerView) DexBridge.generateEmptyObject("Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->access$100(Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;)Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView;");
        NativeVastPlayerView nativeVastPlayerView = x0.vastPlayerView;
        startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->access$100(Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;)Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView;");
        return nativeVastPlayerView;
    }

    void clear() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->clear()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->clear()V");
            safedk_MediaLayout_clear_780a5bcca337e6bc116332c0e493ecc2();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->clear()V");
        }
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onClick() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onClick()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onClick()V");
            safedk_MediaLayout_onClick_ba8ceb3cac8ab0044e33603f7ce10f86();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onClick()V");
        }
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onCompleted() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onCompleted()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onCompleted()V");
            safedk_MediaLayout_onCompleted_0cd1cf7df1a4426eb70588755e1873c1();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onCompleted()V");
        }
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onError() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onError()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onError()V");
            safedk_MediaLayout_onError_53721eb0be7e5d0414120c6104d18f5b();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onError()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.avocarrot.sdk.nativead.listeners.NativeAdVastPlayerViewListener
    public void onStarted() {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onStarted()V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onStarted()V");
            safedk_MediaLayout_onStarted_f2f895ddf5a599db3badfe80157037c7();
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->onStarted()V");
        }
    }

    void setImage(@Nullable Drawable drawable, @NonNull View.OnClickListener clickListener) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setImage(Landroid/graphics/drawable/Drawable;Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setImage(Landroid/graphics/drawable/Drawable;Landroid/view/View$OnClickListener;)V");
            safedk_MediaLayout_setImage_0889cd4240155171a6acfd61a2cf5ac3(drawable, clickListener);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setImage(Landroid/graphics/drawable/Drawable;Landroid/view/View$OnClickListener;)V");
        }
    }

    void setListener(@Nullable MediaListener listener) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setListener(Lcom/avocarrot/sdk/nativead/internal/listeners/MediaListener;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setListener(Lcom/avocarrot/sdk/nativead/internal/listeners/MediaListener;)V");
            safedk_MediaLayout_setListener_e3012df1ae6bba5f79e510a3b40443ee(listener);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setListener(Lcom/avocarrot/sdk/nativead/internal/listeners/MediaListener;)V");
        }
    }

    void setVastPlayerView(@Nullable NativeVastPlayerView vastPlayerView) {
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setVastPlayerView(Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView;)V");
        if (DexBridge.isSDKEnabled("com.avocarrot")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.avocarrot", "Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setVastPlayerView(Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView;)V");
            safedk_MediaLayout_setVastPlayerView_33e153f955b0fd9be003d70f8aa24cd6(vastPlayerView);
            startTimeStats.stopMeasure("Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;->setVastPlayerView(Lcom/avocarrot/sdk/nativead/vast/NativeVastPlayerView;)V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MediaLayout(Context p1, AnonymousClass1 p2, StartTimeStats p3) {
        this(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/nativead/adapters/MediaLayout$1;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;Lcom/avocarrot/sdk/nativead/adapters/MediaLayout$1;)V")) {
            this(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaLayout(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Avocarrot|SafeDK: Execution> Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.avocarrot|Lcom/avocarrot/sdk/nativead/adapters/MediaLayout;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        RelativeLayout.LayoutParams imageParams = new RelativeLayout.LayoutParams(-1, -1);
        imageParams.addRule(13, -1);
        this.imageView = new ImageView(p1);
        this.imageView.setLayoutParams(imageParams);
        this.imageView.setBackgroundColor(0);
        this.imageView.setVisibility(8);
        ImageView imageView = this.imageView;
        if (imageView != null) {
            addView(imageView);
        }
    }

    void safedk_MediaLayout_setImage_0889cd4240155171a6acfd61a2cf5ac3(Drawable p0, View.OnClickListener p1) {
        this.imageView.setImageDrawable(p0);
        this.imageView.setOnClickListener(p1);
    }

    void safedk_MediaLayout_setListener_e3012df1ae6bba5f79e510a3b40443ee(MediaListener p0) {
        this.listener = p0;
    }

    void safedk_MediaLayout_setVastPlayerView_33e153f955b0fd9be003d70f8aa24cd6(NativeVastPlayerView p0) {
        this.vastPlayerView = p0;
    }

    void safedk_MediaLayout_clear_780a5bcca337e6bc116332c0e493ecc2() {
        this.listener = null;
        if (this.vastPlayerView != null) {
            this.vastPlayerView.clear();
            this.vastPlayerView.setListener((NativeAdVastPlayerViewListener) null);
        }
    }

    public void safedk_MediaLayout_onClick_ba8ceb3cac8ab0044e33603f7ce10f86() {
    }

    public void safedk_MediaLayout_onError_53721eb0be7e5d0414120c6104d18f5b() {
        post(new Runnable() { // from class: com.avocarrot.sdk.nativead.adapters.MediaLayout.1
            @Override // java.lang.Runnable
            public void run() {
                if (MediaLayout.access$000(MediaLayout.this).getDrawable() == null) {
                    MediaLayout.this.setVisibility(8);
                    return;
                }
                MediaLayout.access$000(MediaLayout.this).setVisibility(0);
                if (MediaLayout.access$100(MediaLayout.this) != null) {
                    MediaLayout.access$100(MediaLayout.this).setVisibility(8);
                }
            }
        });
    }

    public void safedk_MediaLayout_onCompleted_0cd1cf7df1a4426eb70588755e1873c1() {
        if (this.listener != null) {
            this.listener.onVideoCompleted();
        }
    }

    public void safedk_MediaLayout_onStarted_f2f895ddf5a599db3badfe80157037c7() {
        setVisibility(0);
        this.imageView.setVisibility(8);
        if (this.vastPlayerView != null) {
            this.vastPlayerView.setVisibility(0);
        }
        if (this.listener != null) {
            this.listener.onVideoStarted();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder {

        @Nullable
        private MediaListener mediaListener;

        @Nullable
        private NativeVastPlayerView.Builder vastPlayerViewBuilder;

        @NonNull
        Builder setVastPlayerView(@Nullable NativeVastPlayerView.Builder vastPlayerViewBuilder) {
            this.vastPlayerViewBuilder = vastPlayerViewBuilder;
            return this;
        }

        @NonNull
        Builder setMediaListener(@Nullable MediaListener mediaListener) {
            this.mediaListener = mediaListener;
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View, com.avocarrot.sdk.nativead.vast.NativeVastPlayerView] */
        /* JADX WARN: Type inference failed for: r2v2 */
        @Nullable
        public MediaLayout build(@NonNull Context context) {
            AnonymousClass1 anonymousClass1 = null;
            ?? r2 = this.vastPlayerViewBuilder == null ? 0 : (NativeVastPlayerView) this.vastPlayerViewBuilder.build(context);
            if (r2 == 0 || this.mediaListener == null) {
                return null;
            }
            MediaLayout mediaLayout = new MediaLayout(context, anonymousClass1);
            mediaLayout.setListener(this.mediaListener);
            mediaLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            mediaLayout.setBackgroundColor(0);
            mediaLayout.setId(R.id.avo_nativead_media_view);
            RelativeLayout.LayoutParams mediaParams = new RelativeLayout.LayoutParams(-1, -1);
            mediaParams.addRule(13, -1);
            r2.setLayoutParams(mediaParams);
            r2.setListener(mediaLayout);
            mediaLayout.setVastPlayerView(r2);
            if (r2 != 0) {
                mediaLayout.addView(r2);
                return mediaLayout;
            }
            return mediaLayout;
        }
    }
}
