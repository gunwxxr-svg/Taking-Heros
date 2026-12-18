package com.mintegral.msdk.base.controller;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.MIntegralSDK;
import com.mintegral.msdk.MIntegralUser;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.o;
import com.mintegral.msdk.base.entity.f;
import com.mintegral.msdk.base.entity.l;
import com.mintegral.msdk.base.utils.c;
import com.mintegral.msdk.base.utils.e;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.j;
import com.mintegral.msdk.base.utils.k;
import com.mintegral.msdk.base.utils.s;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.out.AdMobClickListener;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.MIntegralSDKFactory;
import com.my.target.m;
import com.outfit7.funnetworks.grid.GridManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;

/* JADX INFO: compiled from: SDKController.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static b j;
    private Context k;
    private String l;
    private String m;
    private String n;
    private String o;
    private com.mintegral.msdk.a.a q;
    private String r;
    private long s;
    private MIntegralUser t;
    private Timer v;
    private Map<String, Object> w;
    private int x;
    private AdMobClickListener y;
    private boolean p = false;
    public final int a = 1;
    public final int b = 2;
    public final int c = 3;
    public final int d = 4;
    public final int e = 5;
    public final int f = 6;
    public final int g = 7;
    public final int h = 8;
    private boolean u = false;
    Handler i = new Handler() { // from class: com.mintegral.msdk.base.controller.b.2
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            List list;
            List list2;
            try {
                switch (message.what) {
                    case 2:
                        if ((message.obj instanceof List) && (list2 = (List) message.obj) != null && list2.size() > 0) {
                            com.mintegral.msdk.base.common.d.a aVar = new com.mintegral.msdk.base.common.d.a(b.this.k, 0);
                            for (int i = 0; i < list2.size(); i++) {
                                l lVar = (l) list2.get(i);
                                boolean z = false;
                                if (i == list2.size()) {
                                    z = true;
                                }
                                aVar.a(lVar, z);
                            }
                            break;
                        }
                        break;
                    case 3:
                        File file = (File) message.obj;
                        if (file != null) {
                            String strA = e.a(file);
                            if (!TextUtils.isEmpty(strA)) {
                                String[] strArrSplit = strA.split("====");
                                if (strArrSplit.length > 0) {
                                    new com.mintegral.msdk.base.common.d.a(b.this.k).a(strArrSplit[0], file);
                                }
                            }
                        }
                        break;
                    case 4:
                        String str = (String) message.obj;
                        if (!TextUtils.isEmpty(str)) {
                            new com.mintegral.msdk.base.common.d.a(b.this.k, 0).a("click_duration", str, (String) null, (Frame) null);
                        }
                        break;
                    case 5:
                        String str2 = (String) message.obj;
                        if (!TextUtils.isEmpty(str2)) {
                            new com.mintegral.msdk.base.common.d.a(b.this.k, 0).a("load_duration", str2, (String) null, (Frame) null);
                        }
                        break;
                    case 6:
                        if (message.obj != null && (message.obj instanceof String)) {
                            String str3 = (String) message.obj;
                            if (!TextUtils.isEmpty(str3)) {
                                new com.mintegral.msdk.base.common.d.a(b.this.k, 0).a("device_data", str3, (String) null, (Frame) null);
                            }
                            break;
                        }
                        break;
                    case 7:
                        if (message.obj != null && (message.obj instanceof List) && (list = (List) message.obj) != null && list.size() > 0) {
                            com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                            if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_APPLIST)) {
                                s.a(b.this.k, "mintegral_setting_campaign_time", new Long(System.currentTimeMillis()));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    new com.mintegral.msdk.base.common.d.a(b.this.k, 0).a((l) it.next());
                                }
                            }
                            break;
                        }
                        break;
                    case 8:
                        if (message.obj != null && (message.obj instanceof String)) {
                            String str4 = (String) message.obj;
                            if (t.b(str4)) {
                                new com.mintegral.msdk.base.common.d.a(b.this.k, 0).a(str4);
                            }
                            break;
                        }
                        break;
                    case 9:
                        if (((com.mintegral.msdk.b.a) message.obj).q() == 1) {
                            com.mintegral.msdk.base.common.d.a.a.a(b.this.k).a();
                        }
                        break;
                }
            } catch (Exception e) {
                h.d("SDKController", "REPORT HANDLE ERROR!");
            }
        }
    };

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/controller/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/controller/b;-><clinit>()V");
            safedk_b_clinit_b28774b256f52d99f65dcf6d045bf8f5();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/controller/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_b28774b256f52d99f65dcf6d045bf8f5() {
        j = null;
    }

    private b() {
    }

    public static b a() {
        if (j == null) {
            synchronized (b.class) {
                if (j == null) {
                    j = new b();
                }
            }
        }
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x0258 A[Catch: Throwable -> 0x02e5, TRY_LEAVE, TryCatch #3 {Throwable -> 0x02e5, blocks: (B:59:0x0228, B:61:0x0239, B:62:0x0247, B:64:0x024d, B:79:0x02a0, B:87:0x02da, B:66:0x0258, B:80:0x02a4, B:84:0x02c1, B:92:0x02f2), top: B:100:0x0228, inners: #5 }] */
    public final void a(Map map, Context context) {
        Context applicationContext;
        Class<?> cls;
        Object objNewInstance;
        Object objInvoke;
        MIntegralUser mintegralUser = null;
        if (context != null) {
            if (map.containsKey(MIntegralConstans.ID_MINTEGRAL_APPID)) {
                this.n = (String) map.get(MIntegralConstans.ID_MINTEGRAL_APPID);
            }
            this.k = context.getApplicationContext();
            com.mintegral.msdk.base.controller.a.d().a(this.k);
            if (Build.VERSION.SDK_INT < 26) {
                com.mintegral.msdk.c.b.a(context).a(this.n);
            }
            if (this.p) {
                com.mintegral.msdk.rover.b bVarA = com.mintegral.msdk.rover.b.a();
                bVarA.a(context);
                bVarA.b();
                new com.mintegral.msdk.base.common.d.a(context).a();
                return;
            }
            if (this.t == null) {
                this.s = ((Long) s.b(context, "mintegral_user_expiretime", 0L)).longValue();
                if (System.currentTimeMillis() - this.s < 259200000) {
                    String str = (String) s.b(context, "mintegral_user", "");
                    mintegralUser = TextUtils.isEmpty(str) ? null : MIntegralUser.getMintegralUser(str);
                    h.a("com.mintegral.msdk", "load user,json:" + str);
                } else {
                    h.a("com.mintegral.msdk", "user expire,clear user");
                    e();
                }
                this.t = mintegralUser;
            }
            c.m(context);
            if (map != null) {
                if (map.containsKey(MIntegralConstans.ID_FACE_BOOK_PLACEMENT)) {
                    this.l = (String) map.get(MIntegralConstans.ID_FACE_BOOK_PLACEMENT);
                }
                if (map.containsKey(MIntegralConstans.ID_MINTEGRAL_APPID)) {
                    this.n = (String) map.get(MIntegralConstans.ID_MINTEGRAL_APPID);
                }
                if (map.containsKey(MIntegralConstans.ID_MINTEGRAL_APPKEY)) {
                    this.o = (String) map.get(MIntegralConstans.ID_MINTEGRAL_APPKEY);
                }
                if (map.containsKey(MIntegralConstans.PACKAGE_NAME_MANIFEST)) {
                    this.r = (String) map.get(MIntegralConstans.PACKAGE_NAME_MANIFEST);
                }
                if (map.containsKey(MIntegralConstans.ID_MINTEGRAL_STARTUPCRASH)) {
                    this.m = (String) map.get(MIntegralConstans.ID_MINTEGRAL_STARTUPCRASH);
                }
                com.mintegral.msdk.base.controller.a.d().c(this.n);
                com.mintegral.msdk.base.controller.a.d().d(this.o);
                com.mintegral.msdk.base.controller.a.d().b(this.l);
                com.mintegral.msdk.base.controller.a.d().a(this.r);
                com.mintegral.msdk.base.controller.a.d().a(new com.mintegral.msdk.base.controller.a.b() { // from class: com.mintegral.msdk.base.controller.b.4
                    @Override // com.mintegral.msdk.base.controller.a.b
                    public final void a() {
                        b.c(b.this);
                        b.d(b.this);
                    }
                }, this.i);
                h.b("SDKController", "facebook = " + this.l + "appId = " + this.n + "appKey = " + this.o);
                try {
                    if (MIntegralConstans.INIT_UA_IN) {
                        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.controller.b.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                Looper.prepare();
                                b.a(b.this, b.this.n);
                                Looper.loop();
                            }
                        }));
                    }
                } catch (Exception e) {
                    h.d("SDKController", "get app setting failed");
                }
                b();
                if (MIntegralConstans.INIT_UA_IN) {
                    try {
                        Class<?> cls2 = Class.forName("com.mintegral.msdk.appwall.service.HandlerProvider");
                        new HashMap().put(MIntegralConstans.PLUGIN_NAME, new String[]{MIntegralConstans.PLUGIN_WALL});
                        cls2.getMethod("getLayout", Context.class, String.class, String.class).invoke(cls2.newInstance(), this.k, this.n, null);
                    } catch (Exception e2) {
                        h.b("SDKController", "if you integrate the appwall ad style,please import appwall.aar or ignore it");
                    }
                }
                j.a(this.k);
                try {
                    Class<?> cls3 = Class.forName("com.alphab.AlphabFactory");
                    if (this.k != null) {
                        if (this.k instanceof Activity) {
                            applicationContext = this.k.getApplicationContext();
                        } else {
                            applicationContext = this.k;
                        }
                        if (cls3 != null && (objNewInstance = (cls = Class.forName("com.alphab.i.AlphabRelFactory")).newInstance()) != null && (objInvoke = cls.getMethod("createAlphab", new Class[0]).invoke(objNewInstance, new Object[0])) != null) {
                            Class.forName("com.alphab.Alphab").getMethod(m.at, Context.class).invoke(Class.forName("com.alphab.Operation").getMethod("process", new Class[0]).invoke(objInvoke, new Object[0]), applicationContext);
                        }
                    }
                } catch (Throwable th) {
                    if (MIntegralConstans.DEBUG) {
                        th.printStackTrace();
                    }
                }
                try {
                    com.mintegral.msdk.b.b.a();
                    com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    if (aVarB == null) {
                        h.b("SDKController", "initPB 获取默认的appsetting");
                        com.mintegral.msdk.b.b.a();
                        aVarB = com.mintegral.msdk.b.b.b();
                    }
                    if (aVarB.A() > 0) {
                        com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                        if (!com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_APP_PROGRESS)) {
                            h.b("SDKController", "initPB pmax 为0 return");
                        } else {
                            int iX = aVarB.x();
                            try {
                                h.b("SDKController", "pf:" + iX);
                                try {
                                    if (this.v != null) {
                                        this.v.cancel();
                                    }
                                } catch (Throwable th2) {
                                    h.c("SDKController", th2.getMessage(), th2);
                                }
                                this.v = new Timer();
                                this.v.schedule(new a(this, (byte) 0), 0L, iX * 1000);
                            } catch (Throwable th3) {
                                h.c("SDKController", th3.getMessage(), th3);
                            }
                        }
                    } else {
                        h.b("SDKController", "initPB pmax 为0 return");
                    }
                } catch (Throwable th4) {
                    h.c("SDKController", th4.getMessage(), th4);
                }
                this.p = true;
                k.a(this.n, context);
                com.mintegral.msdk.rover.b bVarA2 = com.mintegral.msdk.rover.b.a();
                bVarA2.a(context);
                bVarA2.b();
            }
        }
    }

    /* JADX INFO: compiled from: SDKController.java */
    private class a extends TimerTask {
        private a() {
        }

        /* synthetic */ a(b bVar, byte b) {
            this();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            boolean z;
            try {
                com.mintegral.msdk.b.b.a();
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (aVarB == null) {
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b();
                    h.b("SDKController", "PBTask 获取默认的appsetting");
                }
                com.mintegral.msdk.b.a aVar = aVarB;
                int iA = aVar.A();
                if (iA > 0) {
                    com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                    if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_APP_PROGRESS)) {
                        List<String> listZ = aVar.z();
                        List<com.mintegral.msdk.base.entity.j> listD = com.mintegral.msdk.base.utils.l.d();
                        o oVarA = o.a(i.a(b.this.k));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        h.b("SDKController", "task permission:" + com.mintegral.msdk.base.common.a.q);
                        if (com.mintegral.msdk.base.common.a.q) {
                            List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) b.this.k.getSystemService("activity")).getRunningTasks(1);
                            if (!runningTasks.isEmpty()) {
                                ComponentName componentName = runningTasks.get(0).topActivity;
                                arrayList4.add(componentName.getClassName() + "|" + componentName.getPackageName());
                            }
                        }
                        boolean zBooleanValue = false;
                        Object objB = s.b(b.this.k, "pb_first_report", true);
                        if (objB != null && (objB instanceof Boolean)) {
                            zBooleanValue = ((Boolean) objB).booleanValue();
                        }
                        long jLongValue = 0;
                        Object objB2 = s.b(b.this.k, "pb_pre_report_time", 0L);
                        if (objB2 != null && (objB2 instanceof Long)) {
                            jLongValue = ((Long) objB2).longValue();
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jLongValue > GridManager.GRID_CHECK_INTERVAL_MILLIS) {
                            h.b("SDKController", "超过24小时 curTime:" + jCurrentTimeMillis + "  preReportTime:" + jLongValue + " 超过的时间分：" + ((jCurrentTimeMillis - jLongValue) / 60000) + " full重新上报");
                            z = true;
                        } else {
                            z = false;
                        }
                        List<com.mintegral.msdk.base.entity.j> listD2 = oVarA.d();
                        h.b("SDKController", "full数组是否超时isExpire:" + z + "  firstReport:" + zBooleanValue + " dbPBList:" + (listD2 == null ? "null" : Integer.valueOf(listD2.size())));
                        if (zBooleanValue || z || listD2 == null || listD2.size() == 0) {
                            if ((listD != null && listD.size() > 0) || aVar.C() == 0) {
                                h.b("SDKController", "PBTask 首次 realActivePbList.size:" + listD.size());
                                for (int i = 0; i < listD.size(); i++) {
                                    if (arrayList.size() >= iA) {
                                        h.b("SDKController", "PBTask 首次 fulllist 不能超过pmax break first＝true size:" + arrayList.size() + " pmax:" + iA);
                                        break;
                                    }
                                    com.mintegral.msdk.base.entity.j jVar = listD.get(i);
                                    if (jVar != null && t.b(jVar.a) && !b.a(listZ, jVar.a)) {
                                        jVar.c = "1";
                                        arrayList.add(jVar.a);
                                    }
                                }
                                if (arrayList.size() > 0) {
                                    oVarA.c();
                                    String strE = com.mintegral.msdk.base.utils.l.e();
                                    oVarA.a(listD, strE);
                                    b.a(b.this, arrayList, null, null, arrayList4, strE, zBooleanValue);
                                    h.a("SDKController", "PBTask 首次插入full insertOrUpdate size：" + listD.size());
                                    return;
                                }
                                h.a("SDKController", "PBTask 首次插入full active pb 为 0");
                                return;
                            }
                            h.b("SDKController", " PBTask 首次full 但是active pb为0 或者pctrlfull为0 pctrlfull:" + aVar.C());
                            return;
                        }
                        String str = listD2.get(0).b;
                        int iC = aVar.C();
                        int iE = aVar.E();
                        int iG = aVar.G();
                        h.b("SDKController", "PBTask 非首次 pctrlFull:" + iC + "  pctrlAdd:" + iE + "  pctrlDele:" + iG + " dbPBList.size:" + listD2.size() + " uuid:" + str);
                        if (iC == 1) {
                            for (com.mintegral.msdk.base.entity.j jVar2 : listD2) {
                                if (arrayList.size() >= iA) {
                                    h.b("SDKController", "PBTask 非首次 fulllist 不能超过pmax break size:" + arrayList.size() + " pmax:" + iA);
                                    break;
                                }
                                if (jVar2 != null && "0".equals(jVar2.c) && t.b(jVar2.a) && !b.a(listZ, jVar2.a)) {
                                    jVar2.c = "1";
                                    arrayList.add(jVar2.a);
                                    oVarA.a(jVar2, str);
                                    h.b("SDKController", "PBTask 非首次 full insertOrUpdate pb：" + jVar2.a);
                                }
                            }
                        }
                        if (listD != null && listD.size() > 0) {
                            h.b("SDKController", "PBTask 非首次 realActivePbList.size:" + listD.size());
                            if (iE == 1) {
                                List<String> listA = com.mintegral.msdk.base.entity.j.a(listD2);
                                for (com.mintegral.msdk.base.entity.j jVar3 : listD) {
                                    if (jVar3 != null && t.b(jVar3.a) && !b.a(listZ, jVar3.a) && !listA.contains(jVar3.a)) {
                                        jVar3.c = "1";
                                        arrayList2.add(jVar3.a);
                                        oVarA.a(jVar3, str);
                                        h.b("SDKController", "PBTask 非首次 add insertOrUpdate pb：" + jVar3.a + " uuid:" + str);
                                    }
                                }
                            }
                            if (iG == 1) {
                                List<String> listA2 = com.mintegral.msdk.base.entity.j.a(listD);
                                for (com.mintegral.msdk.base.entity.j jVar4 : listD2) {
                                    if (jVar4 != null && t.b(jVar4.a) && !b.a(listZ, jVar4.a) && !listA2.contains(jVar4.a)) {
                                        arrayList3.add(jVar4.a);
                                        oVarA.a(jVar4.a);
                                        h.b("SDKController", "PBTask 非首次 dele deleteByPKG pb：" + jVar4.a);
                                    }
                                }
                            }
                        }
                        if (arrayList.size() <= 0 && arrayList2.size() <= 0 && arrayList3.size() <= 0) {
                            h.d("SDKController", "PBTask 非首次 不上报 集合大小都为0");
                            return;
                        } else {
                            b.a(b.this, arrayList, arrayList2, arrayList3, arrayList4, str, zBooleanValue);
                            return;
                        }
                    }
                }
                h.b("SDKController", "PBTask pmax ＝0 return");
            } catch (Throwable th) {
                h.c("SDKController", th.getMessage(), th);
            }
        }
    }

    public final void b() {
        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.controller.b.3
            @Override // java.lang.Runnable
            public final void run() {
                String string;
                try {
                    com.mintegral.msdk.base.common.d.b.a.a();
                    List<l> listA = com.mintegral.msdk.base.common.d.b.a.a(b.this.k);
                    if (listA != null && listA.size() > 0) {
                        Message messageObtainMessage = b.this.i.obtainMessage();
                        messageObtainMessage.what = 2;
                        messageObtainMessage.obj = listA;
                        b.this.i.sendMessage(messageObtainMessage);
                    }
                    i iVarA = i.a(b.this.k);
                    com.mintegral.msdk.base.b.e eVarA = com.mintegral.msdk.base.b.e.a(iVarA);
                    if (eVarA.d() >= 20) {
                        String strA = com.mintegral.msdk.base.entity.a.a(eVarA.c());
                        Message messageObtain = Message.obtain();
                        messageObtain.obj = strA;
                        messageObtain.what = 4;
                        b.this.i.sendMessage(messageObtain);
                    }
                    com.mintegral.msdk.base.b.m mVarA = com.mintegral.msdk.base.b.m.a(iVarA);
                    if (mVarA.c() > 20) {
                        List<f> listD = mVarA.d();
                        if (listD != null && listD.size() > 0) {
                            StringBuffer stringBuffer = new StringBuffer();
                            for (f fVar : listD) {
                                com.mintegral.msdk.base.controller.authoritycontroller.a.a();
                                if (com.mintegral.msdk.base.controller.authoritycontroller.a.a(MIntegralConstans.AUTHORITY_GENERAL_DATA)) {
                                    stringBuffer.append("ad_source_id=" + fVar.a()).append("&time=" + fVar.b()).append("&num=" + fVar.c()).append("&unit_id=" + fVar.d()).append("&key=2000006").append("&fb=" + fVar.e()).append("&timeout=" + fVar.f()).append("&network_str=" + fVar.h()).append("&network_type=" + fVar.g() + "\n");
                                } else {
                                    stringBuffer.append("ad_source_id=" + fVar.a()).append("&time=" + fVar.b()).append("&num=" + fVar.c()).append("&unit_id=" + fVar.d()).append("&key=2000006").append("&fb=" + fVar.e()).append("&timeout=" + fVar.f() + "\n");
                                }
                            }
                            string = stringBuffer.toString();
                        } else {
                            string = null;
                        }
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.obj = string;
                        messageObtain2.what = 5;
                        b.this.i.sendMessage(messageObtain2);
                    }
                    String strB = com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.i);
                    File file = new File(strB);
                    if (MintegralFilesBridge.fileExists(file) && file.isDirectory() && MintegralFilesBridge.fileList(file).length > 0) {
                        String[] strArrFileList = MintegralFilesBridge.fileList(file);
                        for (String str : strArrFileList) {
                            File file2 = new File(strB + "/" + str);
                            Message messageObtain3 = Message.obtain();
                            messageObtain3.obj = file2;
                            messageObtain3.what = 3;
                            b.this.i.sendMessage(messageObtain3);
                        }
                    }
                } catch (Exception e) {
                    h.d("SDKController", "report netstate error !");
                }
            }
        }));
    }

    public final void a(AdMobClickListener adMobClickListener) {
        this.y = adMobClickListener;
    }

    public final void a(Map<String, Object> map, int i) {
        if (MIntegralSDKFactory.getMIntegralSDK().getStatus() != MIntegralSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            h.d("SDKController", "preloaad failed,sdk do not inited");
            return;
        }
        this.w = map;
        this.x = i;
        com.mintegral.msdk.base.controller.a.d().k();
        if (map != null) {
            if (this.q == null) {
                this.q = new com.mintegral.msdk.a.a();
            }
            try {
                if (this.w != null && this.w.size() > 0 && this.w.containsKey(MIntegralConstans.PROPERTIES_LAYOUT_TYPE)) {
                    int iIntValue = ((Integer) this.w.get(MIntegralConstans.PROPERTIES_LAYOUT_TYPE)).intValue();
                    if (iIntValue == 0) {
                        com.mintegral.msdk.a.a.a(this.w, this.x, this.y);
                    } else if (3 == iIntValue) {
                        com.mintegral.msdk.a.a.a(this.w);
                    } else if (1 == iIntValue) {
                        com.mintegral.msdk.a.a.a();
                    } else if (2 == iIntValue) {
                        com.mintegral.msdk.a.a.b();
                    } else {
                        h.d("SDKController", "unknow layout type in preload");
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static String d() {
        try {
            JSONArray jSONArray = new JSONArray();
            com.mintegral.msdk.base.controller.a.d();
            List<Long> listG = com.mintegral.msdk.base.controller.a.g();
            if (listG != null && listG.size() > 0) {
                Iterator<Long> it = listG.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next().longValue());
                }
            }
            if (jSONArray.length() > 0) {
                return com.mintegral.msdk.base.utils.l.a(jSONArray);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0007 A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x0024, B:6:0x0007), top: B:14:0x0003 }] */
    public final synchronized void a(MIntegralUser mIntegralUser) {
        if (mIntegralUser == null) {
            this.u = true;
            h.a("com.mintegral.msdk", "update mintegralUser:" + mIntegralUser);
            b(mIntegralUser);
        } else if (this.t != mIntegralUser) {
            this.u = true;
            h.a("com.mintegral.msdk", "update mintegralUser:" + mIntegralUser);
            b(mIntegralUser);
        } else {
            h.a("com.mintegral.msdk", "can't update mintegralUser");
        }
        throw th;
    }

    public final MIntegralUser c() {
        if (System.currentTimeMillis() - this.s < 259200000 || this.s == 0) {
            h.a("com.mintegral.msdk", "getMIntegralUser,user:" + this.t);
            if (this.u) {
                b(this.t);
            }
        } else {
            h.a("com.mintegral.msdk", "getMIntegralUser,expire");
            e();
        }
        return this.t;
    }

    private synchronized void b(MIntegralUser mIntegralUser) {
        this.t = mIntegralUser;
        if (this.u && this.k != null) {
            String json = MIntegralUser.toJSON(mIntegralUser);
            if (!TextUtils.isEmpty(json)) {
                s.a(this.k, "mintegral_user", json);
                this.s = System.currentTimeMillis();
                s.a(this.k, "mintegral_user_expiretime", Long.valueOf(this.s));
            } else {
                e();
            }
            h.a("com.mintegral.msdk", "writeMintegralUser,json:" + json);
            this.u = false;
        } else {
            h.a("com.mintegral.msdk", "can't write mintegralUser");
        }
    }

    private void e() {
        this.t = null;
        this.s = 0L;
        if (this.u && this.k != null) {
            h.a("com.mintegral.msdk", "clearMintegralUser");
            s.a(this.k, "mintegral_user", "");
            s.a(this.k, "mintegral_user_expiretime", 0L);
            this.u = false;
            return;
        }
        h.a("com.mintegral.msdk", "can't clear mintegralUser");
    }

    static /* synthetic */ void a(b bVar, String str) {
        if (com.mintegral.msdk.b.b.a() != null) {
            com.mintegral.msdk.b.b.a();
            if (com.mintegral.msdk.b.b.a(str)) {
                com.mintegral.msdk.b.b.a();
                if (com.mintegral.msdk.b.b.a(str, 1, (String) null)) {
                    new com.mintegral.msdk.b.c().a(bVar.k, str, bVar.o);
                    return;
                }
            }
            new com.mintegral.msdk.base.common.d.a(bVar.k).a();
        }
    }

    static /* synthetic */ boolean a(List list, String str) {
        if (list == null || !list.contains(str)) {
            return false;
        }
        h.b("SDKController", "PBTask fulllist black pb 过滤掉");
        return true;
    }

    static /* synthetic */ void a(b bVar, List list, List list2, List list3, List list4, String str, boolean z) {
        Message messageObtain = Message.obtain();
        messageObtain.obj = com.mintegral.msdk.base.entity.j.a(str, list, list2, list3, list4, z);
        messageObtain.what = 8;
        bVar.i.sendMessage(messageObtain);
        h.d("SDKController", "PBTask 上报数据");
        s.a(bVar.k, "pb_first_report", false);
        s.a(bVar.k, "pb_pre_report_time", Long.valueOf(System.currentTimeMillis()));
    }

    static /* synthetic */ void c(b bVar) {
        try {
            int iG = com.mintegral.msdk.base.utils.l.g(bVar.k);
            String strD = d();
            h.d("SDKController", "appInstallNums:" + iG + " installIds:" + strD);
            String strA = com.mintegral.msdk.base.entity.b.a(iG, strD);
            if (t.b(strA)) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = strA;
                messageObtain.what = 6;
                bVar.i.sendMessage(messageObtain);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static /* synthetic */ void d(b bVar) {
        com.mintegral.msdk.b.a aVarB;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.mintegral.msdk.b.b.a();
            com.mintegral.msdk.b.a aVarB2 = com.mintegral.msdk.b.b.b(bVar.n);
            if (aVarB2 == null) {
                com.mintegral.msdk.b.b.a();
                aVarB = com.mintegral.msdk.b.b.b();
            } else {
                aVarB = aVarB2;
            }
            long jLongValue = ((Long) s.b(bVar.k, "mintegral_setting_campaign_time", new Long(0L))).longValue();
            if (jLongValue <= 0 || jLongValue + ((long) (aVarB.K() * 1000)) <= jCurrentTimeMillis) {
                if (aVarB.I() <= 0) {
                    com.mintegral.msdk.base.b.s.a(i.a(com.mintegral.msdk.base.controller.a.d().i())).d();
                    return;
                }
                List<l> listE = com.mintegral.msdk.base.b.s.a(i.a(bVar.k)).e();
                if (listE != null && listE.size() > 0) {
                    Message messageObtain = Message.obtain();
                    messageObtain.obj = listE;
                    messageObtain.what = 7;
                    bVar.i.sendMessage(messageObtain);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
