package com.adcolony.sdk;

import android.app.Activity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AdColonyFilesBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class ADCVMModule implements ai {
    static boolean a;
    int b;
    ExecutorService c;
    private boolean d;
    private JSONArray e = y.b();
    private Runnable f;
    private Runnable g;
    private ADCJSVirtualMachine h;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ADCVMModule;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/ADCVMModule;-><clinit>()V");
            safedk_ADCVMModule_clinit_92f91bdf9b90da93f80666886928f64a();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/ADCVMModule;-><clinit>()V");
        }
    }

    static void safedk_ADCVMModule_clinit_92f91bdf9b90da93f80666886928f64a() {
        a = false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0067  */
    /* JADX WARN: Code duplicated, block: B:19:0x006a  */
    /* JADX WARN: Code duplicated, block: B:21:0x006e A[Catch: IOException -> 0x00f3, Exception -> 0x010d, TryCatch #2 {IOException -> 0x00f3, Exception -> 0x010d, blocks: (B:12:0x0047, B:14:0x004b, B:15:0x0054, B:21:0x006e, B:22:0x0072, B:24:0x007a, B:26:0x007e, B:28:0x008d, B:30:0x0093, B:32:0x0096, B:34:0x00b6, B:38:0x00de, B:37:0x00ce), top: B:46:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b6 A[Catch: IOException -> 0x00f3, Exception -> 0x010d, TRY_LEAVE, TryCatch #2 {IOException -> 0x00f3, Exception -> 0x010d, blocks: (B:12:0x0047, B:14:0x004b, B:15:0x0054, B:21:0x006e, B:22:0x0072, B:24:0x007a, B:26:0x007e, B:28:0x008d, B:30:0x0093, B:32:0x0096, B:34:0x00b6, B:38:0x00de, B:37:0x00ce), top: B:46:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ce A[Catch: IOException -> 0x00f3, Exception -> 0x010d, TRY_ENTER, TryCatch #2 {IOException -> 0x00f3, Exception -> 0x010d, blocks: (B:12:0x0047, B:14:0x004b, B:15:0x0054, B:21:0x006e, B:22:0x0072, B:24:0x007a, B:26:0x007e, B:28:0x008d, B:30:0x0093, B:32:0x0096, B:34:0x00b6, B:38:0x00de, B:37:0x00ce), top: B:46:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00de A[Catch: IOException -> 0x00f3, Exception -> 0x010d, TRY_LEAVE, TryCatch #2 {IOException -> 0x00f3, Exception -> 0x010d, blocks: (B:12:0x0047, B:14:0x004b, B:15:0x0054, B:21:0x006e, B:22:0x0072, B:24:0x007a, B:26:0x007e, B:28:0x008d, B:30:0x0093, B:32:0x0096, B:34:0x00b6, B:38:0x00de, B:37:0x00ce), top: B:46:0x0047 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:19:0x006a, please report this as an issue */
    ADCVMModule(Activity activity, int moduleId, String filepath, JSONObject info, ExecutorService es) {
        InputStream inputStreamOpen;
        byte[] bArrDecrypt;
        byte[] bytes;
        this.b = moduleId;
        this.c = es;
        l lVarA = a.a();
        this.d = moduleId == 1;
        if (moduleId == 1 && a) {
            filepath = "ADCController.js";
        }
        new aa.a().a("----------------------------------------------------------------------").a(aa.b);
        new aa.a().a("CREATING VM ").a(filepath).a(aa.b);
        if (moduleId != 1) {
            inputStreamOpen = AdColonyFilesBridge.fileInputStreamCtor(new File(filepath).getAbsolutePath());
            int iAvailable = inputStreamOpen.available();
            bArrDecrypt = new byte[iAvailable];
            inputStreamOpen.read(bArrDecrypt, 0, iAvailable);
            inputStreamOpen.close();
            if (lVarA.h()) {
            }
            if (bArrDecrypt != null) {
                bytes = (info != null ? info.toString() : "").getBytes("UTF-8");
                if (moduleId == 1) {
                    new aa.a().a("Can't instantiate controller VM. Deleting ").a("controller, launch response, and disabling AdColony.").a(aa.h);
                    aw.a();
                    lVarA.a(true);
                    bArrDecrypt = null;
                }
                if (bArrDecrypt != null) {
                    this.h = new ADCJSVirtualMachine(moduleId, bArrDecrypt, bytes);
                } else {
                    new aa.a().a("Couldn't create virtual machine for: ").a(filepath).a(aa.b);
                }
            }
        } else {
            try {
                if (a) {
                    inputStreamOpen = activity.getAssets().open(filepath);
                } else {
                    inputStreamOpen = AdColonyFilesBridge.fileInputStreamCtor(new File(filepath).getAbsolutePath());
                }
                int iAvailable2 = inputStreamOpen.available();
                bArrDecrypt = new byte[iAvailable2];
                inputStreamOpen.read(bArrDecrypt, 0, iAvailable2);
                inputStreamOpen.close();
                bArrDecrypt = lVarA.h() ? null : bArrDecrypt;
                if (bArrDecrypt != null) {
                    bytes = (info != null ? info.toString() : "").getBytes("UTF-8");
                    if (moduleId == 1 && !a && y.a(lVarA.c(), "item", 0) % 2 == 1 && ((bArrDecrypt = ADCGeneratedCrypto.decrypt(bArrDecrypt)) == null || bArrDecrypt.length <= 0)) {
                        new aa.a().a("Can't instantiate controller VM. Deleting ").a("controller, launch response, and disabling AdColony.").a(aa.h);
                        aw.a();
                        lVarA.a(true);
                        bArrDecrypt = null;
                    }
                    if (bArrDecrypt != null) {
                        this.h = new ADCJSVirtualMachine(moduleId, bArrDecrypt, bytes);
                    } else {
                        new aa.a().a("Couldn't create virtual machine for: ").a(filepath).a(aa.b);
                    }
                }
            } catch (IOException e) {
                new aa.a().a("IOException while loading controller JS: ").a(e.toString()).a(aa.h);
            } catch (Exception e2) {
                new aa.a().a("Unable to create virtual machine for: ").a(filepath).a(aa.h);
                if (this.d) {
                    new aa.a().a("Can't instantiate controller VM. Deleting controller, launch ").a("response, and disabling AdColony.").a(aa.h);
                    aw.a();
                    lVarA.a(true);
                }
            }
        }
        new aa.a().a("----------------------------------------------------------------------").a(aa.b);
    }

    @Override // com.adcolony.sdk.ai
    public int a() {
        return this.b;
    }

    @Override // com.adcolony.sdk.ai
    public void a(JSONObject jSONObject) {
        synchronized (this.e) {
            this.e.put(jSONObject);
        }
    }

    @Override // com.adcolony.sdk.ai
    public void b() {
        if (this.g == null) {
            this.g = new Runnable() { // from class: com.adcolony.sdk.ADCVMModule.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!a.a().h()) {
                        ADCVMModule.this.h.a();
                    }
                }
            };
        }
        this.c.submit(this.g);
        this.c.shutdown();
    }

    @Override // com.adcolony.sdk.ai
    public void c() {
        if (this.f == null) {
            this.f = new Runnable() { // from class: com.adcolony.sdk.ADCVMModule.2
                @Override // java.lang.Runnable
                public void run() {
                    String str;
                    JSONArray jSONArrayB;
                    String string = "";
                    synchronized (ADCVMModule.this.e) {
                        if (ADCVMModule.this.e.length() > 0) {
                            string = ADCVMModule.this.e.toString();
                            ADCVMModule.this.e = y.b();
                        }
                    }
                    if (a.a().h()) {
                        str = null;
                    } else {
                        try {
                            str = new String(ADCVMModule.this.h.a(string.getBytes("UTF-8")), "UTF-8");
                        } catch (Exception e) {
                            new aa.a().a("VM update failed: ").a(aw.a(e)).a(aa.h);
                            a.a().q().a(ADCVMModule.this.b);
                            str = null;
                        }
                    }
                    if (str != null && str.length() > 2 && (jSONArrayB = y.b(str)) != null) {
                        for (int i = 0; i < jSONArrayB.length(); i++) {
                            JSONObject jSONObjectA = y.a(jSONArrayB, i);
                            if (jSONObjectA != null) {
                                a.a().q().a(jSONObjectA);
                            }
                        }
                    }
                }
            };
        }
        this.c.submit(this.f);
    }

    public long d() {
        return this.h.b;
    }

    ExecutorService e() {
        return this.c;
    }

    private class ADCJSVirtualMachine {
        private long b;
        private int c;

        private native long create(int i, byte[] bArr, byte[] bArr2);

        private native void delete(long j, int i);

        private native byte[] update(long j, int i, byte[] bArr);

        /* JADX INFO: loaded from: classes3.dex */
        class a extends Exception {
            final /* synthetic */ ADCJSVirtualMachine a;

            /* JADX WARN: Illegal instructions before constructor call */
            a(ADCJSVirtualMachine aDCJSVirtualMachine, String str) {
                Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine$a;-><init>(Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine;Ljava/lang/String;)V");
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                this(aDCJSVirtualMachine, str, startTimeStats);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine$a;-><init>(Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine;Ljava/lang/String;)V");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            private a(ADCJSVirtualMachine p1, String p2, StartTimeStats p3) {
                super("SafeDK: SDK com.jirbo.adcolony has been disabled");
                Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine$a;-><init>(Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine;Ljava/lang/String;)V");
                if (!DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine$a;-><init>(Lcom/adcolony/sdk/ADCVMModule$ADCJSVirtualMachine;Ljava/lang/String;)V")) {
                } else {
                    this.a = p1;
                    super(p2);
                }
            }
        }

        ADCJSVirtualMachine(int moduleId, byte[] script, byte[] options) throws a {
            this.b = create(moduleId, script, options);
            if (this.b < 0) {
                throw new a(this, "Virtual machine could not be created.");
            }
            this.c = moduleId;
        }

        void a() {
            delete(this.b, this.c);
        }

        byte[] a(byte[] bArr) throws a {
            byte[] bArrUpdate = update(this.b, this.c, bArr);
            if (bArrUpdate == null) {
                final Activity activityC = com.adcolony.sdk.a.c();
                if (activityC != null && (activityC instanceof b)) {
                    aw.a(new Runnable() { // from class: com.adcolony.sdk.ADCVMModule.ADCJSVirtualMachine.1
                        @Override // java.lang.Runnable
                        public void run() {
                            af afVar = new af("AdSession.finish_fullscreen_ad", 0);
                            y.b(afVar.c(), "status", 1);
                            ((b) activityC).a(afVar);
                        }
                    });
                }
                if (ADCVMModule.this.d) {
                    try {
                        AdColonyFilesBridge.fileDelete(new File(com.adcolony.sdk.a.a().o().g() + "7bf3a1e7bbd31e612eda3310c2cdb8075c43c6b5"));
                    } catch (Exception e) {
                    }
                }
                throw new a(this, "Virtual machine error.");
            }
            return bArrUpdate;
        }
    }
}
