package com.tapjoy.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class hs extends RelativeLayout implements View.OnClickListener {
    private boolean a;
    private float b;
    private View c;
    private View d;
    private FrameLayout e;
    private ImageView f;
    private hp g;
    private gw h;
    private a i;

    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        void a();

        void a(gu guVar);

        void b();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public hs(Context context, gw gwVar, a aVar) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hs;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs$a;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, gwVar, aVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hs;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs$a;)V");
    }

    private int a(int i) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hs;->a(I)I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hs;->a(I)I");
        int iSafedk_hs_a_85c4a0dd36fc779148908161ccf49dc3 = safedk_hs_a_85c4a0dd36fc779148908161ccf49dc3(i);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hs;->a(I)I");
        return iSafedk_hs_a_85c4a0dd36fc779148908161ccf49dc3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hs;->onClick(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hs;->onClick(Landroid/view/View;)V");
            safedk_hs_onClick_745f9c2f370bd74c7ee445f8557646f5(v);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hs;->onClick(Landroid/view/View;)V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean changed, int left, int top, int right, int bottom) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hs;->onLayout(ZIIII)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onLayout(changed, left, top, right, bottom);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hs;->onLayout(ZIIII)V");
        safedk_hs_onLayout_779a3ea312287c6da59d8102e1222c08(changed, left, top, right, bottom);
        startTimeStats.stopMeasure("Lcom/tapjoy/internal/hs;->onLayout(ZIIII)V");
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hs;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hs;->onMeasure(II)V");
            safedk_hs_onMeasure_1fde314ea7feca0745ff2a7250fb8910(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hs;->onMeasure(II)V");
        }
    }

    public final void setLandscape(boolean landscape) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hs;->setLandscape(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/hs;->setLandscape(Z)V");
            safedk_hs_setLandscape_c397cea641204a4343755530124d0f1c(landscape);
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/hs;->setLandscape(Z)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private hs(Context p1, gw p2, a p3, StartTimeStats p4) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/hs;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs$a;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/internal/hs;-><init>(Landroid/content/Context;Lcom/tapjoy/internal/gw;Lcom/tapjoy/internal/hs$a;)V")) {
            return;
        }
        boolean z = true;
        super(p1);
        this.b = 1.0f;
        this.h = p2;
        this.i = p3;
        Context context = getContext();
        this.c = new View(context);
        this.c.setId(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        layoutParams.addRule(13);
        View view = this.c;
        if (view != null) {
            addView(view, layoutParams);
        }
        this.d = new View(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams2.addRule(13);
        View view2 = this.d;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        this.e = new FrameLayout(context);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams3.addRule(13);
        View view3 = this.e;
        if (view3 != null) {
            addView(view3, layoutParams3);
        }
        this.f = new ImageView(context);
        this.f.setOnClickListener(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(0, 0);
        layoutParams4.addRule(7, this.c.getId());
        layoutParams4.addRule(6, this.c.getId());
        View view4 = this.f;
        if (view4 != null) {
            addView(view4, layoutParams4);
        }
        if (this.h.m != null) {
            gx gxVar = this.h.m;
            if (gxVar.a == null || (gxVar.b == null && gxVar.c == null)) {
                z = false;
            }
            if (z) {
                this.g = new hp(context);
                this.g.setOnClickListener(this);
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(0, 0);
                layoutParams5.addRule(5, this.d.getId());
                layoutParams5.addRule(8, this.d.getId());
                View view5 = this.g;
                if (view5 != null) {
                    addView(view5, layoutParams5);
                }
            }
        }
        this.f.setImageBitmap(p2.c.b);
        if (this.g != null && p2.m != null && p2.m.a != null) {
            this.g.setImageBitmap(p2.m.a.b);
        }
    }

    public void safedk_hs_setLandscape_c397cea641204a4343755530124d0f1c(boolean p0) {
        Bitmap bitmap;
        Bitmap bitmap2;
        ArrayList<gu> arrayList;
        this.a = p0;
        if (p0) {
            bitmap = this.h.b.b;
            bitmap2 = this.h.f.b;
            arrayList = this.h.j;
        } else {
            bitmap = this.h.a.b;
            bitmap2 = this.h.e.b;
            arrayList = this.h.i;
        }
        ag.a(this.c, new BitmapDrawable((Resources) null, bitmap));
        ag.a(this.d, new BitmapDrawable((Resources) null, bitmap2));
        if (this.e.getChildCount() > 0) {
            this.e.removeAllViews();
        }
        Context context = getContext();
        for (gu guVar : arrayList) {
            View view = new View(context);
            view.setTag(guVar);
            view.setOnClickListener(this);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0, 51);
            FrameLayout frameLayout = this.e;
            if (view != null) {
                frameLayout.addView(view, layoutParams);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x017c  */
    protected void safedk_hs_onMeasure_1fde314ea7feca0745ff2a7250fb8910(int p0, int p1) {
        int i;
        int i2;
        Point point;
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1);
        if (this.a) {
            this.b = Math.min(size / 480.0f, size2 / 320.0f);
        } else {
            this.b = Math.min(size / 320.0f, size2 / 480.0f);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        layoutParams.width = a(this.a ? 480 : FetchService.ACTION_LOGGING);
        layoutParams.height = a(this.a ? FetchService.ACTION_LOGGING : 480);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
        layoutParams2.width = a(this.a ? 448 : IronSourceConstants.INTERSTITIAL_AD_REWARDED);
        layoutParams2.height = a(this.a ? IronSourceConstants.INTERSTITIAL_AD_REWARDED : 448);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
        layoutParams3.width = layoutParams2.width;
        layoutParams3.height = layoutParams2.height;
        for (View view : ah.a(this.e)) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) view.getLayoutParams();
            Rect rect = ((gu) view.getTag()).a;
            layoutParams4.width = a(rect.width());
            layoutParams4.height = a(rect.height());
            layoutParams4.leftMargin = a(rect.left);
            layoutParams4.topMargin = a(rect.top);
        }
        int iA = a(0);
        this.f.setPadding(iA, iA, iA, iA);
        RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.f.getLayoutParams();
        layoutParams5.width = a(30);
        layoutParams5.height = layoutParams5.width;
        layoutParams5.rightMargin = (-iA) + a(this.h.d.x);
        layoutParams5.topMargin = (-iA) + a(this.h.d.y);
        if (this.g != null) {
            int iA2 = a(this.a ? 16 : 15);
            int iA3 = a(this.a ? 15 : 16);
            this.g.setPadding(iA, iA, iA, iA);
            RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
            layoutParams6.width = a(26);
            layoutParams6.height = layoutParams6.width;
            if (this.h.m == null) {
                i = 0;
                i2 = 0;
            } else {
                if (this.a) {
                    gx gxVar = this.h.m;
                    if (gxVar.b == null) {
                        point = gxVar.c;
                    } else {
                        point = gxVar.b;
                    }
                } else {
                    gx gxVar2 = this.h.m;
                    if (gxVar2.c == null) {
                        point = gxVar2.b;
                    } else {
                        point = gxVar2.c;
                    }
                }
                if (point != null) {
                    int i3 = point.x;
                    i = point.y;
                    i2 = i3;
                } else {
                    i = 0;
                    i2 = 0;
                }
            }
            layoutParams6.leftMargin = a(i2) + iA2;
            layoutParams6.topMargin = a(i) + iA3;
        }
        super.onMeasure(p0, p1);
    }

    private int safedk_hs_a_85c4a0dd36fc779148908161ccf49dc3(int p0) {
        return (int) (p0 * this.b);
    }

    protected void safedk_hs_onLayout_779a3ea312287c6da59d8102e1222c08(boolean p0, int p1, int p2, int p3, int p4) {
        super.onLayout(p0, p1, p2, p3, p4);
    }

    public void safedk_hs_onClick_745f9c2f370bd74c7ee445f8557646f5(View p0) {
        if (p0 == this.f) {
            this.i.a();
            return;
        }
        if (p0 != null && p0 == this.g) {
            hp hpVar = this.g;
            hpVar.a = !hpVar.a;
            hpVar.a();
            hpVar.invalidate();
            this.i.b();
            return;
        }
        if (p0.getTag() instanceof gu) {
            this.i.a((gu) p0.getTag());
        }
    }
}
