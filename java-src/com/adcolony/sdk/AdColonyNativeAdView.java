package com.adcolony.sdk;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AdColonyNativeAdView extends az {
    private EngagementButton c;
    private boolean d;
    private String e;
    private String f;
    private String g;

    /* JADX WARN: Illegal instructions before constructor call */
    AdColonyNativeAdView(Context context, af message, e listener) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, message, listener, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V");
    }

    @Override // com.adcolony.sdk.az
    public /* bridge */ /* synthetic */ boolean destroy() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->destroy()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.destroy();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->destroy()Z");
        boolean zSafedk_AdColonyNativeAdView_destroy_d05975fe69988ae24fe951f13164037c = safedk_AdColonyNativeAdView_destroy_d05975fe69988ae24fe951f13164037c();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->destroy()Z");
        return zSafedk_AdColonyNativeAdView_destroy_d05975fe69988ae24fe951f13164037c;
    }

    @Override // com.adcolony.sdk.az
    public String getAdvertiserName() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->getAdvertiserName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->getAdvertiserName()Ljava/lang/String;");
        String strSafedk_AdColonyNativeAdView_getAdvertiserName_165ce8b8b2d7dfddb130770699fa048f = safedk_AdColonyNativeAdView_getAdvertiserName_165ce8b8b2d7dfddb130770699fa048f();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->getAdvertiserName()Ljava/lang/String;");
        return strSafedk_AdColonyNativeAdView_getAdvertiserName_165ce8b8b2d7dfddb130770699fa048f;
    }

    @Override // com.adcolony.sdk.az
    public String getDescription() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->getDescription()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->getDescription()Ljava/lang/String;");
        String strSafedk_AdColonyNativeAdView_getDescription_bc38b5b4911662f80f6923f96f0051ff = safedk_AdColonyNativeAdView_getDescription_bc38b5b4911662f80f6923f96f0051ff();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->getDescription()Ljava/lang/String;");
        return strSafedk_AdColonyNativeAdView_getDescription_bc38b5b4911662f80f6923f96f0051ff;
    }

    public EngagementButton getEngagementButton() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->getEngagementButton()Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (EngagementButton) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->getEngagementButton()Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;");
        EngagementButton engagementButtonSafedk_AdColonyNativeAdView_getEngagementButton_55055a9ca6b051a4698a1c2a35e8ed9a = safedk_AdColonyNativeAdView_getEngagementButton_55055a9ca6b051a4698a1c2a35e8ed9a();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->getEngagementButton()Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;");
        return engagementButtonSafedk_AdColonyNativeAdView_getEngagementButton_55055a9ca6b051a4698a1c2a35e8ed9a;
    }

    @Override // com.adcolony.sdk.az
    public ImageView getIcon() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->getIcon()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->getIcon()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_AdColonyNativeAdView_getIcon_79c2fbf38750bb66108f2b661061bad5 = safedk_AdColonyNativeAdView_getIcon_79c2fbf38750bb66108f2b661061bad5();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->getIcon()Landroid/widget/ImageView;");
        return imageViewSafedk_AdColonyNativeAdView_getIcon_79c2fbf38750bb66108f2b661061bad5;
    }

    @Override // com.adcolony.sdk.az
    public String getTitle() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->getTitle()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->getTitle()Ljava/lang/String;");
        String strSafedk_AdColonyNativeAdView_getTitle_60c0246a532caa8c5b4830f633bfb585 = safedk_AdColonyNativeAdView_getTitle_60c0246a532caa8c5b4830f633bfb585();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->getTitle()Ljava/lang/String;");
        return strSafedk_AdColonyNativeAdView_getTitle_60c0246a532caa8c5b4830f633bfb585;
    }

    @Override // com.adcolony.sdk.az
    public /* bridge */ /* synthetic */ String getZoneID() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->getZoneID()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.getZoneID();
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->getZoneID()Ljava/lang/String;");
        String strSafedk_AdColonyNativeAdView_getZoneID_f350e4a4358228b688a66315f69bb57f = safedk_AdColonyNativeAdView_getZoneID_f350e4a4358228b688a66315f69bb57f();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->getZoneID()Ljava/lang/String;");
        return strSafedk_AdColonyNativeAdView_getZoneID_f350e4a4358228b688a66315f69bb57f;
    }

    public boolean isEngagementEnabled() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->isEngagementEnabled()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->isEngagementEnabled()Z");
        boolean zSafedk_AdColonyNativeAdView_isEngagementEnabled_afc1112558d96d72e00d4533d4cdcbc9 = safedk_AdColonyNativeAdView_isEngagementEnabled_afc1112558d96d72e00d4533d4cdcbc9();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->isEngagementEnabled()Z");
        return zSafedk_AdColonyNativeAdView_isEngagementEnabled_afc1112558d96d72e00d4533d4cdcbc9;
    }

    @Override // com.adcolony.sdk.az, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // com.adcolony.sdk.az
    public /* bridge */ /* synthetic */ boolean pause() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->pause()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.pause();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->pause()Z");
        boolean zSafedk_AdColonyNativeAdView_pause_0d2b28ee3ae50c097668eb9f94416039 = safedk_AdColonyNativeAdView_pause_0d2b28ee3ae50c097668eb9f94416039();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->pause()Z");
        return zSafedk_AdColonyNativeAdView_pause_0d2b28ee3ae50c097668eb9f94416039;
    }

    @Override // com.adcolony.sdk.az
    public /* bridge */ /* synthetic */ boolean resume() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->resume()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.resume();
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->resume()Z");
        boolean zSafedk_AdColonyNativeAdView_resume_11868d938a77fb7b97dc0e793d06758e = safedk_AdColonyNativeAdView_resume_11868d938a77fb7b97dc0e793d06758e();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->resume()Z");
        return zSafedk_AdColonyNativeAdView_resume_11868d938a77fb7b97dc0e793d06758e;
    }

    @Override // com.adcolony.sdk.az
    public /* bridge */ /* synthetic */ boolean setMuted(boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->setMuted(Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.setMuted(z);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->setMuted(Z)Z");
        boolean zSafedk_AdColonyNativeAdView_setMuted_a0bfff0c651bb088a103bbb24360a247 = safedk_AdColonyNativeAdView_setMuted_a0bfff0c651bb088a103bbb24360a247(z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->setMuted(Z)Z");
        return zSafedk_AdColonyNativeAdView_setMuted_a0bfff0c651bb088a103bbb24360a247;
    }

    @Override // com.adcolony.sdk.az
    public /* bridge */ /* synthetic */ boolean setVolume(float f) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;->setVolume(F)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.setVolume(f);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView;->setVolume(F)Z");
        boolean zSafedk_AdColonyNativeAdView_setVolume_d383906b046db1ac9d1782e693810f70 = safedk_AdColonyNativeAdView_setVolume_d383906b046db1ac9d1782e693810f70(f);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView;->setVolume(F)Z");
        return zSafedk_AdColonyNativeAdView_setVolume_d383906b046db1ac9d1782e693810f70;
    }

    public boolean safedk_AdColonyNativeAdView_destroy_d05975fe69988ae24fe951f13164037c() {
        return super.destroy();
    }

    public String safedk_AdColonyNativeAdView_getZoneID_f350e4a4358228b688a66315f69bb57f() {
        return super.getZoneID();
    }

    public boolean safedk_AdColonyNativeAdView_pause_0d2b28ee3ae50c097668eb9f94416039() {
        return super.pause();
    }

    public boolean safedk_AdColonyNativeAdView_resume_11868d938a77fb7b97dc0e793d06758e() {
        return super.resume();
    }

    public boolean safedk_AdColonyNativeAdView_setMuted_a0bfff0c651bb088a103bbb24360a247(boolean p0) {
        return super.setMuted(p0);
    }

    public boolean safedk_AdColonyNativeAdView_setVolume_d383906b046db1ac9d1782e693810f70(float p0) {
        return super.setVolume(p0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdColonyNativeAdView(Context p1, af p2, e p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/AdColonyNativeAdView;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V")) {
            return;
        }
        super(p1, p2, p3);
        JSONObject jSONObjectC = p2.c();
        setNative(true);
        this.d = y.d(jSONObjectC, "engagement_enabled");
        this.e = y.b(jSONObjectC, "engagement_click_action");
        this.f = y.b(jSONObjectC, "engagement_click_action_type");
        this.g = y.b(jSONObjectC, "engagement_text");
        if (this.d) {
            this.c = new EngagementButton(this, p1);
            this.c.setText(this.g);
            this.c.setOnClickListener(new View.OnClickListener() { // from class: com.adcolony.sdk.AdColonyNativeAdView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AdColonyNativeAdView.this.c()) {
                        new aa.a().a("Ignoring engagement click as view has been destroyed.").a(aa.e);
                        return;
                    }
                    JSONObject jSONObjectA = y.a();
                    y.a(jSONObjectA, "id", AdColonyNativeAdView.this.getAdSessionId());
                    new af("AdSession.on_native_engagement", AdColonyNativeAdView.this.getContainer().c(), jSONObjectA).b();
                }
            });
        }
    }

    public String safedk_AdColonyNativeAdView_getAdvertiserName_165ce8b8b2d7dfddb130770699fa048f() {
        if (!c()) {
            return super.getAdvertiserName();
        }
        new aa.a().a("Ignoring call to getAdvertiserName() as view has been destroyed").a(aa.e);
        return "";
    }

    public ImageView safedk_AdColonyNativeAdView_getIcon_79c2fbf38750bb66108f2b661061bad5() {
        ImageView icon = super.getIcon();
        if (icon == null) {
            return null;
        }
        if (!c()) {
            return icon;
        }
        new aa.a().a("Ignoring call to getIcon() as view has been destroyed").a(aa.e);
        return null;
    }

    public String safedk_AdColonyNativeAdView_getTitle_60c0246a532caa8c5b4830f633bfb585() {
        if (!c()) {
            return super.getTitle();
        }
        new aa.a().a("Ignoring call to getTitle() as view has been destroyed").a(aa.e);
        return "";
    }

    public String safedk_AdColonyNativeAdView_getDescription_bc38b5b4911662f80f6923f96f0051ff() {
        if (!c()) {
            return super.getDescription();
        }
        new aa.a().a("Ignoring call to getDescription() as view has been destroyed").a(aa.e);
        return "";
    }

    public boolean safedk_AdColonyNativeAdView_isEngagementEnabled_afc1112558d96d72e00d4533d4cdcbc9() {
        if (!c()) {
            return this.d;
        }
        new aa.a().a("Ignoring call to isEngagementEnabled() as view has been destroyed").a(aa.e);
        return false;
    }

    public EngagementButton safedk_AdColonyNativeAdView_getEngagementButton_55055a9ca6b051a4698a1c2a35e8ed9a() {
        if (!c()) {
            return this.c;
        }
        new aa.a().a("Ignoring call to getEngagementButton() as view has been destroyed").a(aa.e);
        return null;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public class EngagementButton extends Button {
        boolean a;
        View.OnClickListener b;
        final /* synthetic */ AdColonyNativeAdView c;

        /* JADX WARN: Illegal instructions before constructor call */
        EngagementButton(AdColonyNativeAdView this$0, Context context) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;-><init>(Lcom/adcolony/sdk/AdColonyNativeAdView;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;-><init>(Lcom/adcolony/sdk/AdColonyNativeAdView;Landroid/content/Context;)V");
        }

        public View.OnClickListener getOnClickListener() {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;->getOnClickListener()Landroid/view/View$OnClickListener;");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                return (View.OnClickListener) DexBridge.generateEmptyObject("Landroid/view/View$OnClickListener;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;->getOnClickListener()Landroid/view/View$OnClickListener;");
            View.OnClickListener onClickListenerSafedk_AdColonyNativeAdView$EngagementButton_getOnClickListener_00318047a0ce4cf842cf8e213ac4f898 = safedk_AdColonyNativeAdView$EngagementButton_getOnClickListener_00318047a0ce4cf842cf8e213ac4f898();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;->getOnClickListener()Landroid/view/View$OnClickListener;");
            return onClickListenerSafedk_AdColonyNativeAdView$EngagementButton_getOnClickListener_00318047a0ce4cf842cf8e213ac4f898;
        }

        @Override // android.widget.TextView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener listener) {
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                super.setOnClickListener(listener);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_AdColonyNativeAdView$EngagementButton_setOnClickListener_40f4ffb84699791e945741e020eaa128(listener);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private EngagementButton(AdColonyNativeAdView p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;-><init>(Lcom/adcolony/sdk/AdColonyNativeAdView;Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/AdColonyNativeAdView$EngagementButton;-><init>(Lcom/adcolony/sdk/AdColonyNativeAdView;Landroid/content/Context;)V")) {
                this.c = p1;
                super(p2);
            } else {
                this.c = p1;
            }
        }

        public void safedk_AdColonyNativeAdView$EngagementButton_setOnClickListener_40f4ffb84699791e945741e020eaa128(View.OnClickListener p0) {
            if (!this.a) {
                super.setOnClickListener(p0);
                this.b = p0;
                this.a = true;
            }
        }

        public View.OnClickListener safedk_AdColonyNativeAdView$EngagementButton_getOnClickListener_00318047a0ce4cf842cf8e213ac4f898() {
            return this.b;
        }
    }
}
