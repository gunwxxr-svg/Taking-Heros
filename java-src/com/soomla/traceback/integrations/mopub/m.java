package com.soomla.traceback.integrations.mopub;

import android.view.View;
import android.view.ViewGroup;
import com.mopub.nativeads.BaseNativeAd;
import com.mopub.nativeads.ClickInterface;
import com.mopub.nativeads.MediaLayout;
import com.mopub.nativeads.MoPubAdRenderer;
import com.mopub.nativeads.MoPubCustomEventVideoNative;
import com.mopub.nativeads.MoPubStaticNativeAdRenderer;
import com.mopub.nativeads.MoPubVideoNativeAdRenderer;
import com.mopub.nativeads.NativeAd;
import com.mopub.nativeads.NativeClickHandler;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.ViewFilter;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class m extends o {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f2329;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static long f2330;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char[] f2331;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Field f2332;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Field f2333;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f2334;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f2335;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/m;-><clinit>()V");
            safedk_m_clinit_5641318dfeaf774b1788bd67d977ae2f();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/m;-><clinit>()V");
        }
    }

    public static MoPubAdRenderer safedk_NativeAd_getMoPubAdRenderer_be8c96aac3808cca605d4ff2b4e98d8b(NativeAd p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/NativeAd;->getMoPubAdRenderer()Lcom/mopub/nativeads/MoPubAdRenderer;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAd;->getMoPubAdRenderer()Lcom/mopub/nativeads/MoPubAdRenderer;");
        MoPubAdRenderer moPubAdRenderer = p0.getMoPubAdRenderer();
        startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAd;->getMoPubAdRenderer()Lcom/mopub/nativeads/MoPubAdRenderer;");
        return moPubAdRenderer;
    }

    static void safedk_m_clinit_5641318dfeaf774b1788bd67d977ae2f() {
        f2334 = 0;
        f2329 = 1;
        f2330 = -1609005417551424316L;
        f2331 = new char[]{58417, 19305, 24463, 25340, 29981, 6230, 11454, 14301, 55820, 60781, 61878, 34025, 12033, 15296, 1726, 4421, 31765, 18627, 21435, 48720, 35105, 38391, 57531, 52034, 54833, 8953, 3517, 'i', 5290, 10748, 15913, 21367, 26534, 31993, 37160, 42569, 47755, 53190, 58407, 63829, 3469, 'i', 5303, 10694, 15917, 21348, 26557, 31982, 37177, 42593, 47744, 33518, 38461, 43895, 48293, 53758, 58683, 65133, 5046, 9433, 'f', 5293, 10724, 15928, 21365, 26534, 31963, 37168, 42561, 47767, 53211, 'f', 5293, 10724, 15928, 21365, 26534, 31957, 37177, 42580, 47756, 53191, 58376, 20625, 'S', 5259, 10695, 15873, 21340, 26517, 31928, 37137, 42575, 47796, 53213, 58382, 63870, 3477, 8908, 14101, 19510, 24929, 30084, 35557, 40739, 46176, 51389, 56818, 61957, 1878, 62600, 57467, 56631, 51950, 42927, 37689, 34870, 26083, 21128, 20040, 15121, 4296, 3475, 63838, 54869, 50114, 47336, 38333, 33136, 32305, 27581, 16553, 15476, 10531, 1740, 62340, 61270, 50267, 45469, ' ', 5353, 10664, 'E', 5302, 10746, 15907, 21346, 26612, 31999, 37177, 42580, 47760, 53185, 58370, 63831, 3540, 8918, 14109, 19508, 24941, 30142, 35561, 40816, 46197, 51388, 56764, 61958, 1878, 7047, 12481, 17744, 23106, 28305, 33753, 39159, 6279, 3169, 12562, 9971, 19384, 2885, 8118, 8954, 13603, 22626, 27892, 30699, 39481, 44372, 45456, 50369, 61186, 62039, 1748, 10734, 15381, 18213, 27251, 32384, 33251, 37948, 49008, 50109, 55022, 63789, 3141, 4248, 15244, 19996, 20829, 25995, 35016, 37861, 42538, 51565, 56766};
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ BaseNativeAd m1807(m mVar, ViewGroup viewGroup) {
        BaseNativeAd baseNativeAdM1812;
        int i = f2334 + 9;
        f2329 = i % 128;
        switch (i % 2 == 0 ? '#' : '1') {
            case '#':
                baseNativeAdM1812 = mVar.m1812(viewGroup);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                baseNativeAdM1812 = mVar.m1812(viewGroup);
                break;
        }
        int i2 = f2329 + 53;
        f2334 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return baseNativeAdM1812;
    }

    m(p pVar, boolean z) {
        super(pVar);
        this.f2335 = z;
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        getAgent().setupViewListeners(m1805(), new ViewFilter() { // from class: com.soomla.traceback.integrations.mopub.m.3
            @Override // com.soomla.traceback.ViewFilter
            public final boolean shouldKeep(View view) {
                return m.m1809(m.this, view);
            }
        });
        int i = f2329 + 73;
        f2334 = i % 128;
        if (i % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1808((char) 58379, 0, 1).intern()).append(m1808((char) 19236, 1, 11).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.m.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                m.m1813(m.this, (ViewGroup) getParam(0, objArr));
            }
        });
        int i = f2334 + 23;
        f2329 = i % 128;
        if (i % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2334 + 65;
        f2329 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                getAgent().removeViewListeners(m1805());
                int i2 = 18 / 0;
                break;
            default:
                getAgent().removeViewListeners(m1805());
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static JSONObject m1805() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1808((char) 12128, 12, 15).intern(), ViewGroup.class.getName());
            jSONObject.put(m1808((char) 0, 27, 14).intern(), m1808((char) 19236, 1, 11).intern());
            jSONObject.put(m1808((char) 0, 41, 10).intern(), true);
            jSONObject.put(m1808((char) 33436, 51, 9).intern(), true);
            jSONObject.put(m1808((char) 0, 60, 11).intern(), TracebackMoPub.class.getName());
            jSONObject.put(m1808((char) 0, 71, 12).intern(), m1808((char) 20720, 83, 1).intern());
        } catch (JSONException e) {
            LogUtils.LogError(m1808((char) 0, 84, 26).intern(), new StringBuilder().append(m1808((char) 62669, 110, 29).intern()).append(e).append(m1808((char) 0, 139, 3).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i = f2329 + 17;
        f2334 = i % 128;
        if (i % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m1806(View.OnClickListener onClickListener) {
        int i;
        if (onClickListener != null) {
            switch (onClickListener.getClass().getEnclosingClass() != null ? ']' : 'O') {
                case ']':
                    int i2 = f2329 + 29;
                    f2334 = i2 % 128;
                    if (i2 % 2 == 0) {
                        switch (onClickListener.getClass().getEnclosingClass().equals(NativeClickHandler.class) ? (char) 28 : (char) 0) {
                            case 28:
                                i = f2329 + 17;
                                f2334 = i % 128;
                                if (i % 2 != 0) {
                                }
                                return true;
                        }
                    }
                    boolean zEquals = onClickListener.getClass().getEnclosingClass().equals(NativeClickHandler.class);
                    Object[] objArr = null;
                    int length = objArr.length;
                    switch (zEquals ? (char) 1 : (char) 0) {
                        case 0:
                            break;
                        default:
                            i = f2329 + 17;
                            f2334 = i % 128;
                            if (i % 2 != 0) {
                            }
                            return true;
                    }
                    break;
            }
        }
        int i3 = f2329 + 47;
        f2334 = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        int i4 = 38 / 0;
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean m1810(View.OnClickListener onClickListener) {
        int i = f2329 + 99;
        f2334 = i % 128;
        if (i % 2 != 0) {
        }
        switch (onClickListener != null ? (char) 7 : (char) 3) {
            case 3:
                break;
            default:
                int i2 = f2334 + 113;
                f2329 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                    case 1:
                        if (onClickListener.getClass().getEnclosingClass() != null) {
                            if (onClickListener.getClass().getEnclosingClass().equals(MoPubCustomEventVideoNative.MoPubVideoNativeAd.class)) {
                                return true;
                            }
                        }
                        break;
                    default:
                        Class<?> enclosingClass = onClickListener.getClass().getEnclosingClass();
                        Object obj = null;
                        super.hashCode();
                        switch (enclosingClass != null ? (char) 1 : (char) 0) {
                            case 0:
                                break;
                            default:
                                if (onClickListener.getClass().getEnclosingClass().equals(MoPubCustomEventVideoNative.MoPubVideoNativeAd.class)) {
                                    return true;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
        int i3 = f2334 + 47;
        f2329 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private BaseNativeAd m1812(ViewGroup viewGroup) {
        int i = f2329 + 113;
        f2334 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            View.OnClickListener onClickListener = getAgent().getOnClickListener(viewGroup);
            switch (m1806(onClickListener) ? (char) 11 : 'H') {
                case 'H':
                    switch (m1810(onClickListener) ? (char) 18 : 'H') {
                        case 'H':
                            break;
                        default:
                            if (f2333 == null) {
                                Field firstFieldOfType = getAgent().getFirstFieldOfType(onClickListener, MoPubCustomEventVideoNative.MoPubVideoNativeAd.class);
                                f2333 = firstFieldOfType;
                                switch (firstFieldOfType == null ? (char) 0 : (char) 1) {
                                    case 0:
                                        return null;
                                }
                            }
                            BaseNativeAd baseNativeAd = (BaseNativeAd) f2333.get(onClickListener);
                            int i2 = f2329 + 35;
                            f2334 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            return baseNativeAd;
                    }
                    break;
                default:
                    if (f2332 == null) {
                        int i3 = f2329 + 43;
                        f2334 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        Field firstFieldOfType2 = getAgent().getFirstFieldOfType(onClickListener, ClickInterface.class);
                        f2332 = firstFieldOfType2;
                        switch (firstFieldOfType2 == null ? (char) 0 : (char) 1) {
                            case 1:
                                f2332.setAccessible(true);
                                break;
                            default:
                                return null;
                        }
                    }
                    BaseNativeAd baseNativeAd2 = (BaseNativeAd) f2332.get(onClickListener);
                    int i4 = f2329 + 67;
                    f2334 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    return baseNativeAd2;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1808((char) 0, 84, 26).intern(), m1808((char) 0, 142, 33).intern(), m1808((char) 6346, 175, 5).intern(), e);
        }
        return null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ boolean m1809(m mVar, View view) {
        if (view instanceof ViewGroup) {
            int i = f2334 + 63;
            f2329 = i % 128;
            if (i % 2 == 0) {
            }
            if (mVar.f2335) {
                switch (!(view instanceof MediaLayout) ? 'Y' : 'P') {
                }
            }
            View.OnClickListener onClickListener = mVar.getAgent().getOnClickListener((ViewGroup) view);
            switch (!m1806(onClickListener) ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    if (!m1810(onClickListener)) {
                        int i2 = f2334 + 123;
                        f2329 = i2 % 128;
                        if (i2 % 2 != 0) {
                            return false;
                        }
                        int i3 = 62 / 0;
                        return false;
                    }
                    break;
            }
            return true;
        }
        int i4 = f2329 + 69;
        f2334 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1813(m mVar, final ViewGroup viewGroup) {
        mVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.m.1
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                BaseNativeAd baseNativeAdM1807 = m.m1807(m.this, viewGroup);
                if (baseNativeAdM1807 != null) {
                    m.m1811(m.this, m.this.m1858(baseNativeAdM1807));
                    m mVar2 = m.this;
                    mVar2.postOnMainThread(new o.AnonymousClass3(baseNativeAdM1807));
                }
            }
        });
        int i = f2329 + 81;
        f2334 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1811(m mVar, NativeAd nativeAd) {
        try {
            MoPubAdRenderer moPubAdRendererSafedk_NativeAd_getMoPubAdRenderer_be8c96aac3808cca605d4ff2b4e98d8b = safedk_NativeAd_getMoPubAdRenderer_be8c96aac3808cca605d4ff2b4e98d8b(nativeAd);
            Field firstFieldOfType = null;
            switch (moPubAdRendererSafedk_NativeAd_getMoPubAdRenderer_be8c96aac3808cca605d4ff2b4e98d8b instanceof MoPubStaticNativeAdRenderer ? (char) 15 : (char) 29) {
                case 29:
                    switch (moPubAdRendererSafedk_NativeAd_getMoPubAdRenderer_be8c96aac3808cca605d4ff2b4e98d8b instanceof MoPubVideoNativeAdRenderer ? 'Z' : ',') {
                        case 'Z':
                            int i = f2334 + 121;
                            f2329 = i % 128;
                            if (i % 2 == 0) {
                            }
                            firstFieldOfType = mVar.getAgent().getFirstFieldOfType(MoPubVideoNativeAdRenderer.class, WeakHashMap.class);
                            break;
                    }
                    break;
                default:
                    Field firstFieldOfType2 = mVar.getAgent().getFirstFieldOfType(MoPubStaticNativeAdRenderer.class, WeakHashMap.class);
                    int i2 = f2329 + 65;
                    f2334 = i2 % 128;
                    firstFieldOfType = i2 % 2 == 0 ? firstFieldOfType2 : firstFieldOfType2;
                    break;
            }
            firstFieldOfType.set(moPubAdRendererSafedk_NativeAd_getMoPubAdRenderer_be8c96aac3808cca605d4ff2b4e98d8b, new WeakHashMap<ViewGroup, Object>((WeakHashMap) firstFieldOfType.get(moPubAdRendererSafedk_NativeAd_getMoPubAdRenderer_be8c96aac3808cca605d4ff2b4e98d8b)) { // from class: com.soomla.traceback.integrations.mopub.m.5
                @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
                public final /* synthetic */ Object put(Object obj, Object obj2) {
                    ViewGroup viewGroup = (ViewGroup) obj;
                    final WeakReference weakReference = new WeakReference(viewGroup);
                    final FrameListener frameListener = new FrameListener() { // from class: com.soomla.traceback.integrations.mopub.m.5.1
                        @Override // com.soomla.traceback.FrameListener
                        public final void onFrameChanged() {
                            ViewGroup viewGroup2 = (ViewGroup) weakReference.get();
                            if (viewGroup2 != null) {
                                BaseNativeAd baseNativeAdM1807 = m.m1807(m.this, viewGroup2);
                                if (baseNativeAdM1807 != null) {
                                    m.this.m1859(baseNativeAdM1807);
                                    return;
                                }
                                return;
                            }
                            m.this.getAgent().removeFrameListener(this);
                        }
                    };
                    m.this.getAgent().setupFrameListener(frameListener);
                    viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.soomla.traceback.integrations.mopub.m.5.2
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            m.this.getAgent().setupFrameListener(frameListener);
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                            m.this.getAgent().removeFrameListener(frameListener);
                        }
                    });
                    return super.put(viewGroup, obj2);
                }
            });
        } catch (Exception e) {
            mVar.getAgent().sendErrorForIntegration(m1808((char) 0, 84, 26).intern(), m1808((char) 2816, 180, 36).intern(), m1808((char) 6346, 175, 5).intern(), e);
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1808(char c, int i, int i2) {
        char[] cArr;
        int i3 = f2334 + 39;
        f2329 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                cArr = new char[i2];
                break;
            default:
                cArr = new char[i2];
                break;
        }
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? 'O' : 'a') {
                case 'a':
                    String str = new String(cArr);
                    int i5 = f2334 + 29;
                    f2329 = i5 % 128;
                    if (i5 % 2 != 0) {
                        return str;
                    }
                    int i6 = 13 / 0;
                    return str;
                default:
                    cArr[i4] = (char) ((((long) f2331[i + i4]) ^ (((long) i4) * f2330)) ^ ((long) c));
                    i4++;
                    break;
            }
        }
    }
}
