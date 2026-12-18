package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.s.c;
import com.facebook.ads.internal.t.f;
import com.facebook.ads.internal.t.g;
import com.facebook.ads.internal.view.c.b;
import com.facebook.ads.internal.view.c.d;
import com.facebook.ads.internal.view.c.e;
import com.facebook.ads.internal.view.j;
import com.facebook.ads.internal.view.q;
import com.facebook.ads.internal.w.b.x;
import com.facebook.ads.internal.w.h.a;
import com.google.android.gms.dynamite.ProviderConstants;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class MediaView extends f {
    private static final String a = null;
    private j b;
    private ImageView c;
    private b d;
    private RecyclerView e;
    private MediaViewVideoRenderer f;
    private View g;

    @Nullable
    private MediaViewListener h;
    private boolean i;
    private boolean j;
    private boolean k;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;-><clinit>()V");
            safedk_MediaView_clinit_35ecc4fe0cd2ceeb1954b4bc2de470e8();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaView(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaView(Context context, AttributeSet attributeSet) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @TargetApi(21)
    public MediaView(Context context, AttributeSet attributeSet, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, i2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaView(Context p1, AttributeSet p2, int p3, int p4, StartTimeStats p5) {
        super(p1, p2, p3, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V")) {
            return;
        }
        super(p1, p2, p3, p4);
        setIconView(new ImageView(p1, p2, p3, p4));
        setImageRenderer(new b(p1, p2, p3, p4));
        this.b = new j(p1, p2, p3);
        b();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(p1, p2, p3, p4));
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        setIconView(new ImageView(p1, p2, p3));
        setImageRenderer(new b(p1, p2, p3));
        this.b = new j(p1, p2, p3);
        b();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(p1, p2, p3));
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        setIconView(new ImageView(p1, p2));
        setImageRenderer(new b(p1, p2));
        this.b = new j(p1, p2);
        b();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(p1, p2));
        a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MediaView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/MediaView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        setIconView(new ImageView(p1));
        setImageRenderer(new b(p1));
        this.b = new j(p1);
        b();
        setVideoRenderer(new DefaultMediaViewVideoRenderer(p1));
        a();
    }

    static /* synthetic */ MediaViewVideoRenderer a(MediaView mediaView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->a(Lcom/facebook/ads/MediaView;)Lcom/facebook/ads/MediaViewVideoRenderer;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (MediaViewVideoRenderer) DexBridge.generateEmptyObject("Lcom/facebook/ads/MediaViewVideoRenderer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->a(Lcom/facebook/ads/MediaView;)Lcom/facebook/ads/MediaViewVideoRenderer;");
        MediaViewVideoRenderer mediaViewVideoRendererSafedk_MediaView_a_9f0d462dd8487c7e703ffe2aaaa22ad3 = safedk_MediaView_a_9f0d462dd8487c7e703ffe2aaaa22ad3(mediaView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->a(Lcom/facebook/ads/MediaView;)Lcom/facebook/ads/MediaViewVideoRenderer;");
        return mediaViewVideoRendererSafedk_MediaView_a_9f0d462dd8487c7e703ffe2aaaa22ad3;
    }

    private void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->a()V");
            safedk_MediaView_a_17b2adee55231c02a5ba4a45f16ab242();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->a()V");
        }
    }

    private void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->b()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->b()V");
            safedk_MediaView_b_1342f093626d49450e67ea39761db959();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->b()V");
        }
    }

    private void safedk_MediaView_a_17b2adee55231c02a5ba4a45f16ab242() {
        com.facebook.ads.internal.w.b.j.a(this, com.facebook.ads.internal.w.b.j.n);
        com.facebook.ads.internal.w.b.j.a(this.d, com.facebook.ads.internal.w.b.j.n);
        com.facebook.ads.internal.w.b.j.a(this.f, com.facebook.ads.internal.w.b.j.n);
        com.facebook.ads.internal.w.b.j.a(this.e, com.facebook.ads.internal.w.b.j.n);
        this.j = true;
    }

    static MediaViewVideoRenderer safedk_MediaView_a_9f0d462dd8487c7e703ffe2aaaa22ad3(MediaView p0) {
        return p0.f;
    }

    private void safedk_MediaView_b_1342f093626d49450e67ea39761db959() {
        if (this.i) {
            throw new IllegalStateException("Carousel renderer must be set before nativeAd.");
        }
        if (this.e != null) {
            x.b(this.b);
        }
        float f = x.b;
        int iRound = Math.round(4.0f * f);
        int iRound2 = Math.round(f * 12.0f);
        this.b.setChildSpacing(iRound);
        this.b.setPadding(0, iRound2, 0, iRound2);
        this.b.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        View view = this.b;
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    static void safedk_MediaView_clinit_35ecc4fe0cd2ceeb1954b4bc2de470e8() {
        a = MediaView.class.getSimpleName();
    }

    private void safedk_MediaView_setIconView_df80ba3efd98cc37147b4c4ee9bd6dde(ImageView p0) {
        if (this.i) {
            throw new IllegalStateException("Image renderer must be set before nativeBannerAd.");
        }
        if (this.c != null) {
            x.b(this.c);
        }
        p0.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        if (p0 != null) {
            addView(p0, layoutParams);
        }
        this.c = p0;
    }

    private void safedk_MediaView_setImageRenderer_9eefbe0dbbf73719f385029992d8d0cd(b p0) {
        if (this.i) {
            throw new IllegalStateException("Image renderer must be set before nativeAd.");
        }
        if (this.d != null) {
            removeView(this.d);
        }
        p0.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        if (p0 != null) {
            addView(p0, layoutParams);
        }
        this.d = p0;
    }

    private void setIconView(ImageView imageView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->setIconView(Landroid/widget/ImageView;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setIconView(Landroid/widget/ImageView;)V");
            safedk_MediaView_setIconView_df80ba3efd98cc37147b4c4ee9bd6dde(imageView);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setIconView(Landroid/widget/ImageView;)V");
        }
    }

    private void setImageRenderer(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->setImageRenderer(Lcom/facebook/ads/internal/view/c/b;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setImageRenderer(Lcom/facebook/ads/internal/view/c/b;)V");
            safedk_MediaView_setImageRenderer_9eefbe0dbbf73719f385029992d8d0cd(bVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setImageRenderer(Lcom/facebook/ads/internal/view/c/b;)V");
        }
    }

    @VisibleForTesting
    void a(View view, ViewGroup.LayoutParams layoutParams) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->a(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->a(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
            safedk_MediaView_a_a8f11e7cc8761d6465e8c0f676ab7a5a(view, layoutParams);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->a(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        }
    }

    void a(NativeAdBase nativeAdBase, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->a(Lcom/facebook/ads/NativeAdBase;Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->a(Lcom/facebook/ads/NativeAdBase;Z)V");
            safedk_MediaView_a_3a0437bb54cfa6adff1388d854cad178(nativeAdBase, z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->a(Lcom/facebook/ads/NativeAdBase;Z)V");
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;)V");
        safedk_MediaView_addView_e758ff168ac5131d59118725c7227e4c(view);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;I)V");
        safedk_MediaView_addView_0e64567d1b630e4461e9c4b2e78ca3a6(view, i);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;I)V");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, i, i2);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;II)V");
        safedk_MediaView_addView_6e1222534420b50acaf53cdf07d42346(view, i, i2);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;II)V");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, i, layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
        safedk_MediaView_addView_118a6983a45b23d2793071e05b644ae1(view, i, layoutParams);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.addView(view, layoutParams);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
        safedk_MediaView_addView_0750a304890f17bb5917539d9aa45b95(view, layoutParams);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void bringChildToFront(View view) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->bringChildToFront(Landroid/view/View;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.bringChildToFront(view);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->bringChildToFront(Landroid/view/View;)V");
        safedk_MediaView_bringChildToFront_f081fccf5c55b3d0f5ee03a28cd74793(view);
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->bringChildToFront(Landroid/view/View;)V");
    }

    public void destroy() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->destroy()V");
            safedk_MediaView_destroy_029e656a47da2214a86cb9cda791bd61();
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->destroy()V");
        }
    }

    @Override // com.facebook.ads.internal.t.f
    protected View getAdContentsView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->getAdContentsView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->getAdContentsView()Landroid/view/View;");
        View viewSafedk_MediaView_getAdContentsView_02aebe2c910eadce9aff967cd338a975 = safedk_MediaView_getAdContentsView_02aebe2c910eadce9aff967cd338a975();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->getAdContentsView()Landroid/view/View;");
        return viewSafedk_MediaView_getAdContentsView_02aebe2c910eadce9aff967cd338a975;
    }

    protected c getAdEventManager() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        c cVarSafedk_MediaView_getAdEventManager_3fd76daf31cd03103eb99f78b8d8b999 = safedk_MediaView_getAdEventManager_3fd76daf31cd03103eb99f78b8d8b999();
        startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->getAdEventManager()Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_MediaView_getAdEventManager_3fd76daf31cd03103eb99f78b8d8b999;
    }

    @Override // com.facebook.ads.internal.t.f, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    void safedk_MediaView_a_3a0437bb54cfa6adff1388d854cad178(final NativeAdBase p0, boolean p1) {
        this.i = true;
        p0.b(this);
        this.d.setVisibility(8);
        this.d.a(null, null);
        this.f.setVisibility(8);
        this.f.a();
        if (this.e != null) {
            this.e.setVisibility(8);
            this.e.setAdapter(null);
        }
        this.c.setVisibility(0);
        bringChildToFront(this.c);
        this.g = this.c;
        d dVarA = new d(this.c).a();
        if (p1) {
            dVarA.a(new e() { // from class: com.facebook.ads.MediaView.1
                @Override // com.facebook.ads.internal.view.c.e
                public void a(boolean z) {
                    p0.f().a(z, true);
                }
            });
        }
        g gVarI = p0.f().i();
        if (gVarI != null) {
            dVarA.a(gVarI.a());
            return;
        }
        if (p1) {
            p0.f().a(false, true);
        }
        a.b(getContext(), ProviderConstants.API_PATH, com.facebook.ads.internal.w.h.b.h, new Exception("Native Ad Icon is null. Loaded: " + p0.f().f()));
    }

    @VisibleForTesting
    void safedk_MediaView_a_a8f11e7cc8761d6465e8c0f676ab7a5a(View p0, ViewGroup.LayoutParams p1) {
        this.j = false;
        if (p0 != null) {
            addView(p0, p1);
        }
        this.j = true;
    }

    public void safedk_MediaView_addView_0750a304890f17bb5917539d9aa45b95(View p0, ViewGroup.LayoutParams p1) {
        if (this.j || p0 == null) {
            return;
        }
        super.addView(p0, p1);
    }

    public void safedk_MediaView_addView_0e64567d1b630e4461e9c4b2e78ca3a6(View p0, int p1) {
        if (this.j || p0 == null) {
            return;
        }
        super.addView(p0, p1);
    }

    public void safedk_MediaView_addView_118a6983a45b23d2793071e05b644ae1(View p0, int p1, ViewGroup.LayoutParams p2) {
        if (this.j || p0 == null) {
            return;
        }
        super.addView(p0, p1, p2);
    }

    public void safedk_MediaView_addView_6e1222534420b50acaf53cdf07d42346(View p0, int p1, int p2) {
        if (this.j || p0 == null) {
            return;
        }
        super.addView(p0, p1, p2);
    }

    public void safedk_MediaView_addView_e758ff168ac5131d59118725c7227e4c(View p0) {
        if (this.j || p0 == null) {
            return;
        }
        super.addView(p0);
    }

    public void safedk_MediaView_bringChildToFront_f081fccf5c55b3d0f5ee03a28cd74793(View p0) {
        if (p0 == this.e || p0 == this.f || p0 == this.d || p0 == this.c) {
            super.bringChildToFront(p0);
        }
    }

    public void safedk_MediaView_destroy_029e656a47da2214a86cb9cda791bd61() {
        this.f.pause(false);
        this.f.destroy();
    }

    protected View safedk_MediaView_getAdContentsView_02aebe2c910eadce9aff967cd338a975() {
        return this.g;
    }

    protected c safedk_MediaView_getAdEventManager_3fd76daf31cd03103eb99f78b8d8b999() {
        return com.facebook.ads.internal.s.d.a(getContext());
    }

    public void safedk_MediaView_setListener_0a94a9aadbd68db68105573ed00e1f57(final MediaViewListener p0) {
        this.h = p0;
        if (p0 == null) {
            this.f.setListener(null);
        } else {
            this.f.setListener(new q() { // from class: com.facebook.ads.MediaView.4
                @Override // com.facebook.ads.internal.view.q
                public void a() {
                    p0.onVolumeChange(MediaView.this, MediaView.a(MediaView.this).getVolume());
                }

                @Override // com.facebook.ads.internal.view.q
                public void b() {
                    p0.onPause(MediaView.this);
                }

                @Override // com.facebook.ads.internal.view.q
                public void c() {
                    p0.onPlay(MediaView.this);
                }

                @Override // com.facebook.ads.internal.view.q
                public void d() {
                    p0.onFullscreenBackground(MediaView.this);
                }

                @Override // com.facebook.ads.internal.view.q
                public void e() {
                    p0.onFullscreenForeground(MediaView.this);
                }

                @Override // com.facebook.ads.internal.view.q
                public void f() {
                    p0.onExitFullscreen(MediaView.this);
                }

                @Override // com.facebook.ads.internal.view.q
                public void g() {
                    p0.onEnterFullscreen(MediaView.this);
                }

                @Override // com.facebook.ads.internal.view.q
                public void h() {
                    p0.onComplete(MediaView.this);
                }
            });
        }
    }

    void safedk_MediaView_setNativeAd_b65722a288dbee31b83ffc8cce90be75(final NativeAd p0) {
        boolean z;
        this.i = true;
        p0.a(this);
        this.c.setVisibility(8);
        this.c.setImageDrawable(null);
        if (p0.d() != null) {
            Iterator<NativeAd> it = p0.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = true;
                    break;
                } else if (it.next().getAdCoverImage() == null) {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
        }
        if (z) {
            boolean zQ = com.facebook.ads.internal.r.a.q(getContext());
            this.e = this.b;
            ((j) this.e).setCurrentPosition(0);
            com.facebook.ads.internal.adapters.a.a bVar = zQ ? new com.facebook.ads.internal.adapters.a.b((j) this.e, p0.f().u()) : new com.facebook.ads.internal.adapters.a.c((j) this.e, p0.f().u());
            bVar.a(new com.facebook.ads.internal.adapters.a.a.InterfaceC0042a() { // from class: com.facebook.ads.MediaView.2
                @Override // com.facebook.ads.internal.adapters.a.a.InterfaceC0042a
                public void a() {
                    p0.f().a(true, true);
                }
            });
            this.e.setAdapter(bVar);
            this.g = this.e;
            this.d.setVisibility(8);
            this.d.a(null, null);
            this.f.setVisibility(8);
            this.f.a();
            bringChildToFront(this.e);
            this.e.setVisibility(0);
            return;
        }
        if (Build.VERSION.SDK_INT >= 14 && !TextUtils.isEmpty(p0.a())) {
            p0.f().b(this.k);
            this.g = this.f.getVideoView();
            this.d.setVisibility(8);
            this.d.a(null, null);
            if (this.e != null) {
                this.e.setVisibility(8);
                this.e.setAdapter(null);
            }
            bringChildToFront(this.f);
            this.f.setNativeAd(p0);
            this.f.setVisibility(0);
            return;
        }
        if (p0.getAdCoverImage() != null) {
            this.g = this.d.getBodyImageView();
            this.f.setVisibility(8);
            this.f.a();
            if (this.e != null) {
                this.e.setVisibility(8);
                this.e.setAdapter(null);
            }
            bringChildToFront(this.d);
            this.d.setVisibility(0);
            new d(this.d).a(getHeight(), getWidth()).a(com.facebook.ads.internal.r.a.m(getContext())).a(new e() { // from class: com.facebook.ads.MediaView.3
                @Override // com.facebook.ads.internal.view.c.e
                public void a(boolean z2) {
                    p0.f().a(z2, true);
                }
            }).a(p0.f().j().a());
        }
    }

    public void safedk_MediaView_setVideoRenderer_263df1243fb92f9991d048d109938932(MediaViewVideoRenderer p0) {
        if (this.i) {
            throw new IllegalStateException("Video renderer must be set before nativeAd.");
        }
        if (this.f != null) {
            removeView(this.f);
            this.f.destroy();
        }
        p0.setAdEventManager(getAdEventManager());
        p0.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        a(p0, layoutParams);
        this.f = p0;
        this.k = !(this.f instanceof DefaultMediaViewVideoRenderer);
    }

    public void setListener(MediaViewListener mediaViewListener) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->setListener(Lcom/facebook/ads/MediaViewListener;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setListener(Lcom/facebook/ads/MediaViewListener;)V");
            safedk_MediaView_setListener_0a94a9aadbd68db68105573ed00e1f57(mediaViewListener);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setListener(Lcom/facebook/ads/MediaViewListener;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setNativeAd(NativeAd nativeAd) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
            safedk_MediaView_setNativeAd_b65722a288dbee31b83ffc8cce90be75(nativeAd);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setNativeAd(Lcom/facebook/ads/NativeAd;)V");
        }
    }

    public void setVideoRenderer(MediaViewVideoRenderer mediaViewVideoRenderer) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/MediaView;->setVideoRenderer(Lcom/facebook/ads/MediaViewVideoRenderer;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/MediaView;->setVideoRenderer(Lcom/facebook/ads/MediaViewVideoRenderer;)V");
            safedk_MediaView_setVideoRenderer_263df1243fb92f9991d048d109938932(mediaViewVideoRenderer);
            startTimeStats.stopMeasure("Lcom/facebook/ads/MediaView;->setVideoRenderer(Lcom/facebook/ads/MediaViewVideoRenderer;)V");
        }
    }
}
