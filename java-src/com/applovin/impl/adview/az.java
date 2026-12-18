package com.applovin.impl.adview;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinTouchToClickListener;
import com.applovin.impl.sdk.AppLovinSdkImpl;
import com.applovin.impl.sdk.ei;
import com.applovin.impl.sdk.ej;
import com.applovin.impl.sdk.ge;
import com.applovin.impl.sdk.gh;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class az extends Activity implements aq {
    public static final String KEY_WRAPPER_ID = "com.applovin.interstitial.wrapper_id";
    public static volatile cc lastKnownWrapper;
    private ak A;
    private View B;
    private ai C;
    private ImageView D;
    private WeakReference<MediaPlayer> E;
    private com.applovin.impl.sdk.bq F;
    private cq G;
    private ProgressBar H;
    private cs I;
    private ge J;
    private AppLovinAdView a;
    private cc b;
    private volatile boolean c;
    protected int computedLengthSeconds;
    protected am countdownManager;
    public volatile com.applovin.impl.sdk.ar currentAd;
    public String currentPlacement;
    private com.applovin.impl.sdk.f d;
    private volatile boolean e;
    private volatile boolean f;
    private volatile boolean g;
    private volatile boolean h;
    private volatile boolean i;
    private volatile boolean j;
    private volatile boolean k;
    private volatile boolean l;
    public AppLovinLogger logger;
    private boolean m;
    private volatile boolean n;
    private boolean o;
    private boolean p;
    protected volatile boolean poststitialWasDisplayed;
    private boolean q;
    private long r;
    private long s;
    public AppLovinSdkImpl sdk;
    public ei settingsProxy;
    private int t;
    private AtomicBoolean u;
    private Handler v;
    protected volatile boolean videoMuted;
    public cp videoView;
    private Handler w;
    private FrameLayout x;
    private ak y;
    private View z;

    static {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/az;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/az;-><clinit>()V");
            safedk_az_clinit_97623d3bac30e1cc73560e6dbd853203();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/az;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public az() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/az;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/az;-><init>()V");
    }

    private az(StartTimeStats p1) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/az;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/az;-><init>()V")) {
            this.c = false;
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = false;
            this.l = false;
            this.poststitialWasDisplayed = false;
            this.m = false;
            this.videoMuted = false;
            this.n = false;
            this.o = true;
            this.p = false;
            this.computedLengthSeconds = 0;
            this.q = false;
            this.r = 0L;
            this.s = 0L;
            this.t = 0;
            this.u = new AtomicBoolean(false);
            this.E = new WeakReference<>(null);
        }
    }

    private boolean A() {
        return E() && !C() && this.settingsProxy.H() && this.F != null;
    }

    private int B() {
        if (!(this.currentAd instanceof com.applovin.impl.sdk.l)) {
            return 0;
        }
        float fH = ((com.applovin.impl.sdk.l) this.currentAd).h();
        if (fH <= 0.0f) {
            fH = this.currentAd.y();
        }
        return (int) Math.min((gh.a(System.currentTimeMillis() - this.r) / ((double) fH)) * 100.0d, 100.0d);
    }

    private boolean C() {
        return B() >= this.currentAd.T();
    }

    private boolean D() {
        return AppLovinAdType.INCENTIVIZED.equals(this.currentAd.getType());
    }

    private boolean E() {
        return !this.currentAd.f() && D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F() {
        long jAd;
        int iY;
        long millis = 0;
        if (this.currentAd != null) {
            if ((this.currentAd.ac() >= 0 || this.currentAd.ad() >= 0) && this.J == null) {
                if (this.currentAd.ac() >= 0) {
                    jAd = this.currentAd.ac();
                } else {
                    if (isVastAd()) {
                        com.applovin.impl.a.a aVar = (com.applovin.impl.a.a) this.currentAd;
                        com.applovin.impl.a.o oVarA = aVar.a();
                        if (oVarA == null || oVarA.b() <= 0) {
                            int duration = this.videoView.getDuration();
                            if (duration > 0) {
                                millis = 0 + ((long) duration);
                            }
                        } else {
                            millis = 0 + TimeUnit.SECONDS.toMillis(oVarA.b());
                        }
                        if (aVar.ae() && (iY = (int) aVar.y()) > 0) {
                            millis += TimeUnit.SECONDS.toMillis(iY);
                        }
                    } else if (this.currentAd instanceof com.applovin.impl.sdk.l) {
                        com.applovin.impl.sdk.l lVar = (com.applovin.impl.sdk.l) this.currentAd;
                        int duration2 = this.videoView.getDuration();
                        millis = duration2 > 0 ? 0 + ((long) duration2) : 0L;
                        if (lVar.ae()) {
                            int iH = (int) lVar.h();
                            if (iH > 0) {
                                millis += TimeUnit.SECONDS.toMillis(iH);
                            } else {
                                int iY2 = (int) lVar.y();
                                if (iY2 > 0) {
                                    millis += TimeUnit.SECONDS.toMillis(iY2);
                                }
                            }
                        }
                    }
                    jAd = (long) (millis * (((double) this.currentAd.ad()) / 100.0d));
                }
                this.logger.d("InterActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(jAd) + " seconds...");
                this.J = ge.a(jAd, this.sdk, new bn(this));
            }
        }
    }

    private void G() {
        if (!this.c || this.q) {
            if (this.a == null) {
                exitWithError("AdView was null");
                return;
            }
            this.a.setAdDisplayListener(new bo(this));
            this.a.setAdClickListener(new bp(this));
            this.currentAd = (com.applovin.impl.sdk.ar) this.b.b();
            a(this.currentAd);
            j();
            if (this.currentAd.isVideoAd()) {
                this.n = this.currentAd.b();
                if (this.n) {
                    this.logger.d("InterActivity", "Preparing stream for " + this.currentAd.d());
                } else {
                    this.logger.d("InterActivity", "Preparing cached video playback for " + this.currentAd.d());
                }
                if (this.d != null) {
                    this.d.a(this.n ? 1L : 0L);
                }
            }
            Uri uriD = this.currentAd.d();
            a(uriD);
            if (uriD == null) {
                F();
            }
            this.y.bringToFront();
            if (n() && this.z != null) {
                this.z.bringToFront();
            }
            if (this.A != null) {
                this.A.bringToFront();
            }
            if (!this.currentAd.ag()) {
                this.a.renderAd(this.currentAd, this.currentPlacement);
            }
            this.b.a(true);
            if (this.currentAd.f()) {
                return;
            }
            if (E() && this.settingsProxy.M()) {
                d(this.currentAd);
            }
            showPoststitial();
        }
    }

    private void H() {
        if (this.videoView != null) {
            this.t = getVideoPercentViewed();
            this.videoView.stopPlayback();
        }
    }

    private boolean I() {
        return this.videoMuted;
    }

    private void J() {
        this.sdk.put(ej.j, Integer.valueOf(this.videoView.getCurrentPosition()));
        this.sdk.put(ej.k, true);
        try {
            this.countdownManager.c();
        } catch (Throwable th) {
            this.logger.e("InterActivity", "Unable to pause countdown timers", th);
        }
        this.videoView.pause();
    }

    private void K() {
        long jMax = Math.max(0L, new ei(this.sdk).ad());
        if (jMax > 0) {
            this.sdk.getLogger().d("InterActivity", "Resuming video with delay of " + jMax);
            this.w.postDelayed(new br(this), jMax);
        } else {
            this.sdk.getLogger().d("InterActivity", "Resuming video immediately");
            L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L() {
        if (this.poststitialWasDisplayed || this.videoView == null || this.videoView.isPlaying()) {
            return;
        }
        this.videoView.seekTo(((Integer) this.sdk.get(ej.j, Integer.valueOf(this.videoView.getDuration()))).intValue());
        this.videoView.start();
        this.countdownManager.a();
    }

    private void M() {
        if (this.j) {
            return;
        }
        try {
            if (!this.currentAd.f()) {
                if ((this.currentAd instanceof com.applovin.impl.sdk.l) && E() && this.settingsProxy.M()) {
                    int iB = B();
                    this.logger.d("InterActivity", "Rewarded playable engaged at " + iB + " percent");
                    a(this.currentAd, iB, iB >= this.currentAd.T());
                    return;
                }
                return;
            }
            double videoPercentViewed = getVideoPercentViewed();
            String strA = this.currentAd.a((int) videoPercentViewed, this.currentPlacement, this.n);
            if (gh.isValidString(strA)) {
                this.sdk.getPostbackService().dispatchPostbackAsync(strA, null);
            } else {
                this.logger.e("InterActivity", "Received invalid placement aware parameterized video completion url. No postback dispatched.");
            }
            a(this.currentAd, videoPercentViewed, isFullyWatched());
            if (this.d != null) {
                this.d.b((long) videoPercentViewed);
            }
        } catch (Throwable th) {
            if (this.logger != null) {
                this.logger.e("InterActivity", "Failed to notify end listener.", th);
            }
        }
    }

    private int a(int i) {
        return AppLovinSdkUtils.dpToPx(this, i);
    }

    private int a(int i, boolean z) {
        if (z) {
            if (i == 0) {
                return 0;
            }
            if (i == 1) {
                return 9;
            }
            if (i == 2) {
                return 8;
            }
            if (i == 3) {
                return 1;
            }
        } else {
            if (i == 0) {
                return 1;
            }
            if (i == 1) {
                return 0;
            }
            if (i == 2) {
                return 9;
            }
            if (i == 3) {
                return 8;
            }
        }
        return -1;
    }

    private static int a(Display display) {
        if (display.getWidth() == display.getHeight()) {
            return 3;
        }
        return display.getWidth() < display.getHeight() ? 1 : 2;
    }

    private void a(long j, ak akVar) {
        this.w.postDelayed(new bg(this, akVar), j);
    }

    private void a(Uri uri) {
        if (this.currentAd.ao()) {
            this.videoView = new ck(this.sdk, this, new bs(this));
        } else {
            this.videoView = new AppLovinVideoView(this);
        }
        if (uri != null) {
            this.videoView.setOnPreparedListener(new bt(this));
            this.videoView.setOnCompletionListener(new bw(this));
            this.videoView.setOnErrorListener(new bx(this));
            this.videoView.setVideoURI(uri);
        }
        this.videoView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        this.videoView.setOnTouchListener(new AppLovinTouchToClickListener(this, new bz(this)));
        FrameLayout frameLayout = this.x;
        View view = (View) this.videoView;
        if (view != null) {
            frameLayout.addView(view);
        }
        setContentView(this.x);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view, boolean z, long j) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
        alphaAnimation.setDuration(j);
        alphaAnimation.setAnimationListener(new bl(this, view, z));
        view.startAnimation(alphaAnimation);
    }

    private void a(com.applovin.impl.sdk.ar arVar) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        this.x = new FrameLayout(this);
        this.x.setLayoutParams(layoutParams);
        this.x.setBackgroundColor(arVar.M());
        this.w = new Handler();
        this.v = new Handler();
        this.countdownManager = new am(this.v, this.sdk);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AppLovinAd appLovinAd) {
        com.applovin.impl.sdk.bz.a(this.b.d(), appLovinAd, this.sdk);
        this.g = true;
    }

    private void a(AppLovinAd appLovinAd, double d, boolean z) {
        this.j = true;
        com.applovin.impl.sdk.bz.a(this.b.c(), appLovinAd, d, z, this.sdk);
    }

    private void a(boolean z) {
        AppLovinSdkUtils.safePopulateImageView(this.D, z ? this.currentAd.ap() : this.currentAd.aq(), a(this.settingsProxy.s()));
    }

    private boolean a() {
        int identifier = getResources().getIdentifier(this.settingsProxy.O(), "bool", "android");
        return identifier > 0 && getResources().getBoolean(identifier);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    private void b(int i, boolean z) {
        boolean zL = this.settingsProxy.L();
        if (this.b.f() != com.applovin.impl.sdk.at.b) {
            if (this.b.f() == com.applovin.impl.sdk.at.c) {
                if (z) {
                    if (i != 0 && i != 2) {
                        this.c = true;
                        setRequestedOrientation(0);
                        return;
                    } else {
                        if (zL) {
                            setRequestedOrientation(i == 2 ? 8 : 0);
                            return;
                        }
                        return;
                    }
                }
                if (i != 1 && i != 3) {
                    this.c = true;
                    setRequestedOrientation(0);
                    return;
                } else {
                    if (zL) {
                        setRequestedOrientation(i != 1 ? 8 : 0);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (!z) {
            if (i != 0 && i != 2) {
                this.c = true;
                setRequestedOrientation(1);
                return;
            } else {
                if (zL) {
                    setRequestedOrientation(i != 0 ? 9 : 1);
                    return;
                }
                return;
            }
        }
        if (i != 1 && i != 3) {
            this.c = true;
            setRequestedOrientation(1);
        } else if (zL) {
            if (i == 1) {
                setRequestedOrientation(9);
            } else {
                setRequestedOrientation(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(AppLovinAd appLovinAd) {
        dismiss();
        c(appLovinAd);
    }

    private void b(boolean z) {
        this.videoMuted = z;
        MediaPlayer mediaPlayer = this.E.get();
        if (mediaPlayer != null) {
            int i = z ? 0 : 1;
            try {
                mediaPlayer.setVolume(i, i);
            } catch (IllegalStateException e) {
                this.logger.e("InterActivity", "Failed to set MediaPlayer muted: " + z, e);
            }
        }
    }

    private void c(AppLovinAd appLovinAd) {
        if (this.h) {
            return;
        }
        this.h = true;
        if (this.b != null) {
            com.applovin.impl.sdk.bz.b(this.b.d(), appLovinAd, this.sdk);
        }
    }

    private boolean c() {
        if (this.b == null || this.settingsProxy == null || this.settingsProxy.a()) {
            return true;
        }
        if (this.settingsProxy.c() && this.k) {
            return true;
        }
        return this.settingsProxy.b() && this.poststitialWasDisplayed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (!this.currentAd.F() || this.currentAd.g() == null) {
            e();
            f();
        } else {
            this.sdk.getLogger().d("InterActivity", "Clicking through video...");
            clickThroughFromVideo();
        }
    }

    private void d(AppLovinAd appLovinAd) {
        if (this.i) {
            return;
        }
        this.i = true;
        com.applovin.impl.sdk.bz.a(this.b.c(), appLovinAd, this.sdk);
    }

    private void e() {
        if (!this.settingsProxy.p() || this.C == null || this.C.getVisibility() == 8) {
            return;
        }
        a(this.C, this.C.getVisibility() == 4, 750L);
    }

    private void f() {
        co coVarE = this.currentAd.E();
        if (coVarE == null || !coVarE.e() || this.poststitialWasDisplayed || this.G == null) {
            return;
        }
        a(this.G, this.G.getVisibility() == 4, coVarE.f());
    }

    private void g() {
        if (this.sdk != null) {
            this.sdk.put(ej.k, false);
            this.sdk.put(ej.j, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        this.f = true;
        showPoststitial();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        if (((Integer) this.sdk.get(ej.j, 0)).intValue() > 0) {
            return this.videoMuted;
        }
        return this.settingsProxy.y() ? this.sdk.getSettings().isMuted() : this.settingsProxy.w();
    }

    private void j() {
        this.y = ak.a(this.sdk, this, this.currentAd.z());
        this.y.setVisibility(8);
        this.y.setOnClickListener(new ca(this));
        int iA = a(this.currentAd.V());
        int i = (this.currentAd.Y() ? 3 : 5) | 48;
        int i2 = (this.currentAd.Z() ? 3 : 5) | 48;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA, i | 48);
        this.y.a(iA);
        int iA2 = a(this.currentAd.W());
        int iA3 = a(this.currentAd.X());
        layoutParams.setMargins(iA3, iA2, iA3, iA2);
        FrameLayout frameLayout = this.x;
        ak akVar = this.y;
        if (akVar != null) {
            frameLayout.addView(akVar, layoutParams);
        }
        this.A = ak.a(this.sdk, this, this.currentAd.A());
        this.A.setVisibility(8);
        this.A.setOnClickListener(new cb(this));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iA, iA, i2);
        layoutParams2.setMargins(iA3, iA2, iA3, iA2);
        this.A.a(iA);
        FrameLayout frameLayout2 = this.x;
        ak akVar2 = this.A;
        if (akVar2 != null) {
            frameLayout2.addView(akVar2, layoutParams2);
        }
        this.A.bringToFront();
        if (n()) {
            int iA4 = a(new ei(this.sdk).k());
            this.z = new View(this);
            this.z.setBackgroundColor(0);
            this.z.setVisibility(8);
            this.B = new View(this);
            this.B.setBackgroundColor(0);
            this.B.setVisibility(8);
            int i3 = iA + iA4;
            int iA5 = iA2 - a(5);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i3, i3, i);
            layoutParams3.setMargins(iA5, iA5, iA5, iA5);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(i3, i3, i2);
            layoutParams4.setMargins(iA5, iA5, iA5, iA5);
            this.z.setOnClickListener(new bb(this));
            this.B.setOnClickListener(new bc(this));
            FrameLayout frameLayout3 = this.x;
            View view = this.z;
            if (view != null) {
                frameLayout3.addView(view, layoutParams3);
            }
            this.z.bringToFront();
            FrameLayout frameLayout4 = this.x;
            View view2 = this.B;
            if (view2 != null) {
                frameLayout4.addView(view2, layoutParams4);
            }
            this.B.bringToFront();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        if (this.D == null) {
            try {
                this.videoMuted = i();
                this.D = new ImageView(this);
                if (l()) {
                    this.sdk.getLogger().d("InterActivity", "Mute button should be hidden");
                    return;
                }
                int iA = a(this.settingsProxy.s());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA, iA, this.settingsProxy.t());
                this.D.setScaleType(ImageView.ScaleType.FIT_CENTER);
                int iA2 = a(this.settingsProxy.u());
                layoutParams.setMargins(iA2, iA2, iA2, iA2);
                Uri uriAp = this.videoMuted ? this.currentAd.ap() : this.currentAd.aq();
                if (uriAp == null) {
                    this.sdk.getLogger().e("InterActivity", "Attempting to add mute button but could not find uri = " + uriAp);
                    return;
                }
                this.sdk.getLogger().d("InterActivity", "Added mute button with params: " + layoutParams);
                a(this.videoMuted);
                this.D.setClickable(true);
                this.D.setOnClickListener(new bd(this));
                FrameLayout frameLayout = this.x;
                ImageView imageView = this.D;
                if (imageView != null) {
                    frameLayout.addView(imageView, layoutParams);
                }
                this.D.bringToFront();
            } catch (Exception e) {
                this.sdk.getLogger().w("InterActivity", "Failed to attach mute button", e);
            }
        }
    }

    private boolean l() {
        if (this.settingsProxy.q()) {
            return (!this.settingsProxy.r() || i() || this.settingsProxy.x()) ? false : true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        runOnUiThread(new be(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n() {
        return this.settingsProxy.k() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        runOnUiThread(new bf(this));
    }

    private void p() {
        if (this.currentAd.x() >= 0.0f) {
            a(gh.c(this.currentAd.x()), (!this.m || this.A == null) ? this.y : this.A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q() {
        boolean z = this.settingsProxy.h() && t() > 0;
        if (this.C == null && z) {
            this.C = new ai(this);
            int iL = this.currentAd.L();
            this.C.c(iL);
            this.C.b(this.settingsProxy.g());
            this.C.d(iL);
            this.C.a(this.settingsProxy.f());
            this.C.b(t());
            this.C.a(t());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a(this.settingsProxy.e()), a(this.settingsProxy.e()), this.settingsProxy.o());
            int iA = a(this.settingsProxy.n());
            layoutParams.setMargins(iA, iA, iA, iA);
            FrameLayout frameLayout = this.x;
            ai aiVar = this.C;
            if (aiVar != null) {
                frameLayout.addView(aiVar, layoutParams);
            }
            this.C.bringToFront();
            this.C.setVisibility(0);
            this.countdownManager.a("COUNTDOWN_CLOCK", 1000L, new bh(this, s()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r() {
        return (this.p || this.poststitialWasDisplayed || !this.videoView.isPlaying()) ? false : true;
    }

    private long s() {
        return TimeUnit.SECONDS.toMillis(t());
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    static void safedk_az_clinit_97623d3bac30e1cc73560e6dbd853203() {
        lastKnownWrapper = null;
    }

    private int t() {
        int iK = this.currentAd.K();
        return (iK <= 0 && this.settingsProxy.m()) ? this.computedLengthSeconds + 1 : iK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void u() {
        if (this.H == null && this.currentAd.R()) {
            this.logger.i("InterActivity", "Attaching video progress bar...");
            this.H = new ProgressBar(this, null, R.attr.progressBarStyleHorizontal);
            this.H.setMax(this.settingsProxy.af());
            this.H.setPadding(0, 0, 0, 0);
            if (com.applovin.impl.sdk.ae.g()) {
                try {
                    this.H.setProgressTintList(ColorStateList.valueOf(this.currentAd.S()));
                } catch (Throwable th) {
                    this.logger.e("InterActivity", "Unable to update progress bar color.", th);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.videoView.getWidth(), 20, 80);
            layoutParams.setMargins(0, 0, 0, this.settingsProxy.ag());
            FrameLayout frameLayout = this.x;
            ProgressBar progressBar = this.H;
            if (progressBar != null) {
                frameLayout.addView(progressBar, layoutParams);
            }
            this.H.bringToFront();
            this.countdownManager.a("PROGRESS_BAR", this.settingsProxy.ae(), new bi(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        co coVarE = this.currentAd.E();
        if (AppLovinSdkUtils.isValidString(this.currentAd.D()) && coVarE != null && this.G == null) {
            this.logger.i("InterActivity", "Attaching video button...");
            this.G = w();
            double dA = ((double) coVarE.a()) / 100.0d;
            double dB = ((double) coVarE.b()) / 100.0d;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (dA * ((double) this.videoView.getWidth())), (int) (((double) this.videoView.getHeight()) * dB), coVarE.d());
            int iA = a(coVarE.c());
            layoutParams.setMargins(iA, iA, iA, iA);
            FrameLayout frameLayout = this.x;
            cq cqVar = this.G;
            if (cqVar != null) {
                frameLayout.addView(cqVar, layoutParams);
            }
            this.G.bringToFront();
            if (coVarE.i() > 0.0f) {
                this.G.setVisibility(4);
                this.w.postDelayed(new bj(this, coVarE), gh.c(coVarE.i()));
            }
            if (coVarE.j() > 0.0f) {
                this.w.postDelayed(new bk(this, coVarE), gh.c(coVarE.j()));
            }
        }
    }

    private cq w() {
        this.logger.d("InterActivity", "Create video button with HTML = " + this.currentAd.D());
        cr crVar = new cr(this.sdk);
        this.I = new bm(this);
        crVar.a(new WeakReference<>(this.I));
        cq cqVar = new cq(crVar, getApplicationContext());
        cqVar.a(this.currentAd.D());
        return cqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        if (!z()) {
            skipVideo();
            return;
        }
        J();
        pauseReportRewardTask();
        this.logger.d("InterActivity", "Prompting incentivized ad close warning");
        this.F.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        if (!A()) {
            dismiss();
        } else {
            this.logger.d("InterActivity", "Prompting incentivized non-video ad close warning");
            this.F.c();
        }
    }

    private boolean z() {
        return D() && !isFullyWatched() && this.settingsProxy.G() && this.F != null;
    }

    public void clickThroughFromVideo() {
        try {
            this.sdk.getAdService().trackAndLaunchVideoClick(this.currentAd, this.currentPlacement, this.a, this.currentAd.g());
            com.applovin.impl.sdk.bz.a(this.b.e(), this.currentAd, this.sdk);
            if (this.d != null) {
                this.d.b();
            }
        } catch (Throwable th) {
            this.sdk.getLogger().e("InterActivity", "Encountered error while clicking through video.", th);
        }
    }

    public void continueVideo() {
        L();
    }

    @Override // com.applovin.impl.adview.aq, android.content.DialogInterface
    public void dismiss() {
        this.logger.i("InterActivity", "Dismissing ad after " + (System.currentTimeMillis() - this.r) + " milliseconds elapsed");
        ((AdViewControllerImpl) this.a.getAdViewController()).setIsForegroundClickInvalidated(true);
        g();
        M();
        if (this.b != null) {
            if (this.currentAd != null) {
                c(this.currentAd);
                if (this.d != null) {
                    this.d.c();
                    this.d = null;
                }
            }
            this.b.a(false);
            this.b.h();
        }
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.g);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    public void exitWithError(String str) {
        try {
            Log.e("InterActivity", "Failed to properly render an Interstitial Activity, due to error: " + str, new Throwable("Initialized = " + cc.d + "; CleanedUp = " + cc.e));
            c(new com.applovin.impl.sdk.av());
        } catch (Exception e) {
            Log.e("InterActivity", "Failed to show a video ad due to error:", e);
        }
        finish();
    }

    public boolean getPoststitialWasDisplayed() {
        return this.poststitialWasDisplayed;
    }

    public int getVideoPercentViewed() {
        if (this.f) {
            return 100;
        }
        if (this.videoView != null) {
            int duration = this.videoView.getDuration();
            return duration > 0 ? (int) ((((double) this.videoView.getCurrentPosition()) / ((double) duration)) * 100.0d) : this.t;
        }
        this.logger.e("InterActivity", "No video view detected on video end");
        return 0;
    }

    public void handleMediaError() {
        if (!this.u.compareAndSet(false, true)) {
            this.logger.e("InterActivity", "Already handled media player error. Doing nothing...");
            return;
        }
        if (this.settingsProxy.j()) {
            this.logger.e("InterActivity", "Handling media player error - Finishing activity...");
            finish();
        } else {
            this.logger.e("InterActivity", "Handling media player error - Showing poststitial...");
            showPoststitial();
        }
        this.logger.e("InterActivity", "Finished handling media player error.");
    }

    protected boolean isFullyWatched() {
        return getVideoPercentViewed() >= this.currentAd.T();
    }

    protected boolean isVastAd() {
        return this.currentAd instanceof com.applovin.impl.a.a;
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (c()) {
            this.logger.d("InterActivity", "Back button was pressed; forwarding to Android for handling...");
            super.onBackPressed();
            return;
        }
        try {
            if (this.m && this.A != null && this.A.getVisibility() == 0 && this.A.getAlpha() > 0.0f && !this.k) {
                this.logger.d("InterActivity", "Back button was pressed; forwarding as a click to skip button.");
                this.A.performClick();
            } else if (this.y == null || this.y.getVisibility() != 0 || this.y.getAlpha() <= 0.0f) {
                this.logger.d("InterActivity", "Back button was pressed, but was not eligible for dismissal.");
            } else {
                this.logger.d("InterActivity", "Back button was pressed; forwarding as a click to close button.");
                this.y.performClick();
            }
        } catch (Exception e) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (configuration.orientation == 0 || !(this.videoView instanceof ck) || this.E.get() == null) {
            return;
        }
        MediaPlayer mediaPlayer = this.E.get();
        this.videoView.setVideoSize(mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight());
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/az;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/az;->onCreate(Landroid/os/Bundle;)V");
            safedk_az_onCreate_ad2588a62c9f9a59fb5bc58121290db2(bundle);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/az;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/az;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/az;->onDestroy()V");
        safedk_az_onDestroy_93941b22f98cbe1597f622420a0c6b65();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/az;->onDestroy()V");
    }

    @Override // android.app.Activity
    protected void onPause() {
        this.logger.d("InterActivity", "App paused...");
        this.s = System.currentTimeMillis();
        if (!this.e && (this.q || !this.c)) {
            J();
        }
        this.b.a(false);
        this.F.a();
        pauseReportRewardTask();
        super.onPause();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.logger.d("InterActivity", "App resumed...");
        this.b.a(true);
        if (this.o) {
            return;
        }
        if (this.d != null) {
            this.d.c(System.currentTimeMillis() - this.s);
        }
        if (!((Boolean) this.sdk.get(ej.k, false)).booleanValue() || this.F.d() || this.poststitialWasDisplayed) {
            boolean zI = this.currentAd instanceof com.applovin.impl.sdk.l ? ((com.applovin.impl.sdk.l) this.currentAd).i() : false;
            if (this.currentAd != null && this.settingsProxy.i() && !this.currentAd.H() && this.poststitialWasDisplayed && this.y != null && !zI) {
                a(0L, this.y);
            }
        } else {
            K();
            if (this.currentAd != null && this.settingsProxy.i() && !this.currentAd.I() && !this.poststitialWasDisplayed && this.m && this.A != null) {
                a(0L, this.A);
            }
        }
        resumeReportRewardTask();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            this.logger.d("InterActivity", "Window gained focus");
            try {
                if (com.applovin.impl.sdk.ae.f() && this.settingsProxy.F() && a()) {
                    b();
                    if (this.settingsProxy.P() > 0) {
                        this.w.postDelayed(new ba(this), this.settingsProxy.P());
                    }
                } else {
                    getWindow().setFlags(1024, 1024);
                }
                if (this.settingsProxy.N() && !this.poststitialWasDisplayed) {
                    K();
                    resumeReportRewardTask();
                }
            } catch (Throwable th) {
                this.logger.e("InterActivity", "Setting window flags failed.", th);
            }
        } else {
            this.logger.d("InterActivity", "Window lost focus");
            if (this.settingsProxy.N() && !this.poststitialWasDisplayed) {
                J();
                pauseReportRewardTask();
            }
        }
        this.o = false;
    }

    public void pauseReportRewardTask() {
        if (this.J != null) {
            this.J.a();
        }
    }

    protected void playVideo() {
        d(this.currentAd);
        this.videoView.start();
        this.countdownManager.a();
    }

    public void resumeReportRewardTask() {
        if (this.J != null) {
            this.J.b();
        }
    }

    protected void safedk_az_onCreate_ad2588a62c9f9a59fb5bc58121290db2(Bundle p0) {
        super.onCreate(p0);
        requestWindowFeature(1);
        try {
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), KEY_WRAPPER_ID);
            if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 == null || strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.isEmpty()) {
                exitWithError("Wrapper ID is null");
            } else {
                this.b = cc.a(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                if (this.b == null && lastKnownWrapper != null) {
                    this.b = lastKnownWrapper;
                }
                if (this.b != null) {
                    AppLovinAd appLovinAdB = this.b.b();
                    this.sdk = (AppLovinSdkImpl) this.b.a();
                    this.logger = this.b.a().getLogger();
                    this.settingsProxy = new ei(this.b.a());
                    this.currentPlacement = this.b.g();
                    this.d = new com.applovin.impl.sdk.f(appLovinAdB, this.sdk);
                    if (appLovinAdB != null) {
                        com.applovin.impl.sdk.ar arVar = (com.applovin.impl.sdk.ar) appLovinAdB;
                        View viewFindViewById = findViewById(R.id.content);
                        if (viewFindViewById != null) {
                            if (arVar.f()) {
                                viewFindViewById.setBackgroundColor(arVar.M());
                            } else {
                                viewFindViewById.setBackgroundColor(arVar.N());
                            }
                        }
                        this.r = System.currentTimeMillis();
                        if (arVar.G()) {
                            getWindow().setFlags(16777216, 16777216);
                        }
                        Display defaultDisplay = ((WindowManager) getSystemService("window")).getDefaultDisplay();
                        int iA = a(defaultDisplay);
                        int rotation = defaultDisplay.getRotation();
                        boolean z = (iA == 2 && rotation == 0) || (iA == 2 && rotation == 2) || ((iA == 1 && rotation == 1) || (iA == 1 && rotation == 3));
                        if (arVar.J()) {
                            int iA2 = a(rotation, z);
                            if (iA2 != -1) {
                                this.logger.d("InterActivity", "Locking activity orientation to current orientation: " + iA2);
                                setRequestedOrientation(iA2);
                            } else {
                                this.logger.e("InterActivity", "Unable to detect current orientation. Locking to targeted orientation...");
                                b(rotation, z);
                            }
                        } else {
                            this.logger.d("InterActivity", "Locking activity orientation to targeted orientation...");
                            b(rotation, z);
                        }
                        this.a = new AppLovinAdView(this.sdk, AppLovinAdSize.INTERSTITIAL, this);
                        this.a.setAutoDestroy(false);
                        ((AdViewControllerImpl) this.a.getAdViewController()).setStatsManagerHelper(this.d);
                        this.b.a((aq) this);
                        this.m = this.settingsProxy.l();
                        this.q = com.applovin.impl.sdk.ae.a(getApplicationContext()) || com.applovin.impl.sdk.ae.a(getApplicationContext());
                        this.F = new com.applovin.impl.sdk.bq(this, this.sdk);
                    } else {
                        exitWithError("No current ad found.");
                    }
                } else {
                    exitWithError("Wrapper is null; initialized state: " + Boolean.toString(cc.d));
                }
            }
        } catch (Throwable th) {
            if (this.logger != null) {
                this.logger.e("InterActivity", "Encountered error during onCreate.", th);
            }
            exitWithError("An error was encountered during interstitial ad creation.");
        }
        g();
        if (this.d != null) {
            this.d.a();
        }
        G();
    }

    protected void safedk_az_onDestroy_93941b22f98cbe1597f622420a0c6b65() {
        try {
            try {
                if (this.a != null) {
                    ViewParent parent = this.a.getParent();
                    if (parent != null && (parent instanceof ViewGroup)) {
                        ((ViewGroup) parent).removeView(this.a);
                    }
                    this.a.destroy();
                    this.a = null;
                }
                if (this.videoView != null) {
                    this.videoView.pause();
                    this.videoView.stopPlayback();
                }
                if (this.countdownManager != null) {
                    this.countdownManager.b();
                }
                if (this.w != null) {
                    this.w.removeCallbacksAndMessages(null);
                }
                if (this.v != null) {
                    this.v.removeCallbacksAndMessages(null);
                }
                if (this.currentAd != null) {
                    M();
                    c(this.currentAd);
                }
            } catch (Throwable th) {
                this.logger.w("InterActivity", "Unable to destroy video view", th);
                if (this.currentAd != null) {
                    M();
                    c(this.currentAd);
                }
            }
            super.onDestroy();
        } catch (Throwable th2) {
            if (this.currentAd != null) {
                M();
                c(this.currentAd);
            }
            throw th2;
        }
    }

    protected boolean shouldContinueFullLengthVideoCountdown() {
        return (this.f || this.poststitialWasDisplayed) ? false : true;
    }

    public void showPoststitial() {
        try {
            this.d.g();
            if (!this.currentAd.aa()) {
                H();
            }
            if (this.a != null) {
                ViewParent parent = this.a.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(this.a);
                }
                FrameLayout frameLayout = new FrameLayout(this);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setBackgroundColor(this.currentAd.N());
                AppLovinAdView appLovinAdView = this.a;
                if (appLovinAdView != null) {
                    frameLayout.addView(appLovinAdView);
                }
                if (this.currentAd.ag()) {
                    this.a.renderAd(this.currentAd, this.currentPlacement);
                }
                if (this.currentAd.aa()) {
                    H();
                }
                if (this.x != null) {
                    this.x.removeAllViewsInLayout();
                }
                if (n() && this.z != null) {
                    if (this.z.getParent() instanceof ViewGroup) {
                        ((ViewGroup) this.z.getParent()).removeView(this.z);
                    }
                    View view = this.z;
                    if (view != null) {
                        frameLayout.addView(view);
                    }
                    this.z.bringToFront();
                }
                if (this.y != null) {
                    ViewParent parent2 = this.y.getParent();
                    if (parent2 instanceof ViewGroup) {
                        ((ViewGroup) parent2).removeView(this.y);
                    }
                    ak akVar = this.y;
                    if (akVar != null) {
                        frameLayout.addView(akVar);
                    }
                    this.y.bringToFront();
                }
                setContentView(frameLayout);
                if (this.settingsProxy.J()) {
                    this.a.setVisibility(4);
                    this.a.setVisibility(0);
                }
                int iU = this.currentAd.U();
                if (iU >= 0) {
                    this.w.postDelayed(new bq(this), iU);
                }
            }
            if (this.currentAd instanceof com.applovin.impl.sdk.l ? ((com.applovin.impl.sdk.l) this.currentAd).i() : false) {
                this.logger.d("InterActivity", "Skip showing of close button");
            } else if (this.currentAd.y() >= 0.0f) {
                a(gh.c(this.currentAd.y()), this.y);
            } else if (this.currentAd.y() == -2.0f) {
                this.y.setVisibility(0);
            } else {
                a(0L, this.y);
            }
            this.poststitialWasDisplayed = true;
        } catch (Throwable th) {
            this.logger.e("InterActivity", "Encountered error while showing poststitial. Dismissing...", th);
            dismiss();
        }
    }

    public void skipVideo() {
        if (this.d != null) {
            this.d.f();
        }
        if (this.currentAd.C()) {
            dismiss();
        } else {
            showPoststitial();
        }
    }

    public void toggleMute() {
        boolean z = !I();
        try {
            b(z);
            a(z);
        } catch (Throwable th) {
            this.logger.e("InterActivity", "Unable to set volume to " + z, th);
        }
    }
}
