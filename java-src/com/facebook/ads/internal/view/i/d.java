package com.facebook.ads.internal.view.i;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.internal.view.i.c.g;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class d extends RelativeLayout {
    private final com.facebook.ads.internal.view.i.d.c a;

    @Nullable
    private g b;
    private WeakReference<a> c;

    /* JADX INFO: loaded from: classes.dex */
    public interface a {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Context context, com.facebook.ads.internal.view.i.d.c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/i/d/c;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/i/d/c;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private d(Context p1, com.facebook.ads.internal.view.i.d.c p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/i/d/c;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/d;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/view/i/d/c;)V")) {
            return;
        }
        super(p1);
        this.a = p2;
        x.b((View) this.a);
        View view = this.a.getView();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    public void a(com.facebook.ads.internal.view.i.a.c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d;->a(Lcom/facebook/ads/internal/view/i/a/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d;->a(Lcom/facebook/ads/internal/view/i/a/c;)V");
            safedk_d_a_a4d59f62bbc56b3e44d033f381b5b1d4(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d;->a(Lcom/facebook/ads/internal/view/i/a/c;)V");
        }
    }

    public void b(com.facebook.ads.internal.view.i.a.c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d;->b(Lcom/facebook/ads/internal/view/i/a/c;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d;->b(Lcom/facebook/ads/internal/view/i/a/c;)V");
            safedk_d_b_f37f7b8af52d856d0301d109cd91ab07(cVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d;->b(Lcom/facebook/ads/internal/view/i/a/c;)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d;->onLayout(ZIIII)V");
        safedk_d_onLayout_34900fcf9cef4bbac96ee416016b7a8e(z, i, i2, i3, i4);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d;->onLayout(ZIIII)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d;->onMeasure(II)V");
            safedk_d_onMeasure_af45d1535db7a0bcbcf818c0c23a3196(i, i2);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d;->onMeasure(II)V");
        }
    }

    public void safedk_d_a_a4d59f62bbc56b3e44d033f381b5b1d4(com.facebook.ads.internal.view.i.a.c p0) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (p0 != null) {
            addView(p0, layoutParams);
        }
        this.b = (g) p0;
    }

    public void safedk_d_b_f37f7b8af52d856d0301d109cd91ab07(com.facebook.ads.internal.view.i.a.c p0) {
        x.b(p0);
        this.b = null;
    }

    protected void safedk_d_onLayout_34900fcf9cef4bbac96ee416016b7a8e(boolean p0, int p1, int p2, int p3, int p4) {
        ((View) this.a).layout(0, 0, getWidth(), getHeight());
        if (this.b != null) {
            this.b.layout(0, 0, getWidth(), getHeight());
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0077 A[PHI: r0 r1 r3
      0x0077: PHI (r0v3 int) = (r0v2 int), (r0v2 int), (r0v13 int), (r0v13 int), (r0v11 int), (r0v11 int) binds: [B:3:0x0019, B:4:0x001b, B:35:0x0080, B:36:0x0082, B:29:0x0073, B:30:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r1v1 int) = (r1v0 int), (r1v0 int), (r1v3 int), (r1v3 int), (r1v7 int), (r1v7 int) binds: [B:3:0x0019, B:4:0x001b, B:35:0x0080, B:36:0x0082, B:29:0x0073, B:30:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r3v1 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v3 boolean), (r3v3 boolean), (r3v3 boolean), (r3v3 boolean) binds: [B:3:0x0019, B:4:0x001b, B:35:0x0080, B:36:0x0082, B:29:0x0073, B:30:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    protected void safedk_d_onMeasure_af45d1535db7a0bcbcf818c0c23a3196(int p0, int p1) {
        int size;
        boolean z = false;
        int videoWidth = this.a.getVideoWidth();
        int videoHeight = this.a.getVideoHeight();
        int defaultSize = getDefaultSize(videoWidth, p0);
        int defaultSize2 = getDefaultSize(videoHeight, p1);
        if (videoWidth <= 0 || videoHeight <= 0) {
            size = defaultSize;
        } else {
            z = true;
            int mode = View.MeasureSpec.getMode(p0);
            size = View.MeasureSpec.getSize(p0);
            int mode2 = View.MeasureSpec.getMode(p1);
            defaultSize2 = View.MeasureSpec.getSize(p1);
            if (mode == 1073741824 && mode2 == 1073741824) {
                if (videoWidth * defaultSize2 < size * videoHeight) {
                    size = (defaultSize2 * videoWidth) / videoHeight;
                } else if (videoWidth * defaultSize2 > size * videoHeight) {
                    defaultSize2 = (size * videoHeight) / videoWidth;
                }
            } else if (mode == 1073741824) {
                int i = (size * videoHeight) / videoWidth;
                if (mode2 != Integer.MIN_VALUE || i <= defaultSize2) {
                    defaultSize2 = i;
                }
            } else if (mode2 == 1073741824) {
                defaultSize = (defaultSize2 * videoWidth) / videoHeight;
                if (mode != Integer.MIN_VALUE || defaultSize <= size) {
                    size = defaultSize;
                }
            } else {
                if (mode2 != Integer.MIN_VALUE || videoHeight <= defaultSize2) {
                    defaultSize2 = videoHeight;
                    defaultSize = videoWidth;
                } else {
                    defaultSize = (defaultSize2 * videoWidth) / videoHeight;
                }
                if (mode != Integer.MIN_VALUE || defaultSize <= size) {
                    size = defaultSize;
                } else {
                    defaultSize2 = (size * videoHeight) / videoWidth;
                }
            }
        }
        setMeasuredDimension(size, defaultSize2);
        if (!z || this.c == null || this.c.get() == null) {
            return;
        }
        this.c.get().a();
    }

    public void safedk_d_setViewImplInflationListener_7ed7a04d568ba9de8022679e977c8b3b(a p0) {
        this.c = new WeakReference<>(p0);
    }

    public void setViewImplInflationListener(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/d;->setViewImplInflationListener(Lcom/facebook/ads/internal/view/i/d$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/d;->setViewImplInflationListener(Lcom/facebook/ads/internal/view/i/d$a;)V");
            safedk_d_setViewImplInflationListener_7ed7a04d568ba9de8022679e977c8b3b(aVar);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/d;->setViewImplInflationListener(Lcom/facebook/ads/internal/view/i/d$a;)V");
        }
    }
}
