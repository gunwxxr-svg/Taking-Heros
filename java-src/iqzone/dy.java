package iqzone;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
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

/* JADX INFO: compiled from: URLVideoRenderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class dy extends gp {
    private static final Logger a = null;
    private final Executor b;
    private final ExecutorService c;
    private final Context d;
    private final fj e;
    private gz f;
    private final gr g;
    private File h;
    private ae i;
    private final int j;
    private final ExecutorService k;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/dy;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/dy;-><clinit>()V");
            safedk_dy_clinit_33931aed56589e519ac21b727504f411();
            startTimeStats.stopMeasure("Liqzone/dy;-><clinit>()V");
        }
    }

    static void safedk_dy_clinit_33931aed56589e519ac21b727504f411() {
        a = LoggerFactory.getLogger(dy.class);
    }

    public dy(Context context, fj iQzoneContext, Map<String, String> properties, gr listener, ExecutorService bulkThreadService) {
        super(properties);
        this.i = new ae(bulkThreadService);
        this.e = iQzoneContext;
        this.k = bulkThreadService;
        this.b = new lf(new lb(bulkThreadService));
        this.c = bulkThreadService;
        this.g = listener;
        this.d = context;
        this.f = new gz(properties);
        this.j = (int) (Math.random() * 2.147483647E9d);
        if ("true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            ha.a(new dq(context), this.f.a());
        }
    }

    protected void finalize() throws Throwable {
        eo.a(this.h);
        super.finalize();
    }

    @Override // iqzone.gj
    public void a(gd onComplete) throws gv {
        String videoURL = d().get("URL_PROPERTY");
        final RelativeLayout holder = new RelativeLayout(this.d);
        onComplete.a(new ai(this.e, holder), new go() { // from class: iqzone.dy.1
            @Override // iqzone.go
            public void a() {
            }

            @Override // iqzone.go
            public void b() {
                nj videoView = (nj) holder.findViewById(ey.d);
                if (videoView != null) {
                    videoView.a();
                }
                eo.a(dy.this.h);
            }
        });
        if ("true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            c();
        }
        IQzoneThreadBridge.executorExecute(this.b, new AnonymousClass2(videoURL, holder, onComplete));
    }

    /* JADX INFO: renamed from: iqzone.dy$2, reason: invalid class name */
    /* JADX INFO: compiled from: URLVideoRenderEngine.java */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ RelativeLayout b;
        final /* synthetic */ gd c;

        AnonymousClass2(String str, RelativeLayout relativeLayout, gd gdVar) {
            this.a = str;
            this.b = relativeLayout;
            this.c = gdVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String maxVids = dy.this.d().get("MAX_VIDS");
                if (maxVids == null) {
                    maxVids = CampaignEx.CLICKMODE_ON;
                }
                int max = Integer.valueOf(maxVids).intValue();
                dy.this.h = eo.a(dy.this.d, this.a, max);
                String vastClickURL = dy.this.d().get("CLICK_URL_PROPERTY");
                dy.this.e.a().a(new AnonymousClass1(vastClickURL));
            } catch (FileNotFoundException e) {
                dy.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
                this.c.a(new gv("FILE NOT FOUND", e));
            } catch (MalformedURLException e2) {
                dy.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
                this.c.a(new gv("MalformedURLException", e2));
            } catch (IOException e3) {
                dy.a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
                this.c.a(new gv("IOException", e3));
            }
        }

        /* JADX INFO: renamed from: iqzone.dy$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: URLVideoRenderEngine.java */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ String a;

            AnonymousClass1(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                final fb player = new fb(dy.this.d, dy.this.e, Uri.fromFile(dy.this.h), new kw<Void, Void>() { // from class: iqzone.dy.2.1.1
                    @Override // iqzone.kw
                    public Void a(Void value) {
                        return null;
                    }
                }, AnonymousClass2.this.b, new af(Looper.getMainLooper()), dy.this.c, null, 0, false);
                final nj videoView = (nj) AnonymousClass2.this.b.findViewById(ey.d);
                player.a(new kw<Void, Void>() { // from class: iqzone.dy.2.1.2
                    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
                    }

                    @Override // iqzone.kw
                    public Void a(Void value) {
                        if (AnonymousClass1.this.a != null && (!videoView.isPlaying() || !"true".equals(dy.this.d().get("CLICK_AFTER_COMPLETE")))) {
                            AnonymousClass2.this.c.a(false);
                            dy.a.debug("Video clicked");
                            ha.a(new dq(dy.this.d), dy.this.f.b());
                            if (player.e().isPlaying()) {
                                player.e().a();
                            }
                            RelativeLayout progressSpin = (RelativeLayout) new ez(dy.this.d).a();
                            RelativeLayout blackBackground = new RelativeLayout(dy.this.d);
                            blackBackground.setBackgroundColor(-16777216);
                            RelativeLayout relativeLayout = AnonymousClass2.this.b;
                            if (blackBackground != null) {
                                relativeLayout.addView(blackBackground);
                            }
                            RelativeLayout relativeLayout2 = AnonymousClass2.this.b;
                            if (progressSpin != null) {
                                relativeLayout2.addView(progressSpin);
                            }
                            final Intent clickThroughBrowserIntent = new Intent("android.intent.action.VIEW", Uri.parse(AnonymousClass1.this.a));
                            if (!(dy.this.d instanceof Activity)) {
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 268435456);
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 8388608);
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(clickThroughBrowserIntent, 1073741824);
                            }
                            Handler handler = new af();
                            Runnable progressSpinCheck = new Runnable() { // from class: iqzone.dy.2.1.2.1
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
                                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(dy.this.d, clickThroughBrowserIntent);
                                    dy.this.g.a();
                                }
                            };
                            handler.postDelayed(progressSpinCheck, 100L);
                        }
                        return null;
                    }
                });
                dy.this.i.a(new AnonymousClass3(player, videoView));
            }

            /* JADX INFO: renamed from: iqzone.dy$2$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: URLVideoRenderEngine.java */
            /* JADX INFO: loaded from: classes.dex */
            class AnonymousClass3 implements Runnable {
                final /* synthetic */ fb a;
                final /* synthetic */ nj b;

                AnonymousClass3(fb fbVar, nj njVar) {
                    this.a = fbVar;
                    this.b = njVar;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (!"true".equalsIgnoreCase(dy.this.d().get("IMPRESSIONS_ON_LOAD"))) {
                        dy.this.c();
                    }
                    AnonymousClass2.this.c.b();
                    this.a.b();
                    this.a.a();
                    final nf watch = new nf();
                    watch.a();
                    Runnable progressCheck = new Runnable() { // from class: iqzone.dy.2.1.3.1
                        private boolean c;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (!this.c && !AnonymousClass3.this.b.isPlaying() && watch.c() < 30000) {
                                dy.this.e.a().a(this, 100L);
                                return;
                            }
                            if (watch.c() > 30000) {
                                AnonymousClass2.this.c.a(new gv("failed to start"));
                                return;
                            }
                            int videoLength = AnonymousClass3.this.b.getDuration();
                            int currentPosition = AnonymousClass3.this.b.getCurrentPosition();
                            if (currentPosition != videoLength && AnonymousClass3.this.b.isPlaying()) {
                                dy.this.e.a().a(this, 100L);
                            } else if (currentPosition == videoLength) {
                                dy.this.e.a().a(new Runnable() { // from class: iqzone.dy.2.1.3.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        AnonymousClass2.this.c.a(false);
                                    }
                                }, 500L);
                            }
                        }
                    };
                    dy.this.e.a().a(progressCheck);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (!"true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD"))) {
            ha.a(new dq(this.d), this.f.a());
        }
    }

    @Override // iqzone.gj
    public void a() {
        this.i.a();
    }
}
