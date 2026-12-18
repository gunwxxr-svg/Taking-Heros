package com.mintegral.msdk.mtgdownload;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Debug;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import android.support.v4.app.NotificationCompat;
import android.util.SparseArray;
import android.widget.Toast;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.mintegral.msdk.mtgdownload.e.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralCameraBridge;
import com.safedk.android.internal.partials.MintegralNotificationsBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: DownloadProvider.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static final String a = null;
    public static boolean b;
    protected static Map<com.mintegral.msdk.mtgdownload.b.a, Messenger> c;
    protected static SparseArray<e.b> d;
    private NotificationManager g;
    private e h;
    private i i;
    private Handler j;
    private Service l;
    final Messenger e = new Messenger(new b());
    private boolean k = true;
    SparseArray<Long> f = new SparseArray<>();

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/c;-><clinit>()V");
            safedk_c_clinit_bf5e51aeebb900a29c08ef211629d6d7();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/c;-><clinit>()V");
        }
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    static void safedk_c_clinit_bf5e51aeebb900a29c08ef211629d6d7() {
        a = c.class.getSimpleName();
        b = false;
        c = new HashMap();
        d = new SparseArray<>();
    }

    public final IBinder a() {
        com.mintegral.msdk.base.utils.h.a(a, "onBind ");
        return this.e.getBinder();
    }

    public final int a(Intent intent) {
        if (intent != null && safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent) != null) {
            this.h.a(this, intent);
        }
        if (Build.VERSION.SDK_INT >= 19 && (this.i.b() || this.k)) {
            try {
                Intent intent2 = new Intent(this.l.getApplicationContext(), getClass());
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent2, this.l.getPackageName());
                ((AlarmManager) this.l.getApplicationContext().getSystemService(NotificationCompat.CATEGORY_ALARM)).set(3, SystemClock.elapsedRealtime() + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, PendingIntent.getService(this.l.getApplicationContext(), 1, intent2, 1073741824));
            } catch (Exception e) {
            }
        }
        if (this.k) {
            f();
            this.k = false;
        }
        return 1;
    }

    public final void b() {
        if (b) {
            Debug.waitForDebugger();
        }
        this.g = (NotificationManager) this.l.getSystemService("notification");
        this.i = new i(this.l);
        this.h = new e(d, c, this.i);
        this.j = new a();
    }

    public final void c() {
        try {
            d.a(this.l.getApplicationContext()).a();
            d.a(this.l.getApplicationContext()).finalize();
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.d(a, e.getMessage());
        }
    }

    private void f() {
        Iterator<Integer> it = this.i.a().iterator();
        while (it.hasNext()) {
            MintegralNotificationsBridge.notificationManagerCancel(this.g, it.next().intValue());
        }
    }

    public final void a(int i) {
        int i2;
        if (d.indexOfKey(i) >= 0) {
            e.b bVar = d.get(i);
            long[] jArr = bVar.f;
            if (jArr == null || jArr[1] <= 0) {
                i2 = 0;
            } else {
                i2 = (int) ((jArr[0] / jArr[1]) * 100.0f);
                if (i2 > 100) {
                    i2 = 99;
                }
            }
            if (!bVar.e.n) {
                this.f.put(i, -1L);
                Service service = this.l;
                com.mintegral.msdk.mtgdownload.b.a aVar = bVar.e;
                Context applicationContext = service.getApplicationContext();
                e.a aVar2 = new e.a(applicationContext);
                aVar2.c(f.e).c().a(PendingIntent.getActivity(applicationContext, 0, new Intent(), C.SAMPLE_FLAG_DECODE_ONLY)).a(System.currentTimeMillis());
                aVar2.b(f.f + aVar.c).a(i2 + "%").a(i2);
                if (aVar.m) {
                    aVar2.b();
                    e.a(applicationContext, aVar2, i, 2);
                }
                aVar2.a(true).b(false);
                bVar.b = aVar2;
                MintegralNotificationsBridge.notificationManagerNotify(this.g, i, aVar2.a());
            }
        }
    }

    public final void a(int i, int i2) {
        if (d.indexOfKey(i) >= 0) {
            e.b bVar = d.get(i);
            com.mintegral.msdk.mtgdownload.b.a aVar = bVar.e;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!aVar.n && jCurrentTimeMillis - this.f.get(i).longValue() > 500) {
                this.f.put(i, Long.valueOf(jCurrentTimeMillis));
                e.a aVar2 = bVar.b;
                aVar2.a(i2).a(String.valueOf(i2) + "%");
                MintegralNotificationsBridge.notificationManagerNotify(this.g, i, aVar2.a());
            }
            com.mintegral.msdk.base.utils.h.a(a, String.format("%3$10s Notification: mNotificationId = %1$15s\t|\tprogress = %2$15s", Integer.valueOf(i), Integer.valueOf(i2), aVar.c));
        }
    }

    public final void a(int i, String str) {
        e.b bVar;
        if (d.indexOfKey(i) >= 0 && (bVar = d.get(i)) != null) {
            com.mintegral.msdk.mtgdownload.b.a aVar = bVar.e;
            d.a(this.l).a(aVar.b, aVar.d, 100);
            Bundle bundle = new Bundle();
            bundle.putString("filename", str);
            if (aVar.b.equalsIgnoreCase("delta_update")) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 6;
                messageObtain.arg1 = 1;
                messageObtain.obj = aVar;
                messageObtain.arg2 = i;
                messageObtain.setData(bundle);
                this.j.sendMessage(messageObtain);
                return;
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 5;
            messageObtain2.arg1 = 1;
            messageObtain2.obj = aVar;
            messageObtain2.arg2 = i;
            messageObtain2.setData(bundle);
            this.j.sendMessage(messageObtain2);
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 5;
            messageObtain3.arg1 = 1;
            messageObtain3.arg2 = i;
            messageObtain3.setData(bundle);
            try {
                if (c.get(aVar) != null) {
                    c.get(aVar).send(messageObtain3);
                }
                this.h.a(this.l, i);
            } catch (RemoteException e) {
                this.h.a(this.l, i);
            }
        }
    }

    public final void b(int i) {
        if (d.indexOfKey(i) >= 0) {
            this.h.a(this.l, i);
        }
    }

    /* JADX INFO: compiled from: DownloadProvider.java */
    /* JADX INFO: loaded from: classes.dex */
    class b extends Handler {
        public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        b() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                com.mintegral.msdk.base.utils.h.a(c.a, "IncomingHandler(msg.what:" + message.what + " msg.arg1:" + message.arg1 + " msg.arg2:" + message.arg2 + " msg.replyTo:" + message.replyTo);
                switch (message.what) {
                    case 4:
                        Bundle data = message.getData();
                        com.mintegral.msdk.base.utils.h.a(c.a, "IncomingHandler(msg.getData():" + data);
                        com.mintegral.msdk.mtgdownload.b.a aVar = new com.mintegral.msdk.mtgdownload.b.a(data.getString("mComponentName"), data.getString("mTitle"), data.getString("mUrl"));
                        aVar.e = data.getString("mMd5");
                        aVar.f = data.getString("mTargetMd5");
                        aVar.a = data.getString("mReqClz");
                        aVar.g = data.getStringArray("succUrls");
                        aVar.i = data.getStringArray("faiUrls");
                        aVar.j = data.getStringArray("startUrls");
                        aVar.k = data.getStringArray("pauseUrls");
                        aVar.l = data.getStringArray("cancelUrls");
                        aVar.h = data.getStringArray("carryonUrls");
                        aVar.m = data.getBoolean("rich_notification");
                        aVar.n = data.getBoolean("mSilent");
                        aVar.o = data.getBoolean("mWifiOnly");
                        if (!c.this.h.a(aVar, c.b, message.replyTo)) {
                            if (!e.b(c.this.l)) {
                                Toast.makeText(c.this.l, f.d, 0).show();
                                Message messageObtain = Message.obtain();
                                messageObtain.what = 2;
                                messageObtain.arg1 = 4;
                                messageObtain.arg2 = 0;
                                try {
                                    message.replyTo.send(messageObtain);
                                    return;
                                } catch (RemoteException e) {
                                    e.printStackTrace();
                                    return;
                                }
                            }
                            c.c.put(aVar, message.replyTo);
                            Message messageObtain2 = Message.obtain();
                            messageObtain2.what = 1;
                            messageObtain2.arg1 = 1;
                            messageObtain2.arg2 = 0;
                            try {
                                message.replyTo.send(messageObtain2);
                                break;
                            } catch (RemoteException e2) {
                                e2.printStackTrace();
                            }
                            c.a(c.this, aVar);
                            return;
                        }
                        com.mintegral.msdk.base.utils.h.b(c.a, aVar.c + " is already in downloading list. ");
                        int iB = c.this.h.b(aVar);
                        if (iB == -1 || c.d.get(iB).a != null) {
                            Toast.makeText(c.this.l, f.i, 0).show();
                            Message messageObtain3 = Message.obtain();
                            messageObtain3.what = 2;
                            messageObtain3.arg1 = 2;
                            messageObtain3.arg2 = 0;
                            try {
                                message.replyTo.send(messageObtain3);
                                return;
                            } catch (RemoteException e3) {
                                e3.printStackTrace();
                                return;
                            }
                        }
                        String strA = j.a(iB, "continue");
                        Intent intent = new Intent(c.this.l, (Class<?>) c.class);
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.mintegral.msdk.broadcast.download.msg", strA);
                        c.this.h.a(c.this, intent);
                        return;
                    default:
                        super.handleMessage(message);
                        return;
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            e4.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: DownloadProvider.java */
    /* JADX INFO: loaded from: classes.dex */
    class a extends Handler {
        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        public static Intent safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(Intent p0, Uri p1, String p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setDataAndType(p1, p2);
        }

        public static void safedk_Service_startActivity_691ead2202af0c751835e3293627eb0a(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Service;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.mintegral.msdk");
            MintegralCameraBridge.activityStartActivity(p0, p1);
        }

        a() {
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Notification notificationBuild;
            Notification notificationBuild2;
            switch (message.what) {
                case 5:
                    com.mintegral.msdk.mtgdownload.b.a aVar = (com.mintegral.msdk.mtgdownload.b.a) message.obj;
                    int i = message.arg2;
                    try {
                        String string = message.getData().getString("filename");
                        com.mintegral.msdk.base.utils.h.a(c.a, "Cancel old notification....");
                        Intent intent = new Intent("android.intent.action.VIEW");
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                        safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(intent, Uri.fromFile(new File(string)), "application/vnd.android.package-archive");
                        PendingIntent activity = PendingIntent.getActivity(c.this.l, 0, intent, C.SAMPLE_FLAG_DECODE_ONLY);
                        if (aVar.n) {
                            if (Build.VERSION.SDK_INT < 16) {
                                notificationBuild2 = new NotificationCompat.Builder(c.this.l).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.k).setWhen(System.currentTimeMillis()).setContentIntent(activity).build();
                            } else {
                                notificationBuild2 = new Notification.Builder(c.this.l).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.k).setWhen(System.currentTimeMillis()).setContentIntent(activity).build();
                            }
                        } else if (Build.VERSION.SDK_INT < 16) {
                            notificationBuild2 = new NotificationCompat.Builder(c.this.l).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.j).setWhen(System.currentTimeMillis()).setContentIntent(activity).build();
                        } else {
                            notificationBuild2 = new Notification.Builder(c.this.l).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.j).setWhen(System.currentTimeMillis()).setContentIntent(activity).build();
                        }
                        notificationBuild2.flags = 16;
                        MintegralNotificationsBridge.notificationManagerNotify(c.this.g, i + 1, notificationBuild2);
                        com.mintegral.msdk.base.utils.h.a(c.a, "Show new  notification....");
                        e unused = c.this.h;
                        boolean zA = e.a(c.this.l);
                        com.mintegral.msdk.base.utils.h.a(c.a, String.format("isAppOnForeground = %1$B", Boolean.valueOf(zA)));
                        if (zA && !aVar.n) {
                            MintegralNotificationsBridge.notificationManagerCancel(c.this.g, i + 1);
                            safedk_Service_startActivity_691ead2202af0c751835e3293627eb0a(c.this.l, intent);
                        }
                        com.mintegral.msdk.base.utils.h.b(c.a, String.format("%1$10s downloaded. Saved to: %2$s", aVar.c, string));
                    } catch (Exception e) {
                        com.mintegral.msdk.base.utils.h.d(c.a, "can not install. " + e.getMessage());
                        MintegralNotificationsBridge.notificationManagerCancel(c.this.g, i + 1);
                        return;
                    }
                    break;
                case 6:
                    com.mintegral.msdk.mtgdownload.b.a aVar2 = (com.mintegral.msdk.mtgdownload.b.a) message.obj;
                    int i2 = message.arg2;
                    String string2 = message.getData().getString("filename");
                    MintegralNotificationsBridge.notificationManagerCancel(c.this.g, i2);
                    PendingIntent activity2 = PendingIntent.getActivity(c.this.l, 0, new Intent(), C.SAMPLE_FLAG_DECODE_ONLY);
                    if (Build.VERSION.SDK_INT < 16) {
                        notificationBuild = new NotificationCompat.Builder(c.this.l).setSmallIcon(android.R.drawable.stat_sys_download).setTicker(f.l).setWhen(System.currentTimeMillis()).setContentIntent(activity2).build();
                    } else {
                        notificationBuild = new Notification.Builder(c.this.l).setSmallIcon(android.R.drawable.stat_sys_download).setTicker(f.l).setWhen(System.currentTimeMillis()).setContentIntent(activity2).build();
                    }
                    MintegralNotificationsBridge.notificationManagerNotify(c.this.g, i2 + 1, notificationBuild);
                    String strReplace = string2.replace(".patch", ".apk");
                    String strA = com.mintegral.msdk.mtgdownload.a.a(c.this.l);
                    e eVar = c.this.h;
                    eVar.getClass();
                    MintegralThreadBridge.asyncTaskExecute(eVar.new c(c.this.l, i2, aVar2, strReplace), strA, strReplace, string2);
                    break;
            }
        }
    }

    public final e d() {
        return this.h;
    }

    public final void a(Service service) {
        this.l = service;
    }

    public final Service e() {
        return this.l;
    }

    static /* synthetic */ void a(c cVar, com.mintegral.msdk.mtgdownload.b.a aVar) {
        int i = 0;
        com.mintegral.msdk.base.utils.h.a(a, "startDownload([mComponentName:" + aVar.b + " mTitle:" + aVar.c + " mUrl:" + aVar.d + "])");
        int iA = e.a(aVar);
        k kVar = new k(cVar, aVar, iA, 0);
        e.b bVar = new e.b(aVar, iA);
        cVar.i.a(iA);
        d.put(bVar.c, bVar);
        bVar.a = kVar;
        MintegralThreadBridge.threadStart(kVar);
        if (b) {
            int size = c.size();
            int size2 = d.size();
            com.mintegral.msdk.base.utils.h.b(a, "Client size =" + size + "   cacheSize = " + size2);
            if (size != size2) {
                throw new RuntimeException("Client size =" + size + "   cacheSize = " + size2);
            }
        }
        if (!b) {
            return;
        }
        while (true) {
            int i2 = i;
            if (i2 >= d.size()) {
                return;
            }
            com.mintegral.msdk.base.utils.h.a(a, "Running task " + d.valueAt(i2).e.c);
            i = i2 + 1;
        }
    }
}
