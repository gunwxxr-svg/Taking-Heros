package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.p002iqzone.p003postitial.CoreValues;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.HashMap;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: InMobiSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class bx {
    private static final Logger a = null;
    private final Context b;
    private final String c;
    private final String d;
    private InMobiInterstitial f;
    private InMobiInterstitial g;
    private boolean h;
    private by.a e = new by.a() { // from class: iqzone.bx.1
        @Override // iqzone.by.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.by.a
        public void a() {
        }

        @Override // iqzone.by.a
        public void b() {
        }
    };
    private Activity i = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/bx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/bx;-><clinit>()V");
            safedk_bx_clinit_717dea4687083068d4a4f6d9c1792ede();
            startTimeStats.stopMeasure("Liqzone/bx;-><clinit>()V");
        }
    }

    static void safedk_bx_clinit_717dea4687083068d4a4f6d9c1792ede() {
        a = LoggerFactory.getLogger(bx.class);
    }

    public bx(Context context, String accountID, String placementID) {
        this.b = context;
        this.c = placementID;
        this.d = accountID;
    }

    public void a(final Activity activity) {
        Handler handler = new af(Looper.getMainLooper());
        if (activity != null && this.f == null) {
            handler.post(new Runnable() { // from class: iqzone.bx.2
                public static InMobiInterstitial safedk_InMobiInterstitial_init_14311c016a8eb9a3ba024cc00a9353b9(Context p0, long p1, InMobiInterstitial.InterstitialAdListener2 p2) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiInterstitial$InterstitialAdListener2;)V");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiInterstitial;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiInterstitial$InterstitialAdListener2;)V");
                    InMobiInterstitial inMobiInterstitial = new InMobiInterstitial(p0, p1, p2);
                    startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;-><init>(Landroid/content/Context;JLcom/inmobi/ads/InMobiInterstitial$InterstitialAdListener2;)V");
                    return inMobiInterstitial;
                }

                public static void safedk_InMobiInterstitial_load_7c1b175f21fa335b4dad27117c64b769(InMobiInterstitial p0) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;->load()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiInterstitial;->load()V");
                        p0.load();
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;->load()V");
                    }
                }

                public static void safedk_InMobiInterstitial_setExtras_cd160e65a600c1af5d82045b602ec7d5(InMobiInterstitial p0, Map p1) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;->setExtras(Ljava/util/Map;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiInterstitial;->setExtras(Ljava/util/Map;)V");
                        p0.setExtras(p1);
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;->setExtras(Ljava/util/Map;)V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    bx.a.debug("inmobi configure " + bx.this.d + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bx.this.c);
                    bx.this.f = safedk_InMobiInterstitial_init_14311c016a8eb9a3ba024cc00a9353b9(activity, Long.parseLong(bx.this.c), new InMobiInterstitial.InterstitialAdListener2() { // from class: iqzone.bx.2.1
                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdLoadFailed(InMobiInterstitial inMobiInterstitial, InMobiAdRequestStatus inMobiAdRequestStatus) {
                            bx.a.debug("inmobi failed");
                            bx.this.h = true;
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdReceived(InMobiInterstitial inMobiInterstitial) {
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdLoadSucceeded(InMobiInterstitial inMobiInterstitial) {
                            bx.a.debug("inmobi loaded");
                            bx.this.g = inMobiInterstitial;
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdRewardActionCompleted(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
                            by.a myVideoListener = bx.this.e;
                            if (myVideoListener != null) {
                                myVideoListener.a(false);
                            }
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdDisplayFailed(InMobiInterstitial inMobiInterstitial) {
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdWillDisplay(InMobiInterstitial inMobiInterstitial) {
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdDisplayed(InMobiInterstitial inMobiInterstitial) {
                            final Activity myActivity = bx.this.i;
                            bx.this.i = null;
                            by.a myVideoListener = bx.this.e;
                            if (myVideoListener != null) {
                                myVideoListener.a();
                            }
                            if (myActivity != null) {
                                new af(Looper.getMainLooper()).post(new Runnable() { // from class: iqzone.bx.2.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        myActivity.finish();
                                    }
                                });
                            }
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdInteraction(InMobiInterstitial inMobiInterstitial, Map<Object, Object> map) {
                            by.a myVideoListener = bx.this.e;
                            if (myVideoListener != null) {
                                myVideoListener.a(false);
                            }
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onAdDismissed(InMobiInterstitial inMobiInterstitial) {
                            by.a myVideoListener = bx.this.e;
                            if (myVideoListener != null) {
                                myVideoListener.b();
                            }
                        }

                        @Override // com.inmobi.ads.InMobiInterstitial.InterstitialAdListener2
                        public void onUserLeftApplication(InMobiInterstitial inMobiInterstitial) {
                        }
                    });
                    Map<String, String> map = new HashMap<>();
                    map.put("tp", "c_iqzone");
                    map.put("tp-ver", String.valueOf(CoreValues.getCV()));
                    safedk_InMobiInterstitial_setExtras_cd160e65a600c1af5d82045b602ec7d5(bx.this.f, map);
                    safedk_InMobiInterstitial_load_7c1b175f21fa335b4dad27117c64b769(bx.this.f);
                }
            });
        }
    }

    public void a() {
        e();
    }

    private void e() {
    }

    public boolean b() {
        return this.g != null;
    }

    public void a(by.a videoListener) {
        this.e = videoListener;
    }

    public void b(Activity activity) {
        if (this.g != null) {
            a.debug("Showing ad 3");
            this.i = activity;
            af handler = new af(Looper.getMainLooper());
            Runnable checkRunnable = new Runnable() { // from class: iqzone.bx.3
                public static void safedk_InMobiInterstitial_show_b11792b513709c4b137a4ae44733c047(InMobiInterstitial p0) {
                    com.safedk.android.utils.Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/ads/InMobiInterstitial;->show()V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/InMobiInterstitial;->show()V");
                        p0.show();
                        startTimeStats.stopMeasure("Lcom/inmobi/ads/InMobiInterstitial;->show()V");
                    }
                }

                @Override // java.lang.Runnable
                public void run() {
                    safedk_InMobiInterstitial_show_b11792b513709c4b137a4ae44733c047(bx.this.g);
                }
            };
            handler.post(checkRunnable);
            handler.postDelayed(new Runnable() { // from class: iqzone.bx.4
                @Override // java.lang.Runnable
                public void run() {
                    Activity myActivity = bx.this.i;
                    bx.this.i = null;
                    if (myActivity != null) {
                        myActivity.finish();
                    }
                }
            }, 1500L);
        }
    }

    public boolean c() {
        return this.h;
    }
}
