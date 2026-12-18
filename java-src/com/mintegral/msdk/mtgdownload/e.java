package com.mintegral.msdk.mtgdownload;

import android.app.ActivityManager;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.Toast;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralCameraBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.internal.partials.MintegralNotificationsBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: compiled from: DownloadTool.java */
/* JADX INFO: loaded from: classes3.dex */
class e {
    private static final String a = null;
    private SparseArray<b> b;
    private Map<com.mintegral.msdk.mtgdownload.b.a, Messenger> c;
    private i d;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/e;-><clinit>()V");
            safedk_e_clinit_93d2526682b1f8dfe8dd5ce48f45f907();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/e;-><clinit>()V");
        }
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    static void safedk_e_clinit_93d2526682b1f8dfe8dd5ce48f45f907() {
        a = e.class.getName();
    }

    public e(SparseArray<b> sparseArray, Map<com.mintegral.msdk.mtgdownload.b.a, Messenger> map, i iVar) {
        this.b = sparseArray;
        this.c = map;
        this.d = iVar;
    }

    /* JADX INFO: compiled from: DownloadTool.java */
    /* JADX INFO: loaded from: classes2.dex */
    static class b {
        k a;
        a b;
        int c;
        int d;
        com.mintegral.msdk.mtgdownload.b.a e;
        long[] f = new long[3];

        public b(com.mintegral.msdk.mtgdownload.b.a aVar, int i) {
            this.c = i;
            this.e = aVar;
        }
    }

    /* JADX INFO: compiled from: DownloadTool.java */
    /* JADX INFO: loaded from: classes2.dex */
    static class a extends h {
        String a;
        String b;
        String c;

        public a(Context context) {
            super(context);
        }

        public final a a(CharSequence charSequence) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f.setContentText(charSequence);
            } else {
                this.b = charSequence.toString();
            }
            return this;
        }

        public final a b(CharSequence charSequence) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f.setContentTitle(charSequence);
            } else {
                this.a = charSequence.toString();
            }
            return this;
        }

        public final a a(int i) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f.setProgress(100, i, false);
            } else {
                this.c = i + "%";
            }
            return this;
        }

        public final Notification a() {
            if (Build.VERSION.SDK_INT >= 16) {
                return this.f.build();
            }
            if (Build.VERSION.SDK_INT < 16) {
                this.e = new NotificationCompat.Builder(this.d).setTicker(this.a).setContentIntent(this.g).build();
            } else {
                this.e = new Notification.Builder(this.d).setTicker(this.a).setContentIntent(this.g).build();
            }
            return this.e;
        }

        public final void a(int i, String str, PendingIntent pendingIntent) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.f.addAction(i, str, pendingIntent);
            }
        }
    }

    static int a(com.mintegral.msdk.mtgdownload.b.a aVar) {
        return Math.abs((int) (((long) ((aVar.c.hashCode() >> 2) + (aVar.d.hashCode() >> 3))) + System.currentTimeMillis()));
    }

    static void a(Context context, a aVar, int i, int i2) {
        if (Build.VERSION.SDK_INT >= 16) {
            PendingIntent pendingIntentA = j.a(context, j.a(i, "continue"));
            PendingIntent pendingIntentA2 = j.a(context, j.a(i, "cancel"));
            switch (i2) {
                case 1:
                    aVar.a(android.R.drawable.ic_media_play, f.a, pendingIntentA);
                    break;
                case 2:
                    aVar.a(android.R.drawable.ic_media_pause, f.b, pendingIntentA);
                    break;
            }
            aVar.a(android.R.drawable.ic_menu_close_clear_cancel, f.c, pendingIntentA2);
        }
    }

    static boolean a(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = context.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    final boolean a(com.mintegral.msdk.mtgdownload.b.a aVar, boolean z, Messenger messenger) {
        if (z) {
            int iNextInt = new Random().nextInt(1000);
            if (this.c != null) {
                for (com.mintegral.msdk.mtgdownload.b.a aVar2 : this.c.keySet()) {
                    com.mintegral.msdk.base.utils.h.a(a, "_" + iNextInt + " downling  " + aVar2.c + "   " + aVar2.d);
                }
            } else {
                com.mintegral.msdk.base.utils.h.a(a, "_" + iNextInt + "downling  null");
            }
        }
        if (this.c == null) {
            return false;
        }
        for (com.mintegral.msdk.mtgdownload.b.a aVar3 : this.c.keySet()) {
            if (aVar.f != null && aVar.f.equals(aVar3.f)) {
                this.c.put(aVar3, messenger);
                return true;
            }
            if (aVar3.d.equals(aVar.d)) {
                this.c.put(aVar3, messenger);
                return true;
            }
        }
        return false;
    }

    final int b(com.mintegral.msdk.mtgdownload.b.a aVar) {
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.b.size()) {
                int iKeyAt = this.b.keyAt(i2);
                if (aVar.f != null && aVar.f.equals(this.b.get(iKeyAt).e.f)) {
                    return this.b.get(iKeyAt).c;
                }
                if (!this.b.get(iKeyAt).e.d.equals(aVar.d)) {
                    i = i2 + 1;
                } else {
                    return this.b.get(iKeyAt).c;
                }
            } else {
                return -1;
            }
        }
    }

    final void a(Context context, int i) {
        NotificationManager notificationManager = (NotificationManager) context.getApplicationContext().getSystemService("notification");
        b bVar = this.b.get(i);
        if (bVar != null) {
            com.mintegral.msdk.base.utils.h.a(a, "download service clear cache " + bVar.e.c);
            if (bVar.a != null) {
                bVar.a.a(2);
            }
            MintegralNotificationsBridge.notificationManagerCancel(notificationManager, bVar.c);
            if (this.c.containsKey(bVar.e)) {
                this.c.remove(bVar.e);
            }
            SparseArray<b> sparseArray = this.b;
            if (sparseArray.indexOfKey(bVar.c) >= 0) {
                sparseArray.remove(bVar.c);
            }
            this.d.b(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0163 A[Catch: Exception -> 0x00a6, RemoteException -> 0x0176, TryCatch #7 {RemoteException -> 0x0176, blocks: (B:44:0x0159, B:46:0x0163, B:47:0x0170), top: B:79:0x0159, outer: #6 }] */
    final boolean a(com.mintegral.msdk.mtgdownload.c cVar, Intent intent) {
        Message messageObtain;
        try {
            Context applicationContext = cVar.e().getApplicationContext();
            String string = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent).getString("com.mintegral.msdk.broadcast.download.msg");
            if (string == null) {
                return false;
            }
            String[] strArrSplit = string.split(":");
            int i = Integer.parseInt(strArrSplit[0]);
            String strTrim = strArrSplit[1].trim();
            if (i != 0 && !TextUtils.isEmpty(strTrim) && this.b.indexOfKey(i) >= 0) {
                b bVar = this.b.get(i);
                k kVar = bVar.a;
                if ("continue".equals(strTrim)) {
                    if (kVar == null) {
                        com.mintegral.msdk.base.utils.h.a(a, "Receive action do play click.");
                        if (!b(applicationContext)) {
                            Toast.makeText(applicationContext, f.d, 1).show();
                            return false;
                        }
                        k kVar2 = new k(cVar, bVar.e, i, bVar.d);
                        bVar.a = kVar2;
                        MintegralThreadBridge.threadStart(kVar2);
                        Message messageObtain2 = Message.obtain();
                        messageObtain2.what = 2;
                        messageObtain2.arg1 = 7;
                        messageObtain2.arg2 = i;
                        try {
                            if (this.c.get(bVar.e) != null) {
                                this.c.get(bVar.e).send(messageObtain2);
                            }
                        } catch (RemoteException e) {
                            com.mintegral.msdk.base.utils.h.c(a, "", e);
                        }
                        return true;
                    }
                    com.mintegral.msdk.base.utils.h.a(a, "Receive action do play click.");
                    kVar.a(1);
                    bVar.a = null;
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    NotificationManager notificationManager = (NotificationManager) applicationContext2.getSystemService("notification");
                    b bVar2 = this.b.get(i);
                    bVar2.b.b();
                    a(applicationContext2, bVar2.b, i, 1);
                    bVar2.b.b(f.g + bVar2.e.c).a(false).b(true);
                    MintegralNotificationsBridge.notificationManagerNotify(notificationManager, i, bVar2.b.a());
                    Message messageObtain3 = Message.obtain();
                    messageObtain3.what = 2;
                    messageObtain3.arg1 = 6;
                    messageObtain3.arg2 = i;
                    try {
                        if (this.c.get(bVar.e) != null) {
                            this.c.get(bVar.e).send(messageObtain3);
                        }
                    } catch (RemoteException e2) {
                        com.mintegral.msdk.base.utils.h.c(a, "", e2);
                    }
                    return true;
                }
                if ("cancel".equals(strTrim)) {
                    com.mintegral.msdk.base.utils.h.a(a, "Receive action do stop click.");
                    if (kVar != null) {
                        try {
                            kVar.a(2);
                            messageObtain = Message.obtain();
                            messageObtain.what = 5;
                            messageObtain.arg1 = 5;
                            messageObtain.arg2 = i;
                            try {
                                if (this.c.get(bVar.e) != null) {
                                    this.c.get(bVar.e).send(messageObtain);
                                }
                                a(applicationContext, i);
                            } catch (RemoteException e3) {
                                a(applicationContext, i);
                            }
                        } catch (Exception e4) {
                            Message messageObtain4 = Message.obtain();
                            messageObtain4.what = 5;
                            messageObtain4.arg1 = 5;
                            messageObtain4.arg2 = i;
                            try {
                                if (this.c.get(bVar.e) != null) {
                                    this.c.get(bVar.e).send(messageObtain4);
                                }
                                a(applicationContext, i);
                            } catch (RemoteException e5) {
                                a(applicationContext, i);
                            }
                        } catch (Throwable th) {
                            Message messageObtain5 = Message.obtain();
                            messageObtain5.what = 5;
                            messageObtain5.arg1 = 5;
                            messageObtain5.arg2 = i;
                            try {
                                if (this.c.get(bVar.e) != null) {
                                    this.c.get(bVar.e).send(messageObtain5);
                                }
                                a(applicationContext, i);
                            } catch (RemoteException e6) {
                                a(applicationContext, i);
                            }
                            throw th;
                        }
                    } else {
                        messageObtain = Message.obtain();
                        messageObtain.what = 5;
                        messageObtain.arg1 = 5;
                        messageObtain.arg2 = i;
                        if (this.c.get(bVar.e) != null) {
                            this.c.get(bVar.e).send(messageObtain);
                        }
                        a(applicationContext, i);
                    }
                    return true;
                }
                e.printStackTrace();
            }
            return false;
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: DownloadTool.java */
    /* JADX INFO: loaded from: classes2.dex */
    class c extends AsyncTask<String, Void, Integer> {
        public int a;
        public String b;
        private com.mintegral.msdk.mtgdownload.b.a d;
        private Context e;
        private NotificationManager f;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.mintegral.msdk");
            MintegralCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        public static Intent safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(Intent p0, Uri p1, String p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setDataAndType(p1, p2);
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(Integer num) {
            Notification notificationBuild;
            if (num.intValue() == 1) {
                Intent intent = new Intent("android.intent.action.VIEW");
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(intent, Uri.fromFile(new File(this.b)), "application/vnd.android.package-archive");
                PendingIntent activity = PendingIntent.getActivity(this.e, 0, intent, C.SAMPLE_FLAG_DECODE_ONLY);
                if (Build.VERSION.SDK_INT < 16) {
                    notificationBuild = new NotificationCompat.Builder(this.e).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.h).setWhen(System.currentTimeMillis()).setContentIntent(activity).build();
                } else {
                    notificationBuild = new Notification.Builder(this.e).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.h).setWhen(System.currentTimeMillis()).setContentIntent(activity).build();
                }
                notificationBuild.flags = 16;
                MintegralNotificationsBridge.notificationManagerNotify(this.f, this.a + 1, notificationBuild);
                if (e.a(this.e)) {
                    MintegralNotificationsBridge.notificationManagerCancel(this.f, this.a + 1);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.e, intent);
                }
                Bundle bundle = new Bundle();
                bundle.putString("filename", this.b);
                Message messageObtain = Message.obtain();
                messageObtain.what = 5;
                messageObtain.arg1 = 1;
                messageObtain.arg2 = this.a;
                messageObtain.setData(bundle);
                try {
                    if (e.this.c.get(this.d) != null) {
                        ((Messenger) e.this.c.get(this.d)).send(messageObtain);
                    }
                    e.this.a(this.e, this.a);
                    return;
                } catch (RemoteException e) {
                    e.this.a(this.e, this.a);
                    return;
                }
            }
            MintegralNotificationsBridge.notificationManagerCancel(this.f, this.a + 1);
            Bundle bundle2 = new Bundle();
            bundle2.putString("filename", this.b);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 5;
            messageObtain2.arg1 = 3;
            messageObtain2.arg2 = this.a;
            messageObtain2.setData(bundle2);
            try {
                if (e.this.c.get(this.d) != null) {
                    ((Messenger) e.this.c.get(this.d)).send(messageObtain2);
                }
                e.this.a(this.e, this.a);
            } catch (RemoteException e2) {
                e.this.a(this.e, this.a);
            }
        }

        public c(Context context, int i, com.mintegral.msdk.mtgdownload.b.a aVar, String str) {
            this.e = context.getApplicationContext();
            this.f = (NotificationManager) this.e.getSystemService("notification");
            this.a = i;
            this.d = aVar;
            this.b = str;
        }

        @Override // android.os.AsyncTask
        protected final void onPreExecute() {
            super.onPreExecute();
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ Integer doInBackground(String[] strArr) {
            return 1;
        }
    }

    public static boolean b(Context context) {
        try {
            return context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && MintegralNetworkBridge.networkInfoIsConnectedOrConnecting(MintegralNetworkBridge.connectivityManagerGetActiveNetworkInfo((ConnectivityManager) context.getSystemService("connectivity")));
        } catch (Exception e) {
            return false;
        }
    }

    public static String a(File file) {
        byte[] bArr = new byte[1024];
        try {
            if (!file.isFile()) {
                return "";
            }
            MessageDigest messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
            FileInputStream fileInputStreamFileInputStreamCtor = MintegralFilesBridge.fileInputStreamCtor(file);
            while (true) {
                int iFileInputStreamRead = MintegralFilesBridge.fileInputStreamRead(fileInputStreamFileInputStreamCtor, bArr, 0, 1024);
                if (iFileInputStreamRead != -1) {
                    messageDigest.update(bArr, 0, iFileInputStreamRead);
                } else {
                    fileInputStreamFileInputStreamCtor.close();
                    return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
            messageDigest.reset();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                stringBuffer.append(String.format("%02X", Byte.valueOf(b2)));
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            return str.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
        }
    }

    public static String a() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date());
    }

    private static boolean a(String str, int i) {
        try {
            Class.forName("android.os.FileUtils").getMethod("setPermissions", String.class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, str, Integer.valueOf(i), -1, -1);
            return true;
        } catch (ClassNotFoundException e) {
            com.mintegral.msdk.base.utils.h.a(a, "error when set permissions:", e);
            return false;
        } catch (IllegalAccessException e2) {
            com.mintegral.msdk.base.utils.h.a(a, "error when set permissions:", e2);
            return false;
        } catch (IllegalArgumentException e3) {
            com.mintegral.msdk.base.utils.h.a(a, "error when set permissions:", e3);
            return false;
        } catch (NoSuchMethodException e4) {
            com.mintegral.msdk.base.utils.h.a(a, "error when set permissions:", e4);
            return false;
        } catch (InvocationTargetException e5) {
            com.mintegral.msdk.base.utils.h.a(a, "error when set permissions:", e5);
            return false;
        }
    }

    protected static boolean b(String str) {
        return a(str, 438);
    }

    private static String[] d(Context context) {
        ConnectivityManager connectivityManager;
        String[] strArr = {"Unknown", "Unknown"};
        try {
            if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0 || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
                strArr[0] = "Unknown";
            } else if (MintegralNetworkBridge.connectivityManagerGetNetworkInfo(connectivityManager, 1).getState() == NetworkInfo.State.CONNECTED) {
                strArr[0] = "Wi-Fi";
            } else {
                NetworkInfo networkInfoConnectivityManagerGetNetworkInfo = MintegralNetworkBridge.connectivityManagerGetNetworkInfo(connectivityManager, 0);
                if (networkInfoConnectivityManagerGetNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    strArr[0] = "2G/3G";
                    strArr[1] = networkInfoConnectivityManagerGetNetworkInfo.getSubtypeName();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return strArr;
    }

    public static boolean c(Context context) {
        return "Wi-Fi".equals(d(context)[0]);
    }

    public static File a(String str, Context context, boolean[] zArr) throws IOException {
        if (Environment.getExternalStorageState().equals("mounted")) {
            File file = new File(com.mintegral.msdk.base.common.b.e.b(com.mintegral.msdk.base.common.b.c.h) + "/download/.mtg" + str);
            MintegralFilesBridge.fileMkdirs(file);
            if (MintegralFilesBridge.fileExists(file)) {
                zArr[0] = true;
                return file;
            }
        }
        String absolutePath = context.getCacheDir().getAbsolutePath();
        MintegralFilesBridge.fileMkdir(new File(absolutePath));
        a(absolutePath, IronSourceError.ERROR_CODE_KEY_NOT_SET);
        String str2 = absolutePath + "/mtgdownload";
        MintegralFilesBridge.fileMkdir(new File(str2));
        a(str2, IronSourceError.ERROR_CODE_KEY_NOT_SET);
        File file2 = new File(str2);
        zArr[0] = false;
        return file2;
    }
}
