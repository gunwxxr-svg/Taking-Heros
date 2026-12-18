package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class b extends com.facebook.ads.internal.view.i.a.c {
    private WeakReference<AudioManager.OnAudioFocusChangeListener> a;
    private final com.facebook.ads.internal.view.i.b.d b;
    private final com.facebook.ads.internal.view.i.b.j c;
    private final com.facebook.ads.internal.view.i.b.l d;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.i.c.b$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass3 extends com.facebook.ads.internal.view.i.b.l {
        AnonymousClass3() {
        }

        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.k kVar) {
            if (b.a(b.this) == null || b.a(b.this).get() == null) {
                b.a(b.this, new WeakReference(new AudioManager.OnAudioFocusChangeListener() { // from class: com.facebook.ads.internal.view.i.c.b.3.1
                    @Override // android.media.AudioManager.OnAudioFocusChangeListener
                    public void onAudioFocusChange(final int i) {
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.facebook.ads.internal.view.i.c.b.3.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (b.b(b.this) == null || i > 0) {
                                    return;
                                }
                                b.c(b.this).a(false);
                            }
                        });
                    }
                }));
            }
            ((AudioManager) b.this.getContext().getApplicationContext().getSystemService("audio")).requestAudioFocus((AudioManager.OnAudioFocusChangeListener) b.a(b.this).get(), 3, 1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/b;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = null;
        this.b = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.i.c.b.1
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.c cVar) {
                ((AudioManager) b.this.getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(b.a(b.this) == null ? null : (AudioManager.OnAudioFocusChangeListener) b.a(b.this).get());
            }
        };
        this.c = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.i.c.b.2
            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.i iVar) {
                ((AudioManager) b.this.getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(b.a(b.this) == null ? null : (AudioManager.OnAudioFocusChangeListener) b.a(b.this).get());
            }
        };
        this.d = new AnonymousClass3();
    }

    static /* synthetic */ WeakReference a(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;->a(Lcom/facebook/ads/internal/view/i/c/b;)Ljava/lang/ref/WeakReference;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (WeakReference) DexBridge.generateEmptyObject("Ljava/lang/ref/WeakReference;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/b;->a(Lcom/facebook/ads/internal/view/i/c/b;)Ljava/lang/ref/WeakReference;");
        WeakReference weakReferenceSafedk_b_a_51bbb26914c28901d42f775360b123ed = safedk_b_a_51bbb26914c28901d42f775360b123ed(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;->a(Lcom/facebook/ads/internal/view/i/c/b;)Ljava/lang/ref/WeakReference;");
        return weakReferenceSafedk_b_a_51bbb26914c28901d42f775360b123ed;
    }

    static /* synthetic */ WeakReference a(b bVar, WeakReference weakReference) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;->a(Lcom/facebook/ads/internal/view/i/c/b;Ljava/lang/ref/WeakReference;)Ljava/lang/ref/WeakReference;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (WeakReference) DexBridge.generateEmptyObject("Ljava/lang/ref/WeakReference;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/b;->a(Lcom/facebook/ads/internal/view/i/c/b;Ljava/lang/ref/WeakReference;)Ljava/lang/ref/WeakReference;");
        WeakReference weakReferenceSafedk_b_a_18e46dce94c1dedd274e12196dea58fa = safedk_b_a_18e46dce94c1dedd274e12196dea58fa(bVar, weakReference);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;->a(Lcom/facebook/ads/internal/view/i/c/b;Ljava/lang/ref/WeakReference;)Ljava/lang/ref/WeakReference;");
        return weakReferenceSafedk_b_a_18e46dce94c1dedd274e12196dea58fa;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a b(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;->b(Lcom/facebook/ads/internal/view/i/c/b;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/b;->b(Lcom/facebook/ads/internal/view/i/c/b;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_b_b_4669a6324c8edb7bb2934e9ed844f929 = safedk_b_b_4669a6324c8edb7bb2934e9ed844f929(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;->b(Lcom/facebook/ads/internal/view/i/c/b;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_b_b_4669a6324c8edb7bb2934e9ed844f929;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a c(b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;->c(Lcom/facebook/ads/internal/view/i/c/b;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/b;->c(Lcom/facebook/ads/internal/view/i/c/b;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_b_c_f86b8e46f66002f6cf286f80627465f1 = safedk_b_c_f86b8e46f66002f6cf286f80627465f1(bVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;->c(Lcom/facebook/ads/internal/view/i/c/b;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_b_c_f86b8e46f66002f6cf286f80627465f1;
    }

    static WeakReference safedk_b_a_18e46dce94c1dedd274e12196dea58fa(b p0, WeakReference p1) {
        p0.a = p1;
        return p1;
    }

    static WeakReference safedk_b_a_51bbb26914c28901d42f775360b123ed(b p0) {
        return p0.a;
    }

    static com.facebook.ads.internal.view.i.a safedk_b_b_4669a6324c8edb7bb2934e9ed844f929(b p0) {
        return p0.getVideoView();
    }

    static com.facebook.ads.internal.view.i.a safedk_b_c_f86b8e46f66002f6cf286f80627465f1(b p0) {
        return p0.getVideoView();
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/b;->a()V");
        safedk_b_a_c20f2d199b17f87e48959b914177ff48();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;->a()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;->b()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/b;->b()V");
        safedk_b_b_b5d4358c84caaf84f8d9a8668d6b3dd2();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;->b()V");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/b;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/b;->onDetachedFromWindow()V");
        safedk_b_onDetachedFromWindow_e2d9731ebf6978d0ff5c07c02dddd968();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/b;->onDetachedFromWindow()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_b_a_c20f2d199b17f87e48959b914177ff48() {
        super.a();
        if (getVideoView() != null) {
            getVideoView().getEventBus().a(this.d, this.b, this.c);
        }
    }

    protected void safedk_b_b_b5d4358c84caaf84f8d9a8668d6b3dd2() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().b(this.c, this.b, this.d);
        }
        super.b();
    }

    protected void safedk_b_onDetachedFromWindow_e2d9731ebf6978d0ff5c07c02dddd968() {
        ((AudioManager) getContext().getApplicationContext().getSystemService("audio")).abandonAudioFocus(this.a == null ? null : this.a.get());
        super.onDetachedFromWindow();
    }
}
