package iqzone;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.yume.android.sdk.YuMeAdBlockType;
import com.yume.android.sdk.YuMeAdEvent;
import com.yume.android.sdk.YuMeAdParams;
import com.yume.android.sdk.YuMeAdStatus;
import com.yume.android.sdk.YuMeAdViewInfo;
import com.yume.android.sdk.YuMeAppInterface;
import com.yume.android.sdk.YuMeException;
import com.yume.android.sdk.YuMeSDKInterfaceImpl;
import com.yume.android.sdk.YuMeSdkUsageMode;
import com.yume.android.sdk.YuMeStorageMode;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: iqzone.do, reason: invalid class name */
/* JADX INFO: compiled from: YuMeSession.java */
/* JADX INFO: loaded from: classes3.dex */
public class Cdo {
    private static final Logger a = null;
    private final String b;
    private final Context c;
    private final String d;
    private final YuMeSDKInterfaceImpl e;
    private final kw<Void, Void> f;
    private Activity g;
    private boolean h;
    private boolean i;
    private boolean j;
    private dp.a k = new dp.a() { // from class: iqzone.do.1
        @Override // iqzone.dp.a
        public void a(boolean skipped) {
        }

        @Override // iqzone.dp.a
        public void a() {
        }

        @Override // iqzone.dp.a
        public void b() {
        }
    };

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/do;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/do;-><clinit>()V");
            safedk_do_clinit_10cfa4076f983a25e107055208588012();
            startTimeStats.stopMeasure("Liqzone/do;-><clinit>()V");
        }
    }

    static void safedk_do_clinit_10cfa4076f983a25e107055208588012() {
        a = LoggerFactory.getLogger(Cdo.class);
    }

    public Cdo(final Context context, String configID, String adServerID, final kw<Void, Void> initFailedCallback) throws dk, dj, YuMeException {
        this.c = context;
        this.f = initFailedCallback;
        this.b = configID;
        this.d = adServerID;
        if (Build.VERSION.SDK_INT >= 16) {
            a.debug("Android API Level >= 16.");
            this.e = new YuMeSDKInterfaceImpl();
            a.debug("YuMe SDK instantiated...");
            YuMeAdParams adParams1 = new YuMeAdParams();
            adParams1.adServerUrl = "http://shadow01.yumenetworks.com/";
            adParams1.domainId = this.b;
            adParams1.storageSize = 20.0f;
            adParams1.adTimeout = 8;
            adParams1.videoTimeout = 8;
            adParams1.eAdBlockType = YuMeAdBlockType.PREROLL;
            adParams1.eSdkUsageMode = YuMeSdkUsageMode.PREFETCH_MODE;
            adParams1.eStorageMode = YuMeStorageMode.INTERNAL_STORAGE;
            boolean initializedSuccess = this.e.YuMeSDK_Init(adParams1, new YuMeAppInterface() { // from class: iqzone.do.2
                public void YuMeApp_EventListener(YuMeAdBlockType adBlockType, YuMeAdEvent adEvent, YuMeAdStatus adStatus) {
                    Cdo.a.debug("YuMeApp_EventListener: YuMeAdEvent: " + adEvent + ", YuMeAdStatus: " + adStatus + "(" + adBlockType + ")");
                    switch (AnonymousClass3.a[adEvent.ordinal()]) {
                        case 1:
                            Cdo.this.h = true;
                            try {
                                Cdo.this.e.YuMeSDK_InitAd();
                            } catch (YuMeException e) {
                                Cdo.a.debug(HttpFunctions.ERROR_PREFIX, e);
                            }
                            Cdo.a.error("INIT_SUCCESS.");
                            break;
                        case 2:
                            Cdo.this.i = true;
                            initFailedCallback.a(null);
                            Cdo.a.error("INIT_FAILED.");
                            break;
                        case 3:
                            if (Cdo.this.k != null) {
                                Cdo.this.k.b();
                            }
                            break;
                        case 4:
                            Cdo.this.j = true;
                            Cdo.a.error("AD_READY_TO_PLAY.");
                            break;
                        case 5:
                            Cdo.this.j = false;
                            if (adStatus == YuMeAdStatus.EMPTY_AD_IN_CACHE) {
                            }
                            if (adStatus == YuMeAdStatus.CACHED_AD_EXPIRED) {
                                Cdo.a.error("CACHED_AD_EXPIRED.");
                            } else {
                                Cdo.a.error("AD_NOT_READY.");
                            }
                            break;
                        case 6:
                            Cdo.this.j = false;
                            Cdo.a.error("AD_PLAYING.");
                            if (Cdo.this.k != null) {
                                Cdo.this.k.a();
                            }
                            break;
                        case 7:
                            Cdo.this.j = false;
                            Cdo.a.error("AD_COMPLETED.");
                            Cdo.this.k.a(false);
                            break;
                        case 8:
                            Cdo.this.j = false;
                            Cdo.a.error("AD_STOPPED.");
                            Cdo.this.k.a(true);
                            break;
                    }
                }

                public Context YuMeApp_GetApplicationContext() {
                    return context;
                }

                public Context YuMeApp_GetActivityContext() {
                    return Cdo.this.g;
                }

                public YuMeAdViewInfo YuMeApp_GetAdViewInfo() {
                    if (context == null) {
                        return null;
                    }
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    Display display = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
                    display.getMetrics(displayMetrics);
                    YuMeAdViewInfo adViewInfo = new YuMeAdViewInfo();
                    adViewInfo.width = displayMetrics.widthPixels;
                    adViewInfo.height = displayMetrics.heightPixels;
                    adViewInfo.left = 0;
                    adViewInfo.top = 0;
                    adViewInfo.statusBarAndTitleBarHeight = 0;
                    return adViewInfo;
                }

                public String YuMeApp_GetUpdatedQSParams() {
                    return null;
                }
            });
            if (!initializedSuccess) {
                throw new dj();
            }
            return;
        }
        a.debug("Android API Level < 16. Hence, not instantiating YuMe SDK, BSP and Player.");
        throw new dk();
    }

    /* JADX INFO: renamed from: iqzone.do$3, reason: invalid class name */
    /* JADX INFO: compiled from: YuMeSession.java */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/do$3;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/do$3;-><clinit>()V");
                safedk_do$3_clinit_411c35605233410afc69bae5a829fd19();
                startTimeStats.stopMeasure("Liqzone/do$3;-><clinit>()V");
            }
        }

        static void safedk_do$3_clinit_411c35605233410afc69bae5a829fd19() {
            a = new int[YuMeAdEvent.values().length];
            try {
                a[YuMeAdEvent.INIT_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[YuMeAdEvent.INIT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[YuMeAdEvent.AD_CLICKED.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[YuMeAdEvent.AD_READY_TO_PLAY.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[YuMeAdEvent.AD_NOT_READY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[YuMeAdEvent.AD_PLAYING.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[YuMeAdEvent.AD_COMPLETED.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[YuMeAdEvent.AD_STOPPED.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    public void a(Activity activity) {
        this.g = activity;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.yume.android.sdk.YuMeException */
    public void a() throws YuMeException {
        try {
            d();
        } catch (YuMeException e) {
            a.error(HttpFunctions.ERROR_PREFIX, e);
        }
    }

    private void d() throws YuMeException {
        this.e.YuMeSDK_StopAd();
    }

    public boolean a(boolean realEvent) throws YuMeException {
        if (!realEvent && !this.j) {
            a.debug("Init failed i think " + this.i + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.h + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.j + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + realEvent);
            return false;
        }
        boolean bRetVal = this.e.YuMeSDK_IsAdAvailable();
        if (!bRetVal) {
            a.error("YuMeSDK_IsAdAvailable(): No Prefetched Ad Present.");
        } else {
            a.debug("was available");
        }
        return bRetVal;
    }

    public void a(FrameLayout frame) throws YuMeException {
        this.e.YuMeSDK_ShowAd(frame);
    }

    public void a(dp.a videoListener) {
        this.k = videoListener;
    }

    public void b() throws YuMeException {
        if (this.k != null) {
            this.k.a(true);
        }
        this.e.YuMeSDK_StopAd();
    }
}
