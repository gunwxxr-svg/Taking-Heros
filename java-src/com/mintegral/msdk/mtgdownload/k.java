package com.mintegral.msdk.mtgdownload;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.support.v4.app.NotificationCompat;
import android.widget.Toast;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.internal.partials.MintegralNotificationsBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: compiled from: WorkThread.java */
/* JADX INFO: loaded from: classes3.dex */
class k extends Thread {
    private static final String a = null;
    private static Boolean n;
    private c b;
    private Context c;
    private boolean d;
    private File e;
    private int f;
    private long g;
    private long h;
    private int i = -1;
    private int j;
    private Handler k;
    private b.a l;
    private NotificationManager m;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/k;-><clinit>()V");
            safedk_k_clinit_addc9937c057a749ff613da4087aa69a();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/k;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    static void safedk_k_clinit_addc9937c057a749ff613da4087aa69a() {
        a = k.class.getSimpleName();
        n = false;
    }

    public k(c cVar, b.a aVar, int i, int i2) {
        String str;
        long[] jArr;
        this.f = 0;
        this.g = -1L;
        this.h = -1L;
        this.b = cVar;
        this.c = cVar.e().getApplicationContext();
        this.l = aVar;
        this.f = i2;
        this.m = (NotificationManager) cVar.e().getSystemService("notification");
        this.k = new Handler(this.b.e().getMainLooper());
        try {
            if (c.d.indexOfKey(i) >= 0 && (jArr = c.d.get(i).f) != null && jArr.length > 1) {
                this.g = jArr[0];
                this.h = jArr[1];
            }
            this.j = i;
            boolean[] zArr = new boolean[1];
            this.e = e.a("/apk", this.c, zArr);
            this.d = zArr[0];
            b.a aVar2 = this.l;
            if (aVar2.f != null) {
                str = aVar2.f + ".apk.tmp";
            } else {
                str = e.a(aVar2.d) + ".apk.tmp";
            }
            this.e = new File(this.e, aVar2.b.equalsIgnoreCase("delta_update") ? str.replace(".apk", ".patch") : str);
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.c(a, e.getMessage(), e);
            this.b.b(this.j);
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        this.f = 0;
        try {
            if (this.b != null) {
                this.b.a(this.j);
            }
            a(this.g > 0);
            if (c.c.size() <= 0) {
                this.b.e().stopSelf();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(int i) {
        this.i = i;
    }

    /* JADX WARN: Code duplicated, block: B:194:0x05a6 A[Catch: all -> 0x0586, TRY_LEAVE, TryCatch #26 {all -> 0x0586, blocks: (B:50:0x0204, B:52:0x0215, B:55:0x0237, B:188:0x056a, B:192:0x058b, B:193:0x05a5, B:194:0x05a6, B:195:0x05bd, B:197:0x05c3, B:199:0x05d0, B:205:0x05ea, B:206:0x05ef, B:207:0x0634, B:212:0x0676, B:216:0x0681, B:202:0x05d7, B:54:0x021b, B:187:0x0567), top: B:307:0x0204, inners: #12, #15, #31 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x05c3 A[Catch: all -> 0x0586, InterruptedException -> 0x05d6, TryCatch #15 {InterruptedException -> 0x05d6, blocks: (B:195:0x05bd, B:197:0x05c3, B:199:0x05d0, B:205:0x05ea, B:206:0x05ef, B:207:0x0634, B:212:0x0676, B:216:0x0681), top: B:290:0x05bd, outer: #26 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x05d0 A[Catch: all -> 0x0586, InterruptedException -> 0x05d6, TRY_LEAVE, TryCatch #15 {InterruptedException -> 0x05d6, blocks: (B:195:0x05bd, B:197:0x05c3, B:199:0x05d0, B:205:0x05ea, B:206:0x05ef, B:207:0x0634, B:212:0x0676, B:216:0x0681), top: B:290:0x05bd, outer: #26 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:206:0x05ef A[Catch: all -> 0x0586, InterruptedException -> 0x05d6, TryCatch #15 {InterruptedException -> 0x05d6, blocks: (B:195:0x05bd, B:197:0x05c3, B:199:0x05d0, B:205:0x05ea, B:206:0x05ef, B:207:0x0634, B:212:0x0676, B:216:0x0681), top: B:290:0x05bd, outer: #26 }] */
    /* JADX WARN: Code duplicated, block: B:210:0x063d A[Catch: all -> 0x067f, TryCatch #21 {, blocks: (B:208:0x0635, B:210:0x063d, B:211:0x0675), top: B:297:0x0635 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x049e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0253 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x04a3 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x0635 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x030d A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0308 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0258 A[DONT_GENERATE, EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:? A[SYNTHETIC] */
    private void a(boolean z) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        InputStream inputStream;
        InputStream inputStream2;
        IOException iOException;
        int i;
        final String str;
        InputStream inputStreamUrlConnectionGetInputStream;
        byte[] bArr;
        int i2;
        boolean z2;
        int i3;
        String strFileGetName = MintegralFilesBridge.fileGetName(this.e);
        try {
            fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(this.e, true);
            try {
                if (!this.d && !e.b(this.e.getAbsolutePath())) {
                    fileOutputStreamFileOutputStreamCtor.close();
                    fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.contextOpenFileOutput(this.c, strFileGetName, 32771);
                    this.e = this.c.getFileStreamPath(strFileGetName);
                }
                com.mintegral.msdk.base.utils.h.a(a, String.format("saveAPK: url = %1$15s\t|\tfilename = %2$15s", this.l.d, this.e.getAbsolutePath()));
                URL url = new URL(this.l.d);
                File file = this.e;
                HttpURLConnection httpURLConnection = (HttpURLConnection) MintegralNetworkBridge.urlOpenConnection(url);
                httpURLConnection.setRequestMethod(Values.GET);
                httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                httpURLConnection.addRequestProperty("Connection", "keep-alive");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(10000);
                if (MintegralFilesBridge.fileExists(file) && MintegralFilesBridge.fileLength(file) > 0) {
                    com.mintegral.msdk.base.utils.h.a(a, String.format(this.l.c + " getFileLength: %1$15s", Long.valueOf(MintegralFilesBridge.fileLength(file))));
                    httpURLConnection.setRequestProperty("Range", "bytes=" + MintegralFilesBridge.fileLength(file) + "-");
                }
                httpURLConnection.setRequestMethod(Values.GET);
                try {
                    MintegralNetworkBridge.urlConnectionConnect(httpURLConnection);
                    while (true) {
                        if (this.i >= 0 || (i3 = inputStreamUrlConnectionGetInputStream.read(bArr)) <= 0) {
                            z2 = true;
                            break;
                        }
                        MintegralFilesBridge.fileOutputStreamWrite(fileOutputStreamFileOutputStreamCtor, bArr, 0, i3);
                        this.g += (long) i3;
                        i2++;
                        if (i2 % 50 == 0) {
                            if (!e.b(this.c)) {
                                z2 = false;
                                break;
                            }
                            if (!e.c(this.c) && this.l.o) {
                                com.mintegral.msdk.base.utils.h.d(a, "no wifi");
                                throw new IOException("no wifi");
                            }
                            int i4 = (int) ((this.g * 100.0f) / this.h);
                            int i5 = i4 > 100 ? 99 : i4;
                            if (this.b != null) {
                                this.b.a(this.j, i5);
                            }
                            try {
                                if (c.c.get(this.l) != null) {
                                    c.c.get(this.l).send(Message.obtain(null, 3, i5, 0));
                                }
                            } catch (DeadObjectException e) {
                                com.mintegral.msdk.base.utils.h.d(a, String.format("Service Client for downloading %1$15s is dead. Removing messenger from the service", this.l.c));
                                c.c.put(this.l, null);
                            }
                            d.a(this.c).a(this.l.b, this.l.d, i5);
                        }
                    }
                } catch (FileNotFoundException e2) {
                    MintegralFilesBridge.fileDelete(this.e);
                }
                inputStreamUrlConnectionGetInputStream = MintegralNetworkBridge.urlConnectionGetInputStream(httpURLConnection);
                if (!z) {
                    long jFileLength = 0;
                    try {
                        if (MintegralFilesBridge.fileExists(this.e) && MintegralFilesBridge.fileLength(this.e) > 0) {
                            jFileLength = 0 + MintegralFilesBridge.fileLength(this.e);
                        }
                        this.g = jFileLength;
                        this.h = jFileLength + ((long) httpURLConnection.getContentLength());
                        com.mintegral.msdk.base.utils.h.a(a, String.format("getFileLength: %1$15s", Long.valueOf(this.g)));
                        com.mintegral.msdk.base.utils.h.a(a, String.format("getConnectionLength: %1$15s", Integer.valueOf(httpURLConnection.getContentLength())));
                        com.mintegral.msdk.base.utils.h.a(a, String.format("getContentLength: %1$15s", Long.valueOf(this.h)));
                    } catch (IOException e3) {
                        iOException = e3;
                        inputStream = inputStreamUrlConnectionGetInputStream;
                        try {
                            com.mintegral.msdk.base.utils.h.d(a, "下载发生错误。");
                            i = this.f + 1;
                            this.f = i;
                            if (i > 3) {
                                com.mintegral.msdk.base.utils.h.a(a, "wait for repeating Test network repeat count=" + this.f);
                                try {
                                    if (this.l.m) {
                                        e.b bVar = c.d.get(this.j);
                                        bVar.f[0] = this.g;
                                        bVar.f[1] = this.h;
                                        bVar.f[2] = this.f;
                                        String strA = j.a(this.j, "continue");
                                        Intent intent = new Intent(this.c, (Class<?>) c.class);
                                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.mintegral.msdk.broadcast.download.msg", strA);
                                        this.b.d().a(this.b, intent);
                                        str = f.n;
                                        synchronized (n) {
                                            if (!n.booleanValue()) {
                                                com.mintegral.msdk.base.utils.h.a(a, "show single toast.[" + str + Constants.RequestParameters.RIGHT_BRACKETS);
                                                n = true;
                                                this.k.post(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.2
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Toast.makeText(k.this.c, str, 0).show();
                                                    }
                                                });
                                                this.k.postDelayed(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.3
                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        Boolean unused = k.n = false;
                                                    }
                                                }, 1200L);
                                            }
                                            com.mintegral.msdk.base.utils.h.a(a, "changed play state button on op-notification.");
                                        }
                                    } else {
                                        Thread.sleep(8000L);
                                        if (this.h < 1) {
                                            a(false);
                                        } else {
                                            a(true);
                                        }
                                    }
                                } catch (InterruptedException e4) {
                                    a(e4);
                                    this.b.d().a(this.c, this.j);
                                }
                            } else {
                                com.mintegral.msdk.base.utils.h.a(a, "wait for repeating Test network repeat count=" + this.f);
                                if (this.l.m) {
                                    Thread.sleep(8000L);
                                    if (this.h < 1) {
                                        a(false);
                                    } else {
                                        a(true);
                                    }
                                } else {
                                    e.b bVar2 = c.d.get(this.j);
                                    bVar2.f[0] = this.g;
                                    bVar2.f[1] = this.h;
                                    bVar2.f[2] = this.f;
                                    String strA2 = j.a(this.j, "continue");
                                    Intent intent2 = new Intent(this.c, (Class<?>) c.class);
                                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, "com.mintegral.msdk.broadcast.download.msg", strA2);
                                    this.b.d().a(this.b, intent2);
                                    str = f.n;
                                    synchronized (n) {
                                        if (!n.booleanValue()) {
                                            com.mintegral.msdk.base.utils.h.a(a, "show single toast.[" + str + Constants.RequestParameters.RIGHT_BRACKETS);
                                            n = true;
                                            this.k.post(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Toast.makeText(k.this.c, str, 0).show();
                                                }
                                            });
                                            this.k.postDelayed(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.3
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    Boolean unused = k.n = false;
                                                }
                                            }, 1200L);
                                        }
                                        com.mintegral.msdk.base.utils.h.a(a, "changed play state button on op-notification.");
                                    }
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                    if (fileOutputStreamFileOutputStreamCtor != null) {
                                        try {
                                            return;
                                        } catch (IOException e6) {
                                            return;
                                        }
                                    }
                                    return;
                                } finally {
                                    if (fileOutputStreamFileOutputStreamCtor != null) {
                                        try {
                                            fileOutputStreamFileOutputStreamCtor.close();
                                        } catch (IOException e7) {
                                            e7.printStackTrace();
                                        }
                                    }
                                }
                            }
                            if (fileOutputStreamFileOutputStreamCtor != null) {
                                try {
                                } catch (IOException e8) {
                                    return;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (IOException e9) {
                                    e9.printStackTrace();
                                    if (fileOutputStreamFileOutputStreamCtor == null) {
                                        throw th;
                                    }
                                    try {
                                        throw th;
                                    } catch (IOException e10) {
                                        throw th;
                                    }
                                } finally {
                                    if (fileOutputStreamFileOutputStreamCtor != null) {
                                        try {
                                            fileOutputStreamFileOutputStreamCtor.close();
                                        } catch (IOException e11) {
                                            e11.printStackTrace();
                                        }
                                    }
                                }
                            }
                            if (fileOutputStreamFileOutputStreamCtor != null) {
                                throw th;
                            }
                            try {
                                throw th;
                            } catch (IOException e12) {
                                throw th;
                            }
                        }
                    } catch (Exception e13) {
                        inputStream2 = inputStreamUrlConnectionGetInputStream;
                        try {
                            this.b.d().a(this.c, this.j);
                            com.mintegral.msdk.base.utils.h.d(a, "Download failed.");
                            try {
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                                if (fileOutputStreamFileOutputStreamCtor != null) {
                                    try {
                                    } catch (IOException e14) {
                                        return;
                                    }
                                }
                            } catch (IOException e15) {
                                e15.printStackTrace();
                                if (fileOutputStreamFileOutputStreamCtor != null) {
                                    try {
                                        return;
                                    } catch (IOException e16) {
                                        return;
                                    }
                                }
                                return;
                            } finally {
                                if (fileOutputStreamFileOutputStreamCtor != null) {
                                    try {
                                        fileOutputStreamFileOutputStreamCtor.close();
                                    } catch (IOException e17) {
                                        e17.printStackTrace();
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            inputStream = inputStream2;
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (fileOutputStreamFileOutputStreamCtor != null) {
                                throw th;
                            }
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = inputStreamUrlConnectionGetInputStream;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            throw th;
                        }
                        throw th;
                    }
                }
                bArr = new byte[4096];
                com.mintegral.msdk.base.utils.h.a(a, this.l.c + "saveAPK getContentLength " + String.valueOf(this.h));
                d.a(this.c).a(this.l.b, this.l.d);
                i2 = 0;
                inputStreamUrlConnectionGetInputStream.close();
                fileOutputStreamFileOutputStreamCtor.close();
                e eVarD = this.b.d();
                if (this.i == 1) {
                    e.b bVar3 = c.d.get(this.j);
                    if (bVar3 != null) {
                        bVar3.f[0] = this.g;
                        bVar3.f[1] = this.h;
                        bVar3.f[2] = this.f;
                    }
                    try {
                        if (inputStreamUrlConnectionGetInputStream != null) {
                            inputStreamUrlConnectionGetInputStream.close();
                        }
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                return;
                            } catch (IOException e18) {
                                return;
                            }
                        }
                        return;
                    } catch (IOException e19) {
                        e19.printStackTrace();
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                return;
                            } catch (IOException e110) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                            } catch (IOException e111) {
                                e111.printStackTrace();
                            }
                        }
                    }
                }
                if (this.i == 2) {
                    MintegralNotificationsBridge.notificationManagerCancel(this.m, this.j);
                    try {
                        if (inputStreamUrlConnectionGetInputStream != null) {
                            inputStreamUrlConnectionGetInputStream.close();
                        }
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                return;
                            } catch (IOException e20) {
                                return;
                            }
                        }
                        return;
                    } catch (IOException e21) {
                        e21.printStackTrace();
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                return;
                            } catch (IOException e22) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                            } catch (IOException e23) {
                                e23.printStackTrace();
                            }
                        }
                    }
                }
                if (z2) {
                    File file2 = new File(this.e.getParent(), MintegralFilesBridge.fileGetName(this.e).replace(com.appnext.base.b.c.jh, ""));
                    MintegralFilesBridge.fileRenameTo(this.e, file2);
                    String absolutePath = file2.getAbsolutePath();
                    com.mintegral.msdk.base.utils.h.a(a, "itemMd5 " + this.l.e);
                    com.mintegral.msdk.base.utils.h.a(a, "fileMd5 " + e.a(file2));
                    if (this.l.e != null && !this.l.e.equalsIgnoreCase(e.a(file2))) {
                        if (this.l.b.equalsIgnoreCase("delta_update")) {
                            MintegralNotificationsBridge.notificationManagerCancel(this.m, this.j);
                            Bundle bundle = new Bundle();
                            bundle.putString("filename", absolutePath);
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 5;
                            messageObtain.arg1 = 3;
                            messageObtain.arg2 = this.j;
                            messageObtain.setData(bundle);
                            try {
                                if (c.c.get(this.l) != null) {
                                    c.c.get(this.l).send(messageObtain);
                                }
                                this.b.d().a(this.c, this.j);
                            } catch (RemoteException e24) {
                                this.b.d().a(this.c, this.j);
                            }
                        } else {
                            c.c.get(this.l).send(Message.obtain(null, 5, 0, 0));
                            if (!this.l.n) {
                                this.b.d().a(this.c, this.j);
                                PendingIntent activity = PendingIntent.getActivity(this.c, 0, new Intent(), 0);
                                Notification notificationBuild = Build.VERSION.SDK_INT < 16 ? new NotificationCompat.Builder(this.c).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.m).setWhen(System.currentTimeMillis()).setContentIntent(activity).build() : new Notification.Builder(this.c).setSmallIcon(android.R.drawable.stat_sys_download_done).setTicker(f.m).setWhen(System.currentTimeMillis()).setContentIntent(activity).build();
                                notificationBuild.flags |= 16;
                                MintegralNotificationsBridge.notificationManagerNotify(this.m, this.j, notificationBuild);
                            }
                        }
                    }
                    if (this.b != null) {
                        this.b.a(this.j, absolutePath);
                    }
                } else {
                    com.mintegral.msdk.base.utils.h.d(a, "Download Fail repeat count=" + this.f);
                    c.c.get(this.l).send(Message.obtain(null, 5, 0, 0));
                    eVarD.a(this.c, this.j);
                    a(new Exception("Download Fail repeat count=" + this.f));
                }
                if (inputStreamUrlConnectionGetInputStream != null) {
                    try {
                        inputStreamUrlConnectionGetInputStream.close();
                    } catch (IOException e25) {
                        e25.printStackTrace();
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                return;
                            } catch (IOException e26) {
                                return;
                            }
                        }
                        return;
                    } finally {
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                            } catch (IOException e27) {
                                e27.printStackTrace();
                            }
                        }
                    }
                }
            } catch (IOException e28) {
                iOException = e28;
                inputStream = null;
                com.mintegral.msdk.base.utils.h.d(a, "下载发生错误。");
                i = this.f + 1;
                this.f = i;
                if (i > 3 || this.l.m) {
                    com.mintegral.msdk.base.utils.h.a(a, "wait for repeating Test network repeat count=" + this.f);
                    if (this.l.m) {
                        Thread.sleep(8000L);
                        if (this.h < 1) {
                            a(false);
                        } else {
                            a(true);
                        }
                    } else {
                        e.b bVar4 = c.d.get(this.j);
                        bVar4.f[0] = this.g;
                        bVar4.f[1] = this.h;
                        bVar4.f[2] = this.f;
                        String strA3 = j.a(this.j, "continue");
                        Intent intent3 = new Intent(this.c, (Class<?>) c.class);
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent3, "com.mintegral.msdk.broadcast.download.msg", strA3);
                        this.b.d().a(this.b, intent3);
                        str = f.n;
                        synchronized (n) {
                            if (!n.booleanValue()) {
                                com.mintegral.msdk.base.utils.h.a(a, "show single toast.[" + str + Constants.RequestParameters.RIGHT_BRACKETS);
                                n = true;
                                this.k.post(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Toast.makeText(k.this.c, str, 0).show();
                                    }
                                });
                                this.k.postDelayed(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Boolean unused = k.n = false;
                                    }
                                }, 1200L);
                            }
                        }
                        com.mintegral.msdk.base.utils.h.a(a, "changed play state button on op-notification.");
                    }
                } else {
                    try {
                        try {
                            com.mintegral.msdk.base.utils.h.a(a, "Download Fail out of max repeat count");
                            c.c.get(this.l).send(Message.obtain(null, 5, 0, 0));
                            this.b.d().a(this.c, this.j);
                            a(iOException);
                            this.k.post(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Toast.makeText(k.this.c, f.m, 0).show();
                                }
                            });
                        } catch (RemoteException e29) {
                            e29.printStackTrace();
                            this.b.d().a(this.c, this.j);
                            a(iOException);
                            this.k.post(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Toast.makeText(k.this.c, f.m, 0).show();
                                }
                            });
                        }
                    } catch (Throwable th5) {
                        this.b.d().a(this.c, this.j);
                        a(iOException);
                        this.k.post(new Runnable() { // from class: com.mintegral.msdk.mtgdownload.k.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                Toast.makeText(k.this.c, f.m, 0).show();
                            }
                        });
                        throw th5;
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e30) {
                inputStream2 = null;
                this.b.d().a(this.c, this.j);
                com.mintegral.msdk.base.utils.h.d(a, "Download failed.");
                if (inputStream2 != null) {
                    inputStream2.close();
                }
            } catch (Throwable th6) {
                th = th6;
                inputStream = null;
                if (inputStream != null) {
                    inputStream.close();
                }
                if (fileOutputStreamFileOutputStreamCtor != null) {
                    throw th;
                }
                throw th;
            }
        } catch (IOException e31) {
            iOException = e31;
            fileOutputStreamFileOutputStreamCtor = null;
            inputStream = null;
        } catch (Exception e32) {
            fileOutputStreamFileOutputStreamCtor = null;
            inputStream2 = null;
        } catch (Throwable th7) {
            th = th7;
            fileOutputStreamFileOutputStreamCtor = null;
            inputStream = null;
        }
    }

    private void a(Exception exc) {
        com.mintegral.msdk.base.utils.h.d(a, "can not install. " + exc.getMessage());
        if (this.b != null) {
            this.b.b(this.j);
        }
    }
}
