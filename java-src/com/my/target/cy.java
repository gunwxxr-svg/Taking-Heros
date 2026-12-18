package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.my.target.common.models.ImageData;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PromoCardImageAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cy extends RecyclerView.Adapter<b> {

    @Nullable
    private View.OnClickListener cardClickListener;

    @NonNull
    private final Context context;

    @NonNull
    private final List<com.my.target.core.models.banners.b> nativeAdCards = new ArrayList();

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i) {
        b bVar = (b) viewHolder;
        com.my.target.core.models.banners.b bVar2 = i < this.nativeAdCards.size() ? this.nativeAdCards.get(i) : null;
        ImageData image = bVar2 != null ? bVar2.getImage() : null;
        if (image != null) {
            bVar.aR.setPlaceholderWidth(image.getWidth());
            bVar.aR.setPlaceholderHeight(image.getHeight());
            Bitmap data = image.getData();
            if (data != null) {
                bVar.aR.setImageBitmap(data);
            } else {
                ch.a(image, bVar.aR);
            }
        }
        bVar.aR.setContentDescription("card_".concat(String.valueOf(i)));
        bVar.aS.setOnClickListener(this.cardClickListener);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final /* synthetic */ void onViewRecycled(@NonNull RecyclerView.ViewHolder viewHolder) {
        b bVar = (b) viewHolder;
        int adapterPosition = bVar.getAdapterPosition();
        com.my.target.core.models.banners.b bVar2 = (adapterPosition <= 0 || adapterPosition >= this.nativeAdCards.size()) ? null : this.nativeAdCards.get(adapterPosition);
        bVar.aR.setImageData(null);
        ImageData image = bVar2 != null ? bVar2.getImage() : null;
        if (image != null) {
            ch.b(image, bVar.aR);
        }
        bVar.aS.setOnClickListener(null);
    }

    cy(@NonNull Context context) {
        this.context = context;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.nativeAdCards.size();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final int getItemViewType(int position) {
        if (position == 0) {
            return 1;
        }
        if (position == this.nativeAdCards.size() - 1) {
            return 2;
        }
        return 0;
    }

    public final void setCards(@NonNull List<com.my.target.core.models.banners.b> cards) {
        this.nativeAdCards.addAll(cards);
    }

    public final void dispose() {
        this.nativeAdCards.clear();
        notifyDataSetChanged();
        this.cardClickListener = null;
    }

    final void setCardClickListener(@Nullable View.OnClickListener cardClickListener) {
        this.cardClickListener = cardClickListener;
    }

    /* JADX INFO: compiled from: PromoCardImageAdapter.java */
    /* JADX INFO: loaded from: classes2.dex */
    public static class a extends FrameLayout {
        public int height;
        public int width;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(@NonNull Context context) {
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cy$a;-><init>(Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/my/target/cy$a;-><init>(Landroid/content/Context;)V");
        }

        @Override // android.widget.FrameLayout, android.view.View
        protected final void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cy$a;->onMeasure(II)V");
            if (!DexBridge.isSDKEnabled("com.my.target")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
                setMeasuredDimension(0, 0);
            } else {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cy$a;->onMeasure(II)V");
                safedk_cy$a_onMeasure_c22903df239bd356ada9a928dafc17eb(widthMeasureSpec, heightMeasureSpec);
                startTimeStats.stopMeasure("Lcom/my/target/cy$a;->onMeasure(II)V");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(Context p1, StartTimeStats p2) {
            super(p1);
            Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cy$a;-><init>(Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cy$a;-><init>(Landroid/content/Context;)V")) {
                super(p1);
            }
        }

        protected void safedk_cy$a_onMeasure_c22903df239bd356ada9a928dafc17eb(int p0, int p1) {
            int size = View.MeasureSpec.getSize(p0);
            int size2 = View.MeasureSpec.getSize(p1);
            int mode = View.MeasureSpec.getMode(p0);
            int mode2 = View.MeasureSpec.getMode(p1);
            if (size == 0) {
                size = this.width;
            }
            if (size2 == 0) {
                size2 = this.height;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
        }
    }

    /* JADX INFO: compiled from: PromoCardImageAdapter.java */
    /* JADX INFO: loaded from: classes2.dex */
    static class b extends RecyclerView.ViewHolder {

        @NonNull
        private final bv aR;

        @NonNull
        private final FrameLayout aS;

        b(@NonNull FrameLayout frameLayout, @NonNull bv bvVar, @NonNull FrameLayout frameLayout2) {
            super(frameLayout);
            this.aR = bvVar;
            this.aS = frameLayout2;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    @NonNull
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        a aVar = new a(this.context);
        aVar.setLayoutParams(new RelativeLayout.LayoutParams(-2, -1));
        bv bvVar = new bv(this.context);
        cm.a(bvVar, "card_media_view");
        cm cmVarX = cm.x(this.context);
        bvVar.setPadding(cmVarX.n(2), cmVarX.n(2), cmVarX.n(2), cmVarX.n(2));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (bvVar != null) {
            aVar.addView(bvVar, layoutParams);
        }
        FrameLayout frameLayout = new FrameLayout(this.context);
        if (viewGroup.isClickable()) {
            cm.a(frameLayout, 0, 1153821432);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        if (frameLayout != null) {
            aVar.addView(frameLayout, layoutParams2);
        }
        return new b(aVar, bvVar, frameLayout);
    }
}
