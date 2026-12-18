package com.mintegral.msdk.nativex.view;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.mintegral.msdk.nativex.adapter.RollingAdapter;
import com.mintegral.msdk.nativex.listener.RollingPagerListenrt;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.NativeListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RollingBCView extends ViewPager {
    private boolean a;
    private RollingPagerListenrt b;
    private NativeListener.FilpListener c;

    /* JADX WARN: Illegal instructions before constructor call */
    public RollingBCView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/RollingBCView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/RollingBCView;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.support.v4.view.ViewPager, android.view.View
    protected void onMeasure(int i, int i2) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/RollingBCView;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(i, i2);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/RollingBCView;->onMeasure(II)V");
            safedk_RollingBCView_onMeasure_f193bc22318194b16843173fec6a8796(i, i2);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/RollingBCView;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/RollingBCView;->onWindowVisibilityChanged(I)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onWindowVisibilityChanged(i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/RollingBCView;->onWindowVisibilityChanged(I)V");
        safedk_RollingBCView_onWindowVisibilityChanged_e353822bd47eb1370c4b4e6f1979b71d(i);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/RollingBCView;->onWindowVisibilityChanged(I)V");
    }

    public void setData(List<Frame> list, Context context, String str, MTGNativeRollView.a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/RollingBCView;->setData(Ljava/util/List;Landroid/content/Context;Ljava/lang/String;Lcom/mintegral/msdk/nativex/view/MTGNativeRollView$a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/RollingBCView;->setData(Ljava/util/List;Landroid/content/Context;Ljava/lang/String;Lcom/mintegral/msdk/nativex/view/MTGNativeRollView$a;)V");
            safedk_RollingBCView_setData_dfcbd023fecb10a34ffc61bb0a73708f(list, context, str, aVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/RollingBCView;->setData(Ljava/util/List;Landroid/content/Context;Ljava/lang/String;Lcom/mintegral/msdk/nativex/view/MTGNativeRollView$a;)V");
        }
    }

    public void setFilpListening(NativeListener.FilpListener filpListener) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/RollingBCView;->setFilpListening(Lcom/mintegral/msdk/out/NativeListener$FilpListener;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/RollingBCView;->setFilpListening(Lcom/mintegral/msdk/out/NativeListener$FilpListener;)V");
            safedk_RollingBCView_setFilpListening_08d14769ffcd993f82c7f77c076df6aa(filpListener);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/RollingBCView;->setFilpListening(Lcom/mintegral/msdk/out/NativeListener$FilpListener;)V");
        }
    }

    public void safedk_RollingBCView_setFilpListening_08d14769ffcd993f82c7f77c076df6aa(NativeListener.FilpListener p0) {
        this.c = p0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private RollingBCView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/RollingBCView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/RollingBCView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.a = true;
        this.b = new RollingPagerListenrt();
    }

    protected void safedk_RollingBCView_onMeasure_f193bc22318194b16843173fec6a8796(int p0, int p1) {
        if (View.MeasureSpec.getMode(p1) == Integer.MIN_VALUE) {
            int i = 0;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                childAt.measure(p0, View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredHeight = childAt.getMeasuredHeight();
                if (measuredHeight > i) {
                    i = measuredHeight;
                }
                if (measuredHeight > 10 && this.a) {
                    this.b.a(0);
                    this.a = false;
                }
            }
            p1 = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        super.onMeasure(p0, p1);
    }

    protected void safedk_RollingBCView_onWindowVisibilityChanged_e353822bd47eb1370c4b4e6f1979b71d(int p0) {
        super.onWindowVisibilityChanged(p0);
    }

    public void safedk_RollingBCView_setData_dfcbd023fecb10a34ffc61bb0a73708f(List<Frame> list, Context p1, String p2, MTGNativeRollView.a p3) {
        if (list == null || list.size() == 0) {
            throw new NegativeArraySizeException("ad date is null or size is 0");
        }
        RollingAdapter rollingAdapter = new RollingAdapter(list);
        if (p3 != null) {
            rollingAdapter.a(p3);
        }
        setAdapter(rollingAdapter);
        this.b.a(list, p1, p2);
        if (this.c != null) {
            this.b.a(this.c);
        }
        setOnPageChangeListener(this.b);
        if (this.a) {
            this.b.a(0);
            this.a = false;
        }
    }
}
