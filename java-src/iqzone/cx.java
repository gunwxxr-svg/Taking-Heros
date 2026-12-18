package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.special.SpecialsBridge;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJEarnedCurrencyListener;
import com.tapjoy.TJError;
import com.tapjoy.TJGetCurrencyBalanceListener;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPlacementVideoListener;
import com.tapjoy.Tapjoy;
import com.tapjoy.TapjoyConnectFlag;
import java.util.Hashtable;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TapJoySession.java */
/* JADX INFO: loaded from: classes3.dex */
public class cx {
    private static final Logger b = null;
    boolean a;
    private final Context c;
    private final Map<String, String> d;
    private final String e;
    private final String f;
    private final boolean g;
    private final boolean h;
    private final boolean i;
    private boolean m;
    private boolean n;
    private TJPlacement o;
    private cy.a l = new cy.a() { // from class: iqzone.cx.1
        @Override // iqzone.cy.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.cy.a
        public void a() {
        }

        @Override // iqzone.cy.a
        public void b() {
        }
    };
    private final ku j = new ku(Looper.getMainLooper());
    private final long k = System.currentTimeMillis();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/cx;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/cx;-><clinit>()V");
            safedk_cx_clinit_bfdcfd158c54c66d67574382edf50b2d();
            startTimeStats.stopMeasure("Liqzone/cx;-><clinit>()V");
        }
    }

    public static boolean safedk_TJPlacement_isContentAvailable_e57a119cea0a8b80d0896101631bff74(TJPlacement p0) {
        com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/TJPlacement;->isContentAvailable()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJPlacement;->isContentAvailable()Z");
        boolean zIsContentAvailable = p0.isContentAvailable();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacement;->isContentAvailable()Z");
        return zIsContentAvailable;
    }

    public static boolean safedk_TJPlacement_isContentReady_3241cdcadb2e677dbdbdc926545162ca(TJPlacement p0) {
        com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/TJPlacement;->isContentReady()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJPlacement;->isContentReady()Z");
        boolean zIsContentReady = p0.isContentReady();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacement;->isContentReady()Z");
        return zIsContentReady;
    }

    static void safedk_cx_clinit_bfdcfd158c54c66d67574382edf50b2d() {
        b = LoggerFactory.getLogger(cx.class);
    }

    public cx(Context context, String sdkKey, String placementName, boolean isVideo, Map<String, String> properties, boolean bunk, boolean logs) {
        this.i = logs;
        this.h = bunk;
        this.g = isVideo;
        this.f = placementName;
        this.e = sdkKey;
        this.d = properties;
        this.c = context;
    }

    public void a(Activity activity) {
        Handler handler = new ku(Looper.getMainLooper());
        if (activity != null && !this.n) {
            this.n = true;
            handler.post(new AnonymousClass2(activity, handler));
        }
    }

    /* JADX INFO: renamed from: iqzone.cx$2, reason: invalid class name */
    /* JADX INFO: compiled from: TapJoySession.java */
    /* JADX INFO: loaded from: classes4.dex */
    class AnonymousClass2 implements Runnable {
        final /* synthetic */ Activity a;
        final /* synthetic */ Handler b;

        public static boolean safedk_Tapjoy_connect_3f5eef6e63e19d48bcbaa9305f6902d4(Context p0, String p1, Hashtable p2, TJConnectListener p3) {
            com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/Tapjoy;->connect(Landroid/content/Context;Ljava/lang/String;Ljava/util/Hashtable;Lcom/tapjoy/TJConnectListener;)Z");
            if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                return false;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/Tapjoy;->connect(Landroid/content/Context;Ljava/lang/String;Ljava/util/Hashtable;Lcom/tapjoy/TJConnectListener;)Z");
            boolean zConnect = Tapjoy.connect(p0, p1, p2, p3);
            startTimeStats.stopMeasure("Lcom/tapjoy/Tapjoy;->connect(Landroid/content/Context;Ljava/lang/String;Ljava/util/Hashtable;Lcom/tapjoy/TJConnectListener;)Z");
            return zConnect;
        }

        AnonymousClass2(Activity activity, Handler handler) {
            this.a = activity;
            this.b = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Hashtable<String, Object> connectFlags = new Hashtable<>();
            SpecialsBridge.hashtablePut(connectFlags, TapjoyConnectFlag.ENABLE_LOGGING, Boolean.valueOf(cx.this.i));
            if (cx.this.d.get("DO_NOT_TRACK") == null || "true".equalsIgnoreCase((String) cx.this.d.get("DO_NOT_TRACK"))) {
                SpecialsBridge.hashtablePut(connectFlags, TapjoyConnectFlag.DISABLE_ADVERTISING_ID_CHECK, true);
                SpecialsBridge.hashtablePut(connectFlags, TapjoyConnectFlag.DISABLE_AUTOMATIC_SESSION_TRACKING, true);
                SpecialsBridge.hashtablePut(connectFlags, TapjoyConnectFlag.DISABLE_ANDROID_ID_AS_ANALYTICS_ID, true);
                SpecialsBridge.hashtablePut(connectFlags, TapjoyConnectFlag.DISABLE_PERSISTENT_IDS, true);
            }
            safedk_Tapjoy_connect_3f5eef6e63e19d48bcbaa9305f6902d4(cx.this.c, cx.this.e, connectFlags, new AnonymousClass1());
        }

        /* JADX INFO: renamed from: iqzone.cx$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: TapJoySession.java */
        /* JADX INFO: loaded from: classes.dex */
        class AnonymousClass1 implements TJConnectListener {
            public static void safedk_TJPlacement_requestContent_6dd97a52a52bfe80be03d92bd0c800d7(TJPlacement p0) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/TJPlacement;->requestContent()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJPlacement;->requestContent()V");
                    p0.requestContent();
                    startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacement;->requestContent()V");
                }
            }

            public static void safedk_TJPlacement_setVideoListener_988e1e77b176ae97501b51719e7bd66f(TJPlacement p0, TJPlacementVideoListener p1) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/TJPlacement;->setVideoListener(Lcom/tapjoy/TJPlacementVideoListener;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJPlacement;->setVideoListener(Lcom/tapjoy/TJPlacementVideoListener;)V");
                    p0.setVideoListener(p1);
                    startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacement;->setVideoListener(Lcom/tapjoy/TJPlacementVideoListener;)V");
                }
            }

            public static TJPlacement safedk_Tapjoy_getPlacement_c154d196e3b8bf33dcdfba85a628a215(String p0, TJPlacementListener p1) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/Tapjoy;->getPlacement(Ljava/lang/String;Lcom/tapjoy/TJPlacementListener;)Lcom/tapjoy/TJPlacement;");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    return null;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/Tapjoy;->getPlacement(Ljava/lang/String;Lcom/tapjoy/TJPlacementListener;)Lcom/tapjoy/TJPlacement;");
                TJPlacement placement = Tapjoy.getPlacement(p0, p1);
                startTimeStats.stopMeasure("Lcom/tapjoy/Tapjoy;->getPlacement(Ljava/lang/String;Lcom/tapjoy/TJPlacementListener;)Lcom/tapjoy/TJPlacement;");
                return placement;
            }

            public static boolean safedk_Tapjoy_isConnected_bb354d60426ae980cf364b46e418f975() {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/Tapjoy;->isConnected()Z");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/Tapjoy;->isConnected()Z");
                boolean zIsConnected = Tapjoy.isConnected();
                startTimeStats.stopMeasure("Lcom/tapjoy/Tapjoy;->isConnected()Z");
                return zIsConnected;
            }

            public static void safedk_Tapjoy_setActivity_3821bb0b24594a7beda5c8e3e07d619b(Activity p0) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/Tapjoy;->setActivity(Landroid/app/Activity;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/Tapjoy;->setActivity(Landroid/app/Activity;)V");
                    Tapjoy.setActivity(p0);
                    startTimeStats.stopMeasure("Lcom/tapjoy/Tapjoy;->setActivity(Landroid/app/Activity;)V");
                }
            }

            AnonymousClass1() {
            }

            @Override // com.tapjoy.TJConnectListener
            public void onConnectSuccess() {
                safedk_Tapjoy_setActivity_3821bb0b24594a7beda5c8e3e07d619b(AnonymousClass2.this.a);
                if (cx.this.h) {
                    cx.this.m = true;
                    return;
                }
                TJPlacementListener placementListener = new C02521();
                cx.this.o = safedk_Tapjoy_getPlacement_c154d196e3b8bf33dcdfba85a628a215(cx.this.f, placementListener);
                safedk_TJPlacement_setVideoListener_988e1e77b176ae97501b51719e7bd66f(cx.this.o, new TJPlacementVideoListener() { // from class: iqzone.cx.2.1.2
                    public static void safedk_Tapjoy_getCurrencyBalance_1a258cfd1896b69d646b589fb96d2676(TJGetCurrencyBalanceListener p0) {
                        com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/Tapjoy;->getCurrencyBalance(Lcom/tapjoy/TJGetCurrencyBalanceListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/Tapjoy;->getCurrencyBalance(Lcom/tapjoy/TJGetCurrencyBalanceListener;)V");
                            Tapjoy.getCurrencyBalance(p0);
                            startTimeStats.stopMeasure("Lcom/tapjoy/Tapjoy;->getCurrencyBalance(Lcom/tapjoy/TJGetCurrencyBalanceListener;)V");
                        }
                    }

                    @Override // com.tapjoy.TJPlacementVideoListener
                    public void onVideoStart(TJPlacement tjPlacement) {
                        cy.a myVideoListener;
                        cx.b.debug("tapjoy onVideoStart");
                        if (cx.this.g && (myVideoListener = cx.this.l) != null) {
                            myVideoListener.a();
                        }
                    }

                    @Override // com.tapjoy.TJPlacementVideoListener
                    public void onVideoError(TJPlacement tjPlacement, String s) {
                        cy.a myVideoListener;
                        if (cx.this.g && (myVideoListener = cx.this.l) != null) {
                            myVideoListener.a(true);
                        }
                    }

                    @Override // com.tapjoy.TJPlacementVideoListener
                    public void onVideoComplete(TJPlacement tjPlacement) {
                        safedk_Tapjoy_getCurrencyBalance_1a258cfd1896b69d646b589fb96d2676(new TJGetCurrencyBalanceListener() { // from class: iqzone.cx.2.1.2.1
                            @Override // com.tapjoy.TJGetCurrencyBalanceListener
                            public void onGetCurrencyBalanceResponse(String s, int i) {
                            }

                            @Override // com.tapjoy.TJGetCurrencyBalanceListener
                            public void onGetCurrencyBalanceResponseFailure(String s) {
                            }
                        });
                        if (cx.this.g && !cx.this.a) {
                            cx.this.a = true;
                            cy.a myVideoListener = cx.this.l;
                            if (myVideoListener != null) {
                                myVideoListener.a(false);
                            }
                        }
                    }
                });
                if (safedk_Tapjoy_isConnected_bb354d60426ae980cf364b46e418f975()) {
                    safedk_TJPlacement_requestContent_6dd97a52a52bfe80be03d92bd0c800d7(cx.this.o);
                }
            }

            /* JADX INFO: renamed from: iqzone.cx$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: TapJoySession.java */
            /* JADX INFO: loaded from: classes2.dex */
            class C02521 implements TJPlacementListener {
                public static void safedk_Tapjoy_getCurrencyBalance_1a258cfd1896b69d646b589fb96d2676(TJGetCurrencyBalanceListener p0) {
                    com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/Tapjoy;->getCurrencyBalance(Lcom/tapjoy/TJGetCurrencyBalanceListener;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/Tapjoy;->getCurrencyBalance(Lcom/tapjoy/TJGetCurrencyBalanceListener;)V");
                        Tapjoy.getCurrencyBalance(p0);
                        startTimeStats.stopMeasure("Lcom/tapjoy/Tapjoy;->getCurrencyBalance(Lcom/tapjoy/TJGetCurrencyBalanceListener;)V");
                    }
                }

                C02521() {
                }

                @Override // com.tapjoy.TJPlacementListener
                public void onRequestSuccess(TJPlacement tjPlacement) {
                }

                @Override // com.tapjoy.TJPlacementListener
                public void onRequestFailure(TJPlacement tjPlacement, TJError tjError) {
                    cx.this.m = true;
                }

                @Override // com.tapjoy.TJPlacementListener
                public void onContentReady(TJPlacement tjPlacement) {
                }

                @Override // com.tapjoy.TJPlacementListener
                public void onContentShow(TJPlacement tjPlacement) {
                    cx.b.debug("tapjoy onContentShow");
                }

                @Override // com.tapjoy.TJPlacementListener
                public void onContentDismiss(TJPlacement tjPlacement) {
                    safedk_Tapjoy_getCurrencyBalance_1a258cfd1896b69d646b589fb96d2676(new TJGetCurrencyBalanceListener() { // from class: iqzone.cx.2.1.1.1
                        @Override // com.tapjoy.TJGetCurrencyBalanceListener
                        public void onGetCurrencyBalanceResponse(String s, int i) {
                            final cy.a myVideoListener = cx.this.l;
                            if (myVideoListener != null) {
                                myVideoListener.b();
                                AnonymousClass2.this.b.postDelayed(new Runnable() { // from class: iqzone.cx.2.1.1.1.1
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (cx.this.g && !cx.this.a) {
                                            myVideoListener.a(true);
                                        }
                                    }
                                }, 1000L);
                            }
                        }

                        @Override // com.tapjoy.TJGetCurrencyBalanceListener
                        public void onGetCurrencyBalanceResponseFailure(String s) {
                            final cy.a myVideoListener = cx.this.l;
                            if (myVideoListener != null) {
                                myVideoListener.b();
                                AnonymousClass2.this.b.postDelayed(new Runnable() { // from class: iqzone.cx.2.1.1.1.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (cx.this.g && !cx.this.a) {
                                            myVideoListener.a(true);
                                        }
                                    }
                                }, 1000L);
                            }
                        }
                    });
                }

                @Override // com.tapjoy.TJPlacementListener
                public void onPurchaseRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s) {
                }

                @Override // com.tapjoy.TJPlacementListener
                public void onRewardRequest(TJPlacement tjPlacement, TJActionRequest tjActionRequest, String s, int i) {
                }
            }

            @Override // com.tapjoy.TJConnectListener
            public void onConnectFailure() {
                cx.this.m = true;
            }
        }
    }

    public boolean a() {
        return this.o != null && (safedk_TJPlacement_isContentReady_3241cdcadb2e677dbdbdc926545162ca(this.o) || safedk_TJPlacement_isContentAvailable_e57a119cea0a8b80d0896101631bff74(this.o));
    }

    public boolean b() {
        return this.m;
    }

    public void a(cy.a videoListener) {
        this.l = videoListener;
    }

    public void b(final Activity activity) {
        final nf watch = new nf();
        watch.a();
        Runnable checkAndShowRunnable = new Runnable() { // from class: iqzone.cx.3
            public static boolean safedk_TJPlacement_isContentAvailable_e57a119cea0a8b80d0896101631bff74(TJPlacement p0) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/TJPlacement;->isContentAvailable()Z");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJPlacement;->isContentAvailable()Z");
                boolean zIsContentAvailable = p0.isContentAvailable();
                startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacement;->isContentAvailable()Z");
                return zIsContentAvailable;
            }

            public static boolean safedk_TJPlacement_isContentReady_3241cdcadb2e677dbdbdc926545162ca(TJPlacement p0) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/TJPlacement;->isContentReady()Z");
                if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    return false;
                }
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJPlacement;->isContentReady()Z");
                boolean zIsContentReady = p0.isContentReady();
                startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacement;->isContentReady()Z");
                return zIsContentReady;
            }

            public static void safedk_TJPlacement_showContent_a49f07e9d6a483b40d6171ab0f9e7353(TJPlacement p0) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/TJPlacement;->showContent()V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/TJPlacement;->showContent()V");
                    p0.showContent();
                    startTimeStats.stopMeasure("Lcom/tapjoy/TJPlacement;->showContent()V");
                }
            }

            public static void safedk_Tapjoy_setEarnedCurrencyListener_59463c3dd2e74067dadab69fade0a443(TJEarnedCurrencyListener p0) {
                com.safedk.android.utils.Logger.d("TapJoy|SafeDK: Call> Lcom/tapjoy/Tapjoy;->setEarnedCurrencyListener(Lcom/tapjoy/TJEarnedCurrencyListener;)V");
                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/Tapjoy;->setEarnedCurrencyListener(Lcom/tapjoy/TJEarnedCurrencyListener;)V");
                    Tapjoy.setEarnedCurrencyListener(p0);
                    startTimeStats.stopMeasure("Lcom/tapjoy/Tapjoy;->setEarnedCurrencyListener(Lcom/tapjoy/TJEarnedCurrencyListener;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (watch.c() <= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS) {
                    if (!safedk_TJPlacement_isContentAvailable_e57a119cea0a8b80d0896101631bff74(cx.this.o) && !safedk_TJPlacement_isContentReady_3241cdcadb2e677dbdbdc926545162ca(cx.this.o)) {
                        cx.this.j.postDelayed(this, 500L);
                        return;
                    } else {
                        safedk_Tapjoy_setEarnedCurrencyListener_59463c3dd2e74067dadab69fade0a443(new TJEarnedCurrencyListener() { // from class: iqzone.cx.3.1
                            @Override // com.tapjoy.TJEarnedCurrencyListener
                            public void onEarnedCurrency(String currencyName, int amount) {
                                if (cx.this.g && !cx.this.a) {
                                    cx.this.a = true;
                                    cy.a myVideoListener = cx.this.l;
                                    if (myVideoListener != null) {
                                        myVideoListener.a(false);
                                    }
                                }
                            }
                        });
                        safedk_TJPlacement_showContent_a49f07e9d6a483b40d6171ab0f9e7353(cx.this.o);
                        return;
                    }
                }
                activity.finish();
            }
        };
        this.j.post(checkAndShowRunnable);
    }
}
