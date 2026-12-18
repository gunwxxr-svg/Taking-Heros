package com.soomla.traceback.i;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.AbsListView;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.hyprmx.android.sdk.utility.ViewId;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.EventExpander;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LocalEventManager;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.ViewFilter;
import com.soomla.traceback.i.av.AnonymousClass2;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class al {

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private static int f843;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private static char[] f844;

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    private static int f845;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private static long f846;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Field f847;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f848;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private Context f849;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private o f851;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private an f853;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private av f856;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private m f857;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private af f859;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private Map<View, Object> f860;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Map<String, ar> f854 = new HashMap();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Map<String, at> f858 = new HashMap();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Map<String, JSONObject> f855 = new HashMap();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Map<String, ViewFilter> f850 = new HashMap();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Map<View, aw> f852 = new WeakHashMap();

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private Map<View, am> f861 = new WeakHashMap();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/al;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/al;-><clinit>()V");
            safedk_al_clinit_be033596e9a63e41dcd12ab45212b1be();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/al;-><clinit>()V");
        }
    }

    static void safedk_al_clinit_be033596e9a63e41dcd12ab45212b1be() {
        f845 = 0;
        f843 = 1;
        f846 = -2335072997185566370L;
        f844 = new char[]{'a', 51514, 37629, 23673, 9484, 61119, 47170, 33275, 19076, 5175, 56802, 42859, 28677, 14755, 'i', 51504, 37576, 23679, 9503, 61092, 47189, 33254, 19097, 5153, 56770, 42817, 28685, 14783, 17154, 35397, 53632, 7965, 26201, 44496, 64310, 49823, 2555, 22354, 'u', 51501, 37593, 23629, 9501, 61108, 47202, 33275, 19093, 5177, 56815, 42854, 28673, 14755, 842, 52470, 'u', 51501, 37593, 23629, 9501, 61108, 47223, 33274, 19074, 5153, 56769, 42863, 28715, 14762, 845, 52455, 38286, 24394, 'u', 51500, 37584, 23626, 9482, 61107, 47186, 33275, 19080, 3154, 50462, 40699, 20585, 10548, 58006, 46182, 36340, 18105, 6154, 53754, 43868, 31747, 13698, 3948, 49346, 39317, 21353, 9436, 64953, 46868, 35051, 'w', 51515, 37598, 23628, 9489, 61107, 47171, 33243, 19092, 'u', 51501, 37593, 23629, 9501, 61108, 47202, 33275, 19093, 5177, 56804, 42859, 28699, 14766, 'c', 51506, 37597, 23657, 9483, 61107, 47175, 33222, 19103, 5146, 56798, 42859, 28702, 14755, 854, 52465, 38277, 17522, 36145, 54986, 6254, 24859, 43648, 64576, 50673, 3726, 20527, 39378, 58217, 13318, 32133, 18250, 35045, 53650, 25317, 43965, 61513, 16071, 18333, 35882, 56016, 58219, 10256, 30386, 48985, 50637, 4765, 23348, 25058, 44667, 63253, 15833, 19071, 'u', 51501, 37593, 23632, 9497, 61088, 47189, 33249, 19091, 5180, 56773, 42874, 28700, 23927, 37942, 53185, 364, 30755, 45986, 58693, 56553, 6019, 18725, 33021, 64124, 11573, 25766, 24136, 37375, 51338, 584, 30181, 44174, 58882, 55772, 4963, 18973, 48571, 63315, 12006, 15645, 35426, 'v', 51511, 37593, 23661, 9531, 61114, 47189, 33249, 19075, 5120, 56781, 42855, 28685, 'a', 51514, 37610, 23667, 9501, 61089, 47223, 33278, 19089, 5181, 56799, 42820, 28681, 14763, 833, 37250, 22745, 777, 52624, 46334, 32578, 10631, 4112, 56176, 34246, 19502, 13966, 57838, 40809, 22061, 3570, 50043, 47628, 29119, 10050, 7927, 54705, 35626, 'f', 51505, 37582, 23673, 9501, 61061, 47185, 33276, 19092, 5135, 56768, 42854, 28717, 14768, 833, 52460, 38292, 24397, 'r', 51515, 37599, 23663, 9482, 61093, 47197, 33252, 19093, 56794, 5275, 20341, 33217, 63645, 13086, 26091, 'S', 51473, 37619, 23639, 9524, 61079, 47124, 33246, 19097, 5181, 56792, 42863, 28678, 14755, 854, 52426, 38273, 24400, 10488, 61846, 47933, 33988, 50910, 4023, 21589, 39662, 58257, 10349, 32456, 18284, 35871, 53921, 7006, 25087, 46740, 65405, 50652, 2677, 21274, 39382, 61044, 14145, 10471, 57780, 47707, 42365, 27668, 14320, 63820, 32820, 19349, 7550, 9423, 61439, 45335, 30954, 576, 54576, 40137, 42600, 27073, 12462, 64098, 36288, 21749, 7702, 8687, 60250, 45620, 17811, 3936, 54977, 39337, 41730, 27303, 'R', 51515, 37599, 23651, 9499, 61114, 47185, 33248, 19152, 5176, 56773, 42863, 28703, 14822, 839, 52462, 38273, 24397, 10479, 61914, 47926, 34009, 20064, 5970, 57521, 43608, 29677, 15491, 1572, 53191, 39270, 25102, 11173, 62768, 22198, 40927, 50237, 2694, 29689, 47109, 61088, 55044, 7287, 17097, 35638, 61847, 9980, 28437, 21924, 39442, 50017, 2466, 32259, 42853, 60811, 53801, 6286, 16882, 46679, 64696, 9489, 27260, 20681, 39285, 53137, 13560, 32086, 41857, 59627, 49382, 2462, 21103, 40139, 58799, 11782, 30951, 16707, 35369, 21609, 40192, 50914, 2137, 28966, 47834, 60522, 54747, 7852, 16398, 35297, 62277, 9261, 28036, 22383, 39054, 49571, 2940, 31888, 42405, 61207, 53480, 6743, 17202, 46224, 65058, 10188, 26799, 21015, 39934, 52557, 13856, 32649, 41280, 59939, 54230, 1400, 20179, 47019, 63754};
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ Map m702(al alVar) {
        int i = f843 + 91;
        f845 = i % 128;
        if (i % 2 != 0) {
        }
        Map<String, JSONObject> mapM701 = alVar.m701();
        int i2 = f843 + 75;
        f845 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return mapM701;
    }

    public al(Context context, av avVar, af afVar, m mVar, o oVar) {
        this.f849 = context.getApplicationContext();
        this.f853 = new an(context, mVar);
        this.f856 = avVar;
        this.f859 = afVar;
        this.f857 = mVar;
        this.f851 = oVar;
        LocalEventManager.register(context, bb.f1200, new LocalEvent() { // from class: com.soomla.traceback.i.al.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                al.m709(al.this, (Activity) getParam(0, objArr), (Bundle) getParam(1, objArr));
            }
        });
        LocalEventManager.register(context, bb.f1154, new LocalEvent() { // from class: com.soomla.traceback.i.al.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                al.m704(al.this, (Activity) getParam(0, objArr), (Bundle) getParam(1, objArr));
            }
        });
        LocalEventManager.register(context, bb.f1196, new LocalEvent() { // from class: com.soomla.traceback.i.al.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                al.m696(al.this, (Activity) getParam(0, objArr));
            }
        });
        LocalEventManager.register(context, bb.f1214, new LocalEvent() { // from class: com.soomla.traceback.i.al.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                al.m703(al.this, (Activity) getParam(0, objArr));
            }
        });
        LocalEventManager.register(context, bb.f1177, new LocalEvent() { // from class: com.soomla.traceback.i.al.8
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                al.m712(al.this, (Activity) getParam(0, objArr));
            }
        });
        LocalEventManager.register(context, bb.f1185, new LocalEvent() { // from class: com.soomla.traceback.i.al.6
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                al.m699(al.this, jSONObject);
            }
        });
        LocalEventManager.register(context, bb.f1224, new LocalEvent() { // from class: com.soomla.traceback.i.al.10
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                al.m708(al.this, (Activity) getParam(0, objArr));
            }
        });
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private synchronized Map<String, ar> m697() {
        HashMap map;
        map = new HashMap(m695());
        int i = f843 + 57;
        f845 = i % 128;
        if (i % 2 != 0) {
        }
        return map;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private synchronized Map<String, ar> m695() {
        Map<String, ar> map;
        int i = f843 + 125;
        f845 = i % 128;
        switch (i % 2 != 0 ? (char) 21 : '\"') {
            case 21:
                map = this.f854;
                Object obj = null;
                super.hashCode();
                break;
            default:
                map = this.f854;
                break;
        }
        int i2 = f843 + 75;
        f845 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 20 : 'Q') {
            case 20:
                Object obj2 = null;
                super.hashCode();
            default:
                break;
        }
        throw th;
        return map;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private synchronized Map<String, at> m710() {
        Map<String, at> map;
        int i = f845 + 43;
        f843 = i % 128;
        if (i % 2 == 0) {
        }
        map = this.f858;
        int i2 = f843 + 103;
        f845 = i2 % 128;
        switch (i2 % 2 != 0 ? 'N' : '^') {
            case 'N':
                int i3 = 40 / 0;
            default:
                break;
        }
        throw th;
        return map;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private synchronized Map<String, JSONObject> m701() {
        Map<String, JSONObject> map;
        int i = f843 + 49;
        f845 = i % 128;
        switch (i % 2 != 0 ? '7' : 'Y') {
            case 'Y':
                map = this.f855;
                break;
            default:
                map = this.f855;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        return map;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private synchronized Map<String, ViewFilter> m707() {
        Map<String, ViewFilter> map;
        int i = f845 + 85;
        f843 = i % 128;
        if (i % 2 == 0) {
        }
        map = this.f850;
        int i2 = f843 + 3;
        f845 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return map;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private synchronized Map<View, aw> m694() {
        Map<View, aw> map;
        int i = f843 + 123;
        f845 = i % 128;
        if (i % 2 != 0) {
        }
        map = this.f852;
        int i2 = f843 + 73;
        f845 = i2 % 128;
        switch (i2 % 2 != 0 ? '\n' : (char) 11) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 11:
                break;
        }
        throw th;
        return map;
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private synchronized Map<View, am> m693() {
        Map<View, am> map;
        int i = f845 + 49;
        f843 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                map = this.f861;
                break;
            default:
                map = this.f861;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        return map;
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private synchronized Map<View, Object> m714() {
        Map<View, Object> map;
        int i = f843 + 61;
        f845 = i % 128;
        if (i % 2 != 0) {
        }
        map = this.f860;
        int i2 = f843 + 123;
        f845 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return map;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x018e. Please report as an issue. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m717(JSONObject jSONObject, EventExpander eventExpander) {
        List<String> listAsList;
        List<String> listAsList2;
        String strOptString = jSONObject.optString(m706(0, 14, (char) 0).intern());
        String strOptString2 = jSONObject.optString(m706(14, 14, (char) 0).intern());
        String strOptString3 = jSONObject.optString(m706(28, 10, (char) 17256).intern());
        boolean zOptBoolean = jSONObject.optBoolean(m706(38, 16, (char) 0).intern());
        boolean zOptBoolean2 = jSONObject.optBoolean(m706(54, 18, (char) 0).intern());
        String strOptString4 = jSONObject.optString(m706(72, 9, (char) 0).intern());
        String strOptString5 = jSONObject.optString(m706(81, 22, (char) 3109).intern());
        int iOptInt = jSONObject.optInt(m706(103, 9, (char) 0).intern(), -1);
        boolean zOptBoolean3 = jSONObject.optBoolean(m706(112, 14, (char) 0).intern());
        String strOptString6 = jSONObject.optString(m706(126, 17, (char) 0).intern());
        boolean zOptBoolean4 = jSONObject.optBoolean(m706(143, 17, (char) 17431).intern());
        boolean zOptBoolean5 = jSONObject.optBoolean(m706(GridNativeAdView.MIN_CELL_SIZE_IN_DP, 19, (char) 25232).intern());
        boolean zOptBoolean6 = jSONObject.optBoolean(m706(179, 13, (char) 0).intern(), true);
        boolean zOptBoolean7 = jSONObject.optBoolean(m706(PsExtractor.AUDIO_STREAM, 27, (char) 23832).intern());
        switch (eventExpander != null ? 'Q' : '+') {
            case 'Q':
                int i = f845 + 61;
                f843 = i % 128;
                if (i % 2 == 0) {
                }
                this.f851.m1196(eventExpander);
                break;
        }
        String string = new StringBuilder().append(strOptString).append(m706(IronSourceConstants.INTERSTITIAL_SHOW_CHANCE, 1, (char) 15667).intern()).append(strOptString2).toString();
        ar arVar = m695().get(string);
        if (arVar == null) {
            arVar = new ar(this.f849, this.f859, this.f851, strOptString, strOptString2);
            m695().put(string, arVar);
            int i2 = f843 + 15;
            f845 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        }
        if (TextUtils.isEmpty(strOptString4)) {
            int i3 = f843 + 61;
            f845 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            listAsList = null;
            int i4 = f845 + 79;
            f843 = i4 % 128;
            switch (i4 % 2 == 0 ? (char) 22 : 'T') {
            }
        } else {
            listAsList = Arrays.asList(strOptString4.split(m706(220, 1, (char) 35406).intern()));
        }
        switch (TextUtils.isEmpty(strOptString6) ? '!' : 'U') {
            case '!':
                int i5 = f845 + 91;
                f843 = i5 % 128;
                if (i5 % 2 != 0) {
                    listAsList2 = null;
                } else {
                    listAsList2 = null;
                    int i6 = 83 / 0;
                }
                break;
            default:
                listAsList2 = Arrays.asList(strOptString6.split(m706(220, 1, (char) 35406).intern()));
                break;
        }
        arVar.m801(strOptString3, zOptBoolean, zOptBoolean2, listAsList, strOptString5, iOptInt, zOptBoolean3, listAsList2, zOptBoolean4, zOptBoolean6, zOptBoolean7, zOptBoolean5);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m720(JSONObject jSONObject) {
        m695().remove(new StringBuilder().append(jSONObject.optString(m706(0, 14, (char) 0).intern())).append(m706(IronSourceConstants.INTERSTITIAL_SHOW_CHANCE, 1, (char) 15667).intern()).append(jSONObject.optString(m706(14, 14, (char) 0).intern())).toString());
        int i = f845 + 7;
        f843 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0128. Please report as an issue. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m716(JSONObject jSONObject) {
        List<String> listAsList;
        List<String> listAsList2;
        String strOptString = jSONObject.optString(m706(221, 13, (char) 0).intern());
        String strOptString2 = jSONObject.optString(m706(14, 14, (char) 0).intern());
        String strOptString3 = jSONObject.optString(m706(28, 10, (char) 17256).intern());
        boolean zOptBoolean = jSONObject.optBoolean(m706(38, 16, (char) 0).intern());
        boolean zOptBoolean2 = jSONObject.optBoolean(m706(54, 18, (char) 0).intern());
        String strOptString4 = jSONObject.optString(m706(72, 9, (char) 0).intern());
        String strOptString5 = jSONObject.optString(m706(81, 22, (char) 3109).intern());
        String strOptString6 = jSONObject.optString(m706(126, 17, (char) 0).intern());
        boolean zOptBoolean3 = jSONObject.optBoolean(m706(179, 13, (char) 0).intern(), true);
        boolean zOptBoolean4 = jSONObject.optBoolean(m706(PsExtractor.AUDIO_STREAM, 27, (char) 23832).intern());
        String string = new StringBuilder().append(strOptString).append(m706(IronSourceConstants.INTERSTITIAL_SHOW_CHANCE, 1, (char) 15667).intern()).append(strOptString2).toString();
        at atVar = m710().get(string);
        if (atVar == null) {
            atVar = new at(this.f849, this.f856, this.f859, strOptString, strOptString2);
            m710().put(string, atVar);
        }
        if (TextUtils.isEmpty(strOptString4)) {
            int i = f845 + 111;
            f843 = i % 128;
            if (i % 2 == 0) {
            }
            listAsList = null;
            int i2 = f843 + 105;
            f845 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            }
        } else {
            listAsList = Arrays.asList(strOptString4.split(m706(220, 1, (char) 35406).intern()));
        }
        if (TextUtils.isEmpty(strOptString6)) {
            int i3 = f843 + 83;
            f845 = i3 % 128;
            switch (i3 % 2 != 0 ? '3' : 'c') {
                case '3':
                    listAsList2 = null;
                    int i4 = 31 / 0;
                    break;
                default:
                    listAsList2 = null;
                    break;
            }
        } else {
            listAsList2 = Arrays.asList(strOptString6.split(m706(220, 1, (char) 35406).intern()));
            int i5 = f845 + 41;
            f843 = i5 % 128;
            if (i5 % 2 == 0) {
            }
        }
        atVar.m822(strOptString3, zOptBoolean, zOptBoolean2, listAsList, strOptString5, zOptBoolean3, zOptBoolean4, listAsList2);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m719(JSONObject jSONObject) {
        m710().remove(new StringBuilder().append(jSONObject.optString(m706(221, 13, (char) 0).intern())).append(m706(IronSourceConstants.INTERSTITIAL_SHOW_CHANCE, 1, (char) 15667).intern()).append(jSONObject.optString(m706(14, 14, (char) 0).intern())).toString());
        int i = f845 + 125;
        f843 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m724(JSONObject jSONObject) {
        Object obj = null;
        int i = f845 + 77;
        f843 = i % 128;
        switch (i % 2 == 0 ? 'E' : 'M') {
            case 'E':
                m713(jSONObject, (ViewFilter) null);
                super.hashCode();
                break;
            default:
                m713(jSONObject, (ViewFilter) null);
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m723(JSONObject jSONObject, ViewFilter viewFilter) {
        int i = f843 + 33;
        f845 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                m713(jSONObject, viewFilter);
                break;
            default:
                m713(jSONObject, viewFilter);
                int i2 = 75 / 0;
                break;
        }
        int i3 = f845 + 69;
        f843 = i3 % 128;
        if (i3 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m722(JSONObject jSONObject) {
        String string = new StringBuilder().append(jSONObject.optString(m706(234, 15, (char) 0).intern())).append(m706(IronSourceConstants.INTERSTITIAL_SHOW_CHANCE, 1, (char) 15667).intern()).append(jSONObject.optString(m706(14, 14, (char) 0).intern())).toString();
        m701().remove(string);
        m707().remove(string);
        int i = f845 + 85;
        f843 = i % 128;
        switch (i % 2 == 0 ? 'A' : '\r') {
            case 'A':
                int i2 = 29 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m718(FrameListener frameListener) {
        int i = f845 + 67;
        f843 = i % 128;
        if (i % 2 == 0) {
        }
        this.f853.m758(frameListener);
        int i2 = f843 + 107;
        f845 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m721(FrameListener frameListener) {
        int i = f845 + 11;
        f843 = i % 128;
        if (i % 2 == 0) {
        }
        this.f853.m759(frameListener);
        int i2 = f845 + 1;
        f843 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @TargetApi(11)
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m713(final JSONObject jSONObject, ViewFilter viewFilter) {
        String strOptString = jSONObject.optString(m706(234, 15, (char) 0).intern());
        String string = new StringBuilder().append(strOptString).append(m706(IronSourceConstants.INTERSTITIAL_SHOW_CHANCE, 1, (char) 15667).intern()).append(jSONObject.optString(m706(14, 14, (char) 0).intern())).toString();
        if (m701().get(string) == null) {
            m701().put(string, jSONObject);
            m707().put(string, viewFilter);
            final a aVar = new a(string);
            new Handler(Looper.getMainLooper()).post(this.f856.new AnonymousClass2(new av.d() { // from class: com.soomla.traceback.i.al.9
                @Override // com.soomla.traceback.i.av.d
                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                public final void mo727(View view) {
                    if (aVar.m729()) {
                        view.addOnLayoutChangeListener(aVar);
                    }
                }

                @Override // com.soomla.traceback.i.av.d
                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                public final void mo726(View view) {
                    view.removeOnLayoutChangeListener(aVar);
                }
            }));
            new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.al.7
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    al.m705(al.this, jSONObject, (View) null);
                }
            });
        }
        int i = f845 + 105;
        f843 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f880;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f881;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static int f882;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private boolean f884 = true;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private String f885;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/al$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/al$a;-><clinit>()V");
                safedk_al$a_clinit_c48edb4fbb540fadd9ee6f582260f10e();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/al$a;-><clinit>()V");
            }
        }

        static void safedk_al$a_clinit_c48edb4fbb540fadd9ee6f582260f10e() {
            f881 = 0;
            f882 = 1;
            f880 = 113;
        }

        a(String str) {
            this.f885 = str;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = f881 + 111;
            f882 = i9 % 128;
            if (i9 % 2 == 0) {
            }
            try {
                JSONObject jSONObject = (JSONObject) al.m702(al.this).get(this.f885);
                switch (jSONObject != null ? ')' : (char) 7) {
                    case 7:
                        view.removeOnLayoutChangeListener(this);
                        this.f884 = false;
                        break;
                    default:
                        int i10 = f881 + 9;
                        f882 = i10 % 128;
                        switch (i10 % 2 == 0 ? (char) 28 : '=') {
                            case 28:
                                al.m705(al.this, jSONObject, view);
                                Object[] objArr = null;
                                int length = objArr.length;
                                break;
                            default:
                                al.m705(al.this, jSONObject, view);
                                break;
                        }
                        int i11 = f882 + 111;
                        f881 = i11 % 128;
                        if (i11 % 2 != 0) {
                        }
                        break;
                }
            } catch (Throwable th) {
                bo.m976(m728(22, false, "\t\u0016\ufff7\ufff3\ufff3\ufff1\ufff0￥ￄ\ufff0\r\u0017\u0018\t\u0012\t\u0016￬\u0005\u0012\b\u0010", 2, 205).intern(), m728(23, true, "\uffbf\r\b\uffbf\u0011\u000e\u0011\u0011￤\u0004\u0006\r\u0000\u0007￢\u0013\u0014\u000e\u0018\u0000￫\r\u000e", 9, 210).intern(), th, false);
            }
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final boolean m729() {
            boolean z;
            int i = f882 + 25;
            f881 = i % 128;
            switch (i % 2 != 0 ? 'Q' : 'U') {
                case 'Q':
                    z = this.f884;
                    int i2 = 86 / 0;
                    break;
                default:
                    z = this.f884;
                    break;
            }
            int i3 = f882 + 29;
            f881 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            return z;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static String m728(int i, boolean z, String str, int i2, int i3) {
            Object charArray;
            char[] cArr;
            int i4 = 0;
            int i5 = f881 + 119;
            f882 = i5 % 128;
            if (i5 % 2 == 0) {
            }
            switch (str != null ? '%' : '9') {
                case '%':
                    charArray = str.toCharArray();
                    break;
                default:
                    charArray = str;
                    break;
            }
            char[] cArr2 = (char[]) charArray;
            char[] cArr3 = new char[i];
            for (int i6 = 0; i6 < i; i6++) {
                cArr3[i6] = (char) (cArr2[i6] + i3);
                cArr3[i6] = (char) (cArr3[i6] - f880);
            }
            switch (i2 > 0 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    char[] cArr4 = new char[i];
                    System.arraycopy(cArr3, 0, cArr4, 0, i);
                    System.arraycopy(cArr4, 0, cArr3, i - i2, i2);
                    System.arraycopy(cArr4, i2, cArr3, 0, i - i2);
                    break;
            }
            switch (z ? (char) 0 : (char) 1) {
                case 1:
                    cArr = cArr3;
                    break;
                default:
                    int i7 = f882 + 51;
                    f881 = i7 % 128;
                    switch (i7 % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            cArr = new char[i];
                            break;
                        default:
                            cArr = new char[i];
                            break;
                    }
                    while (i4 < i) {
                        int i8 = f881 + 101;
                        f882 = i8 % 128;
                        if (i8 % 2 == 0) {
                            cArr[i4] = cArr3[(i << i4) >> 1];
                            i4 += 75;
                        } else {
                            cArr[i4] = cArr3[(i - i4) - 1];
                            i4++;
                        }
                    }
                    break;
            }
            return new String(cArr);
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private synchronized boolean m715() {
        boolean z = true;
        synchronized (this) {
            try {
                int i = f843 + 117;
                f845 = i % 128;
                if (i % 2 != 0) {
                }
                if (this.f860 == null) {
                    this.f860 = new WeakHashMap();
                    try {
                        this.f848 = true;
                        LogUtils.LogDebug(m706(306, 22, (char) 0).intern(), m706(351, 30, (char) 42287).intern());
                        int i2 = f845 + 71;
                        f843 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                    } catch (Throwable th) {
                        this.f848 = false;
                        LogUtils.LogDebug(m706(306, 22, (char) 0).intern(), m706(381, 34, (char) 0).intern());
                        z = false;
                    }
                } else {
                    z = this.f848;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z;
    }

    /* JADX WARN: Switch 'out' block B:13:0x002e for B:16:0x0035 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m698(Activity activity, View view, JSONObject jSONObject, List<Integer> list) {
        List listM1028;
        Iterator it;
        List list2;
        Object obj = null;
        byte b2 = 0;
        if (view != null) {
            listM1028 = bs.m1028(view, RecyclerView.class, false, list);
        } else {
            List listM1020 = bs.m1020(activity, RecyclerView.class, false, list);
            int i = f843 + 1;
            f845 = i % 128;
            if (i % 2 != 0) {
            }
            listM1028 = listM1020;
        }
        switch (listM1028 != null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i2 = f845 + 49;
                f843 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                    case 1:
                        it = listM1028.iterator();
                        break;
                    default:
                        Iterator it2 = listM1028.iterator();
                        super.hashCode();
                        it = it2;
                        break;
                }
                while (true) {
                    switch (it.hasNext() ? (char) 0 : (char) 1) {
                        case 1:
                            break;
                        default:
                            RecyclerView recyclerView = (RecyclerView) it.next();
                            try {
                                Field fieldM692 = m692();
                                if (fieldM692 != null) {
                                    int i3 = f845 + 51;
                                    f843 = i3 % 128;
                                    switch (i3 % 2 == 0 ? '6' : '@') {
                                        case '@':
                                            list2 = (List) fieldM692.get(recyclerView);
                                            if (!(list2 instanceof c)) {
                                                fieldM692.set(recyclerView, new c(list2));
                                            }
                                            break;
                                        default:
                                            list2 = (List) fieldM692.get(recyclerView);
                                            int i4 = 96 / 0;
                                            if (!(list2 instanceof c)) {
                                                fieldM692.set(recyclerView, new c(list2));
                                            }
                                            break;
                                    }
                                } else {
                                    bo.m979(m706(306, 22, (char) 0).intern(), m706(415, 35, (char) 22259).intern(), m706(ViewId.LEARN_MORE_CONTROLLER_VIEW_ID, 9, (char) 49330).intern(), null);
                                }
                            } catch (Exception e) {
                                bo.m976(m706(306, 22, (char) 0).intern(), m706(459, 40, (char) 21548).intern(), e, false);
                            }
                            d dVar = (d) m714().get(recyclerView);
                            if (dVar == null) {
                                dVar = new d(this, b2);
                                recyclerView.addOnScrollListener(dVar);
                                m714().put(recyclerView, dVar);
                            }
                            dVar.m744(jSONObject);
                            break;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private synchronized Field m692() {
        Field field;
        switch (this.f847 == null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    this.f847 = bt.m1064(RecyclerView.class, List.class, i);
                    switch (this.f847 != null ? '0' : '$') {
                        case '$':
                            break;
                        default:
                            int i3 = f845 + 89;
                            f843 = i3 % 128;
                            if (i3 % 2 == 0) {
                            }
                            switch (this.f847.getGenericType() instanceof ParameterizedType ? 'D' : '\b') {
                                case '\b':
                                    break;
                                default:
                                    if (((ParameterizedType) this.f847.getGenericType()).getActualTypeArguments()[0].equals(RecyclerView.OnScrollListener.class)) {
                                        break;
                                    }
                                    break;
                            }
                            break;
                    }
                    switch (this.f847 == null ? (char) 1 : (char) 0) {
                        case 0:
                            i = i2;
                            break;
                    }
                }
                break;
        }
        field = this.f847;
        int i4 = f843 + 27;
        f845 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        return field;
    }

    /* JADX INFO: loaded from: classes3.dex */
    class b implements AbsListView.OnScrollListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static int f886;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static int f887;

        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
        private static int f888;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private AbsListView.OnScrollListener f890;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private WeakReference<AbsListView> f892;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private Set<JSONObject> f893 = new HashSet();

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private Map<View, Boolean> f889 = new WeakHashMap();

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/al$b;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/al$b;-><clinit>()V");
                safedk_al$b_clinit_6c58f4bb66e38ad741cd018bdb1f643f();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/al$b;-><clinit>()V");
            }
        }

        static void safedk_al$b_clinit_6c58f4bb66e38ad741cd018bdb1f643f() {
            f886 = 0;
            f888 = 1;
            f887 = 155;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        static /* synthetic */ AbsListView.OnScrollListener m730(b bVar, AbsListView.OnScrollListener onScrollListener) {
            int i = f888 + 87;
            f886 = i % 128;
            if (i % 2 != 0) {
            }
            bVar.f890 = onScrollListener;
            int i2 = f888 + 87;
            f886 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return onScrollListener;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        static /* synthetic */ AbsListView.OnScrollListener m731(b bVar) {
            AbsListView.OnScrollListener onScrollListener;
            int i = f886 + 93;
            f888 = i % 128;
            switch (i % 2 == 0 ? 'K' : 'O') {
                case 'O':
                    onScrollListener = bVar.f890;
                    break;
                default:
                    onScrollListener = bVar.f890;
                    Object obj = null;
                    super.hashCode();
                    break;
            }
            int i2 = f886 + 51;
            f888 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return onScrollListener;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        static /* synthetic */ WeakReference m732(b bVar) {
            int i = f888 + 9;
            f886 = i % 128;
            switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                case 0:
                    return bVar.f892;
                default:
                    WeakReference<AbsListView> weakReference = bVar.f892;
                    Object obj = null;
                    super.hashCode();
                    return weakReference;
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        static /* synthetic */ Set m736(b bVar) {
            int i = f886 + 11;
            f888 = i % 128;
            if (i % 2 == 0) {
            }
            Set<JSONObject> set = bVar.f893;
            int i2 = f888 + 87;
            f886 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return set;
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        static /* synthetic */ void m737(b bVar, View view) {
            int i = f886 + 105;
            f888 = i % 128;
            if (i % 2 == 0) {
            }
            bVar.m733(view);
            int i2 = f888 + 57;
            f886 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i3 = 88 / 0;
                    break;
            }
        }

        b(AbsListView absListView, AbsListView.OnScrollListener onScrollListener) {
            this.f892 = new WeakReference<>(absListView);
            this.f890 = onScrollListener;
            s.m1210().m1216(new FrameListener() { // from class: com.soomla.traceback.i.al.b.4
                @Override // com.soomla.traceback.FrameListener
                public final void onFrameChanged() {
                    AbsListView absListView2 = (AbsListView) b.m732(b.this).get();
                    if (absListView2 != null && absListView2.getParent() != null) {
                        AbsListView.OnScrollListener onScrollListenerM1072 = bt.m1072(absListView2);
                        if (onScrollListenerM1072 != b.this) {
                            if (onScrollListenerM1072 instanceof b) {
                                b bVar = (b) onScrollListenerM1072;
                                AbsListView.OnScrollListener onScrollListenerM731 = b.m731(bVar);
                                b.m736(b.this).addAll(b.m736(bVar));
                                onScrollListenerM1072 = onScrollListenerM731;
                            }
                            b.m730(b.this, onScrollListenerM1072);
                            absListView2.setOnScrollListener(b.this);
                            return;
                        }
                        return;
                    }
                    s.m1210().m1221(this);
                }
            });
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScrollStateChanged(AbsListView absListView, int i) {
            switch (this.f890 != null ? 'N' : 'O') {
                case 'O':
                    break;
                default:
                    int i2 = f888 + 45;
                    f886 = i2 % 128;
                    switch (i2 % 2 != 0 ? '#' : (char) 7) {
                        case 7:
                            this.f890.onScrollStateChanged(absListView, i);
                            break;
                        default:
                            this.f890.onScrollStateChanged(absListView, i);
                            Object obj = null;
                            super.hashCode();
                            break;
                    }
                    break;
            }
            int i3 = f888 + 49;
            f886 = i3 % 128;
            if (i3 % 2 != 0) {
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
            int i4 = f888 + 49;
            f886 = i4 % 128;
            if (i4 % 2 != 0) {
            }
            try {
                m734((ViewGroup) absListView);
            } catch (Exception e) {
                bo.m976(m735(22, true, "\u0005￬\u0016\t\u0012\t\u0018\u0017\r\ufff0ￄ￥\ufff0\ufff1\ufff3\ufff3\ufff7\u0016\t\u0010\b\u0012", 17, 247).intern(), m735(17, false, "\uffc0\u000f\u000e\ufff3\u0003\u0012\u000f\f\f￥\u0012\u0012\u000f\u0012\uffc0\t\u000e", 9, 251).intern(), e, false);
            }
            switch (this.f890 == null ? (char) 0 : (char) 1) {
                case 0:
                    break;
                default:
                    this.f890.onScroll(absListView, i, i2, i3);
                    int i5 = f888 + 125;
                    f886 = i5 % 128;
                    if (i5 % 2 != 0) {
                    }
                    break;
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private void m734(ViewGroup viewGroup) {
            boolean z;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                synchronized (this.f889) {
                    z = !this.f889.containsKey(viewGroup.getChildAt(i));
                    if (z) {
                        this.f889.put(viewGroup.getChildAt(i), Boolean.TRUE);
                    }
                }
                if (z) {
                    viewGroup.getChildAt(i).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.soomla.traceback.i.al.b.1

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static int f894;

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static int f895;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static long f896;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/al$b$1;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/al$b$1;-><clinit>()V");
                                safedk_al$b$1_clinit_034abaafb0bd26bb925ee92242490a12();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/al$b$1;-><clinit>()V");
                            }
                        }

                        static void safedk_al$b$1_clinit_034abaafb0bd26bb925ee92242490a12() {
                            f894 = 0;
                            f895 = 1;
                            f896 = 270692457452565344L;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference failed for: r1v0 */
                        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            boolean z2 = 0;
                            int i10 = f894 + 43;
                            f895 = i10 % 128;
                            try {
                                switch (i10 % 2 == 0 ? (char) 0 : (char) 1) {
                                    case 1:
                                        b.m737(b.this, view);
                                        break;
                                    default:
                                        b.m737(b.this, view);
                                        int i11 = 20 / 0;
                                        break;
                                }
                                int i12 = f895 + 37;
                                z2 = i12 % 128;
                                f894 = z2;
                                switch (i12 % 2 != 0 ? '*' : 'U') {
                                    case 'U':
                                        break;
                                    default:
                                        Object[] objArr = null;
                                        int length = objArr.length;
                                        break;
                                }
                            } catch (Throwable th) {
                                bo.m976(m739("⠪ﮮ뗉滟\ue5b5⡹袁젠卆㒲\ue726፞댐蚒틲쇷䂗匄ᱴ\uf65aḘ\u218f俢꓾⮜︓").intern(), m739("毇䰔蕆汫꙰殂㼆翆援㘤ퟝᇪ\uf0a2ㄉ\ue25a썈ͣ\ue49fⳛ\uf4f1巶阥罜ꙥ桬䦁觑").intern(), th, z2);
                            }
                        }

                        /* JADX WARN: Switch 'out' block B:14:0x0032 for B:17:0x0036 already processed. Defaulting to fallback option. */
                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static String m739(String str) {
                            char[] charArray;
                            switch (str != null ? (char) 1 : (char) 0) {
                                case 0:
                                    charArray = str;
                                    break;
                                default:
                                    int i2 = f895 + 119;
                                    f894 = i2 % 128;
                                    switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                                        case 0:
                                            charArray = str.toCharArray();
                                            Object obj = null;
                                            super.hashCode();
                                            break;
                                        default:
                                            charArray = str.toCharArray();
                                            break;
                                    }
                                    break;
                            }
                            char[] cArrM1103 = e.m1103(f896, charArray);
                            int i3 = f894 + 107;
                            f895 = i3 % 128;
                            if (i3 % 2 == 0) {
                            }
                            int i4 = 4;
                            while (true) {
                                switch (i4 < cArrM1103.length ? (char) 0 : (char) 1) {
                                    case 0:
                                        int i5 = f895 + 13;
                                        f894 = i5 % 128;
                                        if (i5 % 2 != 0) {
                                        }
                                        cArrM1103[i4] = (char) (((long) (cArrM1103[i4] ^ cArrM1103[i4 % 4])) ^ (((long) (i4 - 4)) * f896));
                                        i4++;
                                        break;
                                }
                                return new String(cArrM1103, 4, cArrM1103.length - 4);
                            }
                        }
                    });
                    m733(viewGroup.getChildAt(i));
                }
            }
        }

        /* JADX WARN: Switch 'out' block B:4:0x0017 for B:7:0x001f already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private void m733(View view) {
            Iterator it = new HashSet(this.f893).iterator();
            int i = f886 + 57;
            f888 = i % 128;
            if (i % 2 == 0) {
            }
            while (true) {
                switch (it.hasNext() ? '\r' : (char) 29) {
                    case '\r':
                        int i2 = f888 + 15;
                        f886 = i2 % 128;
                        switch (i2 % 2 != 0 ? (char) 14 : 'G') {
                            case 'G':
                                al.m705(al.this, (JSONObject) it.next(), view);
                                break;
                            default:
                                al.m705(al.this, (JSONObject) it.next(), view);
                                Object[] objArr = null;
                                int length = objArr.length;
                                break;
                        }
                        break;
                }
                return;
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final void m738(JSONObject jSONObject) {
            int i = f888 + 49;
            f886 = i % 128;
            if (i % 2 != 0) {
            }
            this.f893.add(jSONObject);
            int i2 = f886 + 97;
            f888 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0020  */
        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static String m735(int i, boolean z, String str, int i2, int i3) {
            Object obj;
            char[] cArr;
            int i4;
            int i5 = f886 + 105;
            f888 = i5 % 128;
            switch (i5 % 2 == 0 ? '<' : '_') {
                case '_':
                    if (str == null) {
                        obj = str;
                    } else {
                        char[] charArray = str.toCharArray();
                        i4 = f888 + 93;
                        f886 = i4 % 128;
                        if (i4 % 2 != 0) {
                        }
                        obj = charArray;
                    }
                    break;
                default:
                    Object obj2 = null;
                    super.hashCode();
                    switch (str != null ? 'A' : (char) 29) {
                        case 29:
                            obj = str;
                            break;
                        default:
                            char[] charArray2 = str.toCharArray();
                            i4 = f888 + 93;
                            f886 = i4 % 128;
                            if (i4 % 2 != 0) {
                            }
                            obj = charArray2;
                            break;
                    }
                    break;
            }
            char[] cArr2 = (char[]) obj;
            char[] cArr3 = new char[i];
            int i6 = 0;
            while (i6 < i) {
                int i7 = f888 + 17;
                f886 = i7 % 128;
                switch (i7 % 2 != 0 ? (char) 29 : (char) 25) {
                    case 25:
                        cArr3[i6] = (char) (cArr2[i6] + i3);
                        cArr3[i6] = (char) (cArr3[i6] - f887);
                        i6++;
                        break;
                    default:
                        cArr3[i6] = (char) (cArr2[i6] * i3);
                        cArr3[i6] = (char) (cArr3[i6] >>> f887);
                        i6 += 98;
                        break;
                }
            }
            switch (i2 > 0 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i8 = f886 + 11;
                    f888 = i8 % 128;
                    if (i8 % 2 == 0) {
                        char[] cArr4 = new char[i];
                        System.arraycopy(cArr3, 1, cArr4, 1, i);
                        System.arraycopy(cArr4, 1, cArr3, i << i2, i2);
                        System.arraycopy(cArr4, i2, cArr3, 0, i * i2);
                    } else {
                        char[] cArr5 = new char[i];
                        System.arraycopy(cArr3, 0, cArr5, 0, i);
                        System.arraycopy(cArr5, 0, cArr3, i - i2, i2);
                        System.arraycopy(cArr5, i2, cArr3, 0, i - i2);
                    }
                    break;
            }
            if (z) {
                cArr = new char[i];
                for (int i9 = 0; i9 < i; i9++) {
                    cArr[i9] = cArr3[(i - i9) - 1];
                }
            } else {
                cArr = cArr3;
            }
            return new String(cArr);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class d extends RecyclerView.OnScrollListener {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private static int f901;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int[] f902;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f903;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private Set<JSONObject> f904;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private Map<View, Boolean> f906;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/al$d;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/al$d;-><clinit>()V");
                safedk_al$d_clinit_eadde8810ca30e2e6e7bffbe9748be4c();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/al$d;-><clinit>()V");
            }
        }

        static void safedk_al$d_clinit_eadde8810ca30e2e6e7bffbe9748be4c() {
            f903 = 0;
            f901 = 1;
            f902 = new int[]{1384138331, 1192767436, -1194217121, -617144910, 1834196009, 2028466871, -1320273389, 180803006, -1018960185, 2070865429, 1000989843, 1810948095, -863431758, -1457891004, -1634194758, 1524574085, -409528482, 2025438863};
        }

        private d() {
            this.f904 = new HashSet();
            this.f906 = new WeakHashMap();
        }

        /* synthetic */ d(al alVar, byte b) {
            this();
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        static /* synthetic */ void m741(d dVar, View view) {
            int i = f903 + 77;
            f901 = i % 128;
            if (i % 2 == 0) {
            }
            dVar.m743(view);
            int i2 = f903 + 53;
            f901 = i2 % 128;
            switch (i2 % 2 == 0 ? '>' : '+') {
                case '+':
                    break;
                default:
                    Object obj = null;
                    super.hashCode();
                    break;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v2, types: [int] */
        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
            boolean z = 0;
            int i3 = f901 + 27;
            f903 = i3 % 128;
            try {
                switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 0:
                        super.onScrolled(recyclerView, i, i2);
                        m740(recyclerView);
                        break;
                    default:
                        super.onScrolled(recyclerView, i, i2);
                        m740(recyclerView);
                        int i4 = 25 / 0;
                        break;
                }
                int i5 = f903 + 97;
                z = i5 % 128;
                f901 = z;
                switch (i5 % 2 == 0 ? (char) 20 : '5') {
                    case 20:
                        Object[] objArr = null;
                        int length = objArr.length;
                        break;
                }
            } catch (Exception e) {
                bo.m976(m742(new int[]{-1541378211, 970946374, 2117258627, -438811999, 1669864550, 1596479249, 824424756, -575471554, -1744792617, -241605458, -74604824, -1277052095}, 22).intern(), m742(new int[]{-177164485, 884716405, -1012106405, -450003644, -579455266, 898714099, -1986773546, 524668809, 1595183397, -643651364}, 19).intern(), e, z);
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private void m740(ViewGroup viewGroup) {
            boolean z;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                synchronized (this.f906) {
                    z = !this.f906.containsKey(viewGroup.getChildAt(i));
                    if (z) {
                        this.f906.put(viewGroup.getChildAt(i), Boolean.TRUE);
                    }
                }
                if (z) {
                    viewGroup.getChildAt(i).addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.soomla.traceback.i.al.d.4

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static int f907;

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static int f908;

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static int[] f909;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/al$d$4;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/al$d$4;-><clinit>()V");
                                safedk_al$d$4_clinit_a44ab20c8b26ceaa8b061064e66c3d06();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/al$d$4;-><clinit>()V");
                            }
                        }

                        static void safedk_al$d$4_clinit_a44ab20c8b26ceaa8b061064e66c3d06() {
                            f907 = 0;
                            f908 = 1;
                            f909 = new int[]{1996013573, -614698189, -1886728239, -2144873828, 311698686, 1221778727, 321376329, 1702658985, -1028303658, -1116249441, 1672855902, -616822962, -1638788814, -844277574, -1881280228, -402074362, -761417660, -1059216501};
                        }

                        @Override // android.view.View.OnLayoutChangeListener
                        public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                            int i10 = f907 + 1;
                            f908 = i10 % 128;
                            if (i10 % 2 == 0) {
                            }
                            try {
                                d.m741(d.this, view);
                                int i11 = f908 + 23;
                                f907 = i11 % 128;
                                switch (i11 % 2 != 0 ? ';' : (char) 14) {
                                    case ';':
                                        Object[] objArr = null;
                                        int length = objArr.length;
                                        break;
                                }
                            } catch (Throwable th) {
                                bo.m976(m745(new int[]{-1030588564, -1110471006, 1642311003, 1106832270, -348067006, 2004907374, -864851702, 1255510480, 1801004189, -1143071321, -1005344649, 1658548178}, 22).intern(), m745(new int[]{1565220643, 755461291, -991366937, 1139289131, -709184529, -328665631, 1161900496, -768058720, -674605286, -1022034721, -1586030138, 1010218519}, 23).intern(), th, false);
                            }
                        }

                        /* JADX WARN: Code duplicated, block: B:14:0x007b  */
                        /* JADX WARN: Code duplicated, block: B:7:0x0024  */
                        /* JADX WARN: Code duplicated, block: B:9:0x0028  */
                        /* JADX WARN: Switch 'out' block B:5:0x0021 for B:8:0x0025 already processed. Defaulting to fallback option. */
                        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                            */
                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static java.lang.String m745(int[] r10, int r11) {
                            /*
                                r9 = 3
                                r8 = 2
                                r4 = 1
                                r2 = 0
                                int r0 = com.soomla.traceback.i.al.d.AnonymousClass4.f907
                                int r0 = r0 + 85
                                int r1 = r0 % 128
                                com.soomla.traceback.i.al.d.AnonymousClass4.f908 = r1
                                int r0 = r0 % 2
                                if (r0 != 0) goto L10
                            L10:
                                r0 = 4
                                char[] r5 = new char[r0]
                                int r0 = r10.length
                                int r0 = r0 << 1
                                char[] r6 = new char[r0]
                                int[] r0 = com.soomla.traceback.i.al.d.AnonymousClass4.f909
                                java.lang.Object r0 = r0.clone()
                                int[] r0 = (int[]) r0
                                r1 = r2
                            L21:
                                int r3 = r10.length
                                if (r1 >= r3) goto L7b
                                r3 = r2
                            L25:
                                switch(r3) {
                                    case 1: goto L74;
                                    default: goto L28;
                                }
                            L28:
                                r3 = r10[r1]
                                int r3 = r3 >> 16
                                char r3 = (char) r3
                                r5[r2] = r3
                                r3 = r10[r1]
                                char r3 = (char) r3
                                r5[r4] = r3
                                int r3 = r1 + 1
                                r3 = r10[r3]
                                int r3 = r3 >> 16
                                char r3 = (char) r3
                                r5[r8] = r3
                                int r3 = r1 + 1
                                r3 = r10[r3]
                                char r3 = (char) r3
                                r5[r9] = r3
                                com.soomla.traceback.i.h.m1114(r5, r0, r2)
                                int r3 = r1 << 1
                                char r7 = r5[r2]
                                r6[r3] = r7
                                int r3 = r1 << 1
                                int r3 = r3 + 1
                                char r7 = r5[r4]
                                r6[r3] = r7
                                int r3 = r1 << 1
                                int r3 = r3 + 2
                                char r7 = r5[r8]
                                r6[r3] = r7
                                int r3 = r1 << 1
                                int r3 = r3 + 3
                                char r7 = r5[r9]
                                r6[r3] = r7
                                int r1 = r1 + 2
                                int r3 = com.soomla.traceback.i.al.d.AnonymousClass4.f908
                                int r3 = r3 + 17
                                int r7 = r3 % 128
                                com.soomla.traceback.i.al.d.AnonymousClass4.f907 = r7
                                int r3 = r3 % 2
                                if (r3 == 0) goto L21
                                goto L21
                            L74:
                                java.lang.String r0 = new java.lang.String
                                r0.<init>(r6, r2, r11)
                                return r0
                            L7b:
                                r3 = r4
                                goto L25
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.al.d.AnonymousClass4.m745(int[], int):java.lang.String");
                        }
                    });
                    m743(viewGroup.getChildAt(i));
                }
            }
        }

        /* JADX WARN: Switch 'out' block B:3:0x000b for B:6:0x0013 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private void m743(View view) {
            Iterator it = new HashSet(this.f904).iterator();
            while (true) {
                switch (it.hasNext() ? 'G' : 'E') {
                    case 'G':
                        int i = f901 + 123;
                        f903 = i % 128;
                        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                            case 0:
                                al.m705(al.this, (JSONObject) it.next(), view);
                                break;
                            default:
                                al.m705(al.this, (JSONObject) it.next(), view);
                                Object[] objArr = null;
                                int length = objArr.length;
                                break;
                        }
                        break;
                }
                return;
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final void m744(JSONObject jSONObject) {
            int i = f903 + 115;
            f901 = i % 128;
            if (i % 2 == 0) {
            }
            this.f904.add(jSONObject);
            int i2 = f903 + 29;
            f901 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
            }
        }

        /* JADX WARN: Switch 'out' block B:8:0x0025 for B:11:0x0029 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static String m742(int[] iArr, int i) {
            char[] cArr;
            char[] cArr2;
            int[] iArr2;
            int i2 = f901 + 27;
            f903 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    cArr = new char[5];
                    cArr2 = new char[iArr.length >> 0];
                    iArr2 = (int[]) f902.clone();
                    break;
                default:
                    cArr = new char[4];
                    cArr2 = new char[iArr.length << 1];
                    iArr2 = (int[]) f902.clone();
                    break;
            }
            int i3 = 0;
            while (true) {
                switch (i3 < iArr.length ? (char) 1 : (char) 0) {
                    case 1:
                        int i4 = f903 + 51;
                        f901 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                        cArr[0] = (char) (iArr[i3] >> 16);
                        cArr[1] = (char) iArr[i3];
                        cArr[2] = (char) (iArr[i3 + 1] >> 16);
                        cArr[3] = (char) iArr[i3 + 1];
                        h.m1114(cArr, iArr2, false);
                        cArr2[i3 << 1] = cArr[0];
                        cArr2[(i3 << 1) + 1] = cArr[1];
                        cArr2[(i3 << 1) + 2] = cArr[2];
                        cArr2[(i3 << 1) + 3] = cArr[3];
                        i3 += 2;
                        break;
                }
                return new String(cArr2, 0, i);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    class c extends ArrayList<RecyclerView.OnScrollListener> {
        c(Collection<RecyclerView.OnScrollListener> collection) {
            if (collection != null) {
                addAll(collection);
            }
        }

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public final void clear() {
            ArrayList arrayList = new ArrayList();
            for (RecyclerView.OnScrollListener onScrollListener : this) {
                if (onScrollListener instanceof d) {
                    arrayList.add(onScrollListener);
                }
            }
            super.clear();
            addAll(arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002b A[PHI: r0
      0x002b: PHI (r0v4 java.lang.Class<android.widget.AbsListView>) = (r0v3 java.lang.Class<android.widget.AbsListView>), (r0v28 java.lang.Class<android.widget.AbsListView>) binds: [B:14:0x0029, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0089  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a A[PHI: r0
      0x001a: PHI (r0v26 java.lang.Class<android.widget.AbsListView>) = (r0v3 java.lang.Class<android.widget.AbsListView>), (r0v28 java.lang.Class<android.widget.AbsListView>) binds: [B:14:0x0029, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Switch 'out' block B:19:0x0041 for B:22:0x0048 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m711(Activity activity, View view, JSONObject jSONObject, List<Integer> list) {
        Class<AbsListView> cls;
        List listM1028;
        int i;
        List listM1020;
        b bVar;
        int i2 = f845 + 17;
        f843 = i2 % 128;
        if (i2 % 2 == 0) {
            cls = AbsListView.class;
            int i3 = 73 / 0;
            switch (view != null ? (char) 1 : (char) 0) {
                case 1:
                    listM1028 = bs.m1028(view, (Class) cls, false, list);
                    i = f843 + 5;
                    f845 = i % 128;
                    if (i % 2 == 0) {
                        listM1020 = listM1028;
                    } else {
                        listM1020 = listM1028;
                    }
                    break;
                default:
                    listM1020 = bs.m1020(activity, (Class) cls, false, list);
                    break;
            }
        } else {
            cls = AbsListView.class;
            if (view != null) {
                listM1028 = bs.m1028(view, (Class) cls, false, list);
                i = f843 + 5;
                f845 = i % 128;
                if (i % 2 == 0) {
                    listM1020 = listM1028;
                } else {
                    listM1020 = listM1028;
                }
            } else {
                listM1020 = bs.m1020(activity, (Class) cls, false, list);
            }
        }
        switch (listM1020 != null ? '>' : 'P') {
            case '>':
                Iterator it = listM1020.iterator();
                while (true) {
                    switch (it.hasNext() ? (char) 1 : (char) 0) {
                        case 1:
                            int i4 = f843 + 95;
                            f845 = i4 % 128;
                            if (i4 % 2 != 0) {
                            }
                            AbsListView absListView = (AbsListView) it.next();
                            try {
                                Field fieldM1039 = bt.m1039();
                                AbsListView.OnScrollListener onScrollListener = (AbsListView.OnScrollListener) fieldM1039.get(absListView);
                                if (onScrollListener instanceof b) {
                                    bVar = (b) onScrollListener;
                                } else {
                                    b bVar2 = new b(absListView, onScrollListener);
                                    fieldM1039.set(absListView, bVar2);
                                    bVar = bVar2;
                                }
                                bVar.m738(jSONObject);
                                int i5 = f845 + 71;
                                f843 = i5 % 128;
                                if (i5 % 2 == 0) {
                                }
                            } catch (Exception e) {
                            }
                            break;
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m700(String str, String str2, String str3, boolean z, boolean z2, String str4, String str5, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, View view, List<Integer> list, ViewFilter viewFilter) {
        List<String> listAsList;
        List<String> listAsList2;
        if (viewFilter == null || viewFilter.shouldKeep(view)) {
            if (z3) {
                am amVar = m693().get(view);
                if (amVar == null) {
                    am amVar2 = new am(this.f849, str2);
                    m693().put(view, amVar2);
                    amVar2.m747(view);
                    return;
                }
                switch (z4 ? (char) 1 : (char) 0) {
                    case 1:
                        amVar.m747(view);
                        break;
                }
                int i = f843 + 93;
                f845 = i % 128;
                switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        int i2 = 74 / 0;
                        break;
                }
                return;
            }
            List<WebView> listM1028 = bs.m1028(view, WebView.class, z5, list);
            if (view instanceof WebView) {
                if (listM1028 == null) {
                    listM1028 = new ArrayList();
                    int i3 = f845 + 55;
                    f843 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                }
                listM1028.add((WebView) view);
            }
            if (listM1028 != null) {
                for (final WebView webView : listM1028) {
                    int i4 = f845 + 25;
                    f843 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    switch (m694().get(webView) == null ? (char) 26 : (char) 24) {
                        case 24:
                            break;
                        default:
                            if (webView.getClass().getName().startsWith(str)) {
                                final aw awVar = new aw(this.f849, this.f859, str2);
                                switch (TextUtils.isEmpty(str4) ? (char) 0 : (char) 1) {
                                    case 1:
                                        listAsList = Arrays.asList(str4.split(m706(220, 1, (char) 35406).intern()));
                                        break;
                                    default:
                                        listAsList = null;
                                        break;
                                }
                                switch (TextUtils.isEmpty(str5) ? (char) 24 : 'F') {
                                    case 'F':
                                        listAsList2 = Arrays.asList(str5.split(m706(220, 1, (char) 35406).intern()));
                                        break;
                                    default:
                                        listAsList2 = null;
                                        break;
                                }
                                awVar.m860(str3, z, z2, listAsList, listAsList2, z6, z7, webView, false);
                                webView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.soomla.traceback.i.al.4

                                    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                                    private static int f866;

                                    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                                    private static int f867;

                                    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                    private static char[] f868;

                                    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                    private static long f869;

                                    static {
                                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/al$4;-><clinit>()V");
                                        if (DexBridge.isSDKEnabled("com.soomla")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/al$4;-><clinit>()V");
                                            safedk_al$4_clinit_37364dd80f8f7e44530957878d61e3c6();
                                            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/al$4;-><clinit>()V");
                                        }
                                    }

                                    static void safedk_al$4_clinit_37364dd80f8f7e44530957878d61e3c6() {
                                        f867 = 0;
                                        f866 = 1;
                                        f869 = -6148648703871778137L;
                                        f868 = new char[]{'S', 33512, 1281, 34744, 2768, 36098, 4042, 37597, 5457, 38828, 6898, 40264, 8122, 41502, 9552, 42881, 10769, 44409, 12250, 45577, 13673, 47041, 43563, 10427, 44882, 11764, 41088, 9997, 42477, 14481, 49014, 15838, 45190, 14095, 46555, 2156, 36643, 3538, 32874, 1850, 34232, 6250, 40716, 7610, 36945};
                                    }

                                    @Override // android.view.View.OnLayoutChangeListener
                                    public final void onLayoutChange(View view2, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
                                        int i13 = f867 + 93;
                                        f866 = i13 % 128;
                                        if (i13 % 2 == 0) {
                                        }
                                        try {
                                            awVar.mo805(webView);
                                            int i14 = f867 + 111;
                                            f866 = i14 % 128;
                                            if (i14 % 2 == 0) {
                                            }
                                        } catch (Throwable th) {
                                            bo.m976(m725(0, 22, (char) 0).intern(), m725(22, 23, (char) 43630).intern(), th, false);
                                        }
                                    }

                                    /* JADX WARN: Switch 'out' block B:8:0x0016 for B:10:0x001a already processed. Defaulting to fallback option. */
                                    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                    private static String m725(int i5, int i6, char c2) {
                                        char[] cArr;
                                        int i7;
                                        int i8 = 0;
                                        int i9 = f867 + 1;
                                        f866 = i9 % 128;
                                        switch (i9 % 2 == 0 ? (char) 0 : (char) 1) {
                                            case 1:
                                                cArr = new char[i6];
                                                break;
                                            default:
                                                cArr = new char[i6];
                                                i8 = 1;
                                                break;
                                        }
                                        int i10 = i8;
                                        while (true) {
                                            switch (i10 < i6 ? '\'' : ';') {
                                                case ';':
                                                    break;
                                                default:
                                                    int i11 = f866 + 71;
                                                    f867 = i11 % 128;
                                                    if (i11 % 2 != 0) {
                                                        cArr[i10] = (char) ((((long) f868[i5 % i10]) & (((long) i10) * f869)) - ((long) c2));
                                                        i7 = i10 + 51;
                                                    } else {
                                                        cArr[i10] = (char) ((((long) f868[i5 + i10]) ^ (((long) i10) * f869)) ^ ((long) c2));
                                                        i7 = i10 + 1;
                                                    }
                                                    i10 = i7;
                                                    break;
                                            }
                                            return new String(cArr);
                                        }
                                    }
                                });
                                m694().put(webView, awVar);
                                awVar.mo805(webView);
                            }
                            break;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Switch 'out' block B:3:0x000d for B:6:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m709(al alVar, Activity activity, Bundle bundle) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        Iterator<ar> it = alVar.m697().values().iterator();
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i = f843 + 111;
                    f845 = i % 128;
                    if (i % 2 != 0) {
                        it.next().m796(activity, bundle);
                        int length = (objArr2 == true ? 1 : 0).length;
                    } else {
                        it.next().m796(activity, bundle);
                    }
                    break;
            }
            int i2 = f843 + 27;
            f845 = i2 % 128;
            switch (i2 % 2 != 0 ? 'W' : '\'') {
                case '\'':
                    break;
                default:
                    int length2 = objArr.length;
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x001a for B:8:0x0021 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m704(al alVar, Activity activity, Bundle bundle) {
        int i = f843 + 31;
        f845 = i % 128;
        if (i % 2 != 0) {
        }
        Iterator<ar> it = alVar.m697().values().iterator();
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 1:
                    int i2 = f843 + 101;
                    f845 = i2 % 128;
                    switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 1:
                            it.next().m798(activity, bundle);
                            Object obj = null;
                            super.hashCode();
                            break;
                        default:
                            it.next().m798(activity, bundle);
                            break;
                    }
                    break;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m696(al alVar, Activity activity) {
        Iterator<ar> it;
        Object obj = null;
        int i = f843 + 119;
        f845 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Iterator<ar> it2 = alVar.m697().values().iterator();
                super.hashCode();
                it = it2;
                break;
            default:
                it = alVar.m697().values().iterator();
                break;
        }
        while (it.hasNext()) {
            int i2 = f845 + 121;
            f843 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    it.next().m795(activity);
                    break;
                default:
                    it.next().m795(activity);
                    super.hashCode();
                    break;
            }
        }
        int i3 = f843 + 123;
        f845 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:7:0x0021 for B:10:0x0028 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m703(al alVar, Activity activity) {
        Iterator<ar> it;
        int i = f845 + 15;
        f843 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                it = alVar.m697().values().iterator();
                break;
            default:
                Iterator<ar> it2 = alVar.m697().values().iterator();
                Object[] objArr = null;
                int length = objArr.length;
                it = it2;
                break;
        }
        while (true) {
            switch (it.hasNext() ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i2 = f843 + 93;
                    f845 = i2 % 128;
                    if (i2 % 2 != 0) {
                        it.next().m808(activity);
                        int i3 = 21 / 0;
                    } else {
                        it.next().m808(activity);
                    }
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x000e for B:6:0x0015 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m712(al alVar, Activity activity) {
        Iterator<ar> it = alVar.m697().values().iterator();
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 1:
                    int i = f843 + 67;
                    f845 = i % 128;
                    if (i % 2 != 0) {
                        it.next().m804(activity);
                        int i2 = 59 / 0;
                    } else {
                        it.next().m804(activity);
                    }
                    break;
            }
            int i3 = f843 + 117;
            f845 = i3 % 128;
            switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    Object obj = null;
                    super.hashCode();
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0012 for B:6:0x0019 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m699(al alVar, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(bb.f1171);
        Iterator<ar> it = alVar.m697().values().iterator();
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 1:
                    int i = f845 + 11;
                    f843 = i % 128;
                    if (i % 2 == 0) {
                    }
                    it.next().m799(strOptString);
                    break;
            }
            int i2 = f845 + 15;
            f843 = i2 % 128;
            switch (i2 % 2 == 0 ? 'J' : (char) 15) {
                case 15:
                    break;
                default:
                    int i3 = 7 / 0;
                    break;
            }
            return;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m708(al alVar, Activity activity) {
        int i = f845 + 123;
        f843 = i % 128;
        if (i % 2 == 0) {
        }
        Iterator<ar> it = alVar.m697().values().iterator();
        int i2 = f843 + 43;
        f845 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
        }
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 1:
                    it.next().m797(activity);
                    break;
                default:
                    return;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x01ff A[Catch: ClassNotFoundException -> 0x0293, TryCatch #0 {ClassNotFoundException -> 0x0293, blocks: (B:18:0x01a9, B:21:0x01b8, B:24:0x01cd, B:26:0x01d2, B:27:0x01dc, B:34:0x01fc, B:36:0x01ff, B:37:0x0206, B:40:0x0211, B:42:0x0215, B:43:0x0219, B:47:0x022d, B:61:0x0287, B:55:0x0268, B:51:0x024b), top: B:73:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x021f  */
    /* JADX WARN: Code duplicated, block: B:47:0x022d A[Catch: ClassNotFoundException -> 0x0293, TRY_ENTER, TRY_LEAVE, TryCatch #0 {ClassNotFoundException -> 0x0293, blocks: (B:18:0x01a9, B:21:0x01b8, B:24:0x01cd, B:26:0x01d2, B:27:0x01dc, B:34:0x01fc, B:36:0x01ff, B:37:0x0206, B:40:0x0211, B:42:0x0215, B:43:0x0219, B:47:0x022d, B:61:0x0287, B:55:0x0268, B:51:0x024b), top: B:73:0x01a9 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0287 A[Catch: ClassNotFoundException -> 0x0293, TRY_ENTER, TRY_LEAVE, TryCatch #0 {ClassNotFoundException -> 0x0293, blocks: (B:18:0x01a9, B:21:0x01b8, B:24:0x01cd, B:26:0x01d2, B:27:0x01dc, B:34:0x01fc, B:36:0x01ff, B:37:0x0206, B:40:0x0211, B:42:0x0215, B:43:0x0219, B:47:0x022d, B:61:0x0287, B:55:0x0268, B:51:0x024b), top: B:73:0x01a9 }] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m705(com.soomla.traceback.i.al r24, org.json.JSONObject r25, android.view.View r26) {
        /*
            Method dump skipped, instruction units count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.al.m705(com.soomla.traceback.i.al, org.json.JSONObject, android.view.View):void");
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0013 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m706(int i, int i2, char c2) {
        int i3 = f843 + 57;
        f845 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i5 = f845 + 87;
                    f843 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    cArr[i4] = (char) ((((long) f844[i + i4]) ^ (((long) i4) * f846)) ^ ((long) c2));
                    i4++;
                    break;
            }
            String str = new String(cArr);
            int i6 = f843 + 49;
            f845 = i6 % 128;
            if (i6 % 2 != 0) {
            }
            return str;
        }
    }
}
