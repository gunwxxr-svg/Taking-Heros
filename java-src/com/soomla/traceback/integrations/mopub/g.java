package com.soomla.traceback.integrations.mopub;

import android.app.Activity;
import android.webkit.WebView;
import com.mopub.common.AdReport;
import com.mopub.mobileads.MoPubActivity;
import com.mopub.mobileads.MraidActivity;
import com.mopub.mobileads.MraidVideoPlayerActivity;
import com.mopub.mobileads.VastVideoConfig;
import com.mopub.network.AdResponse;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.SoomlaConnector;
import com.soomla.traceback.WebViewClientWrapper;
import java.lang.reflect.Field;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class g extends n {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int[] f2274;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2275;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2276;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/g;-><clinit>()V");
            safedk_g_clinit_6b1a743e78239923cf12f20723f15226();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/g;-><clinit>()V");
        }
    }

    public static boolean safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(VastVideoConfig p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/VastVideoConfig;->isRewardedVideo()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoConfig;->isRewardedVideo()Z");
        boolean zIsRewardedVideo = p0.isRewardedVideo();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoConfig;->isRewardedVideo()Z");
        return zIsRewardedVideo;
    }

    static void safedk_g_clinit_6b1a743e78239923cf12f20723f15226() {
        f2275 = 0;
        f2276 = 1;
        f2274 = new int[]{1889201738, -231231957, -1125934157, -1701152002, -982715829, 1127611956, -412987800, 1312640618, -688441829, -1030725878, 1488785984, -1314643683, 482602445, 987396678, 1079892828, 911059651, -1561115927, -835777130};
    }

    g(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2275 + 65;
        f2276 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupActivityListener(m1781(MoPubActivity.class.getName(), m1767(new int[]{2000326152, 433810281, 383254784, -1279053061, 1965591251, -1474738619, 725691390, -822512058, 1958426815, 2050422284}, 17).intern()));
        getAgent().setupActivityListener(m1777(MraidActivity.class.getName(), m1767(new int[]{2000326152, 433810281, 383254784, -1279053061, 1965591251, -1474738619, 725691390, -822512058, 1958426815, 2050422284}, 17).intern()));
        getAgent().setupActivityListener(m1781(MraidVideoPlayerActivity.class.getName(), m1767(new int[]{2000326152, 433810281, 383254784, -1279053061, 1965591251, -1474738619, 725691390, -822512058, 1958426815, 2050422284}, 17).intern()));
        int i2 = f2275 + 9;
        f2276 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 26 : (char) 3) {
            case 26:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        String strIntern = m1767(new int[]{-2040602172, 260640044}, 1).intern();
        String strIntern2 = m1767(new int[]{2000326152, 433810281, 383254784, -1279053061, 1965591251, -1474738619, 725691390, -822512058, 1958426815, 2050422284}, 17).intern();
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.g.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.this.m1837(jSONObject, (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.g.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.this.m1844(jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.g.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.this.m1842(jSONObject, (WebView) getParam(0, objArr), (WebViewClientWrapper) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.g.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.this.mo1802(jSONObject, (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_CUSTOM).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.g.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.this.m1838(jSONObject);
            }
        });
        int i = f2275 + 37;
        f2276 = i % 128;
        if (i % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2275 + 61;
        f2276 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().removeActivityListener(m1781(MoPubActivity.class.getName(), m1767(new int[]{2000326152, 433810281, 383254784, -1279053061, 1965591251, -1474738619, 725691390, -822512058, 1958426815, 2050422284}, 17).intern()));
        getAgent().removeActivityListener(m1777(MraidActivity.class.getName(), m1767(new int[]{2000326152, 433810281, 383254784, -1279053061, 1965591251, -1474738619, 725691390, -822512058, 1958426815, 2050422284}, 17).intern()));
        getAgent().removeActivityListener(m1781(MraidVideoPlayerActivity.class.getName(), m1767(new int[]{2000326152, 433810281, 383254784, -1279053061, 1965591251, -1474738619, 725691390, -822512058, 1958426815, 2050422284}, 17).intern()));
        int i2 = f2275 + 99;
        f2276 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.integrations.mopub.n
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final Advertising.AdType mo1769() {
        int i = f2276 + 19;
        f2275 = i % 128;
        if (i % 2 != 0) {
        }
        Advertising.AdType adType = Advertising.AdType.INTERSTITIAL;
        int i2 = f2276 + 57;
        f2275 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return adType;
    }

    @Override // com.soomla.traceback.integrations.mopub.n
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void mo1768(Activity activity, Runnable runnable) {
        char c = 0;
        int i = f2276 + 107;
        f2275 = i % 128;
        if (i % 2 != 0) {
        }
        if (activity instanceof MoPubActivity) {
            MoPubActivity moPubActivity = (MoPubActivity) activity;
            try {
                Field firstFieldWithPrefix = getAgent().getFirstFieldWithPrefix(moPubActivity.getClass().getSuperclass(), AdReport.class.getName());
                firstFieldWithPrefix.setAccessible(true);
                AdReport adReport = (AdReport) firstFieldWithPrefix.get(moPubActivity);
                Field firstFieldOfType = getAgent().getFirstFieldOfType(adReport, AdResponse.class);
                firstFieldOfType.setAccessible(true);
                AdResponse adResponse = (AdResponse) firstFieldOfType.get(adReport);
                m1778(adResponse, new n.AnonymousClass5(adResponse, runnable));
            } catch (Exception e) {
                getAgent().sendErrorForIntegration(m1767(new int[]{879500181, -1455673026, 1550763877, 54270571, -1850892495, 682516021, 1947795536, 1909340427, -1731377285, -1891290131, -1700288511, 1642001322, 1854931646, 1856845372, 1924265238, -2025600187}, 32).intern(), new StringBuilder().append(m1767(new int[]{1168976500, -696694721, 460084230, -311049382, 472068852, -112594642, 542980249, -988646107, 393046003, 1598341628, 1897916067, 808268423, -899397543, 1976692716, 2000326152, 433810281, -1640396130, -1423838927, 1615002707, -1058908910, -1549568281, -65795840}, 43).intern()).append(e.getLocalizedMessage()).toString(), m1767(new int[]{2000326152, 433810281, 386146383, 629795661}, 5).intern(), e);
                runnable.run();
                return;
            }
        }
        if (activity instanceof MraidActivity) {
            m1843((MraidActivity) activity, runnable);
            return;
        }
        switch (activity instanceof MraidVideoPlayerActivity ? (char) 1 : (char) 0) {
            case 1:
                int i2 = f2275 + 95;
                f2276 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                VastVideoConfig vastVideoConfig = m1831(activity);
                if (vastVideoConfig != null) {
                    switch (safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(vastVideoConfig) ? (char) 1 : (char) 0) {
                        case 0:
                            break;
                        default:
                            int i3 = f2276 + 57;
                            f2275 = i3 % 128;
                            switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                                case 0:
                                    break;
                                default:
                                    c = 1;
                                    break;
                            }
                            break;
                    }
                }
                if (c == 0) {
                    m1841((MraidVideoPlayerActivity) activity, vastVideoConfig, runnable);
                    m1840(activity);
                    break;
                }
                break;
            default:
                runnable.run();
                int i4 = f2276 + 107;
                f2275 = i4 % 128;
                switch (i4 % 2 == 0 ? (char) 1 : (char) 0) {
                    case 0:
                        int i5 = 41 / 0;
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:12:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r0
      0x002d: PHI (r0v22 com.mopub.mobileads.VastVideoConfig) = (r0v12 com.mopub.mobileads.VastVideoConfig), (r0v29 com.mopub.mobileads.VastVideoConfig) binds: [B:30:0x0069, B:13:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // com.soomla.traceback.integrations.mopub.n
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final boolean mo1770(Activity activity) {
        int i;
        char c;
        VastVideoConfig vastVideoConfig;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5 = f2276 + 107;
        f2275 = i5 % 128;
        switch (i5 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                int i6 = 2 / 0;
                if (activity instanceof MraidVideoPlayerActivity) {
                    i = f2275 + 75;
                    f2276 = i % 128;
                    if (i % 2 == 0) {
                        c = 'N';
                    } else {
                        c = 'P';
                    }
                    switch (c) {
                        case 'N':
                            vastVideoConfig = m1831(activity);
                            int i7 = 6 / 0;
                            if (vastVideoConfig != null) {
                                if (safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(vastVideoConfig)) {
                                    i4 = f2275 + 7;
                                    f2276 = i4 % 128;
                                    if (i4 % 2 == 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                i3 = f2276 + 97;
                                f2275 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                return true;
                            }
                            break;
                        default:
                            vastVideoConfig = m1831(activity);
                            if (vastVideoConfig != null) {
                                if (safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(vastVideoConfig)) {
                                    i4 = f2275 + 7;
                                    f2276 = i4 % 128;
                                    if (i4 % 2 == 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                i3 = f2276 + 97;
                                f2275 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                return true;
                            }
                            break;
                    }
                    i2 = f2275 + 67;
                    f2276 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    z = false;
                    if (z) {
                        i3 = f2276 + 97;
                        f2275 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        return true;
                    }
                }
                return false;
            default:
                if (activity instanceof MraidVideoPlayerActivity) {
                    i = f2275 + 75;
                    f2276 = i % 128;
                    if (i % 2 == 0) {
                        c = 'N';
                    } else {
                        c = 'P';
                    }
                    switch (c) {
                        case 'N':
                            vastVideoConfig = m1831(activity);
                            int i8 = 6 / 0;
                            if (vastVideoConfig != null) {
                                if (safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(vastVideoConfig)) {
                                    i4 = f2275 + 7;
                                    f2276 = i4 % 128;
                                    if (i4 % 2 == 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                i3 = f2276 + 97;
                                f2275 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                return true;
                            }
                            break;
                        default:
                            vastVideoConfig = m1831(activity);
                            if (vastVideoConfig != null) {
                                if (safedk_VastVideoConfig_isRewardedVideo_149bcf1f5a945e24b5bcecb4570d4257(vastVideoConfig)) {
                                    i4 = f2275 + 7;
                                    f2276 = i4 % 128;
                                    if (i4 % 2 == 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                i3 = f2276 + 97;
                                f2275 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                return true;
                            }
                            break;
                    }
                    i2 = f2275 + 67;
                    f2276 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    z = false;
                    if (z) {
                        i3 = f2276 + 97;
                        f2275 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        return true;
                    }
                }
                return false;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0015 for B:6:0x001a already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1767(int[] iArr, int i) {
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length << 1];
        int[] iArr2 = (int[]) f2274.clone();
        int i2 = 0;
        while (true) {
            switch (i2 < iArr.length ? (char) 31 : (char) 3) {
                case 31:
                    int i3 = f2275 + 35;
                    f2276 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    cArr[0] = (char) (iArr[i2] >> 16);
                    cArr[1] = (char) iArr[i2];
                    cArr[2] = (char) (iArr[i2 + 1] >> 16);
                    cArr[3] = (char) iArr[i2 + 1];
                    b.m1749(cArr, iArr2, false);
                    cArr2[i2 << 1] = cArr[0];
                    cArr2[(i2 << 1) + 1] = cArr[1];
                    cArr2[(i2 << 1) + 2] = cArr[2];
                    cArr2[(i2 << 1) + 3] = cArr[3];
                    i2 += 2;
                    break;
            }
            String str = new String(cArr2, 0, i);
            int i4 = f2275 + 103;
            f2276 = i4 % 128;
            switch (i4 % 2 == 0 ? 'F' : '.') {
                default:
                    int i5 = 43 / 0;
                case '.':
                    return str;
            }
        }
    }
}
