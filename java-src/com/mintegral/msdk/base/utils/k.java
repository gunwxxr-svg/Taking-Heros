package com.mintegral.msdk.base.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.IDownloadListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralCameraBridge;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.internal.partials.MintegralThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CommonSDKUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static boolean a;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/utils/k;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/k;-><clinit>()V");
            safedk_k_clinit_396b25b7b6fb8d063035188adaa49123();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/k;-><clinit>()V");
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

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClassName(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static void safedk_k_clinit_396b25b7b6fb8d063035188adaa49123() {
        a = false;
    }

    /* JADX INFO: compiled from: CommonSDKUtil.java */
    /* JADX INFO: loaded from: classes4.dex */
    public static class a {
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

        public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
        }

        public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
        }

        private static Intent a() {
            return new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.package.name"));
        }

        private static List<ResolveInfo> a(Context context) {
            try {
                return context.getPackageManager().queryIntentActivities(a(), 0);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public static boolean a(String str) {
            return b(str) || c(str);
        }

        public static boolean b(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return Uri.parse(str).getScheme().equals("market");
                }
            } catch (Throwable th) {
                h.d("SDKUtil", Log.getStackTraceString(th));
            }
            return false;
        }

        private static boolean c(String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                Uri uri = Uri.parse(str);
                return uri.getHost().equals("play.google.com") || uri.getHost().equals("market.android.com");
            } catch (Throwable th) {
                h.d("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }

        public static boolean a(Context context, String str) {
            try {
                h.d("SDKUtil", "try google play: url = " + str);
                List<ResolveInfo> listA = a(context);
                if (listA == null || listA.size() <= 0) {
                    return false;
                }
                if (!b(str)) {
                    if (c(str)) {
                        str = "market://" + str.substring(str.indexOf("details?id="));
                    } else {
                        str = null;
                    }
                }
                if (TextUtils.isEmpty(str)) {
                    return false;
                }
                Intent intentA = a();
                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intentA, Uri.parse(str));
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intentA, 268435456);
                Iterator<ResolveInfo> it = listA.iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                        safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intentA, "com.android.vending");
                        break;
                    }
                }
                h.b("SDKUtil", "open google play: details = " + str);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intentA);
                return true;
            } catch (Throwable th) {
                h.d("SDKUtil", Log.getStackTraceString(th));
                return false;
            }
        }
    }

    public static void a(Context context, String str) {
        try {
            h.b("SDKUtil", "gotoGoogle = " + str);
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            boolean z = listQueryIntentActivities.size() > 0;
            if (str.startsWith("market://")) {
                if (!z) {
                    String str2 = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
                    h.b("SDKUtil", "gotoGoogle = openurl");
                    b(context, str2);
                    return;
                }
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    if (it.next().activityInfo.packageName.equals("com.android.vending")) {
                        safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(intent, "com.android.vending", "com.android.vending.AssetBrowserActivity");
                        break;
                    }
                }
                h.b("SDKUtil", "gotoGoogle = startActivity");
                try {
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    return;
                } catch (Exception e) {
                    h.c("SDKUtil", "start intent", e);
                    String str3 = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
                    h.b("SDKUtil", "gotoGoogle = openurl");
                    b(context, str3);
                    return;
                }
            }
            if (str.startsWith("https://play.google.com/")) {
                String str4 = "market://details?id=" + str.replace("https://play.google.com/store/apps/details?id=", "");
                h.b("SDKUtil", "gotoGoogle = replace url");
                a(context, str4);
            }
        } catch (Exception e2) {
            h.d("SDKUtil", "gotoGoogle = error");
            h.c("SDKUtil", "Exception", e2);
        }
    }

    public static void a(Context context, String str, CampaignEx campaignEx) {
        if (context != null) {
            if (a) {
                b(context, str);
                return;
            }
            try {
                Class.forName("com.mintegral.msdk.activity.MTGCommonActivity");
                Intent intent = new Intent(context, Class.forName("com.mintegral.msdk.activity.MTGCommonActivity"));
                if (!TextUtils.isEmpty(str)) {
                    if (a.b(str)) {
                        str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
                    }
                    h.b("SDKUtil", "openInnerBrowserUrl = openurl");
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "url", str);
                    h.b("url", "webview url = " + str);
                    safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
                    safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, "mvcommon", campaignEx);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                }
            } catch (Exception e) {
                b(context, str);
                h.c("MTGCommonActivity", "", e);
            }
        }
    }

    public static void b(Context context, String str) {
        if (str != null && context != null) {
            try {
                if (a.b(str)) {
                    str = "https://play.google.com/store/apps/details?id=" + str.replace("market://details?id=", "");
                }
                h.b("SDKUtil", "openBrowserUrl = openurl");
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 65536);
                if (resolveInfoResolveActivity != null) {
                    safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(intent, resolveInfoResolveActivity.activityInfo.packageName, resolveInfoResolveActivity.activityInfo.name);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            } catch (Exception e) {
                h.d("SDKUtil", "openBrowserUrl = error");
                e.printStackTrace();
                try {
                    Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 268468224);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                } catch (Exception e2) {
                    h.d("SDKUtil", "openBrowserUrl = error2");
                    e2.printStackTrace();
                }
            }
        }
    }

    public static String a(String str) {
        String string;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File fileA = com.mintegral.msdk.base.common.b.e.a(com.mintegral.msdk.base.common.b.c.f);
        if (TextUtils.isEmpty(str)) {
            string = "";
        } else if (str.lastIndexOf("/") == -1) {
            string = new StringBuilder().append(str.hashCode()).toString();
        } else {
            string = new StringBuilder().append(str.hashCode() + str.substring(str.lastIndexOf("/") + 1).hashCode()).toString();
        }
        return new File(fileA, string).getAbsolutePath();
    }

    public static void a(final String str, Context context) {
        com.mintegral.msdk.base.common.e.a aVar = new com.mintegral.msdk.base.common.e.a() { // from class: com.mintegral.msdk.base.utils.k.1
            @Override // com.mintegral.msdk.base.common.e.a
            public final void a() {
                try {
                    com.mintegral.msdk.b.b.a();
                    com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(str);
                    if (aVarB == null) {
                        com.mintegral.msdk.b.b.a();
                        aVarB = com.mintegral.msdk.b.b.b();
                    }
                    com.mintegral.msdk.base.b.r.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).a(Long.valueOf(aVarB.U()));
                    com.mintegral.msdk.base.b.b.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).c();
                    com.mintegral.msdk.base.b.c.a(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).a(Long.valueOf(aVarB.S()));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.mintegral.msdk.base.common.e.a
            public final void b() {
            }
        };
        if (context != null) {
            new com.mintegral.msdk.base.common.e.b(context).b(aVar);
        }
    }

    public static void a(String str, final String str2, final CampaignEx campaignEx) {
        try {
            String string = s.b(com.mintegral.msdk.base.controller.a.d().i(), str2, "").toString();
            if (!TextUtils.isEmpty(string)) {
                File file = new File(string);
                if (MintegralFilesBridge.fileExists(file)) {
                    com.mintegral.msdk.click.b.a(com.mintegral.msdk.base.controller.a.d().i(), Uri.fromFile(file));
                    return;
                }
            } else {
                long jLongValue = ((Long) s.b(com.mintegral.msdk.base.controller.a.d().i(), str2 + "isDowning", 0L)).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                if (jLongValue != 0 && jCurrentTimeMillis < 36000000) {
                    com.mintegral.msdk.click.a.a(campaignEx, com.mintegral.msdk.base.controller.a.d().i(), "downloading");
                    return;
                }
            }
            s.a(com.mintegral.msdk.base.controller.a.d().i(), str2 + "isDowning", Long.valueOf(System.currentTimeMillis()));
            Class.forName("com.mintegral.msdk.mtgdownload.b");
            Class.forName("com.mintegral.msdk.mtgdownload.g");
            try {
                Class<?> cls = Class.forName("com.mintegral.msdk.mtgdownload.g");
                Object objNewInstance = cls.getConstructor(Context.class, String.class).newInstance(com.mintegral.msdk.base.controller.a.d().i(), str2);
                if (!TextUtils.isEmpty(str)) {
                    cls.getMethod("setTitle", String.class).invoke(objNewInstance, str);
                }
                cls.getMethod("setDownloadListener", IDownloadListener.class).invoke(objNewInstance, new IDownloadListener() { // from class: com.mintegral.msdk.base.utils.k.3
                    final /* synthetic */ boolean c = true;

                    @Override // com.mintegral.msdk.out.IDownloadListener
                    public final void onStatus(int i) {
                    }

                    @Override // com.mintegral.msdk.out.IDownloadListener
                    public final void onStart() {
                        com.mintegral.msdk.click.a.a(campaignEx, com.mintegral.msdk.base.controller.a.d().i(), "start");
                    }

                    @Override // com.mintegral.msdk.out.IDownloadListener
                    public final void onProgressUpdate(int i) {
                    }

                    @Override // com.mintegral.msdk.out.IDownloadListener
                    public final void onEnd(int i, int i2, String str3) {
                        s.a(com.mintegral.msdk.base.controller.a.d().i(), str2 + "isDowning", 0L);
                        h.b("SDKUtil", "download listener onEnd result = " + i + " nid = " + i2 + " file = " + str3 + "-sdkutil:" + this.c);
                        if (!TextUtils.isEmpty(str3)) {
                            File file2 = new File(str3);
                            if (MintegralFilesBridge.fileExists(file2) && this.c) {
                                com.mintegral.msdk.click.b.a(com.mintegral.msdk.base.controller.a.d().i(), Uri.fromFile(file2));
                            } else if (!this.c) {
                                s.a(com.mintegral.msdk.base.controller.a.d().i(), str2, str3);
                            }
                        }
                        com.mintegral.msdk.click.a.a(campaignEx, com.mintegral.msdk.base.controller.a.d().i(), TtmlNode.END);
                        com.mintegral.msdk.base.b.g.b(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).a(campaignEx);
                    }
                });
                cls.getMethod("start", new Class[0]).invoke(objNewInstance, new Object[0]);
            } catch (Throwable th) {
                if (MIntegralConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            h.b("downloadapk", "can't find download jar, use simple method");
            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.base.utils.k.2
                final /* synthetic */ boolean c = true;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    try {
                        k.a(com.mintegral.msdk.base.controller.a.d().i(), campaignEx, str2, this.c);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }));
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, boolean z) throws Throwable {
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        InputStream inputStreamUrlConnectionGetInputStream;
        int i = 0;
        try {
            File file = new File(e.a("/apk", context, new boolean[1]), com.mintegral.msdk.click.b.a(str));
            if (MintegralFilesBridge.fileExists(file)) {
                MintegralFilesBridge.fileDelete(file);
            }
            if (z) {
                com.mintegral.msdk.click.a.a(campaignEx, context, "start");
            } else {
                com.mintegral.msdk.click.a.a(campaignEx, context, "shortcuts_start");
            }
            URLConnection uRLConnectionUrlOpenConnection = MintegralNetworkBridge.urlOpenConnection(new URL(str));
            uRLConnectionUrlOpenConnection.setConnectTimeout(8000);
            int contentLength = uRLConnectionUrlOpenConnection.getContentLength();
            inputStreamUrlConnectionGetInputStream = MintegralNetworkBridge.urlConnectionGetInputStream(uRLConnectionUrlOpenConnection);
            try {
                byte[] bArr = new byte[1024];
                fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file, true);
                while (true) {
                    try {
                        try {
                            int i2 = inputStreamUrlConnectionGetInputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            fileOutputStreamFileOutputStreamCtor.write(bArr, 0, i2);
                            i += i2;
                        } catch (Exception e) {
                            e = e;
                            if (MIntegralConstans.DEBUG) {
                                e.printStackTrace();
                            }
                            if (fileOutputStreamFileOutputStreamCtor != null) {
                                try {
                                    fileOutputStreamFileOutputStreamCtor.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            if (inputStreamUrlConnectionGetInputStream != null) {
                                try {
                                    inputStreamUrlConnectionGetInputStream.close();
                                    return;
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                    return;
                                }
                            }
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (fileOutputStreamFileOutputStreamCtor != null) {
                            try {
                                fileOutputStreamFileOutputStreamCtor.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        if (inputStreamUrlConnectionGetInputStream != null) {
                            try {
                                inputStreamUrlConnectionGetInputStream.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
                if (i == contentLength) {
                    s.a(com.mintegral.msdk.base.controller.a.d().i(), str + "isDowning", 0L);
                    com.mintegral.msdk.click.a.a(campaignEx, context, TtmlNode.END);
                    com.mintegral.msdk.base.b.g.b(com.mintegral.msdk.base.b.i.a(com.mintegral.msdk.base.controller.a.d().i())).a(campaignEx);
                    if (MintegralFilesBridge.fileExists(file) && z) {
                        com.mintegral.msdk.click.b.a(context, Uri.fromFile(file));
                        s.a(com.mintegral.msdk.base.controller.a.d().i(), str, file.getAbsolutePath());
                    } else if (!z) {
                        s.a(com.mintegral.msdk.base.controller.a.d().i(), str, file.getAbsolutePath());
                    }
                }
                try {
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (IOException e6) {
                    e6.printStackTrace();
                }
                if (inputStreamUrlConnectionGetInputStream != null) {
                    try {
                        inputStreamUrlConnectionGetInputStream.close();
                    } catch (IOException e7) {
                        e7.printStackTrace();
                    }
                }
            } catch (Exception e8) {
                e = e8;
                fileOutputStreamFileOutputStreamCtor = null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStreamFileOutputStreamCtor = null;
            }
        } catch (Exception e9) {
            e = e9;
            fileOutputStreamFileOutputStreamCtor = null;
            inputStreamUrlConnectionGetInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStreamFileOutputStreamCtor = null;
            inputStreamUrlConnectionGetInputStream = null;
        }
    }
}
