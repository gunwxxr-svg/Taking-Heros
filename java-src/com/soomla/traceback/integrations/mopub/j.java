package com.soomla.traceback.integrations.mopub;

import com.mopub.common.MoPubBrowser;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.SoomlaConnector;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class j extends h {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int[] f2304;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2305;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2306;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/j;-><clinit>()V");
            safedk_j_clinit_5204fde795e0de9ab5f39094b0682abf();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/j;-><clinit>()V");
        }
    }

    static void safedk_j_clinit_5204fde795e0de9ab5f39094b0682abf() {
        f2305 = 0;
        f2306 = 1;
        f2304 = new int[]{573534527, -407367528, -2033095919, -1075011021, 941323721, -1759675999, 467644223, -776713306, -128630431, -494080603, 1681922561, 1237221137, -701485426, -1003631750, -923118775, 1647939670, 608221852, -1016721610};
    }

    j(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2306 + 69;
        f2305 = i % 128;
        switch (i % 2 != 0 ? '/' : 'F') {
            case '/':
                getAgent().setupActivityListener(m1781(MoPubBrowser.class.getName(), m1798(new int[]{68354416, 1951360939, 1641674084, -998517128, -2026036927, -166148720}, 24).intern()));
                break;
            default:
                getAgent().setupActivityListener(m1781(MoPubBrowser.class.getName(), m1798(new int[]{68354416, 1951360939, 1641674084, -998517128, -2026036927, -166148720}, 12).intern()));
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1798(new int[]{1570334136, -1112822414}, 1).intern()).append(m1798(new int[]{68354416, 1951360939, 1641674084, -998517128, -2026036927, -166148720}, 12).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.j.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                j.m1797(j.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1798(new int[]{1570334136, -1112822414}, 1).intern()).append(m1798(new int[]{68354416, 1951360939, 1641674084, -998517128, -2026036927, -166148720}, 12).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.j.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                j.m1799(j.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1798(new int[]{1570334136, -1112822414}, 1).intern()).append(m1798(new int[]{68354416, 1951360939, 1641674084, -998517128, -2026036927, -166148720}, 12).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.mopub.j.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                j.m1796(j.this, jSONObject);
            }
        });
        int i = f2306 + 81;
        f2305 = i % 128;
        switch (i % 2 != 0 ? (char) 5 : 'F') {
            case 'F':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2306 + 65;
        f2305 = i % 128;
        switch (i % 2 != 0 ? 'J' : '2') {
            case '2':
                getAgent().removeActivityListener(m1781(MoPubBrowser.class.getName(), m1798(new int[]{68354416, 1951360939, 1641674084, -998517128, -2026036927, -166148720}, 12).intern()));
                break;
            default:
                getAgent().removeActivityListener(m1781(MoPubBrowser.class.getName(), m1798(new int[]{68354416, 1951360939, 1641674084, -998517128, -2026036927, -166148720}, 19).intern()));
                break;
        }
        int i2 = f2305 + 105;
        f2306 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1797(j jVar, JSONObject jSONObject) {
        Object[] objArr = null;
        int i = f2305 + 51;
        f2306 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                jVar.sendEvent(jVar.EVENT_BROWSER_DISPLAYED, jVar.m1775(jSONObject, null, null, null));
                int length = objArr.length;
                break;
            default:
                jVar.sendEvent(jVar.EVENT_BROWSER_DISPLAYED, jVar.m1775(jSONObject, null, null, null));
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1799(j jVar, JSONObject jSONObject) {
        Object obj = null;
        int i = f2306 + 11;
        f2305 = i % 128;
        switch (i % 2 != 0 ? (char) 18 : ';') {
            case 18:
                jVar.sendEvent(jVar.EVENT_BROWSER_CLICKED, jVar.m1775(jSONObject, null, null, null));
                super.hashCode();
                break;
            default:
                jVar.sendEvent(jVar.EVENT_BROWSER_CLICKED, jVar.m1775(jSONObject, null, null, null));
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1796(j jVar, JSONObject jSONObject) {
        Object obj = null;
        int i = f2306 + 79;
        f2305 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                jVar.sendEvent(jVar.EVENT_BROWSER_CLOSED, jVar.m1775(jSONObject, null, null, null));
                break;
            default:
                jVar.sendEvent(jVar.EVENT_BROWSER_CLOSED, jVar.m1775(jSONObject, null, null, null));
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m1798(int[] iArr, int i) {
        char[] cArr;
        char[] cArr2;
        int[] iArr2;
        int i2 = f2305 + 63;
        f2306 = i2 % 128;
        if (i2 % 2 == 0) {
            cArr = new char[5];
            cArr2 = new char[iArr.length * 0];
            iArr2 = (int[]) f2304.clone();
        } else {
            cArr = new char[4];
            cArr2 = new char[iArr.length << 1];
            iArr2 = (int[]) f2304.clone();
        }
        int i3 = f2305 + 105;
        f2306 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        int i4 = 0;
        while (true) {
            switch (i4 < iArr.length ? 'H' : '\'') {
                case '\'':
                    String str = new String(cArr2, 0, i);
                    int i5 = f2306 + 119;
                    f2305 = i5 % 128;
                    switch (i5 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            int i6 = 54 / 0;
                        default:
                            return str;
                    }
                    break;
                default:
                    cArr[0] = (char) (iArr[i4] >> 16);
                    cArr[1] = (char) iArr[i4];
                    cArr[2] = (char) (iArr[i4 + 1] >> 16);
                    cArr[3] = (char) iArr[i4 + 1];
                    b.m1749(cArr, iArr2, false);
                    cArr2[i4 << 1] = cArr[0];
                    cArr2[(i4 << 1) + 1] = cArr[1];
                    cArr2[(i4 << 1) + 2] = cArr[2];
                    cArr2[(i4 << 1) + 3] = cArr[3];
                    i4 += 2;
                    break;
            }
        }
    }
}
