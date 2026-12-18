package com.mintegral.msdk.video.module;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.URLUtil;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.k;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class MintegralLandingPageView extends MintegralH5EndCardView {
    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralLandingPageView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MintegralLandingPageView(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    protected final String d() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->d()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.d();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->d()Ljava/lang/String;");
        String strSafedk_MintegralLandingPageView_d_d81c6f96b61792e83eb11b9e43884bb9 = safedk_MintegralLandingPageView_d_d81c6f96b61792e83eb11b9e43884bb9();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->d()Ljava/lang/String;");
        return strSafedk_MintegralLandingPageView_d_d81c6f96b61792e83eb11b9e43884bb9;
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView, com.mintegral.msdk.video.module.MintegralBaseView
    public void init(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->init(Landroid/content/Context;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.init(context);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->init(Landroid/content/Context;)V");
        safedk_MintegralLandingPageView_init_91911351a915af34fa6ed4b2f1653749(context);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->init(Landroid/content/Context;)V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView, com.mintegral.msdk.video.module.MintegralBaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    public void preLoadData() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->preLoadData()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.preLoadData();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->preLoadData()V");
        safedk_MintegralLandingPageView_preLoadData_8e29d2ab3c49e1019d3cdf948535b03a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->preLoadData()V");
    }

    @Override // com.mintegral.msdk.video.module.MintegralH5EndCardView
    public void webviewshow() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->webviewshow()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.webviewshow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->webviewshow()V");
        safedk_MintegralLandingPageView_webviewshow_2b4618b279dd7fb67e4bdd1330e5762f();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/video/module/MintegralLandingPageView;->webviewshow()V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralLandingPageView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MintegralLandingPageView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/video/module/MintegralLandingPageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_MintegralLandingPageView_init_91911351a915af34fa6ed4b2f1653749(Context p0) {
        super.init(p0);
    }

    protected String safedk_MintegralLandingPageView_d_d81c6f96b61792e83eb11b9e43884bb9() {
        if (this.b != null) {
            return this.b.getClickURL();
        }
        return null;
    }

    public void safedk_MintegralLandingPageView_preLoadData_8e29d2ab3c49e1019d3cdf948535b03a() {
        byte b = 0;
        if (this.e) {
            this.h.setFilter(new a(b));
        }
        super.preLoadData();
        setVisibility(0);
        setCloseVisible(0);
    }

    public void safedk_MintegralLandingPageView_webviewshow_2b4618b279dd7fb67e4bdd1330e5762f() {
        try {
            h.a(MintegralBaseView.TAG, "webviewshow");
            g.a();
            g.a(this.h, "webviewshow", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class a implements com.mintegral.msdk.mtgjscommon.base.a {
        private a() {
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.mintegral.msdk.mtgjscommon.base.a
        public final boolean a(String str) {
            if (TextUtils.isEmpty(str) || URLUtil.isNetworkUrl(str)) {
                return false;
            }
            k.b(com.mintegral.msdk.base.controller.a.d().i(), str);
            return true;
        }
    }
}
