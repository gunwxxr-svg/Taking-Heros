package com.my.target;

import android.content.Context;
import android.graphics.Point;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import com.my.target.common.models.ImageData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: compiled from: RecyclerHorizontalView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class eu extends et {
    private final View.OnClickListener dm;
    private final es du;
    private int dv;

    /* JADX WARN: Illegal instructions before constructor call */
    public eu(Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/eu;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private eu(Context context, byte b2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;-><init>(Landroid/content/Context;B)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, b2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/eu;-><init>(Landroid/content/Context;B)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private eu(Context context, char c) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;-><init>(Landroid/content/Context;C)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, c, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/eu;-><init>(Landroid/content/Context;C)V");
    }

    @Override // com.my.target.et
    protected final void a(@NonNull View view) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;->a(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eu;->a(Landroid/view/View;)V");
            safedk_eu_a_4038daa23387cd132e6532f19efd28fe(view);
            startTimeStats.stopMeasure("Lcom/my/target/eu;->a(Landroid/view/View;)V");
        }
    }

    public final void c(List<com.my.target.core.models.banners.e> list) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;->c(Ljava/util/List;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eu;->c(Ljava/util/List;)V");
            safedk_eu_c_6a32424c4564f7bc0e1e683195e02cf2(list);
            startTimeStats.stopMeasure("Lcom/my/target/eu;->c(Ljava/util/List;)V");
        }
    }

    @Override // com.my.target.et
    protected final es getCardLayoutManager() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;->getCardLayoutManager()Lcom/my/target/es;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (es) DexBridge.generateEmptyObject("Lcom/my/target/es;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eu;->getCardLayoutManager()Lcom/my/target/es;");
        es esVarSafedk_eu_getCardLayoutManager_725d334852603fd2862f966324419973 = safedk_eu_getCardLayoutManager_725d334852603fd2862f966324419973();
        startTimeStats.stopMeasure("Lcom/my/target/eu;->getCardLayoutManager()Lcom/my/target/es;");
        return esVarSafedk_eu_getCardLayoutManager_725d334852603fd2862f966324419973;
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
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;->setSideSlidesMargins(I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.setSideSlidesMargins(sideSlidesMargins);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/eu;->setSideSlidesMargins(I)V");
        safedk_eu_setSideSlidesMargins_69fecd9aaab4e76dcf8edbfb476daacf(sideSlidesMargins);
        startTimeStats.stopMeasure("Lcom/my/target/eu;->setSideSlidesMargins(I)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private eu(Context p1, StartTimeStats p2) {
        this(p1, (byte) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/eu;-><init>(Landroid/content/Context;)V")) {
            this(p1, (byte) 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private eu(Context p1, byte p2, StartTimeStats p3) {
        this(p1, (char) 0);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;-><init>(Landroid/content/Context;B)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/eu;-><init>(Landroid/content/Context;B)V")) {
            this(p1, (char) 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private eu(Context p1, char p2, StartTimeStats p3) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/eu;-><init>(Landroid/content/Context;C)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/eu;-><init>(Landroid/content/Context;C)V")) {
            return;
        }
        super(p1);
        this.dm = new View.OnClickListener() { // from class: com.my.target.eu.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewParent parent = view.getParent();
                while (parent != 0 && !(parent instanceof ej)) {
                    parent = parent.getParent();
                }
                if (eu.this.dq != null && eu.this.dp != null && parent != 0) {
                    eu.this.dq.a(eu.this.dp.get(eu.this.getCardLayoutManager().getPosition((View) parent)));
                }
            }
        };
        this.du = new es(p1);
        setHasFixedSize(true);
    }

    public void safedk_eu_setSideSlidesMargins_69fecd9aaab4e76dcf8edbfb476daacf(int p0) {
        this.dv = p0;
    }

    public void safedk_eu_c_6a32424c4564f7bc0e1e683195e02cf2(List<com.my.target.core.models.banners.e> list) {
        this.dp = list;
        this.dr = new b(list, this.dv, getContext());
        this.dr.dl = this.dl;
        this.dr.dm = this.dm;
        setCardLayoutManager(this.du);
        setAdapter(this.dr);
    }

    protected void safedk_eu_a_4038daa23387cd132e6532f19efd28fe(View p0) {
    }

    protected es safedk_eu_getCardLayoutManager_725d334852603fd2862f966324419973() {
        return this.du;
    }

    /* JADX INFO: compiled from: RecyclerHorizontalView.java */
    /* JADX INFO: loaded from: classes3.dex */
    static class a extends RecyclerView.ViewHolder {
        private final ej dx;

        a(ej ejVar) {
            super(ejVar);
            this.dx = ejVar;
        }

        final ej M() {
            return this.dx;
        }
    }

    /* JADX INFO: compiled from: RecyclerHorizontalView.java */
    /* JADX INFO: loaded from: classes3.dex */
    private static class b extends er<a> {
        private final int dv;

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public final /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
            ej ejVarM = ((a) viewHolder).M();
            com.my.target.core.models.banners.e eVar = this.interstitialAdCards.get(i);
            ImageData image = eVar.getImage();
            if (image != null) {
                bx imageView = ejVarM.getImageView();
                imageView.setPlaceholderWidth(image.getWidth());
                imageView.setPlaceholderHeight(image.getHeight());
                ch.a(image, imageView);
            }
            ejVarM.getTitleTextView().setText(eVar.getTitle());
            ejVarM.a(this.dl, eVar.getClickArea());
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public final /* synthetic */ void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
            ((a) viewHolder).M().a(null, null);
        }

        b(@NonNull List<com.my.target.core.models.banners.e> list, int i, @NonNull Context context) {
            super(list, context);
            this.dv = i;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        @NonNull
        public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            WindowManager windowManager = (WindowManager) viewGroup.getContext().getSystemService("window");
            Point point = new Point();
            if (windowManager != null) {
                windowManager.getDefaultDisplay().getSize(point);
            }
            ej ejVar = new ej(this.context);
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(((int) (point.x / 2.5f)) - (this.dv * 2), -1);
            layoutParams.setMargins(this.dv, 0, this.dv, 0);
            ejVar.setLayoutParams(layoutParams);
            return new a(ejVar);
        }
    }
}
