package iqzone;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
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
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VastRenderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class ea extends gp {
    private static final Logger c = null;
    private static final ExecutorService d = null;
    final el a;
    final ei b;
    private final Context e;
    private final gr f;
    private final fj g;
    private final lf h;
    private final ExecutorService i;
    private String j;
    private String k;
    private String l;
    private final Executor m;
    private File n;
    private gz o;
    private boolean p;
    private boolean q;
    private ae r;
    private ae s;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ea;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ea;-><clinit>()V");
            safedk_ea_clinit_c4995245cdbbc1317c21e43b1fb3b30e();
            startTimeStats.stopMeasure("Liqzone/ea;-><clinit>()V");
        }
    }

    static void safedk_ea_clinit_c4995245cdbbc1317c21e43b1fb3b30e() {
        c = LoggerFactory.getLogger(ea.class);
        d = Executors.newSingleThreadExecutor();
    }

    public ea(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, ExecutorService bulkThreadService) throws gv {
        super(properties);
        this.p = false;
        this.q = false;
        this.m = new lf(new lb(bulkThreadService));
        this.i = bulkThreadService;
        this.h = new lf(new lb(bulkThreadService));
        this.r = new ae(this.h);
        this.s = new ae(this.h);
        this.g = iQzoneContext;
        this.e = context;
        this.f = listener;
        this.o = new gz(properties);
        String vastBody = d().get("VAST_BODY");
        if (vastBody == null || vastBody.trim().isEmpty()) {
            c.debug("Empty vast body");
            throw new gv("ERROR getting vast body");
        }
        int firstHalf = vastBody.length() / 2;
        c.debug("vast body: " + vastBody.substring(0, firstHalf));
        c.debug(vastBody.substring(firstHalf, vastBody.length()));
        vastBody = "true".equals(d().get("TRIM_BODY")) ? vastBody.trim() : vastBody;
        vastBody = "true".equals(d().get("REPLACE_NEWLINES")) ? vastBody.replaceAll("\\\\n", "\n") : vastBody;
        vastBody = "true".equals(d().get("REMOVE_FORWARDSLASHES")) ? vastBody.replaceAll("\\\\", "") : vastBody;
        int firstHalf2 = vastBody.length() / 2;
        c.debug("vast body2: " + vastBody.substring(0, firstHalf2));
        c.debug(vastBody.substring(firstHalf2, vastBody.length()));
        this.b = new ei(context, d());
        this.a = this.b.a(vastBody);
        if (this.a == null) {
            c.debug("Couldn't extract configuration");
            throw new gv("ERROR parsing vast ad");
        }
        String vastURL = this.a.h();
        if (vastURL == null) {
            this.k = this.a.j();
            this.j = this.a.k();
            if (this.k == null && this.j == null) {
                c.debug("Vast url was null");
                throw new gv("Failed to get ad URL");
            }
            return;
        }
        c.debug("extracted URL" + vastURL);
        this.l = vastURL;
    }

    protected void finalize() throws Throwable {
        eo.a(this.n);
        super.finalize();
    }

    @Override // iqzone.gj
    public void a(final gd onComplete) throws gv {
        final RelativeLayout holder = new RelativeLayout(this.e);
        onComplete.a(new ai(this.g, holder), new go() { // from class: iqzone.ea.1
            @Override // iqzone.go
            public void a() {
                dz.a(holder);
            }

            @Override // iqzone.go
            public void b() {
                ha.a(new dq(ea.this.e), ea.this.a.e());
                nj videoView = (nj) holder.findViewById(ey.d);
                if (videoView != null) {
                    videoView.a();
                }
                onComplete.a(true);
                eo.a(ea.this.n);
            }
        });
        if (this.l != null) {
            b(onComplete, holder);
        } else {
            if (this.k != null || this.j != null) {
                a(onComplete, holder);
                return;
            }
            throw new gv("Invalid ad type");
        }
    }

    private void a(gd onComplete, RelativeLayout holder) throws gv {
        if (this.k == null) {
            throw new gv(Constants.ParametersKeys.FAILED);
        }
        IQzoneThreadBridge.executorExecute(this.m, new AnonymousClass2(onComplete, holder));
    }

    /* JADX INFO: renamed from: iqzone.ea$2, reason: invalid class name */
    /* JADX INFO: compiled from: VastRenderEngine.java */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ gd a;
        final /* synthetic */ RelativeLayout b;

        AnonymousClass2(gd gdVar, RelativeLayout relativeLayout) {
            this.a = gdVar;
            this.b = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            String vastClickURL;
            try {
                try {
                    String url = ea.this.k;
                    MediaPlayer mediaPlayer = new MediaPlayer();
                    mediaPlayer.setAudioStreamType(3);
                    mediaPlayer.setDataSource(url);
                    mediaPlayer.prepare();
                    Bitmap bitmapTemp = null;
                    String bitmapImageURL = null;
                    if (ea.this.j != null) {
                        bitmapImageURL = ea.this.j;
                    } else if (ea.this.a.i() != null && ea.this.a.i().c() != null) {
                        bitmapImageURL = ea.this.a.i().c();
                    }
                    if (bitmapImageURL != null) {
                        try {
                            byte[] imageBytes = ni.b(new URL(bitmapImageURL), new HashMap());
                            bitmapTemp = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
                        } catch (nc e) {
                            ea.c.error("ERROR", (Throwable) e);
                        } catch (MalformedURLException e2) {
                            ea.c.error("ERROR", (Throwable) e2);
                        } catch (IOException e3) {
                            ea.c.error("ERROR", (Throwable) e3);
                        }
                    }
                    Bitmap bitmap = bitmapTemp;
                    Handler handler = new af(Looper.getMainLooper());
                    if (ea.this.a.g() != null) {
                        vastClickURL = ea.this.a.g();
                    } else if (ea.this.a.i() != null && ea.this.a.i().d() != null) {
                        vastClickURL = ea.this.a.i().d();
                    } else {
                        vastClickURL = null;
                    }
                    handler.post(new AnonymousClass1(mediaPlayer, vastClickURL, bitmap, handler));
                } catch (FileNotFoundException e4) {
                    ea.c.error(HttpFunctions.ERROR_PREFIX, (Throwable) e4);
                    this.a.a(new gv("FILE NOT FOUND", e4));
                }
            } catch (MalformedURLException e5) {
                ea.c.error(HttpFunctions.ERROR_PREFIX, (Throwable) e5);
                this.a.a(new gv("MalformedURLException", e5));
            } catch (IOException e6) {
                ea.c.error(HttpFunctions.ERROR_PREFIX, (Throwable) e6);
                this.a.a(new gv("IOException", e6));
            }
        }

        /* JADX INFO: renamed from: iqzone.ea$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: VastRenderEngine.java */
        /* JADX INFO: loaded from: classes4.dex */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ MediaPlayer a;
            final /* synthetic */ String b;
            final /* synthetic */ Bitmap c;
            final /* synthetic */ Handler d;

            AnonymousClass1(MediaPlayer mediaPlayer, String str, Bitmap bitmap, Handler handler) {
                this.a = mediaPlayer;
                this.b = str;
                this.c = bitmap;
                this.d = handler;
            }

            @Override // java.lang.Runnable
            public void run() {
                RelativeLayout.LayoutParams holderParams = new RelativeLayout.LayoutParams(-2, -2);
                holderParams.addRule(13);
                RelativeLayout adHolder = new RelativeLayout(ea.this.e);
                adHolder.setLayoutParams(holderParams);
                ImageView imageView = new ImageView(ea.this.e);
                imageView.setOnClickListener(new View.OnClickListener() { // from class: iqzone.ea.2.1.1
                    boolean a;

                    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                        IQzoneCameraBridge.activityStartActivity(p0, p1);
                    }

                    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                    }

                    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
                    }

                    @Override // android.view.View.OnClickListener
                    public void onClick(View arg0) {
                        if (!this.a) {
                            AnonymousClass2.this.a.a(false);
                            ha.a(new dq(ea.this.e), ea.this.o.b());
                            ha.a(new dq(ea.this.e), ea.this.a.f());
                            if (AnonymousClass1.this.a != null) {
                                AnonymousClass1.this.a.stop();
                            }
                            this.a = true;
                            ha.a(new dq(ea.this.e), ea.this.o.b());
                            Intent i = new Intent("android.intent.action.VIEW");
                            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(i, 268435456);
                            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse(AnonymousClass1.this.b));
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ea.this.e, i);
                        }
                    }
                });
                if (this.c != null) {
                    imageView.setImageBitmap(this.c);
                }
                RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(-1, -1);
                wrapParams.addRule(13);
                if (imageView != null) {
                    adHolder.addView(imageView, wrapParams);
                }
                adHolder.setBackgroundColor(-16777216);
                RelativeLayout relativeLayout = AnonymousClass2.this.b;
                if (adHolder != null) {
                    relativeLayout.addView(adHolder);
                }
                ek videoStuff = new ek(null, this.a, ea.this.a, ea.this.e, ea.this.m);
                ea.c.debug("player.mute and player.start");
                nf watch = new nf();
                watch.a();
                ea.this.r.a(new RunnableC02712(watch, videoStuff, adHolder, holderParams));
            }

            /* JADX INFO: renamed from: iqzone.ea$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: VastRenderEngine.java */
            /* JADX INFO: loaded from: classes2.dex */
            class RunnableC02712 implements Runnable {
                final /* synthetic */ nf a;
                final /* synthetic */ ek b;
                final /* synthetic */ RelativeLayout c;
                final /* synthetic */ RelativeLayout.LayoutParams d;

                RunnableC02712(nf nfVar, ek ekVar, RelativeLayout relativeLayout, RelativeLayout.LayoutParams layoutParams) {
                    this.a = nfVar;
                    this.b = ekVar;
                    this.c = relativeLayout;
                    this.d = layoutParams;
                }

                /* JADX INFO: renamed from: iqzone.ea$2$1$2$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: VastRenderEngine.java */
                /* JADX INFO: loaded from: classes3.dex */
                class RunnableC02721 implements Runnable {
                    boolean a;

                    RunnableC02721() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!this.a && !AnonymousClass1.this.a.isPlaying() && RunnableC02712.this.a.c() < 30000) {
                            AnonymousClass1.this.d.postDelayed(this, 100L);
                            return;
                        }
                        if (RunnableC02712.this.a.c() > 30000) {
                            AnonymousClass2.this.a.a(new gv("failed to start"));
                            return;
                        }
                        RunnableC02712.this.b.b();
                        if (!RunnableC02712.this.b.c() && AnonymousClass1.this.a.isPlaying()) {
                            ea.this.g.a().a(this, 100L);
                        } else {
                            AnonymousClass1.this.d.postDelayed(new RunnableC02731(), 500L);
                        }
                    }

                    /* JADX INFO: renamed from: iqzone.ea$2$1$2$1$1, reason: invalid class name and collision with other inner class name */
                    /* JADX INFO: compiled from: VastRenderEngine.java */
                    /* JADX INFO: loaded from: classes2.dex */
                    class RunnableC02731 implements Runnable {
                        RunnableC02731() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if (!RunnableC02712.this.b.c()) {
                                ea.c.debug("Done but not completed");
                                return;
                            }
                            final eg vastCompanionAd = ea.this.a.i();
                            if (vastCompanionAd != null) {
                                final String vastCompanionAdUrlString = vastCompanionAd.c();
                                ea.c.debug("vastCompanionAdUrl = " + vastCompanionAdUrlString);
                                final View.OnClickListener companionClickListener = new View.OnClickListener() { // from class: iqzone.ea.2.1.2.1.1.1
                                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                                    }

                                    @Override // android.view.View.OnClickListener
                                    public void onClick(View v) {
                                        ea.c.debug("derpderp clicked vast");
                                        RelativeLayout progressSpin = (RelativeLayout) new ez(ea.this.e).a();
                                        RelativeLayout blackBackground = new RelativeLayout(ea.this.e);
                                        blackBackground.setBackgroundColor(-16777216);
                                        RelativeLayout relativeLayout = AnonymousClass2.this.b;
                                        if (blackBackground != null) {
                                            relativeLayout.addView(blackBackground);
                                        }
                                        RelativeLayout relativeLayout2 = AnonymousClass2.this.b;
                                        if (progressSpin != null) {
                                            relativeLayout2.addView(progressSpin);
                                        }
                                        ha.a(new dq(ea.this.e), vastCompanionAd.e());
                                        final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(vastCompanionAd.d()));
                                        if (!(ea.this.e instanceof Activity)) {
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                                        }
                                        Handler handler = new af();
                                        Runnable progressSpinCheck = new Runnable() { // from class: iqzone.ea.2.1.2.1.1.1.1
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
                                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ea.this.e, clickThroughBrowserIntent);
                                            }
                                        };
                                        handler.postDelayed(progressSpinCheck, 100L);
                                    }
                                };
                                View.OnTouchListener companionTouchListener = new View.OnTouchListener() { // from class: iqzone.ea.2.1.2.1.1.2
                                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                                    }

                                    @Override // android.view.View.OnTouchListener
                                    public boolean onTouch(View v, MotionEvent event) {
                                        if (event.getAction() != 1) {
                                            return false;
                                        }
                                        ea.c.debug("derpderp clicked vast");
                                        RelativeLayout progressSpin = (RelativeLayout) new ez(ea.this.e).a();
                                        RelativeLayout blackBackground = new RelativeLayout(ea.this.e);
                                        blackBackground.setBackgroundColor(-16777216);
                                        RelativeLayout relativeLayout = AnonymousClass2.this.b;
                                        if (blackBackground != null) {
                                            relativeLayout.addView(blackBackground);
                                        }
                                        RelativeLayout relativeLayout2 = AnonymousClass2.this.b;
                                        if (progressSpin != null) {
                                            relativeLayout2.addView(progressSpin);
                                        }
                                        ha.a(new dq(ea.this.e), vastCompanionAd.e());
                                        final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(vastCompanionAd.d()));
                                        if (!(ea.this.e instanceof Activity)) {
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                                        }
                                        Handler handler = new af();
                                        Runnable progressSpinCheck = new Runnable() { // from class: iqzone.ea.2.1.2.1.1.2.1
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
                                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ea.this.e, clickThroughBrowserIntent);
                                            }
                                        };
                                        handler.postDelayed(progressSpinCheck, 100L);
                                        return true;
                                    }
                                };
                                ea.c.debug("vastCompanionAd COMPANION_AD_IMAGE = " + ea.this.d().get("COMPANION_AD_IMAGE"));
                                if ("true".equalsIgnoreCase(ea.this.d().get("COMPANION_AD_IMAGE"))) {
                                    IQzoneThreadBridge.executorExecute(ea.this.m, new Runnable() { // from class: iqzone.ea.2.1.2.1.1.3
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            try {
                                                URL vastCompanionAdUrl = new URL(vastCompanionAdUrlString);
                                                final Bitmap bmp = BitmapFactory.decodeStream(IQzoneNetworkBridge.urlConnectionGetInputStream(IQzoneNetworkBridge.urlOpenConnection(vastCompanionAdUrl)));
                                                AnonymousClass1.this.d.post(new Runnable() { // from class: iqzone.ea.2.1.2.1.1.3.1
                                                    @Override // java.lang.Runnable
                                                    public void run() {
                                                        ViewGroup.LayoutParams imageViewParams;
                                                        ea.c.debug("vastCompanionAd COMPANION_AD_IMAGE = true 2");
                                                        ImageView companionImageView = new ImageView(ea.this.e);
                                                        companionImageView.setImageBitmap(bmp);
                                                        companionImageView.setBackgroundColor(-16777216);
                                                        companionImageView.setAdjustViewBounds(true);
                                                        companionImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                        companionImageView.setOnClickListener(companionClickListener);
                                                        int widthCompanion = vastCompanionAd.a().intValue();
                                                        int heightCompanion = vastCompanionAd.b().intValue();
                                                        if ("true".equalsIgnoreCase(ea.this.d().get("COMPANION_AD_SCALE"))) {
                                                            imageViewParams = new ViewGroup.LayoutParams(-1, -2);
                                                        } else if (ea.this.d().get("COMPANION_AD_SIZE_WIDTH") != null) {
                                                            try {
                                                                int width = Integer.parseInt(ea.this.d().get("COMPANION_AD_SIZE_WIDTH"));
                                                                int height = Integer.parseInt(ea.this.d().get("COMPANION_AD_SIZE_HEIGHT"));
                                                                imageViewParams = new ViewGroup.LayoutParams(width, height);
                                                            } catch (Exception e) {
                                                                imageViewParams = new ViewGroup.LayoutParams(nd.a(ea.this.e.getResources(), widthCompanion), nd.a(ea.this.e.getResources(), heightCompanion));
                                                            }
                                                        } else {
                                                            imageViewParams = new ViewGroup.LayoutParams(nd.a(ea.this.e.getResources(), widthCompanion), nd.a(ea.this.e.getResources(), heightCompanion));
                                                        }
                                                        companionImageView.setLayoutParams(imageViewParams);
                                                        RelativeLayout.LayoutParams holderLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
                                                        AnonymousClass2.this.b.removeAllViews();
                                                        RelativeLayout relativeLayout = RunnableC02712.this.c;
                                                        if (companionImageView != null) {
                                                            relativeLayout.addView(companionImageView, holderLayoutParams);
                                                        }
                                                        RelativeLayout relativeLayout2 = AnonymousClass2.this.b;
                                                        RelativeLayout relativeLayout3 = RunnableC02712.this.c;
                                                        if (relativeLayout3 != null) {
                                                            relativeLayout2.addView(relativeLayout3);
                                                        }
                                                        AnonymousClass2.this.b.updateViewLayout(RunnableC02712.this.c, RunnableC02712.this.d);
                                                        companionImageView.bringToFront();
                                                    }
                                                });
                                            } catch (Exception e) {
                                                e.printStackTrace();
                                            }
                                        }
                                    });
                                    return;
                                }
                                WebView web = new WebView(ea.this.e);
                                IQzoneNetworkBridge.webviewLoadUrl(web, vastCompanionAdUrlString);
                                web.setWebViewClient(new WebViewClient());
                                ea.c.debug("vastCompanionAdUrl using webview = " + vastCompanionAdUrlString);
                                web.setBackgroundColor(-16777216);
                                web.setOnTouchListener(companionTouchListener);
                                int widthCompanion = vastCompanionAd.a().intValue();
                                int heightCompanion = vastCompanionAd.b().intValue();
                                RelativeLayout.LayoutParams webParams = new RelativeLayout.LayoutParams(nd.a(ea.this.e.getResources(), widthCompanion), nd.a(ea.this.e.getResources(), heightCompanion));
                                webParams.addRule(13);
                                AnonymousClass2.this.b.removeAllViews();
                                RelativeLayout relativeLayout = RunnableC02712.this.c;
                                if (web != null) {
                                    relativeLayout.addView(web, webParams);
                                }
                                RelativeLayout relativeLayout2 = AnonymousClass2.this.b;
                                RelativeLayout relativeLayout3 = RunnableC02712.this.c;
                                if (relativeLayout3 != null) {
                                    relativeLayout2.addView(relativeLayout3);
                                }
                                AnonymousClass2.this.b.updateViewLayout(RunnableC02712.this.c, RunnableC02712.this.d);
                                web.bringToFront();
                            }
                        }
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    Runnable progressCheck = new RunnableC02721();
                    ea.this.g.a().a(progressCheck);
                    ea.this.a(this.b, null, AnonymousClass2.this.a, AnonymousClass1.this.a, AnonymousClass2.this.b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: iqzone.ea$3, reason: invalid class name */
    /* JADX INFO: compiled from: VastRenderEngine.java */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ gd a;
        final /* synthetic */ RelativeLayout b;

        AnonymousClass3(gd gdVar, RelativeLayout relativeLayout) {
            this.a = gdVar;
            this.b = relativeLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if ("true".equalsIgnoreCase(ea.this.d().get("IMPRESSIONS_ON_LOAD"))) {
                    ea.this.a(ea.this.a);
                }
                ea.this.r.a(new Runnable() { // from class: iqzone.ea.3.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass3.this.a.b();
                        if (!"true".equalsIgnoreCase(ea.this.d().get("IMPRESSIONS_ON_LOAD"))) {
                            ea.this.a(ea.this.a);
                        }
                        if (ea.this.n == null && "true".equalsIgnoreCase(ea.this.d().get("STREAM_BEFORE_LOAD"))) {
                            ea.this.a(Uri.parse(ea.this.l), AnonymousClass3.this.a, AnonymousClass3.this.b);
                        }
                        if ("true".equalsIgnoreCase(ea.this.d().get("ALWAYS_STREAM"))) {
                            ea.this.a(Uri.parse(ea.this.l), AnonymousClass3.this.a, AnonymousClass3.this.b);
                        }
                    }
                });
                ea.this.r.a(new Runnable() { // from class: iqzone.ea.3.2
                    @Override // java.lang.Runnable
                    public void run() {
                        af handler = new af(Looper.getMainLooper());
                        handler.post(new Runnable() { // from class: iqzone.ea.3.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                double videoCloseDuration = Double.valueOf(ea.this.d().get("HIDE_VIDEO_CLOSE")).doubleValue();
                                if ("true".equalsIgnoreCase(ea.this.d().get("HIDE_VIDEO_CLOSE_IN_SECONDS"))) {
                                }
                                if (videoCloseDuration > 0.0d) {
                                    View closeButton2 = AnonymousClass3.this.b.getRootView().findViewById(ey.c);
                                    closeButton2.setVisibility(4);
                                }
                            }
                        });
                    }
                });
                if (!"true".equalsIgnoreCase(ea.this.d().get("ALWAYS_STREAM"))) {
                    String maxVids = ea.this.d().get("MAX_VIDS");
                    if (maxVids == null) {
                        maxVids = CampaignEx.CLICKMODE_ON;
                    }
                    int max = Integer.valueOf(maxVids).intValue();
                    ea.this.n = eo.a(ea.this.e, ea.this.l, max);
                    if (!ea.this.r.b() || !ea.this.q) {
                        ea.this.a(Uri.fromFile(ea.this.n), this.a, this.b);
                    } else {
                        eo.a(ea.this.n);
                    }
                }
            } catch (FileNotFoundException e) {
                ea.c.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                this.a.a(new gv("FILE NOT FOUND", e));
            } catch (MalformedURLException e2) {
                ea.c.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                this.a.a(new gv("MalformedURLException", e2));
            } catch (IOException e3) {
                ea.c.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                this.a.a(new gv("IOException", e3));
            }
        }
    }

    private void b(gd onComplete, RelativeLayout holder) {
        IQzoneThreadBridge.executorExecute(this.m, new AnonymousClass3(onComplete, holder));
    }

    public void a(Uri uri, gd onComplete, RelativeLayout holder) {
        this.q = true;
        Handler handler = new af(Looper.getMainLooper());
        String vastClickURL = this.a.g();
        handler.post(new AnonymousClass4(uri, holder, handler, vastClickURL, onComplete));
    }

    /* JADX INFO: renamed from: iqzone.ea$4, reason: invalid class name */
    /* JADX INFO: compiled from: VastRenderEngine.java */
    class AnonymousClass4 implements Runnable {
        final /* synthetic */ Uri a;
        final /* synthetic */ RelativeLayout b;
        final /* synthetic */ Handler c;
        final /* synthetic */ String d;
        final /* synthetic */ gd e;

        AnonymousClass4(Uri uri, RelativeLayout relativeLayout, Handler handler, String str, gd gdVar) {
            this.a = uri;
            this.b = relativeLayout;
            this.c = handler;
            this.d = str;
            this.e = gdVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativeLayout.LayoutParams holderParams = new RelativeLayout.LayoutParams(-2, -2);
            holderParams.addRule(13);
            RelativeLayout adHolder = new RelativeLayout(ea.this.e);
            adHolder.setLayoutParams(holderParams);
            fb player = new fb(ea.this.e, ea.this.g, this.a, new kw<Void, Void>() { // from class: iqzone.ea.4.1
                @Override // iqzone.kw
                public Void a(Void value) {
                    return null;
                }
            }, this.b, this.c, ea.this.i, null, 0, false);
            nj videoView = (nj) this.b.findViewById(ey.d);
            ek videoStuff = new ek(videoView, null, ea.this.a, ea.this.e, ea.d);
            player.a(ea.this.new a(this.d, videoStuff, this.b, this.e, player));
            ea.this.r.a(new AnonymousClass2(player, videoView, videoStuff, adHolder, holderParams));
        }

        /* JADX INFO: renamed from: iqzone.ea$4$2, reason: invalid class name */
        /* JADX INFO: compiled from: VastRenderEngine.java */
        /* JADX INFO: loaded from: classes4.dex */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ fb a;
            final /* synthetic */ nj b;
            final /* synthetic */ ek c;
            final /* synthetic */ RelativeLayout d;
            final /* synthetic */ RelativeLayout.LayoutParams e;

            AnonymousClass2(fb fbVar, nj njVar, ek ekVar, RelativeLayout relativeLayout, RelativeLayout.LayoutParams layoutParams) {
                this.a = fbVar;
                this.b = njVar;
                this.c = ekVar;
                this.d = relativeLayout;
                this.e = layoutParams;
            }

            @Override // java.lang.Runnable
            public void run() {
                ea.c.debug("player.mute and player.start");
                this.a.b();
                this.a.a();
                nf watch = new nf();
                watch.a();
                Runnable progressCheck = new AnonymousClass1(watch);
                ea.this.g.a().a(progressCheck);
                ea.this.a(this.c, this.b, AnonymousClass4.this.e, null, AnonymousClass4.this.b);
            }

            /* JADX INFO: renamed from: iqzone.ea$4$2$1, reason: invalid class name */
            /* JADX INFO: compiled from: VastRenderEngine.java */
            class AnonymousClass1 implements Runnable {
                boolean a;
                final /* synthetic */ nf b;

                AnonymousClass1(nf nfVar) {
                    this.b = nfVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (AnonymousClass2.this.b.isPlaying()) {
                        this.a = true;
                    }
                    if (!this.a && this.b.c() < 30000) {
                        AnonymousClass4.this.c.postDelayed(this, 100L);
                        return;
                    }
                    if (!this.a && this.b.c() > 30000) {
                        AnonymousClass4.this.e.a(new gv("failed to start"));
                        return;
                    }
                    AnonymousClass2.this.c.b();
                    if (!AnonymousClass2.this.c.c() && AnonymousClass2.this.b.isPlaying()) {
                        ea.this.g.a().a(this, 100L);
                    } else {
                        AnonymousClass4.this.c.postDelayed(new RunnableC02791(), 500L);
                    }
                }

                /* JADX INFO: renamed from: iqzone.ea$4$2$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: VastRenderEngine.java */
                class RunnableC02791 implements Runnable {
                    RunnableC02791() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!AnonymousClass2.this.c.c()) {
                            ea.c.debug("Done but not completed");
                            return;
                        }
                        AnonymousClass4.this.e.a(false);
                        final eg vastCompanionAd = ea.this.a.i();
                        if (vastCompanionAd != null) {
                            final String vastCompanionAdUrlString = vastCompanionAd.c();
                            ea.c.debug("vastCompanionAdUrl = " + vastCompanionAdUrlString);
                            final View.OnClickListener companionClickListener = new View.OnClickListener() { // from class: iqzone.ea.4.2.1.1.1
                                public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                                }

                                @Override // android.view.View.OnClickListener
                                public void onClick(View v) {
                                    ea.c.debug("derpderp clicked vast");
                                    RelativeLayout progressSpin = (RelativeLayout) new ez(ea.this.e).a();
                                    RelativeLayout blackBackground = new RelativeLayout(ea.this.e);
                                    blackBackground.setBackgroundColor(-16777216);
                                    RelativeLayout relativeLayout = AnonymousClass4.this.b;
                                    if (blackBackground != null) {
                                        relativeLayout.addView(blackBackground);
                                    }
                                    RelativeLayout relativeLayout2 = AnonymousClass4.this.b;
                                    if (progressSpin != null) {
                                        relativeLayout2.addView(progressSpin);
                                    }
                                    ha.a(new dq(ea.this.e), vastCompanionAd.e());
                                    final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(vastCompanionAd.d()));
                                    if (!(ea.this.e instanceof Activity)) {
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                                    }
                                    Handler handler = new af();
                                    Runnable progressSpinCheck = new Runnable() { // from class: iqzone.ea.4.2.1.1.1.1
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
                                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ea.this.e, clickThroughBrowserIntent);
                                        }
                                    };
                                    handler.postDelayed(progressSpinCheck, 100L);
                                }
                            };
                            ea.c.debug("vastCompanionAd COMPANION_AD_IMAGE = " + ea.this.d().get("COMPANION_AD_IMAGE"));
                            if ("true".equalsIgnoreCase(ea.this.d().get("COMPANION_AD_IMAGE"))) {
                                IQzoneThreadBridge.executorExecute(ea.this.m, new Runnable() { // from class: iqzone.ea.4.2.1.1.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        try {
                                            URL vastCompanionAdUrl = new URL(vastCompanionAdUrlString);
                                            final Bitmap bmp = BitmapFactory.decodeStream(IQzoneNetworkBridge.urlConnectionGetInputStream(IQzoneNetworkBridge.urlOpenConnection(vastCompanionAdUrl)));
                                            AnonymousClass4.this.c.post(new Runnable() { // from class: iqzone.ea.4.2.1.1.2.1
                                                @Override // java.lang.Runnable
                                                public void run() {
                                                    ViewGroup.LayoutParams imageViewParams;
                                                    ea.c.debug("vastCompanionAd COMPANION_AD_IMAGE = true 2");
                                                    ImageView companionImageView = new ImageView(ea.this.e);
                                                    companionImageView.setImageBitmap(bmp);
                                                    companionImageView.setBackgroundColor(-16777216);
                                                    companionImageView.setAdjustViewBounds(true);
                                                    companionImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                    companionImageView.setOnClickListener(companionClickListener);
                                                    int widthCompanion = vastCompanionAd.a().intValue();
                                                    int heightCompanion = vastCompanionAd.b().intValue();
                                                    if ("true".equalsIgnoreCase(ea.this.d().get("COMPANION_AD_SCALE"))) {
                                                        imageViewParams = new ViewGroup.LayoutParams(-1, -2);
                                                    } else if (ea.this.d().get("COMPANION_AD_SIZE_WIDTH") != null) {
                                                        try {
                                                            int width = Integer.parseInt(ea.this.d().get("COMPANION_AD_SIZE_WIDTH"));
                                                            int height = Integer.parseInt(ea.this.d().get("COMPANION_AD_SIZE_HEIGHT"));
                                                            imageViewParams = new ViewGroup.LayoutParams(width, height);
                                                        } catch (Exception e) {
                                                            imageViewParams = new ViewGroup.LayoutParams(nd.a(ea.this.e.getResources(), widthCompanion), nd.a(ea.this.e.getResources(), heightCompanion));
                                                        }
                                                    } else {
                                                        imageViewParams = new ViewGroup.LayoutParams(nd.a(ea.this.e.getResources(), widthCompanion), nd.a(ea.this.e.getResources(), heightCompanion));
                                                    }
                                                    companionImageView.setLayoutParams(imageViewParams);
                                                    RelativeLayout.LayoutParams holderLayoutParams = new RelativeLayout.LayoutParams(-1, -1);
                                                    AnonymousClass4.this.b.removeAllViews();
                                                    RelativeLayout relativeLayout = AnonymousClass2.this.d;
                                                    if (companionImageView != null) {
                                                        relativeLayout.addView(companionImageView, holderLayoutParams);
                                                    }
                                                    RelativeLayout relativeLayout2 = AnonymousClass4.this.b;
                                                    RelativeLayout relativeLayout3 = AnonymousClass2.this.d;
                                                    if (relativeLayout3 != null) {
                                                        relativeLayout2.addView(relativeLayout3);
                                                    }
                                                    AnonymousClass4.this.b.updateViewLayout(AnonymousClass2.this.d, AnonymousClass2.this.e);
                                                    companionImageView.bringToFront();
                                                }
                                            });
                                        } catch (Exception e) {
                                            e.printStackTrace();
                                        }
                                    }
                                });
                                return;
                            }
                            WebView web = new WebView(ea.this.e);
                            IQzoneNetworkBridge.webviewLoadUrl(web, vastCompanionAdUrlString);
                            web.setWebViewClient(new WebViewClient());
                            ea.c.debug("vastCompanionAdUrl using webview = " + vastCompanionAdUrlString);
                            web.setBackgroundColor(-16777216);
                            View.OnTouchListener companionTouchListener = new View.OnTouchListener() { // from class: iqzone.ea.4.2.1.1.3
                                public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                                }

                                @Override // android.view.View.OnTouchListener
                                public boolean onTouch(View v, MotionEvent event) {
                                    if (event.getAction() != 1) {
                                        return false;
                                    }
                                    ea.c.debug("derpderp clicked vast");
                                    RelativeLayout progressSpin = (RelativeLayout) new ez(ea.this.e).a();
                                    RelativeLayout blackBackground = new RelativeLayout(ea.this.e);
                                    blackBackground.setBackgroundColor(-16777216);
                                    RelativeLayout relativeLayout = AnonymousClass4.this.b;
                                    if (blackBackground != null) {
                                        relativeLayout.addView(blackBackground);
                                    }
                                    RelativeLayout relativeLayout2 = AnonymousClass4.this.b;
                                    if (progressSpin != null) {
                                        relativeLayout2.addView(progressSpin);
                                    }
                                    ha.a(new dq(ea.this.e), vastCompanionAd.e());
                                    final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(vastCompanionAd.d()));
                                    if (!(ea.this.e instanceof Activity)) {
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                                    }
                                    Handler handler = new af();
                                    Runnable progressSpinCheck = new Runnable() { // from class: iqzone.ea.4.2.1.1.3.1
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
                                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ea.this.e, clickThroughBrowserIntent);
                                        }
                                    };
                                    handler.postDelayed(progressSpinCheck, 100L);
                                    return true;
                                }
                            };
                            web.setOnTouchListener(companionTouchListener);
                            RelativeLayout.LayoutParams webParams = new RelativeLayout.LayoutParams(-2, -2);
                            if (vastCompanionAd.a() != null && vastCompanionAd.b() != null) {
                                int widthCompanion = vastCompanionAd.a().intValue();
                                int heightCompanion = vastCompanionAd.b().intValue();
                                webParams = new RelativeLayout.LayoutParams(nd.a(ea.this.e.getResources(), widthCompanion), nd.a(ea.this.e.getResources(), heightCompanion));
                            }
                            webParams.addRule(13);
                            AnonymousClass4.this.b.removeAllViews();
                            RelativeLayout relativeLayout = AnonymousClass2.this.d;
                            if (web != null) {
                                relativeLayout.addView(web, webParams);
                            }
                            RelativeLayout relativeLayout2 = AnonymousClass4.this.b;
                            RelativeLayout relativeLayout3 = AnonymousClass2.this.d;
                            if (relativeLayout3 != null) {
                                relativeLayout2.addView(relativeLayout3);
                            }
                            AnonymousClass4.this.b.updateViewLayout(AnonymousClass2.this.d, AnonymousClass2.this.e);
                            web.bringToFront();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: VastRenderEngine.java */
    /* JADX INFO: loaded from: classes2.dex */
    class a implements kw<Void, Void> {
        private final String b;
        private final ek c;
        private final RelativeLayout d;
        private final gd e;
        private final fb f;

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        public a(String vastClickURL, ek videoStuff, RelativeLayout holder, gd onComplete, fb player) {
            this.f = player;
            this.e = onComplete;
            this.d = holder;
            this.c = videoStuff;
            this.b = vastClickURL;
        }

        @Override // iqzone.kw
        public Void a(Void value) {
            if (this.b != null && (this.c.c() || !"true".equals(ea.this.d().get("CLICK_AFTER_COMPLETE")))) {
                ea.c.debug("Video clicked");
                if (!ea.this.p) {
                    this.e.a(false);
                    ea.this.p = true;
                    ea.c.debug("Video click HANDLED");
                    ha.a(new dq(ea.this.e), ea.this.o.b());
                    ha.a(new dq(ea.this.e), ea.this.a.f());
                    if (this.f.e().isPlaying()) {
                        this.f.e().a();
                    }
                    RelativeLayout progressSpin = (RelativeLayout) new ez(ea.this.e).a();
                    RelativeLayout blackBackground = new RelativeLayout(ea.this.e);
                    blackBackground.setBackgroundColor(-16777216);
                    RelativeLayout relativeLayout = this.d;
                    if (blackBackground != null) {
                        relativeLayout.addView(blackBackground);
                    }
                    RelativeLayout relativeLayout2 = this.d;
                    if (progressSpin != null) {
                        relativeLayout2.addView(progressSpin);
                    }
                    final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(this.b));
                    if (!(ea.this.e instanceof Activity)) {
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                    }
                    Handler handler = new af();
                    Runnable progressSpinCheck = new Runnable() { // from class: iqzone.ea.a.1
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
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ea.this.e, clickThroughBrowserIntent);
                        }
                    };
                    handler.postDelayed(progressSpinCheck, 100L);
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(el vast) {
        if (vast != null) {
            ek.a(vast.a(), this.i);
        }
        ha.a(new dq(this.e), this.o.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ek videoStuff, nj videoView, gd onComplete, MediaPlayer mediaPlayer, RelativeLayout holder) {
        int minVolume;
        if (mediaPlayer != null) {
            c.debug("starting mediaPlayer");
            AudioManager mgr = (AudioManager) this.e.getSystemService("audio");
            if (((int) (((double) mgr.getStreamMaxVolume(3)) * 0.1d)) == 0) {
                minVolume = 1;
            } else {
                minVolume = (int) (((double) mgr.getStreamMaxVolume(3)) * 0.1d);
            }
            int maxHalfVolume = (int) (((double) mgr.getStreamMaxVolume(3)) * 0.5d);
            int originalVolume = mgr.getStreamVolume(3);
            if (originalVolume > maxHalfVolume || originalVolume <= minVolume) {
                mgr.setStreamVolume(3, maxHalfVolume, 0);
            } else {
                mgr.setStreamVolume(3, originalVolume, 0);
            }
            mediaPlayer.start();
        }
        a(holder, videoView);
    }

    @Override // iqzone.gj
    public void a() {
        this.r.a();
    }

    private void a(final RelativeLayout holder, final nj videoView) {
        boolean inSeconds = false;
        try {
            final double videoCloseDuration = Double.valueOf(d().get("HIDE_VIDEO_CLOSE")).doubleValue();
            if ("true".equalsIgnoreCase(d().get("HIDE_VIDEO_CLOSE_IN_SECONDS"))) {
                inSeconds = true;
            }
            if (videoCloseDuration > 0.0d) {
                final double percent = videoCloseDuration / 100.0d;
                final boolean seconds = inSeconds;
                final Handler handler = new af(Looper.getMainLooper());
                Runnable r = new Runnable() { // from class: iqzone.ea.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            final View closeButton2 = holder.getRootView().findViewById(ey.c);
                            closeButton2.setVisibility(4);
                            Runnable durationChecker = new Runnable() { // from class: iqzone.ea.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (videoView != null) {
                                            double dur = videoView.getDuration();
                                            double pos = videoView.getCurrentPosition();
                                            double percentPlayed = pos / dur;
                                            if (seconds) {
                                                if (pos / 1000.0d > videoCloseDuration || percentPlayed > 0.99d || dur < 0.0d) {
                                                    closeButton2.setVisibility(0);
                                                } else {
                                                    handler.postDelayed(this, 100L);
                                                }
                                            } else if (percentPlayed > percent || percentPlayed > 0.99d || dur < 0.0d) {
                                                closeButton2.setVisibility(0);
                                            } else {
                                                handler.postDelayed(this, 100L);
                                            }
                                        } else {
                                            handler.postDelayed(this, 250L);
                                        }
                                    } catch (Exception e) {
                                        ea.c.error("close button loop failed. ERROR: ", (Throwable) e);
                                    }
                                }
                            };
                            handler.post(durationChecker);
                        } catch (Exception e) {
                            ea.c.error("Close Button Retreive/Hide Failed: ERROR: ", (Throwable) e);
                        }
                    }
                };
                handler.postDelayed(r, 1000L);
            }
        } catch (Exception e) {
            c.error("Close Button Retreive/Hide Failed: ERROR: ", (Throwable) e);
        }
    }
}
