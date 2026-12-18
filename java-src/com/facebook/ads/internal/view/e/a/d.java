package com.facebook.ads.internal.view.e.a;

import android.content.Context;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.i.c.g;
import com.facebook.ads.internal.view.i.c.l;
import com.facebook.ads.internal.view.y;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d extends FrameLayout {
    private static final int a = 0;
    private final com.facebook.ads.internal.s.c b;
    private y c;
    private com.facebook.ads.internal.view.i.c.f d;
    private l e;
    private g f;

    @Nullable
    private com.facebook.ads.internal.view.i.b g;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;-><clinit>()V");
            safedk_d_clinit_dbebfe417402a11c16a741479e08aa0d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context, com.facebook.ads.internal.s.c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d(Context p1, com.facebook.ads.internal.s.c p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/e/a/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/s/c;)V")) {
            return;
        }
        super(p1);
        this.b = p2;
        setUpView(p1);
    }

    static /* synthetic */ l a(d dVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/view/e/a/d;)Lcom/facebook/ads/internal/view/i/c/l;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (l) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/c/l;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/view/e/a/d;)Lcom/facebook/ads/internal/view/i/c/l;");
        l lVarSafedk_d_a_b74419796e5f3edc6b81363f766c967f = safedk_d_a_b74419796e5f3edc6b81363f766c967f(dVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/view/e/a/d;)Lcom/facebook/ads/internal/view/i/c/l;");
        return lVarSafedk_d_a_b74419796e5f3edc6b81363f766c967f;
    }

    static l safedk_d_a_b74419796e5f3edc6b81363f766c967f(d p0) {
        return p0.e;
    }

    static void safedk_d_clinit_dbebfe417402a11c16a741479e08aa0d() {
        a = (int) (16.0f * x.b);
    }

    private void safedk_d_setUpPlugins_0e78816b861dc8d766b6f4ccbad4b713(Context p0) {
        this.c.d();
        this.f = new g(p0);
        this.c.a(this.f);
        this.d = new com.facebook.ads.internal.view.i.c.f(p0);
        this.c.a(new com.facebook.ads.internal.view.i.c.b(p0));
        this.c.a(this.d);
        this.e = new l(p0, true);
        this.c.a(this.e);
        this.c.a(new com.facebook.ads.internal.view.i.c.d(this.e, com.facebook.ads.internal.view.i.c.d.a.c, true, true));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(a, a, a, a);
        this.d.setLayoutParams(layoutParams);
        y yVar = this.c;
        com.facebook.ads.internal.view.i.c.f fVar = this.d;
        if (fVar != null) {
            yVar.addView(fVar);
        }
    }

    private void safedk_d_setUpVideo_1724380eba36f085291db23cfce76d86(Context p0) {
        this.c = new y(p0);
        this.c.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        x.a((View) this.c);
        y yVar = this.c;
        if (yVar != null) {
            addView(yVar);
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.e.a.d.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                d.a(d.this).performClick();
            }
        });
    }

    private void safedk_d_setUpView_ef8ff40c8abab79743040b653241fa30(Context p0) {
        setUpVideo(p0);
        setUpPlugins(p0);
    }

    private void setUpPlugins(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->setUpPlugins(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->setUpPlugins(Landroid/content/Context;)V");
            safedk_d_setUpPlugins_0e78816b861dc8d766b6f4ccbad4b713(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->setUpPlugins(Landroid/content/Context;)V");
        }
    }

    private void setUpVideo(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->setUpVideo(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->setUpVideo(Landroid/content/Context;)V");
            safedk_d_setUpVideo_1724380eba36f085291db23cfce76d86(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->setUpVideo(Landroid/content/Context;)V");
        }
    }

    private void setUpView(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->setUpView(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->setUpView(Landroid/content/Context;)V");
            safedk_d_setUpView_ef8ff40c8abab79743040b653241fa30(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->setUpView(Landroid/content/Context;)V");
        }
    }

    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->a()V");
            safedk_d_a_c2ca45c93c71f82072de01da1f0ca654();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->a()V");
        }
    }

    public void a(com.facebook.ads.internal.o.f fVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/o/f;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/o/f;)V");
            safedk_d_a_82c8fdf9a435be2c8b66bbeba6e90cb5(fVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/o/f;)V");
        }
    }

    public void a(com.facebook.ads.internal.s.c cVar, String str, Map<String, String> map) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Ljava/util/Map;)V");
            safedk_d_a_fcb758b82f16a274bf0f548d3db3c9e9(cVar, str, map);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    public void a(com.facebook.ads.internal.view.i.a.a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
            safedk_d_a_49e6d4375db63490a2aa1e1e8c24d41f(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->a(Lcom/facebook/ads/internal/view/i/a/a;)V");
        }
    }

    public boolean b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->b()Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->b()Z");
        boolean zSafedk_d_b_45b7bbb5aaefcbc91409ed0af75b4ebc = safedk_d_b_45b7bbb5aaefcbc91409ed0af75b4ebc();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->b()Z");
        return zSafedk_d_b_45b7bbb5aaefcbc91409ed0af75b4ebc;
    }

    public void c() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->c()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->c()V");
            safedk_d_c_3729fe6640e8654ea400f659219bdf4b();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->c()V");
        }
    }

    @VisibleForTesting
    public com.facebook.ads.internal.view.i.a getSimpleVideoView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->getSimpleVideoView()Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->getSimpleVideoView()Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_d_getSimpleVideoView_180ef0b887bfa2049646f79a76767f27 = safedk_d_getSimpleVideoView_180ef0b887bfa2049646f79a76767f27();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->getSimpleVideoView()Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_d_getSimpleVideoView_180ef0b887bfa2049646f79a76767f27;
    }

    public float getVolume() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->getVolume()F");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0.0f;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->getVolume()F");
        float fSafedk_d_getVolume_8755055394e403073d0a7042ca3d34bd = safedk_d_getVolume_8755055394e403073d0a7042ca3d34bd();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->getVolume()F");
        return fSafedk_d_getVolume_8755055394e403073d0a7042ca3d34bd;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_d_a_49e6d4375db63490a2aa1e1e8c24d41f(com.facebook.ads.internal.view.i.a.a p0) {
        this.c.a(p0);
    }

    public void safedk_d_a_82c8fdf9a435be2c8b66bbeba6e90cb5(com.facebook.ads.internal.o.f p0) {
        this.c.getEventBus().a(p0);
    }

    public void safedk_d_a_c2ca45c93c71f82072de01da1f0ca654() {
        this.c.a(true);
    }

    public void safedk_d_a_fcb758b82f16a274bf0f548d3db3c9e9(com.facebook.ads.internal.s.c p0, String p1, Map<String, String> map) {
        c();
        this.g = new com.facebook.ads.internal.view.i.b(getContext(), p0, this.c, p1, map);
    }

    public boolean safedk_d_b_45b7bbb5aaefcbc91409ed0af75b4ebc() {
        return this.c.j();
    }

    public void safedk_d_c_3729fe6640e8654ea400f659219bdf4b() {
        if (this.g != null) {
            this.g.a();
            this.g = null;
        }
    }

    @VisibleForTesting
    public com.facebook.ads.internal.view.i.a safedk_d_getSimpleVideoView_180ef0b887bfa2049646f79a76767f27() {
        return this.c;
    }

    public float safedk_d_getVolume_8755055394e403073d0a7042ca3d34bd() {
        return this.c.getVolume();
    }

    public void safedk_d_setPlaceholderUrl_4716c1d861c70a74cbf2317d6e8fa93e(String p0) {
        this.f.setImage(p0);
    }

    public void safedk_d_setVideoURI_e862f6035705f426e105460cccdc28cd(String p0) {
        this.c.setVideoURI(p0);
    }

    public void safedk_d_setVolume_5f05e6d3789e79f3d6fa3a2e176add5d(float p0) {
        this.c.setVolume(p0);
        this.d.a();
    }

    public void setPlaceholderUrl(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->setPlaceholderUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->setPlaceholderUrl(Ljava/lang/String;)V");
            safedk_d_setPlaceholderUrl_4716c1d861c70a74cbf2317d6e8fa93e(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->setPlaceholderUrl(Ljava/lang/String;)V");
        }
    }

    public void setVideoURI(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->setVideoURI(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->setVideoURI(Ljava/lang/String;)V");
            safedk_d_setVideoURI_e862f6035705f426e105460cccdc28cd(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->setVideoURI(Ljava/lang/String;)V");
        }
    }

    public void setVolume(float f) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a/d;->setVolume(F)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a/d;->setVolume(F)V");
            safedk_d_setVolume_5f05e6d3789e79f3d6fa3a2e176add5d(f);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a/d;->setVolume(F)V");
        }
    }
}
