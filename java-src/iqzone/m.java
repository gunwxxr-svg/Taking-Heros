package iqzone;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: DisableTouchFrameLayout.java */
/* JADX INFO: loaded from: classes5.dex */
public class m extends FrameLayout {
    private boolean a;

    /* JADX WARN: Illegal instructions before constructor call */
    public m(Context context) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/m;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/m;-><init>(Landroid/content/Context;)V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/m;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onInterceptTouchEvent(event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/m;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_m_onInterceptTouchEvent_95afdd0582edf14de1951c179499d3be = safedk_m_onInterceptTouchEvent_95afdd0582edf14de1951c179499d3be(event);
        startTimeStats.stopMeasure("Liqzone/m;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_m_onInterceptTouchEvent_95afdd0582edf14de1951c179499d3be;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setTouchEnabled(boolean enabled) {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/m;->setTouchEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/m;->setTouchEnabled(Z)V");
            safedk_m_setTouchEnabled_05efc28214bd7da323ca48358418f241(enabled);
            startTimeStats.stopMeasure("Liqzone/m;->setTouchEnabled(Z)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private m(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("IQzone|SafeDK: Execution> Liqzone/m;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/m;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.a = true;
        }
    }

    public void safedk_m_setTouchEnabled_05efc28214bd7da323ca48358418f241(boolean p0) {
        this.a = p0;
    }

    public boolean safedk_m_onInterceptTouchEvent_95afdd0582edf14de1951c179499d3be(MotionEvent p0) {
        if (this.a) {
            return super.onInterceptTouchEvent(p0);
        }
        return false;
    }
}
