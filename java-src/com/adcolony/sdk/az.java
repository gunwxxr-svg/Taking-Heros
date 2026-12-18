package com.adcolony.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class az extends FrameLayout {
    public static final int ADCOLONY_IAP_ENGAGEMENT_END_CARD = 0;
    public static final int ADCOLONY_IAP_ENGAGEMENT_OVERLAY = 1;
    float a;
    int b;
    private c c;
    private c d;
    private e e;
    private String f;
    private String g;
    private boolean h;
    private boolean i;
    private boolean j;
    private boolean k;
    private ImageView l;
    private String m;
    private String n;
    private String o;
    private String p;
    private ExecutorService q;

    /* JADX WARN: Illegal instructions before constructor call */
    az(Context context, af afVar, e eVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, afVar, eVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V");
    }

    static /* synthetic */ String a(az azVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->a(Lcom/adcolony/sdk/az;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->a(Lcom/adcolony/sdk/az;)Ljava/lang/String;");
        String strSafedk_az_a_fb6b44e4fe7f59e756112db9f1bcb748 = safedk_az_a_fb6b44e4fe7f59e756112db9f1bcb748(azVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->a(Lcom/adcolony/sdk/az;)Ljava/lang/String;");
        return strSafedk_az_a_fb6b44e4fe7f59e756112db9f1bcb748;
    }

    static /* synthetic */ boolean a(az azVar, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->a(Lcom/adcolony/sdk/az;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->a(Lcom/adcolony/sdk/az;Z)Z");
        boolean zSafedk_az_a_d7f06e790f2f70621df59f625a3727bb = safedk_az_a_d7f06e790f2f70621df59f625a3727bb(azVar, z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->a(Lcom/adcolony/sdk/az;Z)Z");
        return zSafedk_az_a_d7f06e790f2f70621df59f625a3727bb;
    }

    static /* synthetic */ boolean b(az azVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->b(Lcom/adcolony/sdk/az;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->b(Lcom/adcolony/sdk/az;)Z");
        boolean zSafedk_az_b_b120ccf65fb21117167ba5d71a470f44 = safedk_az_b_b120ccf65fb21117167ba5d71a470f44(azVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->b(Lcom/adcolony/sdk/az;)Z");
        return zSafedk_az_b_b120ccf65fb21117167ba5d71a470f44;
    }

    static /* synthetic */ boolean b(az azVar, boolean z) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->b(Lcom/adcolony/sdk/az;Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->b(Lcom/adcolony/sdk/az;Z)Z");
        boolean zSafedk_az_b_64753a190515cd126ef3318be9561726 = safedk_az_b_64753a190515cd126ef3318be9561726(azVar, z);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->b(Lcom/adcolony/sdk/az;Z)Z");
        return zSafedk_az_b_64753a190515cd126ef3318be9561726;
    }

    static /* synthetic */ c c(az azVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->c(Lcom/adcolony/sdk/az;)Lcom/adcolony/sdk/c;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (c) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->c(Lcom/adcolony/sdk/az;)Lcom/adcolony/sdk/c;");
        c cVarSafedk_az_c_be9ee5106a7736591363c812667879f5 = safedk_az_c_be9ee5106a7736591363c812667879f5(azVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->c(Lcom/adcolony/sdk/az;)Lcom/adcolony/sdk/c;");
        return cVarSafedk_az_c_be9ee5106a7736591363c812667879f5;
    }

    private void d() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->d()V");
            safedk_az_d_e41f44ff7a6d0c4a9395354242c52694();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->d()V");
        }
    }

    static /* synthetic */ boolean d(az azVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->d(Lcom/adcolony/sdk/az;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->d(Lcom/adcolony/sdk/az;)Z");
        boolean zSafedk_az_d_612208c052a57bf29b1b96b697fa2876 = safedk_az_d_612208c052a57bf29b1b96b697fa2876(azVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->d(Lcom/adcolony/sdk/az;)Z");
        return zSafedk_az_d_612208c052a57bf29b1b96b697fa2876;
    }

    static /* synthetic */ boolean e(az azVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->e(Lcom/adcolony/sdk/az;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->e(Lcom/adcolony/sdk/az;)Z");
        boolean zSafedk_az_e_008f567933483cf2e36dfbf9cb9ade66 = safedk_az_e_008f567933483cf2e36dfbf9cb9ade66(azVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->e(Lcom/adcolony/sdk/az;)Z");
        return zSafedk_az_e_008f567933483cf2e36dfbf9cb9ade66;
    }

    static /* synthetic */ boolean f(az azVar) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->f(Lcom/adcolony/sdk/az;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->f(Lcom/adcolony/sdk/az;)Z");
        boolean zSafedk_az_f_e80d0ddf728df94effa17e939ec5a06e = safedk_az_f_e80d0ddf728df94effa17e939ec5a06e(azVar);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->f(Lcom/adcolony/sdk/az;)Z");
        return zSafedk_az_f_e80d0ddf728df94effa17e939ec5a06e;
    }

    boolean a() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->a()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->a()Z");
        boolean zSafedk_az_a_4330c286ad89a5f8557cdf715969139e = safedk_az_a_4330c286ad89a5f8557cdf715969139e();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->a()Z");
        return zSafedk_az_a_4330c286ad89a5f8557cdf715969139e;
    }

    boolean b() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->b()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->b()Z");
        boolean zSafedk_az_b_05128160a822074f671584b8785511e2 = safedk_az_b_05128160a822074f671584b8785511e2();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->b()Z");
        return zSafedk_az_b_05128160a822074f671584b8785511e2;
    }

    boolean c() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->c()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->c()Z");
        boolean zSafedk_az_c_cb525f3e41dc6e5aec22db01ec4257dd = safedk_az_c_cb525f3e41dc6e5aec22db01ec4257dd();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->c()Z");
        return zSafedk_az_c_cb525f3e41dc6e5aec22db01ec4257dd;
    }

    public boolean destroy() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->destroy()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->destroy()Z");
        boolean zSafedk_az_destroy_ef60a8c5817f4e6b9d327365ac7d8feb = safedk_az_destroy_ef60a8c5817f4e6b9d327365ac7d8feb();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->destroy()Z");
        return zSafedk_az_destroy_ef60a8c5817f4e6b9d327365ac7d8feb;
    }

    String getAdSessionId() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getAdSessionId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getAdSessionId()Ljava/lang/String;");
        String strSafedk_az_getAdSessionId_2cf762dcd84ce836f63d500e46795df8 = safedk_az_getAdSessionId_2cf762dcd84ce836f63d500e46795df8();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getAdSessionId()Ljava/lang/String;");
        return strSafedk_az_getAdSessionId_2cf762dcd84ce836f63d500e46795df8;
    }

    String getAdvertiserName() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getAdvertiserName()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getAdvertiserName()Ljava/lang/String;");
        String strSafedk_az_getAdvertiserName_651c2d053f09a44e2c692fba10f6c860 = safedk_az_getAdvertiserName_651c2d053f09a44e2c692fba10f6c860();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getAdvertiserName()Ljava/lang/String;");
        return strSafedk_az_getAdvertiserName_651c2d053f09a44e2c692fba10f6c860;
    }

    c getContainer() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getContainer()Lcom/adcolony/sdk/c;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (c) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getContainer()Lcom/adcolony/sdk/c;");
        c cVarSafedk_az_getContainer_864ab322ec0c628047c8de680b0c5a02 = safedk_az_getContainer_864ab322ec0c628047c8de680b0c5a02();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getContainer()Lcom/adcolony/sdk/c;");
        return cVarSafedk_az_getContainer_864ab322ec0c628047c8de680b0c5a02;
    }

    String getDescription() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getDescription()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getDescription()Ljava/lang/String;");
        String strSafedk_az_getDescription_728a9525fc297bdd75bb051e3787c814 = safedk_az_getDescription_728a9525fc297bdd75bb051e3787c814();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getDescription()Ljava/lang/String;");
        return strSafedk_az_getDescription_728a9525fc297bdd75bb051e3787c814;
    }

    c getExpandedContainer() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getExpandedContainer()Lcom/adcolony/sdk/c;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (c) DexBridge.generateEmptyObject("Lcom/adcolony/sdk/c;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getExpandedContainer()Lcom/adcolony/sdk/c;");
        c cVarSafedk_az_getExpandedContainer_aeddf737d70002572cfbf35f050861ae = safedk_az_getExpandedContainer_aeddf737d70002572cfbf35f050861ae();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getExpandedContainer()Lcom/adcolony/sdk/c;");
        return cVarSafedk_az_getExpandedContainer_aeddf737d70002572cfbf35f050861ae;
    }

    ImageView getIcon() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getIcon()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getIcon()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_az_getIcon_4df258e03de1635c74146649c774fa82 = safedk_az_getIcon_4df258e03de1635c74146649c774fa82();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getIcon()Landroid/widget/ImageView;");
        return imageViewSafedk_az_getIcon_4df258e03de1635c74146649c774fa82;
    }

    e getListener() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getListener()Lcom/adcolony/sdk/e;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getListener()Lcom/adcolony/sdk/e;");
        e eVarSafedk_az_getListener_b1bbcbb01acfecb5ea0043fd93b1e994 = safedk_az_getListener_b1bbcbb01acfecb5ea0043fd93b1e994();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getListener()Lcom/adcolony/sdk/e;");
        return eVarSafedk_az_getListener_b1bbcbb01acfecb5ea0043fd93b1e994;
    }

    String getTitle() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getTitle()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getTitle()Ljava/lang/String;");
        String strSafedk_az_getTitle_d87bc834296a9cfbf894191403d7dea7 = safedk_az_getTitle_d87bc834296a9cfbf894191403d7dea7();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getTitle()Ljava/lang/String;");
        return strSafedk_az_getTitle_d87bc834296a9cfbf894191403d7dea7;
    }

    public String getZoneID() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->getZoneID()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->getZoneID()Ljava/lang/String;");
        String strSafedk_az_getZoneID_e6a41d5f34a88b79e81f9848356d5129 = safedk_az_getZoneID_e6a41d5f34a88b79e81f9848356d5129();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->getZoneID()Ljava/lang/String;");
        return strSafedk_az_getZoneID_e6a41d5f34a88b79e81f9848356d5129;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean pause() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->pause()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->pause()Z");
        boolean zSafedk_az_pause_bf2980e808c193c36127ad7660c15ebd = safedk_az_pause_bf2980e808c193c36127ad7660c15ebd();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->pause()Z");
        return zSafedk_az_pause_bf2980e808c193c36127ad7660c15ebd;
    }

    public boolean resume() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->resume()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->resume()Z");
        boolean zSafedk_az_resume_1d44993f6c84befaea92ae62cd673ca0 = safedk_az_resume_1d44993f6c84befaea92ae62cd673ca0();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->resume()Z");
        return zSafedk_az_resume_1d44993f6c84befaea92ae62cd673ca0;
    }

    void setAdvertiserName(String advertiserName) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setAdvertiserName(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setAdvertiserName(Ljava/lang/String;)V");
            safedk_az_setAdvertiserName_2e03af2917b69b17958dc0f8d2bcbefe(advertiserName);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setAdvertiserName(Ljava/lang/String;)V");
        }
    }

    void setDescription(String description) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setDescription(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setDescription(Ljava/lang/String;)V");
            safedk_az_setDescription_dca5ff0df17efb76db19a83618d91879(description);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setDescription(Ljava/lang/String;)V");
        }
    }

    void setExpandedContainer(c expandedContainer) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setExpandedContainer(Lcom/adcolony/sdk/c;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setExpandedContainer(Lcom/adcolony/sdk/c;)V");
            safedk_az_setExpandedContainer_6456a3d2d9c98d56e3d2cc81a9504add(expandedContainer);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setExpandedContainer(Lcom/adcolony/sdk/c;)V");
        }
    }

    void setImageFilepath(String imageFilepath) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setImageFilepath(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setImageFilepath(Ljava/lang/String;)V");
            safedk_az_setImageFilepath_dff61081848a9712039b6309c1de390d(imageFilepath);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setImageFilepath(Ljava/lang/String;)V");
        }
    }

    public boolean setMuted(boolean muted) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setMuted(Z)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setMuted(Z)Z");
        boolean zSafedk_az_setMuted_a3aff6447dc07cca25479189d92b5c97 = safedk_az_setMuted_a3aff6447dc07cca25479189d92b5c97(muted);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setMuted(Z)Z");
        return zSafedk_az_setMuted_a3aff6447dc07cca25479189d92b5c97;
    }

    void setNative(boolean isNative) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setNative(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setNative(Z)V");
            safedk_az_setNative_a2d6128618e2992757efb68399aa3b10(isNative);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setNative(Z)V");
        }
    }

    void setTitle(String title) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setTitle(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setTitle(Ljava/lang/String;)V");
            safedk_az_setTitle_e2c1fef788b35d3131c5f49360f7d232(title);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setTitle(Ljava/lang/String;)V");
        }
    }

    public boolean setVolume(float volume) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;->setVolume(F)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/az;->setVolume(F)Z");
        boolean zSafedk_az_setVolume_20afa486f6f6be751d6b25ea104e9e89 = safedk_az_setVolume_20afa486f6f6be751d6b25ea104e9e89(volume);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/az;->setVolume(F)Z");
        return zSafedk_az_setVolume_20afa486f6f6be751d6b25ea104e9e89;
    }

    static boolean safedk_az_a_d7f06e790f2f70621df59f625a3727bb(az p0, boolean p1) {
        p0.k = p1;
        return p1;
    }

    static String safedk_az_a_fb6b44e4fe7f59e756112db9f1bcb748(az p0) {
        return p0.f;
    }

    static boolean safedk_az_b_64753a190515cd126ef3318be9561726(az p0, boolean p1) {
        p0.h = p1;
        return p1;
    }

    static boolean safedk_az_b_b120ccf65fb21117167ba5d71a470f44(az p0) {
        return p0.i;
    }

    static c safedk_az_c_be9ee5106a7736591363c812667879f5(az p0) {
        return p0.c;
    }

    static boolean safedk_az_d_612208c052a57bf29b1b96b697fa2876(az p0) {
        return p0.k;
    }

    static boolean safedk_az_e_008f567933483cf2e36dfbf9cb9ade66(az p0) {
        return p0.h;
    }

    static boolean safedk_az_f_e80d0ddf728df94effa17e939ec5a06e(az p0) {
        return p0.j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private az(Context p1, af p2, e p3, StartTimeStats p4) {
        super(p1);
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/az;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/az;-><init>(Landroid/content/Context;Lcom/adcolony/sdk/af;Lcom/adcolony/sdk/e;)V")) {
            return;
        }
        super(p1);
        this.m = "";
        this.n = "";
        this.o = "";
        this.p = "";
        this.a = 1.0f;
        this.b = 2;
        this.q = Executors.newSingleThreadExecutor();
        this.e = p3;
        this.p = p3.a;
        this.f = y.b(p2.c(), "id");
        new aa.a().a("Retrieving container tied to ad session id: ").a(this.f).a(aa.b);
        this.c = a.a().m().b().get(this.f);
        setLayoutParams(new FrameLayout.LayoutParams(this.c.q(), this.c.p()));
        c cVar = this.c;
        if (cVar != null) {
            addView(cVar);
        }
        d();
    }

    public boolean safedk_az_destroy_ef60a8c5817f4e6b9d327365ac7d8feb() {
        if (this.i) {
            new aa.a().a("Ignoring subsequent call to destroy()").a(aa.e);
            return false;
        }
        if (!a.b()) {
            return false;
        }
        l lVarA = a.a();
        this.i = true;
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.f);
        af afVar = this.j ? new af("AdSession.on_native_ad_view_destroyed", this.c.c(), jSONObjectA) : new af("AdSession.on_ad_view_destroyed", this.c.c(), jSONObjectA);
        if (lVarA.y()) {
            lVarA.c(afVar);
        } else {
            afVar.b();
        }
        return true;
    }

    boolean safedk_az_a_4330c286ad89a5f8557cdf715969139e() {
        d dVarM = a.a().m();
        dVarM.a(this.c);
        if (this.d != null) {
            dVarM.a(this.d);
        }
        f fVarRemove = dVarM.g().remove(this.f);
        if (fVarRemove != null) {
            for (MediaPlayer mediaPlayer : fVarRemove.c().c().values()) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
            fVarRemove.d().a().autoPause();
            fVarRemove.d().a().release();
        }
        dVarM.f().remove(this.f);
        this.c = null;
        this.e = null;
        removeAllViews();
        this.q.shutdown();
        return true;
    }

    public boolean safedk_az_setVolume_20afa486f6f6be751d6b25ea104e9e89(float p0) {
        if (p0 < 0.0d || p0 > 1.0d) {
            return false;
        }
        if (this.i) {
            new aa.a().a("Ignoring call to setVolume as view has been destroyed.").a(aa.e);
            return false;
        }
        if (p0 > 0.0d) {
            this.a = p0;
        }
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.f);
        y.a(jSONObjectA, "volume", p0);
        new af(this.j ? "AdSession.on_native_ad_view_set_volume" : "AdSession.on_ad_view_destroyed", this.c.c(), jSONObjectA).b();
        return true;
    }

    public boolean safedk_az_setMuted_a3aff6447dc07cca25479189d92b5c97(boolean p0) {
        if (this.i) {
            new aa.a().a("Ignoring call to setMuted() as view has been destroyed").a(aa.e);
            return false;
        }
        if (p0) {
            return setVolume(0.0f);
        }
        return setVolume(this.a);
    }

    public String safedk_az_getZoneID_e6a41d5f34a88b79e81f9848356d5129() {
        if (!this.i) {
            return this.p;
        }
        new aa.a().a("Ignoring call to getZoneID() as view has been destroyed").a(aa.e);
        return "";
    }

    public boolean safedk_az_pause_bf2980e808c193c36127ad7660c15ebd() {
        if (this.i) {
            new aa.a().a("Ignoring call to pause() as view has been destroyed").a(aa.e);
            return false;
        }
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.f);
        new af("AdSession.on_manual_pause", this.c.c(), jSONObjectA).b();
        return true;
    }

    public boolean safedk_az_resume_1d44993f6c84befaea92ae62cd673ca0() {
        if (this.i) {
            new aa.a().a("Ignoring call to resume() as view has been destroyed").a(aa.e);
            return false;
        }
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.f);
        new af("AdSession.on_manual_resume", this.c.c(), jSONObjectA).b();
        return true;
    }

    boolean safedk_az_b_05128160a822074f671584b8785511e2() {
        Activity activityC;
        if (this.g.equals("") || (activityC = a.c()) == null) {
            return false;
        }
        this.l = new ImageView(activityC);
        this.l.setImageBitmap(BitmapFactory.decodeFile(this.g));
        return true;
    }

    private void safedk_az_d_e41f44ff7a6d0c4a9395354242c52694() {
        try {
            this.q.submit(new Runnable() { // from class: com.adcolony.sdk.az.1
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObjectA = y.a();
                    y.a(jSONObjectA, "id", az.a(az.this));
                    while (!az.b(az.this)) {
                        Rect rect = new Rect();
                        Rect rect2 = new Rect();
                        az.this.getLocalVisibleRect(rect);
                        az.this.getGlobalVisibleRect(rect2);
                        ViewParent parent = az.this.getParent();
                        if (parent != null) {
                            parent.getChildVisibleRect(az.this, rect2, null);
                        }
                        boolean z = rect.bottom - rect.top > az.c(az.this).p() / 2;
                        boolean z2 = (rect2.bottom - rect2.top < az.c(az.this).p() / 2 || rect2.bottom - rect2.top >= az.c(az.this).p()) && az.d(az.this);
                        boolean z3 = rect.bottom > az.c(az.this).p() || rect.bottom < 0 || rect.top < 0 || rect2.top <= 0;
                        if (!z3 && !z2 && z && !az.e(az.this)) {
                            az.a(az.this, true);
                            az.b(az.this, true);
                            new af(az.f(az.this) ? "AdSession.on_native_ad_view_visible" : "AdSession.on_ad_view_visible", az.c(az.this).c(), jSONObjectA).b();
                        } else if ((!z || (z && z3)) && az.e(az.this)) {
                            az.b(az.this, false);
                            new af(az.f(az.this) ? "AdSession.on_native_ad_view_hidden" : "AdSession.on_ad_view_hidden", az.c(az.this).c(), jSONObjectA).b();
                            new aa.a().a("AdColonyAdView has been hidden.").a(aa.d);
                        }
                        try {
                            Thread.sleep(50L);
                        } catch (InterruptedException e) {
                        }
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            JSONObject jSONObjectA = y.a();
            y.a(jSONObjectA, "id", this.f);
            new af("AdSession.on_error", this.c.c(), jSONObjectA).b();
        }
    }

    void safedk_az_setNative_a2d6128618e2992757efb68399aa3b10(boolean p0) {
        this.j = p0;
    }

    void safedk_az_setAdvertiserName_2e03af2917b69b17958dc0f8d2bcbefe(String p0) {
        this.m = p0;
    }

    void safedk_az_setTitle_e2c1fef788b35d3131c5f49360f7d232(String p0) {
        this.n = p0;
    }

    void safedk_az_setDescription_dca5ff0df17efb76db19a83618d91879(String p0) {
        this.o = p0;
    }

    void safedk_az_setImageFilepath_dff61081848a9712039b6309c1de390d(String p0) {
        this.g = p0;
    }

    void safedk_az_setExpandedContainer_6456a3d2d9c98d56e3d2cc81a9504add(c p0) {
        this.d = p0;
    }

    boolean safedk_az_c_cb525f3e41dc6e5aec22db01ec4257dd() {
        return this.i;
    }

    String safedk_az_getAdSessionId_2cf762dcd84ce836f63d500e46795df8() {
        return this.f;
    }

    c safedk_az_getContainer_864ab322ec0c628047c8de680b0c5a02() {
        return this.c;
    }

    c safedk_az_getExpandedContainer_aeddf737d70002572cfbf35f050861ae() {
        return this.d;
    }

    String safedk_az_getAdvertiserName_651c2d053f09a44e2c692fba10f6c860() {
        return this.m;
    }

    ImageView safedk_az_getIcon_4df258e03de1635c74146649c774fa82() {
        return this.l;
    }

    String safedk_az_getTitle_d87bc834296a9cfbf894191403d7dea7() {
        return this.n;
    }

    String safedk_az_getDescription_728a9525fc297bdd75bb051e3787c814() {
        return this.o;
    }

    e safedk_az_getListener_b1bbcbb01acfecb5ea0043fd93b1e994() {
        return this.e;
    }
}
