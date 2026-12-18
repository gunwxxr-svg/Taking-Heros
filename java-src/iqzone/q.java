package iqzone;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.RelativeLayout;
import com.adcolony.sdk.AdColony;
import com.adcolony.sdk.AdColonyInterstitial;
import com.adcolony.sdk.AdColonyInterstitialListener;
import com.adcolony.sdk.AdColonyReward;
import com.adcolony.sdk.AdColonyRewardListener;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.hyprmx.android.sdk.api.data.Offer;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.p002iqzone.activities.InterstitialActivity;
import com.p002iqzone.android.AdEventsListener;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ViewInjectablePresentationSpace.java */
/* JADX INFO: loaded from: classes5.dex */
public class q implements hl {
    private static final Logger c = null;
    public jb a;
    private final String d;
    private final Context e;
    private final AdEventsListener f;
    private final al g;
    private final Map<String, String> h;
    private ViewGroup j;
    private InterstitialActivity k;
    private ab l;
    private boolean m = false;
    final a b = new a();
    private final af i = new af(Looper.getMainLooper());

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/q;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/q;-><clinit>()V");
            safedk_q_clinit_8c0069ae6a5d2474d8f2c6f8b985c9a0();
            startTimeStats.stopMeasure("Liqzone/q;-><clinit>()V");
        }
    }

    static void safedk_q_clinit_8c0069ae6a5d2474d8f2c6f8b985c9a0() {
        c = LoggerFactory.getLogger(q.class);
    }

    public q(al iQzoneAndroidContext, Context context, String placementID, AdEventsListener loadedListener, Map<String, String> userData) {
        this.h = userData;
        this.d = placementID;
        this.g = iQzoneAndroidContext;
        this.e = context;
        this.f = loadedListener;
    }

    @Override // iqzone.hl
    public void a(LoadedAd loadedAd) {
        this.b.b();
        try {
            c.debug("presenting1 " + loadedAd);
            if (this.j != null) {
                c.debug("presenting " + loadedAd);
                final ab refreshableAd = loadedAd.getRefreshedAd();
                this.m = true;
                refreshableAd.getPropertyStates().a(new z() { // from class: iqzone.q.1
                    @Override // iqzone.z
                    public void a(String property, String newState, String oldState) {
                        q.c.debug("updated property " + property + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + newState);
                        try {
                            if (q.this.j != null) {
                                ImageButton closeButton = (ImageButton) q.this.j.findViewById(ey.c);
                                if ("INTERSTITIAL_CLOSE_SIZE".equals(property)) {
                                    if (newState != null && !newState.trim().equals("")) {
                                        int size = Integer.parseInt(newState);
                                        RelativeLayout.LayoutParams buttonParams = (RelativeLayout.LayoutParams) closeButton.getLayoutParams();
                                        buttonParams.width = nd.a(q.this.e.getResources(), size);
                                        buttonParams.height = nd.a(q.this.e.getResources(), size);
                                        ViewParent closeParent = closeButton.getParent();
                                        if (closeParent instanceof ViewGroup) {
                                            ViewGroup closeParentGroup = (ViewGroup) closeParent;
                                            closeParentGroup.updateViewLayout(closeButton, buttonParams);
                                        }
                                    }
                                } else if ("HIDE_INTERSTITIAL_CLOSE".equals(property) && "true".equals(newState)) {
                                    closeButton.setVisibility(8);
                                } else if ("ON_DISMISSED".equals(property) && "true".equals(newState)) {
                                    q.c.debug("ON_DISMISSED event ");
                                    q.this.g.a().a(new Runnable() { // from class: iqzone.q.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            q.this.f.adDismissed();
                                        }
                                    });
                                    if (q.this.k != null && "true".equals(refreshableAd.getPropertyStates().a("FINISH_ON_DISMISS"))) {
                                        q.this.k.finish();
                                    }
                                } else if ("VIDEO_STARTED".equals(property) && "true".equals(newState)) {
                                    q.this.g.a().a(new Runnable() { // from class: iqzone.q.1.2
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            q.this.f.videoStarted();
                                        }
                                    });
                                } else if ("VIDEO_DONE".equals(property) && "true".equals(newState)) {
                                    q.this.g.a().a(new Runnable() { // from class: iqzone.q.1.3
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            q.this.f.videoCompleted(false);
                                        }
                                    });
                                } else if ("VIDEO_SKIPPED".equals(property) && "true".equals(newState)) {
                                    q.this.g.a().a(new Runnable() { // from class: iqzone.q.1.4
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            q.this.f.videoCompleted(true);
                                        }
                                    });
                                } else if ("DISABLE_BACK".equals(property)) {
                                    if ("true".equals(newState)) {
                                        q.this.m = false;
                                    } else {
                                        q.this.m = true;
                                    }
                                }
                            }
                        } catch (Throwable t) {
                            q.c.error(HttpFunctions.ERROR_PREFIX, t);
                        }
                    }
                });
                refreshableAd.getLoadedParams().a().a(d());
                View adView = (View) refreshableAd.adView().b();
                c.debug("Posting to handler");
                this.i.post(new AnonymousClass2(adView, refreshableAd, loadedAd));
            } else {
                c.debug("holder was null");
            }
        } catch (Throwable t) {
            c.error("ERROR: " + t.getMessage(), t);
        }
    }

    /* JADX INFO: renamed from: iqzone.q$2, reason: invalid class name */
    /* JADX INFO: compiled from: ViewInjectablePresentationSpace.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ ab b;
        final /* synthetic */ LoadedAd c;

        public static void safedk_AdColonyInterstitial_setListener_662bd6686bd4a5db90acf84cc3ebf510(AdColonyInterstitial p0, AdColonyInterstitialListener p1) {
            com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColonyInterstitial;->setListener(Lcom/adcolony/sdk/AdColonyInterstitialListener;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColonyInterstitial;->setListener(Lcom/adcolony/sdk/AdColonyInterstitialListener;)V");
                p0.setListener(p1);
                startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColonyInterstitial;->setListener(Lcom/adcolony/sdk/AdColonyInterstitialListener;)V");
            }
        }

        public static boolean safedk_AdColony_setRewardListener_af74b12e62131328b38254b45ae3af1e(AdColonyRewardListener p0) {
            com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColony;->setRewardListener(Lcom/adcolony/sdk/AdColonyRewardListener;)Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColony;->setRewardListener(Lcom/adcolony/sdk/AdColonyRewardListener;)Z");
            boolean rewardListener = AdColony.setRewardListener(p0);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColony;->setRewardListener(Lcom/adcolony/sdk/AdColonyRewardListener;)Z");
            return rewardListener;
        }

        AnonymousClass2(View view, ab abVar, LoadedAd loadedAd) {
            this.a = view;
            this.b = abVar;
            this.c = loadedAd;
        }

        @Override // java.lang.Runnable
        public void run() {
            final boolean clickAfter;
            q.c.debug("doing posted " + this.a);
            try {
                if (q.this.j == null) {
                    q.c.debug("holder was null");
                    return;
                }
                ViewGroup.LayoutParams params = new ViewGroup.LayoutParams(-1, -1);
                ViewGroup holdersHolder = (ViewGroup) q.this.j.findViewById(ey.b);
                View view = this.a;
                if (view != null) {
                    holdersHolder.addView(view, params);
                }
                q.c.debug("ad instance " + this.b);
                if (this.b instanceof dn) {
                    dn yuMeRefreshedAd = (dn) this.b;
                    String clickAfterString = yuMeRefreshedAd.getPropertyStates().a("CLICK_AFTER_COMPLETE");
                    if (clickAfterString == null) {
                        clickAfter = false;
                    } else {
                        clickAfter = Boolean.parseBoolean(clickAfterString);
                    }
                    final m frame = (m) yuMeRefreshedAd.adView().b();
                    if (clickAfter) {
                        frame.setTouchEnabled(false);
                    }
                    q.c.debug("checking if activity null");
                    if (q.this.k != null) {
                        q.c.debug("activity not null");
                        dp sessionizer = dm.a;
                        if (sessionizer != null) {
                            q.c.debug("sessionizer not null");
                            sessionizer.a(new dp.a() { // from class: iqzone.q.2.1
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.dp.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        if (clickAfter) {
                                            frame.setTouchEnabled(true);
                                            ImageButton closeButton = (ImageButton) q.this.j.findViewById(ey.c);
                                            closeButton.setVisibility(0);
                                            q.this.m = true;
                                        }
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.1.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.dp.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.1.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.dp.a
                                public void b() {
                                    if (!this.c && q.this.k != null) {
                                        this.c = true;
                                        q.this.k.setYuMeClicked();
                                    }
                                }
                            });
                        }
                    }
                } else if (this.b instanceof ar) {
                    q.c.debug("ad colony");
                    ar adColonyRefreshable = (ar) this.b;
                    AdColonyInterstitial ad = adColonyRefreshable.b();
                    safedk_AdColonyInterstitial_setListener_662bd6686bd4a5db90acf84cc3ebf510(ad, new AdColonyInterstitialListener() { // from class: iqzone.q.2.8
                        public static boolean safedk_AdColony_removeRewardListener_419824d9ad995456e1a1b624f9590858() {
                            com.safedk.android.utils.Logger.d("AdColony|SafeDK: Call> Lcom/adcolony/sdk/AdColony;->removeRewardListener()Z");
                            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
                                return false;
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/AdColony;->removeRewardListener()Z");
                            boolean zRemoveRewardListener = AdColony.removeRewardListener();
                            startTimeStats.stopMeasure("Lcom/adcolony/sdk/AdColony;->removeRewardListener()Z");
                            return zRemoveRewardListener;
                        }

                        @Override // com.adcolony.sdk.AdColonyInterstitialListener
                        public void onRequestFilled(AdColonyInterstitial adColonyInterstitial) {
                        }

                        @Override // com.adcolony.sdk.AdColonyInterstitialListener
                        public void onOpened(AdColonyInterstitial ad2) {
                            q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.8.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    q.this.f.videoStarted();
                                }
                            });
                        }

                        @Override // com.adcolony.sdk.AdColonyInterstitialListener
                        public void onClosed(AdColonyInterstitial ad2) {
                            q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.8.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    q.this.f.videoCompleted(true);
                                }
                            });
                            safedk_AdColony_removeRewardListener_419824d9ad995456e1a1b624f9590858();
                        }
                    });
                    safedk_AdColony_setRewardListener_af74b12e62131328b38254b45ae3af1e(new AdColonyRewardListener() { // from class: iqzone.q.2.9
                        @Override // com.adcolony.sdk.AdColonyRewardListener
                        public void onReward(AdColonyReward adColonyReward) {
                            q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.9.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    q.this.f.videoCompleted(false);
                                }
                            });
                        }
                    });
                    adColonyRefreshable.a();
                } else if (this.b instanceof bv) {
                    bv adColonyRefreshable2 = (bv) this.b;
                    if (q.this.k != null) {
                        bx sessionizer2 = adColonyRefreshable2.a();
                        if (sessionizer2 != null) {
                            sessionizer2.a(new by.a() { // from class: iqzone.q.2.10
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.by.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.10.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.by.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.10.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.by.a
                                public void b() {
                                    if (!this.c) {
                                        this.c = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.10.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.adDismissed();
                                            }
                                        });
                                    }
                                }
                            });
                        }
                        adColonyRefreshable2.a(q.this.k);
                    }
                } else if (this.b instanceof co) {
                    co adColonyRefreshable3 = (co) this.b;
                    if (q.this.k != null) {
                        cr sessionizer3 = adColonyRefreshable3.a();
                        if (sessionizer3 != null) {
                            sessionizer3.a(new cs.a() { // from class: iqzone.q.2.11
                                boolean a = false;
                                boolean b;

                                @Override // iqzone.cs.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.11.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.cs.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.11.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }
                            });
                        }
                        adColonyRefreshable3.a(q.this.k);
                    }
                } else if (this.b instanceof aw) {
                    q.c.debug("admob ad");
                    aw adColonyRefreshable4 = (aw) this.b;
                    if (q.this.k != null) {
                        q.c.debug("admob activity not null");
                        ay sessionizer4 = adColonyRefreshable4.a();
                        if (sessionizer4 != null) {
                            sessionizer4.a(new ay.a() { // from class: iqzone.q.2.12
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.ay.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.12.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.ay.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.12.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.ay.a
                                public void b() {
                                    if (!this.c) {
                                        this.c = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.12.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.adDismissed();
                                            }
                                        });
                                    }
                                }
                            });
                        }
                        adColonyRefreshable4.a(q.this.k);
                    }
                } else if (this.b instanceof bq) {
                    bq hyperMXRefreshedAd = (bq) this.b;
                    if (q.this.k != null) {
                        br sessionizer5 = hyperMXRefreshedAd.a();
                        if (sessionizer5 != null) {
                            final bs.a hyperMXSessionListener = new bs.a() { // from class: iqzone.q.2.13
                                boolean a = false;

                                @Override // iqzone.bs.a
                                public void a(final boolean skipped) {
                                    q.c.debug("HYPERMX videoAdComplete");
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.13.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }
                            };
                            sessionizer5.a(hyperMXSessionListener);
                            try {
                                q.this.k.setHyperMXListener(new l(new HyprMXHelper.HyprMXListener() { // from class: iqzone.q.2.14
                                    @Override // com.hyprmx.android.sdk.HyprMXHelper.HyprMXListener
                                    public void onOfferCompleted(Offer offer) {
                                        q.c.debug("HYPERMX onoffercompleted");
                                        bs.a myVideoListener = hyperMXSessionListener;
                                        if (myVideoListener != null) {
                                            myVideoListener.a(false);
                                        }
                                    }

                                    @Override // com.hyprmx.android.sdk.HyprMXHelper.HyprMXListener
                                    public void onOfferCancelled(Offer offer) {
                                        q.c.debug("HYPERMX onOfferCancelled");
                                        bs.a myVideoListener = hyperMXSessionListener;
                                        if (myVideoListener != null) {
                                            myVideoListener.a(true);
                                        }
                                    }

                                    @Override // com.hyprmx.android.sdk.HyprMXHelper.HyprMXListener
                                    public void onNoContentAvailable() {
                                    }

                                    @Override // com.hyprmx.android.sdk.HyprMXHelper.HyprMXListener
                                    public void onUserOptedOut() {
                                    }
                                }));
                            } catch (Exception e) {
                                q.c.error("ERROR", (Throwable) e);
                            }
                        }
                        hyperMXRefreshedAd.a(q.this.k);
                    }
                } else if (this.b instanceof cw) {
                    cw hyperMXRefreshedAd2 = (cw) this.b;
                    if (q.this.k != null) {
                        cx sessionizer6 = hyperMXRefreshedAd2.a();
                        if (sessionizer6 != null) {
                            sessionizer6.a(new cy.a() { // from class: iqzone.q.2.15
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.cy.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.15.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.cy.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.15.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.cy.a
                                public void b() {
                                    if (!this.c) {
                                        this.c = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.15.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.adDismissed();
                                            }
                                        });
                                    }
                                }
                            });
                        }
                        hyperMXRefreshedAd2.a(q.this.k);
                        q.this.k.finish();
                    }
                } else if (this.b instanceof dg) {
                    dg adColonyRefreshable5 = (dg) this.b;
                    if (q.this.k != null) {
                        dh sessionizer7 = adColonyRefreshable5.a();
                        if (sessionizer7 != null) {
                            q.c.debug("sessionizer not null");
                            sessionizer7.a(new di.a() { // from class: iqzone.q.2.2
                                boolean a = false;
                                boolean b;

                                @Override // iqzone.di.a
                                public void a(final boolean skipped) {
                                    q.c.debug("sessionizer video complete 1");
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.2.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.c.debug("sessionizer video complete 2");
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.di.a
                                public void a() {
                                    q.c.debug("sessionizer video started 1");
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.2.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.c.debug("sessionizer video started 2");
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }
                            });
                        }
                        adColonyRefreshable5.a(q.this.k);
                    }
                } else if (this.b instanceof bb) {
                    bb appLovinRefreshedAd = (bb) this.b;
                    if (q.this.k != null) {
                        bd sessionizer8 = appLovinRefreshedAd.a();
                        if (sessionizer8 != null) {
                            be.a appLovinSessionListener = new be.a() { // from class: iqzone.q.2.3
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.be.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.3.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.be.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.3.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.be.a
                                public void b() {
                                    if (!this.c) {
                                        this.c = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.3.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.adDismissed();
                                            }
                                        });
                                    }
                                }
                            };
                            sessionizer8.a(appLovinSessionListener);
                        }
                        appLovinRefreshedAd.a(q.this.k);
                        q.this.k.finish();
                    }
                } else if (this.b instanceof cb) {
                    cb ironSourceRefreshedAd = (cb) this.b;
                    if (q.this.k != null) {
                        cc sessionizer9 = ironSourceRefreshedAd.a();
                        if (sessionizer9 != null) {
                            cd.a ironSourceSessionListener = new cd.a() { // from class: iqzone.q.2.4
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.cd.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.4.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.cd.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.4.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.cd.a
                                public void b() {
                                    if (!this.c) {
                                        this.c = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.4.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.adDismissed();
                                            }
                                        });
                                    }
                                }
                            };
                            sessionizer9.a(ironSourceSessionListener);
                            q.this.k.setIronSource(true);
                        }
                        ironSourceRefreshedAd.a(q.this.k);
                    }
                } else if (this.b instanceof db) {
                    db unityRefreshedAd = (db) this.b;
                    if (q.this.k != null) {
                        dc sessionizer10 = unityRefreshedAd.a();
                        if (sessionizer10 != null) {
                            dd.a ironSourceSessionListener2 = new dd.a() { // from class: iqzone.q.2.5
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.dd.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.5.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.dd.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.5.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.dd.a
                                public void b() {
                                    if (!this.c) {
                                        this.c = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.5.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.adDismissed();
                                            }
                                        });
                                    }
                                }
                            };
                            sessionizer10.a(ironSourceSessionListener2);
                        }
                        unityRefreshedAd.a(q.this.k);
                        q.this.k.finish();
                    }
                } else if (this.b instanceof cg) {
                    cg mopubRefreshedAd = (cg) this.b;
                    if (q.this.k != null) {
                        cj sessionizer11 = mopubRefreshedAd.a();
                        if (sessionizer11 != null) {
                            ck.a ironSourceSessionListener3 = new ck.a() { // from class: iqzone.q.2.6
                                boolean a = false;
                                boolean b;
                                boolean c;

                                @Override // iqzone.ck.a
                                public void a(final boolean skipped) {
                                    if (!this.a) {
                                        this.a = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.6.1
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoCompleted(skipped);
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.ck.a
                                public void a() {
                                    if (!this.b) {
                                        this.b = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.6.2
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.videoStarted();
                                            }
                                        });
                                    }
                                }

                                @Override // iqzone.ck.a
                                public void b() {
                                    if (!this.c) {
                                        this.c = true;
                                        q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.6.3
                                            @Override // java.lang.Runnable
                                            public void run() {
                                                q.this.f.adDismissed();
                                            }
                                        });
                                    }
                                }
                            };
                            sessionizer11.a(ironSourceSessionListener3);
                        }
                        mopubRefreshedAd.a(q.this.k);
                        q.this.k.finish();
                    }
                }
                q.this.l = this.b;
                q.c.debug("present ad " + q.this.l);
                this.c.getRefreshedAd().getLoadedParams().a().b(q.this.d());
                q.this.g.a().a(new Runnable() { // from class: iqzone.q.2.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (q.this.f != null) {
                            q.this.f.adImpression();
                        }
                    }
                });
            } catch (Throwable t) {
                q.c.error("ERROR: " + t.getMessage(), t);
            }
        }
    }

    @Override // iqzone.hl
    public void a() {
        this.g.a().a(new Runnable() { // from class: iqzone.q.3
            @Override // java.lang.Runnable
            public void run() {
                if (q.this.f != null) {
                    q.this.f.adLoaded();
                }
            }
        });
    }

    @Override // iqzone.hl
    public String b() {
        return "";
    }

    @Override // iqzone.hl
    public String c() {
        return this.d;
    }

    @Override // iqzone.hl
    public fi d() {
        return fi.c;
    }

    @Override // iqzone.hl
    public void a(iw adLoad) {
        c.debug("ad was skipped");
        this.g.a().a(new Runnable() { // from class: iqzone.q.4
            @Override // java.lang.Runnable
            public void run() {
                if (q.this.f != null) {
                    q.this.f.adFailedToLoad();
                }
            }
        });
    }

    @Override // iqzone.hl
    public void a(jb loadAndCacheAdLoader) {
        this.a = loadAndCacheAdLoader;
    }

    @Override // iqzone.hl
    public jb e() {
        return this.a;
    }

    @Override // iqzone.hl
    public void f() {
        c.debug("coulnd't load ad");
        this.g.a().a(new Runnable() { // from class: iqzone.q.5
            @Override // java.lang.Runnable
            public void run() {
                if (q.this.f != null) {
                    q.this.f.adFailedToLoad();
                }
            }
        });
    }

    @Override // iqzone.hl
    public Map<String, String> g() {
        return new HashMap(this.h);
    }

    public void a(ViewGroup holder, InterstitialActivity interstitialActivity) {
        this.j = holder;
        this.k = interstitialActivity;
    }

    public void h() {
        if (this.k != null) {
            try {
                dp sessionizer = dm.a;
                if (sessionizer != null) {
                    sessionizer.a();
                    sessionizer.d();
                    sessionizer.c();
                }
            } catch (Throwable t) {
                c.error(HttpFunctions.ERROR_PREFIX, t);
            }
        }
        ab myAd = this.l;
        if (myAd != null) {
            myAd.getLoadedParams().a().c(fi.c);
        }
        this.l = null;
        this.j = null;
        this.k = null;
    }

    public boolean i() {
        return this.m;
    }
}
