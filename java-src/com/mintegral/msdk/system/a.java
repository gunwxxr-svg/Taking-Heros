package com.mintegral.msdk.system;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.MIntegralSDK;
import com.mintegral.msdk.MIntegralUser;
import com.mintegral.msdk.base.controller.authoritycontroller.AuthorityInfoBean;
import com.mintegral.msdk.base.controller.authoritycontroller.CallBackForDeveloper;
import com.mintegral.msdk.base.controller.b;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.out.AdMobClickListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralCameraBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: MIntegralSDKImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements MIntegralSDK {
    public static Map<String, String> a;
    private static final Lock b = null;
    private Application d;
    private Context e;
    private volatile MIntegralSDK.PLUGIN_LOAD_STATUS c = MIntegralSDK.PLUGIN_LOAD_STATUS.INITIAL;
    private boolean f = false;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/system/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/system/a;-><clinit>()V");
            safedk_a_clinit_7655c51ce71611af9aab90a6fd0fb9eb();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/system/a;-><clinit>()V");
        }
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "com.mintegral.msdk");
        MintegralCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static void safedk_a_clinit_7655c51ce71611af9aab90a6fd0fb9eb() {
        b = new ReentrantReadWriteLock().writeLock();
    }

    public final void a(Context context) {
        b.lock();
        try {
            b.a().a(a, context);
            this.c = MIntegralSDK.PLUGIN_LOAD_STATUS.COMPLETED;
        } catch (Exception e) {
            h.c("com.mintegral.msdk", "无法初始化MMSDK", e);
            e.printStackTrace();
        }
        b.unlock();
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void init(Map<String, String> map, Application application) {
        this.d = application;
        a = map;
        a(application);
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final MIntegralSDK.PLUGIN_LOAD_STATUS getStatus() {
        return this.c;
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void preload(Map<String, Object> map) {
        if (this.c == MIntegralSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            b.a().a(map, 0);
        }
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void setAdMobClickListener(AdMobClickListener adMobClickListener) {
        b.a().a(adMobClickListener);
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void reportUser(MIntegralUser mIntegralUser) {
        b.a().a(mIntegralUser);
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void setUserPrivateInfoType(Context context, String str, int i) {
        b(context);
        com.mintegral.msdk.base.controller.authoritycontroller.a.a().a(str, i);
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final AuthorityInfoBean userPrivateInfo(Context context) {
        b(context);
        return com.mintegral.msdk.base.controller.authoritycontroller.a.a().b();
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void showUserPrivateInfoTips(Context context, CallBackForDeveloper callBackForDeveloper) {
        b(context);
        com.mintegral.msdk.base.controller.authoritycontroller.a.a().b = callBackForDeveloper;
        WeakReference weakReference = new WeakReference(context);
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB == null) {
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b();
        }
        int iL = aVarB.l();
        if (iL == 1) {
            Context contextI = com.mintegral.msdk.base.controller.a.d().i();
            if (contextI == null && (weakReference.get() instanceof Context) && weakReference.get() != null) {
                contextI = (Context) weakReference.get();
            }
            try {
                Class.forName("com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity");
                Intent intent = new Intent(contextI, Class.forName("com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity"));
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(contextI, intent);
                return;
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                return;
            }
        }
        if (iL == 0) {
            callBackForDeveloper.onShowPopWindowStatusFaile(MIntegralConstans.AUTHORITY_APP_LOAD_FAILED);
        }
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void preloadFrame(Map<String, Object> map) {
        b.a().a(map, 1);
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void setThirdPartyFeatures(Map<String, Object> map) {
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final Map<String, String> getMTGConfigurationMap(String str, String str2) {
        HashMap map = new HashMap();
        map.put(MIntegralConstans.ID_MINTEGRAL_APPID, str);
        map.put(MIntegralConstans.ID_MINTEGRAL_APPKEY, str2);
        map.put(MIntegralConstans.ID_MINTEGRAL_STARTUPCRASH, "1");
        return map;
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void release() {
        if (this.c == MIntegralSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            b.a();
        }
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void initAsync(Map<String, String> map, Application application) {
        this.d = application;
        a = map;
        a(application);
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void init(Map<String, String> map, Context context) {
        this.e = context;
        a = map;
        a(context);
    }

    @Override // com.mintegral.msdk.MIntegralSDK
    public final void initAsync(Map<String, String> map, Context context) {
        this.e = context;
        a = map;
        a(context);
    }

    private static void b(Context context) {
        if (com.mintegral.msdk.base.controller.a.d().i() == null && context != null) {
            com.mintegral.msdk.base.controller.a.d().a(context);
        }
    }
}
