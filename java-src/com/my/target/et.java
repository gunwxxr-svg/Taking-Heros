package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PromoRecyclerView.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class et extends RecyclerView {
    final View.OnClickListener dl;

    @Nullable
    List<com.my.target.core.models.banners.e> dp;

    @Nullable
    ee.b dq;

    @Nullable
    er dr;
    private boolean ds;

    /* JADX WARN: Illegal instructions before constructor call */
    et(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/et;-><init>(Landroid/content/Context;)V");
    }

    private void L() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->L()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->L()V");
            safedk_et_L_ac74822604f25becc278dc366eccc8bf();
            startTimeStats.stopMeasure("Lcom/my/target/et;->L()V");
        }
    }

    static /* synthetic */ boolean a(et etVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->a(Lcom/my/target/et;)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->a(Lcom/my/target/et;)Z");
        boolean zSafedk_et_a_3299beb7da413f21e671ab39399f3f8a = safedk_et_a_3299beb7da413f21e671ab39399f3f8a(etVar);
        startTimeStats.stopMeasure("Lcom/my/target/et;->a(Lcom/my/target/et;)Z");
        return zSafedk_et_a_3299beb7da413f21e671ab39399f3f8a;
    }

    static /* synthetic */ void b(et etVar) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->b(Lcom/my/target/et;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->b(Lcom/my/target/et;)V");
            safedk_et_b_b456cce1f93c8f3f74792d249e0c3373(etVar);
            startTimeStats.stopMeasure("Lcom/my/target/et;->b(Lcom/my/target/et;)V");
        }
    }

    @NonNull
    private List<com.my.target.core.models.banners.e> getVisibleCards() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->getVisibleCards()Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->getVisibleCards()Ljava/util/List;");
        List<com.my.target.core.models.banners.e> listSafedk_et_getVisibleCards_093e08361c28f9629ddd51d88f71bcf8 = safedk_et_getVisibleCards_093e08361c28f9629ddd51d88f71bcf8();
        startTimeStats.stopMeasure("Lcom/my/target/et;->getVisibleCards()Ljava/util/List;");
        return listSafedk_et_getVisibleCards_093e08361c28f9629ddd51d88f71bcf8;
    }

    protected abstract void a(@NonNull View view);

    protected abstract es getCardLayoutManager();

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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->onScrollStateChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onScrollStateChanged(state);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->onScrollStateChanged(I)V");
        safedk_et_onScrollStateChanged_60ba943abc6c02140d8d9c2989abf450(state);
        startTimeStats.stopMeasure("Lcom/my/target/et;->onScrollStateChanged(I)V");
    }

    void setCardLayoutManager(@NonNull es layoutManager) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->setCardLayoutManager(Lcom/my/target/es;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->setCardLayoutManager(Lcom/my/target/es;)V");
            safedk_et_setCardLayoutManager_9349b159979f7e8772b6f715ad7a9f35(layoutManager);
            startTimeStats.stopMeasure("Lcom/my/target/et;->setCardLayoutManager(Lcom/my/target/es;)V");
        }
    }

    public void setOnPromoCardListener(@Nullable ee.b onPromoClickListener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->setOnPromoCardListener(Lcom/my/target/ee$b;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->setOnPromoCardListener(Lcom/my/target/ee$b;)V");
            safedk_et_setOnPromoCardListener_3b4e49363ab6d8156a1ab729dff38e78(onPromoClickListener);
            startTimeStats.stopMeasure("Lcom/my/target/et;->setOnPromoCardListener(Lcom/my/target/ee$b;)V");
        }
    }

    public void setSideSlidesMargins(int sideSlidesMargins) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;->setSideSlidesMargins(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/et;->setSideSlidesMargins(I)V");
            safedk_et_setSideSlidesMargins_0dd483d6322eab7ca6296de03e9d88d9(sideSlidesMargins);
            startTimeStats.stopMeasure("Lcom/my/target/et;->setSideSlidesMargins(I)V");
        }
    }

    static boolean safedk_et_a_3299beb7da413f21e671ab39399f3f8a(et p0) {
        return p0.ds;
    }

    static void safedk_et_b_b456cce1f93c8f3f74792d249e0c3373(et p0) {
        p0.L();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private et(Context p1, StartTimeStats p2) {
        super(p1, null, 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/et;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/et;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1, null, 0);
        this.dl = new View.OnClickListener() { // from class: com.my.target.et.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                View viewFindContainingItemView;
                if (!et.a(et.this) && (viewFindContainingItemView = et.this.getCardLayoutManager().findContainingItemView(view)) != null) {
                    es cardLayoutManager = et.this.getCardLayoutManager();
                    if (cardLayoutManager.findFirstCompletelyVisibleItemPosition() <= cardLayoutManager.getPosition(viewFindContainingItemView) && cardLayoutManager.getPosition(viewFindContainingItemView) <= cardLayoutManager.findLastCompletelyVisibleItemPosition()) {
                        if (view.isClickable() && et.this.dq != null && et.this.dp != null) {
                            et.this.dq.a(et.this.dp.get(et.this.getCardLayoutManager().getPosition(viewFindContainingItemView)));
                            return;
                        }
                        return;
                    }
                    et.this.a(viewFindContainingItemView);
                }
            }
        };
        setOverScrollMode(2);
    }

    public void safedk_et_setOnPromoCardListener_3b4e49363ab6d8156a1ab729dff38e78(ee.b p0) {
        this.dq = p0;
    }

    public void safedk_et_setSideSlidesMargins_0dd483d6322eab7ca6296de03e9d88d9(int p0) {
        getCardLayoutManager().dn = p0;
    }

    public void safedk_et_onScrollStateChanged_60ba943abc6c02140d8d9c2989abf450(int p0) {
        super.onScrollStateChanged(p0);
        this.ds = p0 != 0;
        if (!this.ds) {
            L();
        }
    }

    void safedk_et_setCardLayoutManager_9349b159979f7e8772b6f715ad7a9f35(es p0) {
        p0.a(new es.a() { // from class: com.my.target.et.2
            @Override // com.my.target.es.a
            public final void onLayoutCompleted() {
                et.b(et.this);
            }
        });
        super.setLayoutManager(p0);
    }

    @NonNull
    private List<com.my.target.core.models.banners.e> safedk_et_getVisibleCards_093e08361c28f9629ddd51d88f71bcf8() {
        int iFindFirstCompletelyVisibleItemPosition;
        int iFindLastCompletelyVisibleItemPosition;
        ArrayList arrayList = new ArrayList();
        if (this.dp != null && (iFindFirstCompletelyVisibleItemPosition = getCardLayoutManager().findFirstCompletelyVisibleItemPosition()) <= (iFindLastCompletelyVisibleItemPosition = getCardLayoutManager().findLastCompletelyVisibleItemPosition()) && iFindFirstCompletelyVisibleItemPosition >= 0 && iFindLastCompletelyVisibleItemPosition < this.dp.size()) {
            while (iFindFirstCompletelyVisibleItemPosition <= iFindLastCompletelyVisibleItemPosition) {
                arrayList.add(this.dp.get(iFindFirstCompletelyVisibleItemPosition));
                iFindFirstCompletelyVisibleItemPosition++;
            }
        }
        return arrayList;
    }

    private void safedk_et_L_ac74822604f25becc278dc366eccc8bf() {
        if (this.dq != null) {
            this.dq.b(getVisibleCards());
        }
    }
}
