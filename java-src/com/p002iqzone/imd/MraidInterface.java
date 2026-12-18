package com.p002iqzone.imd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import iqzone.af;
import iqzone.ai;
import iqzone.dz;
import iqzone.ew;
import iqzone.ez;
import iqzone.fb;
import iqzone.fj;
import iqzone.gd;
import iqzone.go;
import iqzone.gr;
import iqzone.gv;
import iqzone.kw;
import iqzone.lb;
import iqzone.lf;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes.dex */
public class MraidInterface {
    private static final Logger a = null;
    private final Executor b;
    private final ExecutorService c;
    private final Context d;
    private final gd e;
    private final Map<String, String> f;
    private final gr g;
    private final kw<Void, fb> h;
    private final RelativeLayout i;
    private final RelativeLayout j;
    private final fj k;
    private fb l;
    private final RelativeLayout m;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/imd/MraidInterface;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/imd/MraidInterface;-><clinit>()V");
            safedk_MraidInterface_clinit_aa505673551b7a81490fa8b4e386c5e3();
            startTimeStats.stopMeasure("Lcom/iqzone/imd/MraidInterface;-><clinit>()V");
        }
    }

    static void safedk_MraidInterface_clinit_aa505673551b7a81490fa8b4e386c5e3() {
        a = LoggerFactory.getLogger(MraidInterface.class);
    }

    public MraidInterface(Context context, fj iqzoneContext, gd onComplete, Map<String, String> props, gr listener, kw<Void, fb> vidDoneCallback, RelativeLayout relative, ExecutorService bulkThreadService) {
        this.k = iqzoneContext;
        this.c = bulkThreadService;
        this.b = new lf(new lb(bulkThreadService));
        this.d = context;
        this.e = onComplete;
        this.f = props;
        this.g = listener;
        this.h = vidDoneCallback;
        this.i = new RelativeLayout(context);
        this.j = new RelativeLayout(context);
        this.m = relative;
    }

    @JavascriptInterface
    public void startVideo() {
        a.debug("starting video");
        Handler handler = new af(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: com.iqzone.imd.MraidInterface.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (MraidInterface.this.l != null) {
                        MraidInterface.this.l.a();
                        MraidInterface.this.e.b();
                    }
                } catch (Throwable t) {
                    MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, t);
                }
            }
        });
    }

    @JavascriptInterface
    public void close() {
        a.debug("close called");
        this.e.a();
    }

    @JavascriptInterface
    public void hide() {
        a.debug("hide called");
        this.e.a();
    }

    @JavascriptInterface
    public void replayVideo() {
        a.debug("replaying video");
        Handler handler = new af(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: com.iqzone.imd.MraidInterface.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MraidInterface.this.i.removeAllViews();
                    RelativeLayout relativeLayout = MraidInterface.this.i;
                    RelativeLayout relativeLayout2 = MraidInterface.this.j;
                    if (relativeLayout2 != null) {
                        relativeLayout.addView(relativeLayout2);
                    }
                    MraidInterface.this.l.a(true);
                    MraidInterface.this.l.d();
                    MraidInterface.this.l.a();
                } catch (Throwable t) {
                    MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, t);
                }
            }
        });
    }

    @JavascriptInterface
    public void noVideoFound() {
        a.debug("no video found, calling regular oncomplete");
        Handler handler = new af(Looper.getMainLooper());
        handler.post(new Runnable() { // from class: com.iqzone.imd.MraidInterface.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    MraidInterface.this.e.a(new ai(MraidInterface.this.k, MraidInterface.this.m), new go() { // from class: com.iqzone.imd.MraidInterface.3.1
                        @Override // iqzone.go
                        public void a() {
                            dz.a(MraidInterface.this.m);
                            if (MraidInterface.this.m.getChildCount() > 0) {
                                dz.a(MraidInterface.this.m.getChildAt(0));
                            }
                        }

                        @Override // iqzone.go
                        public void b() {
                            if (MraidInterface.this.m.getChildCount() > 0) {
                                MraidInterface.this.m.removeAllViews();
                            }
                        }
                    });
                } catch (Throwable t) {
                    MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, t);
                }
            }
        });
    }

    @JavascriptInterface
    public void loadVideo(String url, String clickUrl) {
        a.debug("loading video: " + url + " with clickUrl=" + clickUrl);
        IQzoneThreadBridge.executorExecute(this.b, new AnonymousClass4(url, clickUrl));
    }

    /* JADX INFO: renamed from: com.iqzone.imd.MraidInterface$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        AnonymousClass4(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            File cacheDir;
            try {
                if (MraidInterface.this.hasPermission(MraidInterface.this.d, "android.permission.WRITE_EXTERNAL_STORAGE") && Build.VERSION.SDK_INT < 23) {
                    cacheDir = new File(IQzoneFilesBridge.fileGetPath(Environment.getExternalStorageDirectory()) + "/postitial/ads/mopub");
                } else {
                    cacheDir = new File(IQzoneFilesBridge.fileGetPath(MraidInterface.this.d.getCacheDir()) + "/postitial/ads/mopub");
                }
                IQzoneFilesBridge.fileMkdirs(cacheDir);
                File videoFile = new File(cacheDir, MraidInterface.this.d.getPackageName() + "-video-cache-file" + (this.a.toLowerCase().endsWith(".mp4") ? ".mp4" : ""));
                FileOutputStream out = IQzoneFilesBridge.fileOutputStreamCtor(videoFile);
                ew.a(out, this.a);
                Handler handler = new af(Looper.getMainLooper());
                handler.post(new AnonymousClass1(videoFile, handler));
            } catch (FileNotFoundException e) {
                MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                MraidInterface.this.e.a(new gv("FILE NOT FOUND", e));
                MraidInterface.this.l = null;
            } catch (MalformedURLException e2) {
                MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                MraidInterface.this.e.a(new gv("MalformedURLException", e2));
                MraidInterface.this.l = null;
            } catch (SocketException e3) {
                MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                MraidInterface.this.e.a(new gv("SocketException", e3));
                MraidInterface.this.l = null;
            } catch (IOException e4) {
                MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e4);
                MraidInterface.this.e.a(new gv("IOException", e4));
                MraidInterface.this.l = null;
            } catch (Throwable t) {
                MraidInterface.a.error(HttpFunctions.ERROR_PREFIX, t);
                MraidInterface.this.e.a(new gv("ERROR", t));
            }
        }

        /* JADX INFO: renamed from: com.iqzone.imd.MraidInterface$4$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ File a;
            final /* synthetic */ Handler b;

            AnonymousClass1(File file, Handler handler) {
                this.a = file;
                this.b = handler;
            }

            @Override // java.lang.Runnable
            public void run() {
                MraidInterface.this.j.setBackgroundColor(-16777216);
                MraidInterface.this.l = new fb(MraidInterface.this.d, MraidInterface.this.k, Uri.fromFile(this.a), new kw<Void, Void>() { // from class: com.iqzone.imd.MraidInterface.4.1.1
                    @Override // iqzone.kw
                    public Void a(Void value) {
                        MraidInterface.this.e.a(true);
                        return null;
                    }
                }, MraidInterface.this.j, this.b, MraidInterface.this.c, null, new kw<Void, fb>() { // from class: com.iqzone.imd.MraidInterface.4.1.2
                    @Override // iqzone.kw
                    public Void a(fb value) {
                        return null;
                    }
                }, new kw<Void, fb>() { // from class: com.iqzone.imd.MraidInterface.4.1.3
                    @Override // iqzone.kw
                    public Void a(fb value) {
                        value.d();
                        MraidInterface.this.i.removeAllViews();
                        RelativeLayout relativeLayout = MraidInterface.this.i;
                        RelativeLayout relativeLayout2 = MraidInterface.this.m;
                        if (relativeLayout2 != null) {
                            relativeLayout.addView(relativeLayout2);
                        }
                        MraidInterface.this.e.a(false);
                        MraidInterface.this.h.a(value);
                        return null;
                    }
                }, new kw<Void, Void>() { // from class: com.iqzone.imd.MraidInterface.4.1.4
                    @Override // iqzone.kw
                    public Void a(Void value) {
                        MraidInterface.a.error("ERROR IN VIDEO");
                        MraidInterface.this.e.a(new gv("ERROR IN VIDEO"));
                        return null;
                    }
                }, 0, false);
                MraidInterface.this.l.a(new kw<Void, Void>() { // from class: com.iqzone.imd.MraidInterface.4.1.5
                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                    }

                    @Override // iqzone.kw
                    public Void a(Void value) {
                        try {
                            if (AnonymousClass4.this.b != null && !AnonymousClass4.this.b.equals("")) {
                                MraidInterface.this.e.a(false);
                                MraidInterface.a.debug("Video clicked");
                                MraidInterface.this.g.a();
                                if (MraidInterface.this.l.e().isPlaying()) {
                                    MraidInterface.this.l.e().a();
                                }
                                RelativeLayout progressSpin = (RelativeLayout) new ez(MraidInterface.this.d).a();
                                RelativeLayout blackBackground = new RelativeLayout(MraidInterface.this.d);
                                blackBackground.setBackgroundColor(-16777216);
                                RelativeLayout relativeLayout = MraidInterface.this.j;
                                if (blackBackground != null) {
                                    relativeLayout.addView(blackBackground);
                                }
                                RelativeLayout relativeLayout2 = MraidInterface.this.j;
                                if (progressSpin != null) {
                                    relativeLayout2.addView(progressSpin);
                                }
                                final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(AnonymousClass4.this.b));
                                if (!(MraidInterface.this.d instanceof Activity)) {
                                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                                }
                                Handler handler = new af();
                                Runnable progressSpinCheck = new Runnable() { // from class: com.iqzone.imd.MraidInterface.4.1.5.1
                                    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                                        if (p1 == null) {
                                            return;
                                        }
                                        BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                                        IQzoneCameraBridge.activityStartActivity(p0, p1);
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(MraidInterface.this.d, clickThroughBrowserIntent);
                                    }
                                };
                                handler.postDelayed(progressSpinCheck, 100L);
                                return null;
                            }
                            return null;
                        } catch (Throwable t) {
                            MraidInterface.a.error("ERROR", t);
                            return null;
                        }
                    }
                });
                MraidInterface.this.l.b();
                MraidInterface.this.l.d();
                RelativeLayout relativeLayout = MraidInterface.this.i;
                RelativeLayout relativeLayout2 = MraidInterface.this.j;
                if (relativeLayout2 != null) {
                    relativeLayout.addView(relativeLayout2);
                }
                MraidInterface.this.e.a(new ai(MraidInterface.this.k, MraidInterface.this.i), new go() { // from class: com.iqzone.imd.MraidInterface.4.1.6
                    @Override // iqzone.go
                    public void a() {
                        dz.a(MraidInterface.this.m);
                        if (MraidInterface.this.m.getChildCount() > 0) {
                            dz.a(MraidInterface.this.m.getChildAt(0));
                        }
                    }

                    @Override // iqzone.go
                    public void b() {
                        if (MraidInterface.this.l != null) {
                            MraidInterface.this.l.b();
                            MraidInterface.this.l.d();
                        }
                        if (MraidInterface.this.m.getChildCount() > 0) {
                            MraidInterface.this.m.removeAllViews();
                        }
                    }
                });
            }
        }
    }

    public boolean hasPermission(Context context, String permission) {
        a.debug("hasPermission called");
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (info.requestedPermissions == null) {
                return false;
            }
            for (String p : info.requestedPermissions) {
                if (p.equals(permission)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable e) {
            a.error("ERROR", e);
            return false;
        }
    }
}
