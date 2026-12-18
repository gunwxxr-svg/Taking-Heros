package iqzone;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: CustomVideoRenderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class dr extends gp {
    private static final Logger b = null;
    final ec a;
    private final Context c;
    private final gr d;
    private final fj e;
    private String f;
    private final Executor g;
    private File h;
    private gz i;
    private boolean j;
    private eb k;
    private final ExecutorService l;
    private final ExecutorService m;
    private RelativeLayout n;
    private nj o;
    private final ae p;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dr;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dr;-><clinit>()V");
            safedk_dr_clinit_b7209e2cca4d1ebbf60c9a516fa25f5c();
            startTimeStats.stopMeasure("Liqzone/dr;-><clinit>()V");
        }
    }

    static void safedk_dr_clinit_b7209e2cca4d1ebbf60c9a516fa25f5c() {
        b = LoggerFactory.getLogger(dr.class);
    }

    public dr(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, ExecutorService bulkThreadService) throws gv {
        super(properties);
        this.j = false;
        this.p = new ae(bulkThreadService);
        this.e = iQzoneContext;
        this.m = bulkThreadService;
        this.g = new lf(new lb(bulkThreadService));
        this.l = bulkThreadService;
        this.c = context;
        this.d = listener;
        this.i = new gz(properties);
        this.a = ed.a(properties);
        if (this.a == null) {
            b.debug("Couldn't extract configuration");
            throw new gv("ERROR parsing video ad");
        }
        String vidURL = this.a.h();
        if (vidURL == null || vidURL.trim().isEmpty()) {
            b.debug("custom video url was null");
            throw new gv("Failed to get ad URL");
        }
        b.debug("extracted URL" + vidURL);
        this.f = vidURL;
    }

    protected void finalize() throws Throwable {
        eo.a(this.h);
        super.finalize();
    }

    @Override // iqzone.gj
    public void a(gd onComplete) throws gv {
        this.n = new RelativeLayout(this.c);
        onComplete.a(new ai(this.e, this.n), new go() { // from class: iqzone.dr.1
            @Override // iqzone.go
            public void a() {
                dz.a(dr.this.n);
            }

            @Override // iqzone.go
            public void b() {
                nj videoView = (nj) dr.this.n.findViewById(ey.d);
                if (videoView != null) {
                    videoView.a();
                }
                eo.a(dr.this.h);
            }
        });
        IQzoneThreadBridge.executorExecute(this.g, new AnonymousClass2(onComplete));
    }

    /* JADX INFO: renamed from: iqzone.dr$2, reason: invalid class name */
    /* JADX INFO: compiled from: CustomVideoRenderEngine.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ gd a;

        AnonymousClass2(gd gdVar) {
            this.a = gdVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String maxVids = dr.this.d().get("MAX_VIDS");
                if (maxVids == null) {
                    maxVids = CampaignEx.CLICKMODE_ON;
                }
                int max = Integer.valueOf(maxVids).intValue();
                dr.this.h = eo.a(dr.this.c, dr.this.f, max);
                Handler handler = new af(Looper.getMainLooper());
                String vidClickURL = dr.this.a.g();
                handler.post(new AnonymousClass1(handler, vidClickURL));
            } catch (FileNotFoundException e) {
                dr.b.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                this.a.a(new gv("FILE NOT FOUND", e));
            } catch (MalformedURLException e2) {
                dr.b.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                this.a.a(new gv("MalformedURLException", e2));
            } catch (IOException e3) {
                dr.b.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                this.a.a(new gv("IOException", e3));
            }
        }

        /* JADX INFO: renamed from: iqzone.dr$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: CustomVideoRenderEngine.java */
        /* JADX INFO: loaded from: classes.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ Handler a;
            final /* synthetic */ String b;

            AnonymousClass1(Handler handler, String str) {
                this.a = handler;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                RelativeLayout.LayoutParams holderParams = new RelativeLayout.LayoutParams(-2, -2);
                holderParams.addRule(13);
                RelativeLayout adHolder = new RelativeLayout(dr.this.c);
                adHolder.setLayoutParams(holderParams);
                final fb player = new fb(dr.this.c, dr.this.e, Uri.fromFile(dr.this.h), new kw<Void, Void>() { // from class: iqzone.dr.2.1.1
                    @Override // iqzone.kw
                    public Void a(Void value) {
                        return null;
                    }
                }, dr.this.n, this.a, dr.this.l, null, 0, false);
                player.a(new kw<Void, Void>() { // from class: iqzone.dr.2.1.2
                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                    }

                    @Override // iqzone.kw
                    public Void a(Void value) {
                        if (AnonymousClass1.this.b != null) {
                            dr.b.debug("Video clicked");
                            if (!dr.this.j) {
                                dr.this.j = true;
                                dr.b.debug("Video click HANDLED");
                                ha.a(new dq(dr.this.c), dr.this.i.b());
                                if (player.e().isPlaying()) {
                                    player.e().a();
                                }
                                RelativeLayout progressSpin = (RelativeLayout) new ez(dr.this.c).a();
                                RelativeLayout blackBackground = new RelativeLayout(dr.this.c);
                                blackBackground.setBackgroundColor(-16777216);
                                RelativeLayout relativeLayout = dr.this.n;
                                if (blackBackground != null) {
                                    relativeLayout.addView(blackBackground);
                                }
                                RelativeLayout relativeLayout2 = dr.this.n;
                                if (progressSpin != null) {
                                    relativeLayout2.addView(progressSpin);
                                }
                                final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(AnonymousClass1.this.b));
                                if (!(dr.this.c instanceof Activity)) {
                                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                                }
                                Handler handler = new Handler();
                                Runnable progressSpinCheck = new Runnable() { // from class: iqzone.dr.2.1.2.1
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
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dr.this.c, clickThroughBrowserIntent);
                                    }
                                };
                                handler.postDelayed(progressSpinCheck, 100L);
                                return null;
                            }
                            return null;
                        }
                        return null;
                    }
                });
                dr.this.o = (nj) dr.this.n.findViewById(ey.d);
                dr.this.k = new eb(dr.this.o, dr.this.a, dr.this.c, dr.this.m);
                dr.this.p.a(new AnonymousClass3(player, adHolder, holderParams));
            }

            /* JADX INFO: renamed from: iqzone.dr$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: CustomVideoRenderEngine.java */
            /* JADX INFO: loaded from: classes2.dex */
            class AnonymousClass3 implements Runnable {
                final /* synthetic */ fb a;
                final /* synthetic */ RelativeLayout b;
                final /* synthetic */ RelativeLayout.LayoutParams c;

                AnonymousClass3(fb fbVar, RelativeLayout relativeLayout, RelativeLayout.LayoutParams layoutParams) {
                    this.a = fbVar;
                    this.b = relativeLayout;
                    this.c = layoutParams;
                }

                @Override // java.lang.Runnable
                public void run() {
                    dr.this.c();
                    dr.b.debug("player.mute and player.start");
                    this.a.b();
                    this.a.a();
                    nf watch = new nf();
                    watch.a();
                    Runnable progressCheck = new RunnableC02611(watch);
                    dr.this.k.a.post(progressCheck);
                }

                /* JADX INFO: renamed from: iqzone.dr$2$1$3$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: CustomVideoRenderEngine.java */
                class RunnableC02611 implements Runnable {
                    boolean a;
                    final /* synthetic */ nf b;

                    RunnableC02611(nf nfVar) {
                        this.b = nfVar;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!this.a && !dr.this.o.isPlaying() && this.b.c() < 30000) {
                            AnonymousClass1.this.a.postDelayed(this, 100L);
                            return;
                        }
                        if (this.b.c() <= 30000) {
                            dr.this.k.a();
                            if (dr.this.k.b() || !dr.this.o.isPlaying()) {
                                if (dr.this.k.b()) {
                                    AnonymousClass1.this.a.postDelayed(new RunnableC02621(), 500L);
                                    return;
                                }
                                return;
                            }
                            dr.this.k.a.postDelayed(this, 100L);
                            return;
                        }
                        AnonymousClass2.this.a.a(new gv("failed to start"));
                    }

                    /* JADX INFO: renamed from: iqzone.dr$2$1$3$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: CustomVideoRenderEngine.java */
                    /* JADX INFO: loaded from: classes3.dex */
                    class RunnableC02621 implements Runnable {
                        RunnableC02621() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            String vidImgURL = dr.this.a.a();
                            if (vidImgURL != null && !vidImgURL.trim().isEmpty()) {
                                dr.b.debug("vidImgURL = " + vidImgURL);
                                WebView web = new WebView(dr.this.c);
                                String imgString = "<html><head><style type='text/css'>body{margin:auto auto;text-align:center;} img{width:100%25;} </style></head><body><img src='" + vidImgURL + "'/></body></html>";
                                IQzoneNetworkBridge.webviewLoadDataWithBaseURL(web, null, imgString, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
                                web.setWebViewClient(new WebViewClient());
                                web.setBackgroundColor(-16777216);
                                dr.b.debug("vidImgURL = " + vidImgURL);
                                web.setOnTouchListener(new View.OnTouchListener() { // from class: iqzone.dr.2.1.3.1.1.1
                                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                                    }

                                    @Override // android.view.View.OnTouchListener
                                    public boolean onTouch(View v, MotionEvent event) {
                                        if (event.getAction() != 1) {
                                            return false;
                                        }
                                        dr.b.debug("derpderp clicked vid");
                                        RelativeLayout progressSpin = (RelativeLayout) new ez(dr.this.c).a();
                                        RelativeLayout blackBackground = new RelativeLayout(dr.this.c);
                                        blackBackground.setBackgroundColor(-16777216);
                                        RelativeLayout relativeLayout = dr.this.n;
                                        if (blackBackground != null) {
                                            relativeLayout.addView(blackBackground);
                                        }
                                        RelativeLayout relativeLayout2 = dr.this.n;
                                        if (progressSpin != null) {
                                            relativeLayout2.addView(progressSpin);
                                        }
                                        final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(dr.this.a.g()));
                                        if (!(dr.this.c instanceof Activity)) {
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                                        }
                                        Handler handler = new Handler();
                                        Runnable progressSpinCheck = new Runnable() { // from class: iqzone.dr.2.1.3.1.1.1.1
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
                                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dr.this.c, clickThroughBrowserIntent);
                                            }
                                        };
                                        handler.postDelayed(progressSpinCheck, 100L);
                                        return true;
                                    }
                                });
                                RelativeLayout.LayoutParams webParams = new RelativeLayout.LayoutParams(-2, -2);
                                webParams.addRule(13);
                                dr.this.n.removeAllViews();
                                RelativeLayout relativeLayout = AnonymousClass3.this.b;
                                if (web != null) {
                                    relativeLayout.addView(web, webParams);
                                }
                                RelativeLayout relativeLayout2 = dr.this.n;
                                RelativeLayout relativeLayout3 = AnonymousClass3.this.b;
                                if (relativeLayout3 != null) {
                                    relativeLayout2.addView(relativeLayout3);
                                }
                                dr.this.n.updateViewLayout(AnonymousClass3.this.b, AnonymousClass3.this.c);
                                web.bringToFront();
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.k != null) {
            this.k.c();
        }
        ha.a(new dq(this.c), this.i.a());
        try {
            double videoCloseDuration = Double.valueOf(d().get("HIDE_VIDEO_CLOSE")).doubleValue();
            if (videoCloseDuration > 0.0d) {
                final double percent = videoCloseDuration / 100.0d;
                Handler handler = new Handler();
                Runnable r = new Runnable() { // from class: iqzone.dr.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final View closeButton = dr.this.n.getRootView().findViewById(ey.c);
                            closeButton.setVisibility(4);
                            final Handler handler2 = new Handler();
                            Runnable durationChecker = new Runnable() { // from class: iqzone.dr.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (dr.this.o != null) {
                                            double dur = dr.this.o.getDuration();
                                            double pos = dr.this.o.getCurrentPosition();
                                            double percentPlayed = pos / dur;
                                            if (percentPlayed > percent || percentPlayed > 0.99d || dur < 0.0d) {
                                                closeButton.setVisibility(0);
                                            } else {
                                                handler2.postDelayed(this, 100L);
                                            }
                                        } else {
                                            handler2.postDelayed(this, 250L);
                                        }
                                    } catch (Exception e) {
                                        dr.b.error("close button loop failed. ERROR: " + e);
                                    }
                                }
                            };
                            handler2.post(durationChecker);
                        } catch (Exception e) {
                            dr.b.error("Close Button Retreive/Hide Failed: ERROR: " + e);
                        }
                    }
                };
                handler.postDelayed(r, 1000L);
            }
        } catch (Exception e) {
            b.error("Close Button Retreive/Hide Failed: ERROR: " + e);
        }
    }

    @Override // iqzone.gj
    public void a() {
        this.p.a();
    }
}
