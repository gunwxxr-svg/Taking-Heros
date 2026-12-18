package com.facebook.ads;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class NativeAdScrollView extends LinearLayout {
    public static final int DEFAULT_INSET = 20;
    public static final int DEFAULT_MAX_ADS = 10;
    private final Context a;
    private final NativeAdsManager b;
    private final AdViewProvider c;
    private final NativeAdView.Type d;
    private final int e;
    private final b f;
    private final NativeAdViewAttributes g;

    /* JADX INFO: loaded from: classes3.dex */
    public interface AdViewProvider {
        View createView(NativeAd nativeAd, int i);

        void destroyView(NativeAd nativeAd, View view);
    }

    /* JADX INFO: loaded from: classes.dex */
    private class a extends PagerAdapter {
        private List<NativeAd> b = new ArrayList();

        public a() {
        }

        public void a() {
            this.b.clear();
            int iMin = Math.min(NativeAdScrollView.a(NativeAdScrollView.this), NativeAdScrollView.b(NativeAdScrollView.this).getUniqueNativeAdCount());
            for (int i = 0; i < iMin; i++) {
                NativeAd nativeAdNextNativeAd = NativeAdScrollView.b(NativeAdScrollView.this).nextNativeAd();
                nativeAdNextNativeAd.a(true);
                this.b.add(nativeAdNextNativeAd);
            }
            notifyDataSetChanged();
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            if (i < this.b.size()) {
                if (NativeAdScrollView.c(NativeAdScrollView.this) != null) {
                    this.b.get(i).unregisterView();
                } else {
                    NativeAdScrollView.f(NativeAdScrollView.this).destroyView(this.b.get(i), (View) obj);
                }
            }
            viewGroup.removeView((View) obj);
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            return this.b.size();
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getItemPosition(Object obj) {
            int iIndexOf = this.b.indexOf(obj);
            if (iIndexOf >= 0) {
                return iIndexOf;
            }
            return -2;
        }

        @Override // android.support.v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View viewCreateView;
            if (NativeAdScrollView.c(NativeAdScrollView.this) != null) {
                viewCreateView = NativeAdView.render(NativeAdScrollView.d(NativeAdScrollView.this), this.b.get(i), NativeAdScrollView.c(NativeAdScrollView.this), NativeAdScrollView.e(NativeAdScrollView.this));
                if (viewCreateView != null) {
                }
                return viewCreateView;
            }
            viewCreateView = NativeAdScrollView.f(NativeAdScrollView.this).createView(this.b.get(i), i);
            viewGroup.addView(viewCreateView);
            return viewCreateView;
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private class b extends ViewPager {
        final /* synthetic */ NativeAdScrollView a;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(NativeAdScrollView nativeAdScrollView, Context context) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView$b;-><init>(Lcom/facebook/ads/NativeAdScrollView;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(nativeAdScrollView, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView$b;-><init>(Lcom/facebook/ads/NativeAdScrollView;Landroid/content/Context;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private b(NativeAdScrollView p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView$b;-><init>(Lcom/facebook/ads/NativeAdScrollView;Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdScrollView$b;-><init>(Lcom/facebook/ads/NativeAdScrollView;Landroid/content/Context;)V")) {
                this.a = p1;
                super(p2);
            } else {
                this.a = p1;
            }
        }

        @Override // android.support.v4.view.ViewPager, android.view.View
        protected void onMeasure(int i, int i2) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView$b;->onMeasure(II)V");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                super.onMeasure(i, i2);
                setMeasuredDimension(0, 0);
            } else {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView$b;->onMeasure(II)V");
                safedk_NativeAdScrollView$b_onMeasure_3852bbb724a1d0dd3b3270c2226d47fd(i, i2);
                startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView$b;->onMeasure(II)V");
            }
        }

        protected void safedk_NativeAdScrollView$b_onMeasure_3852bbb724a1d0dd3b3270c2226d47fd(int p0, int p1) {
            int i = 0;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                childAt.measure(p0, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i) {
                    i = measuredHeight;
                }
            }
            super.onMeasure(p0, View.MeasureSpec.makeMeasureSpec(i, 1073741824));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdScrollView(Context context, NativeAdsManager nativeAdsManager, AdViewProvider adViewProvider) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdsManager, adViewProvider, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdScrollView(Context context, NativeAdsManager nativeAdsManager, AdViewProvider adViewProvider, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdsManager, adViewProvider, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;I)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeAdScrollView(Context p1, NativeAdsManager p2, AdViewProvider p3, int p4, StartTimeStats p5) {
        this(p1, p2, p3, (NativeAdView.Type) null, (NativeAdViewAttributes) null, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;I)V")) {
            this(p1, p2, p3, (NativeAdView.Type) null, (NativeAdViewAttributes) null, p4);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private NativeAdScrollView(Context context, NativeAdsManager nativeAdsManager, AdViewProvider adViewProvider, NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdsManager, adViewProvider, type, nativeAdViewAttributes, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private NativeAdScrollView(Context p1, NativeAdsManager p2, AdViewProvider p3, NativeAdView.Type p4, NativeAdViewAttributes p5, int p6, StartTimeStats p7) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V")) {
            return;
        }
        super(p1);
        if (!p2.isLoaded()) {
            throw new IllegalStateException("NativeAdsManager not loaded");
        }
        if (p4 == null && p3 == null) {
            throw new IllegalArgumentException("Must provide a NativeAdView.Type or AdViewProvider");
        }
        this.a = p1;
        this.b = p2;
        this.g = p5;
        this.c = p3;
        this.d = p4;
        this.e = p6;
        a aVar = new a();
        this.f = new b(this, p1);
        this.f.setAdapter(aVar);
        setInset(20);
        aVar.a();
        b bVar = this.f;
        if (bVar != null) {
            addView(bVar);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeAdScrollView(Context p1, NativeAdsManager p2, AdViewProvider p3, StartTimeStats p4) {
        this(p1, p2, p3, (NativeAdView.Type) null, (NativeAdViewAttributes) null, 10);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;)V")) {
            this(p1, p2, p3, (NativeAdView.Type) null, (NativeAdViewAttributes) null, 10);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdScrollView(Context context, NativeAdsManager nativeAdsManager, NativeAdView.Type type) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdsManager, type, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdScrollView(Context context, NativeAdsManager nativeAdsManager, NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdsManager, type, nativeAdViewAttributes, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public NativeAdScrollView(Context context, NativeAdsManager nativeAdsManager, NativeAdView.Type type, NativeAdViewAttributes nativeAdViewAttributes, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, nativeAdsManager, type, nativeAdViewAttributes, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeAdScrollView(Context p1, NativeAdsManager p2, NativeAdView.Type p3, NativeAdViewAttributes p4, int p5, StartTimeStats p6) {
        this(p1, p2, (AdViewProvider) null, p3, p4, p5);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;I)V")) {
            this(p1, p2, (AdViewProvider) null, p3, p4, p5);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeAdScrollView(Context p1, NativeAdsManager p2, NativeAdView.Type p3, NativeAdViewAttributes p4, StartTimeStats p5) {
        this(p1, p2, (AdViewProvider) null, p3, p4, 10);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;Lcom/facebook/ads/NativeAdViewAttributes;)V")) {
            this(p1, p2, (AdViewProvider) null, p3, p4, 10);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private NativeAdScrollView(Context p1, NativeAdsManager p2, NativeAdView.Type p3, StartTimeStats p4) {
        this(p1, p2, (AdViewProvider) null, p3, new NativeAdViewAttributes(), 10);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/NativeAdScrollView;-><init>(Landroid/content/Context;Lcom/facebook/ads/NativeAdsManager;Lcom/facebook/ads/NativeAdView$Type;)V")) {
            this(p1, p2, (AdViewProvider) null, p3, new NativeAdViewAttributes(), 10);
        }
    }

    static /* synthetic */ int a(NativeAdScrollView nativeAdScrollView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;->a(Lcom/facebook/ads/NativeAdScrollView;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView;->a(Lcom/facebook/ads/NativeAdScrollView;)I");
        int iSafedk_NativeAdScrollView_a_8e2f251295b1d43f07a749507e9ce8f5 = safedk_NativeAdScrollView_a_8e2f251295b1d43f07a749507e9ce8f5(nativeAdScrollView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;->a(Lcom/facebook/ads/NativeAdScrollView;)I");
        return iSafedk_NativeAdScrollView_a_8e2f251295b1d43f07a749507e9ce8f5;
    }

    static /* synthetic */ NativeAdsManager b(NativeAdScrollView nativeAdScrollView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;->b(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdsManager;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView;->b(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdsManager;");
        NativeAdsManager nativeAdsManagerSafedk_NativeAdScrollView_b_dbd367007b0f9802a771d83032663b3b = safedk_NativeAdScrollView_b_dbd367007b0f9802a771d83032663b3b(nativeAdScrollView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;->b(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdsManager;");
        return nativeAdsManagerSafedk_NativeAdScrollView_b_dbd367007b0f9802a771d83032663b3b;
    }

    static /* synthetic */ NativeAdView.Type c(NativeAdScrollView nativeAdScrollView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;->c(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdView$Type;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (NativeAdView.Type) DexBridge.generateEmptyObject("Lcom/facebook/ads/NativeAdView$Type;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView;->c(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdView$Type;");
        NativeAdView.Type typeSafedk_NativeAdScrollView_c_e245d30cab907ca63f4f48ebcd0930c9 = safedk_NativeAdScrollView_c_e245d30cab907ca63f4f48ebcd0930c9(nativeAdScrollView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;->c(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdView$Type;");
        return typeSafedk_NativeAdScrollView_c_e245d30cab907ca63f4f48ebcd0930c9;
    }

    static /* synthetic */ Context d(NativeAdScrollView nativeAdScrollView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;->d(Lcom/facebook/ads/NativeAdScrollView;)Landroid/content/Context;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView;->d(Lcom/facebook/ads/NativeAdScrollView;)Landroid/content/Context;");
        Context contextSafedk_NativeAdScrollView_d_7586552b1ed4f958c154aa5241ee5373 = safedk_NativeAdScrollView_d_7586552b1ed4f958c154aa5241ee5373(nativeAdScrollView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;->d(Lcom/facebook/ads/NativeAdScrollView;)Landroid/content/Context;");
        return contextSafedk_NativeAdScrollView_d_7586552b1ed4f958c154aa5241ee5373;
    }

    static /* synthetic */ NativeAdViewAttributes e(NativeAdScrollView nativeAdScrollView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;->e(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdViewAttributes;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView;->e(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdViewAttributes;");
        NativeAdViewAttributes nativeAdViewAttributesSafedk_NativeAdScrollView_e_39437079693e861dec6277e77bbe6977 = safedk_NativeAdScrollView_e_39437079693e861dec6277e77bbe6977(nativeAdScrollView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;->e(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdViewAttributes;");
        return nativeAdViewAttributesSafedk_NativeAdScrollView_e_39437079693e861dec6277e77bbe6977;
    }

    static /* synthetic */ AdViewProvider f(NativeAdScrollView nativeAdScrollView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;->f(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView;->f(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;");
        AdViewProvider adViewProviderSafedk_NativeAdScrollView_f_b78cde337791eefdfe08206bcbe77f81 = safedk_NativeAdScrollView_f_b78cde337791eefdfe08206bcbe77f81(nativeAdScrollView);
        startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;->f(Lcom/facebook/ads/NativeAdScrollView;)Lcom/facebook/ads/NativeAdScrollView$AdViewProvider;");
        return adViewProviderSafedk_NativeAdScrollView_f_b78cde337791eefdfe08206bcbe77f81;
    }

    static int safedk_NativeAdScrollView_a_8e2f251295b1d43f07a749507e9ce8f5(NativeAdScrollView p0) {
        return p0.e;
    }

    static NativeAdsManager safedk_NativeAdScrollView_b_dbd367007b0f9802a771d83032663b3b(NativeAdScrollView p0) {
        return p0.b;
    }

    static NativeAdView.Type safedk_NativeAdScrollView_c_e245d30cab907ca63f4f48ebcd0930c9(NativeAdScrollView p0) {
        return p0.d;
    }

    static Context safedk_NativeAdScrollView_d_7586552b1ed4f958c154aa5241ee5373(NativeAdScrollView p0) {
        return p0.a;
    }

    static NativeAdViewAttributes safedk_NativeAdScrollView_e_39437079693e861dec6277e77bbe6977(NativeAdScrollView p0) {
        return p0.g;
    }

    static AdViewProvider safedk_NativeAdScrollView_f_b78cde337791eefdfe08206bcbe77f81(NativeAdScrollView p0) {
        return p0.c;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_NativeAdScrollView_setInset_0744ba8341bdfe59743a7f94dab211d5(int p0) {
        if (p0 > 0) {
            float f = x.b;
            int iRound = Math.round(p0 * f);
            this.f.setPadding(iRound, 0, iRound, 0);
            this.f.setPageMargin(Math.round(f * (p0 / 2)));
            this.f.setClipToPadding(false);
        }
    }

    public void setInset(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/NativeAdScrollView;->setInset(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/NativeAdScrollView;->setInset(I)V");
            safedk_NativeAdScrollView_setInset_0744ba8341bdfe59743a7f94dab211d5(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/NativeAdScrollView;->setInset(I)V");
        }
    }
}
