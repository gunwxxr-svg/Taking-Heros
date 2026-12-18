package com.vungle.warren.ui;

import android.os.Build;
import android.util.Log;
import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes2.dex */
public class VungleFlexViewActivity extends VungleActivity {
    private static final String TAG = null;

    static {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleFlexViewActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.b)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.b, "Lcom/vungle/warren/ui/VungleFlexViewActivity;-><clinit>()V");
            safedk_VungleFlexViewActivity_clinit_2d64541a1fd51f3b49c7d63b4f4c41c5();
            startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleFlexViewActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public VungleFlexViewActivity() {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleFlexViewActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/vungle/warren/ui/VungleFlexViewActivity;-><init>()V");
    }

    @Override // com.vungle.warren.ui.VungleActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.b);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    private VungleFlexViewActivity(StartTimeStats p1) {
        Logger.d("Vungle|SafeDK: Execution> Lcom/vungle/warren/ui/VungleFlexViewActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.vungle|Lcom/vungle/warren/ui/VungleFlexViewActivity;-><init>()V")) {
        }
    }

    static void safedk_VungleFlexViewActivity_clinit_2d64541a1fd51f3b49c7d63b4f4c41c5() {
        TAG = VungleFlexViewActivity.class.getSimpleName();
    }

    @Override // com.vungle.warren.ui.VungleActivity
    protected boolean canRotate() {
        boolean blockRotate = getApplication().getApplicationInfo().targetSdkVersion >= 27 && Build.VERSION.SDK_INT == 26;
        Log.d(TAG, "allow rotation = " + (!blockRotate));
        return !blockRotate;
    }
}
