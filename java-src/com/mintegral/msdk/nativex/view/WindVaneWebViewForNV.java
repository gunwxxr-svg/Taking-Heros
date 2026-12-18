package com.mintegral.msdk.nativex.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.mintegral.msdk.nativex.listener.b;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class WindVaneWebViewForNV extends WindVaneWebView {
    private static String e;
    private b f;
    private boolean g;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><clinit>()V");
            safedk_WindVaneWebViewForNV_clinit_daaf714193e5bd9cada02d74c4195f7d();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindVaneWebViewForNV(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindVaneWebViewForNV(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindVaneWebViewForNV(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView, com.mintegral.msdk.mtgjscommon.base.BaseWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onKeyDown(i, keyEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        boolean zSafedk_WindVaneWebViewForNV_onKeyDown_63921c7b39cd79c29d40016cfc9b7401 = safedk_WindVaneWebViewForNV_onKeyDown_63921c7b39cd79c29d40016cfc9b7401(i, keyEvent);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        return zSafedk_WindVaneWebViewForNV_onKeyDown_63921c7b39cd79c29d40016cfc9b7401;
    }

    @Override // com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView, com.mintegral.msdk.mtgjscommon.base.BaseWebView, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_WindVaneWebViewForNV_onTouchEvent_56df5b2d04fecf0a128c042b05881a99 = safedk_WindVaneWebViewForNV_onTouchEvent_56df5b2d04fecf0a128c042b05881a99(motionEvent);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_WindVaneWebViewForNV_onTouchEvent_56df5b2d04fecf0a128c042b05881a99;
    }

    public void orientation(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->orientation(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->orientation(Z)V");
            safedk_WindVaneWebViewForNV_orientation_95e655bdc213c4b66f6f5eec95057ef0(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->orientation(Z)V");
        }
    }

    public void setBackListener(b bVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->setBackListener(Lcom/mintegral/msdk/nativex/listener/b;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->setBackListener(Lcom/mintegral/msdk/nativex/listener/b;)V");
            safedk_WindVaneWebViewForNV_setBackListener_736edac510823b4d5ac317b9e1608f78(bVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->setBackListener(Lcom/mintegral/msdk/nativex/listener/b;)V");
        }
    }

    public void setInterceptTouch(boolean z) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->setInterceptTouch(Z)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->setInterceptTouch(Z)V");
            safedk_WindVaneWebViewForNV_setInterceptTouch_3255e14a5464e12bff25c2d29c14c2ed(z);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->setInterceptTouch(Z)V");
        }
    }

    public void webViewShow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->webViewShow()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->webViewShow()V");
            safedk_WindVaneWebViewForNV_webViewShow_3ce3a4a2159a24f579651c5f4fd1f59f();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;->webViewShow()V");
        }
    }

    static void safedk_WindVaneWebViewForNV_clinit_daaf714193e5bd9cada02d74c4195f7d() {
        e = "WindVaneWebViewForNV";
    }

    public void safedk_WindVaneWebViewForNV_setInterceptTouch_3255e14a5464e12bff25c2d29c14c2ed(boolean p0) {
        this.g = p0;
    }

    public void safedk_WindVaneWebViewForNV_setBackListener_736edac510823b4d5ac317b9e1608f78(b p0) {
        this.f = p0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WindVaneWebViewForNV(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.g = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WindVaneWebViewForNV(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            this.g = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WindVaneWebViewForNV(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/WindVaneWebViewForNV;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            this.g = false;
        }
    }

    public boolean safedk_WindVaneWebViewForNV_onTouchEvent_56df5b2d04fecf0a128c042b05881a99(MotionEvent p0) {
        if (this.g) {
            return false;
        }
        return super.onTouchEvent(p0);
    }

    public boolean safedk_WindVaneWebViewForNV_onKeyDown_63921c7b39cd79c29d40016cfc9b7401(int p0, KeyEvent p1) {
        h.a(e, "====webview 返回keyCode:" + p0);
        if (p0 == 4) {
            h.a(e, "====webview 返回");
            if (this.f != null) {
                this.f.a();
                return true;
            }
        }
        return super.onKeyDown(p0, p1);
    }

    public void safedk_WindVaneWebViewForNV_webViewShow_3ce3a4a2159a24f579651c5f4fd1f59f() {
        try {
            h.a(e, "webviewshow");
            g.a();
            g.a(this, "webviewshow", "");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void safedk_WindVaneWebViewForNV_orientation_95e655bdc213c4b66f6f5eec95057ef0(boolean p0) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (p0) {
                jSONObject.put("orientation", "landscape");
            } else {
                jSONObject.put("orientation", "portrait");
            }
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            g.a();
            g.a(this, "orientation", strEncodeToString);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
