package com.soomla.traceback.integrations.mopub;

import android.view.View;
import com.mopub.nativeads.BaseNativeAd;
import com.mopub.nativeads.NativeAd;
import com.mopub.nativeads.TBNativeAdViewHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.SafeRunnable;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
final class l extends o {

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.mopub.l$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass5 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f2322;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f2323;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int[] f2324;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/l$5;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/l$5;-><clinit>()V");
                safedk_l$5_clinit_dfc92c44a38c7cb95c71ae34b81b5d2e();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/l$5;-><clinit>()V");
            }
        }

        /* JADX INFO: renamed from: safedk_TBNativeAdViewHelper_ˏ_61cbd925d4e040e6fd88901b616e4c3f, reason: contains not printable characters */
        public static Class m1803safedk_TBNativeAdViewHelper__61cbd925d4e040e6fd88901b616e4c3f() {
            Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/TBNativeAdViewHelper;->ˏ()Ljava/lang/Class;");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return (Class) DexBridge.generateEmptyObject("Ljava/lang/Class;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/TBNativeAdViewHelper;->ˏ()Ljava/lang/Class;");
            Class clsM573 = TBNativeAdViewHelper.m573();
            startTimeStats.stopMeasure("Lcom/mopub/nativeads/TBNativeAdViewHelper;->ˏ()Ljava/lang/Class;");
            return clsM573;
        }

        static void safedk_l$5_clinit_dfc92c44a38c7cb95c71ae34b81b5d2e() {
            f2322 = 0;
            f2323 = 1;
            f2324 = new int[]{-927530403, 921945811, -968836185, -1789136329, 1788247830, -1206828413, -1605033455, 849535240, 1676020128, -1416227338, -990402243, -707431131, -644606995, 1530372394, -1712493686, -2065980696, -16374709, -1007292679};
        }

        AnonymousClass5() {
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            try {
                Field firstFieldOfType = l.this.getAgent().getFirstFieldOfType(m1803safedk_TBNativeAdViewHelper__61cbd925d4e040e6fd88901b616e4c3f(), WeakHashMap.class, 8, 0);
                firstFieldOfType.setAccessible(true);
                firstFieldOfType.set(null, new WeakHashMap<View, NativeAd>((WeakHashMap) firstFieldOfType.get(null)) { // from class: com.soomla.traceback.integrations.mopub.l.5.5
                    @Override // java.util.WeakHashMap, java.util.AbstractMap, java.util.Map
                    public final /* synthetic */ Object put(Object obj, Object obj2) {
                        final NativeAd nativeAd = (NativeAd) obj2;
                        l.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.l.5.5.3
                            public static BaseNativeAd safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(NativeAd p0) {
                                Logger.d("MoPub|SafeDK: Call> Lcom/mopub/nativeads/NativeAd;->getBaseNativeAd()Lcom/mopub/nativeads/BaseNativeAd;");
                                if (!DexBridge.isSDKEnabled("com.mopub")) {
                                    return null;
                                }
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.mopub", "Lcom/mopub/nativeads/NativeAd;->getBaseNativeAd()Lcom/mopub/nativeads/BaseNativeAd;");
                                BaseNativeAd baseNativeAd = p0.getBaseNativeAd();
                                startTimeStats.stopMeasure("Lcom/mopub/nativeads/NativeAd;->getBaseNativeAd()Lcom/mopub/nativeads/BaseNativeAd;");
                                return baseNativeAd;
                            }

                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                if (nativeAd != null) {
                                    l lVar = l.this;
                                    lVar.postOnMainThread(new o.AnonymousClass3(safedk_NativeAd_getBaseNativeAd_819391b69adceb8a897e95985eb6e794(nativeAd)));
                                }
                            }
                        });
                        return (NativeAd) super.put((View) obj, nativeAd);
                    }
                });
                int i = f2322 + 119;
                f2323 = i % 128;
                if (i % 2 == 0) {
                }
            } catch (Throwable th) {
                l.this.getAgent().sendErrorForIntegration(m1804(new int[]{1793359260, 986179058, 2103658795, -835246943, 1328287456, -1216676089, -347882861, -1263543463, -1820234559, 379325436, -1018239105, 1419355682, -1734834435, 1134335855, 1395359791, 264254037, 369926279, 939072656}, 36).intern(), m1804(new int[]{1051835644, -1000188367, 390461155, 1924025269, -1259038347, 1364385226, 1746562411, -175625114, 1324228224, 147469780, -43055150, 1411459049, -1698517547, 565429572}, 27).intern(), m1804(new int[]{-1373442131, 1008347887, 969944669, -262722569}, 5).intern(), th);
            }
        }

        /* JADX WARN: Switch 'out' block B:7:0x0027 for B:10:0x002b already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static String m1804(int[] iArr, int i) {
            char[] cArr;
            char[] cArr2;
            int i2;
            int[] iArr2;
            int i3 = f2323 + 81;
            f2322 = i3 % 128;
            switch (i3 % 2 != 0 ? (char) 14 : '1') {
                case '1':
                    cArr = new char[4];
                    cArr2 = new char[iArr.length << 1];
                    i2 = 0;
                    iArr2 = (int[]) f2324.clone();
                    break;
                default:
                    cArr = new char[5];
                    cArr2 = new char[iArr.length % 0];
                    i2 = 1;
                    iArr2 = (int[]) f2324.clone();
                    break;
            }
            while (true) {
                switch (i2 < iArr.length ? (char) 0 : (char) 1) {
                    case 0:
                        int i4 = f2322 + 35;
                        f2323 = i4 % 128;
                        if (i4 % 2 == 0) {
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
                return new String(cArr2, 0, i);
            }
        }
    }

    l(p pVar) {
        super(pVar);
        runOnMainThread(new AnonymousClass5());
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
    }
}
