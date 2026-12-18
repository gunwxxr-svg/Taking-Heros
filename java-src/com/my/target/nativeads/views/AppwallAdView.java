package com.my.target.nativeads.views;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.my.target.cm;
import com.my.target.nativeads.NativeAppwallAd;
import com.my.target.nativeads.banners.NativeAppwallBanner;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AppwallAdView extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener, AbsListView.OnScrollListener, AdapterView.OnItemClickListener {
    private static final int BACKGROUND_COLOR = -1118482;

    @Nullable
    private AppwallAdViewListener appwallAdViewListener;

    @NonNull
    private final ListView listView;

    @NonNull
    private final cm uiUtils;

    @NonNull
    private final HashMap<NativeAppwallBanner, Boolean> viewMap;

    /* JADX INFO: loaded from: classes3.dex */
    public interface AppwallAdViewListener {
        void onBannerClick(@NonNull NativeAppwallBanner nativeAppwallBanner);

        void onBannersShow(@NonNull List<NativeAppwallBanner> list);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AppwallAdView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;-><init>(Landroid/content/Context;)V");
    }

    private void countVisibleBanners() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->countVisibleBanners()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->countVisibleBanners()V");
            safedk_AppwallAdView_countVisibleBanners_0e66927ec39631623383cc239b7d1ffb();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->countVisibleBanners()V");
        }
    }

    private void initLayout() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->initLayout()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->initLayout()V");
            safedk_AppwallAdView_initLayout_2ff3a13f706fa3e238f9d683c9b91446();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->initLayout()V");
        }
    }

    public void notifyDataSetChanged() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->notifyDataSetChanged()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->notifyDataSetChanged()V");
            safedk_AppwallAdView_notifyDataSetChanged_81008fe58059d99f9c5751fe73c79ab5();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->notifyDataSetChanged()V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->onAttachedToWindow()V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onAttachedToWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->onAttachedToWindow()V");
        safedk_AppwallAdView_onAttachedToWindow_2e685555e2e49c3b6ec010bb6eac7801();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->onAttachedToWindow()V");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->onGlobalLayout()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->onGlobalLayout()V");
            safedk_AppwallAdView_onGlobalLayout_564fb379ddd886ad3dc6efd858da8595();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->onGlobalLayout()V");
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int position, long j) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            safedk_AppwallAdView_onItemClick_3b78a0d15c5b72cd9da4d5488a28268e(adapterView, view, position, j);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->onScroll(Landroid/widget/AbsListView;III)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->onScroll(Landroid/widget/AbsListView;III)V");
            safedk_AppwallAdView_onScroll_87fe1dc7b52413d95cc9cd3dba573889(absListView, i, i2, i3);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->onScroll(Landroid/widget/AbsListView;III)V");
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->onScrollStateChanged(Landroid/widget/AbsListView;I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->onScrollStateChanged(Landroid/widget/AbsListView;I)V");
            safedk_AppwallAdView_onScrollStateChanged_87a10fba29188f6f898bc6871bdf1d92(absListView, i);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->onScrollStateChanged(Landroid/widget/AbsListView;I)V");
        }
    }

    public void setAppwallAdViewListener(@Nullable AppwallAdViewListener listener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->setAppwallAdViewListener(Lcom/my/target/nativeads/views/AppwallAdView$AppwallAdViewListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->setAppwallAdViewListener(Lcom/my/target/nativeads/views/AppwallAdView$AppwallAdViewListener;)V");
            safedk_AppwallAdView_setAppwallAdViewListener_168ab44fd6f475f3f0b7648492afd794(listener);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->setAppwallAdViewListener(Lcom/my/target/nativeads/views/AppwallAdView$AppwallAdViewListener;)V");
        }
    }

    public void setupView(@NonNull NativeAppwallAd appwalAd) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;->setupView(Lcom/my/target/nativeads/NativeAppwallAd;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView;->setupView(Lcom/my/target/nativeads/NativeAppwallAd;)V");
            safedk_AppwallAdView_setupView_9fbaf09607ace215dff61d509c7c34ed(appwalAd);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView;->setupView(Lcom/my/target/nativeads/NativeAppwallAd;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AppwallAdView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/AppwallAdView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.viewMap = new HashMap<>();
        setVerticalFadingEdgeEnabled(false);
        setBackgroundColor(-1);
        this.uiUtils = cm.x(p1);
        this.listView = new ListView(p1);
        initLayout();
    }

    public void safedk_AppwallAdView_setAppwallAdViewListener_168ab44fd6f475f3f0b7648492afd794(AppwallAdViewListener p0) {
        this.appwallAdViewListener = p0;
    }

    public void safedk_AppwallAdView_onScrollStateChanged_87a10fba29188f6f898bc6871bdf1d92(AbsListView p0, int p1) {
    }

    public void safedk_AppwallAdView_onScroll_87fe1dc7b52413d95cc9cd3dba573889(AbsListView p0, int p1, int p2, int p3) {
        countVisibleBanners();
    }

    public void safedk_AppwallAdView_setupView_9fbaf09607ace215dff61d509c7c34ed(NativeAppwallAd p0) {
        this.listView.setAdapter((ListAdapter) new AppwallAdapter(getContext(), p0.getBanners()));
    }

    public void safedk_AppwallAdView_notifyDataSetChanged_81008fe58059d99f9c5751fe73c79ab5() {
        ((AppwallAdapter) this.listView.getAdapter()).notifyDataSetChanged();
    }

    public void safedk_AppwallAdView_onItemClick_3b78a0d15c5b72cd9da4d5488a28268e(AdapterView<?> adapterView, View p1, int p2, long p3) {
        NativeAppwallBanner nativeAppwallBanner = (NativeAppwallBanner) this.listView.getAdapter().getItem(p2);
        if (this.appwallAdViewListener != null) {
            this.appwallAdViewListener.onBannerClick(nativeAppwallBanner);
        }
    }

    public void safedk_AppwallAdView_onGlobalLayout_564fb379ddd886ad3dc6efd858da8595() {
        countVisibleBanners();
    }

    protected void safedk_AppwallAdView_onAttachedToWindow_2e685555e2e49c3b6ec010bb6eac7801() {
        super.onAttachedToWindow();
        countVisibleBanners();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(this);
        }
    }

    private void safedk_AppwallAdView_initLayout_2ff3a13f706fa3e238f9d683c9b91446() {
        int iN = this.uiUtils.n(4);
        int iN2 = this.uiUtils.n(4);
        this.listView.setDividerHeight(0);
        this.listView.setVerticalFadingEdgeEnabled(false);
        this.listView.setOnItemClickListener(this);
        this.listView.setOnScrollListener(this);
        this.listView.setPadding(0, iN, 0, iN2);
        this.listView.setClipToPadding(false);
        ListView listView = this.listView;
        if (listView != null) {
            addView(listView, -1, -1);
        }
        this.listView.setBackgroundColor(-1118482);
    }

    private void safedk_AppwallAdView_countVisibleBanners_0e66927ec39631623383cc239b7d1ffb() {
        if (this.listView.getAdapter() != null) {
            int firstVisiblePosition = this.listView.getFirstVisiblePosition();
            int lastVisiblePosition = this.listView.getLastVisiblePosition();
            ArrayList arrayList = new ArrayList();
            for (int i = firstVisiblePosition; i <= lastVisiblePosition; i++) {
                NativeAppwallBanner nativeAppwallBanner = (NativeAppwallBanner) this.listView.getAdapter().getItem(i);
                if (this.viewMap.get(nativeAppwallBanner) == null) {
                    arrayList.add(nativeAppwallBanner);
                    this.viewMap.put(nativeAppwallBanner, Boolean.TRUE);
                }
            }
            if (arrayList.size() > 0 && this.appwallAdViewListener != null) {
                this.appwallAdViewListener.onBannersShow(arrayList);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class AppwallAdapter extends ArrayAdapter<NativeAppwallBanner> {
        AppwallAdapter(@NonNull Context context, @NonNull List<NativeAppwallBanner> banners) {
            super(context, 0, banners);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NonNull
        public View getView(int position, View convertView, @NonNull ViewGroup viewGroup) {
            NativeAppwallBanner item = getItem(position);
            View appwallCardPlaceholder = convertView == null ? new AppwallCardPlaceholder(new AppwallAdTeaserView(getContext()), getContext()) : convertView;
            if (item != null) {
                ((AppwallCardPlaceholder) appwallCardPlaceholder).getView().setNativeAppwallBanner(item);
            }
            return appwallCardPlaceholder;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @SuppressLint({"ViewConstructor"})
    public static class AppwallCardPlaceholder extends FrameLayout {

        @NonNull
        private final LinearLayout rootLayout;

        @NonNull
        private final AppwallAdTeaserView view;

        /* JADX WARN: Illegal instructions before constructor call */
        public AppwallCardPlaceholder(@NonNull AppwallAdTeaserView view, Context context) {
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView$AppwallCardPlaceholder;-><init>(Lcom/my/target/nativeads/views/AppwallAdTeaserView;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(view, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView$AppwallCardPlaceholder;-><init>(Lcom/my/target/nativeads/views/AppwallAdTeaserView;Landroid/content/Context;)V");
        }

        @NonNull
        public AppwallAdTeaserView getView() {
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView$AppwallCardPlaceholder;->getView()Lcom/my/target/nativeads/views/AppwallAdTeaserView;");
            if (!DexBridge.isSDKEnabled("com.my.target")) {
                return (AppwallAdTeaserView) DexBridge.generateEmptyObject("Lcom/my/target/nativeads/views/AppwallAdTeaserView;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/AppwallAdView$AppwallCardPlaceholder;->getView()Lcom/my/target/nativeads/views/AppwallAdTeaserView;");
            AppwallAdTeaserView appwallAdTeaserViewSafedk_AppwallAdView$AppwallCardPlaceholder_getView_e4c978f48edcc085796b21bb0bdaf80f = safedk_AppwallAdView$AppwallCardPlaceholder_getView_e4c978f48edcc085796b21bb0bdaf80f();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/AppwallAdView$AppwallCardPlaceholder;->getView()Lcom/my/target/nativeads/views/AppwallAdTeaserView;");
            return appwallAdTeaserViewSafedk_AppwallAdView$AppwallCardPlaceholder_getView_e4c978f48edcc085796b21bb0bdaf80f;
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.my.target")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private AppwallCardPlaceholder(AppwallAdTeaserView p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/AppwallAdView$AppwallCardPlaceholder;-><init>(Lcom/my/target/nativeads/views/AppwallAdTeaserView;Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/AppwallAdView$AppwallCardPlaceholder;-><init>(Lcom/my/target/nativeads/views/AppwallAdTeaserView;Landroid/content/Context;)V")) {
                return;
            }
            super(p2);
            cm cmVarX = cm.x(p2);
            this.view = p1;
            int iN = cmVarX.n(9);
            int iN2 = cmVarX.n(4);
            int iN3 = cmVarX.n(2);
            this.rootLayout = new LinearLayout(p2);
            this.rootLayout.setOrientation(1);
            this.rootLayout.setBackgroundColor(-1118482);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins(iN, iN2, iN, iN2);
            p1.setLayoutParams(layoutParams);
            LinearLayout linearLayout = this.rootLayout;
            if (p1 != null) {
                linearLayout.addView(p1);
            }
            if (Build.VERSION.SDK_INT >= 21) {
                p1.setElevation(iN3);
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1, -1});
                GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1118482, -1118482});
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
                stateListDrawable.addState(StateSet.WILD_CARD, gradientDrawable);
                p1.setBackground(stateListDrawable);
            } else {
                View view = new View(p2);
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, iN2);
                view.setBackgroundDrawable(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-3355444, -1118482}));
                view.setLayoutParams(layoutParams2);
                LinearLayout linearLayout2 = this.rootLayout;
                if (view != null) {
                    linearLayout2.addView(view);
                }
                GradientDrawable gradientDrawable3 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1, -1});
                gradientDrawable3.setStroke(1, -3355444);
                GradientDrawable gradientDrawable4 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1118482, -1118482});
                gradientDrawable4.setStroke(1, -3355444);
                StateListDrawable stateListDrawable2 = new StateListDrawable();
                stateListDrawable2.addState(new int[]{R.attr.state_pressed}, gradientDrawable4);
                stateListDrawable2.addState(StateSet.WILD_CARD, gradientDrawable3);
                p1.setBackgroundDrawable(stateListDrawable2);
                layoutParams.setMargins(0, iN2, 0, 0);
                this.rootLayout.setPadding(iN, 0, iN, 0);
            }
            LinearLayout linearLayout3 = this.rootLayout;
            if (linearLayout3 != null) {
                addView(linearLayout3, -2, -2);
            }
        }

        @NonNull
        public AppwallAdTeaserView safedk_AppwallAdView$AppwallCardPlaceholder_getView_e4c978f48edcc085796b21bb0bdaf80f() {
            return this.view;
        }
    }
}
