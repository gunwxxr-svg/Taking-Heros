package com.mintegral.msdk.nativex.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.NativeListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MTGNativeRollView extends LinearLayout {
    private RollingBCView a;
    private Context b;
    private NativeListener.FilpListener c;

    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        View a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGNativeRollView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGNativeRollView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGNativeRollView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_MTGNativeRollView_onTouchEvent_ab2a3e5fb2a0aadb6975f93a2ddc27ea = safedk_MTGNativeRollView_onTouchEvent_ab2a3e5fb2a0aadb6975f93a2ddc27ea(motionEvent);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_MTGNativeRollView_onTouchEvent_ab2a3e5fb2a0aadb6975f93a2ddc27ea;
    }

    public void setData(List<Frame> list, Context context, String str, a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setData(Ljava/util/List;Landroid/content/Context;Ljava/lang/String;Lcom/mintegral/msdk/nativex/view/MTGNativeRollView$a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setData(Ljava/util/List;Landroid/content/Context;Ljava/lang/String;Lcom/mintegral/msdk/nativex/view/MTGNativeRollView$a;)V");
            safedk_MTGNativeRollView_setData_a13b97b08e9c1bab81f206e365cb8b77(list, context, str, aVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setData(Ljava/util/List;Landroid/content/Context;Ljava/lang/String;Lcom/mintegral/msdk/nativex/view/MTGNativeRollView$a;)V");
        }
    }

    public void setFilpListening(NativeListener.FilpListener filpListener) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setFilpListening(Lcom/mintegral/msdk/out/NativeListener$FilpListener;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setFilpListening(Lcom/mintegral/msdk/out/NativeListener$FilpListener;)V");
            safedk_MTGNativeRollView_setFilpListening_9a200ac1cd2379dd1723f09fe7e8af84(filpListener);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setFilpListening(Lcom/mintegral/msdk/out/NativeListener$FilpListener;)V");
        }
    }

    public void setFrameWidth(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setFrameWidth(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setFrameWidth(I)V");
            safedk_MTGNativeRollView_setFrameWidth_5a6160a33bef330a74d271b77f14f1a8(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;->setFrameWidth(I)V");
        }
    }

    public void safedk_MTGNativeRollView_setFilpListening_9a200ac1cd2379dd1723f09fe7e8af84(NativeListener.FilpListener p0) {
        if (p0 != null) {
            this.c = p0;
            this.a.setFilpListening(p0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGNativeRollView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGNativeRollView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.b = p1;
        this.a = new RollingBCView(p1);
        RollingBCView rollingBCView = this.a;
        if (rollingBCView != null) {
            addView(rollingBCView);
        }
        this.a.setLayoutParams(new LinearLayout.LayoutParams((int) (((double) l.f(p1)) * 0.9d), -2));
        setClipChildren(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private MTGNativeRollView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/MTGNativeRollView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null);
        }
    }

    public void safedk_MTGNativeRollView_setData_a13b97b08e9c1bab81f206e365cb8b77(List<Frame> list, Context p1, String p2, a p3) {
        this.a.setData(list, p1, p2, p3);
    }

    public void safedk_MTGNativeRollView_setFrameWidth_5a6160a33bef330a74d271b77f14f1a8(int p0) {
        this.a.setLayoutParams(new LinearLayout.LayoutParams(p0, -2));
    }

    public boolean safedk_MTGNativeRollView_onTouchEvent_ab2a3e5fb2a0aadb6975f93a2ddc27ea(MotionEvent p0) {
        return this.a.dispatchTouchEvent(p0);
    }
}
