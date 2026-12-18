package com.soomla.traceback.integrations.admob;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import com.google.android.gms.ads.AdActivity;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.reward.RewardItem;
import com.google.android.gms.ads.reward.RewardedVideoAd;
import com.google.android.gms.ads.reward.RewardedVideoAdListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.SafeRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
final class g extends c {

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static int f1807;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private static char[] f1808;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static int f1809;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static long f1810;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean f1811;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private int f1812;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private JSONObject f1813;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Advertising.AdType f1814;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String f1815;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject f1816;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f1817;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private JSONObject f1818;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/g;-><clinit>()V");
            safedk_g_clinit_54eb8cd640f968b6c5b81e2e0f0dbb0d();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/g;-><clinit>()V");
        }
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static int safedk_RewardItem_getAmount_c81837b2d7af9386aaebc7de98a41aab(RewardItem p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardItem;->getAmount()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardItem;->getAmount()I");
        int amount = p0.getAmount();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardItem;->getAmount()I");
        return amount;
    }

    public static String safedk_RewardItem_getType_2a6c69612e09e06a3014a699273f7f5e(RewardItem p0) {
        Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardItem;->getType()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardItem;->getType()Ljava/lang/String;");
        String type = p0.getType();
        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardItem;->getType()Ljava/lang/String;");
        return type;
    }

    static void safedk_g_clinit_54eb8cd640f968b6c5b81e2e0f0dbb0d() {
        f1807 = 0;
        f1809 = 1;
        f1810 = -4087718179403968653L;
        f1808 = new char[]{':', 10897, 26055, 46203, 50406, 6014, 42918, 62988, 1665, 20781, 57769, 12509, 17237, 37853, 8819, 29427, 36108, 56716, 'a', 20247, 40615, 60986, 15800, 36182, 56516, 11340, 31724, 52082, 6704, 27024, 47369, 2226, 'i', 20253, 40594, 60988, 15787, 36173, 56531, 11345, 31729, 52068, 6672, 27066, 47361, 2222, 'j', 20224, 40626, 60982, 15749, 36177, 56536, 11328, 31739, 52095, 57235, 37106, 16736, 12779, 57921, 21182, 801, 62344, 42008, 64029, 46440, 25835, 5222, 51137, 30517, 9868, 54820, 33173, 12564, 57429, 37877, 17253, 62170, 41548, 23969, 'S', 20284, 40617, 60948, 15744, 36222, 56466, 11364, 31740, 52038, 6673, 27027, 47405, 2233, 22590, 42968, 63298, 18128, 38498, 58848, 13448, 33798, 54147, 9017, 29316, 49746, 4573, 24917, 45297, 'i', 20255, 40607, 26018, 10982, 64371, 35793, 22617, 59640, 47414, 18864, 7706, 44685, 32749, 3199, 56557, 27991, 15757, 49705, 37554, 9008, 62340, 32798, 20795, 57848, 46692, 18112, 5966, 42929, 29754, 1276, 54611, ' ', 20318, 40646, 55819, 38269, 17624, 13386, 59350, 22320, 1675, 63035, 41344, 4360, 49274, 46076, 31728, 13534, 58716, 38385, 18034, 63122, 42761, 22431, '#', 55888, 38164, 17537, 13347, 59307, 22282, 1728, 63061, 41465, 4458, 49154, 45962, 25366, 53986, 33328, 32222, 11584, 40132, 19567, 16381, 61072, 24115, 2457, 63782, 43186, 6158, 52189, 47942, 27374, 55935, 38223, 17561, 13334, 59314, 22330, 1754, 63056, 41470, 4478, 4491, 24285, 36705, 65532, 11364, 'E', 20225, 40596, 60982, 15806, 36127, 56529, 11351, 31741, 52074, 6666, 27032, 47370, 2224, 22634, 42972, 63316, 18051, 38500, 58860, 13451, 33806, 54160, 9009, 29357, 49759, 4494, 24907, 45287, 'h', 20244, 60442, 41829, 29426, 526, 53714, 24873, 12452, 49211, 38797, 10007, 63017, 34281, 21875, 58570, 46145, 19371, 6944, 43710, 31297, 2455, 55528, 26725, 16309, 53069, 40661, 11825, 65017, 36145, 23683, 60443, 41841, 29434, 632, 53702, 24849, 12463, 49187, 38787, 10009, 63120, 34272, 21867, 58505, 46185, 19417, 6913, 43685, 31233, 2459, 55574, 26734, 16361, 53100, 40664, 11869, 64931, 'E', 20225, 40596, 60982, 15806, 36127, 56533, 11328, 31724, 52095, 6679, 27039, 47363, 2295, 22563, 42963, 63318, 18124, 38454, 58863, 13454, 33792, 54159, 9077, 29345, 49749, 4570, 24900, 45306, 's', 20314, 40584, 60952, 15783, 36148, 56536, 11359, 31653, 52018, 'c', 20252, 40587, 61047, 15787, 36176, 56541, 11330, 31732, 52078, 6736, 'm', 20242, 40598, 60970, 15842, 49632, 36516, 24369, 12179, 64539, 19642, 7538, 60920, 47689, 2780, 56250, 43063, 30901, 51483, 39297, 26239, 14005, 34663, 22487, 9228, 62768, 17828, 4641, 58015, 45901};
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static /* synthetic */ boolean m1480(g gVar) {
        int i = f1809 + 45;
        f1807 = i % 128;
        switch (i % 2 != 0 ? 'G' : (char) 24) {
            case 'G':
                gVar.f1811 = true;
                return true;
            default:
                gVar.f1811 = true;
                return true;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m1483(g gVar) {
        boolean z;
        int i = f1809 + 7;
        f1807 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                z = gVar.f1817;
                int i2 = 75 / 0;
                break;
            default:
                z = gVar.f1817;
                break;
        }
        int i3 = f1807 + 33;
        f1809 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1484(g gVar) {
        JSONObject jSONObject;
        int i = f1807 + 117;
        f1809 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                jSONObject = gVar.f1813;
                break;
            default:
                jSONObject = gVar.f1813;
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f1809 + 99;
        f1807 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ String m1487(g gVar) {
        int i = f1807 + 29;
        f1809 = i % 128;
        if (i % 2 == 0) {
        }
        String str = gVar.f1815;
        int i2 = f1807 + 31;
        f1809 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ Advertising.AdType m1490(g gVar) {
        int i = f1809 + 85;
        f1807 = i % 128;
        if (i % 2 != 0) {
        }
        Advertising.AdType adType = gVar.f1814;
        int i2 = f1807 + 65;
        f1809 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return adType;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1491(g gVar, JSONObject jSONObject) {
        int i = f1809 + 85;
        f1807 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                gVar.f1813 = jSONObject;
                return jSONObject;
            default:
                gVar.f1813 = jSONObject;
                Object obj = null;
                super.hashCode();
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m1495(g gVar) {
        boolean z = true;
        int i = f1807 + 57;
        f1809 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                gVar.f1817 = false;
                z = false;
                break;
            default:
                gVar.f1817 = true;
                break;
        }
        int i2 = f1809 + 25;
        f1807 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return z;
    }

    g(f fVar) {
        super(fVar);
        this.f1812 = 0;
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f1809 + 27;
        f1807 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                getAgent().setupActivityListener(m1488());
                break;
            default:
                getAgent().setupActivityListener(m1488());
                int i2 = 71 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1486(1, (char) 0, 0).intern()).append(m1486(17, (char) 10960, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.g.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1493(g.this, jSONObject, (WebView) getParam(0, objArr), (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(m1486(1, (char) 0, 0).intern()).append(m1486(17, (char) 10960, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.g.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1482(g.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1486(1, (char) 0, 0).intern()).append(m1486(17, (char) 10960, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.g.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1485(g.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1486(1, (char) 0, 0).intern()).append(m1486(17, (char) 10960, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.admob.g.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1489(g.this, jSONObject);
            }
        });
        int i = f1809 + 15;
        f1807 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f1809 + 111;
        f1807 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().removeActivityListener(m1488());
        int i2 = f1807 + 91;
        f1809 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 2 : (char) 31) {
            case 31:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject m1488() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1486(14, (char) 0, 18).intern(), AdActivity.class.getName());
            jSONObject.put(m1486(14, (char) 0, 32).intern(), m1486(17, (char) 10960, 1).intern());
            jSONObject.put(m1486(10, (char) 0, 46).intern(), getWebViewJs());
            jSONObject.put(m1486(9, (char) 57316, 56).intern(), 1000);
            jSONObject.put(m1486(16, (char) 64104, 65).intern(), true);
            int i = f1809 + 33;
            f1807 = i % 128;
            if (i % 2 != 0) {
            }
        } catch (JSONException e2) {
            LogUtils.LogError(m1486(32, (char) 0, 81).intern(), new StringBuilder().append(m1486(29, (char) 26087, 113).intern()).append(e2).append(m1486(3, (char) 0, 142).intern()).append(e2.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Object m1481(Activity activity) {
        String next;
        try {
            Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent());
            switch (bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f != null ? '>' : (char) 5) {
                case '>':
                    Iterator<String> it = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.keySet().iterator();
                    do {
                        switch (it.hasNext() ? (char) 0 : (char) 1) {
                            case 0:
                                int i = f1809 + 67;
                                f1807 = i % 128;
                                if (i % 2 != 0) {
                                }
                                next = it.next();
                                break;
                            default:
                                break;
                        }
                    } while (!(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.get(next) instanceof Bundle));
                    Bundle bundle = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.getBundle(next);
                    Object obj = bundle.get((String) bundle.keySet().toArray()[0]);
                    int i2 = f1809 + 77;
                    f1807 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 1:
                            int i3 = 36 / 0;
                            return obj;
                        default:
                            return obj;
                    }
                default:
                    return null;
            }
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m1486(32, (char) 0, 81).intern(), m1486(39, (char) 55829, 166).intern(), m1486(5, (char) 4554, 205).intern(), e2);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1494(Object obj, int i, Set<Object> set) {
        if (i != 7) {
            switch (obj != null ? 'X' : 'V') {
                case 'V':
                    break;
                default:
                    switch (!set.contains(obj) ? (char) 0 : (char) 1) {
                        case 0:
                            int i2 = f1807 + 119;
                            f1809 = i2 % 128;
                            if (i2 % 2 == 0) {
                                boolean z = obj instanceof Activity;
                                Object[] objArr = null;
                                int length = objArr.length;
                                if (z) {
                                }
                            } else if (obj instanceof Activity) {
                            }
                            set.add(obj);
                            for (Field field : getAgent().getFields(obj, true)) {
                                try {
                                    field.setAccessible(true);
                                    Object obj2 = field.get(obj);
                                    if (this.f1818 == null) {
                                        this.f1818 = m1457(obj2);
                                    }
                                    if (field.getType().equals(String.class)) {
                                        switch (this.f1815 == null ? (char) 0 : (char) 1) {
                                            case 0:
                                                int i3 = f1809 + 125;
                                                f1807 = i3 % 128;
                                                if (i3 % 2 != 0) {
                                                }
                                                String str = (String) field.get(obj);
                                                switch (str != null ? '=' : 'C') {
                                                    case '=':
                                                        if (m1450(str)) {
                                                            this.f1815 = str;
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (!(field.get(obj) instanceof WeakReference) || ((WeakReference) field.get(obj)).get() == null) {
                                        switch (field.get(obj) instanceof Object ? ')' : '&') {
                                            case '&':
                                                break;
                                            default:
                                                switch (!field.get(obj).getClass().getName().startsWith(m1486(11, (char) 0, 336).intern()) ? (char) 1 : (char) 0) {
                                                    case 1:
                                                        if (field.get(obj).getClass().getName().startsWith(m1486(5, (char) 0, 347).intern())) {
                                                        }
                                                    default:
                                                        m1494(field.get(obj), i + 1, set);
                                                        int i4 = f1807 + 67;
                                                        f1809 = i4 % 128;
                                                        if (i4 % 2 == 0) {
                                                        }
                                                        break;
                                                }
                                                break;
                                        }
                                    } else {
                                        m1494(((WeakReference) field.get(obj)).get(), i + 1, set);
                                        int i5 = f1809 + 111;
                                        f1807 = i5 % 128;
                                        if (i5 % 2 != 0) {
                                        }
                                    }
                                    if (this.f1815 != null && this.f1818 != null) {
                                    }
                                } catch (IllegalAccessException e2) {
                                    getAgent().sendErrorForIntegration(m1486(32, (char) 0, 81).intern(), m1486(25, (char) 49573, 352).intern(), m1486(5, (char) 4554, 205).intern(), e2);
                                }
                                break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    class e implements RewardedVideoAdListener {

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private RewardedVideoAdListener f1835;

        public static void safedk_RewardedVideoAdListener_onRewardedVideoAdClosed_42757f9ba28997c4a3a33ceaf52b945a(RewardedVideoAdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdClosed()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdClosed()V");
                p0.onRewardedVideoAdClosed();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdClosed()V");
            }
        }

        public static void safedk_RewardedVideoAdListener_onRewardedVideoAdFailedToLoad_737ad4eeb8cf5f3b4dc8c0932e7ae623(RewardedVideoAdListener p0, int p1) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdFailedToLoad(I)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdFailedToLoad(I)V");
                p0.onRewardedVideoAdFailedToLoad(p1);
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdFailedToLoad(I)V");
            }
        }

        public static void safedk_RewardedVideoAdListener_onRewardedVideoAdLeftApplication_c726ff3375afe670003ce613143ae2e5(RewardedVideoAdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdLeftApplication()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdLeftApplication()V");
                p0.onRewardedVideoAdLeftApplication();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdLeftApplication()V");
            }
        }

        public static void safedk_RewardedVideoAdListener_onRewardedVideoAdLoaded_87648515d0330559da59a10b31000e61(RewardedVideoAdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdLoaded()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdLoaded()V");
                p0.onRewardedVideoAdLoaded();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdLoaded()V");
            }
        }

        public static void safedk_RewardedVideoAdListener_onRewardedVideoAdOpened_b085f6ae85c00231c827e8c3c7cb930b(RewardedVideoAdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdOpened()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdOpened()V");
                p0.onRewardedVideoAdOpened();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoAdOpened()V");
            }
        }

        public static void safedk_RewardedVideoAdListener_onRewardedVideoCompleted_e67279332c49fdc8515be10ee3f59018(RewardedVideoAdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoCompleted()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoCompleted()V");
                p0.onRewardedVideoCompleted();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoCompleted()V");
            }
        }

        public static void safedk_RewardedVideoAdListener_onRewardedVideoStarted_7e1e0ed387c051145e3f187fe4f9da84(RewardedVideoAdListener p0) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoStarted()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoStarted()V");
                p0.onRewardedVideoStarted();
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewardedVideoStarted()V");
            }
        }

        public static void safedk_RewardedVideoAdListener_onRewarded_b4e1a23c577ec1b44f12a789a3866f68(RewardedVideoAdListener p0, RewardItem p1) {
            Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewarded(Lcom/google/android/gms/ads/reward/RewardItem;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewarded(Lcom/google/android/gms/ads/reward/RewardItem;)V");
                p0.onRewarded(p1);
                startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;->onRewarded(Lcom/google/android/gms/ads/reward/RewardItem;)V");
            }
        }

        e(RewardedVideoAdListener rewardedVideoAdListener) {
            this.f1835 = rewardedVideoAdListener;
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewardedVideoAdLoaded() {
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewardedVideoAdLoaded_87648515d0330559da59a10b31000e61(this.f1835);
            }
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewardedVideoAdOpened() {
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewardedVideoAdOpened_b085f6ae85c00231c827e8c3c7cb930b(this.f1835);
            }
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewardedVideoStarted() {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.admob.g.e.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    g.m1496(g.this);
                }
            });
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewardedVideoStarted_7e1e0ed387c051145e3f187fe4f9da84(this.f1835);
            }
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewardedVideoAdClosed() {
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewardedVideoAdClosed_42757f9ba28997c4a3a33ceaf52b945a(this.f1835);
            }
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewarded(final RewardItem rewardItem) {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.admob.g.e.1
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    g.m1480(g.this);
                    g.m1479(g.this);
                    g.m1492(g.this, rewardItem);
                }
            });
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewarded_b4e1a23c577ec1b44f12a789a3866f68(this.f1835, rewardItem);
            }
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewardedVideoAdLeftApplication() {
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewardedVideoAdLeftApplication_c726ff3375afe670003ce613143ae2e5(this.f1835);
            }
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewardedVideoAdFailedToLoad(int i) {
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewardedVideoAdFailedToLoad_737ad4eeb8cf5f3b4dc8c0932e7ae623(this.f1835, i);
            }
        }

        @Override // com.google.android.gms.ads.reward.RewardedVideoAdListener
        public final void onRewardedVideoCompleted() {
            if (this.f1835 != null) {
                safedk_RewardedVideoAdListener_onRewardedVideoCompleted_e67279332c49fdc8515be10ee3f59018(this.f1835);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:46:0x013c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:71:0x0212  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1493(g gVar, JSONObject jSONObject, WebView webView, final Activity activity) {
        boolean z;
        Advertising.AdType adType;
        Object obj = null;
        if (webView == null || webView.hashCode() == gVar.f1812) {
            return;
        }
        ObjectField objectField = gVar.getAgent().getObjectField(gVar.m1481(activity), new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.g.9
            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                return objectField2.getField().getType().equals(Intent.class);
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.g.10
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj2) {
                return g.this.getAgent().getFields(obj2, true);
            }
        }, m1449(), 3);
        if (objectField != null) {
            int i = f1807 + 37;
            f1809 = i % 128;
            if (i % 2 == 0) {
            }
            if (objectField.getValue() != null) {
                int i2 = f1809 + 117;
                f1807 = i2 % 128;
                switch (i2 % 2 != 0 ? 'O' : (char) 28) {
                    case 28:
                        switch (safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0((Intent) objectField.getValue()) != null ? 'c' : 'V') {
                            case 'V':
                                z = false;
                                break;
                            default:
                                z = true;
                                break;
                        }
                        break;
                    default:
                        String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0((Intent) objectField.getValue());
                        int i3 = 47 / 0;
                        switch (strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 != null ? (char) 1 : (char) 0) {
                            case 0:
                                z = false;
                                break;
                            default:
                                z = true;
                                break;
                        }
                        break;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        gVar.f1812 = webView.hashCode();
        ObjectField objectField2 = gVar.getAgent().getObjectField(activity, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.admob.g.6

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static int f1826;

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static int f1827;

            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            private static int f1828;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/g$6;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/g$6;-><clinit>()V");
                    safedk_g$6_clinit_e0acaeb7c00b39e7ebef4b36315299b3();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/g$6;-><clinit>()V");
                }
            }

            static void safedk_g$6_clinit_e0acaeb7c00b39e7ebef4b36315299b3() {
                f1826 = 0;
                f1827 = 1;
                f1828 = 168;
            }

            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField3) {
                int i4 = f1826 + 59;
                f1827 = i4 % 128;
                if (i4 % 2 == 0) {
                }
                switch (objectField3.getField().getType().equals(String.class) ? '\t' : '^') {
                    case '^':
                        return false;
                    default:
                        if (objectField3.getValue() == null) {
                            return false;
                        }
                        int i5 = f1826 + 81;
                        f1827 = i5 % 128;
                        if (i5 % 2 == 0) {
                        }
                        switch (!((String) objectField3.getValue()).equalsIgnoreCase(m1497("ￌ\u0001\u0002\u0001\u000f\ufffe\u0014\u0002\u000f", true, 1, 267, 9).intern()) ? (char) 1 : (char) 0) {
                            case 1:
                                if (!((String) objectField3.getValue()).equalsIgnoreCase(m1497("\u0001\f\u0001\f\u000b\n�\f\u0006\u0001ￇ\u0004\ufff9", true, 11, 272, 13).intern())) {
                                    return false;
                                }
                                break;
                        }
                        int i6 = f1827 + 21;
                        f1826 = i6 % 128;
                        if (i6 % 2 == 0) {
                            return true;
                        }
                        int i7 = 24 / 0;
                        return true;
                }
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0014  */
            /* JADX WARN: Switch 'out' block B:9:0x001e for B:11:0x0021 already processed. Defaulting to fallback option. */
            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static String m1497(String str, boolean z2, int i4, int i5, int i6) {
                Object charArray;
                char[] cArr;
                int i7 = f1827 + 5;
                f1826 = i7 % 128;
                switch (i7 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        Object obj2 = null;
                        super.hashCode();
                        switch (str != null ? ' ' : (char) 3) {
                            case ' ':
                                charArray = str.toCharArray();
                                break;
                            default:
                                charArray = str;
                                break;
                        }
                        break;
                    default:
                        if (str != null) {
                            charArray = str.toCharArray();
                        } else {
                            charArray = str;
                        }
                        break;
                }
                char[] cArr2 = (char[]) charArray;
                char[] cArr3 = new char[i6];
                int i8 = 0;
                while (true) {
                    switch (i8 < i6 ? (char) 0 : (char) 1) {
                        case 1:
                            break;
                        default:
                            int i9 = f1827 + 1;
                            f1826 = i9 % 128;
                            if (i9 % 2 != 0) {
                                cArr3[i8] = (char) (i5 >>> cArr2[i8]);
                                cArr3[i8] = (char) (cArr3[i8] << f1828);
                            } else {
                                cArr3[i8] = (char) (cArr2[i8] + i5);
                                cArr3[i8] = (char) (cArr3[i8] - f1828);
                            }
                            i8++;
                            break;
                    }
                    if (i4 > 0) {
                        int i10 = f1827 + 93;
                        f1826 = i10 % 128;
                        if (i10 % 2 != 0) {
                        }
                        char[] cArr4 = new char[i6];
                        System.arraycopy(cArr3, 0, cArr4, 0, i6);
                        System.arraycopy(cArr4, 0, cArr3, i6 - i4, i4);
                        System.arraycopy(cArr4, i4, cArr3, 0, i6 - i4);
                    }
                    if (z2) {
                        cArr = new char[i6];
                        for (int i11 = 0; i11 < i6; i11++) {
                            cArr[i11] = cArr3[(i6 - i11) - 1];
                        }
                    } else {
                        cArr = cArr3;
                    }
                    String str2 = new String(cArr);
                    int i12 = f1826 + 45;
                    f1827 = i12 % 128;
                    if (i12 % 2 == 0) {
                    }
                    return str2;
                }
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.admob.g.8
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj2) {
                return g.this.getAgent().getFields(obj2, true);
            }
        }, m1449(), 5);
        String str = objectField2 != null ? (String) objectField2.getValue() : null;
        if (str != null) {
            switch (str.equalsIgnoreCase(m1486(9, (char) 31711, 157).intern()) ? 'a' : 'H') {
                case 'a':
                    int i4 = f1807 + 95;
                    f1809 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    adType = Advertising.AdType.REWARDED_VIDEO;
                    break;
                default:
                    adType = Advertising.AdType.INTERSTITIAL;
                    break;
            }
        } else {
            adType = Advertising.AdType.INTERSTITIAL;
        }
        gVar.f1814 = adType;
        if (gVar.f1814 == Advertising.AdType.REWARDED_VIDEO) {
            gVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.admob.g.7
                public static RewardedVideoAd safedk_MobileAds_getRewardedVideoAdInstance_2f5818e7feebfe52d37e9c702da77b1d(Context p0) {
                    Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/MobileAds;->getRewardedVideoAdInstance(Landroid/content/Context;)Lcom/google/android/gms/ads/reward/RewardedVideoAd;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/MobileAds;->getRewardedVideoAdInstance(Landroid/content/Context;)Lcom/google/android/gms/ads/reward/RewardedVideoAd;");
                    RewardedVideoAd rewardedVideoAdInstance = MobileAds.getRewardedVideoAdInstance(p0);
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/MobileAds;->getRewardedVideoAdInstance(Landroid/content/Context;)Lcom/google/android/gms/ads/reward/RewardedVideoAd;");
                    return rewardedVideoAdInstance;
                }

                public static RewardedVideoAdListener safedk_RewardedVideoAd_getRewardedVideoAdListener_fac0e93647691abdb06d2cda668acde1(RewardedVideoAd p0) {
                    Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAd;->getRewardedVideoAdListener()Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;");
                    if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                        return null;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAd;->getRewardedVideoAdListener()Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;");
                    RewardedVideoAdListener rewardedVideoAdListener = p0.getRewardedVideoAdListener();
                    startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAd;->getRewardedVideoAdListener()Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;");
                    return rewardedVideoAdListener;
                }

                public static void safedk_RewardedVideoAd_setRewardedVideoAdListener_88d9232cc06ad57342baeb7d3db1210b(RewardedVideoAd p0, RewardedVideoAdListener p1) {
                    Logger.d("GoogleMobileAdsAdMob|SafeDK: Call> Lcom/google/android/gms/ads/reward/RewardedVideoAd;->setRewardedVideoAdListener(Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;)V");
                    if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.j)) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure(com.safedk.android.utils.b.j, "Lcom/google/android/gms/ads/reward/RewardedVideoAd;->setRewardedVideoAdListener(Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;)V");
                        p0.setRewardedVideoAdListener(p1);
                        startTimeStats.stopMeasure("Lcom/google/android/gms/ads/reward/RewardedVideoAd;->setRewardedVideoAdListener(Lcom/google/android/gms/ads/reward/RewardedVideoAdListener;)V");
                    }
                }

                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    RewardedVideoAd rewardedVideoAdSafedk_MobileAds_getRewardedVideoAdInstance_2f5818e7feebfe52d37e9c702da77b1d = safedk_MobileAds_getRewardedVideoAdInstance_2f5818e7feebfe52d37e9c702da77b1d(activity);
                    RewardedVideoAdListener rewardedVideoAdListenerSafedk_RewardedVideoAd_getRewardedVideoAdListener_fac0e93647691abdb06d2cda668acde1 = safedk_RewardedVideoAd_getRewardedVideoAdListener_fac0e93647691abdb06d2cda668acde1(rewardedVideoAdSafedk_MobileAds_getRewardedVideoAdInstance_2f5818e7feebfe52d37e9c702da77b1d);
                    if (!(rewardedVideoAdListenerSafedk_RewardedVideoAd_getRewardedVideoAdListener_fac0e93647691abdb06d2cda668acde1 instanceof e)) {
                        safedk_RewardedVideoAd_setRewardedVideoAdListener_88d9232cc06ad57342baeb7d3db1210b(rewardedVideoAdSafedk_MobileAds_getRewardedVideoAdInstance_2f5818e7feebfe52d37e9c702da77b1d, g.this.new e(rewardedVideoAdListenerSafedk_RewardedVideoAd_getRewardedVideoAdListener_fac0e93647691abdb06d2cda668acde1));
                    }
                }
            });
        }
        gVar.f1811 = false;
        gVar.f1817 = false;
        gVar.f1815 = null;
        gVar.f1816 = gVar.getAgent().copyJSONObject(jSONObject, true);
        try {
            jSONObject.put(m1486(12, (char) 55914, 145).intern(), str);
        } catch (JSONException e2) {
        }
        try {
            Object obj2 = ((Bundle) safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).get(m1486(56, (char) 60537, 241).intern())).get(m1486(56, (char) 60537, 241).intern());
            gVar.m1461(obj2);
            gVar.f1818 = gVar.m1457(obj2);
        } catch (Exception e3) {
            gVar.getAgent().sendErrorForIntegration(m1486(32, (char) 0, 81).intern(), new StringBuilder().append(m1486(39, (char) 0, 297).intern()).append(e3.getLocalizedMessage()).toString(), m1486(5, (char) 4554, 205).intern(), e3);
        }
        gVar.m1461(webView);
        gVar.m1494(webView, 2, new HashSet());
        if (gVar.f1815 != null) {
            int i5 = f1809 + 123;
            f1807 = i5 % 128;
            if (i5 % 2 != 0) {
                Advertising.AdType adType2 = gVar.f1814;
                super.hashCode();
                switch (adType2 != null ? (char) 11 : '3') {
                    case 11:
                        if (gVar.f1818 == null) {
                        }
                    default:
                        gVar.m1494(webView, 0, new HashSet());
                        break;
                }
            } else if (gVar.f1814 != null) {
                if (gVar.f1818 == null) {
                }
            }
            gVar.m1494(webView, 0, new HashSet());
        } else {
            gVar.m1494(webView, 0, new HashSet());
        }
        gVar.sendEvent(gVar.EVENT_AD_DISPLAYED, gVar.m1459(gVar.getAgent().copyJSONObject(jSONObject), gVar.f1814, gVar.f1815, gVar.f1818));
        if (gVar.f1818 != null) {
            int i6 = f1809 + 5;
            f1807 = i6 % 128;
            if (i6 % 2 != 0) {
            }
            JSONObject jSONObject2 = gVar.m1460(gVar.f1818);
            switch (jSONObject2 != null ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    gVar.f1817 = true;
                    gVar.f1813 = gVar.getAgent().copyJSONObject(jSONObject2);
                    gVar.getAgent().copyJSONEntries(jSONObject2, gVar.f1818);
                    gVar.sendEvent(gVar.EVENT_IMP_EXTRA, gVar.m1459(gVar.getAgent().copyJSONObject(jSONObject), gVar.f1814, gVar.f1815, jSONObject2));
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1482(g gVar, final JSONObject jSONObject) {
        int i = f1807 + 77;
        f1809 = i % 128;
        if (i % 2 == 0) {
        }
        if (!jSONObject.has(gVar.EVENT_KEY_FINAL_URL)) {
            int i2 = f1809 + 119;
            f1807 = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 88 / 0;
                switch (!jSONObject.has(gVar.EVENT_KEY_DESTINATION_URL) ? '%' : (char) 22) {
                    case 22:
                        break;
                    default:
                        if (!jSONObject.has(gVar.EVENT_KEY_ADVERTISER_ID)) {
                            return;
                        }
                        break;
                }
            } else {
                switch (!jSONObject.has(gVar.EVENT_KEY_DESTINATION_URL) ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        if (!jSONObject.has(gVar.EVENT_KEY_ADVERTISER_ID)) {
                            return;
                        }
                        break;
                }
            }
        }
        gVar.getAgent().getConnectorHandler().postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.integrations.admob.g.1
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                if (g.m1487(g.this) == null) {
                    g.this.getAgent().getConnectorHandler().postDelayed(this, 100L);
                } else if (!g.m1483(g.this)) {
                    g.m1495(g.this);
                    g.m1491(g.this, g.this.getAgent().copyJSONObject(jSONObject));
                    g.m1484(g.this).remove(g.this.EVENT_KEY_TIMESTAMP);
                    g.this.sendEvent(g.this.EVENT_IMP_EXTRA, g.this.m1459(jSONObject, g.m1490(g.this), g.m1487(g.this), null));
                }
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1485(g gVar, JSONObject jSONObject) {
        int i = f1809 + 125;
        f1807 = i % 128;
        if (i % 2 != 0) {
        }
        gVar.m1462(jSONObject, gVar.f1814, gVar.f1815, gVar.f1818, gVar.f1813);
        int i2 = f1807 + 93;
        f1809 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1489(g gVar, JSONObject jSONObject) {
        Object[] objArr = null;
        if (gVar.f1814 != null) {
            int i = f1807 + 101;
            f1809 = i % 128;
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    switch (gVar.f1814 == Advertising.AdType.REWARDED_VIDEO ? (char) 21 : '4') {
                        case '4':
                            break;
                        default:
                            if (!gVar.f1811) {
                                gVar.sendEvent(gVar.EVENT_VIDEO_SKIPPED, gVar.m1459(gVar.getAgent().copyJSONObject(gVar.f1816), gVar.f1814, gVar.f1815, gVar.f1818));
                            }
                            break;
                    }
                    break;
                default:
                    Advertising.AdType adType = gVar.f1814;
                    Advertising.AdType adType2 = Advertising.AdType.REWARDED_VIDEO;
                    int length = objArr.length;
                    if (adType == adType2) {
                        if (!gVar.f1811) {
                            gVar.sendEvent(gVar.EVENT_VIDEO_SKIPPED, gVar.m1459(gVar.getAgent().copyJSONObject(gVar.f1816), gVar.f1814, gVar.f1815, gVar.f1818));
                        }
                    }
                    break;
            }
            jSONObject.remove(gVar.EVENT_KEY_TIMESTAMP);
            switch (gVar.f1813 == null ? (char) 0 : (char) 1) {
                case 0:
                    break;
                default:
                    gVar.getAgent().copyJSONEntries(jSONObject, gVar.f1813);
                    break;
            }
            gVar.sendEvent(gVar.EVENT_AD_CLOSED, gVar.m1459(jSONObject, gVar.f1814, gVar.f1815, gVar.f1818));
            gVar.f1815 = null;
            gVar.f1814 = null;
            gVar.f1818 = null;
            gVar.f1813 = null;
        }
        int i2 = f1807 + 31;
        f1809 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    static /* synthetic */ void m1496(g gVar) {
        int i = f1809 + 103;
        f1807 = i % 128;
        if (i % 2 != 0) {
        }
        gVar.sendEvent(gVar.EVENT_VIDEO_STARTED, gVar.m1459(gVar.getAgent().copyJSONObject(gVar.f1816), gVar.f1814, gVar.f1815, gVar.f1818));
        int i2 = f1807 + 109;
        f1809 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static /* synthetic */ void m1479(g gVar) {
        int i = f1809 + 125;
        f1807 = i % 128;
        if (i % 2 != 0) {
        }
        JSONObject jSONObjectCopyJSONObject = gVar.getAgent().copyJSONObject(gVar.f1816);
        switch (gVar.f1813 != null ? 'L' : (char) 3) {
            case 3:
                break;
            default:
                gVar.getAgent().copyJSONEntries(jSONObjectCopyJSONObject, gVar.f1813);
                break;
        }
        gVar.sendEvent(gVar.EVENT_VIDEO_COMPLETED, gVar.m1459(jSONObjectCopyJSONObject, gVar.f1814, gVar.f1815, gVar.f1818));
        int i2 = f1807 + 65;
        f1809 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.soomla.traceback.integrations.admob.g] */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1492(g gVar, RewardItem rewardItem) {
        int i = f1807 + 37;
        f1809 = i % 128;
        ?? r0 = i % 2 == 0 ? 82 : 9;
        try {
            switch (r0) {
                case 82:
                    JSONObject jSONObjectCopyJSONObject = gVar.getAgent().copyJSONObject(((g) gVar).f1816);
                    jSONObjectCopyJSONObject.put(gVar.EVENT_KEY_REWARD, safedk_RewardItem_getAmount_c81837b2d7af9386aaebc7de98a41aab(rewardItem));
                    jSONObjectCopyJSONObject.put(gVar.EVENT_KEY_REWARD_TYPE, safedk_RewardItem_getType_2a6c69612e09e06a3014a699273f7f5e(rewardItem));
                    Object obj = null;
                    super.hashCode();
                    r0 = jSONObjectCopyJSONObject;
                    break;
                default:
                    JSONObject jSONObjectCopyJSONObject2 = gVar.getAgent().copyJSONObject(((g) gVar).f1816);
                    jSONObjectCopyJSONObject2.put(gVar.EVENT_KEY_REWARD, safedk_RewardItem_getAmount_c81837b2d7af9386aaebc7de98a41aab(rewardItem));
                    jSONObjectCopyJSONObject2.put(gVar.EVENT_KEY_REWARD_TYPE, safedk_RewardItem_getType_2a6c69612e09e06a3014a699273f7f5e(rewardItem));
                    r0 = jSONObjectCopyJSONObject2;
                    break;
            }
        } catch (JSONException e2) {
            LogUtils.LogError(m1486(32, (char) 0, 81).intern(), m1486(31, (char) 0, 210).intern(), e2);
        }
        gVar.sendEvent(gVar.EVENT_AD_REWARDED, gVar.m1459(r0, ((g) gVar).f1814, ((g) gVar).f1815, ((g) gVar).f1818));
        int i2 = f1809 + 75;
        f1807 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1486(int i, char c, int i2) {
        int i3;
        char[] cArr = new char[i];
        int i4 = 0;
        int i5 = f1807 + 1;
        f1809 = i5 % 128;
        if (i5 % 2 == 0) {
        }
        while (true) {
            switch (i4 < i ? '[' : (char) 14) {
                case '[':
                    int i6 = f1807 + 91;
                    f1809 = i6 % 128;
                    if (i6 % 2 == 0) {
                        cArr[i4] = (char) ((((long) f1808[i2 * i4]) * (((long) i4) % f1810)) + ((long) c));
                        i3 = i4 + 13;
                    } else {
                        cArr[i4] = (char) ((((long) f1808[i2 + i4]) ^ (((long) i4) * f1810)) ^ ((long) c));
                        i3 = i4 + 1;
                    }
                    i4 = i3;
                    break;
            }
            String str = new String(cArr);
            int i7 = f1807 + 99;
            f1809 = i7 % 128;
            switch (i7 % 2 == 0 ? '+' : '\t') {
                case '+':
                    Object obj = null;
                    super.hashCode();
                default:
                    return str;
            }
        }
    }
}
