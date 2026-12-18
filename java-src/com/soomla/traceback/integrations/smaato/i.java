package com.soomla.traceback.integrations.smaato;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.internal.vast.VASTAd;
import com.smaato.soma.interstitial.InterstitialAdListener;
import com.smaato.soma.video.RewardedVideoListener;
import com.smaato.soma.video.VASTAdActivity;
import com.smaato.soma.video.VASTAdListener;
import com.smaato.soma.video.VASTView;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class i extends com.soomla.traceback.integrations.smaato.a {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2443;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f2444;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2445;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static long f2446;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Advertising.AdType f2447;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/i;-><clinit>()V");
            safedk_i_clinit_901f5bcf8197db020ee9365734f67143();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/i;-><clinit>()V");
        }
    }

    public static String safedk_VASTAd_getVideoClickThrough_9cfd7105c13390aa5f2b57c0bbf128c8(VASTAd p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/internal/vast/VASTAd;->getVideoClickThrough()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/vast/VASTAd;->getVideoClickThrough()Ljava/lang/String;");
        String videoClickThrough = p0.getVideoClickThrough();
        startTimeStats.stopMeasure("Lcom/smaato/soma/internal/vast/VASTAd;->getVideoClickThrough()Ljava/lang/String;");
        return videoClickThrough;
    }

    public static VASTAd safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb(VASTView p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        VASTAd vastAd = p0.getVastAd();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getVastAd()Lcom/smaato/soma/internal/vast/VASTAd;");
        return vastAd;
    }

    public static boolean safedk_VASTView_isRewardedVideo_a49741e8eae20f5e741a9692802e1a1c(VASTView p0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->isRewardedVideo()Z");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->isRewardedVideo()Z");
        boolean zIsRewardedVideo = p0.isRewardedVideo();
        startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->isRewardedVideo()Z");
        return zIsRewardedVideo;
    }

    static void safedk_i_clinit_901f5bcf8197db020ee9365734f67143() {
        f2443 = 0;
        f2445 = 1;
        f2446 = -4287367315877096291L;
        f2444 = new char[]{10094, 47598, 11597, 37094, 1035, 60349, 24259, 49733, 43423, 7473, 32861, 30704, 'a', 38137, 10619, 48564, 20992, 59256, 31704, 4130, 42140, 14844, 52844, 25310, 63281, 35740, 54890, 17136, 65357, 27569, 33808, 12640, 44492, 50748, 29314, 61417, 6223, 46327, 8506, 23939, 'u', 38126, 10591, 48512, 21009, 59251, 31736, 4130, 42125, 14834, 52833, 25299, 63285, 35740, 8440, 46407, 'S', 38098, 10613, 48538, 21048, 59216, 31630, 4120, 42117, 14820, 52803, 25291, 63283, 35759, 8447, 46423, 18869, 56834, 29510, 1998, 39991, 12437, 50459, 23157, 61149, 33575, 'E', 38127, 10568, 48568, 20998, 59185, 31693, 4153, 42125, 14820, 52822, 25302, 63282, 35742, 8374, 46400, 18869, 56857, 29567, 2007, 40036, 12433, 50463, 23145, 61145, 33592, 6017, 52483, 23001, 58482, 28802, 40810, 18795, 13297, 42833, 6909, 36381, 17931, 53921, 28422, 64502, 5192, 41343, 15746, 22124, 58050, 32747, 34826, 9347, 45437, 52698, 26360, 62251, 4063, 39024, 13584, 16831, 55907, 30410, 33607, 'c', 38130, 10583, 48633, 20999, 59260, 31695, 4138, 42140, 14826, 52748, 25292, 63283, 35732, 8439, 46365, 'E', 38127, 10568, 48568, 20998, 59185, 31693, 4153, 42125, 14820, 52822, 25302, 63282, 35742, 8374, 46426, 18877, 56861, 29482, 2018, 39996, 12437, 50444, 23162, 'E', 38127, 10568, 48568, 20998, 59185, 31689, 4142, 42140, 14833, 52811, 25297, 63291, 35801, 8384, 46418, 18851, 56857, 29564, 1998, 39969, 12438, 50526, 23165, 61130, 33594, 6047, 44207, 16762, 54664, 27189, 65367, 37857, 10329, 48283, 20756, 58976, 31448, 3896, 41858, 14588, 52572};
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ Advertising.AdType m1894(i iVar) {
        int i = f2445 + 45;
        f2443 = i % 128;
        if (i % 2 != 0) {
        }
        Advertising.AdType adType = iVar.f2447;
        int i2 = f2443 + 93;
        f2445 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 31 : '@') {
            case 31:
                int i3 = 37 / 0;
            default:
                return adType;
        }
    }

    i(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2443 + 71;
        f2445 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupActivityListener(m1895());
        int i2 = f2445 + 121;
        f2443 = i2 % 128;
        switch (i2 % 2 != 0 ? '4' : '^') {
            case '4':
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1899(1, (char) 10068, 0).intern()).append(m1899(11, (char) 47549, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.smaato.i.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                i.this.m1901(jSONObject, (VASTAdActivity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1899(1, (char) 10068, 0).intern()).append(m1899(11, (char) 47549, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.smaato.i.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                i.this.m1900(jSONObject, (VASTAdActivity) getParam(2, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1899(1, (char) 10068, 0).intern()).append(m1899(11, (char) 47549, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.smaato.i.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                i.this.m1902(jSONObject, (VASTAdActivity) getParam(1, objArr));
            }
        });
        int i = f2445 + 77;
        f2443 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                int i2 = 7 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2443 + 59;
        f2445 = i % 128;
        switch (i % 2 == 0 ? (char) 4 : (char) 29) {
            case 29:
                getAgent().removeActivityListener(m1895());
                break;
            default:
                getAgent().removeActivityListener(m1895());
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f2443 + 67;
        f2445 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static JSONObject m1895() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1899(14, (char) 0, 12).intern(), VASTAdActivity.class.getName());
            jSONObject.put(m1899(14, (char) 54787, 26).intern(), m1899(11, (char) 47549, 1).intern());
            jSONObject.put(m1899(16, (char) 0, 40).intern(), true);
        } catch (JSONException e) {
            LogUtils.LogError(m1899(26, (char) 0, 56).intern(), m1899(27, (char) 0, 82).intern(), e);
        }
        int i = f2445 + 53;
        f2443 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i2 = 16 / 0;
            case 1:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m1900(JSONObject jSONObject, VASTAdActivity vASTAdActivity) {
        int i = f2445 + 101;
        f2443 = i % 128;
        if (i % 2 != 0) {
        }
        switch (vASTAdActivity instanceof VASTAdActivity ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i2 = f2443 + 87;
                f2445 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        getAgent().copyJSONEntries(jSONObject, m1898(m1897(vASTAdActivity)));
                        break;
                    default:
                        getAgent().copyJSONEntries(jSONObject, m1898(m1897(vASTAdActivity)));
                        Object obj = null;
                        super.hashCode();
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.smaato.i$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    final class AnonymousClass1 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ VASTView f2449;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private /* synthetic */ JSONObject f2450;

        public static VASTAdListener safedk_VASTView_getVastAdListener_2b7b1b17da3c38423e8e737fe479e332(VASTView p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->getVastAdListener()Lcom/smaato/soma/video/VASTAdListener;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getVastAdListener()Lcom/smaato/soma/video/VASTAdListener;");
            VASTAdListener vastAdListener = p0.getVastAdListener();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getVastAdListener()Lcom/smaato/soma/video/VASTAdListener;");
            return vastAdListener;
        }

        public static void safedk_VASTView_setVastAdListener_392b1e6b5193f84b4c6f52dcdceb942d(VASTView p0, VASTAdListener p1) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
                p0.setVastAdListener(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
            }
        }

        AnonymousClass1(VASTView vASTView, JSONObject jSONObject) {
            this.f2449 = vASTView;
            this.f2450 = jSONObject;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            VASTAdListener vASTAdListenerM1896;
            try {
                vASTAdListenerM1896 = safedk_VASTView_getVastAdListener_2b7b1b17da3c38423e8e737fe479e332(this.f2449);
            } catch (NoSuchMethodError e) {
                vASTAdListenerM1896 = i.m1896(i.this, this.f2449);
            }
            if (!(vASTAdListenerM1896 instanceof a)) {
                safedk_VASTView_setVastAdListener_392b1e6b5193f84b4c6f52dcdceb942d(this.f2449, new a(vASTAdListenerM1896, this.f2450, this.f2449) { // from class: com.soomla.traceback.integrations.smaato.i.1.1
                    {
                        i iVar = i.this;
                    }

                    @Override // com.soomla.traceback.integrations.smaato.i.a, com.smaato.soma.interstitial.InterstitialAdListener
                    public final void onWillOpenLandingPage() {
                        super.onWillOpenLandingPage();
                        i.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.smaato.i.1.1.3

                            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                            private static int f2452;

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static int f2453;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static long f2454;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/i$1$1$3;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/i$1$1$3;-><clinit>()V");
                                    safedk_i$1$1$3_clinit_c6501b04b1cc6aa83ce017022abfa4e4();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/i$1$1$3;-><clinit>()V");
                                }
                            }

                            static void safedk_i$1$1$3_clinit_c6501b04b1cc6aa83ce017022abfa4e4() {
                                f2452 = 0;
                                f2453 = 1;
                                f2454 = 6165345334217214812L;
                            }

                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    i.this.getAgent().copyJSONEntries(jSONObject, C02291.this.f2486);
                                    jSONObject.put(i.this.EVENT_KEY_CLICK_URL, C02291.this.f2486.optString(i.this.EVENT_KEY_DESTINATION_URL, null));
                                    int i = f2453 + 15;
                                    f2452 = i % 128;
                                    if (i % 2 != 0) {
                                    }
                                } catch (JSONException e2) {
                                    LogUtils.LogError(m1903("瑌㻬琟㗿錓藤ꐳ虪夣൲휛\uebe4⺒厢\ue2ea\ud8b3ﰠꘅ\u0c72ำ솺\uf48c弧玎靜\udb07檞ꄙ據\u2e71").intern(), m1903("슐ᐽ싕ἓ梧繭炏勴\uefd7⟿ⳮ㽯顑祆ᥑజ䪥賜\uf7c3\uda82睶\ude64꓿Ꜯ↗\uf1f3").intern(), e2);
                                }
                                i iVar = i.this;
                                iVar.sendEvent(i.this.EVENT_AD_CLICKED, iVar.m1873(jSONObject, i.m1894(i.this), C02291.this.f2484.get()));
                            }

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static String m1903(String str) {
                                char[] charArray;
                                int i = 4;
                                int i2 = f2453 + 85;
                                f2452 = i2 % 128;
                                if (i2 % 2 != 0) {
                                }
                                switch (str != null ? (char) 0 : (char) 1) {
                                    case 1:
                                        charArray = str;
                                        break;
                                    default:
                                        charArray = str.toCharArray();
                                        break;
                                }
                                char[] cArrM1888 = d.m1888(f2454, charArray);
                                int i3 = f2452 + 115;
                                f2453 = i3 % 128;
                                if (i3 % 2 == 0) {
                                }
                                while (true) {
                                    switch (i < cArrM1888.length ? (char) 0 : (char) 1) {
                                        case 1:
                                            return new String(cArrM1888, 4, cArrM1888.length - 4);
                                        default:
                                            cArrM1888[i] = (char) (((long) (cArrM1888[i] ^ cArrM1888[i % 4])) ^ (((long) (i - 4)) * f2454));
                                            i++;
                                            break;
                                    }
                                }
                            }
                        });
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.smaato.i$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    final class AnonymousClass2 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ JSONObject f2456;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private /* synthetic */ VASTView f2458;

        public static RewardedVideoListener safedk_VASTView_getRewardedVideoListener_320464a7985889c55ff49e469ebe3eee(VASTView p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->getRewardedVideoListener()Lcom/smaato/soma/video/RewardedVideoListener;");
            if (!DexBridge.isSDKEnabled("com.smaato")) {
                return null;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->getRewardedVideoListener()Lcom/smaato/soma/video/RewardedVideoListener;");
            RewardedVideoListener rewardedVideoListener = p0.getRewardedVideoListener();
            startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->getRewardedVideoListener()Lcom/smaato/soma/video/RewardedVideoListener;");
            return rewardedVideoListener;
        }

        public static void safedk_VASTView_setRewardedVideoListener_b1d802496f3dc1d09a864a58122f8756(VASTView p0, RewardedVideoListener p1) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
                p0.setRewardedVideoListener(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setRewardedVideoListener(Lcom/smaato/soma/video/RewardedVideoListener;)V");
            }
        }

        public static void safedk_VASTView_setVastAdListener_392b1e6b5193f84b4c6f52dcdceb942d(VASTView p0, VASTAdListener p1) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
                p0.setVastAdListener(p1);
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTView;->setVastAdListener(Lcom/smaato/soma/video/VASTAdListener;)V");
            }
        }

        AnonymousClass2(VASTView vASTView, JSONObject jSONObject) {
            this.f2458 = vASTView;
            this.f2456 = jSONObject;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            RewardedVideoListener rewardedVideoListenerSafedk_VASTView_getRewardedVideoListener_320464a7985889c55ff49e469ebe3eee;
            try {
                rewardedVideoListenerSafedk_VASTView_getRewardedVideoListener_320464a7985889c55ff49e469ebe3eee = safedk_VASTView_getRewardedVideoListener_320464a7985889c55ff49e469ebe3eee(this.f2458);
            } catch (NoSuchMethodError e) {
                rewardedVideoListenerSafedk_VASTView_getRewardedVideoListener_320464a7985889c55ff49e469ebe3eee = (RewardedVideoListener) i.m1896(i.this, this.f2458);
            }
            if (!(rewardedVideoListenerSafedk_VASTView_getRewardedVideoListener_320464a7985889c55ff49e469ebe3eee instanceof c)) {
                c cVar = new c(rewardedVideoListenerSafedk_VASTView_getRewardedVideoListener_320464a7985889c55ff49e469ebe3eee, this.f2456, this.f2458) { // from class: com.soomla.traceback.integrations.smaato.i.2.1
                    {
                        i iVar = i.this;
                    }

                    @Override // com.soomla.traceback.integrations.smaato.i.c, com.smaato.soma.video.RewardedVideoListener
                    public final void onRewardedVideoStarted() {
                        super.onRewardedVideoStarted();
                        i.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.smaato.i.2.1.4

                            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                            private static int f2467;

                            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                            private static int f2468;

                            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                            private static boolean f2469;

                            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                            private static char[] f2470;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static boolean f2471;

                            /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                            private static int f2472;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/i$2$1$4;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/i$2$1$4;-><clinit>()V");
                                    safedk_i$2$1$4_clinit_759b90ab097db2de1645f95324f885ba();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/i$2$1$4;-><clinit>()V");
                                }
                            }

                            static void safedk_i$2$1$4_clinit_759b90ab097db2de1645f95324f885ba() {
                                f2467 = 0;
                                f2472 = 1;
                                f2470 = new char[]{270, 266, 264, 263, 252, 219, 296, 284, 303, 298, 273, 292, 287, 288, 302, 297, 301, 256, 290, 286, 295, 294, 304};
                                f2471 = true;
                                f2469 = true;
                                f2468 = 187;
                            }

                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                Object obj = null;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    i.this.getAgent().copyJSONEntries(jSONObject, AnonymousClass1.this.f2489);
                                    jSONObject.put(i.this.EVENT_KEY_CLICK_URL, AnonymousClass1.this.f2489.optString(i.this.EVENT_KEY_DESTINATION_URL, null));
                                } catch (JSONException e2) {
                                    LogUtils.LogError(m1905(null, 127, null, "\u0091\u008e\u0090\u008e\u0089\u008f\u008c\u0084\u008a\u008e\u008d\u008c\u008b\u008a\u0089\u0088\u0088\u0087\u0081\u0086\u0085\u0084\u0083\u0082\u0082\u0081").intern(), m1905(null, 127, null, "\u0095\u0091\u0097\u0086\u0096\u0094\u008c\u0095\u0094\u0086\u0093\u0090\u008c\u008d\u008d\u0088\u0086\u0091\u008a\u0091\u0091\u0092").intern(), e2);
                                }
                                i iVar = i.this;
                                iVar.sendEvent(i.this.EVENT_VIDEO_STARTED, iVar.m1873(jSONObject, i.m1894(i.this), AnonymousClass1.this.f2491.get()));
                                int i = f2472 + 51;
                                f2467 = i % 128;
                                switch (i % 2 != 0 ? '\r' : (char) 0) {
                                    case '\r':
                                        super.hashCode();
                                        break;
                                }
                            }

                            /* JADX WARN: Switch 'out' block B:22:0x005a for B:24:0x005e already processed. Defaulting to fallback option. */
                            /* JADX WARN: Switch 'out' block B:43:0x00c2 for B:45:0x00c5 already processed. Defaulting to fallback option. */
                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static String m1905(String str, int i, int[] iArr, String str2) throws UnsupportedEncodingException {
                                byte[] bytes;
                                char[] charArray;
                                int length;
                                int i2;
                                char[] cArr;
                                char[] cArr2;
                                int length2;
                                int i3 = 0;
                                if (str2 != null) {
                                    int i4 = f2472 + 55;
                                    f2467 = i4 % 128;
                                    if (i4 % 2 != 0) {
                                    }
                                    bytes = str2.getBytes("ISO-8859-1");
                                    int i5 = f2467 + 37;
                                    f2472 = i5 % 128;
                                    if (i5 % 2 == 0) {
                                    }
                                } else {
                                    bytes = str2;
                                }
                                byte[] bArr = bytes;
                                if (str != null) {
                                    int i6 = f2467 + 35;
                                    f2472 = i6 % 128;
                                    if (i6 % 2 == 0) {
                                    }
                                    charArray = str.toCharArray();
                                } else {
                                    charArray = str;
                                }
                                char[] cArr3 = charArray;
                                char[] cArr4 = f2470;
                                int i7 = f2468;
                                switch (f2471 ? (char) 0 : (char) 1) {
                                    case 1:
                                        if (!f2469) {
                                            int length3 = iArr.length;
                                            char[] cArr5 = new char[length3];
                                            int i8 = 0;
                                            while (true) {
                                                switch (i8 < length3 ? (char) 0 : (char) 1) {
                                                    case 0:
                                                        int i9 = f2467 + 57;
                                                        f2472 = i9 % 128;
                                                        if (i9 % 2 == 0) {
                                                        }
                                                        cArr5[i8] = (char) (cArr4[iArr[(length3 - 1) - i8] - i] - i7);
                                                        i8++;
                                                        break;
                                                }
                                                return new String(cArr5);
                                            }
                                        }
                                        int i10 = f2472 + 65;
                                        f2467 = i10 % 128;
                                        if (i10 % 2 != 0) {
                                            length = cArr3.length;
                                            i2 = 1;
                                            cArr = new char[length];
                                        } else {
                                            length = cArr3.length;
                                            i2 = 0;
                                            cArr = new char[length];
                                        }
                                        while (i2 < length) {
                                            cArr[i2] = (char) (cArr4[cArr3[(length - 1) - i2] - i] - i7);
                                            i2++;
                                        }
                                        return new String(cArr);
                                    default:
                                        int i11 = f2472 + 113;
                                        f2467 = i11 % 128;
                                        switch (i11 % 2 != 0 ? 'G' : '_') {
                                            case '_':
                                                int length4 = bArr.length;
                                                cArr2 = new char[length4];
                                                length2 = length4;
                                                break;
                                            default:
                                                length2 = bArr.length;
                                                cArr2 = new char[length2];
                                                i3 = 1;
                                                break;
                                        }
                                        while (true) {
                                            switch (i3 < length2 ? 'Y' : (char) 28) {
                                                case 'Y':
                                                    int i12 = f2467 + 43;
                                                    f2472 = i12 % 128;
                                                    if (i12 % 2 == 0) {
                                                    }
                                                    cArr2[i3] = (char) (cArr4[bArr[(length2 - 1) - i3] + i] - i7);
                                                    i3++;
                                                    break;
                                            }
                                            return new String(cArr2);
                                        }
                                }
                            }
                        });
                    }

                    @Override // com.soomla.traceback.integrations.smaato.i.c, com.smaato.soma.video.RewardedVideoListener
                    public final void onRewardedVideoCompleted() {
                        super.onRewardedVideoCompleted();
                        i.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.smaato.i.2.1.5

                            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                            private static char f2474;

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static char[] f2475;

                            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                            private static int f2476;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static int f2477;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/i$2$1$5;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/i$2$1$5;-><clinit>()V");
                                    safedk_i$2$1$5_clinit_664205daf55101fd8f3a35eb9c88ac9d();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/i$2$1$5;-><clinit>()V");
                                }
                            }

                            static void safedk_i$2$1$5_clinit_664205daf55101fd8f3a35eb9c88ac9d() {
                                f2476 = 0;
                                f2477 = 1;
                                f2475 = new char[]{'S', 'O', 'M', 'L', 'A', ' ', 'm', 'a', 't', 'o', 'V', 'i', 'd', 'e', 's', 'n', 'r', 'E', 'g', 'c', 'l', 'k', 'u', 'T', 'U'};
                                f2474 = (char) 5;
                            }

                            /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0040. Please report as an issue. */
                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    i.this.getAgent().copyJSONEntries(jSONObject, AnonymousClass1.this.f2489);
                                    jSONObject.put(i.this.EVENT_KEY_CLICK_URL, AnonymousClass1.this.f2489.optString(i.this.EVENT_KEY_DESTINATION_URL, null));
                                    int i = f2477 + 29;
                                    f2476 = i % 128;
                                    switch (i % 2 != 0 ? '[' : '1') {
                                    }
                                } catch (JSONException e2) {
                                    LogUtils.LogError(m1906(26, "\u0001\u0002\u0002\u0003\u0004\u0000\n\u0005\u0007\b\b\t\u0005\u000e\f\r\u000e\b\u0001\r\r\t\n\u0012\u000b\u0012", (byte) 87).intern(), m1906(22, "\u0012\u0011\u0013\u0006\u000f\u0006\f\u0011\r\f\u0010\u0013\t\u000f\u0015\n\u0010\u0018\u0007\u0014\u000f\u0015", (byte) 45).intern(), e2);
                                }
                                i iVar = i.this;
                                iVar.sendEvent(i.this.EVENT_VIDEO_COMPLETED, iVar.m1873(jSONObject, i.m1894(i.this), AnonymousClass1.this.f2491.get()));
                            }

                            /* JADX WARN: Code duplicated, block: B:28:0x0065 A[PHI: r1 r2
                              0x0065: PHI (r1v24 char) = (r1v12 char), (r1v28 char) binds: [B:42:0x00f1, B:27:0x0062] A[DONT_GENERATE, DONT_INLINE]
                              0x0065: PHI (r2v15 char) = (r2v3 char), (r2v19 char) binds: [B:42:0x00f1, B:27:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Code duplicated, block: B:30:0x0073 A[PHI: r1 r2
                              0x0073: PHI (r1v13 char) = (r1v12 char), (r1v28 char) binds: [B:42:0x00f1, B:27:0x0062] A[DONT_GENERATE, DONT_INLINE]
                              0x0073: PHI (r2v4 char) = (r2v3 char), (r2v19 char) binds: [B:42:0x00f1, B:27:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX WARN: Code duplicated, block: B:32:0x0085  */
                            /* JADX WARN: Code duplicated, block: B:35:0x00ac A[DONT_INVERT] */
                            /* JADX WARN: Code duplicated, block: B:36:0x00ae  */
                            /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static String m1906(int i, String str, byte b) {
                                char[] charArray;
                                char c;
                                char c2;
                                int iM1885;
                                int iM1886;
                                int iM1887;
                                int iM1888;
                                int i2;
                                Object obj = null;
                                Object[] objArr = 0;
                                switch (str != null ? (char) 1 : (char) 0) {
                                    case 0:
                                        charArray = str;
                                        break;
                                    default:
                                        int i3 = f2476 + 69;
                                        f2477 = i3 % 128;
                                        if (i3 % 2 != 0) {
                                            charArray = str.toCharArray();
                                        } else {
                                            charArray = str.toCharArray();
                                            int length = (objArr == true ? 1 : 0).length;
                                        }
                                        break;
                                }
                                char[] cArr = charArray;
                                char[] cArr2 = f2475;
                                char c3 = f2474;
                                char[] cArr3 = new char[i];
                                switch (i % 2 != 0 ? '\f' : ',') {
                                    case ',':
                                        break;
                                    default:
                                        i--;
                                        cArr3[i] = (char) (cArr[i] - b);
                                        break;
                                }
                                if (i > 1) {
                                    int i4 = 0;
                                    while (true) {
                                        switch (i4 < i ? (char) 31 : ':') {
                                            case 31:
                                                int i5 = f2477 + 31;
                                                f2476 = i5 % 128;
                                                if (i5 % 2 == 0) {
                                                    c = cArr[i4];
                                                    c2 = cArr[i4 + 1];
                                                    switch (c == c2 ? '\\' : 'S') {
                                                        case 'S':
                                                            iM1885 = com.soomla.traceback.integrations.smaato.c.m1885(c, c3);
                                                            iM1886 = com.soomla.traceback.integrations.smaato.c.m1886(c, c3);
                                                            iM1887 = com.soomla.traceback.integrations.smaato.c.m1885(c2, c3);
                                                            iM1888 = com.soomla.traceback.integrations.smaato.c.m1886(c2, c3);
                                                            if (iM1886 == iM1888) {
                                                                i2 = f2477 + 47;
                                                                f2476 = i2 % 128;
                                                                if (i2 % 2 != 0) {
                                                                }
                                                                int iM1884 = com.soomla.traceback.integrations.smaato.c.m1884(iM1885, c3);
                                                                int iM1889 = com.soomla.traceback.integrations.smaato.c.m1884(iM1887, c3);
                                                                int iM18810 = com.soomla.traceback.integrations.smaato.c.m1887(iM1884, iM1886, c3);
                                                                int iM18811 = com.soomla.traceback.integrations.smaato.c.m1887(iM1889, iM1888, c3);
                                                                cArr3[i4] = cArr2[iM18810];
                                                                cArr3[i4 + 1] = cArr2[iM18811];
                                                            } else if (iM1885 != iM1887) {
                                                                int iM18812 = com.soomla.traceback.integrations.smaato.c.m1887(iM1885, iM1888, c3);
                                                                int iM18813 = com.soomla.traceback.integrations.smaato.c.m1887(iM1887, iM1886, c3);
                                                                cArr3[i4] = cArr2[iM18812];
                                                                cArr3[i4 + 1] = cArr2[iM18813];
                                                            } else {
                                                                int iM18814 = com.soomla.traceback.integrations.smaato.c.m1884(iM1886, c3);
                                                                int iM18815 = com.soomla.traceback.integrations.smaato.c.m1884(iM1888, c3);
                                                                int iM18816 = com.soomla.traceback.integrations.smaato.c.m1887(iM1885, iM18814, c3);
                                                                int iM18817 = com.soomla.traceback.integrations.smaato.c.m1887(iM1887, iM18815, c3);
                                                                cArr3[i4] = cArr2[iM18816];
                                                                cArr3[i4 + 1] = cArr2[iM18817];
                                                            }
                                                            break;
                                                        default:
                                                            cArr3[i4] = (char) (c - b);
                                                            cArr3[i4 + 1] = (char) (c2 - b);
                                                            break;
                                                    }
                                                } else {
                                                    c = cArr[i4];
                                                    c2 = cArr[i4 << 1];
                                                    if (c == c2) {
                                                        cArr3[i4] = (char) (c - b);
                                                        cArr3[i4 + 1] = (char) (c2 - b);
                                                    } else {
                                                        iM1885 = com.soomla.traceback.integrations.smaato.c.m1885(c, c3);
                                                        iM1886 = com.soomla.traceback.integrations.smaato.c.m1886(c, c3);
                                                        iM1887 = com.soomla.traceback.integrations.smaato.c.m1885(c2, c3);
                                                        iM1888 = com.soomla.traceback.integrations.smaato.c.m1886(c2, c3);
                                                        if (iM1886 == iM1888) {
                                                            i2 = f2477 + 47;
                                                            f2476 = i2 % 128;
                                                            if (i2 % 2 != 0) {
                                                            }
                                                            int iM18818 = com.soomla.traceback.integrations.smaato.c.m1884(iM1885, c3);
                                                            int iM18819 = com.soomla.traceback.integrations.smaato.c.m1884(iM1887, c3);
                                                            int iM188110 = com.soomla.traceback.integrations.smaato.c.m1887(iM18818, iM1886, c3);
                                                            int iM188111 = com.soomla.traceback.integrations.smaato.c.m1887(iM18819, iM1888, c3);
                                                            cArr3[i4] = cArr2[iM188110];
                                                            cArr3[i4 + 1] = cArr2[iM188111];
                                                        } else if (iM1885 != iM1887) {
                                                            int iM188112 = com.soomla.traceback.integrations.smaato.c.m1884(iM1886, c3);
                                                            int iM188113 = com.soomla.traceback.integrations.smaato.c.m1884(iM1888, c3);
                                                            int iM188114 = com.soomla.traceback.integrations.smaato.c.m1887(iM1885, iM188112, c3);
                                                            int iM188115 = com.soomla.traceback.integrations.smaato.c.m1887(iM1887, iM188113, c3);
                                                            cArr3[i4] = cArr2[iM188114];
                                                            cArr3[i4 + 1] = cArr2[iM188115];
                                                        } else {
                                                            int iM188116 = com.soomla.traceback.integrations.smaato.c.m1887(iM1885, iM1888, c3);
                                                            int iM188117 = com.soomla.traceback.integrations.smaato.c.m1887(iM1887, iM1886, c3);
                                                            cArr3[i4] = cArr2[iM188116];
                                                            cArr3[i4 + 1] = cArr2[iM188117];
                                                        }
                                                    }
                                                }
                                                i4 += 2;
                                                break;
                                            default:
                                                break;
                                        }
                                    }
                                }
                                String str2 = new String(cArr3);
                                int i6 = f2476 + 41;
                                f2477 = i6 % 128;
                                if (i6 % 2 == 0) {
                                    super.hashCode();
                                }
                                return str2;
                            }
                        });
                    }

                    @Override // com.soomla.traceback.integrations.smaato.i.c, com.smaato.soma.interstitial.InterstitialAdListener
                    public final void onWillOpenLandingPage() {
                        super.onWillOpenLandingPage();
                        i.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.smaato.i.2.1.3

                            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                            private static int f2460;

                            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                            private static int f2461;

                            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                            private static int f2462;

                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static byte[] f2463;

                            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                            private static int f2464;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static int f2465;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/smaato/i$2$1$3;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/smaato/i$2$1$3;-><clinit>()V");
                                    safedk_i$2$1$3_clinit_374d45baa5050af0e447a25c27220ee3();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/smaato/i$2$1$3;-><clinit>()V");
                                }
                            }

                            static void safedk_i$2$1$3_clinit_374d45baa5050af0e447a25c27220ee3() {
                                f2461 = 0;
                                f2460 = 1;
                                f2465 = -757585981;
                                f2462 = 54;
                                f2463 = new byte[]{-28, -71, -93, -75, -99, -83, -74, -55, -119, -74, -83, -89, -65, -109, -89, -65, -84, -96, -58, -33, -117, -95, -85, -86, -84, -88, -32, 2, 5, 93, -67, 16, 2, 5, 17, 75, -63, 1, 13, 13, 8, 11, 73, -74, 11, 5, 8, 53};
                                f2464 = -475157882;
                            }

                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                Object obj = null;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    i.this.getAgent().copyJSONEntries(jSONObject, AnonymousClass1.this.f2489);
                                    jSONObject.put(i.this.EVENT_KEY_CLICK_URL, AnonymousClass1.this.f2489.optString(i.this.EVENT_KEY_DESTINATION_URL, null));
                                } catch (JSONException e2) {
                                    LogUtils.LogError(m1904(475157965, -55, (byte) 0, (short) 84, 757585981).intern(), m1904(475157951, -55, (byte) 0, (short) -8, 757586007).intern(), e2);
                                }
                                i iVar = i.this;
                                iVar.sendEvent(i.this.EVENT_AD_CLICKED, iVar.m1873(jSONObject, i.m1894(i.this), AnonymousClass1.this.f2491.get()));
                                int i = f2460 + 97;
                                f2461 = i % 128;
                                switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                                    case 1:
                                        break;
                                    default:
                                        super.hashCode();
                                        break;
                                }
                            }

                            /* JADX WARN: Code duplicated, block: B:20:0x0043 A[PHI: r0
                              0x0043: PHI (r0v38 int) = (r0v28 int), (r0v41 int) binds: [B:48:0x00ca, B:19:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static String m1904(int i, int i2, byte b, short s, int i3) {
                                boolean z;
                                int i4;
                                int i5;
                                int i6;
                                int i7;
                                short[] sArr = null;
                                int i8 = 0;
                                int i9 = 1;
                                StringBuilder sb = new StringBuilder();
                                int i10 = i2 + f2462;
                                if (i10 == -1) {
                                    int i11 = f2461 + 77;
                                    f2460 = i11 % 128;
                                    if (i11 % 2 == 0) {
                                    }
                                    z = true;
                                } else {
                                    z = false;
                                }
                                switch (z ? (char) 1 : (char) 0) {
                                    case 1:
                                        int i12 = f2461 + 85;
                                        f2460 = i12 % 128;
                                        if (i12 % 2 == 0) {
                                        }
                                        switch (f2463 != null ? ')' : (char) 24) {
                                            case 24:
                                                i4 = (short) (sArr[f2465 + i3] + f2462);
                                                break;
                                            default:
                                                i4 = (byte) (f2463[f2465 + i3] + f2462);
                                                break;
                                        }
                                        break;
                                    default:
                                        i4 = i10;
                                        break;
                                }
                                if (i4 > 0) {
                                    int i13 = f2460 + 61;
                                    f2461 = i13 % 128;
                                    switch (i13 % 2 != 0 ? 'W' : '.') {
                                        case 'W':
                                            i5 = ((i3 * i4) / 2) << f2465;
                                            switch (z ? (char) 1 : (char) 0) {
                                                case 1:
                                                    i7 = f2461 + 53;
                                                    f2460 = i7 % 128;
                                                    if (i7 % 2 == 0) {
                                                    }
                                                    i8 = 1;
                                                    break;
                                            }
                                            break;
                                        default:
                                            i5 = ((i3 + i4) - 2) + f2465;
                                            switch (z ? (char) 1 : (char) 0) {
                                                case 0:
                                                    break;
                                                default:
                                                    i7 = f2461 + 53;
                                                    f2460 = i7 % 128;
                                                    if (i7 % 2 == 0) {
                                                    }
                                                    i8 = 1;
                                                    break;
                                            }
                                            break;
                                    }
                                    int i14 = i5 + i8;
                                    char c = (char) (f2464 + i);
                                    sb.append(c);
                                    int i15 = i14;
                                    while (i9 < i4) {
                                        switch (f2463 != null ? (char) 22 : 'N') {
                                            case 22:
                                                i6 = i15 - 1;
                                                c = (char) (c + (((byte) (f2463[i15] + s)) ^ b));
                                                int i16 = f2461 + 1;
                                                f2460 = i16 % 128;
                                                if (i16 % 2 == 0) {
                                                }
                                                break;
                                            default:
                                                i6 = i15 - 1;
                                                c = (char) (c + (((short) (sArr[i15] + s)) ^ b));
                                                break;
                                        }
                                        sb.append(c);
                                        i9++;
                                        i15 = i6;
                                    }
                                }
                                return sb.toString();
                            }
                        });
                    }
                };
                try {
                    safedk_VASTView_setRewardedVideoListener_b1d802496f3dc1d09a864a58122f8756(this.f2458, cVar);
                } catch (NoSuchMethodError e2) {
                    safedk_VASTView_setVastAdListener_392b1e6b5193f84b4c6f52dcdceb942d(this.f2458, cVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0042 A[FALL_THROUGH, PHI: r0
      0x0042: PHI (r0v2 org.json.JSONObject) = 
      (r0v0 org.json.JSONObject)
      (r0v0 org.json.JSONObject)
      (r0v3 org.json.JSONObject)
      (r0v3 org.json.JSONObject)
      (r0v0 org.json.JSONObject)
     binds: [B:16:0x0043, B:19:0x0047, B:13:0x003a, B:14:0x003e, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0065  */
    /* JADX WARN: Code duplicated, block: B:9:0x0019 A[Catch: JSONException -> 0x0046, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0046, blocks: (B:7:0x0014, B:9:0x0019), top: B:23:0x0014 }] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1898(VASTView vASTView) {
        int i;
        char c2;
        JSONObject jSONObjectPut = null;
        int i2 = f2443 + 71;
        f2445 = i2 % 128;
        switch (i2 % 2 == 0 ? '?' : (char) 17) {
            case 17:
                if (vASTView != null) {
                    jSONObjectPut = new JSONObject().put(this.EVENT_KEY_DESTINATION_URL, safedk_VASTAd_getVideoClickThrough_9cfd7105c13390aa5f2b57c0bbf128c8(safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb(vASTView)));
                    i = f2443 + 87;
                    f2445 = i % 128;
                    if (i % 2 == 0) {
                        c2 = 19;
                    } else {
                        c2 = '1';
                    }
                    switch (c2) {
                        default:
                            int i3 = 41 / 0;
                        case '1':
                            return jSONObjectPut;
                    }
                }
                return jSONObjectPut;
            default:
                Object obj = null;
                try {
                    super.hashCode();
                    if (vASTView != null) {
                        jSONObjectPut = new JSONObject().put(this.EVENT_KEY_DESTINATION_URL, safedk_VASTAd_getVideoClickThrough_9cfd7105c13390aa5f2b57c0bbf128c8(safedk_VASTView_getVastAd_f58e3db0882a9e0499bcb6a4d880cffb(vASTView)));
                        i = f2443 + 87;
                        f2445 = i % 128;
                        if (i % 2 == 0) {
                            c2 = 19;
                        } else {
                            c2 = '1';
                        }
                        switch (c2) {
                            default:
                                int i4 = 41 / 0;
                            case '1':
                                return jSONObjectPut;
                        }
                    }
                } catch (JSONException e) {
                    LogUtils.LogError(m1899(26, (char) 0, 56).intern(), m1899(24, (char) 0, 158).intern(), e);
                }
                return jSONObjectPut;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.smaato.soma.video.VASTView] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private VASTView m1897(VASTAdActivity vASTAdActivity) {
        VASTView vASTView;
        ?? length = 0;
        length = 0;
        int i = f2443 + 15;
        f2445 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 0:
                    vASTView = (VASTView) getAgent().getFirstFieldOfType((Class) vASTAdActivity.getClass(), VASTView.class).get(vASTAdActivity);
                    ?? r3 = 0;
                    length = r3.length;
                    break;
                default:
                    vASTView = (VASTView) getAgent().getFirstFieldOfType((Class) vASTAdActivity.getClass(), VASTView.class).get(vASTAdActivity);
                    break;
            }
            return vASTView;
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1899(26, (char) 0, 56).intern(), m1899(42, (char) 0, 182).intern(), getConnector().getConnectorDisplayName(), e);
            return length;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class a implements VASTAdListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        WeakReference<VASTView> f2484;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private VASTAdListener f2485;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        JSONObject f2486;

        public static void safedk_VASTAdListener_onFailedToLoadAd_5f6121f42b8798e02e405c0a807b8c8a(VASTAdListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTAdListener;->onFailedToLoadAd()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdListener;->onFailedToLoadAd()V");
                p0.onFailedToLoadAd();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdListener;->onFailedToLoadAd()V");
            }
        }

        public static void safedk_VASTAdListener_onReadyToShow_b1d155a04da7abce1ea87090490b4b99(VASTAdListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTAdListener;->onReadyToShow()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdListener;->onReadyToShow()V");
                p0.onReadyToShow();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdListener;->onReadyToShow()V");
            }
        }

        public static void safedk_VASTAdListener_onWillClose_f52a09a47c3d5f05d86a971b911d97df(VASTAdListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTAdListener;->onWillClose()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdListener;->onWillClose()V");
                p0.onWillClose();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdListener;->onWillClose()V");
            }
        }

        public static void safedk_VASTAdListener_onWillOpenLandingPage_1b0b854624198edbe252dc1e7dd4e7ea(VASTAdListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTAdListener;->onWillOpenLandingPage()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdListener;->onWillOpenLandingPage()V");
                p0.onWillOpenLandingPage();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdListener;->onWillOpenLandingPage()V");
            }
        }

        public static void safedk_VASTAdListener_onWillShow_bb63979b9b06cc7b59c93fa43b4ec314(VASTAdListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/VASTAdListener;->onWillShow()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/VASTAdListener;->onWillShow()V");
                p0.onWillShow();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/VASTAdListener;->onWillShow()V");
            }
        }

        public a(VASTAdListener vASTAdListener, JSONObject jSONObject, VASTView vASTView) {
            this.f2485 = vASTAdListener;
            this.f2486 = i.this.getAgent().copyJSONObject(jSONObject, true);
            this.f2484 = new WeakReference<>(vASTView);
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onReadyToShow() {
            if (this.f2485 != null) {
                safedk_VASTAdListener_onReadyToShow_b1d155a04da7abce1ea87090490b4b99(this.f2485);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onWillShow() {
            if (this.f2485 != null) {
                safedk_VASTAdListener_onWillShow_bb63979b9b06cc7b59c93fa43b4ec314(this.f2485);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onWillOpenLandingPage() {
            if (this.f2485 != null) {
                safedk_VASTAdListener_onWillOpenLandingPage_1b0b854624198edbe252dc1e7dd4e7ea(this.f2485);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onWillClose() {
            if (this.f2485 != null) {
                safedk_VASTAdListener_onWillClose_f52a09a47c3d5f05d86a971b911d97df(this.f2485);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onFailedToLoadAd() {
            if (this.f2485 != null) {
                safedk_VASTAdListener_onFailedToLoadAd_5f6121f42b8798e02e405c0a807b8c8a(this.f2485);
            }
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    class c implements RewardedVideoListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private RewardedVideoListener f2488;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        JSONObject f2489;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        WeakReference<VASTView> f2491;

        public static void safedk_RewardedVideoListener_onFailedToLoadAd_8f29421d803bd68b523a3cd7ec68b335(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onFailedToLoadAd()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onFailedToLoadAd()V");
                p0.onFailedToLoadAd();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onFailedToLoadAd()V");
            }
        }

        public static void safedk_RewardedVideoListener_onFirstQuartileCompleted_0dd038602f054967cc65232fa81ed284(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onFirstQuartileCompleted()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onFirstQuartileCompleted()V");
                p0.onFirstQuartileCompleted();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onFirstQuartileCompleted()V");
            }
        }

        public static void safedk_RewardedVideoListener_onReadyToShow_668deaf5000a3d702cd4d4a82f160a71(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onReadyToShow()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onReadyToShow()V");
                p0.onReadyToShow();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onReadyToShow()V");
            }
        }

        public static void safedk_RewardedVideoListener_onRewardedVideoCompleted_f5613ba207f0b233237c2d3cdde1ec0a(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onRewardedVideoCompleted()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onRewardedVideoCompleted()V");
                p0.onRewardedVideoCompleted();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onRewardedVideoCompleted()V");
            }
        }

        public static void safedk_RewardedVideoListener_onRewardedVideoStarted_d7635602268701a97848ef4580e74920(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onRewardedVideoStarted()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onRewardedVideoStarted()V");
                p0.onRewardedVideoStarted();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onRewardedVideoStarted()V");
            }
        }

        public static void safedk_RewardedVideoListener_onSecondQuartileCompleted_9e377cc57bccfc800cc1732bc0668f72(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onSecondQuartileCompleted()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onSecondQuartileCompleted()V");
                p0.onSecondQuartileCompleted();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onSecondQuartileCompleted()V");
            }
        }

        public static void safedk_RewardedVideoListener_onThirdQuartileCompleted_b41f208ccd6638002bd74ef28b095790(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onThirdQuartileCompleted()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onThirdQuartileCompleted()V");
                p0.onThirdQuartileCompleted();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onThirdQuartileCompleted()V");
            }
        }

        public static void safedk_RewardedVideoListener_onWillClose_103a9c79f66d365242664ae7ffabfd70(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onWillClose()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onWillClose()V");
                p0.onWillClose();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onWillClose()V");
            }
        }

        public static void safedk_RewardedVideoListener_onWillOpenLandingPage_cdae17f3d848dffdc794b3252a8a568c(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onWillOpenLandingPage()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onWillOpenLandingPage()V");
                p0.onWillOpenLandingPage();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onWillOpenLandingPage()V");
            }
        }

        public static void safedk_RewardedVideoListener_onWillShow_27e12511b730e25dd5763321372986d5(RewardedVideoListener p0) {
            Logger.d("SmaatoSOMASDK|SafeDK: Call> Lcom/smaato/soma/video/RewardedVideoListener;->onWillShow()V");
            if (DexBridge.isSDKEnabled("com.smaato")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/video/RewardedVideoListener;->onWillShow()V");
                p0.onWillShow();
                startTimeStats.stopMeasure("Lcom/smaato/soma/video/RewardedVideoListener;->onWillShow()V");
            }
        }

        public c(RewardedVideoListener rewardedVideoListener, JSONObject jSONObject, VASTView vASTView) {
            this.f2488 = rewardedVideoListener;
            this.f2489 = i.this.getAgent().copyJSONObject(jSONObject, true);
            this.f2491 = new WeakReference<>(vASTView);
        }

        @Override // com.smaato.soma.video.RewardedVideoListener
        public void onRewardedVideoStarted() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onRewardedVideoStarted_d7635602268701a97848ef4580e74920(this.f2488);
            }
        }

        @Override // com.smaato.soma.video.RewardedVideoListener
        public void onFirstQuartileCompleted() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onFirstQuartileCompleted_0dd038602f054967cc65232fa81ed284(this.f2488);
            }
        }

        @Override // com.smaato.soma.video.RewardedVideoListener
        public void onSecondQuartileCompleted() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onSecondQuartileCompleted_9e377cc57bccfc800cc1732bc0668f72(this.f2488);
            }
        }

        @Override // com.smaato.soma.video.RewardedVideoListener
        public void onThirdQuartileCompleted() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onThirdQuartileCompleted_b41f208ccd6638002bd74ef28b095790(this.f2488);
            }
        }

        @Override // com.smaato.soma.video.RewardedVideoListener
        public void onRewardedVideoCompleted() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onRewardedVideoCompleted_f5613ba207f0b233237c2d3cdde1ec0a(this.f2488);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onReadyToShow() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onReadyToShow_668deaf5000a3d702cd4d4a82f160a71(this.f2488);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onWillShow() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onWillShow_27e12511b730e25dd5763321372986d5(this.f2488);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onWillOpenLandingPage() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onWillOpenLandingPage_cdae17f3d848dffdc794b3252a8a568c(this.f2488);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onWillClose() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onWillClose_103a9c79f66d365242664ae7ffabfd70(this.f2488);
            }
        }

        @Override // com.smaato.soma.interstitial.InterstitialAdListener
        public void onFailedToLoadAd() {
            if (this.f2488 != null) {
                safedk_RewardedVideoListener_onFailedToLoadAd_8f29421d803bd68b523a3cd7ec68b335(this.f2488);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046 A[PHI: r1
      0x0046: PHI (r1v5 com.smaato.soma.video.VASTView) = (r1v2 com.smaato.soma.video.VASTView), (r1v6 com.smaato.soma.video.VASTView) binds: [B:38:0x00ce, B:22:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1 A[PHI: r1
      0x00d1: PHI (r1v3 com.smaato.soma.video.VASTView) = (r1v2 com.smaato.soma.video.VASTView), (r1v6 com.smaato.soma.video.VASTView) binds: [B:38:0x00ce, B:22:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x0122  */
    /* JADX WARN: Failed to find 'out' block for switch in B:42:0x00e2. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m1901(org.json.JSONObject r9, com.smaato.soma.video.VASTAdActivity r10) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.smaato.i.m1901(org.json.JSONObject, com.smaato.soma.video.VASTAdActivity):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0031. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1902(org.json.JSONObject r6, com.smaato.soma.video.VASTAdActivity r7) {
        /*
            r5 = this;
            r2 = 1
            r1 = 0
            boolean r0 = r7 instanceof com.smaato.soma.video.VASTAdActivity
            if (r0 == 0) goto L4b
            r0 = 7
        L7:
            switch(r0) {
                case 59: goto L34;
                default: goto La;
            }
        La:
            com.smaato.soma.video.VASTView r0 = r5.m1897(r7)
            com.soomla.traceback.IAgent r3 = r5.getAgent()
            org.json.JSONObject r4 = r5.m1898(r0)
            r3.copyJSONEntries(r6, r4)
            java.lang.String r3 = r5.EVENT_AD_CLOSED
            com.soomla.traceback.Advertising$AdType r4 = r5.f2447
            org.json.JSONObject r0 = r5.m1873(r6, r4, r0)
            r5.sendEvent(r3, r0)
            int r0 = com.soomla.traceback.integrations.smaato.i.f2443
            int r0 = r0 + 17
            int r3 = r0 % 128
            com.soomla.traceback.integrations.smaato.i.f2445 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L50
            r0 = r1
        L31:
            switch(r0) {
                case 0: goto L34;
                default: goto L34;
            }
        L34:
            int r0 = com.soomla.traceback.integrations.smaato.i.f2445
            int r0 = r0 + 17
            int r3 = r0 % 128
            com.soomla.traceback.integrations.smaato.i.f2443 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L4e
        L40:
            switch(r1) {
                case 1: goto L49;
                default: goto L44;
            }
        L44:
            r0 = 0
            super.hashCode()
        L48:
            return
        L49:
            goto L48
        L4b:
            r0 = 59
            goto L7
        L4e:
            r1 = r2
            goto L40
        L50:
            r0 = r2
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.smaato.i.m1902(org.json.JSONObject, com.smaato.soma.video.VASTAdActivity):void");
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ VASTAdListener m1896(i iVar, VASTView vASTView) {
        Object[] objArr = null;
        ObjectField objectField = iVar.getAgent().getObjectField(vASTView, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.smaato.i.7
            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                return InterstitialAdListener.class.isAssignableFrom(objectField2.getField().getType()) && (objectField2.getValue() instanceof VASTAdListener);
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.smaato.i.6
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj) {
                return i.this.getAgent().getFields(obj, true);
            }
        }, Arrays.asList(m1899(16, (char) 0, 142).intern()), 3);
        switch (objectField != null ? 'I' : ')') {
            case ')':
                int i = f2443 + 27;
                f2445 = i % 128;
                switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                    case 0:
                        int length = objArr.length;
                        return null;
                    default:
                        return null;
                }
            default:
                int i2 = f2445 + 47;
                f2443 = i2 % 128;
                if (i2 % 2 == 0) {
                    return (VASTAdListener) objectField.getValue();
                }
                VASTAdListener vASTAdListener = (VASTAdListener) objectField.getValue();
                int i3 = 85 / 0;
                return vASTAdListener;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1899(int i, char c2, int i2) {
        int i3;
        char[] cArr;
        int i4;
        int i5 = f2443 + 75;
        f2445 = i5 % 128;
        switch (i5 % 2 == 0 ? (char) 11 : 'P') {
            case 'P':
                i3 = 0;
                cArr = new char[i];
                break;
            default:
                i3 = 1;
                cArr = new char[i];
                break;
        }
        while (i3 < i) {
            int i6 = f2445 + 83;
            f2443 = i6 % 128;
            switch (i6 % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    cArr[i3] = (char) ((((long) f2444[i2 + i3]) ^ (((long) i3) * f2446)) ^ ((long) c2));
                    i4 = i3 + 1;
                    break;
                default:
                    cArr[i3] = (char) ((((long) f2444[i2 << i3]) / (((long) i3) * f2446)) / ((long) c2));
                    i4 = i3 + 4;
                    break;
            }
            i3 = i4;
        }
        return new String(cArr);
    }
}
