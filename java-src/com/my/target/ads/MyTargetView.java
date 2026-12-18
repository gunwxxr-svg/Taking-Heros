package com.my.target.ads;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import com.my.target.b;
import com.my.target.common.CustomParams;
import com.my.target.db;
import com.my.target.dh;
import com.my.target.g;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class MyTargetView extends RelativeLayout {

    @Nullable
    private b adConfig;

    @Nullable
    private com.my.target.core.engines.b engine;

    @Nullable
    private MyTargetViewListener listener;
    private boolean trackingEnvironmentEnabled;
    private boolean trackingLocationEnabled;

    /* JADX INFO: loaded from: classes.dex */
    public interface AdSize {
        public static final int BANNER_300x250 = 1;
        public static final int BANNER_320x50 = 0;
        public static final int BANNER_728x90 = 2;
    }

    public interface MyTargetViewListener {
        void onClick(@NonNull MyTargetView myTargetView);

        void onLoad(@NonNull MyTargetView myTargetView);

        void onNoAd(@NonNull String str, @NonNull MyTargetView myTargetView);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MyTargetView(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MyTargetView(@NonNull Context context, @Nullable AttributeSet attrs) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MyTargetView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyle) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyle, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ void access$000(MyTargetView x0, dh x1, String x2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->access$000(Lcom/my/target/ads/MyTargetView;Lcom/my/target/dh;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->access$000(Lcom/my/target/ads/MyTargetView;Lcom/my/target/dh;Ljava/lang/String;)V");
            x0.handleResult(x1, x2);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->access$000(Lcom/my/target/ads/MyTargetView;Lcom/my/target/dh;Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleResult(@Nullable dh result, @Nullable String error) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->handleResult(Lcom/my/target/dh;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->handleResult(Lcom/my/target/dh;Ljava/lang/String;)V");
            safedk_MyTargetView_handleResult_eb1b95a2b0c8b7494e9ec6ea9fcc90b2(result, error);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->handleResult(Lcom/my/target/dh;Ljava/lang/String;)V");
        }
    }

    public static void setDebugMode(boolean debugMode) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->setDebugMode(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->setDebugMode(Z)V");
            safedk_MyTargetView_setDebugMode_6762342338fe6bc204f221ac37192e32(debugMode);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->setDebugMode(Z)V");
        }
    }

    public final void destroy() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->destroy()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->destroy()V");
            safedk_MyTargetView_destroy_62bcb039b51c0ed8e9dd3f40572d9bfd();
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->destroy()V");
        }
    }

    @Nullable
    public final CustomParams getCustomParams() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->getCustomParams()Lcom/my/target/common/CustomParams;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return (CustomParams) DexBridge.generateEmptyObject("Lcom/my/target/common/CustomParams;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->getCustomParams()Lcom/my/target/common/CustomParams;");
        CustomParams customParamsSafedk_MyTargetView_getCustomParams_77bc687069cf0d1df1d687183ba089a3 = safedk_MyTargetView_getCustomParams_77bc687069cf0d1df1d687183ba089a3();
        startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->getCustomParams()Lcom/my/target/common/CustomParams;");
        return customParamsSafedk_MyTargetView_getCustomParams_77bc687069cf0d1df1d687183ba089a3;
    }

    @Nullable
    public final MyTargetViewListener getListener() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->getListener()Lcom/my/target/ads/MyTargetView$MyTargetViewListener;");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->getListener()Lcom/my/target/ads/MyTargetView$MyTargetViewListener;");
        MyTargetViewListener myTargetViewListenerSafedk_MyTargetView_getListener_1043d2c62982b48224ef1affa5fb2a74 = safedk_MyTargetView_getListener_1043d2c62982b48224ef1affa5fb2a74();
        startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->getListener()Lcom/my/target/ads/MyTargetView$MyTargetViewListener;");
        return myTargetViewListenerSafedk_MyTargetView_getListener_1043d2c62982b48224ef1affa5fb2a74;
    }

    public final void init(int slotId) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->init(I)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->init(I)V");
            safedk_MyTargetView_init_7958efb3d13dd4579f752d10720afdcf(slotId);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->init(I)V");
        }
    }

    public final void init(int slotId, int adSize) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->init(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->init(II)V");
            safedk_MyTargetView_init_7db09386a7bfa749cbb5335d7f608837(slotId, adSize);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->init(II)V");
        }
    }

    public final void init(int slotId, int adSize, boolean isRefreshAd) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->init(IIZ)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->init(IIZ)V");
            safedk_MyTargetView_init_1e0a4f16058d00a303a02f6b82d75a88(slotId, adSize, isRefreshAd);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->init(IIZ)V");
        }
    }

    public final void init(int slotId, boolean isRefreshAd) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->init(IZ)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->init(IZ)V");
            safedk_MyTargetView_init_6072ac6a82974befebc56222b03c727f(slotId, isRefreshAd);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->init(IZ)V");
        }
    }

    public final boolean isTrackingEnvironmentEnabled() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->isTrackingEnvironmentEnabled()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->isTrackingEnvironmentEnabled()Z");
        boolean zSafedk_MyTargetView_isTrackingEnvironmentEnabled_172a355e1f47efc5da45f241a4bbbbca = safedk_MyTargetView_isTrackingEnvironmentEnabled_172a355e1f47efc5da45f241a4bbbbca();
        startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->isTrackingEnvironmentEnabled()Z");
        return zSafedk_MyTargetView_isTrackingEnvironmentEnabled_172a355e1f47efc5da45f241a4bbbbca;
    }

    public final boolean isTrackingLocationEnabled() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->isTrackingLocationEnabled()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->isTrackingLocationEnabled()Z");
        boolean zSafedk_MyTargetView_isTrackingLocationEnabled_713c6a2c828bd7d8ac66e8b4186d90ee = safedk_MyTargetView_isTrackingLocationEnabled_713c6a2c828bd7d8ac66e8b4186d90ee();
        startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->isTrackingLocationEnabled()Z");
        return zSafedk_MyTargetView_isTrackingLocationEnabled_713c6a2c828bd7d8ac66e8b4186d90ee;
    }

    public final void load() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->load()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->load()V");
            safedk_MyTargetView_load_8860e2dda7437d547291bbe2d64fa677();
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->load()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void pause() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->pause()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->pause()V");
            safedk_MyTargetView_pause_79579dd138ab12024513fa85b0dbd542();
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->pause()V");
        }
    }

    public final void resume() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->resume()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->resume()V");
            safedk_MyTargetView_resume_86ea96e07eed442e77ccd78ae90d2d28();
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->resume()V");
        }
    }

    public final void setListener(@Nullable MyTargetViewListener listener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->setListener(Lcom/my/target/ads/MyTargetView$MyTargetViewListener;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->setListener(Lcom/my/target/ads/MyTargetView$MyTargetViewListener;)V");
            safedk_MyTargetView_setListener_a61af995fcad5827eb757efc3ef37822(listener);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->setListener(Lcom/my/target/ads/MyTargetView$MyTargetViewListener;)V");
        }
    }

    public final void setTrackingEnvironmentEnabled(boolean enabled) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->setTrackingEnvironmentEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->setTrackingEnvironmentEnabled(Z)V");
            safedk_MyTargetView_setTrackingEnvironmentEnabled_6b17e87251e8fb1a49a699914fb30d27(enabled);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->setTrackingEnvironmentEnabled(Z)V");
        }
    }

    public final void setTrackingLocationEnabled(boolean enabled) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->setTrackingLocationEnabled(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->setTrackingLocationEnabled(Z)V");
            safedk_MyTargetView_setTrackingLocationEnabled_035b34b64aafa25f66131f9b4d5ad5d1(enabled);
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->setTrackingLocationEnabled(Z)V");
        }
    }

    public final void start() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->start()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->start()V");
            safedk_MyTargetView_start_db47b26aa095437bd19761236428a5f7();
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->start()V");
        }
    }

    public final void stop() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;->stop()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ads/MyTargetView;->stop()V");
            safedk_MyTargetView_stop_69d94a9ceeca5d32f0e82f71a63c909a();
            startTimeStats.stopMeasure("Lcom/my/target/ads/MyTargetView;->stop()V");
        }
    }

    public static void safedk_MyTargetView_setDebugMode_6762342338fe6bc204f221ac37192e32(boolean p0) {
        g.enabled = p0;
        if (p0) {
            g.a("Debug mode enabled");
        }
    }

    @Nullable
    public MyTargetViewListener safedk_MyTargetView_getListener_1043d2c62982b48224ef1affa5fb2a74() {
        return this.listener;
    }

    public void safedk_MyTargetView_setListener_a61af995fcad5827eb757efc3ef37822(MyTargetViewListener p0) {
        this.listener = p0;
    }

    public boolean safedk_MyTargetView_isTrackingEnvironmentEnabled_172a355e1f47efc5da45f241a4bbbbca() {
        return this.trackingEnvironmentEnabled;
    }

    public void safedk_MyTargetView_setTrackingEnvironmentEnabled_6b17e87251e8fb1a49a699914fb30d27(boolean p0) {
        this.trackingEnvironmentEnabled = p0;
        if (this.adConfig != null) {
            this.adConfig.setTrackingEnvironmentEnabled(p0);
        }
    }

    public void safedk_MyTargetView_setTrackingLocationEnabled_035b34b64aafa25f66131f9b4d5ad5d1(boolean p0) {
        this.trackingLocationEnabled = p0;
        if (this.adConfig != null) {
            this.adConfig.setTrackingLocationEnabled(p0);
        }
    }

    public boolean safedk_MyTargetView_isTrackingLocationEnabled_713c6a2c828bd7d8ac66e8b4186d90ee() {
        return this.trackingLocationEnabled;
    }

    @Nullable
    public CustomParams safedk_MyTargetView_getCustomParams_77bc687069cf0d1df1d687183ba089a3() {
        if (this.adConfig != null) {
            return this.adConfig.getCustomParams();
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MyTargetView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.trackingEnvironmentEnabled = true;
        this.trackingLocationEnabled = true;
        g.c("MyTargetView created. Version: 5.1.0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MyTargetView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            return;
        }
        super(p1, p2);
        this.trackingEnvironmentEnabled = true;
        this.trackingLocationEnabled = true;
        g.c("MyTargetView created. Version: 5.1.0");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MyTargetView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/ads/MyTargetView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.trackingEnvironmentEnabled = true;
        this.trackingLocationEnabled = true;
        g.c("MyTargetView created. Version: 5.1.0");
    }

    public void safedk_MyTargetView_init_7958efb3d13dd4579f752d10720afdcf(int p0) {
        init(p0, true);
    }

    public void safedk_MyTargetView_init_6072ac6a82974befebc56222b03c727f(int p0, boolean p1) {
        init(p0, 0, p1);
    }

    public void safedk_MyTargetView_init_7db09386a7bfa749cbb5335d7f608837(int p0, int p1) {
        init(p0, p1, true);
    }

    public void safedk_MyTargetView_init_1e0a4f16058d00a303a02f6b82d75a88(int p0, int p1, boolean p2) {
        if (this.adConfig == null) {
            String str = b.a.f;
            if (p1 == 1) {
                str = b.a.g;
            } else if (p1 == 2) {
                str = b.a.h;
            }
            this.adConfig = b.newConfig(p0, str);
            this.adConfig.setTrackingEnvironmentEnabled(this.trackingEnvironmentEnabled);
            this.adConfig.setTrackingLocationEnabled(this.trackingLocationEnabled);
            this.adConfig.setRefreshAd(p2);
            g.a("MyTargetView initialized");
        }
    }

    public void safedk_MyTargetView_load_8860e2dda7437d547291bbe2d64fa677() {
        if (this.adConfig != null) {
            db.newFactory(this.adConfig).a(new db.a() { // from class: com.my.target.ads.MyTargetView.1
                @Override // com.my.target.c.b
                /* JADX INFO: renamed from: onResult, reason: merged with bridge method [inline-methods] */
                public void b(@Nullable dh result, @Nullable String error) {
                    MyTargetView.access$000(MyTargetView.this, result, error);
                }
            }).a(getContext());
        } else {
            g.a("MyTargetView not initialized");
        }
    }

    public void safedk_MyTargetView_start_db47b26aa095437bd19761236428a5f7() {
        if (this.engine != null) {
            this.engine.start();
        }
    }

    public void safedk_MyTargetView_stop_69d94a9ceeca5d32f0e82f71a63c909a() {
        if (this.engine != null) {
            this.engine.stop();
        }
    }

    public void safedk_MyTargetView_pause_79579dd138ab12024513fa85b0dbd542() {
        if (this.engine != null) {
            this.engine.pause();
        }
    }

    public void safedk_MyTargetView_resume_86ea96e07eed442e77ccd78ae90d2d28() {
        if (this.engine != null) {
            this.engine.resume();
        }
    }

    public void safedk_MyTargetView_destroy_62bcb039b51c0ed8e9dd3f40572d9bfd() {
        if (this.engine != null) {
            this.engine.destroy();
            this.engine = null;
        }
        this.listener = null;
    }

    private void safedk_MyTargetView_handleResult_eb1b95a2b0c8b7494e9ec6ea9fcc90b2(dh p0, String p1) {
        if (this.listener != null) {
            if (p0 == null) {
                MyTargetViewListener myTargetViewListener = this.listener;
                if (p1 == null) {
                    p1 = "no ad";
                }
                myTargetViewListener.onNoAd(p1, this);
                return;
            }
            if (this.adConfig != null) {
                this.engine = com.my.target.core.engines.b.a(this, this.adConfig);
                this.engine.a(p0);
            } else {
                this.listener.onNoAd("no ad", this);
            }
        }
    }
}
