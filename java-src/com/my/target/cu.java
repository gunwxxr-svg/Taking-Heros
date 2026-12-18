package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FramedCacheImageView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class cu extends FrameLayout {

    @NonNull
    private final bv imageView;

    /* JADX WARN: Illegal instructions before constructor call */
    public cu(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cu;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/cu;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setImageBitmap(@Nullable Bitmap bitmap) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cu;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/cu;->setImageBitmap(Landroid/graphics/Bitmap;)V");
            safedk_cu_setImageBitmap_f6488a8495b91757447f5033800a2bd9(bitmap);
            startTimeStats.stopMeasure("Lcom/my/target/cu;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private cu(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/cu;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/cu;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.imageView = new bv(p1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        View view = this.imageView;
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    public void safedk_cu_setImageBitmap_f6488a8495b91757447f5033800a2bd9(Bitmap p0) {
        this.imageView.setImageBitmap(p0);
    }
}
