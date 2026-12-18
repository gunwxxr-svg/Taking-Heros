package com.bee7.gamewall;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GameWallUnit extends LinearLayout {
    protected int column;
    protected int index;
    protected int indexV;

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnit(Context context, int index, int indexV, int column) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;III)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, index, indexV, column, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;III)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallUnit(Context context, AttributeSet attrs) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    public abstract AppOffer getAppOffer(String str);

    public abstract AppOfferWithResult getAppOfferWithResult(String str);

    public int getColumn() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnit;->getColumn()I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnit;->getColumn()I");
        int iSafedk_GameWallUnit_getColumn_ae3ab5c762a75a4f89798c66a654255b = safedk_GameWallUnit_getColumn_ae3ab5c762a75a4f89798c66a654255b();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnit;->getColumn()I");
        return iSafedk_GameWallUnit_getColumn_ae3ab5c762a75a4f89798c66a654255b;
    }

    public int getIndex() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnit;->getIndex()I");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnit;->getIndex()I");
        int iSafedk_GameWallUnit_getIndex_1fe75774b1c654e913fbdf561e1d64f9 = safedk_GameWallUnit_getIndex_1fe75774b1c654e913fbdf561e1d64f9();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnit;->getIndex()I");
        return iSafedk_GameWallUnit_getIndex_1fe75774b1c654e913fbdf561e1d64f9;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public abstract void update();

    public void update(int index, int indexV, int column) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnit;->update(III)V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallUnit;->update(III)V");
            safedk_GameWallUnit_update_5d2f4626153688c037374b252e8588d9(index, indexV, column);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallUnit;->update(III)V");
        }
    }

    public abstract void update(AppOffer appOffer);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnit(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallUnit(Context p1, int p2, int p3, int p4, StartTimeStats p5) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;III)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallUnit;-><init>(Landroid/content/Context;III)V")) {
            return;
        }
        super(p1);
        this.index = p2;
        this.indexV = p3;
        this.column = p4;
    }

    public void safedk_GameWallUnit_update_5d2f4626153688c037374b252e8588d9(int p0, int p1, int p2) {
        this.index = p0;
        this.indexV = p1;
        this.column = p2;
    }

    public int safedk_GameWallUnit_getColumn_ae3ab5c762a75a4f89798c66a654255b() {
        return this.column;
    }

    public int safedk_GameWallUnit_getIndex_1fe75774b1c654e913fbdf561e1d64f9() {
        return this.index;
    }
}
