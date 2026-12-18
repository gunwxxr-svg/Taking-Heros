package com.soomla.traceback.integrations.inmobi;

import android.view.View;
import android.webkit.WebView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.inmobi.ads.InMobiBanner;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class h extends b {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char[] f2194;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static long f2195;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2196;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2197;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Map<WebView, JSONObject> f2198;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/h;-><clinit>()V");
            safedk_h_clinit_63e8259933913285c5b51b90e95ce32c();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/h;-><clinit>()V");
        }
    }

    static void safedk_h_clinit_63e8259933913285c5b51b90e95ce32c() {
        f2196 = 0;
        f2197 = 1;
        f2195 = -710309980091827884L;
        f2194 = new char[]{':', 'I', 14650, 29413, 43923, 58674, 7885, 22458, 37165, 51918, 922, 15661, 30446, 12686, 2271, 17169, 39546, 54490, 12092, 26196, 41167, 64302, 12904, 3284, 18237, 40574, 55494, 4882, 'a', 14640, 29438, 43925, 58677, 7891, 22440, 37165, 51907, 927, 15657, 30459, 44949, 'c', 14651, 29381, 43986, 58681, 7882, 22421, 37155, 51906, 925, 13786, 3209, 18287, 40490, 53380, 11109, 25130, 42123, 65402, 13864, 2197, 17252, 39462, 56462, 10671, 4322, 23353, 33366, 52444, 14095, 32343, 47340, 58118, 10821, 45006, 38534, 56698, 1068, 19073, 45432, 63557, 16024, 25939, 44068, 37562, 55651, 4, 18075, 36196, 62495, 15027, 24940, 43015, 61165, 54628, 7178, 17105, 35188, 61459, 14028, 32103, 44552, 38763, 56471, 1502, 19311, 45257, 63958, 16243, 25736, 44504, 37745, 55480, 467, 18286, 36085, 62930, 15208, 24749, 43472, 61185, 54525, 7641, 17172, 34995, 61900, 14100, 31926, 42411, 60253, 16134, 1631, 19886, 'e', 14636, 29400, 43933, 58686, 7872};
    }

    h(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f2198 = new WeakHashMap();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        Object obj = null;
        int i = f2197 + 5;
        f2196 = i % 128;
        switch (i % 2 != 0 ? 'U' : '.') {
            case '.':
                getAgent().setupViewListeners(m1706());
                break;
            default:
                getAgent().setupViewListeners(m1706());
                super.hashCode();
                break;
        }
        int i2 = f2197 + 125;
        f2196 = i2 % 128;
        switch (i2 % 2 != 0 ? 'B' : (char) 29) {
            case 'B':
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1705((char) 0, 1, 0).intern()).append(m1705((char) 0, 12, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.inmobi.h.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1707(h.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1705((char) 0, 1, 0).intern()).append(m1705((char) 0, 12, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.inmobi.h.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                h.m1709(h.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        int i = f2197 + 69;
        f2196 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f2197 + 53;
        f2196 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                getAgent().removeViewListeners(m1706());
                break;
            default:
                getAgent().removeViewListeners(m1706());
                super.hashCode();
                break;
        }
        int i2 = f2197 + 3;
        f2196 = i2 % 128;
        switch (i2 % 2 == 0 ? '\t' : (char) 1) {
            case 1:
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private JSONObject m1706() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1705((char) 12783, 15, 13).intern(), InMobiBanner.class.getName());
            jSONObject.put(m1705((char) 0, 13, 28).intern(), m1705((char) 0, 10, 41).intern());
            jSONObject.put(m1705((char) 13747, 14, 51).intern(), m1705((char) 0, 12, 1).intern());
            jSONObject.put(m1705((char) 10693, 10, 65).intern(), getWebViewJs());
        } catch (JSONException e) {
            LogUtils.LogError(m1705((char) 44957, 27, 75).intern(), new StringBuilder().append(m1705((char) 44621, 29, 102).intern()).append(e).append(m1705((char) 16166, 3, 131).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i = f2197 + 67;
        f2196 = i % 128;
        if (i % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Object m1708(WebView webView) {
        View view = webView;
        while (true) {
            switch (view != null ? (char) 1 : (char) 0) {
                case 1:
                    int i = f2197 + 69;
                    f2196 = i % 128;
                    switch (i % 2 != 0 ? (char) 16 : 'Q') {
                        case 'Q':
                            if (!(view instanceof InMobiBanner)) {
                                view = (View) view.getParent();
                            }
                            break;
                        default:
                            int i2 = 57 / 0;
                            switch (!(view instanceof InMobiBanner) ? '(' : (char) 16) {
                                case '(':
                                    continue;
                                    view = (View) view.getParent();
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        Object obj = m1668((InMobiBanner) view);
        int i3 = f2196 + 117;
        f2197 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                Object obj2 = null;
                super.hashCode();
            default:
                return obj;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1707(h hVar, JSONObject jSONObject, WebView webView) {
        int i = f2196 + 89;
        f2197 = i % 128;
        if (i % 2 == 0) {
        }
        hVar.f2198.put(webView, hVar.getAgent().copyJSONObject(jSONObject, true));
        hVar.sendEvent(hVar.EVENT_AD_DISPLAYED, hVar.m1672(jSONObject, Advertising.AdType.BANNER, hVar.m1669(hVar.m1708(webView))));
        int i2 = f2196 + 103;
        f2197 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1709(h hVar, JSONObject jSONObject, WebView webView) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        int i;
        int i2 = f2196 + 117;
        f2197 = i2 % 128;
        if (i2 % 2 != 0) {
            jSONObject2 = hVar.f2198.get(webView);
            if (jSONObject.opt(hVar.EVENT_KEY_CLICK_SOURCE).equals(m1705((char) 0, 6, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO).intern())) {
                jSONObject3 = jSONObject2;
                String str = hVar.m1669(super.m1670(webView, InMobiBanner.class));
                hVar.m1671(jSONObject.optString(hVar.EVENT_KEY_AD_HASH), Advertising.AdType.BANNER, str, jSONObject3, true);
                hVar.sendEvent(hVar.EVENT_AD_EXPANDED, hVar.m1672(jSONObject, Advertising.AdType.BANNER, str));
                i = f2196 + 119;
                f2197 = i % 128;
                switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        break;
                    default:
                        Object[] objArr = null;
                        int length = objArr.length;
                        break;
                }
            }
            Object objM1708 = hVar.m1708(webView);
            if (jSONObject2 != null) {
                hVar.getAgent().copyJSONEntries(jSONObject, jSONObject2);
            }
            hVar.sendEvent(hVar.EVENT_AD_CLICKED, hVar.m1672(jSONObject, Advertising.AdType.BANNER, hVar.m1669(objM1708)));
        }
        jSONObject2 = hVar.f2198.get(webView);
        switch (jSONObject.opt(hVar.EVENT_KEY_CLICK_SOURCE).equals(m1705((char) 0, 99, 27450).intern()) ? (char) 1 : (char) 0) {
            case 1:
                jSONObject3 = jSONObject2;
                break;
            default:
                Object objM1709 = hVar.m1708(webView);
                if (jSONObject2 != null) {
                    hVar.getAgent().copyJSONEntries(jSONObject, jSONObject2);
                }
                hVar.sendEvent(hVar.EVENT_AD_CLICKED, hVar.m1672(jSONObject, Advertising.AdType.BANNER, hVar.m1669(objM1709)));
        }
        String str2 = hVar.m1669(super.m1670(webView, InMobiBanner.class));
        hVar.m1671(jSONObject.optString(hVar.EVENT_KEY_AD_HASH), Advertising.AdType.BANNER, str2, jSONObject3, true);
        hVar.sendEvent(hVar.EVENT_AD_EXPANDED, hVar.m1672(jSONObject, Advertising.AdType.BANNER, str2));
        i = f2196 + 119;
        f2197 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                Object[] objArr2 = null;
                int length2 = objArr2.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1705(char c, int i, int i2) {
        int i3 = f2197 + 85;
        f2196 = i3 % 128;
        char[] cArr = i3 % 2 != 0 ? new char[i] : new char[i];
        int i4 = 0;
        while (true) {
            switch (i4 < i ? '\b' : 'P') {
                case '\b':
                    cArr[i4] = (char) ((((long) f2194[i2 + i4]) ^ (((long) i4) * f2195)) ^ ((long) c));
                    i4++;
                    break;
                default:
                    String str = new String(cArr);
                    int i5 = f2197 + 89;
                    f2196 = i5 % 128;
                    switch (i5 % 2 != 0 ? '4' : (char) 6) {
                        case 6:
                            break;
                        default:
                            Object[] objArr = null;
                            int length = objArr.length;
                            break;
                    }
                    return str;
            }
        }
    }
}
