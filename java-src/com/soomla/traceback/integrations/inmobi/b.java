package com.soomla.traceback.integrations.inmobi;

import com.inmobi.ads.AdContainer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.SoomlaConnector;
import java.lang.reflect.Field;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class b extends ConnectorAdListener {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2135;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2136;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static long f2137;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String f2138;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/b;-><clinit>()V");
            safedk_b_clinit_406a65cdc96a41387b4d2503219397f2();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/b;-><clinit>()V");
        }
    }

    public static String safedk_a_d_62af076bf97e5aab341532a4ccca5b86() {
        Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/commons/a/a;->d()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/a/a;->d()Ljava/lang/String;");
        String strD = com.inmobi.commons.a.a.d();
        startTimeStats.stopMeasure("Lcom/inmobi/commons/a/a;->d()Ljava/lang/String;");
        return strD;
    }

    public static String safedk_a_e_66a64afbafd8758732f57f38859812c4() {
        Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/commons/a/a;->e()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/a/a;->e()Ljava/lang/String;");
        String strE = com.inmobi.commons.a.a.e();
        startTimeStats.stopMeasure("Lcom/inmobi/commons/a/a;->e()Ljava/lang/String;");
        return strE;
    }

    static void safedk_b_clinit_406a65cdc96a41387b4d2503219397f2() {
        f2136 = 0;
        f2135 = 1;
        f2137 = -2971466914277977737L;
    }

    b(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final JSONObject m1672(JSONObject jSONObject, Advertising.AdType adType, String str) {
        Integer numValueOf;
        if (this.f2138 == null) {
            int i = f2136 + 63;
            f2135 = i % 128;
            switch (i % 2 == 0 ? (char) 24 : '_') {
                case '_':
                    this.f2138 = m1666();
                    break;
                default:
                    this.f2138 = m1666();
                    int i2 = 22 / 0;
                    break;
            }
        }
        try {
            jSONObject.put(m1667("\ud88f䦙\u200aᢹ\uf324ꯉ艃竪商ఔ").intern(), this.f2138);
            jSONObject.put(m1667("ᓋ藌뢍꽷숸\uf6e5\uedd8\u009f㝁⨠廐疪").intern(), str);
            String str2 = this.EVENT_KEY_AD_TYPE;
            switch (adType != null ? (char) 0 : (char) 1) {
                case 1:
                    numValueOf = null;
                    break;
                default:
                    int i3 = f2136 + 113;
                    f2135 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    numValueOf = Integer.valueOf(adType.getValue());
                    break;
            }
            jSONObject.put(str2, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, ((i) getConnector()).getConnectorName());
            jSONObject.put(this.EVENT_KEY_IV, ((i) getConnector()).getConnectorVersion());
            jSONObject.put(this.EVENT_KEY_SIV, ((i) getConnector()).getSdkVersion());
        } catch (JSONException e) {
            LogUtils.LogError(m1667("ល蚿븎ퟩ콖\ue73cᲔ㑪ⷦ䕪紴銱詑ꏁ\udb4c\uf306\ue88bU㧢冂䤎纮陀迨").intern(), new StringBuilder().append(m1667("릡⢓\ue247뷦瞜ㄠ좑艳對ុ템棨⊒ﰴ럞焸ଂ슰鱀埪ᆗꭢ拋㱳\uf600놠䬗ʬ").intern()).append(e.getLocalizedMessage()).toString());
        }
        return jSONObject;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0027. Please report as an issue. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1666() {
        int i = f2136 + 79;
        f2135 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            String strSafedk_a_d_62af076bf97e5aab341532a4ccca5b86 = safedk_a_d_62af076bf97e5aab341532a4ccca5b86();
            switch (strSafedk_a_d_62af076bf97e5aab341532a4ccca5b86 instanceof String ? '@' : (char) 4) {
                case '@':
                    int i2 = f2136 + 45;
                    f2135 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    return strSafedk_a_d_62af076bf97e5aab341532a4ccca5b86.toString();
                default:
                    int i3 = f2135 + 45;
                    f2136 = i3 % 128;
                    switch (i3 % 2 != 0 ? '\"' : (char) 16) {
                    }
                    return safedk_a_e_66a64afbafd8758732f57f38859812c4();
            }
        } catch (NoSuchMethodError e) {
        }
        return safedk_a_e_66a64afbafd8758732f57f38859812c4();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:15:0x007d. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final String m1669(Object obj) {
        switch (obj != null ? '1' : '8') {
            case '8':
                int i = f2136 + 17;
                f2135 = i % 128;
                switch (i % 2 == 0 ? '\t' : 'H') {
                }
                return null;
            default:
                int i2 = f2136 + 67;
                f2135 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                try {
                    return Long.toString(getAgent().getField(obj.getClass(), getAgent().createFieldDefBuilder().setTypeToFind(Long.TYPE).addModifiersToExclude(6).searchInSuperclass(true).build()).getLong(obj));
                } catch (Exception e) {
                    getAgent().sendErrorForIntegration(m1667("ល蚿븎ퟩ콖\ue73cᲔ㑪ⷦ䕪紴銱詑ꏁ\udb4c\uf306\ue88bU㧢冂䤎纮陀迨").intern(), m1667("䮭\uda9fٟ爂뾬\ueb64坙肫챺㠖旁텱ᴅ䛙눡︤⯋靫쌾\u0cc5碞ꐣᇇ嶈褆\uf2f6").intern(), ((i) getConnector()).getConnectorDisplayName(), e);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final Object m1670(Object obj, Class cls) {
        int i = f2135 + 103;
        f2136 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            Object objM1665 = m1665((AdContainer) getAgent().getFirstFieldOfType(obj, AdContainer.class).get(obj), cls);
            int i2 = f2135 + 83;
            f2136 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return objM1665;
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1667("ល蚿븎ퟩ콖\ue73cᲔ㑪ⷦ䕪紴銱詑ꏁ\udb4c\uf306\ue88bU㧢冂䤎纮陀迨").intern(), m1667("킙䆫〷\ue0ce퍼菸狁┿ᗚ쑢듹枍嘵ە契ꧡ颃䬋㯛\uea45\udaf7").intern(), ((i) getConnector()).getConnectorDisplayName(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Object m1665(AdContainer adContainer, final Class cls) {
        Object objM1668;
        try {
            ObjectField objectField = getAgent().getObjectField(adContainer, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.inmobi.b.1
                @Override // com.soomla.traceback.ObjectFieldChecker
                public final boolean check(ObjectField objectField2) {
                    return cls.isAssignableFrom(objectField2.getField().getType()) && objectField2.getValue() != null;
                }
            }, new FieldGetter() { // from class: com.soomla.traceback.integrations.inmobi.b.3
                @Override // com.soomla.traceback.FieldGetter
                public final Field[] get(Object obj) {
                    return b.this.getAgent().getFields(obj, true);
                }
            }, Arrays.asList(m1667("稏\ueb1b攆Ｗ祥\uf355䵃읳䅠\udb92喈꿼").intern()), 5);
            switch (objectField != null ? (char) 28 : 'Z') {
                case 28:
                    objM1668 = m1668(objectField.getValue());
                    int i = f2135 + 35;
                    f2136 = i % 128;
                    if (i % 2 != 0) {
                    }
                    return objM1668;
                default:
                    objM1668 = null;
                    int i2 = f2135 + 85;
                    f2136 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    return objM1668;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1667("ល蚿븎ퟩ콖\ue73cᲔ㑪ⷦ䕪紴銱詑ꏁ\udb4c\uf306\ue88bU㧢冂䤎纮陀迨").intern(), m1667("ꞹ㚋\ude77昮\u0ffc힘缁ܑ곑瓖ᰪꗡ䶯ᕓ봍䋵\uea89뉗威").intern(), ((i) getConnector()).getConnectorDisplayName(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0081  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d1  */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0082. Please report as an issue. */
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
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final java.lang.Object m1668(java.lang.Object r9) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.inmobi.b.m1668(java.lang.Object):java.lang.Object");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1671(String str, Advertising.AdType adType, String str2, JSONObject jSONObject, boolean z) {
        int i = f2135 + 5;
        f2136 = i % 128;
        if (i % 2 != 0) {
        }
        ((i) getConnector()).m1717(str);
        ((i) getConnector()).m1714(adType);
        ((i) getConnector()).m1711(str2);
        ((i) getConnector()).m1719(jSONObject);
        ((i) getConnector()).m1716(z);
        int i2 = f2136 + 9;
        f2135 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : '\f') {
            case 0:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1667(String str) {
        Object charArray;
        int i = f2135 + 11;
        f2136 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
                switch (str != null ? (char) 1 : (char) 0) {
                    case 1:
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
        char[] cArr = (char[]) charArray;
        char c = cArr[0];
        char[] cArr2 = new char[cArr.length - 1];
        for (int i2 = 1; i2 < cArr.length; i2++) {
            cArr2[i2 - 1] = (char) (((long) (cArr[i2] ^ (i2 * c))) ^ f2137);
        }
        String str2 = new String(cArr2);
        int i3 = f2135 + 89;
        f2136 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 55 / 0;
        }
        return str2;
    }
}
