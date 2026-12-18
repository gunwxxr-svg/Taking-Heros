package com.soomla.traceback.integrations.smaato;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AlertBannerStateListener;
import com.smaato.soma.BannerView;
import com.smaato.soma.BaseView;
import com.smaato.soma.FullScreenBanner;
import com.smaato.soma.internal.ReceivedBanner;
import com.smaato.soma.internal.views.CustomWebView;
import com.smaato.soma.toaster.ToasterLayout;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class b extends a {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2417;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char[] f2418;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static long f2419;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static final String f2420 = null;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2421;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/b;-><clinit>()V");
            safedk_b_clinit_124175906545451f89ebdfaaa2efea11();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/b;-><clinit>()V");
        }
    }

    public static String safedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e(ReceivedBanner p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/ReceivedBanner;->getRichMediaData()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/ReceivedBanner;->getRichMediaData()Ljava/lang/String;");
        String richMediaData = p0.getRichMediaData();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/ReceivedBanner;->getRichMediaData()Ljava/lang/String;");
        return richMediaData;
    }

    b(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2421 + 95;
        f2417 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().setupViewListeners(m1880());
        int i2 = f2417 + 69;
        f2421 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1877(1, (char) 0, 0).intern()).append(m1877(12, (char) 3250, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.smaato.b.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                b.m1878(b.this, jSONObject, (CustomWebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1877(1, (char) 0, 0).intern()).append(m1877(12, (char) 3250, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.smaato.b.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                b.m1881(b.this, jSONObject, (CustomWebView) getParam(0, objArr));
            }
        });
        int i = f2417 + 55;
        f2421 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                int i2 = 5 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2421 + 29;
        f2417 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                getAgent().removeViewListeners(m1880());
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                getAgent().removeViewListeners(m1880());
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static JSONObject m1880() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1877(15, (char) 0, 13).intern(), BaseView.class.getName());
            jSONObject.put(m1877(13, (char) 17083, 28).intern(), f2420);
            jSONObject.put(m1877(14, (char) 31133, 41).intern(), m1877(12, (char) 3250, 1).intern());
            jSONObject.put(m1877(16, (char) 0, 55).intern(), true);
            int i = f2421 + 111;
            f2417 = i % 128;
            if (i % 2 != 0) {
            }
        } catch (JSONException e2) {
            LogUtils.LogError(m1877(27, (char) 59105, 71).intern(), m1877(27, (char) 0, 98).intern(), e2);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.smaato.soma.FullScreenBanner] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private FullScreenBanner m1879(FullScreenBanner.FullScreenView fullScreenView) {
        FullScreenBanner fullScreenBanner;
        ?? r1 = 0;
        int i = f2417 + 91;
        f2421 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    fullScreenBanner = (FullScreenBanner) getAgent().getFirstFieldOfType((Class) fullScreenView.getClass(), FullScreenBanner.class).get(fullScreenView);
                    break;
                default:
                    fullScreenBanner = (FullScreenBanner) getAgent().getFirstFieldOfType((Class) fullScreenView.getClass(), FullScreenBanner.class).get(fullScreenView);
                    Object obj = null;
                    super.hashCode();
                    break;
            }
            int i2 = f2421 + 71;
            f2417 = i2 % 128;
            r1 = i2 % 2;
            switch (r1 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    return fullScreenBanner;
                default:
                    int i3 = 28 / 0;
                    return fullScreenBanner;
            }
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m1877(27, (char) 59105, 71).intern(), m1877(51, (char) 42999, TsExtractor.TS_STREAM_TYPE_HDMV_DTS).intern(), getConnector().getConnectorDisplayName(), e2);
            return r1;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class e implements AlertBannerStateListener {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private AlertBannerStateListener f2429;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private WeakReference<CustomWebView> f2431;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private JSONObject f2432;

        public static void safedk_AlertBannerStateListener_onWillCancelAlert_6b6fab106ce0b416da5f1d7e24457393(AlertBannerStateListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AlertBannerStateListener;->onWillCancelAlert()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AlertBannerStateListener;->onWillCancelAlert()V");
                p0.onWillCancelAlert();
                startTimeStats.stopMeasure("Lcom/smaato/soma/AlertBannerStateListener;->onWillCancelAlert()V");
            }
        }

        public static void safedk_AlertBannerStateListener_onWillLeaveActivity_007bcd44c963dd1c1da893bf3c3a1fbf(AlertBannerStateListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AlertBannerStateListener;->onWillLeaveActivity()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AlertBannerStateListener;->onWillLeaveActivity()V");
                p0.onWillLeaveActivity();
                startTimeStats.stopMeasure("Lcom/smaato/soma/AlertBannerStateListener;->onWillLeaveActivity()V");
            }
        }

        public static void safedk_AlertBannerStateListener_onWillShowBanner_ac3612c4d4f88336f40e29c252ac48da(AlertBannerStateListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/AlertBannerStateListener;->onWillShowBanner()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AlertBannerStateListener;->onWillShowBanner()V");
                p0.onWillShowBanner();
                startTimeStats.stopMeasure("Lcom/smaato/soma/AlertBannerStateListener;->onWillShowBanner()V");
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        public final CustomWebView m1883() {
            return this.f2431.get();
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public final JSONObject m1882() {
            return this.f2432;
        }

        e(AlertBannerStateListener alertBannerStateListener, JSONObject jSONObject, CustomWebView customWebView) {
            this.f2429 = alertBannerStateListener;
            this.f2431 = new WeakReference<>(customWebView);
            this.f2432 = jSONObject;
        }

        @Override // com.smaato.soma.AlertBannerStateListener
        public void onWillLeaveActivity() {
            if (this.f2429 != null) {
                safedk_AlertBannerStateListener_onWillLeaveActivity_007bcd44c963dd1c1da893bf3c3a1fbf(this.f2429);
            }
        }

        @Override // com.smaato.soma.AlertBannerStateListener
        public void onWillCancelAlert() {
            if (this.f2429 != null) {
                safedk_AlertBannerStateListener_onWillCancelAlert_6b6fab106ce0b416da5f1d7e24457393(this.f2429);
            }
        }

        @Override // com.smaato.soma.AlertBannerStateListener
        public void onWillShowBanner() {
            if (this.f2429 != null) {
                safedk_AlertBannerStateListener_onWillShowBanner_ac3612c4d4f88336f40e29c252ac48da(this.f2429);
            }
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1878(b bVar, final JSONObject jSONObject, final CustomWebView customWebView) {
        BaseView baseView;
        boolean z = false;
        if (bVar.m1868(customWebView)) {
            int i = f2421 + 111;
            f2417 = i % 128;
            if (i % 2 != 0) {
            }
            BaseView baseView2 = bVar.m1869(customWebView);
            if (!(baseView2 instanceof BannerView) && !(baseView2 instanceof ToasterLayout)) {
                int i2 = f2417 + 3;
                f2421 = i2 % 128;
                switch (i2 % 2 == 0 ? 'Y' : (char) 27) {
                    case 'Y':
                        boolean z2 = baseView2 instanceof FullScreenBanner.FullScreenView;
                        Object[] objArr = null;
                        int length = objArr.length;
                        switch (z2 ? (char) 0 : (char) 1) {
                            case 0:
                                z = true;
                                break;
                        }
                        break;
                    default:
                        switch (baseView2 instanceof FullScreenBanner.FullScreenView ? (char) 0 : (char) 1) {
                            case 1:
                                break;
                            default:
                                z = true;
                                break;
                        }
                        break;
                }
            } else {
                z = true;
            }
            if (z) {
                ReceivedBanner receivedBanner = bVar.m1872(customWebView);
                if (receivedBanner != null) {
                    int i3 = f2421 + 15;
                    f2417 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    bVar.getAgent().copyJSONEntries(jSONObject, bVar.m1867(receivedBanner));
                    bVar.getAgent().copyJSONEntries(jSONObject, bVar.m1871(safedk_ReceivedBanner_getRichMediaData_a821af8468e500a779804c407aea0c3e(receivedBanner), m1877(5, (char) 45397, 125).intern()));
                }
                switch (customWebView != null ? (char) 4 : ']') {
                    case ']':
                        break;
                    default:
                        int i4 = f2421 + 97;
                        f2417 = i4 % 128;
                        if (i4 % 2 != 0) {
                        }
                        if (customWebView.getParent() instanceof FullScreenBanner.FullScreenView) {
                            int i5 = f2417 + 5;
                            f2421 = i5 % 128;
                            if (i5 % 2 == 0) {
                            }
                            FullScreenBanner.FullScreenView fullScreenView = (FullScreenBanner.FullScreenView) customWebView.getParent();
                            if (fullScreenView != null) {
                                bVar.postOnMainThread(new a.AnonymousClass2(fullScreenView, jSONObject, customWebView));
                                int i6 = f2421 + 33;
                                f2417 = i6 % 128;
                                if (i6 % 2 != 0) {
                                }
                            }
                            final FullScreenBanner fullScreenBannerM1879 = bVar.m1879(fullScreenView);
                            if (fullScreenBannerM1879 != null) {
                                bVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.smaato.b.2
                                    public static AlertBannerStateListener safedk_FullScreenBanner_getAlertBannerStateListener_ec946abc2c6ea0452e6dcbb185ac77ca(FullScreenBanner p0) {
                                        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/FullScreenBanner;->getAlertBannerStateListener()Lcom/smaato/soma/AlertBannerStateListener;");
                                        if (!DexBridge.isSDKEnabled("com.smaato")) {
                                            return null;
                                        }
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/FullScreenBanner;->getAlertBannerStateListener()Lcom/smaato/soma/AlertBannerStateListener;");
                                        AlertBannerStateListener alertBannerStateListener = p0.getAlertBannerStateListener();
                                        startTimeStats.stopMeasure("Lcom/smaato/soma/FullScreenBanner;->getAlertBannerStateListener()Lcom/smaato/soma/AlertBannerStateListener;");
                                        return alertBannerStateListener;
                                    }

                                    public static void safedk_FullScreenBanner_setAlertBannerStateListener_c3286c1254f1d30446eb07ff25015384(FullScreenBanner p0, AlertBannerStateListener p1) {
                                        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/FullScreenBanner;->setAlertBannerStateListener(Lcom/smaato/soma/AlertBannerStateListener;)V");
                                        if (DexBridge.isSDKEnabled("com.smaato")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/FullScreenBanner;->setAlertBannerStateListener(Lcom/smaato/soma/AlertBannerStateListener;)V");
                                            p0.setAlertBannerStateListener(p1);
                                            startTimeStats.stopMeasure("Lcom/smaato/soma/FullScreenBanner;->setAlertBannerStateListener(Lcom/smaato/soma/AlertBannerStateListener;)V");
                                        }
                                    }

                                    @Override // com.soomla.traceback.i.w
                                    public final void safeRun() {
                                        AlertBannerStateListener alertBannerStateListenerSafedk_FullScreenBanner_getAlertBannerStateListener_ec946abc2c6ea0452e6dcbb185ac77ca = safedk_FullScreenBanner_getAlertBannerStateListener_ec946abc2c6ea0452e6dcbb185ac77ca(fullScreenBannerM1879);
                                        if (!(alertBannerStateListenerSafedk_FullScreenBanner_getAlertBannerStateListener_ec946abc2c6ea0452e6dcbb185ac77ca instanceof e)) {
                                            safedk_FullScreenBanner_setAlertBannerStateListener_c3286c1254f1d30446eb07ff25015384(fullScreenBannerM1879, new e(alertBannerStateListenerSafedk_FullScreenBanner_getAlertBannerStateListener_ec946abc2c6ea0452e6dcbb185ac77ca, jSONObject, customWebView) { // from class: com.soomla.traceback.integrations.smaato.b.2.5
                                                {
                                                    b bVar2 = b.this;
                                                }

                                                @Override // com.soomla.traceback.integrations.smaato.b.e, com.smaato.soma.AlertBannerStateListener
                                                public final void onWillLeaveActivity() {
                                                    super.onWillLeaveActivity();
                                                    CustomWebView customWebView2 = m1883();
                                                    if (customWebView2 != null && b.this.m1868(customWebView2)) {
                                                        b.this.m1870(m1882(), Advertising.AdType.BANNER, customWebView2);
                                                    }
                                                }
                                            });
                                        }
                                    }
                                });
                            }
                        } else if ((customWebView.getParent() instanceof BaseView) && (baseView = bVar.m1869(customWebView)) != null) {
                            bVar.postOnMainThread(new a.AnonymousClass2(baseView, jSONObject, customWebView));
                        }
                        break;
                }
                bVar.m1874(bVar.EVENT_AD_DISPLAYED, jSONObject, Advertising.AdType.BANNER, customWebView);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1881(b bVar, JSONObject jSONObject, CustomWebView customWebView) {
        boolean z;
        int i;
        switch (bVar.m1868(customWebView) ? (char) 0 : (char) 1) {
            case 0:
                BaseView baseView = bVar.m1869(customWebView);
                if ((baseView instanceof BannerView) || (baseView instanceof ToasterLayout)) {
                    z = true;
                } else {
                    int i2 = f2417 + 17;
                    f2421 = i2 % 128;
                    if (i2 % 2 == 0) {
                        boolean z2 = baseView instanceof FullScreenBanner.FullScreenView;
                        Object obj = null;
                        super.hashCode();
                        switch (z2 ? (char) 0 : (char) 1) {
                            case 1:
                                i = f2417 + 79;
                                f2421 = i % 128;
                                if (i % 2 == 0) {
                                }
                                z = false;
                                break;
                            default:
                                z = true;
                                break;
                        }
                    } else if (baseView instanceof FullScreenBanner.FullScreenView) {
                        z = true;
                    } else {
                        i = f2417 + 79;
                        f2421 = i % 128;
                        if (i % 2 == 0) {
                        }
                        z = false;
                    }
                }
                switch (z ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        bVar.getAgent().copyJSONEntries(jSONObject, bVar.m1867(bVar.m1872(customWebView)));
                        bVar.m1874(bVar.EVENT_CLICK_EXTRA, jSONObject, Advertising.AdType.BANNER, customWebView);
                        break;
                }
                break;
        }
        int i3 = f2417 + 85;
        f2421 = i3 % 128;
        if (i3 % 2 == 0) {
        }
    }

    static void safedk_b_clinit_124175906545451f89ebdfaaa2efea11() {
        f2417 = 0;
        f2421 = 1;
        f2419 = -3536060685456516861L;
        f2418 = new char[]{':', 3297, 54748, 48853, 34778, 26826, 12754, 6882, 58310, 50372, 44487, 30409, 24545, 'a', 55655, 45648, 35680, 25705, 15736, 5713, 61305, 51321, 41320, 31341, 21359, 11333, 1354, 56911, 17114, 39900, 61675, 51675, 9938, 32707, 21753, 44495, 35520, 58315, 14532, 4605, 28410, 31220, 41200, 52207, 62193, 7670, 17632, 28654, 38652, 45548, 55529, 1005, 10999, 21980, 31939, 'u', 55664, 45667, 35678, 25705, 15725, 5700, 61308, 51325, 41324, 31325, 21325, 11341, 1346, 56900, 46937, 59058, 16301, 21672, 28069, 33441, 56239, 61651, 2471, 11924, 18331, 40094, 46516, 51882, 58244, 14506, 20898, 30399, 36791, 42149, 64916, 4788, 11181, 16599, 39361, 48839, 55247, 60637, 'E', 55665, 45684, 35686, 25726, 15663, 5745, 61287, 51325, 41338, 31338, 21320, 11338, 1344, 56842, 46942, 36949, 26951, 16963, 6985, 62492, 52559, 42531, 32567, 22569, 12582, 2621, 45349, 26660, 826, 14911, 54588, 42930, 32390, 5507, 11409, 50057, 39640, 45442, 18567, 28571, 1688, 56704, 62648, 35764, 41712, 31163, 4271, 14251, 52904, 58802, 48301, 21433, 27309, 464, 55516, 65439, 38622, 44504, 17608, 7117, 12997, 51679, 57482, 34801, 24294, 30206, 3315, 9147, 64239, 37344, 43232, 20473, 26341, 15852, 54273, 60243, 33280, 22812, 28680, 5890, 11786, 50453};
        f2420 = BaseView.class.getPackage().getName();
        int i = f2421 + 103;
        f2417 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                int i2 = 38 / 0;
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1877(int i, char c, int i2) {
        int i3 = f2417 + 87;
        f2421 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i];
        int i4 = 0;
        while (true) {
            switch (i4 < i ? '`' : '\r') {
                case '\r':
                    break;
                default:
                    int i5 = f2417 + 71;
                    f2421 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    cArr[i4] = (char) ((((long) f2418[i2 + i4]) ^ (((long) i4) * f2419)) ^ ((long) c));
                    i4++;
                    break;
            }
            return new String(cArr);
        }
    }
}
