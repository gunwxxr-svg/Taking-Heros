package com.mintegral.msdk.click;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.Toast;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.k;
import com.mintegral.msdk.base.utils.s;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.out.AppWallTrackingListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.IDownloadListener;
import com.mintegral.msdk.out.LoadingActivity;
import com.mintegral.msdk.out.NativeListener;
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
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CommonClickControl.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static boolean a;
    public static Set<String> b;
    public static final String c = null;
    public static Map<String, Long> d;
    public static Map<String, Long> e;
    public static Set<String> f;
    static Handler g;
    private String i;
    private long j;
    private long k;
    private i l;
    private Context m;
    private CommonJumpLoader n;
    private HashMap<String, CommonJumpLoader> o;
    private AppWallTrackingListener p;
    private com.mintegral.msdk.base.common.d.a r;
    private boolean s;
    private com.mintegral.msdk.b.a t;
    private boolean u;
    private boolean y;
    private String h = "CommonClickControl";
    private NativeListener.NativeTrackingListener q = null;
    private boolean v = false;
    private boolean w = true;
    private Handler x = new Handler() { // from class: com.mintegral.msdk.click.a.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    if (a.this.q != null) {
                        a.this.q.onDownloadStart(null);
                    }
                    break;
                case 1:
                    if (a.this.q != null) {
                        a.this.q.onDownloadProgress(message.arg1);
                    }
                    break;
                case 2:
                    if (a.this.q != null) {
                        a.this.q.onDownloadFinish((Campaign) message.obj);
                    }
                    break;
            }
        }
    };

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/click/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/click/a;-><clinit>()V");
            safedk_a_clinit_65c1f23201b14f2124f68a9e96680193();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/click/a;-><clinit>()V");
        }
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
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

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    static /* synthetic */ boolean e(a aVar) {
        aVar.s = true;
        return true;
    }

    static void safedk_a_clinit_65c1f23201b14f2124f68a9e96680193() {
        a = false;
        b = new HashSet();
        c = a.class.getName();
        d = new HashMap();
        e = new HashMap();
        f = new HashSet();
        g = new Handler(Looper.getMainLooper()) { // from class: com.mintegral.msdk.click.a.3
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                super.handleMessage(message);
                switch (message.what) {
                    case 0:
                        Object obj = message.obj;
                        if (obj != null && (obj instanceof Context)) {
                            a.a((Context) obj);
                            break;
                        }
                        break;
                }
            }
        };
    }

    public a(Context context, String str) {
        this.l = null;
        this.m = null;
        com.mintegral.msdk.b.b.a();
        this.t = com.mintegral.msdk.b.b.b(str);
        if (this.t == null) {
            com.mintegral.msdk.b.b.a();
            this.t = com.mintegral.msdk.b.b.b();
        }
        this.u = this.t.au();
        this.m = context;
        this.i = str;
        if (this.l == null) {
            this.l = i.a(this.m);
        }
        this.r = new com.mintegral.msdk.base.common.d.a(this.m);
        this.o = new HashMap<>();
    }

    public final void a(String str) {
        this.i = str;
    }

    public final void a(NativeListener.NativeTrackingListener nativeTrackingListener) {
        this.q = nativeTrackingListener;
    }

    public final void a() {
        this.w = false;
    }

    public final void a(AppWallTrackingListener appWallTrackingListener) {
        this.p = appWallTrackingListener;
    }

    public final void b() {
        Set<Map.Entry<String, CommonJumpLoader>> setEntrySet;
        CommonJumpLoader value;
        try {
            if (this.o == null || (setEntrySet = this.o.entrySet()) == null || setEntrySet.size() <= 0) {
                return;
            }
            for (Map.Entry<String, CommonJumpLoader> entry : setEntrySet) {
                if (entry != null && (value = entry.getValue()) != null) {
                    value.b();
                }
            }
        } catch (Exception e2) {
        }
    }

    public final void a(CampaignEx campaignEx, NativeListener.NativeAdListener nativeAdListener) {
        if (nativeAdListener != null && campaignEx != null) {
            nativeAdListener.onAdClick(campaignEx);
        }
        h.b("Mintegral SDK M", "clickStart");
        b(campaignEx);
    }

    public final void c() {
        if (this.n != null && this.n.a()) {
            this.n.b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018 A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:4:0x0003, B:8:0x0010, B:10:0x0018, B:12:0x0020, B:14:0x002a, B:16:0x0036, B:18:0x0042, B:20:0x0064, B:6:0x0009), top: B:26:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0020 A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:4:0x0003, B:8:0x0010, B:10:0x0018, B:12:0x0020, B:14:0x002a, B:16:0x0036, B:18:0x0042, B:20:0x0064, B:6:0x0009), top: B:26:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:4:0x0003, B:8:0x0010, B:10:0x0018, B:12:0x0020, B:14:0x002a, B:16:0x0036, B:18:0x0042, B:20:0x0064, B:6:0x0009), top: B:26:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:4:0x0003, B:8:0x0010, B:10:0x0018, B:12:0x0020, B:14:0x002a, B:16:0x0036, B:18:0x0042, B:20:0x0064, B:6:0x0009), top: B:26:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0010 A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:4:0x0003, B:8:0x0010, B:10:0x0018, B:12:0x0020, B:14:0x002a, B:16:0x0036, B:18:0x0042, B:20:0x0064, B:6:0x0009), top: B:26:0x0003 }] */
    private static boolean c(CampaignEx campaignEx) {
        String id;
        Long l;
        long jCurrentTimeMillis;
        if (campaignEx != null) {
            try {
                if (2 == campaignEx.getLinkType()) {
                    id = campaignEx.getId();
                    if (e != null) {
                        if (e.containsKey(id)) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (l.longValue() <= jCurrentTimeMillis) {
                            }
                            h.b("Mintegral SDK M", "点击时间未超过coit " + jCurrentTimeMillis + "|" + l);
                            return false;
                        }
                        h.b("Mintegral SDK M", "未发现有点击或点击超时保存点击时间 interval = " + campaignEx.getClickTimeOutInterval());
                        e.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + ((long) (campaignEx.getClickTimeOutInterval() * 1000))));
                    }
                } else if (3 == campaignEx.getLinkType()) {
                    id = campaignEx.getId();
                    if (e != null) {
                        if (e.containsKey(id) && (l = e.get(id)) != null) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                            if (l.longValue() <= jCurrentTimeMillis || f.contains(campaignEx.getId())) {
                                h.b("Mintegral SDK M", "点击时间未超过coit " + jCurrentTimeMillis + "|" + l);
                                return false;
                            }
                        }
                        h.b("Mintegral SDK M", "未发现有点击或点击超时保存点击时间 interval = " + campaignEx.getClickTimeOutInterval());
                        e.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + ((long) (campaignEx.getClickTimeOutInterval() * 1000))));
                    }
                }
            } catch (Exception e2) {
                if (MIntegralConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        } else if (3 == campaignEx.getLinkType()) {
            id = campaignEx.getId();
            if (e != null) {
                if (e.containsKey(id)) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (l.longValue() <= jCurrentTimeMillis) {
                    }
                    h.b("Mintegral SDK M", "点击时间未超过coit " + jCurrentTimeMillis + "|" + l);
                    return false;
                }
                h.b("Mintegral SDK M", "未发现有点击或点击超时保存点击时间 interval = " + campaignEx.getClickTimeOutInterval());
                e.put(campaignEx.getId(), Long.valueOf(System.currentTimeMillis() + ((long) (campaignEx.getClickTimeOutInterval() * 1000))));
            }
        }
        return true;
    }

    public final void a(CampaignEx campaignEx) {
        try {
            if (c(campaignEx)) {
                com.mintegral.msdk.base.b.d dVarA = com.mintegral.msdk.base.b.d.a(this.l);
                dVarA.c();
                CommonJumpLoader.JumpLoaderResult jumpLoaderResultB = dVarA.b(campaignEx.getId(), this.i);
                if (jumpLoaderResultB != null) {
                    if (jumpLoaderResultB.getNoticeurl() != null) {
                        jumpLoaderResultB.setNoticeurl(null);
                    }
                    campaignEx.setJumpResult(jumpLoaderResultB);
                    String str = this.i;
                    campaignEx.getTtc_type();
                    dVarA.a(campaignEx, str);
                }
                if (b.a(this.m, campaignEx.getPackageName())) {
                    h.a("Mintegral SDK M", campaignEx.getPackageName() + " is intalled.");
                } else {
                    a(campaignEx, campaignEx.getTtc_type(), false, (Boolean) false);
                }
            }
        } catch (Throwable th) {
            h.c("Mintegral SDK M", th.getMessage(), th);
        }
    }

    public final void b(CampaignEx campaignEx) {
        Intent launchIntentForPackage;
        List<ResolveInfo> listQueryIntentActivities;
        ResolveInfo next;
        try {
            this.s = false;
            if (c(campaignEx)) {
                String noticeUrl = campaignEx.getNoticeUrl();
                com.mintegral.msdk.base.b.d dVarA = com.mintegral.msdk.base.b.d.a(this.l);
                dVarA.c();
                CommonJumpLoader.JumpLoaderResult jumpLoaderResultB = dVarA.b(campaignEx.getId(), this.i);
                if (jumpLoaderResultB != null) {
                    if (jumpLoaderResultB.getNoticeurl() != null) {
                        jumpLoaderResultB.setNoticeurl(null);
                    }
                    campaignEx.setJumpResult(jumpLoaderResultB);
                    String str = this.i;
                    campaignEx.getTtc_type();
                    dVarA.a(campaignEx, str);
                }
                if (!TextUtils.isEmpty(noticeUrl)) {
                    a(this.m, campaignEx, this.i, noticeUrl, true, false);
                }
                if (b.a(this.m, campaignEx.getPackageName())) {
                    Context context = this.m;
                    String packageName = campaignEx.getPackageName();
                    try {
                        if (!TextUtils.isEmpty(packageName) && b.a(context, packageName) && (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(packageName)) != null && (listQueryIntentActivities = context.getPackageManager().queryIntentActivities(launchIntentForPackage, 0)) != null && listQueryIntentActivities.size() > 0 && (next = listQueryIntentActivities.iterator().next()) != null) {
                            ComponentName componentName = new ComponentName(next.activityInfo.packageName, next.activityInfo.name);
                            Intent intent = new Intent();
                            safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(intent, componentName);
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                        }
                    } catch (Exception e2) {
                        Toast.makeText(context, "The app connot start up", 0).show();
                        e2.printStackTrace();
                    }
                    h.a("Mintegral SDK M", campaignEx.getPackageName() + " is intalled.");
                    if (this.q != null) {
                        this.q.onStartRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    a(campaignEx, campaignEx.getTtc_type(), true, (Boolean) true);
                    if (this.q != null) {
                        this.q.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                        return;
                    }
                    return;
                }
                int linkType = campaignEx.getLinkType();
                int iD = d();
                h.b("Mintegral SDK M", "======302跳转前linkType:" + linkType + " openType:" + iD + "======landingType：" + campaignEx.getLandingType());
                if (linkType == 8 || linkType == 9 || linkType == 4) {
                    String clickURL = campaignEx.getClickURL();
                    if (this.q != null) {
                        this.q.onStartRedirection(campaignEx, clickURL);
                    }
                    if (TextUtils.isEmpty(clickURL)) {
                        h.b("Mintegral SDK M", "linketype=" + linkType + " clickurl 为空");
                        if (this.q != null) {
                            this.q.onRedirectionFailed(campaignEx, clickURL);
                        }
                        a(jumpLoaderResultB, campaignEx, true);
                        return;
                    }
                    if (linkType == 8) {
                        h.b("Mintegral SDK M", "linketype=8 用webview 打开");
                        k.a(this.m, clickURL, campaignEx);
                        a(jumpLoaderResultB, campaignEx, false);
                        if (this.q != null) {
                            this.q.onFinishRedirection(campaignEx, clickURL);
                            return;
                        }
                        return;
                    }
                    if (linkType == 9) {
                        h.b("Mintegral SDK M", "linketype=9 用浏览器 打开");
                        k.b(this.m, clickURL);
                        a(jumpLoaderResultB, campaignEx, false);
                        if (this.q != null) {
                            this.q.onFinishRedirection(campaignEx, clickURL);
                            return;
                        }
                        return;
                    }
                    if (linkType == 4) {
                        if (iD == 2) {
                            h.b("Mintegral SDK M", "linketype=4 opent=2 用webview 打开");
                            k.a(this.m, clickURL, campaignEx);
                        } else {
                            h.b("Mintegral SDK M", "linketype=4 opent=不为2 用Browser 打开");
                            k.b(this.m, clickURL);
                        }
                    }
                    if (this.q != null) {
                        this.q.onFinishRedirection(campaignEx, clickURL);
                    }
                    a(jumpLoaderResultB, campaignEx, false);
                    return;
                }
                if (linkType == 2) {
                    h.b("Mintegral SDK M", "linktype为2 开始做302跳转" + campaignEx.getClickURL());
                    if (campaignEx.getClickURL().startsWith("market://") || campaignEx.getClickURL().startsWith("https://play.google.com/")) {
                        if (this.q != null) {
                            this.q.onStartRedirection(campaignEx, campaignEx.getClickURL());
                        }
                        if (!k.a.a(this.m, campaignEx.getClickURL())) {
                            a(iD, campaignEx.getClickURL(), campaignEx);
                        }
                        a(jumpLoaderResultB, campaignEx, false);
                        h.b("Mintegral SDK M", "不用做302跳转 最终地址已经是gp了：" + campaignEx.getClickURL());
                        if (this.q != null) {
                            this.q.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                            return;
                        }
                        return;
                    }
                    a(campaignEx, campaignEx.getTtc_type(), false, (Boolean) true);
                    return;
                }
                if (linkType == 3) {
                    h.b("Mintegral SDK M", "linktype为3 开始做302跳转" + campaignEx.getClickURL());
                    a(campaignEx, campaignEx.getTtc_type(), false, (Boolean) true);
                    return;
                }
                String clickURL2 = campaignEx.getClickURL();
                if (TextUtils.isEmpty(clickURL2)) {
                    h.b("Mintegral SDK M", "linketype=" + linkType + " clickurl 为空");
                    if (this.q != null) {
                        this.q.onRedirectionFailed(campaignEx, clickURL2);
                    }
                    a(jumpLoaderResultB, campaignEx, true);
                    return;
                }
                if (this.q != null) {
                    this.q.onFinishRedirection(campaignEx, clickURL2);
                }
                h.b("Mintegral SDK M", "linketyp不是23489的值 用浏览器 打开");
                k.b(this.m, clickURL2);
                a(jumpLoaderResultB, campaignEx, false);
            }
        } catch (Throwable th) {
            h.c("Mintegral SDK M", th.getMessage(), th);
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String str2, boolean z, boolean z2) {
        if (context != null && campaignEx != null) {
            new CommonJumpLoader(context, true).a("2", str, campaignEx, new d() { // from class: com.mintegral.msdk.click.a.5
                @Override // com.mintegral.msdk.click.d
                public final void a(Object obj) {
                }

                @Override // com.mintegral.msdk.click.d
                public final void a(Object obj, String str3) {
                }
            }, str2, z, z2);
        }
    }

    public static void a(Context context, CampaignEx campaignEx, String str, String[] strArr, boolean z) {
        if (context != null && campaignEx != null && !TextUtils.isEmpty(str) && strArr != null) {
            CommonJumpLoader commonJumpLoader = new CommonJumpLoader(context, true);
            for (String str2 : strArr) {
                commonJumpLoader.a("2", str, campaignEx, new d() { // from class: com.mintegral.msdk.click.a.6
                    @Override // com.mintegral.msdk.click.d
                    public final void a(Object obj) {
                    }

                    @Override // com.mintegral.msdk.click.d
                    public final void a(Object obj, String str3) {
                    }
                }, str2, false, z);
            }
        }
    }

    private void a(final CampaignEx campaignEx, final int i, final boolean z, final Boolean bool) {
        final boolean z2;
        final boolean z3;
        try {
            this.j = System.currentTimeMillis();
            if (this.q == null || z) {
                z2 = true;
            } else {
                this.q.onStartRedirection(campaignEx, campaignEx.getClickURL());
                z2 = !this.q.onInterceptDefaultLoadingDialog();
            }
            if (this.o.containsKey(campaignEx.getClickURL())) {
                this.o.get(campaignEx.getClickURL()).b();
                this.o.remove(campaignEx.getClickURL());
            }
            this.y = false;
            if (campaignEx.getJumpResult() != null) {
                if (!z) {
                    a(campaignEx, campaignEx.getJumpResult(), true, this.v, bool);
                }
                this.y = true;
                this.v = false;
                z3 = false;
            } else {
                z3 = true;
            }
            if (!com.mintegral.msdk.base.b.d.a(this.l).a(campaignEx.getId(), this.i) || campaignEx.getJumpResult() == null) {
                com.mintegral.msdk.base.b.d dVarA = com.mintegral.msdk.base.b.d.a(this.l);
                dVarA.c();
                CommonJumpLoader.JumpLoaderResult jumpLoaderResultB = dVarA.b(campaignEx.getId(), this.i);
                if (jumpLoaderResultB != null && !z) {
                    campaignEx.setJumpResult(jumpLoaderResultB);
                    if (z3) {
                        if (!z) {
                            a(campaignEx, jumpLoaderResultB, z3, this.v, bool);
                        }
                        this.y = true;
                        this.v = false;
                        z3 = false;
                    }
                } else {
                    if (campaignEx.getClick_mode().equals("6") && !campaignEx.getPackageName().isEmpty() && campaignEx.getLinkType() == 2 && !z) {
                        k.a.a(this.m, "market://details?id=" + campaignEx.getPackageName());
                        if (this.q != null && z3) {
                            this.q.onDismissLoading(campaignEx);
                            this.q.onFinishRedirection(campaignEx, null);
                        }
                        this.y = true;
                        z3 = false;
                    }
                    if (z) {
                        this.y = true;
                        this.v = false;
                        z3 = false;
                    }
                }
                h.b("Mintegral SDK M", "Start 302 Redirection... ");
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mintegral.msdk.click.a.7
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (z2 && !a.a && !a.this.y && MIntegralConstans.NATIVE_SHOW_LOADINGPAGER && !z) {
                            a.a(a.this, campaignEx);
                        }
                        if (!z2 && a.this.q != null && !a.a && !a.this.y && MIntegralConstans.NATIVE_SHOW_LOADINGPAGER) {
                            a.this.q.onShowLoading(campaignEx);
                        }
                    }
                });
                if (this.n != null) {
                    this.n.b();
                }
                if (f != null && f.contains(campaignEx.getId())) {
                    if (this.q != null) {
                        this.q.onDismissLoading(campaignEx);
                        this.q.onFinishRedirection(campaignEx, campaignEx.getClickURL());
                    }
                    h.b("Mintegral SDK M", "点击正在tracking");
                    return;
                }
                f.add(campaignEx.getId());
                this.n = new CommonJumpLoader(this.m, false);
                this.n.a("1", this.i, campaignEx, new d() { // from class: com.mintegral.msdk.click.a.8
                    @Override // com.mintegral.msdk.click.d
                    public final void a(Object obj) {
                        if (a.f != null) {
                            a.f.remove(campaignEx.getId());
                        }
                        if (obj != null && (obj instanceof CommonJumpLoader.JumpLoaderResult)) {
                            CommonJumpLoader.JumpLoaderResult jumpLoaderResult = (CommonJumpLoader.JumpLoaderResult) obj;
                            h.b("Mintegral SDK M", "Redirection done...   code: " + jumpLoaderResult.getCode());
                            a.e(a.this);
                            campaignEx.setJumpResult(jumpLoaderResult);
                            a.this.a(campaignEx, jumpLoaderResult, z3, a.this.v, bool);
                            if (jumpLoaderResult.isjumpDone()) {
                                com.mintegral.msdk.base.b.d.a(a.this.l).a(campaignEx, a.this.i);
                            }
                            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mintegral.msdk.click.a.8.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (z2 && !a.a && MIntegralConstans.NATIVE_SHOW_LOADINGPAGER) {
                                        a.g(a.this);
                                    }
                                    if (a.this.q != null && !a.a && MIntegralConstans.NATIVE_SHOW_LOADINGPAGER) {
                                        a.this.q.onDismissLoading(campaignEx);
                                    }
                                }
                            });
                        }
                    }

                    @Override // com.mintegral.msdk.click.d
                    public final void a(Object obj, String str) {
                        if (a.f != null) {
                            a.f.remove(campaignEx.getId());
                        }
                        if (obj != null && (obj instanceof CommonJumpLoader.JumpLoaderResult)) {
                            a.e(a.this);
                            a.this.a((CommonJumpLoader.JumpLoaderResult) obj, campaignEx, true);
                        }
                        if (a.this.q != null) {
                            a.this.q.onRedirectionFailed(campaignEx, str);
                        }
                        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.mintegral.msdk.click.a.8.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                if (z2 && !a.a && MIntegralConstans.NATIVE_SHOW_LOADINGPAGER) {
                                    a.g(a.this);
                                }
                                if (a.this.q != null && !a.a && MIntegralConstans.NATIVE_SHOW_LOADINGPAGER) {
                                    a.this.q.onDismissLoading(campaignEx);
                                }
                            }
                        });
                    }
                }, null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(Campaign campaign, String str) {
        CampaignEx campaignEx;
        try {
            if (!TextUtils.isEmpty(str) && campaign != null) {
                if (campaign == null || !(campaign instanceof CampaignEx)) {
                    campaignEx = null;
                } else {
                    campaignEx = (CampaignEx) campaign;
                }
                if (str.startsWith("market://") || str.startsWith("https://play.google.com/")) {
                    if (!k.a.a(this.m, str) && campaignEx != null) {
                        if (!TextUtils.isEmpty(campaignEx.getPackageName())) {
                            k.a.a(this.m, "market://details?id=" + campaignEx.getPackageName());
                        } else if (d() == 2) {
                            k.a(this.m, campaignEx.getClickURL(), campaignEx);
                        } else {
                            k.b(this.m, campaignEx.getClickURL());
                        }
                    }
                    h.b("Mintegral SDK M", "Jump to Google Play: " + str);
                    return;
                }
                MIntegralConstans.ALLOW_APK_DOWNLOAD = com.mintegral.msdk.b.a.aQ();
                if (str.toLowerCase().endsWith(".apk") && !MIntegralConstans.ALLOW_APK_DOWNLOAD) {
                    if (campaignEx != null && !TextUtils.isEmpty(campaignEx.getPackageName())) {
                        if (k.a.a(this.m, "market://details?id=" + campaignEx.getPackageName())) {
                            if (MIntegralConstans.ALLOW_APK_DOWNLOAD) {
                                a(campaignEx, str, true);
                                return;
                            }
                            return;
                        } else {
                            try {
                                this.x.post(new Runnable() { // from class: com.mintegral.msdk.click.a.9
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Toast.makeText(a.this.m, "Opps!Access Unavailable", 0).show();
                                    }
                                });
                                return;
                            } catch (Exception e2) {
                                h.d("Mintegral SDK M", "Opps!Access Unavailable.");
                                return;
                            }
                        }
                    }
                    if (MIntegralConstans.ALLOW_APK_DOWNLOAD) {
                        a(campaignEx, str, true);
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CommonJumpLoader.JumpLoaderResult jumpLoaderResult, CampaignEx campaignEx, boolean z) {
        if (this.s && campaignEx != null && jumpLoaderResult != null) {
            try {
                this.k = System.currentTimeMillis() - this.j;
                com.mintegral.msdk.base.entity.a aVar = new com.mintegral.msdk.base.entity.a();
                int iN = com.mintegral.msdk.base.utils.c.n(this.m);
                aVar.a(iN);
                aVar.a(com.mintegral.msdk.base.utils.c.a(this.m, iN));
                aVar.j(campaignEx.getRequestId());
                aVar.d(1);
                aVar.i(new StringBuilder().append(this.k).toString());
                aVar.h(campaignEx.getId());
                aVar.f(jumpLoaderResult.getType());
                if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                    aVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), AudienceNetworkActivity.WEBVIEW_ENCODING));
                }
                aVar.c(new StringBuilder().append(this.j / 1000).toString());
                aVar.b(Integer.parseInt(campaignEx.getLandingType()));
                aVar.c(campaignEx.getLinkType());
                aVar.b(this.i);
                if (jumpLoaderResult != null) {
                    aVar.f(jumpLoaderResult.getType());
                    if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                        aVar.g(URLEncoder.encode(jumpLoaderResult.getUrl(), AudienceNetworkActivity.WEBVIEW_ENCODING));
                    }
                    if (this.u) {
                        aVar.e(jumpLoaderResult.getStatusCode());
                        if (!TextUtils.isEmpty(jumpLoaderResult.getHeader())) {
                            aVar.e(URLEncoder.encode(jumpLoaderResult.getHeader(), AudienceNetworkActivity.WEBVIEW_ENCODING));
                        }
                        if (!TextUtils.isEmpty(jumpLoaderResult.getContent())) {
                            aVar.f(URLEncoder.encode(jumpLoaderResult.getContent(), "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(jumpLoaderResult.getExceptionMsg())) {
                            aVar.d(URLEncoder.encode(jumpLoaderResult.getExceptionMsg(), AudienceNetworkActivity.WEBVIEW_ENCODING));
                        }
                    }
                    if (z) {
                        this.r.a(aVar, this.i);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aVar);
                    String strA = com.mintegral.msdk.base.entity.a.a(arrayList);
                    if (t.b(strA)) {
                        new com.mintegral.msdk.base.common.d.a(this.m, 0).a("click_jump_success", strA, (String) null, (Frame) null);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private void a(int i, String str, CampaignEx campaignEx) {
        try {
            if (!TextUtils.isEmpty(str)) {
                if (i == 2) {
                    k.a(this.m, str, campaignEx);
                } else {
                    k.b(this.m, str);
                }
            }
        } catch (Throwable th) {
            h.c("Mintegral SDK M", th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007e A[Catch: Throwable -> 0x006b, TryCatch #0 {Throwable -> 0x006b, blocks: (B:4:0x0004, B:6:0x0012, B:15:0x0035, B:16:0x0040, B:18:0x0046, B:21:0x0063, B:25:0x0076, B:8:0x001e, B:11:0x0028, B:26:0x007e, B:29:0x0088), top: B:31:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e A[Catch: Throwable -> 0x006b, TryCatch #0 {Throwable -> 0x006b, blocks: (B:4:0x0004, B:6:0x0012, B:15:0x0035, B:16:0x0040, B:18:0x0046, B:21:0x0063, B:25:0x0076, B:8:0x001e, B:11:0x0028, B:26:0x007e, B:29:0x0088), top: B:31:0x0004 }] */
    private boolean a(CampaignEx campaignEx, CommonJumpLoader.JumpLoaderResult jumpLoaderResult, boolean z, int i) {
        boolean z2 = false;
        if (z) {
            try {
                int iIntValue = Integer.valueOf(campaignEx.getLandingType()).intValue();
                if (iIntValue == 1) {
                    k.b(this.m, jumpLoaderResult.getUrl());
                    z2 = true;
                } else if (iIntValue == 2) {
                    k.a(this.m, jumpLoaderResult.getUrl(), campaignEx);
                    z2 = true;
                } else if (campaignEx.getPackageName() == null || !k.a.a(this.m, "market://details?id=" + campaignEx.getPackageName())) {
                    a(i, jumpLoaderResult.getUrl(), campaignEx);
                } else {
                    z2 = true;
                }
                if (z2) {
                    a(jumpLoaderResult, campaignEx, true);
                    if (this.q != null && z) {
                        this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                    }
                } else {
                    a(jumpLoaderResult, campaignEx, true);
                    if (this.q != null && z) {
                        this.q.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
                    }
                }
            } catch (Throwable th) {
                h.c("Mintegral SDK M", th.getMessage(), th);
            }
        } else if (z2) {
            a(jumpLoaderResult, campaignEx, true);
            if (this.q != null) {
                this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            }
        } else {
            a(jumpLoaderResult, campaignEx, true);
            if (this.q != null) {
                this.q.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
            }
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024 A[Catch: Throwable -> 0x0038, TryCatch #0 {Throwable -> 0x0038, blocks: (B:4:0x0004, B:6:0x0010, B:9:0x001a, B:11:0x0024, B:14:0x002e), top: B:18:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x0010 A[Catch: Throwable -> 0x0038, TryCatch #0 {Throwable -> 0x0038, blocks: (B:4:0x0004, B:6:0x0010, B:9:0x001a, B:11:0x0024, B:14:0x002e), top: B:18:0x0004 }] */
    private boolean a(CampaignEx campaignEx, CommonJumpLoader.JumpLoaderResult jumpLoaderResult, boolean z) {
        boolean z2 = false;
        if (z) {
            try {
                k.b(this.m, campaignEx.getClickURL());
                z2 = true;
                if (z2) {
                    a(jumpLoaderResult, campaignEx, true);
                    if (this.q != null && z) {
                        this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                    }
                } else {
                    a(jumpLoaderResult, campaignEx, true);
                    if (this.q != null && z) {
                        this.q.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
                    }
                }
            } catch (Throwable th) {
                h.c("Mintegral SDK M", th.getMessage(), th);
            }
        } else if (z2) {
            a(jumpLoaderResult, campaignEx, true);
            if (this.q != null) {
                this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
            }
        } else {
            a(jumpLoaderResult, campaignEx, true);
            if (this.q != null) {
                this.q.onRedirectionFailed(campaignEx, jumpLoaderResult.getUrl());
            }
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(CampaignEx campaignEx, CommonJumpLoader.JumpLoaderResult jumpLoaderResult, boolean z, boolean z2, Boolean bool) {
        try {
            if (this.w) {
                MIntegralConstans.ALLOW_APK_DOWNLOAD = com.mintegral.msdk.b.a.aQ();
                if (campaignEx == null || jumpLoaderResult == null) {
                    if (z) {
                        a(jumpLoaderResult, campaignEx, true);
                        if (this.q != null && z) {
                            this.q.onRedirectionFailed(null, null);
                            return;
                        }
                        return;
                    }
                    return;
                }
                int iD = d();
                int code = jumpLoaderResult.getCode();
                if (!bool.booleanValue()) {
                    if (!TextUtils.isEmpty(jumpLoaderResult.getUrl())) {
                        a(campaignEx, jumpLoaderResult.getUrl(), bool.booleanValue());
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(jumpLoaderResult.getUrl()) && z) {
                    int linkType = campaignEx.getLinkType();
                    if (linkType == 2) {
                        a(campaignEx, jumpLoaderResult, z, d());
                        return;
                    }
                    if (linkType == 3) {
                        a(campaignEx, jumpLoaderResult, z);
                        return;
                    }
                    k.b(this.m, campaignEx.getClickURL());
                    a(jumpLoaderResult, campaignEx, true);
                    if (this.q != null && z) {
                        this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                        return;
                    }
                    return;
                }
                if (code == 1) {
                    h.b("Mintegral SDK M", "Jump to Google Play: " + jumpLoaderResult.getUrl());
                    if (!TextUtils.isEmpty(campaignEx.getPackageName()) && !TextUtils.isEmpty(jumpLoaderResult.getUrl()) && jumpLoaderResult.getUrl().contains(campaignEx.getPackageName()) && z) {
                        if (!k.a.a(this.m, jumpLoaderResult.getUrl())) {
                            a(iD, jumpLoaderResult.getUrl(), campaignEx);
                        }
                    } else if (z) {
                        if (TextUtils.isEmpty(campaignEx.getPackageName()) || !k.a.a(this.m, "market://details?id=" + campaignEx.getPackageName())) {
                            a(iD, jumpLoaderResult.getUrl(), campaignEx);
                        }
                        h.d("Mintegral SDK M", "code market This pkg is " + campaignEx.getPackageName());
                    }
                    if (this.q != null && z) {
                        this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                    }
                } else if (code == 3) {
                    if (z) {
                        if (MIntegralConstans.ALLOW_APK_DOWNLOAD) {
                            h.b("Mintegral SDK M", "Jump to download: " + jumpLoaderResult.getUrl());
                            a(campaignEx, jumpLoaderResult.getUrl(), bool.booleanValue());
                        } else {
                            k.b(this.m, jumpLoaderResult.getUrl());
                        }
                    }
                    if (this.q != null && z) {
                        this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                    }
                } else if (z) {
                    h.b("Mintegral SDK M", "Jump to Web: " + jumpLoaderResult.getUrl());
                    if (3 == campaignEx.getLinkType()) {
                        a(campaignEx, jumpLoaderResult, z);
                        return;
                    } else {
                        if (2 == campaignEx.getLinkType()) {
                            a(campaignEx, jumpLoaderResult, z, d());
                            return;
                        }
                        k.b(this.m, jumpLoaderResult.getUrl());
                        if (this.q != null && z) {
                            this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                        }
                    }
                }
                if (a(campaignEx.getLinkType(), jumpLoaderResult.getUrl())) {
                    a(jumpLoaderResult, campaignEx, false);
                } else {
                    a(jumpLoaderResult, campaignEx, true);
                }
                if (this.q != null && !z && z2) {
                    this.q.onFinishRedirection(campaignEx, jumpLoaderResult.getUrl());
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private int d() {
        try {
            if (this.t != null) {
                return this.t.X();
            }
            return 1;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 1;
        }
    }

    private static boolean a(int i, String str) {
        boolean z = false;
        try {
            if (i == 2) {
                if (k.a.a(str)) {
                    z = true;
                }
            } else if (!TextUtils.isEmpty(str)) {
                z = true;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x008c A[Catch: Throwable -> 0x0076, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0076, blocks: (B:3:0x0002, B:5:0x001a, B:8:0x0027, B:19:0x008c, B:27:0x013f, B:24:0x0136, B:26:0x013a, B:10:0x0031, B:15:0x006e, B:21:0x00be), top: B:32:0x0002, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x013f A[Catch: Throwable -> 0x0076, TRY_LEAVE, TryCatch #1 {Throwable -> 0x0076, blocks: (B:3:0x0002, B:5:0x001a, B:8:0x0027, B:19:0x008c, B:27:0x013f, B:24:0x0136, B:26:0x013a, B:10:0x0031, B:15:0x006e, B:21:0x00be), top: B:32:0x0002, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private void a(final CampaignEx campaignEx, final String str, final boolean z) {
        try {
            String string = s.b(com.mintegral.msdk.base.controller.a.d().i(), str, "").toString();
            if (!TextUtils.isEmpty(string)) {
                File file = new File(string);
                if (MintegralFilesBridge.fileExists(file)) {
                    if (z) {
                        b.a(this.m, Uri.fromFile(file));
                    }
                } else {
                    s.a(com.mintegral.msdk.base.controller.a.d().i(), str + "isDowning", Long.valueOf(System.currentTimeMillis()));
                    Class.forName("com.mintegral.msdk.mtgdownload.b");
                    Class.forName("com.mintegral.msdk.mtgdownload.g");
                    if (z) {
                        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.click.a.10
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                a.a(a.this, campaignEx, str, z);
                            }
                        }));
                    } else {
                        try {
                            Class<?> cls = Class.forName("com.mintegral.msdk.mtgdownload.g");
                            Object objNewInstance = cls.getConstructor(Context.class, String.class).newInstance(com.mintegral.msdk.base.controller.a.d().i(), str);
                            cls.getMethod("setTitle", String.class).invoke(objNewInstance, campaignEx.getAppName());
                            cls.getMethod("setDownloadListener", IDownloadListener.class).invoke(objNewInstance, new IDownloadListener() { // from class: com.mintegral.msdk.click.a.4
                                @Override // com.mintegral.msdk.out.IDownloadListener
                                public final void onStatus(int i) {
                                }

                                @Override // com.mintegral.msdk.out.IDownloadListener
                                public final void onStart() {
                                    a.a(campaignEx, a.this.m, "start");
                                    if (a.this.q != null) {
                                        a.this.q.onDownloadStart(null);
                                    }
                                }

                                @Override // com.mintegral.msdk.out.IDownloadListener
                                public final void onProgressUpdate(int i) {
                                }

                                @Override // com.mintegral.msdk.out.IDownloadListener
                                public final void onEnd(int i, int i2, String str2) {
                                    h.b("Mintegral SDK M", "download listener onEnd result = " + i + " nid = " + i2 + " file = " + str2 + "-sdkclick:" + z);
                                    s.a(com.mintegral.msdk.base.controller.a.d().i(), str + "isDowning", 0L);
                                    if (!TextUtils.isEmpty(str2)) {
                                        a.a(campaignEx, a.this.m, TtmlNode.END);
                                        com.mintegral.msdk.base.b.g.b(i.a(com.mintegral.msdk.base.controller.a.d().i())).a(campaignEx);
                                        File file2 = new File(str2);
                                        if (MintegralFilesBridge.fileExists(file2) && z) {
                                            b.a(a.this.m, Uri.fromFile(file2));
                                            s.a(com.mintegral.msdk.base.controller.a.d().i(), str, str2);
                                        } else if (!z) {
                                            s.a(com.mintegral.msdk.base.controller.a.d().i(), str, str2);
                                        }
                                    }
                                    if (a.this.q != null && i == 1) {
                                        a.this.q.onDownloadFinish(campaignEx);
                                    }
                                }
                            });
                            cls.getMethod("start", new Class[0]).invoke(objNewInstance, new Object[0]);
                        } catch (Throwable th) {
                            if (MIntegralConstans.DEBUG) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
            } else {
                long jLongValue = ((Long) s.b(com.mintegral.msdk.base.controller.a.d().i(), str + "isDowning", 0L)).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                if (jLongValue != 0 && jCurrentTimeMillis < 600000) {
                    if (z) {
                        a(campaignEx, this.m, "downloading");
                    }
                } else {
                    s.a(com.mintegral.msdk.base.controller.a.d().i(), str + "isDowning", Long.valueOf(System.currentTimeMillis()));
                    Class.forName("com.mintegral.msdk.mtgdownload.b");
                    Class.forName("com.mintegral.msdk.mtgdownload.g");
                    if (z) {
                        MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.click.a.10
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                a.a(a.this, campaignEx, str, z);
                            }
                        }));
                    } else {
                        Class<?> cls2 = Class.forName("com.mintegral.msdk.mtgdownload.g");
                        Object objNewInstance2 = cls2.getConstructor(Context.class, String.class).newInstance(com.mintegral.msdk.base.controller.a.d().i(), str);
                        cls2.getMethod("setTitle", String.class).invoke(objNewInstance2, campaignEx.getAppName());
                        cls2.getMethod("setDownloadListener", IDownloadListener.class).invoke(objNewInstance2, new IDownloadListener() { // from class: com.mintegral.msdk.click.a.4
                            @Override // com.mintegral.msdk.out.IDownloadListener
                            public final void onStatus(int i) {
                            }

                            @Override // com.mintegral.msdk.out.IDownloadListener
                            public final void onStart() {
                                a.a(campaignEx, a.this.m, "start");
                                if (a.this.q != null) {
                                    a.this.q.onDownloadStart(null);
                                }
                            }

                            @Override // com.mintegral.msdk.out.IDownloadListener
                            public final void onProgressUpdate(int i) {
                            }

                            @Override // com.mintegral.msdk.out.IDownloadListener
                            public final void onEnd(int i, int i2, String str2) {
                                h.b("Mintegral SDK M", "download listener onEnd result = " + i + " nid = " + i2 + " file = " + str2 + "-sdkclick:" + z);
                                s.a(com.mintegral.msdk.base.controller.a.d().i(), str + "isDowning", 0L);
                                if (!TextUtils.isEmpty(str2)) {
                                    a.a(campaignEx, a.this.m, TtmlNode.END);
                                    com.mintegral.msdk.base.b.g.b(i.a(com.mintegral.msdk.base.controller.a.d().i())).a(campaignEx);
                                    File file2 = new File(str2);
                                    if (MintegralFilesBridge.fileExists(file2) && z) {
                                        b.a(a.this.m, Uri.fromFile(file2));
                                        s.a(com.mintegral.msdk.base.controller.a.d().i(), str, str2);
                                    } else if (!z) {
                                        s.a(com.mintegral.msdk.base.controller.a.d().i(), str, str2);
                                    }
                                }
                                if (a.this.q != null && i == 1) {
                                    a.this.q.onDownloadFinish(campaignEx);
                                }
                            }
                        });
                        cls2.getMethod("start", new Class[0]).invoke(objNewInstance2, new Object[0]);
                    }
                }
            }
        } catch (Throwable th2) {
            h.b("downloadapk", "can't find download jar, use simple method");
            MintegralThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.mintegral.msdk.click.a.2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    a.a(a.this, campaignEx, str, z);
                }
            }));
        }
    }

    public static void a(CampaignEx campaignEx, Context context, String str) {
        try {
            if (str.equals("start") || str.equals("downloading")) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    a(context);
                } else {
                    Message messageObtainMessage = g.obtainMessage(0);
                    messageObtainMessage.obj = context;
                    g.sendMessage(messageObtainMessage);
                }
            }
            if (campaignEx != null && campaignEx.getNativeVideoTracking() != null) {
                if (str.equals("start") || str.equals("shortcuts_start")) {
                    if (campaignEx.getNativeVideoTracking().a() != null) {
                        for (int i = 0; i < campaignEx.getNativeVideoTracking().a().length; i++) {
                            a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().a()[i], false, false);
                        }
                        return;
                    }
                    return;
                }
                if (str.equals(TtmlNode.END)) {
                    if (campaignEx.getNativeVideoTracking().b() != null) {
                        for (int i2 = 0; i2 < campaignEx.getNativeVideoTracking().b().length; i2++) {
                            a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().b()[i2], false, false);
                        }
                        return;
                    }
                    return;
                }
                if (str.equals("install")) {
                    if (campaignEx.getNativeVideoTracking().c() != null) {
                        for (int i3 = 0; i3 < campaignEx.getNativeVideoTracking().c().length; i3++) {
                            a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().c()[i3], false, false);
                        }
                    }
                    com.mintegral.msdk.base.b.g.b(i.a(context)).i(campaignEx.getPackageName());
                }
            }
        } catch (Throwable th) {
            h.c("Mintegral SDK M", th.getMessage(), th);
        }
    }

    public static void a(Context context) {
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB != null) {
            if (com.mintegral.msdk.base.controller.a.d().i() == null && context != null) {
                Toast.makeText(context, aVarB.P(), 0).show();
            } else {
                Toast.makeText(com.mintegral.msdk.base.controller.a.d().i(), aVarB.P(), 0).show();
            }
        }
    }

    static /* synthetic */ void a(a aVar, CampaignEx campaignEx) {
        try {
            Intent intent = new Intent(aVar.m, (Class<?>) LoadingActivity.class);
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 268435456);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, CampaignEx.JSON_KEY_ICON_URL, campaignEx.getIconUrl());
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(aVar.m, intent);
        } catch (Exception e2) {
            h.c("Mintegral SDK M", "Exception", e2);
        }
    }

    static /* synthetic */ void g(a aVar) {
        try {
            Intent intent = new Intent();
            safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, "ExitApp");
            safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(aVar.m, intent);
        } catch (Exception e2) {
            h.c("Mintegral SDK M", "Exception", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:77:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static /* synthetic */ void a(a aVar, CampaignEx campaignEx, String str, boolean z) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStreamUrlConnectionGetInputStream;
        FileOutputStream fileOutputStreamFileOutputStreamCtor;
        h.d("Mintegral SDK M", "CommonclickControl    simple");
        try {
            File file = new File(com.mintegral.msdk.base.utils.e.a("/apk", aVar.m, new boolean[1]), b.a(str));
            if (MintegralFilesBridge.fileExists(file)) {
                MintegralFilesBridge.fileDelete(file);
            }
            aVar.x.sendMessage(aVar.x.obtainMessage(0));
            if (z) {
                a(campaignEx, aVar.m, "start");
            } else {
                a(campaignEx, aVar.m, "shortcuts_start");
            }
            URLConnection uRLConnectionUrlOpenConnection = MintegralNetworkBridge.urlOpenConnection(new URL(str));
            uRLConnectionUrlOpenConnection.setConnectTimeout(8000);
            int contentLength = uRLConnectionUrlOpenConnection.getContentLength();
            double d2 = 100.0d / ((double) contentLength);
            inputStreamUrlConnectionGetInputStream = MintegralNetworkBridge.urlConnectionGetInputStream(uRLConnectionUrlOpenConnection);
            try {
                byte[] bArr = new byte[1024];
                fileOutputStreamFileOutputStreamCtor = MintegralFilesBridge.fileOutputStreamCtor(file, true);
                int i = 0;
                int i2 = 0;
                while (true) {
                    try {
                        int i3 = inputStreamUrlConnectionGetInputStream.read(bArr);
                        if (i3 == -1) {
                            break;
                        }
                        fileOutputStreamFileOutputStreamCtor.write(bArr, 0, i3);
                        i2 += i3;
                        int i4 = (int) (((double) i2) * d2);
                        if (i >= 512 || i4 == 100) {
                            Message messageObtainMessage = aVar.x.obtainMessage(1);
                            messageObtainMessage.arg1 = i4;
                            aVar.x.sendMessage(messageObtainMessage);
                            i = 0;
                        }
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStreamFileOutputStreamCtor;
                        try {
                            th.printStackTrace();
                            Message messageObtainMessage2 = aVar.x.obtainMessage(3);
                            messageObtainMessage2.obj = th;
                            aVar.x.sendMessage(messageObtainMessage2);
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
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
                        } catch (Throwable th2) {
                            th = th2;
                            fileOutputStreamFileOutputStreamCtor = fileOutputStream;
                            if (fileOutputStreamFileOutputStreamCtor != null) {
                                fileOutputStreamFileOutputStreamCtor.close();
                            }
                            if (inputStreamUrlConnectionGetInputStream != null) {
                                inputStreamUrlConnectionGetInputStream.close();
                            }
                            throw th;
                        }
                    }
                }
                if (i2 == contentLength) {
                    s.a(com.mintegral.msdk.base.controller.a.d().i(), str + "isDowning", 0L);
                    Message messageObtainMessage3 = aVar.x.obtainMessage(2);
                    messageObtainMessage3.obj = campaignEx;
                    com.mintegral.msdk.base.b.g.b(i.a(com.mintegral.msdk.base.controller.a.d().i())).a(campaignEx);
                    aVar.x.sendMessage(messageObtainMessage3);
                    if (MintegralFilesBridge.fileExists(file) && z) {
                        b.a(aVar.m, Uri.fromFile(file));
                        s.a(com.mintegral.msdk.base.controller.a.d().i(), str, file.getAbsolutePath());
                    } else if (!z) {
                        s.a(com.mintegral.msdk.base.controller.a.d().i(), str, file.getAbsolutePath());
                    }
                }
                try {
                    fileOutputStreamFileOutputStreamCtor.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                if (inputStreamUrlConnectionGetInputStream != null) {
                    try {
                        inputStreamUrlConnectionGetInputStream.close();
                    } catch (IOException e5) {
                        e5.printStackTrace();
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
            inputStreamUrlConnectionGetInputStream = null;
        }
    }
}
