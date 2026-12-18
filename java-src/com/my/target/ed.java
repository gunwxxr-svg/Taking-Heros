package com.my.target;

import android.content.Context;
import android.graphics.Bitmap;
import android.support.annotation.NonNull;
import android.view.View;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: FramedCacheImageView.java */
/* JADX INFO: loaded from: classes4.dex */
public final class ed extends FrameLayout {

    @NonNull
    private final bv bv;

    /* JADX WARN: Illegal instructions before constructor call */
    public ed(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ed;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ed;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void setImageBitmap(@NonNull Bitmap bitmap) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ed;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ed;->setImageBitmap(Landroid/graphics/Bitmap;)V");
            safedk_ed_setImageBitmap_89c59dd1f55a909f057c47396ced1b19(bitmap);
            startTimeStats.stopMeasure("Lcom/my/target/ed;->setImageBitmap(Landroid/graphics/Bitmap;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ed(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ed;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ed;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.bv = new bv(p1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        View view = this.bv;
        if (view != null) {
            addView(view, layoutParams);
        }
    }

    public void safedk_ed_setImageBitmap_89c59dd1f55a909f057c47396ced1b19(Bitmap p0) {
        this.bv.setImageBitmap(p0);
    }
}
