package com.soomla.traceback.integrations.unityads;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import com.unity3d.ads2.UnityAds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g extends SoomlaConnector {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private List<SoomlaConnector> f2540;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g(Context context, IAgent iAgent) {
        c aVar;
        super(context, iAgent);
        byte b2 = 0;
        this.f2540 = new ArrayList();
        this.f2540.add(new j(context, iAgent));
        if (getAgent().isProde()) {
            aVar = new b(b2);
        } else {
            aVar = new a(b2);
        }
        if (c.m1932(aVar)) {
            this.f2540.add(new com.soomla.traceback.integrations.unityads.c(context, iAgent));
        }
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        Iterator<SoomlaConnector> it = this.f2540.iterator();
        while (it.hasNext()) {
            it.next().initialize();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        return this.f2540.get(0).getConnectorName();
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        return this.f2540.get(0).getConnectorDisplayName();
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        return this.f2540.get(0).getConnectorVersion();
    }

    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        return this.f2540.get(0).getSdkVersion();
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        return this.f2540.get(0).getMinAgentVersion();
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        return this.f2540.get(0).getMinSdkVersion();
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        return this.f2540.get(0).getMaxSdkVersion();
    }

    @Override // com.soomla.traceback.i.p, com.soomla.traceback.IConnector
    public void shutdown() {
        Iterator<SoomlaConnector> it = this.f2540.iterator();
        while (it.hasNext()) {
            it.next().shutdown();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static abstract class c {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f2544;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f2545;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static int f2546;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/g$c;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/g$c;-><clinit>()V");
                safedk_g$c_clinit_1ad45cb7f30ea672a8cb839a6e65fb07();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/g$c;-><clinit>()V");
            }
        }

        static void safedk_g$c_clinit_1ad45cb7f30ea672a8cb839a6e65fb07() {
            f2545 = 0;
            f2546 = 1;
            f2544 = 197;
        }

        /* JADX INFO: renamed from: ˊ */
        abstract Class mo1930() throws ClassNotFoundException;

        private c() {
        }

        /* synthetic */ c(byte b) {
            this();
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        static /* synthetic */ boolean m1932(c cVar) {
            int i = f2546 + 69;
            f2545 = i % 128;
            switch (i % 2 != 0 ? '9' : 'I') {
                case '9':
                    boolean zM1933 = cVar.m1933();
                    Object[] objArr = null;
                    int length = objArr.length;
                    return zM1933;
                default:
                    return cVar.m1933();
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private boolean m1933() {
            boolean z = false;
            int i = f2545 + 87;
            f2546 = i % 128;
            try {
                switch (i % 2 == 0 ? '$' : 'F') {
                    case '$':
                        mo1930();
                        LogUtils.LogDebug(m1931(false, 10498, 96, 108, "\u0015\u001a￢\u0005\u0014￤\u0010\u000f\u000f\u0006\u0004\u0015\u0010\u0013￮\u0002\u000f\u0002\b\u0006\u0013\ufff4\ufff0\ufff0￮￭￢\uffc1\ufff6\u000f\n").intern(), m1931(false, 6323, 2, 35, "\u0005\u0016\u0007\u0006￣\u0012\u0006\u000eￂ\ufff7\u0010\u000b\u0016\u001b￣\u0006\u0015ￂ\u0015\u0006\rￂ\u0006\u0007\u0016\u0007").intern());
                        break;
                    default:
                        mo1930();
                        LogUtils.LogDebug(m1931(false, 292, 21, 31, "\u0015\u001a￢\u0005\u0014￤\u0010\u000f\u000f\u0006\u0004\u0015\u0010\u0013￮\u0002\u000f\u0002\b\u0006\u0013\ufff4\ufff0\ufff0￮￭￢\uffc1\ufff6\u000f\n").intern(), m1931(false, 291, 4, 26, "\u0005\u0016\u0007\u0006￣\u0012\u0006\u000eￂ\ufff7\u0010\u000b\u0016\u001b￣\u0006\u0015ￂ\u0015\u0006\rￂ\u0006\u0007\u0016\u0007").intern());
                        z = true;
                        break;
                }
                int i2 = f2545 + 45;
                f2546 = i2 % 128;
                switch (i2 % 2 == 0 ? 'b' : '3') {
                    case 'b':
                        Object obj = null;
                        super.hashCode();
                    default:
                        return z;
                }
            } catch (Throwable th) {
                LogUtils.LogDebug(m1931(z, 292, 21, 31, "\u0015\u001a￢\u0005\u0014￤\u0010\u000f\u000f\u0006\u0004\u0015\u0010\u0013￮\u0002\u000f\u0002\b\u0006\u0013\ufff4\ufff0\ufff0￮￭￢\uffc1\ufff6\u000f\n").intern(), m1931(z, 291, 19, 31, "\u0015ￂ\u0015\u0006\rￂ\u0010\u0011\u0016ￂ\u0003\u0018\u0003\u000b\u000e\u0003\u0004\u000e\u0007￣\u0012\u0006\u000eￂ\ufff7\u0010\u000b\u0016\u001b￣\u0006").intern());
            }
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static String m1931(boolean z, int i, int i2, int i3, String str) {
            char[] charArray;
            char[] cArr;
            switch (str != null ? (char) 1 : (char) 0) {
                case 0:
                    charArray = str;
                    break;
                default:
                    charArray = str.toCharArray();
                    break;
            }
            char[] cArr2 = charArray;
            char[] cArr3 = new char[i3];
            int i4 = 0;
            while (true) {
                switch (i4 < i3 ? (char) 0 : (char) 1) {
                    case 0:
                        cArr3[i4] = (char) (cArr2[i4] + i);
                        cArr3[i4] = (char) (cArr3[i4] - f2544);
                        i4++;
                        break;
                    default:
                        if (i2 > 0) {
                            char[] cArr4 = new char[i3];
                            System.arraycopy(cArr3, 0, cArr4, 0, i3);
                            System.arraycopy(cArr4, 0, cArr3, i3 - i2, i2);
                            System.arraycopy(cArr4, i2, cArr3, 0, i3 - i2);
                        }
                        if (z) {
                            int i5 = f2545 + 15;
                            f2546 = i5 % 128;
                            cArr = i5 % 2 == 0 ? new char[i3] : new char[i3];
                            for (int i6 = 0; i6 < i3; i6++) {
                                int i7 = f2546 + 121;
                                f2545 = i7 % 128;
                                if (i7 % 2 != 0) {
                                }
                                cArr[i6] = cArr3[(i3 - i6) - 1];
                            }
                        } else {
                            cArr = cArr3;
                        }
                        String str2 = new String(cArr);
                        int i8 = f2545 + 31;
                        f2546 = i8 % 128;
                        if (i8 % 2 == 0) {
                        }
                        return str2;
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class b extends c {
        private b() {
            super((byte) 0);
        }

        /* synthetic */ b(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.unityads.g.c
        /* JADX INFO: renamed from: ˊ */
        public final Class mo1930() {
            return UnityAds.class;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class a extends c {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f2541;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static long f2542;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int f2543;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/g$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/g$a;-><clinit>()V");
                safedk_g$a_clinit_c0fabae5f00e1d6f21226174f9395d0b();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/g$a;-><clinit>()V");
            }
        }

        static void safedk_g$a_clinit_c0fabae5f00e1d6f21226174f9395d0b() {
            f2541 = 0;
            f2543 = 1;
            f2542 = -5671082377706965787L;
        }

        private a() {
            super((byte) 0);
        }

        /* synthetic */ a(byte b) {
            this();
        }

        @Override // com.soomla.traceback.integrations.unityads.g.c
        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        public final Class mo1930() throws ClassNotFoundException {
            int i = f2543 + 37;
            f2541 = i % 128;
            if (i % 2 != 0) {
            }
            Class<?> cls = Class.forName(m1929("衻ﳽ摼\uedf9唧\udef7䙩쿑㝉룏‘꧈ᄏ骻Ȼ讣\uf367擠\uec16喪\udd10䚆츎㞩뼉ₕ").intern());
            int i2 = f2543 + 119;
            f2541 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return cls;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0019  */
        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static String m1929(String str) {
            Object charArray;
            int i = 1;
            int i2 = f2543 + 53;
            f2541 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                case 1:
                    Object obj = null;
                    super.hashCode();
                    if (str != null) {
                        charArray = str.toCharArray();
                    } else {
                        charArray = str;
                    }
                    break;
                default:
                    switch (str != null ? (char) 22 : 'Y') {
                        case 'Y':
                            charArray = str;
                            break;
                        default:
                            charArray = str.toCharArray();
                            break;
                    }
                    break;
            }
            char[] cArr = (char[]) charArray;
            char c = cArr[0];
            char[] cArr2 = new char[cArr.length - 1];
            while (true) {
                switch (i < cArr.length ? '4' : 'T') {
                    case 'T':
                        String str2 = new String(cArr2);
                        int i3 = f2541 + 89;
                        f2543 = i3 % 128;
                        if (i3 % 2 == 0) {
                        }
                        return str2;
                    default:
                        cArr2[i - 1] = (char) (((long) (cArr[i] ^ (i * c))) ^ f2542);
                        i++;
                        break;
                }
            }
        }
    }
}
