package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.LinearSnapHelper;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.my.target.common.NavigationType;
import com.my.target.common.models.ImageData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: RecyclerVerticalView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ew extends et {
    private final eq dB;

    @NonNull
    private final LinearSnapHelper dC;
    private final View.OnClickListener dm;

    /* JADX WARN: Illegal instructions before constructor call */
    public ew(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ew;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ew(Context context, byte b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, b2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ew;-><init>(Landroid/content/Context;B)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ew(Context context, char c) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;-><init>(Landroid/content/Context;C)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, c, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ew;-><init>(Landroid/content/Context;C)V");
    }

    @Override // com.my.target.et
    protected final void a(@NonNull View view) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ew;->a(Landroid/view/View;)V");
            safedk_ew_a_ffe4657a0b60f91d8c5ddc8c7eb9908c(view);
            startTimeStats.stopMeasure("Lcom/my/target/ew;->a(Landroid/view/View;)V");
        }
    }

    public final void c(List<com.my.target.core.models.banners.e> list) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;->c(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ew;->c(Ljava/util/List;)V");
            safedk_ew_c_892db413007ae24514f12c3dbcd4e74a(list);
            startTimeStats.stopMeasure("Lcom/my/target/ew;->c(Ljava/util/List;)V");
        }
    }

    @Override // com.my.target.et
    protected final eq getCardLayoutManager() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;->getCardLayoutManager()Lcom/my/target/eq;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (eq) DexBridge.generateEmptyObject("Lcom/my/target/eq;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ew;->getCardLayoutManager()Lcom/my/target/eq;");
        eq eqVarSafedk_ew_getCardLayoutManager_f9e065b34d05986293933c635f01fd4d = safedk_ew_getCardLayoutManager_f9e065b34d05986293933c635f01fd4d();
        startTimeStats.stopMeasure("Lcom/my/target/ew;->getCardLayoutManager()Lcom/my/target/eq;");
        return eqVarSafedk_ew_getCardLayoutManager_f9e065b34d05986293933c635f01fd4d;
    }

    @Override // com.my.target.et
    protected final /* bridge */ /* synthetic */ es getCardLayoutManager() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;->getCardLayoutManager()Lcom/my/target/es;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (es) DexBridge.generateEmptyObject("Lcom/my/target/es;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ew;->getCardLayoutManager()Lcom/my/target/es;");
        es esVarSafedk_ew_getCardLayoutManager_91453067f1292e41c470dc44746c2f3f = safedk_ew_getCardLayoutManager_91453067f1292e41c470dc44746c2f3f();
        startTimeStats.stopMeasure("Lcom/my/target/ew;->getCardLayoutManager()Lcom/my/target/es;");
        return esVarSafedk_ew_getCardLayoutManager_91453067f1292e41c470dc44746c2f3f;
    }

    @Override // com.my.target.et, android.support.v7.widget.RecyclerView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected es safedk_ew_getCardLayoutManager_91453067f1292e41c470dc44746c2f3f() {
        return getCardLayoutManager();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ew(Context p1, StartTimeStats p2) {
        this(p1, (byte) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ew;-><init>(Landroid/content/Context;)V")) {
            this(p1, (byte) 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ew(Context p1, byte p2, StartTimeStats p3) {
        this(p1, (char) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;-><init>(Landroid/content/Context;B)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ew;-><init>(Landroid/content/Context;B)V")) {
            this(p1, (char) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ew(Context p1, char p2, StartTimeStats p3) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ew;-><init>(Landroid/content/Context;C)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ew;-><init>(Landroid/content/Context;C)V")) {
            return;
        }
        super(p1);
        this.dm = new View.OnClickListener() { // from class: com.my.target.ew.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewParent parent = view.getParent();
                while (parent != 0 && !(parent instanceof el)) {
                    parent = parent.getParent();
                }
                if (ew.this.dq != null && ew.this.dp != null && parent != 0) {
                    ew.this.dq.a(ew.this.dp.get(ew.this.getCardLayoutManager().getPosition((View) parent)));
                }
            }
        };
        this.dB = new eq(p1);
        this.dC = new LinearSnapHelper();
        this.dC.attachToRecyclerView(this);
    }

    public void safedk_ew_c_892db413007ae24514f12c3dbcd4e74a(List<com.my.target.core.models.banners.e> list) {
        Context context = getContext();
        b bVar = new b(list, context);
        this.dp = list;
        this.dr = bVar;
        this.dr.dl = this.dl;
        this.dr.dm = this.dm;
        this.dB.K();
        this.dB.f(cm.x(context).n(6));
        setCardLayoutManager(this.dB);
        setAdapter(this.dr);
    }

    protected void safedk_ew_a_ffe4657a0b60f91d8c5ddc8c7eb9908c(View p0) {
        int[] iArrCalculateDistanceToFinalSnap = this.dC.calculateDistanceToFinalSnap(getCardLayoutManager(), p0);
        if (iArrCalculateDistanceToFinalSnap != null) {
            smoothScrollBy(iArrCalculateDistanceToFinalSnap[0], 0);
        }
    }

    protected eq safedk_ew_getCardLayoutManager_f9e065b34d05986293933c635f01fd4d() {
        return this.dB;
    }

    /* JADX INFO: compiled from: RecyclerVerticalView.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a extends RecyclerView.ViewHolder {
        private final el dE;

        a(el elVar) {
            super(elVar);
            elVar.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            this.dE = elVar;
        }

        final el O() {
            return this.dE;
        }
    }

    /* JADX INFO: compiled from: RecyclerVerticalView.java */
    /* JADX INFO: loaded from: classes3.dex */
    private static class b extends er<a> {
        @Override // android.support.v7.widget.RecyclerView.Adapter
        public final /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
            el elVarO = ((a) viewHolder).O();
            com.my.target.core.models.banners.e eVar = this.interstitialAdCards.get(i);
            ImageData image = eVar.getImage();
            if (image != null) {
                bv cacheImageView = elVarO.getCacheImageView();
                cacheImageView.setPlaceholderWidth(image.getWidth());
                cacheImageView.setPlaceholderHeight(image.getHeight());
                ch.a(image, cacheImageView);
            }
            elVarO.getTitleTextView().setText(eVar.getTitle());
            elVarO.getDescriptionTextView().setText(eVar.getDescription());
            elVarO.getCtaButtonView().setText(eVar.getCtaText());
            TextView domainTextView = elVarO.getDomainTextView();
            String domain = eVar.getDomain();
            ca ratingView = elVarO.getRatingView();
            if (NavigationType.WEB.equals(eVar.getNavigationType())) {
                ratingView.setVisibility(8);
                domainTextView.setVisibility(0);
                domainTextView.setText(domain);
            } else {
                domainTextView.setVisibility(8);
                float rating = eVar.getRating();
                if (rating > 0.0f) {
                    ratingView.setVisibility(0);
                    ratingView.setRating(rating);
                } else {
                    ratingView.setVisibility(8);
                }
            }
            elVarO.a(this.dl, eVar.getClickArea());
            elVarO.getCtaButtonView().setOnClickListener(this.dm);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public final /* synthetic */ void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
            el elVarO = ((a) viewHolder).O();
            elVarO.a(null, null);
            elVarO.getCtaButtonView().setOnClickListener(null);
        }

        b(@NonNull List<com.my.target.core.models.banners.e> list, @NonNull Context context) {
            super(list, context);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        @NonNull
        public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new a(new el(this.context));
        }
    }
}
