package com.soomla.traceback.integrations.mopub;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mopub.network.AdResponse;
import com.outfit7.talkingfriends.MainProxy;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.JsCallback;
import com.soomla.traceback.JsonResultListener;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import com.tapjoy.TJAdUnitConstants;
import com.tonyodev.fetch.FetchService;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class h extends ConnectorAdListener {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static long f2282;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2283;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2284;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char[] f2285;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    Map<String, JSONObject> f2286;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/h;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/h;-><clinit>()V");
            safedk_h_clinit_4679e10872b83500520fcbcc870e9635();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/h;-><clinit>()V");
        }
    }

    public static String safedk_AdResponse_getAdType_78381f6e43631d4af733deff2295d569(AdResponse p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getAdType()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getAdType()Ljava/lang/String;");
        String adType = p0.getAdType();
        startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getAdType()Ljava/lang/String;");
        return adType;
    }

    public static String safedk_AdResponse_getDspCreativeId_2a22727b8be0b139c3492a9f288b1d05(AdResponse p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getDspCreativeId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getDspCreativeId()Ljava/lang/String;");
        String dspCreativeId = p0.getDspCreativeId();
        startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getDspCreativeId()Ljava/lang/String;");
        return dspCreativeId;
    }

    public static String safedk_AdResponse_getImpressionTrackingUrl_ec0844430db1dc367e925211cde76a8d(AdResponse p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getImpressionTrackingUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getImpressionTrackingUrl()Ljava/lang/String;");
        String impressionTrackingUrl = p0.getImpressionTrackingUrl();
        startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getImpressionTrackingUrl()Ljava/lang/String;");
        return impressionTrackingUrl;
    }

    public static String safedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849(AdResponse p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getNetworkType()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getNetworkType()Ljava/lang/String;");
        String networkType = p0.getNetworkType();
        startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getNetworkType()Ljava/lang/String;");
        return networkType;
    }

    public static String safedk_AdResponse_getStringBody_c642c93ac67effd476a31be23f2f5d92(AdResponse p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getStringBody()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getStringBody()Ljava/lang/String;");
        String stringBody = p0.getStringBody();
        startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getStringBody()Ljava/lang/String;");
        return stringBody;
    }

    static void safedk_h_clinit_4679e10872b83500520fcbcc870e9635() {
        f2283 = 0;
        f2284 = 1;
        f2282 = -5513788023684931581L;
        f2285 = new char[]{'a', 57447, 49223, 41066, 32888, 24678, 16484, 8316, 'l', 57442, 49232, 41024, 32841, 24642, 44650, 20078, 28273, 3695, 11880, 52862, 61040, 36450, 44658, 20087, 28275, 3689, 11842, 52829, 'u', 57456, 49251, 41054, 32873, 24685, 16452, 8316, '}', 57452, 49245, 41037, 32845, 24642, 16452, 8281, 'u', 57457, 49258, 41049, 32894, 24682, 16500, 8316, '`', 'j', 57456, 49234, 41062, 32837, 24673, 16504, 8304, '{', 57455, 'S', 57420, 49225, 41028, 32832, 24654, 16434, 8280, 'w', 57419, 49259, 41027, 32869, 24643, 16486, 8260, 'C', 57415, 49235, 41047, 32857, 24653, 'E', 57457, 49268, 41062, 32894, 24623, 16497, 8295, '}', 57466, 49258, 41032, 32842, 24640, 16394, 8286, 'U', 57415, 49219, 41033, 32796, 24655, 16419, 8247, ')', 57382, 49213, 41067, 32884, ' ', 57390, 49190, 45072, 20494, 28690, 4127, 12301, 53307, 61444, 36884, 45060, 20504, 28674, 4128, 12328, 53254, 61478, 36904, 45088, 1987, 59383, 51186, 42976, 34808, 26537, 18421, 10231, 2042, 59380, 51190, 42944, 34690, 26577, 18381, 10184, 2013, 59348, 51159, 42970, 34714, 26583, 18341, 10158, 1963, 59373, 51132, 42936, 34802, 26555, 18351, 10164, 1928, 59359, 51136, 24788, 32978, 41190, 49362, 57552, 206, 10249, 51223, 59436, 34824, 43036, 18460, 26649, 2051, 10263, 52236, 11267, 3093, 27651, 19464, 44058, 35843, 60440, 52248, 11289, 3098, 't', 57446, 49269, 41085, '_', 57456, 49204, 41082, 22038, 46626, 38439, 63029, 54829, 13948, 5666, 30260, 22062, 46633, 38457, 63003, 54809, 13843, 5721, 30235, 22037, 46597, 38411, 63006, 54863, 13830, 5730, 30329, 22133, 46626, 38461, 'm', 57459, 49231, 41060, 32892, 24666, 16480, 8313, 41731, 17181, 25377, 778, 8978, 49973, 58126, 33552, 41733, 'E', 57457, 49268, 41062, 32894, 24623, 16497, 8295, '}', 57466, 49258, 41032, 32842, 24640, 16394, 8260, ']', 57411, 49220, 41052, 32847, 24652, 16427, 8234, '&', 57451, 49191, 41023, 32818, 24632, 16506, 8251, 18, 57356, 49163, 41033, 32813, 24587, 16416, 8208, 11, 57355, 49169, 41199, 33015, 24802, 16560, 8365, '/', 57442, 49250, 41082, 32802, 24674, 16509, 8293, 'm', 57465, 49200, 41026, 32843, 24650, 16389, 8256, 31, 22877, 47427, 39282, 63818, 55628, 14716, 6480, 31040, 22857, 47455, 39239, 63847, 55665, 14686, 6526, 'm', 57459, 49223, 41069, 32856, 24694, 16482, 8304, 60902, 3559, 11763, 19917, 28149, 36346, 44513, 52725, 60895, 3571, 11770, 19916, 28097, 36309, 44525, 52675, 60867, 3553, 11653, 19947, 'E', 57457, 49268, 41062, 32894, 24623, 16501, 8304, 'l', 57455, 49271, 41039, 32835, 24583, 16457, 8268, ']', 57411, 49239, 41040, 32859, 24657, 16482, 8236, '&', 57389, 49185, 41073, 32818, 24613, 16437, 8240, '@', 57378, 49154, 41019, 32777, 24604, 16386, 8218, 22, 57352, 49179, 41147, 32932, 'm', 57459, 49278, 41046, 32879, 24675, 16505, '&', 'U', 57431, 49216, 40996, 32820, 'a', 57447, 49241, 41069, 32867, 24674, 16499, 8316, 'v'};
    }

    h(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f2286 = new HashMap();
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final JSONObject m1781(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1772((char) 0, 14, 0).intern(), str);
            jSONObject.put(m1772((char) 44547, 14, 14).intern(), str2);
            jSONObject.put(m1772((char) 0, 16, 28).intern(), true);
            jSONObject.put(m1772((char) 0, 9, 44).intern(), "");
            jSONObject.put(m1772((char) 0, 10, 53).intern(), getWebViewJs());
        } catch (JSONException e) {
            LogUtils.LogError(m1772((char) 0, 22, 63).intern(), new StringBuilder().append(m1772((char) 0, 29, 85).intern()).append(e).append(m1772((char) 0, 3, 114).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i = f2284 + 53;
        f2283 = i % 128;
        switch (i % 2 != 0 ? (char) 15 : '2') {
            case 15:
                int i2 = 31 / 0;
            default:
                return jSONObject;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final JSONObject m1777(String str, String str2) {
        int i = f2284 + 19;
        f2283 = i % 128;
        ?? r0 = i % 2 != 0 ? 65 : 15;
        try {
            switch (r0) {
                case 65:
                    JSONObject jSONObjectM1781 = m1781(str, str2);
                    jSONObjectM1781.put(m1772((char) 45173, 114, 51).intern(), false);
                    r0 = jSONObjectM1781;
                    break;
                default:
                    JSONObject jSONObjectM1782 = m1781(str, str2);
                    jSONObjectM1782.put(m1772((char) 45173, 17, 117).intern(), true);
                    r0 = jSONObjectM1782;
                    break;
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1772((char) 0, 22, 63).intern(), new StringBuilder().append(m1772((char) 0, 29, 85).intern()).append(e).append(m1772((char) 0, 3, 114).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i2 = f2284 + 83;
        f2283 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return r0;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final JSONObject m1775(JSONObject jSONObject, Advertising.AdType adType, String str, JSONObject jSONObject2) {
        Integer numValueOf;
        String strSubstring;
        if (jSONObject2 != null) {
            getAgent().copyJSONEntries(jSONObject, jSONObject2);
        }
        if (jSONObject.has(this.EVENT_KEY_CLICK_URL)) {
            int i = f2283 + 25;
            f2284 = i % 128;
            try {
                if (i % 2 == 0) {
                    jSONObject.put(this.EVENT_KEY_AD_PACKAGE, getAgent().extractPackageNameFromString(jSONObject.optString(this.EVENT_KEY_CLICK_URL)));
                    Object obj = null;
                    super.hashCode();
                } else {
                    jSONObject.put(this.EVENT_KEY_AD_PACKAGE, getAgent().extractPackageNameFromString(jSONObject.optString(this.EVENT_KEY_CLICK_URL)));
                }
            } catch (JSONException e) {
                LogUtils.LogError(m1772((char) 0, 22, 63).intern(), new StringBuilder().append(m1772((char) 1926, 35, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO).intern()).append(e.getLocalizedMessage()).toString());
            }
        }
        try {
            jSONObject.put(m1772((char) 24757, 6, 169).intern(), str);
            String str2 = this.EVENT_KEY_AD_TYPE;
            switch (adType != null ? (char) 1 : (char) 0) {
                case 1:
                    int i2 = f2284 + 27;
                    f2283 = i2 % 128;
                    switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            numValueOf = Integer.valueOf(adType.getValue());
                            Object obj2 = null;
                            super.hashCode();
                            break;
                        default:
                            numValueOf = Integer.valueOf(adType.getValue());
                            break;
                    }
                    break;
                default:
                    numValueOf = null;
                    break;
            }
            jSONObject.put(str2, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, getConnector().getConnectorName());
            jSONObject.put(this.EVENT_KEY_IV, TracebackMoPub.CONNECTOR_VERSION);
            jSONObject.put(this.EVENT_KEY_SIV, getConnector().getSdkVersion());
            String strOptString = jSONObject.optString(m1772((char) 10340, 9, 175).intern());
            if (!strOptString.equals(m1772((char) 52321, 11, 184).intern())) {
                switch (!strOptString.equals(m1772((char) 0, 4, MainProxy.STORAGE_PERMISSION_REQUEST).intern()) ? '\r' : '*') {
                    default:
                        if (strOptString.endsWith(m1772((char) 0, 4, 199).intern())) {
                            strSubstring = strOptString.substring(0, strOptString.lastIndexOf(m1772((char) 0, 4, 199).intern()));
                            int i3 = f2283 + 73;
                            f2284 = i3 % 128;
                            if (i3 % 2 == 0) {
                            }
                        } else {
                            strSubstring = strOptString;
                        }
                        jSONObject.put(this.EVENT_KEY_INTEGRATION, strSubstring);
                        jSONObject.put(this.EVENT_KEY_PLGN, getConnector().getConnectorName());
                    case '*':
                        return jSONObject;
                }
            }
        } catch (JSONException e2) {
            LogUtils.LogError(m1772((char) 0, 22, 63).intern(), new StringBuilder().append(m1772((char) 22099, 27, 203).intern()).append(e2.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0037 A[Catch: JSONException -> 0x0063, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0063, blocks: (B:3:0x0007, B:9:0x0031, B:16:0x0057, B:11:0x0037), top: B:25:0x0007 }] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final JSONObject m1776(AdResponse adResponse) {
        JSONObject jSONObject = new JSONObject();
        try {
            List<String> listM1779 = m1779(adResponse);
            String strM1771 = m1771(listM1779);
            jSONObject.put(m1772((char) 0, 8, 230).intern(), strM1771);
            if (strM1771 != null) {
                int i = f2284 + 113;
                f2283 = i % 128;
                switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                    case 0:
                        switch (listM1779.size() > 1 ? '2' : '\"') {
                            case '\"':
                                break;
                            default:
                                jSONObject.put(m1772((char) 41838, 9, 238).intern(), listM1779);
                                break;
                        }
                        break;
                    default:
                        if (listM1779.size() > 1) {
                            jSONObject.put(m1772((char) 41838, 9, 238).intern(), listM1779);
                        }
                        break;
                }
            } else {
                jSONObject.put(m1772((char) 41838, 9, 238).intern(), listM1779);
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1772((char) 0, 22, 63).intern(), new StringBuilder().append(m1772((char) 0, 48, 247).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i2 = f2284 + 37;
        f2283 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x001a. Please report as an issue. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final List<String> m1779(AdResponse adResponse) {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(safedk_AdResponse_getImpressionTrackingUrl_ec0844430db1dc367e925211cde76a8d(adResponse));
            int i = f2284 + 3;
            f2283 = i % 128;
            switch (i % 2 != 0 ? 'Z' : '\"') {
            }
        } catch (NoSuchMethodError e) {
            List list = (List) getObject(AdResponse.class, adResponse, getAgent().createFieldDefBuilder().setTypeToFind(List.class).build());
            if (list != null) {
                arrayList.addAll(list);
            }
        }
        int i2 = f2284 + 115;
        f2283 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1771(List<String> list) {
        int i = f2284 + 115;
        f2283 = i % 128;
        /*  JADX ERROR: Method code generation error
            java.lang.ClassCastException: class jadx.core.dex.nodes.InsnNode cannot be cast to class jadx.core.dex.instructions.SwitchInsn (jadx.core.dex.nodes.InsnNode and jadx.core.dex.instructions.SwitchInsn are in unnamed module of loader 'app')
            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:245)
            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            r3 = 1
            r2 = 0
            java.util.Iterator r4 = r6.iterator()
            int r0 = com.soomla.traceback.integrations.mopub.h.f2284
            int r0 = r0 + 115
            int r1 = r0 % 128
            com.soomla.traceback.integrations.mopub.h.f2283 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L48
            r0 = r3
        L13:
            switch(r0) {
                case 1: goto L16;
                default: goto L16;
            }
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L46
            java.lang.Object r0 = r4.next()
            java.lang.String r0 = (java.lang.String) r0
            r1 = 17
            r5 = 295(0x127, float:4.13E-43)
            java.lang.String r1 = m1772(r2, r1, r5)
            java.lang.String r1 = r1.intern()
            boolean r1 = r0.contains(r1)
            if (r1 == 0) goto L4a
            r1 = r2
        L35:
            switch(r1) {
                case 0: goto L39;
                default: goto L38;
            }
        L38:
            goto L16
        L39:
            int r1 = com.soomla.traceback.integrations.mopub.h.f2284
            int r1 = r1 + 61
            int r2 = r1 % 128
            com.soomla.traceback.integrations.mopub.h.f2283 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L45
        L45:
            return r0
        L46:
            r0 = 0
            goto L45
        L48:
            r0 = r2
            goto L13
        L4a:
            r1 = r3
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.h.m1771(java.util.List):java.lang.String");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m1778(AdResponse adResponse, final JsonResultListener jsonResultListener) {
        String str;
        final JSONObject jSONObject = new JSONObject();
        try {
            String strSafedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849 = safedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849(adResponse);
            jSONObject.put(m1772((char) 10340, 9, 175).intern(), strSafedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849);
            jSONObject.put(m1772((char) 22832, 15, FetchService.ACTION_RESUME).intern(), safedk_AdResponse_getDspCreativeId_2a22727b8be0b139c3492a9f288b1d05(adResponse));
            jSONObject.put(m1772((char) 0, 8, TJAdUnitConstants.MRAID_REQUEST_CODE).intern(), safedk_AdResponse_getAdType_78381f6e43631d4af733deff2295d569(adResponse));
            switch (!m1772((char) 52321, 11, 184).intern().equals(strSafedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849) ? (char) 1 : (char) 0) {
                case 1:
                    int i = f2283 + 61;
                    f2284 = i % 128;
                    if (i % 2 == 0) {
                    }
                    final String strIntern = m1772((char) 60801, 20, 335).intern();
                    if (strSafedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849 != null) {
                        int i2 = f2284 + 61;
                        f2283 = i2 % 128;
                        switch (i2 % 2 != 0 ? (char) 22 : (char) 24) {
                            case 22:
                                int i3 = 79 / 0;
                                str = strSafedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849;
                                break;
                            default:
                                str = strSafedk_AdResponse_getNetworkType_c5e970f4ce4228d30f40c236507b5849;
                                break;
                        }
                    } else {
                        str = "";
                    }
                    callUtilsJsFunction(new JsCallback() { // from class: com.soomla.traceback.integrations.mopub.h.4

                        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                        private static boolean f2287;

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        private static int f2288;

                        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                        private static int f2289;

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static char[] f2290;

                        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                        private static int f2291;

                        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                        private static boolean f2292;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/h$4;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/h$4;-><clinit>()V");
                                safedk_h$4_clinit_50cf6f7c6135a28b8a3622411b9687cc();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/h$4;-><clinit>()V");
                            }
                        }

                        static void safedk_h$4_clinit_50cf6f7c6135a28b8a3622411b9687cc() {
                            f2291 = 0;
                            f2289 = 1;
                            f2290 = new char[]{377, 390, 387, 359, 355, 353, 352, 341, 308, 356, 393, 374, 376, 381, 391, 392, 386, 345, 388, 373, 379, 382, 384, 378, 385};
                            f2292 = true;
                            f2287 = true;
                            f2288 = 276;
                        }

                        @Override // com.soomla.traceback.JsCallback
                        public final void onResult(String str2) {
                            try {
                                JSONObject jSONObject2 = new JSONObject(str2);
                                switch (jSONObject2.has(m1782(null, null, 127, "\u0082\u0083\u0082\u0082\u0081").intern()) ? 'C' : (char) 25) {
                                    case 'C':
                                        h.this.getAgent().sendErrorForIntegration(m1782(null, null, 127, "\u0082\u0081\u0091\u0081\u0090\u008f\u008e\u0087\u008d\u0088\u008c\u008b\u008a\u0083\u0086\u0089\u0088\u0087\u0086\u0085\u0085\u0084").intern(), (String) jSONObject2.remove(m1782(null, null, 127, "\u0082\u0083\u0082\u0082\u0081").intern()), m1782(null, null, 127, "\u008c\u008b\u008a\u0083\u0086").intern(), null, jSONObject2);
                                        int i4 = f2291 + 109;
                                        f2289 = i4 % 128;
                                        if (i4 % 2 == 0) {
                                        }
                                        break;
                                    default:
                                        jSONObject2.remove(h.this.EVENT_KEY_EMPTY);
                                        h.this.getAgent().copyJSONEntries(jSONObject, jSONObject2);
                                        int i5 = f2289 + 123;
                                        f2291 = i5 % 128;
                                        if (i5 % 2 != 0) {
                                        }
                                        break;
                                }
                            } catch (Exception e) {
                                h.this.getAgent().sendErrorForIntegration(m1782(null, null, 127, "\u0082\u0081\u0091\u0081\u0090\u008f\u008e\u0087\u008d\u0088\u008c\u008b\u008a\u0083\u0086\u0089\u0088\u0087\u0086\u0085\u0085\u0084").intern(), new StringBuilder().append(m1782(null, null, 127, "\u0089\u0099\u0083\u0082\u0098\u0089\u0090\u0097\u008b\u008f\u0081\u0082\u0089\u008f\u0096\u0089\u0095\u0091\u008e\u008f\u0082\u0094\u0093\u0089\u0082\u0083\u0082\u0082\u0092").intern()).append(strIntern).toString(), m1782(null, null, 127, "\u008c\u008b\u008a\u0083\u0086").intern(), e);
                            }
                            jsonResultListener.onResult(jSONObject);
                            int i6 = f2291 + 17;
                            f2289 = i6 % 128;
                            if (i6 % 2 == 0) {
                            }
                        }

                        @Override // com.soomla.traceback.JsCallback
                        public final void onError(String str2) {
                            int i4 = f2291 + 103;
                            f2289 = i4 % 128;
                            if (i4 % 2 == 0) {
                            }
                            h.this.getAgent().sendErrorForIntegration(m1782(null, null, 127, "\u0082\u0081\u0091\u0081\u0090\u008f\u008e\u0087\u008d\u0088\u008c\u008b\u008a\u0083\u0086\u0089\u0088\u0087\u0086\u0085\u0085\u0084").intern(), str2, m1782(null, null, 127, "\u008c\u008b\u008a\u0083\u0086").intern(), null);
                            jsonResultListener.onResult(jSONObject);
                            int i5 = f2291 + 27;
                            f2289 = i5 % 128;
                            if (i5 % 2 == 0) {
                            }
                        }

                        /* JADX WARN: Switch 'out' block B:29:0x0077 for B:31:0x007b already processed. Defaulting to fallback option. */
                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static String m1782(int[] iArr, String str2, int i4, String str3) throws UnsupportedEncodingException {
                            byte[] bytes;
                            char[] charArray;
                            int i5 = 0;
                            int i6 = f2291 + 79;
                            f2289 = i6 % 128;
                            if (i6 % 2 == 0) {
                            }
                            if (str3 != null) {
                                int i7 = f2289 + 63;
                                f2291 = i7 % 128;
                                switch (i7 % 2 != 0 ? (char) 1 : (char) 0) {
                                    case 0:
                                        bytes = str3.getBytes("ISO-8859-1");
                                        break;
                                    default:
                                        bytes = str3.getBytes("ISO-8859-1");
                                        Object obj = null;
                                        super.hashCode();
                                        break;
                                }
                            } else {
                                bytes = str3;
                            }
                            byte[] bArr = bytes;
                            switch (str2 != null ? '\\' : '9') {
                                case '9':
                                    charArray = str2;
                                    break;
                                default:
                                    charArray = str2.toCharArray();
                                    break;
                            }
                            char[] cArr = charArray;
                            char[] cArr2 = f2290;
                            int i8 = f2288;
                            if (!f2292) {
                                if (!f2287) {
                                    int length = iArr.length;
                                    char[] cArr3 = new char[length];
                                    int i9 = 0;
                                    while (true) {
                                        switch (i9 < length ? (char) 1 : (char) 0) {
                                            case 0:
                                                return new String(cArr3);
                                            default:
                                                cArr3[i9] = (char) (cArr2[iArr[(length - 1) - i9] - i4] - i8);
                                                i9++;
                                                break;
                                        }
                                    }
                                } else {
                                    int length2 = cArr.length;
                                    char[] cArr4 = new char[length2];
                                    while (true) {
                                        switch (i5 < length2 ? '\r' : 'b') {
                                            case '\r':
                                                int i10 = f2289 + 111;
                                                f2291 = i10 % 128;
                                                if (i10 % 2 != 0) {
                                                }
                                                cArr4[i5] = (char) (cArr2[cArr[(length2 - 1) - i5] - i4] - i8);
                                                i5++;
                                                break;
                                        }
                                        return new String(cArr4);
                                    }
                                }
                            } else {
                                int i11 = f2289 + 47;
                                f2291 = i11 % 128;
                                if (i11 % 2 != 0) {
                                }
                                int length3 = bArr.length;
                                char[] cArr5 = new char[length3];
                                while (i5 < length3) {
                                    cArr5[i5] = (char) (cArr2[bArr[(length3 - 1) - i5] + i4] - i8);
                                    i5++;
                                }
                                return new String(cArr5);
                            }
                        }
                    }, strIntern, str, safedk_AdResponse_getStringBody_c642c93ac67effd476a31be23f2f5d92(adResponse));
                    int i4 = f2284 + 115;
                    f2283 = i4 % 128;
                    switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 0:
                            break;
                        default:
                            Object[] objArr = null;
                            int length = objArr.length;
                            break;
                    }
                default:
                    jsonResultListener.onResult(jSONObject);
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1772((char) 0, 22, 63).intern(), new StringBuilder().append(m1772((char) 0, 45, 355).intern()).append(e.getLocalizedMessage()).toString());
        }
        LogUtils.LogError(m1772((char) 0, 22, 63).intern(), new StringBuilder().append(m1772((char) 0, 45, 355).intern()).append(e.getLocalizedMessage()).toString());
        jsonResultListener.onResult(jSONObject);
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static String m1773(String str) {
        String strSubstring;
        try {
            switch (str.contains(m1772((char) 0, 7, 400).intern()) ? '\t' : '9') {
                case '\t':
                    String strSubstring2 = str.substring(str.indexOf(m1772((char) 0, 7, 400).intern()) + 8);
                    switch (strSubstring2.contains(m1772((char) 0, 1, IronSourceConstants.BANNER_AD_READY_RESULT).intern()) ? (char) 0 : (char) 1) {
                        case 0:
                            int i = f2283 + 107;
                            f2284 = i % 128;
                            if (i % 2 == 0) {
                            }
                            strSubstring = strSubstring2.substring(0, strSubstring2.indexOf(m1772((char) 0, 1, IronSourceConstants.BANNER_AD_READY_RESULT).intern()));
                            break;
                        default:
                            strSubstring = strSubstring2;
                            break;
                    }
                    return URLDecoder.decode(strSubstring, m1772((char) 0, 5, IronSourceConstants.BANNER_AD_CLICKED).intern());
                default:
                    int i2 = f2284 + 113;
                    f2283 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    return null;
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final JSONObject m1774(String str, String str2) {
        int i = f2283 + 91;
        f2284 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObject = null;
        String queryParameter = getAgent().getQueryParameter(str, m1772((char) 0, 9, 413).intern());
        if (queryParameter != null) {
            jSONObject = new JSONObject();
            try {
                jSONObject.put(this.EVENT_KEY_ADVERTISER_ID, queryParameter);
                jSONObject.put(this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.DOMAIN.getValue());
                jSONObject.put(this.EVENT_KEY_DESTINATION_URL, str2);
            } catch (JSONException e) {
            }
        }
        int i2 = f2283 + 25;
        f2284 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final JSONObject m1780(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        String str = this.EVENT_KEY_DESTINATION_URL;
        try {
            jSONObject2.put(str, jSONObject.optString(str, null));
        } catch (JSONException e) {
        }
        String str2 = this.EVENT_KEY_FINAL_URL;
        try {
            jSONObject2.put(str2, jSONObject.optString(str2, null));
            int i = f2283 + 57;
            f2284 = i % 128;
            if (i % 2 == 0) {
            }
        } catch (JSONException e2) {
        }
        String str3 = this.EVENT_KEY_SOURCE_URL;
        try {
            jSONObject2.put(str3, jSONObject.optString(str3, null));
        } catch (JSONException e3) {
        }
        String str4 = this.EVENT_KEY_ADVERTISER_ID;
        try {
            jSONObject2.put(str4, jSONObject.optString(str4, null));
        } catch (JSONException e4) {
        }
        String str5 = this.EVENT_KEY_ADVERTISER_ID_TYPE;
        try {
            jSONObject2.put(str5, jSONObject.optString(str5, null));
            int i2 = f2284 + 113;
            f2283 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        } catch (JSONException e5) {
        }
        String str6 = this.EVENT_KEY_ADVERTISER_ID_SOURCE;
        try {
            jSONObject2.put(str6, jSONObject.optString(str6, null));
        } catch (JSONException e6) {
        }
        jSONObject.remove(this.EVENT_KEY_DESTINATION_URL);
        jSONObject.remove(this.EVENT_KEY_FINAL_URL);
        jSONObject.remove(this.EVENT_KEY_SOURCE_URL);
        jSONObject.remove(this.EVENT_KEY_ADVERTISER_ID);
        jSONObject.remove(this.EVENT_KEY_ADVERTISER_ID_TYPE);
        jSONObject.remove(this.EVENT_KEY_ADVERTISER_ID_SOURCE);
        return jSONObject2;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1772(char c, int i, int i2) {
        int i3 = f2284 + 3;
        f2283 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        char[] cArr = new char[i];
        int i4 = 0;
        while (true) {
            switch (i4 < i ? (char) 0 : (char) 1) {
                case 0:
                    cArr[i4] = (char) ((((long) f2285[i2 + i4]) ^ (((long) i4) * f2282)) ^ ((long) c));
                    i4++;
                    break;
                default:
                    String str = new String(cArr);
                    int i5 = f2284 + 7;
                    f2283 = i5 % 128;
                    switch (i5 % 2 != 0 ? 'J' : 'W') {
                        default:
                            Object[] objArr = null;
                            int length = objArr.length;
                        case 'W':
                            return str;
                    }
                    break;
            }
        }
    }
}
