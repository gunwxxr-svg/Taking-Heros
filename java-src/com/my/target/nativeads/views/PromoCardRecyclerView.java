package com.my.target.nativeads.views;

import android.content.Context;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.PagerSnapHelper;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.my.target.bv;
import com.my.target.ch;
import com.my.target.common.models.ImageData;
import com.my.target.ct;
import com.my.target.da;
import com.my.target.g;
import com.my.target.nativeads.banners.NativePromoCard;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class PromoCardRecyclerView extends RecyclerView implements da {

    @NonNull
    private final View.OnClickListener cardClickListener;

    @Nullable
    private List<NativePromoCard> cards;
    private int displayedCardNum;

    @NonNull
    private final ct layoutManager;
    private boolean moving;

    @Nullable
    private da.a onPromoCardSliderListener;

    @Nullable
    private PromoCardAdapter promoCardAdapter;

    @NonNull
    private final PagerSnapHelper snapHelper;

    /* JADX WARN: Illegal instructions before constructor call */
    public PromoCardRecyclerView(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PromoCardRecyclerView(Context context, @Nullable AttributeSet attrs) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PromoCardRecyclerView(Context context, @Nullable AttributeSet attrs, int defStyle) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ boolean access$000(PromoCardRecyclerView x0) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$000(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$000(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Z");
        boolean z = x0.moving;
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$000(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Z");
        return z;
    }

    static /* synthetic */ ct access$100(PromoCardRecyclerView x0) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$100(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Lcom/my/target/ct;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (ct) DexBridge.generateEmptyObject("Lcom/my/target/ct;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$100(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Lcom/my/target/ct;");
        ct ctVar = x0.layoutManager;
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$100(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Lcom/my/target/ct;");
        return ctVar;
    }

    static /* synthetic */ da.a access$200(PromoCardRecyclerView x0) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$200(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Lcom/my/target/da$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$200(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Lcom/my/target/da$a;");
        da.a aVar = x0.onPromoCardSliderListener;
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$200(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Lcom/my/target/da$a;");
        return aVar;
    }

    static /* synthetic */ List access$300(PromoCardRecyclerView x0) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$300(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$300(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Ljava/util/List;");
        List list = x0.cards;
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$300(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Ljava/util/List;");
        return list;
    }

    static /* synthetic */ PagerSnapHelper access$400(PromoCardRecyclerView x0) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$400(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Landroid/support/v7/widget/PagerSnapHelper;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (PagerSnapHelper) DexBridge.generateEmptyObject("Landroid/support/v7/widget/PagerSnapHelper;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$400(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Landroid/support/v7/widget/PagerSnapHelper;");
        PagerSnapHelper pagerSnapHelper = x0.snapHelper;
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->access$400(Lcom/my/target/nativeads/views/PromoCardRecyclerView;)Landroid/support/v7/widget/PagerSnapHelper;");
        return pagerSnapHelper;
    }

    private void checkCardChanged() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->checkCardChanged()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->checkCardChanged()V");
            safedk_PromoCardRecyclerView_checkCardChanged_e103952398e5e02733610b760efe8577();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->checkCardChanged()V");
        }
    }

    @Override // com.my.target.da
    public void dispose() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->dispose()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->dispose()V");
            safedk_PromoCardRecyclerView_dispose_d2d9798ce41ff9a2738c8413bc967666();
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->dispose()V");
        }
    }

    @Override // com.my.target.da
    @Nullable
    public Parcelable getState() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->getState()Landroid/os/Parcelable;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->getState()Landroid/os/Parcelable;");
        Parcelable parcelableSafedk_PromoCardRecyclerView_getState_44849326b44f09c05e8c232ffa3b4f21 = safedk_PromoCardRecyclerView_getState_44849326b44f09c05e8c232ffa3b4f21();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->getState()Landroid/os/Parcelable;");
        return parcelableSafedk_PromoCardRecyclerView_getState_44849326b44f09c05e8c232ffa3b4f21;
    }

    @Override // com.my.target.da
    @NonNull
    public int[] getVisibleCardNumbers() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->getVisibleCardNumbers()[I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->getVisibleCardNumbers()[I");
        int[] iArrSafedk_PromoCardRecyclerView_getVisibleCardNumbers_3f9f548c7d86b396dbf5c940a8e2d6ed = safedk_PromoCardRecyclerView_getVisibleCardNumbers_3f9f548c7d86b396dbf5c940a8e2d6ed();
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->getVisibleCardNumbers()[I");
        return iArrSafedk_PromoCardRecyclerView_getVisibleCardNumbers_3f9f548c7d86b396dbf5c940a8e2d6ed;
    }

    @Override // android.support.v7.widget.RecyclerView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public void onScrollStateChanged(int state) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->onScrollStateChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onScrollStateChanged(state);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->onScrollStateChanged(I)V");
        safedk_PromoCardRecyclerView_onScrollStateChanged_0fc1e1da7f032049b6a8d7b47d5b7a40(state);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->onScrollStateChanged(I)V");
    }

    @Override // com.my.target.da
    public void restoreState(@NonNull Parcelable position) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->restoreState(Landroid/os/Parcelable;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->restoreState(Landroid/os/Parcelable;)V");
            safedk_PromoCardRecyclerView_restoreState_e9c99bf7407f2b678b12982d62e5e8a4(position);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->restoreState(Landroid/os/Parcelable;)V");
        }
    }

    @Override // android.support.v7.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setAdapter(Landroid/support/v7/widget/RecyclerView$Adapter;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setAdapter(adapter);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setAdapter(Landroid/support/v7/widget/RecyclerView$Adapter;)V");
        safedk_PromoCardRecyclerView_setAdapter_5783dacf4885ce94b20e7532c0792cda(adapter);
        startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setAdapter(Landroid/support/v7/widget/RecyclerView$Adapter;)V");
    }

    public void setPromoCardAdapter(@Nullable PromoCardAdapter adapter) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setPromoCardAdapter(Lcom/my/target/nativeads/views/PromoCardRecyclerView$PromoCardAdapter;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setPromoCardAdapter(Lcom/my/target/nativeads/views/PromoCardRecyclerView$PromoCardAdapter;)V");
            safedk_PromoCardRecyclerView_setPromoCardAdapter_51a78029e8c2568f5df73b42c1c5fd25(adapter);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setPromoCardAdapter(Lcom/my/target/nativeads/views/PromoCardRecyclerView$PromoCardAdapter;)V");
        }
    }

    @Override // com.my.target.da
    public void setPromoCardSliderListener(@Nullable da.a promoClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setPromoCardSliderListener(Lcom/my/target/da$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setPromoCardSliderListener(Lcom/my/target/da$a;)V");
            safedk_PromoCardRecyclerView_setPromoCardSliderListener_82762aae152e066492a2025b2b008022(promoClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/nativeads/views/PromoCardRecyclerView;->setPromoCardSliderListener(Lcom/my/target/da$a;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PromoCardRecyclerView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.cardClickListener = new View.OnClickListener() { // from class: com.my.target.nativeads.views.PromoCardRecyclerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                View v2;
                if (!PromoCardRecyclerView.access$000(PromoCardRecyclerView.this) && (v2 = PromoCardRecyclerView.access$100(PromoCardRecyclerView.this).findContainingItemView(v)) != null) {
                    ct ctVarAccess$100 = PromoCardRecyclerView.access$100(PromoCardRecyclerView.this);
                    if (ctVarAccess$100.findViewByPosition(ctVarAccess$100.findFirstCompletelyVisibleItemPosition()) == v2) {
                        if (PromoCardRecyclerView.access$200(PromoCardRecyclerView.this) != null && PromoCardRecyclerView.access$300(PromoCardRecyclerView.this) != null) {
                            PromoCardRecyclerView.access$200(PromoCardRecyclerView.this).a(v2, PromoCardRecyclerView.access$100(PromoCardRecyclerView.this).getPosition(v2));
                            return;
                        }
                        return;
                    }
                    int[] iArrCalculateDistanceToFinalSnap = PromoCardRecyclerView.access$400(PromoCardRecyclerView.this).calculateDistanceToFinalSnap(PromoCardRecyclerView.access$100(PromoCardRecyclerView.this), v2);
                    if (iArrCalculateDistanceToFinalSnap != null) {
                        PromoCardRecyclerView.this.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], 0);
                    }
                }
            }
        };
        this.displayedCardNum = -1;
        this.layoutManager = new ct(getContext());
        setHasFixedSize(true);
        this.snapHelper = new PagerSnapHelper();
        this.snapHelper.attachToRecyclerView(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PromoCardRecyclerView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.cardClickListener = new View.OnClickListener() { // from class: com.my.target.nativeads.views.PromoCardRecyclerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                View v2;
                if (!PromoCardRecyclerView.access$000(PromoCardRecyclerView.this) && (v2 = PromoCardRecyclerView.access$100(PromoCardRecyclerView.this).findContainingItemView(v)) != null) {
                    ct ctVarAccess$100 = PromoCardRecyclerView.access$100(PromoCardRecyclerView.this);
                    if (ctVarAccess$100.findViewByPosition(ctVarAccess$100.findFirstCompletelyVisibleItemPosition()) == v2) {
                        if (PromoCardRecyclerView.access$200(PromoCardRecyclerView.this) != null && PromoCardRecyclerView.access$300(PromoCardRecyclerView.this) != null) {
                            PromoCardRecyclerView.access$200(PromoCardRecyclerView.this).a(v2, PromoCardRecyclerView.access$100(PromoCardRecyclerView.this).getPosition(v2));
                            return;
                        }
                        return;
                    }
                    int[] iArrCalculateDistanceToFinalSnap = PromoCardRecyclerView.access$400(PromoCardRecyclerView.this).calculateDistanceToFinalSnap(PromoCardRecyclerView.access$100(PromoCardRecyclerView.this), v2);
                    if (iArrCalculateDistanceToFinalSnap != null) {
                        PromoCardRecyclerView.this.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], 0);
                    }
                }
            }
        };
        this.displayedCardNum = -1;
        this.layoutManager = new ct(getContext());
        setHasFixedSize(true);
        this.snapHelper = new PagerSnapHelper();
        this.snapHelper.attachToRecyclerView(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PromoCardRecyclerView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/nativeads/views/PromoCardRecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.cardClickListener = new View.OnClickListener() { // from class: com.my.target.nativeads.views.PromoCardRecyclerView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                View v2;
                if (!PromoCardRecyclerView.access$000(PromoCardRecyclerView.this) && (v2 = PromoCardRecyclerView.access$100(PromoCardRecyclerView.this).findContainingItemView(v)) != null) {
                    ct ctVarAccess$100 = PromoCardRecyclerView.access$100(PromoCardRecyclerView.this);
                    if (ctVarAccess$100.findViewByPosition(ctVarAccess$100.findFirstCompletelyVisibleItemPosition()) == v2) {
                        if (PromoCardRecyclerView.access$200(PromoCardRecyclerView.this) != null && PromoCardRecyclerView.access$300(PromoCardRecyclerView.this) != null) {
                            PromoCardRecyclerView.access$200(PromoCardRecyclerView.this).a(v2, PromoCardRecyclerView.access$100(PromoCardRecyclerView.this).getPosition(v2));
                            return;
                        }
                        return;
                    }
                    int[] iArrCalculateDistanceToFinalSnap = PromoCardRecyclerView.access$400(PromoCardRecyclerView.this).calculateDistanceToFinalSnap(PromoCardRecyclerView.access$100(PromoCardRecyclerView.this), v2);
                    if (iArrCalculateDistanceToFinalSnap != null) {
                        PromoCardRecyclerView.this.smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], 0);
                    }
                }
            }
        };
        this.displayedCardNum = -1;
        this.layoutManager = new ct(getContext());
        setHasFixedSize(true);
        this.snapHelper = new PagerSnapHelper();
        this.snapHelper.attachToRecyclerView(this);
    }

    @NonNull
    public int[] safedk_PromoCardRecyclerView_getVisibleCardNumbers_3f9f548c7d86b396dbf5c940a8e2d6ed() {
        int iFindFirstCompletelyVisibleItemPosition = this.layoutManager.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = this.layoutManager.findLastCompletelyVisibleItemPosition();
        if (this.cards == null || iFindFirstCompletelyVisibleItemPosition > iFindLastCompletelyVisibleItemPosition || iFindFirstCompletelyVisibleItemPosition < 0 || iFindLastCompletelyVisibleItemPosition >= this.cards.size()) {
            return new int[0];
        }
        int[] iArr = new int[(iFindLastCompletelyVisibleItemPosition - iFindFirstCompletelyVisibleItemPosition) + 1];
        for (int i = 0; i < iArr.length; i++) {
            iArr[i] = iFindFirstCompletelyVisibleItemPosition;
            iFindFirstCompletelyVisibleItemPosition++;
        }
        return iArr;
    }

    public void safedk_PromoCardRecyclerView_setAdapter_5783dacf4885ce94b20e7532c0792cda(RecyclerView.Adapter p0) {
        if (p0 instanceof PromoCardAdapter) {
            setPromoCardAdapter((PromoCardAdapter) p0);
        } else {
            g.a("You must use setPromoCardAdapter(PromoCardAdapter) method with custom CardRecyclerView");
        }
    }

    public void safedk_PromoCardRecyclerView_setPromoCardAdapter_51a78029e8c2568f5df73b42c1c5fd25(PromoCardAdapter p0) {
        if (p0 != null) {
            this.cards = p0.getNativePromoCards();
            this.promoCardAdapter = p0;
            this.promoCardAdapter.setClickListener(this.cardClickListener);
            setLayoutManager(this.layoutManager);
            super.swapAdapter(this.promoCardAdapter, true);
        }
    }

    public void safedk_PromoCardRecyclerView_setPromoCardSliderListener_82762aae152e066492a2025b2b008022(da.a p0) {
        this.onPromoCardSliderListener = p0;
    }

    public void safedk_PromoCardRecyclerView_dispose_d2d9798ce41ff9a2738c8413bc967666() {
        if (this.promoCardAdapter != null) {
            this.promoCardAdapter.dispose();
        }
    }

    @Nullable
    public Parcelable safedk_PromoCardRecyclerView_getState_44849326b44f09c05e8c232ffa3b4f21() {
        return this.layoutManager.onSaveInstanceState();
    }

    public void safedk_PromoCardRecyclerView_restoreState_e9c99bf7407f2b678b12982d62e5e8a4(Parcelable p0) {
        this.layoutManager.onRestoreInstanceState(p0);
    }

    public void safedk_PromoCardRecyclerView_onScrollStateChanged_0fc1e1da7f032049b6a8d7b47d5b7a40(int p0) {
        super.onScrollStateChanged(p0);
        this.moving = p0 != 0;
        if (!this.moving) {
            checkCardChanged();
        }
    }

    private void safedk_PromoCardRecyclerView_checkCardChanged_e103952398e5e02733610b760efe8577() {
        View viewFindViewByPosition;
        int iFindFirstCompletelyVisibleItemPosition = this.layoutManager.findFirstCompletelyVisibleItemPosition();
        if (iFindFirstCompletelyVisibleItemPosition >= 0 && this.displayedCardNum != iFindFirstCompletelyVisibleItemPosition) {
            this.displayedCardNum = iFindFirstCompletelyVisibleItemPosition;
            if (this.onPromoCardSliderListener != null && this.cards != null && (viewFindViewByPosition = this.layoutManager.findViewByPosition(this.displayedCardNum)) != null) {
                this.onPromoCardSliderListener.a(viewFindViewByPosition, new int[]{this.displayedCardNum});
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class PromoCardAdapter extends RecyclerView.Adapter<PromoCardViewHolder> {

        @Nullable
        private View.OnClickListener cardClickListener;

        @NonNull
        private final List<NativePromoCard> nativePromoCards = new ArrayList();

        @NonNull
        public abstract PromoCardView getPromoCardView();

        public void setCards(@NonNull List<NativePromoCard> nativePromoCards) {
            this.nativePromoCards.clear();
            this.nativePromoCards.addAll(nativePromoCards);
            notifyDataSetChanged();
        }

        public void setClickListener(View.OnClickListener cardClickListener) {
            this.cardClickListener = cardClickListener;
        }

        @NonNull
        public List<NativePromoCard> getNativePromoCards() {
            return this.nativePromoCards;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        @NonNull
        public PromoCardViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new PromoCardViewHolder(getPromoCardView());
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(@NonNull PromoCardViewHolder holder, int position) {
            NativePromoCard nativePromoCard;
            if (position < this.nativePromoCards.size() && (nativePromoCard = this.nativePromoCards.get(position)) != null) {
                setBannerToView(nativePromoCard, holder.getPromoCardView());
            }
            holder.getPromoCardView().getView().setContentDescription("card_".concat(String.valueOf(position)));
            holder.getPromoCardView().getView().setOnClickListener(this.cardClickListener);
            holder.getPromoCardView().getCtaButtonView().setOnClickListener(this.cardClickListener);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onViewRecycled(@NonNull PromoCardViewHolder holder) {
            NativePromoCard nativePromoCard;
            ImageData image;
            int layoutPosition = holder.getLayoutPosition();
            bv bvVar = (bv) holder.getPromoCardView().getMediaAdView().getImageView();
            bvVar.setImageData(null);
            if (layoutPosition > 0 && layoutPosition < this.nativePromoCards.size() && (nativePromoCard = this.nativePromoCards.get(layoutPosition)) != null && (image = nativePromoCard.getImage()) != null) {
                ch.b(image, bvVar);
            }
            holder.getPromoCardView().getView().setOnClickListener(null);
            holder.getPromoCardView().getCtaButtonView().setOnClickListener(null);
            super.onViewRecycled(holder);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.nativePromoCards.size();
        }

        public void dispose() {
            this.nativePromoCards.clear();
            notifyDataSetChanged();
            this.cardClickListener = null;
        }

        private void setBannerToView(@NonNull NativePromoCard nativePromoCard, @NonNull PromoCardView promoCardView) {
            if (nativePromoCard.getImage() != null) {
                promoCardView.getMediaAdView().setPlaceHolderDimension(nativePromoCard.getImage().getWidth(), nativePromoCard.getImage().getHeight());
                if (nativePromoCard.getImage().getData() != null) {
                    promoCardView.getMediaAdView().getImageView().setImageBitmap(nativePromoCard.getImage().getData());
                } else {
                    ch.a(nativePromoCard.getImage(), promoCardView.getMediaAdView().getImageView());
                }
            }
            promoCardView.getTitleTextView().setText(nativePromoCard.getTitle());
            promoCardView.getDescriptionTextView().setText(nativePromoCard.getDescription());
            String ctaText = nativePromoCard.getCtaText();
            promoCardView.getCtaButtonView().setText(ctaText);
            promoCardView.getCtaButtonView().setContentDescription(ctaText);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class PromoCardViewHolder extends RecyclerView.ViewHolder {

        @NonNull
        private final PromoCardView promoCardView;

        PromoCardViewHolder(@NonNull PromoCardView itemView) {
            super(itemView.getView());
            itemView.getView().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            this.promoCardView = itemView;
        }

        @NonNull
        PromoCardView getPromoCardView() {
            return this.promoCardView;
        }
    }
}
