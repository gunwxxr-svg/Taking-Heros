package com.appnext.base.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.annotation.Nullable;
import com.appnext.base.b;
import com.appnext.base.b.d;
import com.appnext.base.b.e;
import com.appnext.base.b.k;
import com.appnext.base.b.l;
import com.appnext.base.receivers.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public class ReceiverService extends Service {
    private static final String iT = "com.appnext.base.receivers.imp";
    private List<c> iU;

    /* JADX WARN: Illegal instructions before constructor call */
    public ReceiverService() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/ReceiverService;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/appnext/base/services/ReceiverService;-><init>()V");
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/ReceiverService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            stopSelf();
            return (IBinder) DexBridge.generateEmptyObject("Landroid/os/IBinder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/services/ReceiverService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        IBinder iBinderSafedk_ReceiverService_onBind_160a9c4b3dcadbd8651a8c40c3fa6f48 = safedk_ReceiverService_onBind_160a9c4b3dcadbd8651a8c40c3fa6f48(intent);
        startTimeStats.stopMeasure("Lcom/appnext/base/services/ReceiverService;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;");
        return iBinderSafedk_ReceiverService_onBind_160a9c4b3dcadbd8651a8c40c3fa6f48;
    }

    @Override // android.app.Service
    public void onCreate() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/ReceiverService;->onCreate()V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onCreate();
            stopSelf();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/services/ReceiverService;->onCreate()V");
            safedk_ReceiverService_onCreate_0581a9738387305df76fdc671a208f16();
            startTimeStats.stopMeasure("Lcom/appnext/base/services/ReceiverService;->onCreate()V");
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/ReceiverService;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/services/ReceiverService;->onDestroy()V");
        safedk_ReceiverService_onDestroy_75dca8750a9801009a5727d0caf2ca4b();
        startTimeStats.stopMeasure("Lcom/appnext/base/services/ReceiverService;->onDestroy()V");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/ReceiverService;->onStartCommand(Landroid/content/Intent;II)I");
        if (!DexBridge.isSDKEnabled("com.appnext")) {
            super.onStartCommand(intent, i, i2);
            stopSelf();
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/services/ReceiverService;->onStartCommand(Landroid/content/Intent;II)I");
        int iSafedk_ReceiverService_onStartCommand_080b46cef5b97c6103a63614fb587513 = safedk_ReceiverService_onStartCommand_080b46cef5b97c6103a63614fb587513(intent, i, i2);
        startTimeStats.stopMeasure("Lcom/appnext/base/services/ReceiverService;->onStartCommand(Landroid/content/Intent;II)I");
        return iSafedk_ReceiverService_onStartCommand_080b46cef5b97c6103a63614fb587513;
    }

    private ReceiverService(StartTimeStats p1) {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/services/ReceiverService;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/services/ReceiverService;-><init>()V")) {
        }
    }

    public void safedk_ReceiverService_onCreate_0581a9738387305df76fdc671a208f16() {
        super.onCreate();
        d.init(this);
        cm();
    }

    public void safedk_ReceiverService_onDestroy_75dca8750a9801009a5727d0caf2ca4b() {
        cp();
        super.onDestroy();
    }

    public int safedk_ReceiverService_onStartCommand_080b46cef5b97c6103a63614fb587513(Intent p0, int p1, int p2) {
        super.onStartCommand(p0, p1, p2);
        return 1;
    }

    @Nullable
    public IBinder safedk_ReceiverService_onBind_160a9c4b3dcadbd8651a8c40c3fa6f48(Intent p0) {
        return null;
    }

    private void cm() {
        cn();
        co();
    }

    private void cn() {
        this.iU = new ArrayList();
    }

    private void co() {
        try {
            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.services.ReceiverService.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        List<com.appnext.base.a.b.c> listCz = e.cy().cz();
                        if (listCz != null) {
                            for (com.appnext.base.a.b.c cVar : listCz) {
                                if (cVar != null && com.appnext.base.b.c.jt.equalsIgnoreCase(cVar.bc())) {
                                    String key = cVar.getKey();
                                    if (!k.a(key, com.appnext.base.b.c.jt, cVar)) {
                                        l.k(key, " *** No Permission ***");
                                    } else if (com.appnext.base.b.c.jx.equalsIgnoreCase(cVar.ba())) {
                                        ReceiverService.this.b(cVar);
                                    }
                                }
                            }
                            ReceiverService.this.cq();
                        }
                    } catch (Throwable th) {
                    }
                }
            }));
        } catch (Throwable th) {
            b.a(th);
        }
    }

    private void cp() {
        try {
            Iterator<c> it = this.iU.iterator();
            while (it.hasNext()) {
                it.next().unregister();
            }
            this.iU.clear();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.appnext.base.a.b.c cVar) {
        if (cVar != null) {
            try {
                this.iU.add((c) Class.forName(getOperationClassName(cVar.getKey())).getConstructor(new Class[0]).newInstance(new Object[0]));
            } catch (ClassNotFoundException e) {
            } catch (Throwable th) {
                b.a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cq() {
        ListIterator<c> listIterator = this.iU.listIterator();
        while (listIterator.hasNext()) {
            if (!listIterator.next().register()) {
                listIterator.remove();
            }
        }
    }

    public static String getOperationClassName(String str) {
        return "com.appnext.base.receivers.imp." + str;
    }
}
