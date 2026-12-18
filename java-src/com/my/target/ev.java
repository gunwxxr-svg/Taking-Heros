package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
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

/* JADX INFO: compiled from: RecyclerTabletView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ev extends et {
    private final View.OnClickListener dm;
    private final eo.a dy;

    /* JADX WARN: Illegal instructions before constructor call */
    public ev(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ev;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ev(Context context, byte b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, b2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ev;-><init>(Landroid/content/Context;B)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private ev(Context context, char c) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;-><init>(Landroid/content/Context;C)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, c, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ev;-><init>(Landroid/content/Context;C)V");
    }

    @Override // com.my.target.et
    protected final void a(@NonNull View view) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ev;->a(Landroid/view/View;)V");
            safedk_ev_a_7d12541150898eb969095e212c1d8ea6(view);
            startTimeStats.stopMeasure("Lcom/my/target/ev;->a(Landroid/view/View;)V");
        }
    }

    public final void c(List<com.my.target.core.models.banners.e> list) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;->c(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ev;->c(Ljava/util/List;)V");
            safedk_ev_c_24839d478d416c7133bd912c3741c775(list);
            startTimeStats.stopMeasure("Lcom/my/target/ev;->c(Ljava/util/List;)V");
        }
    }

    @Override // com.my.target.et
    protected final eq getCardLayoutManager() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;->getCardLayoutManager()Lcom/my/target/eq;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (eq) DexBridge.generateEmptyObject("Lcom/my/target/eq;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ev;->getCardLayoutManager()Lcom/my/target/eq;");
        eq eqVarSafedk_ev_getCardLayoutManager_72890893e19cd6a35bcec3469ae6f9f8 = safedk_ev_getCardLayoutManager_72890893e19cd6a35bcec3469ae6f9f8();
        startTimeStats.stopMeasure("Lcom/my/target/ev;->getCardLayoutManager()Lcom/my/target/eq;");
        return eqVarSafedk_ev_getCardLayoutManager_72890893e19cd6a35bcec3469ae6f9f8;
    }

    @Override // com.my.target.et
    protected final /* bridge */ /* synthetic */ es getCardLayoutManager() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;->getCardLayoutManager()Lcom/my/target/es;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (es) DexBridge.generateEmptyObject("Lcom/my/target/es;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ev;->getCardLayoutManager()Lcom/my/target/es;");
        es esVarSafedk_ev_getCardLayoutManager_724374ad077d3d78246ec2e7ac7f8e6e = safedk_ev_getCardLayoutManager_724374ad077d3d78246ec2e7ac7f8e6e();
        startTimeStats.stopMeasure("Lcom/my/target/ev;->getCardLayoutManager()Lcom/my/target/es;");
        return esVarSafedk_ev_getCardLayoutManager_724374ad077d3d78246ec2e7ac7f8e6e;
    }

    @Override // com.my.target.et, android.support.v7.widget.RecyclerView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.my.target.et
    public final void setSideSlidesMargins(int sideSlidesMargins) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;->setSideSlidesMargins(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setSideSlidesMargins(sideSlidesMargins);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ev;->setSideSlidesMargins(I)V");
        safedk_ev_setSideSlidesMargins_44c0f4a4db31f0ef216e3dc1c8d3c210(sideSlidesMargins);
        startTimeStats.stopMeasure("Lcom/my/target/ev;->setSideSlidesMargins(I)V");
    }

    protected es safedk_ev_getCardLayoutManager_724374ad077d3d78246ec2e7ac7f8e6e() {
        return getCardLayoutManager();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ev(Context p1, StartTimeStats p2) {
        this(p1, (byte) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ev;-><init>(Landroid/content/Context;)V")) {
            this(p1, (byte) 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private ev(Context p1, byte p2, StartTimeStats p3) {
        this(p1, (char) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;-><init>(Landroid/content/Context;B)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ev;-><init>(Landroid/content/Context;B)V")) {
            this(p1, (char) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ev(Context p1, char p2, StartTimeStats p3) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ev;-><init>(Landroid/content/Context;C)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ev;-><init>(Landroid/content/Context;C)V")) {
            return;
        }
        super(p1);
        this.dm = new View.OnClickListener() { // from class: com.my.target.ev.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewParent parent = view.getParent();
                while (parent != 0 && !(parent instanceof ek)) {
                    parent = parent.getParent();
                }
                if (ev.this.dq != null && ev.this.dp != null && parent != 0) {
                    ev.this.dq.a(ev.this.dp.get(ev.this.getCardLayoutManager().getPosition((View) parent)));
                }
            }
        };
        this.dy = new eo.a(p1);
        setHasFixedSize(true);
    }

    public void safedk_ev_setSideSlidesMargins_44c0f4a4db31f0ef216e3dc1c8d3c210(int p0) {
        this.dy.dn = p0;
    }

    public void safedk_ev_c_24839d478d416c7133bd912c3741c775(List<com.my.target.core.models.banners.e> list) {
        this.dp = list;
        this.dr = new b(list, getContext());
        this.dr.dl = this.dl;
        this.dr.dm = this.dm;
        cm cmVarX = cm.x(getContext());
        this.dy.dg = cmVarX.n(8);
        setCardLayoutManager(this.dy);
        setAdapter(this.dr);
    }

    protected void safedk_ev_a_7d12541150898eb969095e212c1d8ea6(View p0) {
    }

    protected eq safedk_ev_getCardLayoutManager_72890893e19cd6a35bcec3469ae6f9f8() {
        return this.dy;
    }

    /* JADX INFO: compiled from: RecyclerTabletView.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a extends RecyclerView.ViewHolder {
        private final ek dA;

        a(ek ekVar) {
            super(ekVar);
            ekVar.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.dA = ekVar;
        }

        final ek N() {
            return this.dA;
        }
    }

    /* JADX INFO: compiled from: RecyclerTabletView.java */
    /* JADX INFO: loaded from: classes3.dex */
    private static class b extends er<a> {
        @Override // android.support.v7.widget.RecyclerView.Adapter
        public final /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
            ek ekVarN = ((a) viewHolder).N();
            com.my.target.core.models.banners.e eVar = this.interstitialAdCards.get(i);
            ImageData image = eVar.getImage();
            if (image != null) {
                bv cacheImageView = ekVarN.getCacheImageView();
                cacheImageView.setPlaceholderWidth(image.getWidth());
                cacheImageView.setPlaceholderHeight(image.getHeight());
                ch.a(image, cacheImageView);
            }
            ekVarN.getTitleTextView().setText(eVar.getTitle());
            ekVarN.getDescriptionTextView().setText(eVar.getDescription());
            ekVarN.getCtaButtonView().setText(eVar.getCtaText());
            TextView domainTextView = ekVarN.getDomainTextView();
            String domain = eVar.getDomain();
            ca ratingView = ekVarN.getRatingView();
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
            ekVarN.a(this.dl, eVar.getClickArea());
            ekVarN.getCtaButtonView().setOnClickListener(this.dm);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public final /* synthetic */ void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
            ek ekVarN = ((a) viewHolder).N();
            ekVarN.a(null, null);
            ekVarN.getCtaButtonView().setOnClickListener(null);
        }

        b(@NonNull List<com.my.target.core.models.banners.e> list, @NonNull Context context) {
            super(list, context);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        @NonNull
        public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new a(new ek(this.context));
        }
    }
}
