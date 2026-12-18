package com.mintegral.msdk.mtgjscommon.windvane;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.mintegral.msdk.mtgjscommon.base.BaseWebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class WindVaneWebView extends BaseWebView {
    protected k b;
    protected b c;
    protected f d;
    private Object e;
    private c f;

    /* JADX WARN: Illegal instructions before constructor call */
    public WindVaneWebView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindVaneWebView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WindVaneWebView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // com.mintegral.msdk.mtgjscommon.base.BaseWebView
    protected final void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->a()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->a()V");
        safedk_WindVaneWebView_a_735f99f6e35e92a071d628fbbee95261();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->a()V");
    }

    public void clearWebView() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->clearWebView()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->clearWebView()V");
            safedk_WindVaneWebView_clearWebView_0835632fbf807bd0747ac4e61490817b();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->clearWebView()V");
        }
    }

    @Override // com.mintegral.msdk.mtgjscommon.base.BaseWebView, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public b getJsBridge() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getJsBridge()Lcom/mintegral/msdk/mtgjscommon/windvane/b;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getJsBridge()Lcom/mintegral/msdk/mtgjscommon/windvane/b;");
        b bVarSafedk_WindVaneWebView_getJsBridge_b8bf14e3d781923ff12d5f688cea9ac7 = safedk_WindVaneWebView_getJsBridge_b8bf14e3d781923ff12d5f688cea9ac7();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getJsBridge()Lcom/mintegral/msdk/mtgjscommon/windvane/b;");
        return bVarSafedk_WindVaneWebView_getJsBridge_b8bf14e3d781923ff12d5f688cea9ac7;
    }

    public Object getJsObject(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getJsObject(Ljava/lang/String;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getJsObject(Ljava/lang/String;)Ljava/lang/Object;");
        Object objSafedk_WindVaneWebView_getJsObject_2f6a4253980d9e49c3b19f6e9783b32b = safedk_WindVaneWebView_getJsObject_2f6a4253980d9e49c3b19f6e9783b32b(str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getJsObject(Ljava/lang/String;)Ljava/lang/Object;");
        return objSafedk_WindVaneWebView_getJsObject_2f6a4253980d9e49c3b19f6e9783b32b;
    }

    public Object getObject() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getObject()Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return DexBridge.generateEmptyObject("Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getObject()Ljava/lang/Object;");
        Object objSafedk_WindVaneWebView_getObject_dde38e4ebb3ee5839d01b905cffacbd8 = safedk_WindVaneWebView_getObject_dde38e4ebb3ee5839d01b905cffacbd8();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getObject()Ljava/lang/Object;");
        return objSafedk_WindVaneWebView_getObject_dde38e4ebb3ee5839d01b905cffacbd8;
    }

    public c getWebViewListener() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getWebViewListener()Lcom/mintegral/msdk/mtgjscommon/windvane/c;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getWebViewListener()Lcom/mintegral/msdk/mtgjscommon/windvane/c;");
        c cVarSafedk_WindVaneWebView_getWebViewListener_f458a65c60e13d443c323188ed1d9f6c = safedk_WindVaneWebView_getWebViewListener_f458a65c60e13d443c323188ed1d9f6c();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->getWebViewListener()Lcom/mintegral/msdk/mtgjscommon/windvane/c;");
        return cVarSafedk_WindVaneWebView_getWebViewListener_f458a65c60e13d443c323188ed1d9f6c;
    }

    @Override // com.mintegral.msdk.mtgjscommon.base.BaseWebView, android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void registerWindVanePlugin(Class cls) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->registerWindVanePlugin(Ljava/lang/Class;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->registerWindVanePlugin(Ljava/lang/Class;)V");
            safedk_WindVaneWebView_registerWindVanePlugin_06b281ef94c6b6d2b0652315790bfba4(cls);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->registerWindVanePlugin(Ljava/lang/Class;)V");
        }
    }

    public void release() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->release()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->release()V");
            safedk_WindVaneWebView_release_651132423f313ff9b9f65ae77bb27be6();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->release()V");
        }
    }

    public void setApiManagerContext(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setApiManagerContext(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setApiManagerContext(Landroid/content/Context;)V");
            safedk_WindVaneWebView_setApiManagerContext_987895d0d4e7e2189f0e0f62402a37f1(context);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setApiManagerContext(Landroid/content/Context;)V");
        }
    }

    public void setJsBridge(b bVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setJsBridge(Lcom/mintegral/msdk/mtgjscommon/windvane/b;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setJsBridge(Lcom/mintegral/msdk/mtgjscommon/windvane/b;)V");
            safedk_WindVaneWebView_setJsBridge_d95025b2e1f89a33a397c3993f533bf8(bVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setJsBridge(Lcom/mintegral/msdk/mtgjscommon/windvane/b;)V");
        }
    }

    public void setObject(Object obj) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setObject(Ljava/lang/Object;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setObject(Ljava/lang/Object;)V");
            safedk_WindVaneWebView_setObject_50e3897835aaa5775f873e7edb1efaee(obj);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setObject(Ljava/lang/Object;)V");
        }
    }

    public void setWebViewChromeClient(k kVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setWebViewChromeClient(Lcom/mintegral/msdk/mtgjscommon/windvane/k;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setWebViewChromeClient(Lcom/mintegral/msdk/mtgjscommon/windvane/k;)V");
            safedk_WindVaneWebView_setWebViewChromeClient_42009cca78b1d804dff29dbf28ed1cbe(kVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setWebViewChromeClient(Lcom/mintegral/msdk/mtgjscommon/windvane/k;)V");
        }
    }

    public void setWebViewListener(c cVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setWebViewListener(Lcom/mintegral/msdk/mtgjscommon/windvane/c;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setWebViewListener(Lcom/mintegral/msdk/mtgjscommon/windvane/c;)V");
            safedk_WindVaneWebView_setWebViewListener_c0d5e3882692b5d1da26e598dcc69f3b(cVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;->setWebViewListener(Lcom/mintegral/msdk/mtgjscommon/windvane/c;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WindVaneWebView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WindVaneWebView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private WindVaneWebView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/windvane/WindVaneWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    public void safedk_WindVaneWebView_setJsBridge_d95025b2e1f89a33a397c3993f533bf8(b p0) {
        this.c = p0;
        p0.a(this);
    }

    public b safedk_WindVaneWebView_getJsBridge_b8bf14e3d781923ff12d5f688cea9ac7() {
        return this.c;
    }

    public Object safedk_WindVaneWebView_getJsObject_2f6a4253980d9e49c3b19f6e9783b32b(String p0) {
        if (this.d == null) {
            return null;
        }
        return this.d.a(p0);
    }

    public void safedk_WindVaneWebView_registerWindVanePlugin_06b281ef94c6b6d2b0652315790bfba4(Class p0) {
        if (this.d != null) {
            f.a(p0);
        }
    }

    protected void safedk_WindVaneWebView_a_735f99f6e35e92a071d628fbbee95261() {
        super.a();
        getSettings().setSavePassword(false);
        getSettings().setUserAgentString(getSettings().getUserAgentString() + " WindVane/3.0.2");
        if (this.b == null) {
            this.b = new k(this);
        }
        setWebViewChromeClient(this.b);
        this.mWebViewClient = new l();
        setWebViewClient(this.mWebViewClient);
        if (this.c == null) {
            this.c = new h(this.a);
            setJsBridge(this.c);
        }
        this.d = new f(this.a, this);
    }

    public void safedk_WindVaneWebView_setApiManagerContext_987895d0d4e7e2189f0e0f62402a37f1(Context p0) {
        if (this.d != null) {
            this.d.a(p0);
        }
    }

    public void safedk_WindVaneWebView_setWebViewChromeClient_42009cca78b1d804dff29dbf28ed1cbe(k p0) {
        this.b = p0;
        setWebChromeClient(p0);
    }

    public void safedk_WindVaneWebView_setObject_50e3897835aaa5775f873e7edb1efaee(Object p0) {
        this.e = p0;
    }

    public Object safedk_WindVaneWebView_getObject_dde38e4ebb3ee5839d01b905cffacbd8() {
        return this.e;
    }

    public void safedk_WindVaneWebView_setWebViewListener_c0d5e3882692b5d1da26e598dcc69f3b(c p0) {
        this.f = p0;
        if (this.b != null) {
            this.b.a(p0);
        }
        if (this.mWebViewClient != null) {
            this.mWebViewClient.a(p0);
        }
    }

    public c safedk_WindVaneWebView_getWebViewListener_f458a65c60e13d443c323188ed1d9f6c() {
        return this.f;
    }

    public void safedk_WindVaneWebView_release_651132423f313ff9b9f65ae77bb27be6() {
        try {
            setVisibility(8);
            removeAllViews();
            setDownloadListener(null);
            destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void safedk_WindVaneWebView_clearWebView_0835632fbf807bd0747ac4e61490817b() {
        MintegralNetworkBridge.webviewLoadUrl(this, "about:blank");
    }
}
