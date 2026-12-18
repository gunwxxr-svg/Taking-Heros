package com.my.target;

import android.content.Context;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: PromoCardImageRecyclerView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cz extends RecyclerView implements da {

    @NonNull
    private final b aT;

    @NonNull
    private final cy aU;

    @Nullable
    private da.a aV;

    @NonNull
    private final View.OnClickListener cardClickListener;

    @Nullable
    private List<com.my.target.core.models.banners.b> cards;
    private boolean moving;

    /* JADX WARN: Illegal instructions before constructor call */
    public cz(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cz;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private cz(@NonNull Context context, byte b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, b2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cz;-><init>(Landroid/content/Context;B)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private cz(@NonNull Context context, char c) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;-><init>(Landroid/content/Context;C)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, c, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cz;-><init>(Landroid/content/Context;C)V");
    }

    static /* synthetic */ void a(cz czVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->a(Lcom/my/target/cz;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->a(Lcom/my/target/cz;)V");
            safedk_cz_a_79b852636b2576e99a43b6d3c3b17657(czVar);
            startTimeStats.stopMeasure("Lcom/my/target/cz;->a(Lcom/my/target/cz;)V");
        }
    }

    static /* synthetic */ boolean b(cz czVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->b(Lcom/my/target/cz;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->b(Lcom/my/target/cz;)Z");
        boolean zSafedk_cz_b_ea4028874d2985a4994db1ade13f29bf = safedk_cz_b_ea4028874d2985a4994db1ade13f29bf(czVar);
        startTimeStats.stopMeasure("Lcom/my/target/cz;->b(Lcom/my/target/cz;)Z");
        return zSafedk_cz_b_ea4028874d2985a4994db1ade13f29bf;
    }

    static /* synthetic */ b c(cz czVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->c(Lcom/my/target/cz;)Lcom/my/target/cz$b;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (b) DexBridge.generateEmptyObject("Lcom/my/target/cz$b;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->c(Lcom/my/target/cz;)Lcom/my/target/cz$b;");
        b bVarSafedk_cz_c_5dd7464cfad2622d693e69c48e9bcc4d = safedk_cz_c_5dd7464cfad2622d693e69c48e9bcc4d(czVar);
        startTimeStats.stopMeasure("Lcom/my/target/cz;->c(Lcom/my/target/cz;)Lcom/my/target/cz$b;");
        return bVarSafedk_cz_c_5dd7464cfad2622d693e69c48e9bcc4d;
    }

    private void checkCardChanged() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->checkCardChanged()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->checkCardChanged()V");
            safedk_cz_checkCardChanged_239b1264139c20120b5a1d430ea6ba9e();
            startTimeStats.stopMeasure("Lcom/my/target/cz;->checkCardChanged()V");
        }
    }

    static /* synthetic */ da.a d(cz czVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->d(Lcom/my/target/cz;)Lcom/my/target/da$a;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->d(Lcom/my/target/cz;)Lcom/my/target/da$a;");
        da.a aVarSafedk_cz_d_67784a575e5b6bd5ec69ce4cd6139316 = safedk_cz_d_67784a575e5b6bd5ec69ce4cd6139316(czVar);
        startTimeStats.stopMeasure("Lcom/my/target/cz;->d(Lcom/my/target/cz;)Lcom/my/target/da$a;");
        return aVarSafedk_cz_d_67784a575e5b6bd5ec69ce4cd6139316;
    }

    static /* synthetic */ List e(cz czVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->e(Lcom/my/target/cz;)Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->e(Lcom/my/target/cz;)Ljava/util/List;");
        List listSafedk_cz_e_e4db2792dab470122c0dee52e9b35d99 = safedk_cz_e_e4db2792dab470122c0dee52e9b35d99(czVar);
        startTimeStats.stopMeasure("Lcom/my/target/cz;->e(Lcom/my/target/cz;)Ljava/util/List;");
        return listSafedk_cz_e_e4db2792dab470122c0dee52e9b35d99;
    }

    private void setCardLayoutManager(b layoutManager) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->setCardLayoutManager(Lcom/my/target/cz$b;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->setCardLayoutManager(Lcom/my/target/cz$b;)V");
            safedk_cz_setCardLayoutManager_24fbe808ddafa9f6c0b699f7d57392be(layoutManager);
            startTimeStats.stopMeasure("Lcom/my/target/cz;->setCardLayoutManager(Lcom/my/target/cz$b;)V");
        }
    }

    @Override // com.my.target.da
    public final void dispose() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->dispose()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->dispose()V");
            safedk_cz_dispose_22acffbdfc3223f3d5119f143307054b();
            startTimeStats.stopMeasure("Lcom/my/target/cz;->dispose()V");
        }
    }

    @Override // com.my.target.da
    public final Parcelable getState() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->getState()Landroid/os/Parcelable;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->getState()Landroid/os/Parcelable;");
        Parcelable parcelableSafedk_cz_getState_0a7721924c00ff752aec3eb36ed06de6 = safedk_cz_getState_0a7721924c00ff752aec3eb36ed06de6();
        startTimeStats.stopMeasure("Lcom/my/target/cz;->getState()Landroid/os/Parcelable;");
        return parcelableSafedk_cz_getState_0a7721924c00ff752aec3eb36ed06de6;
    }

    @Override // com.my.target.da
    @NonNull
    public final int[] getVisibleCardNumbers() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->getVisibleCardNumbers()[I");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (int[]) DexBridge.generateEmptyObject("[I");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->getVisibleCardNumbers()[I");
        int[] iArrSafedk_cz_getVisibleCardNumbers_b72cf496d7fb650ceca71e074a1f48a0 = safedk_cz_getVisibleCardNumbers_b72cf496d7fb650ceca71e074a1f48a0();
        startTimeStats.stopMeasure("Lcom/my/target/cz;->getVisibleCardNumbers()[I");
        return iArrSafedk_cz_getVisibleCardNumbers_b72cf496d7fb650ceca71e074a1f48a0;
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
    public final void onScrollStateChanged(int state) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->onScrollStateChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onScrollStateChanged(state);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->onScrollStateChanged(I)V");
        safedk_cz_onScrollStateChanged_66f869492c8f7b9f3377e9d8b1b05e29(state);
        startTimeStats.stopMeasure("Lcom/my/target/cz;->onScrollStateChanged(I)V");
    }

    @Override // com.my.target.da
    public final void restoreState(@NonNull Parcelable state) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->restoreState(Landroid/os/Parcelable;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->restoreState(Landroid/os/Parcelable;)V");
            safedk_cz_restoreState_40bc68d94cadf22036a1a33cd5620050(state);
            startTimeStats.stopMeasure("Lcom/my/target/cz;->restoreState(Landroid/os/Parcelable;)V");
        }
    }

    @Override // com.my.target.da
    public final void setPromoCardSliderListener(@Nullable da.a promoClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->setPromoCardSliderListener(Lcom/my/target/da$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->setPromoCardSliderListener(Lcom/my/target/da$a;)V");
            safedk_cz_setPromoCardSliderListener_f98659011e518e07ff6026422bd65e25(promoClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/cz;->setPromoCardSliderListener(Lcom/my/target/da$a;)V");
        }
    }

    public final void setupCards(@NonNull List<com.my.target.core.models.banners.b> list) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;->setupCards(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cz;->setupCards(Ljava/util/List;)V");
            safedk_cz_setupCards_d1eb666c362e555624db2d43725a04aa(list);
            startTimeStats.stopMeasure("Lcom/my/target/cz;->setupCards(Ljava/util/List;)V");
        }
    }

    static void safedk_cz_a_79b852636b2576e99a43b6d3c3b17657(cz p0) {
        p0.checkCardChanged();
    }

    static boolean safedk_cz_b_ea4028874d2985a4994db1ade13f29bf(cz p0) {
        return p0.moving;
    }

    static b safedk_cz_c_5dd7464cfad2622d693e69c48e9bcc4d(cz p0) {
        return p0.aT;
    }

    static da.a safedk_cz_d_67784a575e5b6bd5ec69ce4cd6139316(cz p0) {
        return p0.aV;
    }

    static List safedk_cz_e_e4db2792dab470122c0dee52e9b35d99(cz p0) {
        return p0.cards;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private cz(Context p1, StartTimeStats p2) {
        this(p1, (byte) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cz;-><init>(Landroid/content/Context;)V")) {
            this(p1, (byte) 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private cz(Context p1, byte p2, StartTimeStats p3) {
        this(p1, (char) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;-><init>(Landroid/content/Context;B)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cz;-><init>(Landroid/content/Context;B)V")) {
            this(p1, (char) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cz(Context p1, char p2, StartTimeStats p3) {
        super(p1, null, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cz;-><init>(Landroid/content/Context;C)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cz;-><init>(Landroid/content/Context;C)V")) {
            return;
        }
        super(p1, null, 0);
        this.cardClickListener = new a(this, (byte) 0);
        this.aT = new b(p1);
        this.aT.setDividerPadding(cm.a(4, p1));
        this.aU = new cy(getContext());
        setHasFixedSize(true);
    }

    public void safedk_cz_setupCards_d1eb666c362e555624db2d43725a04aa(List<com.my.target.core.models.banners.b> cards) {
        this.cards = cards;
        this.aU.setCards(cards);
        if (isClickable()) {
            this.aU.setCardClickListener(this.cardClickListener);
        }
        setCardLayoutManager(this.aT);
        swapAdapter(this.aU, true);
    }

    public void safedk_cz_onScrollStateChanged_66f869492c8f7b9f3377e9d8b1b05e29(int p0) {
        super.onScrollStateChanged(p0);
        this.moving = p0 != 0;
        if (!this.moving) {
            checkCardChanged();
        }
    }

    @NonNull
    public int[] safedk_cz_getVisibleCardNumbers_b72cf496d7fb650ceca71e074a1f48a0() {
        int iFindFirstCompletelyVisibleItemPosition = this.aT.findFirstCompletelyVisibleItemPosition();
        int iFindLastCompletelyVisibleItemPosition = this.aT.findLastCompletelyVisibleItemPosition();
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

    public Parcelable safedk_cz_getState_0a7721924c00ff752aec3eb36ed06de6() {
        return this.aT.onSaveInstanceState();
    }

    public void safedk_cz_restoreState_40bc68d94cadf22036a1a33cd5620050(Parcelable p0) {
        this.aT.onRestoreInstanceState(p0);
    }

    public void safedk_cz_setPromoCardSliderListener_f98659011e518e07ff6026422bd65e25(da.a p0) {
        this.aV = p0;
    }

    public void safedk_cz_dispose_22acffbdfc3223f3d5119f143307054b() {
        this.aU.dispose();
    }

    private void safedk_cz_checkCardChanged_239b1264139c20120b5a1d430ea6ba9e() {
        if (this.aV != null) {
            this.aV.a(this, getVisibleCardNumbers());
        }
    }

    private void safedk_cz_setCardLayoutManager_24fbe808ddafa9f6c0b699f7d57392be(b p0) {
        p0.a(new ct.a() { // from class: com.my.target.cz.1
            @Override // com.my.target.ct.a
            public final void onLayoutCompleted() {
                cz.a(cz.this);
            }
        });
        super.setLayoutManager(p0);
    }

    /* JADX INFO: compiled from: PromoCardImageRecyclerView.java */
    /* JADX INFO: loaded from: classes2.dex */
    static class b extends LinearLayoutManager {

        @Nullable
        private ct.a aX;
        private int dividerPadding;

        public b(Context context) {
            super(context, 0, false);
        }

        @Override // android.support.v7.widget.RecyclerView.LayoutManager
        public final void measureChildWithMargins(View child, int widthUsed, int heightUsed) {
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) child.getLayoutParams();
            int width = getWidth();
            if (getHeight() > 0 && width > 0) {
                if (getItemViewType(child) == 1) {
                    layoutParams.rightMargin = this.dividerPadding;
                } else if (getItemViewType(child) == 2) {
                    layoutParams.leftMargin = this.dividerPadding;
                } else {
                    layoutParams.leftMargin = this.dividerPadding;
                    layoutParams.rightMargin = this.dividerPadding;
                }
                super.measureChildWithMargins(child, widthUsed, heightUsed);
            }
        }

        public final void a(@Nullable ct.a aVar) {
            this.aX = aVar;
        }

        @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
        public final void onLayoutCompleted(RecyclerView.State state) {
            super.onLayoutCompleted(state);
            if (this.aX != null) {
                this.aX.onLayoutCompleted();
            }
        }

        public final void setDividerPadding(int padding) {
            this.dividerPadding = padding;
        }
    }

    /* JADX INFO: compiled from: PromoCardImageRecyclerView.java */
    /* JADX INFO: loaded from: classes2.dex */
    private class a implements View.OnClickListener {
        private a() {
        }

        /* synthetic */ a(cz czVar, byte b) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v) {
            View v2;
            if (!cz.b(cz.this) && cz.this.isClickable() && (v2 = cz.c(cz.this).findContainingItemView(v)) != null && cz.d(cz.this) != null && cz.e(cz.this) != null) {
                cz.d(cz.this).a(v2, cz.c(cz.this).getPosition(v2));
            }
        }
    }
}
