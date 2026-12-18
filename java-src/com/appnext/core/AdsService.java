package com.appnext.core;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.ResultReceiver;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextCameraBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TapjoyConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class AdsService extends IntentService {
    public static final int ADD_PACK = 8348;
    public static final int START_APP = 8346;
    private static HashMap<String, p> kP;
    private Runnable kQ;
    private Handler mHandler;
    Messenger mMessenger;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AdsService;-><clinit>()V");
            safedk_AdsService_clinit_75f5d61fa014008b5b12a3285c5b2f96();
            startTimeStats.stopMeasure("Lcom/appnext/core/AdsService;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AdsService() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/core/AdsService;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static Parcelable safedk_Intent_getParcelableExtra_509b19c7b554390334d8d17628c13731(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;");
        return p0 == null ? (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;") : p0.getParcelableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.IntentService, android.app.Service
    public IBinder onBind(Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onBind(intent);
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AdsService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_AdsService_onBind_098944e69c4d9b19924fc9ba5d17ff64 = safedk_AdsService_onBind_098944e69c4d9b19924fc9ba5d17ff64(intent);
        startTimeStats.stopMeasure("Lcom/appnext/core/AdsService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_AdsService_onBind_098944e69c4d9b19924fc9ba5d17ff64;
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AdsService;->onDestroy()V");
        safedk_AdsService_onDestroy_214c6ab074c166615ad6c36f9605691c();
        startTimeStats.stopMeasure("Lcom/appnext/core/AdsService;->onDestroy()V");
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;->onHandleIntent(Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            stopSelf();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AdsService;->onHandleIntent(Landroid/content/Intent;)V");
        safedk_AdsService_onHandleIntent_95d72827a75805505bf106ec90e0c459(intent);
        startTimeStats.stopMeasure("Lcom/appnext/core/AdsService;->onHandleIntent(Landroid/content/Intent;)V");
    }

    @Override // android.app.IntentService, android.app.Service
    public void onStart(Intent intent, int i) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;->onStart(Landroid/content/Intent;I)V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onStart(intent, i);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AdsService;->onStart(Landroid/content/Intent;I)V");
        safedk_AdsService_onStart_0d4cc20d0ffa6ea4568a95dcee870c6e(intent, i);
        startTimeStats.stopMeasure("Lcom/appnext/core/AdsService;->onStart(Landroid/content/Intent;I)V");
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;->onUnbind(Landroid/content/Intent;)Z");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/core/AdsService;->onUnbind(Landroid/content/Intent;)Z");
        boolean zSafedk_AdsService_onUnbind_3e100a2f872410cc12a944bf54808452 = safedk_AdsService_onUnbind_3e100a2f872410cc12a944bf54808452(intent);
        startTimeStats.stopMeasure("Lcom/appnext/core/AdsService;->onUnbind(Landroid/content/Intent;)Z");
        return zSafedk_AdsService_onUnbind_3e100a2f872410cc12a944bf54808452;
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            switch (message.what) {
                case AdsService.ADD_PACK /* 8348 */:
                    Bundle data = message.getData();
                    AdsService.this.addPack(data.getString("package"), data, (ResultReceiver) data.getParcelable("receiver"));
                    g.X("Package added: " + data.getString("package"));
                    break;
                default:
                    super.handleMessage(message);
                    break;
            }
        }
    }

    static void safedk_AdsService_clinit_75f5d61fa014008b5b12a3285c5b2f96() {
        kP = new HashMap<>();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AdsService(StartTimeStats p1) {
        super("AdsService");
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/core/AdsService;-><init>()V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/core/AdsService;-><init>()V")) {
            return;
        }
        super("AdsService");
        this.mMessenger = new Messenger(new a());
        this.kQ = new Runnable() { // from class: com.appnext.core.AdsService.1
            public static void safedk_AdsService_startActivity_b4fb96c6e8c94b4300d26b8ce37c103a(Context p0, Intent p2) {
                Logger.d("SafeDK-Special|SafeDK: Call> Lcom/appnext/core/AdsService;->startActivity(Landroid/content/Intent;)V");
                if (p2 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p2, "com.appnext");
                AppNextCameraBridge.activityStartActivity(p0, p2);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    for (Map.Entry entry : AdsService.kP.entrySet()) {
                        p pVar = (p) entry.getValue();
                        if (AdsService.this.aI(pVar.bj)) {
                            new Bundle().putAll(pVar.mm);
                            AdsService.this.a(pVar);
                            AdsService.kP.remove(entry.getKey());
                            safedk_AdsService_startActivity_b4fb96c6e8c94b4300d26b8ce37c103a(AdsService.this, AdsService.this.getPackageManager().getLaunchIntentForPackage(pVar.bj));
                        }
                    }
                    if (AdsService.this.mHandler != null) {
                        if (AdsService.kP.entrySet().size() > 0) {
                            AdsService.this.mHandler.postDelayed(AdsService.this.kQ, 10000L);
                            return;
                        }
                        AdsService.this.mHandler.removeCallbacksAndMessages(null);
                        AdsService.this.mHandler = null;
                        AdsService.this.stopSelf();
                        return;
                    }
                    AdsService.this.stopSelf();
                } catch (Throwable th) {
                    AdsService.this.stopSelf();
                }
            }
        };
    }

    public void safedk_AdsService_onStart_0d4cc20d0ffa6ea4568a95dcee870c6e(Intent p0, int p1) {
        super.onStart(p0, p1);
    }

    public void safedk_AdsService_onDestroy_214c6ab074c166615ad6c36f9605691c() {
        super.onDestroy();
        kP.clear();
        if (this.mHandler != null) {
            this.mHandler.removeCallbacksAndMessages(null);
        }
        this.mHandler = null;
    }

    protected void safedk_AdsService_onHandleIntent_95d72827a75805505bf106ec90e0c459(Intent p0) {
        if (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p0, "added_info", 0) == 8348) {
            addPack(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p0, "package"), safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p0), (ResultReceiver) safedk_Intent_getParcelableExtra_509b19c7b554390334d8d17628c13731(p0, "receiver"));
            g.X("Package added: " + safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p0, "package"));
        }
    }

    public void addPack(String str, Bundle bundle, ResultReceiver resultReceiver) {
        if (kP == null) {
            kP = new HashMap<>();
        }
        if (kP.containsKey(str)) {
            a(str, bundle, resultReceiver);
            return;
        }
        p pVar = new p();
        pVar.bj = str;
        pVar.mm = bundle;
        kP.put(str, pVar);
        if (this.mHandler == null) {
            this.mHandler = new Handler();
            this.mHandler.postDelayed(this.kQ, 10000L);
        }
    }

    private void a(String str, Bundle bundle, ResultReceiver resultReceiver) {
        p pVar = kP.get(str);
        if (pVar == null) {
            addPack(str, bundle, resultReceiver);
        } else {
            pVar.mm = bundle;
            kP.put(str, pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aI(String str) {
        try {
            getPackageManager().getPackageInfo(str, 128);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    protected synchronized void a(p pVar) {
        HashMap map = new HashMap();
        map.put(TapjoyConstants.TJC_GUID, pVar.mm.getString(TapjoyConstants.TJC_GUID));
        map.put("zone", pVar.mm.getString("zone") == null ? "" : pVar.mm.getString("zone"));
        map.put("adsID", g.u(this));
        map.put("isApk", "0");
        map.put("bannerid", pVar.mm.getString("bannerid"));
        map.put("placementid", pVar.mm.getString("placementid"));
        map.put("vid", pVar.mm.getString("vid"));
        map.put("tid", pVar.mm.getString("tid", ""));
        map.put("osid", Constants.ErrorCodes.GET_APPS_INSTALL_TIME);
        map.put("auid", pVar.mm.getString("auid", ""));
        String installerPackageName = getPackageManager().getInstallerPackageName(pVar.bj);
        if (installerPackageName == null) {
            installerPackageName = "";
        }
        map.put(TapjoyConstants.TJC_INSTALLER, installerPackageName);
        try {
            g.a("https://admin.appnext.com/AdminService.asmx/SetOpenV1", (HashMap<String, String>) map);
        } catch (IOException e) {
        }
    }

    public IBinder safedk_AdsService_onBind_098944e69c4d9b19924fc9ba5d17ff64(Intent p0) {
        return this.mMessenger.getBinder();
    }

    public boolean safedk_AdsService_onUnbind_3e100a2f872410cc12a944bf54808452(Intent p0) {
        return false;
    }
}
