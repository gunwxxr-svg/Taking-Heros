package com.facebook.ads.internal.t;

import android.content.Context;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class a extends FrameLayout implements com.facebook.ads.internal.view.h.c {
    private static final int a = 0;
    private final j b;
    private final e c;
    private final AdOptionsView d;
    private ArrayList<View> e;

    /* JADX INFO: renamed from: com.facebook.ads.internal.t.a$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/a$1;-><clinit>()V");
                safedk_a$1_clinit_b8172c1f8be5c3918f6accab899f153a();
                startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/a$1;-><clinit>()V");
            }
        }

        static void safedk_a$1_clinit_b8172c1f8be5c3918f6accab899f153a() {
            a = new int[k.values().length];
            try {
                a[k.d.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[k.c.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[k.e.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[k.a.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[k.b.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/a;-><clinit>()V");
            safedk_a_clinit_891356c6ba9a8e49f01a4b167f5167e6();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, e eVar, AdOptionsView adOptionsView, @Nullable MediaView mediaView, MediaView mediaView2, k kVar, j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/AdOptionsView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/internal/t/j;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, eVar, adOptionsView, mediaView, mediaView2, kVar, jVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/AdOptionsView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/internal/t/j;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, e p2, AdOptionsView p3, MediaView p4, MediaView p5, k p6, j p7, StartTimeStats p8) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/AdOptionsView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/internal/t/j;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/t/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/AdOptionsView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/internal/t/j;)V")) {
            return;
        }
        super(p1);
        this.b = p7;
        this.c = p2;
        this.d = p3;
        this.e = new ArrayList<>();
        LinearLayout linearLayout = new LinearLayout(p1);
        linearLayout.setOrientation(1);
        switch (AnonymousClass1.a[p6.ordinal()]) {
            case 1:
                com.facebook.ads.internal.view.component.h hVar = new com.facebook.ads.internal.view.component.h(getContext(), this.c, this.b);
                hVar.setLayoutParams(new LinearLayout.LayoutParams(-1, a));
                if (hVar != null) {
                    linearLayout.addView(hVar);
                    break;
                }
            case 2:
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (180.0f * x.b)));
                x.a((View) relativeLayout, this.b.b());
                if (p4 != null) {
                    relativeLayout.addView(p4);
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, (int) (180.0f * x.b));
                layoutParams.addRule(13, -1);
                p4.setLayoutParams(layoutParams);
                if (relativeLayout != null) {
                    linearLayout.addView(relativeLayout);
                }
                this.e.add(p4);
                break;
        }
        com.facebook.ads.internal.view.component.d dVar = new com.facebook.ads.internal.view.component.d(getContext(), this.c, this.b, p5, this.d, p6 == k.c || p6 == k.b, a(p6));
        dVar.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) (a(p6) * x.b)));
        if (dVar != null) {
            linearLayout.addView(dVar);
        }
        this.e.add(dVar.getIconView());
        this.e.add(dVar.getCallToActionView());
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        if (linearLayout != null) {
            addView(linearLayout, layoutParams2);
        }
    }

    private static int a(k kVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a;->a(Lcom/facebook/ads/internal/t/k;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/a;->a(Lcom/facebook/ads/internal/t/k;)I");
        int iSafedk_a_a_8750683c28e028f11835a9c126490a51 = safedk_a_a_8750683c28e028f11835a9c126490a51(kVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/a;->a(Lcom/facebook/ads/internal/t/k;)I");
        return iSafedk_a_a_8750683c28e028f11835a9c126490a51;
    }

    private static int safedk_a_a_8750683c28e028f11835a9c126490a51(k p0) {
        switch (AnonymousClass1.a[p0.ordinal()]) {
            case 1:
                return (p0.b() - 180) / 2;
            case 2:
                return p0.b() - 180;
            case 3:
            case 4:
            case 5:
                return p0.b();
            default:
                return 0;
        }
    }

    static void safedk_a_clinit_891356c6ba9a8e49f01a4b167f5167e6() {
        a = (int) (x.b * 110.0f);
    }

    @Override // com.facebook.ads.internal.view.h.c
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/a;->a()V");
            safedk_a_a_5ad65e0183066060be00ec369e429537();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/a;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.h.c
    public View getView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a;->getView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/a;->getView()Landroid/view/View;");
        View viewSafedk_a_getView_77ddcda4a833c08b0acd99be8d4509ca = safedk_a_getView_77ddcda4a833c08b0acd99be8d4509ca();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/a;->getView()Landroid/view/View;");
        return viewSafedk_a_getView_77ddcda4a833c08b0acd99be8d4509ca;
    }

    @Override // com.facebook.ads.internal.view.h.c
    public ArrayList<View> getViewsForInteraction() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/t/a;->getViewsForInteraction()Ljava/util/ArrayList;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (ArrayList) DexBridge.generateEmptyObject("Ljava/util/ArrayList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/t/a;->getViewsForInteraction()Ljava/util/ArrayList;");
        ArrayList<View> arrayListSafedk_a_getViewsForInteraction_d300c33546643cb967471491de761eb7 = safedk_a_getViewsForInteraction_d300c33546643cb967471491de761eb7();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/t/a;->getViewsForInteraction()Ljava/util/ArrayList;");
        return arrayListSafedk_a_getViewsForInteraction_d300c33546643cb967471491de761eb7;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_a_a_5ad65e0183066060be00ec369e429537() {
        this.c.z();
    }

    public View safedk_a_getView_77ddcda4a833c08b0acd99be8d4509ca() {
        return this;
    }

    public ArrayList<View> safedk_a_getViewsForInteraction_d300c33546643cb967471491de761eb7() {
        return this.e;
    }
}
