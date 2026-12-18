package com.mintegral.msdk.base.controller;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.p;
import com.mintegral.msdk.base.entity.e;
import com.mintegral.msdk.base.entity.k;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.base.utils.g;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.base.utils.n;
import com.mintegral.msdk.base.utils.s;
import com.mintegral.msdk.base.utils.t;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralPackagemanagerBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;

/* JADX INFO: compiled from: MTGSDKContext.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static final String a = null;
    public static List<String> b;
    private static a c;
    private static CopyOnWriteArraySet<e> j;
    private Context d;
    private String e;
    private String f;
    private String g;
    private boolean h = false;
    private List<String> i = null;
    private String k;
    private Location l;

    /* JADX INFO: compiled from: MTGSDKContext.java */
    public interface b {
        void a();
    }

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/controller/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/a;-><clinit>()V");
            safedk_a_clinit_452c0d863ebacd8257db882593505deb();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/a;-><clinit>()V");
        }
    }

    static void safedk_a_clinit_452c0d863ebacd8257db882593505deb() {
        a = a.class.getSimpleName();
        b = new ArrayList();
        j = new CopyOnWriteArraySet<>();
    }

    public final String a() {
        try {
            if (this.d != null) {
                return this.d.getPackageName();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public final List<String> b() {
        return this.i;
    }

    public final void a(String str) {
        try {
            this.k = str;
            if (!TextUtils.isEmpty(str) && this.d != null) {
                s.a(this.d, "applicationIds", str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Set<e> c() {
        return j;
    }

    private a() {
    }

    public static a d() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public final void a(final b bVar, final Handler handler) {
        if (this.h) {
            return;
        }
        try {
            Object objB = s.b(this.d, "ga_id", "-1");
            if (objB != null && (objB instanceof String)) {
                String str = (String) objB;
                if (t.b(str) && !"-1".equals(str)) {
                    h.b(a, "sp init gaid:" + str);
                    com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                    if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_DEVICE_ID)) {
                        c.a(str);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.controller.a.1
            public static String safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(AdvertisingIdClient.Info p0) {
                Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                String id = p0.getId();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;->getId()Ljava/lang/String;");
                return id;
            }

            public static AdvertisingIdClient.Info safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(Context p0) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException, IOException {
                Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(p0);
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/identifier/AdvertisingIdClient;->getAdvertisingIdInfo(Landroid/content/Context;)Lcom/google/android/gms/ads/identifier/AdvertisingIdClient$Info;");
                return advertisingIdInfo;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_DEVICE_ID)) {
                    try {
                        Class.forName("com.google.android.gms.ads.identifier.AdvertisingIdClient");
                        AdvertisingIdClient.Info infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb = safedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb(a.this.d);
                        c.a(safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb));
                        a.a(a.this, safedk_AdvertisingIdClient$Info_getId_bf1a41a6e25f7451c57044637a1b33f7(infoSafedk_AdvertisingIdClient_getAdvertisingIdInfo_a25a8bf8fb49c143963fe20acf62f4eb));
                    } catch (Exception e2) {
                        h.c(a.a, "GET ADID ERROR TRY TO GET FROM GOOGLE PLAY APP");
                        try {
                            C0111a.C0112a c0112aA = a.this.new C0111a().a(a.this.d);
                            c.a(c0112aA.a());
                            a.a(a.this, c0112aA.a());
                        } catch (Exception e3) {
                            h.c(a.a, "GET ADID FROM GOOGLE PLAY APP ERROR");
                        }
                    }
                }
                try {
                    com.mintegral.msdk.b.b.a();
                    com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(a.d().k());
                    if (aVarB == null) {
                        com.mintegral.msdk.b.b.a();
                        aVarB = com.mintegral.msdk.b.b.b();
                    }
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = aVarB;
                    messageObtain.what = 9;
                    handler.sendMessage(messageObtain);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                try {
                    c.a(a.this.d);
                    a.e();
                    l.c(a.this.d);
                    com.mintegral.msdk.b.b.a(a.this.d, a.this.f);
                    a.this.m();
                    a.c(a.this);
                    a.this.a(bVar);
                    g.a = a.this.d.getPackageManager().checkPermission("android.permission.ACCESS_FINE_LOCATION", a.this.d.getPackageName()) == 0;
                    g.b = a.this.d.getPackageManager().checkPermission("android.permission.ACCESS_COARSE_LOCATION", a.this.d.getPackageName()) == 0;
                    g.a().a(a.this.d);
                    a.this.l = g.a().b();
                } catch (Exception e5) {
                }
            }
        }));
    }

    public static synchronized void e() {
        try {
            if (!TextUtils.isEmpty(d().k())) {
                com.mintegral.msdk.b.b.a();
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(d().k());
                if (aVarB != null) {
                    String strAJ = aVarB.aJ();
                    if (!TextUtils.isEmpty(strAJ)) {
                        String strC = com.mintegral.msdk.base.utils.a.c(strAJ);
                        if (!TextUtils.isEmpty(strC)) {
                            JSONArray jSONArray = new JSONArray(strC);
                            if (jSONArray.length() > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    arrayList.add(jSONArray.optString(i));
                                }
                                d().i = arrayList;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
    }

    public final synchronized void a(b bVar) {
        try {
            CopyOnWriteArraySet<e> copyOnWriteArraySetA = n.a(this.d).a(this.f);
            j = copyOnWriteArraySetA;
            if (copyOnWriteArraySetA.size() == 0) {
                if (bVar != null) {
                    bVar.a();
                }
            } else {
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
                Iterator<e> it = j.iterator();
                if (it != null) {
                    while (it.hasNext()) {
                        try {
                            e next = it.next();
                            if (b != null && b.size() > 0 && next != null) {
                                int i = 0;
                                while (true) {
                                    int i2 = i;
                                    if (i2 < b.size()) {
                                        String str = b.get(i2);
                                        String strB = next.b();
                                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strB) && str.equals(strB)) {
                                            copyOnWriteArraySet.add(next);
                                        }
                                        i = i2 + 1;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            h.d(a, "remove list error");
                        }
                    }
                }
                if (j != null) {
                    j.clear();
                }
                if (copyOnWriteArraySet.size() > 0) {
                    j.addAll(copyOnWriteArraySet);
                }
                n.a(this.d).a(j);
                if (bVar != null) {
                    bVar.a();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void f() {
        try {
            if (j != null && j.size() > 0) {
                n.a(this.d).a(j);
            }
        } catch (Throwable th) {
        }
    }

    public static List<Long> g() {
        try {
            if (j != null && j.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (e eVar : j) {
                    if (!arrayList.contains(eVar.a())) {
                        try {
                            arrayList.add(Long.valueOf(Long.parseLong(eVar.a())));
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                        }
                    }
                }
                return arrayList;
            }
        } catch (Throwable th) {
        }
        return null;
    }

    public final Location h() {
        return this.l;
    }

    public final Context i() {
        return this.d;
    }

    public final void a(Context context) {
        this.d = context;
    }

    public final String j() {
        return this.e;
    }

    public final void b(String str) {
        this.e = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x000a, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String k() {
        /*
            r3 = this;
            java.lang.String r0 = r3.f     // Catch: java.lang.Exception -> L1d
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L1d
            if (r0 != 0) goto Lb
            java.lang.String r0 = r3.f     // Catch: java.lang.Exception -> L1d
        La:
            return r0
        Lb:
            android.content.Context r0 = r3.d     // Catch: java.lang.Exception -> L1d
            if (r0 == 0) goto L21
            android.content.Context r0 = r3.d     // Catch: java.lang.Exception -> L1d
            java.lang.String r1 = "sp_appId"
            java.lang.String r2 = ""
            java.lang.Object r0 = com.mintegral.msdk.base.utils.s.b(r0, r1, r2)     // Catch: java.lang.Exception -> L1d
            java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L1d
            goto La
        L1d:
            r0 = move-exception
            r0.printStackTrace()
        L21:
            r0 = 0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mintegral.msdk.base.controller.a.k():java.lang.String");
    }

    public final void c(String str) {
        try {
            this.f = str;
            if (!TextUtils.isEmpty(str) && this.d != null) {
                s.a(this.d, "sp_appId", str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String l() {
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        if (this.d != null) {
            return (String) s.b(this.d, "sp_appKey", "");
        }
        return null;
    }

    public final void d(String str) {
        try {
            this.g = str;
            if (!TextUtils.isEmpty(str) && this.d != null) {
                s.a(this.d, "sp_appKey", str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final List<String> m() {
        try {
            List<String> list = d().i;
            if (b != null) {
                return b;
            }
            List<PackageInfo> listPackageManagerGetInstalledPackages = MintegralPackagemanagerBridge.packageManagerGetInstalledPackages(this.d.getPackageManager(), 0);
            for (int i = 0; i < listPackageManagerGetInstalledPackages.size(); i++) {
                if ((listPackageManagerGetInstalledPackages.get(i).applicationInfo.flags & 1) <= 0) {
                    b.add(listPackageManagerGetInstalledPackages.get(i).packageName);
                } else if (list != null && list.size() > 0 && list.contains(listPackageManagerGetInstalledPackages.get(i).packageName)) {
                    b.add(listPackageManagerGetInstalledPackages.get(i).packageName);
                }
            }
            return b;
        } catch (Exception e) {
            h.d(a, "get package info list error");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.base.controller.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MTGSDKContext.java */
    public class C0111a {
        public static boolean safedk_Context_bindService_ee8273f64819172bf9413c425be38921(Context p0, Intent p1, ServiceConnection p2, int p3) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
            if (p1 == null) {
                return false;
            }
            return p0.bindService(p1, p2, p3);
        }

        public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
        }

        public C0111a() {
        }

        /* JADX INFO: renamed from: com.mintegral.msdk.base.controller.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MTGSDKContext.java */
        /* JADX INFO: loaded from: classes2.dex */
        public final class C0112a {
            private final String b;
            private final boolean c;

            C0112a(String str, boolean z) {
                this.b = str;
                this.c = z;
            }

            public final String a() {
                return this.b;
            }
        }

        public final C0112a a(Context context) throws Exception {
            byte b2 = 0;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new IllegalStateException("Cannot be called from the main thread");
            }
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 0);
                b bVar = new b(this, b2);
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.google.android.gms");
                try {
                    if (safedk_Context_bindService_ee8273f64819172bf9413c425be38921(context, intent, bVar, 1)) {
                        try {
                            c cVar = new c(bVar.a());
                            C0112a c0112a = new C0112a(cVar.a(), cVar.b());
                            context.unbindService(bVar);
                            return c0112a;
                        } catch (Exception e) {
                            throw e;
                        }
                    }
                    throw new IOException("Google Play connection failed");
                } catch (Throwable th) {
                    context.unbindService(bVar);
                    throw th;
                }
            } catch (Exception e2) {
                throw e2;
            }
        }

        /* JADX INFO: renamed from: com.mintegral.msdk.base.controller.a$a$b */
        /* JADX INFO: compiled from: MTGSDKContext.java */
        /* JADX INFO: loaded from: classes2.dex */
        private final class b implements ServiceConnection {
            boolean a;
            private final LinkedBlockingQueue<IBinder> c;

            private b() {
                this.a = false;
                this.c = new LinkedBlockingQueue<>(1);
            }

            /* synthetic */ b(C0111a c0111a, byte b) {
                this();
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                try {
                    this.c.put(iBinder);
                } catch (InterruptedException e) {
                }
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
            }

            public final IBinder a() throws InterruptedException {
                if (this.a) {
                    throw new IllegalStateException();
                }
                this.a = true;
                return this.c.take();
            }
        }

        /* JADX INFO: renamed from: com.mintegral.msdk.base.controller.a$a$c */
        /* JADX INFO: compiled from: MTGSDKContext.java */
        /* JADX INFO: loaded from: classes2.dex */
        private final class c implements IInterface {
            private IBinder b;

            public c(IBinder iBinder) {
                this.b = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.b;
            }

            public final String a() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    this.b.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            public final boolean b() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(1);
                    this.b.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }

    static /* synthetic */ void a(a aVar, String str) {
        try {
            if (t.b(str)) {
                h.b(a, "saveGAID gaid:" + str);
                s.a(aVar.d, "ga_id", str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static /* synthetic */ void c(a aVar) {
        ArrayList arrayList;
        boolean z;
        boolean z2;
        boolean z3;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (b != null && b.size() > 0) {
                ArrayList<k> arrayList2 = new ArrayList();
                PackageManager packageManager = aVar.d.getPackageManager();
                for (String str : b) {
                    if (!TextUtils.isEmpty(str)) {
                        k kVar = new k();
                        kVar.a(jCurrentTimeMillis);
                        kVar.a(str);
                        kVar.a(1);
                        if (packageManager != null) {
                            kVar.b(packageManager.getInstallerPackageName(str));
                        }
                        arrayList2.add(kVar);
                    }
                }
                if (arrayList2.size() > 0) {
                    List<k> listC = p.a(i.a(aVar.d)).c();
                    if (listC != null) {
                        arrayList = new ArrayList(listC);
                    } else {
                        arrayList = new ArrayList();
                    }
                    if (listC != null && listC.size() > 0) {
                        boolean z4 = false;
                        for (k kVar2 : listC) {
                            boolean z5 = false;
                            for (k kVar3 : arrayList2) {
                                if (kVar3.a().equals(kVar2.a())) {
                                    kVar3.a(4);
                                    z3 = true;
                                } else {
                                    z3 = z5;
                                }
                                z5 = z3;
                            }
                            if (z5 || kVar2.b() == 0 || kVar2.b() == 1) {
                                z2 = z4;
                            } else {
                                k kVar4 = new k();
                                kVar4.a(2);
                                kVar4.a(kVar2.a());
                                kVar4.a(jCurrentTimeMillis);
                                kVar4.b(kVar2.d());
                                arrayList.add(kVar4);
                                z2 = true;
                            }
                            z4 = z2;
                        }
                        boolean z6 = z4;
                        for (k kVar5 : arrayList2) {
                            if (kVar5.b() != 4) {
                                k kVar6 = new k();
                                kVar6.a(3);
                                kVar6.a(kVar5.a());
                                kVar6.a(jCurrentTimeMillis);
                                kVar6.b(kVar5.d());
                                arrayList.add(kVar6);
                                z = true;
                            } else {
                                z = z6;
                            }
                            z6 = z;
                        }
                        if (z6) {
                            p.a(i.a(aVar.d)).a(arrayList);
                            return;
                        }
                        return;
                    }
                    p.a(i.a(aVar.d)).a(arrayList2);
                }
            }
        } catch (Exception e) {
            if (MIntegralConstans.DEBUG) {
                e.printStackTrace();
            }
        }
    }
}
