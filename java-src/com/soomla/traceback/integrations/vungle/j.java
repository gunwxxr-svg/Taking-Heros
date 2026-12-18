package com.soomla.traceback.integrations.vungle;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.WebView;
import com.outfit7.talkingfriends.MainProxy;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SoomlaConnector;
import com.vungle.warren.Vungle;
import com.vungle.warren.model.Advertisement;
import com.vungle.warren.model.Placement;
import com.vungle.warren.presenter.AdvertisementPresenter;
import com.vungle.warren.ui.VungleActivity;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends c {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f2665;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f2666;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f2667;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static long f2668;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/j;-><clinit>()V");
            safedk_j_clinit_bdab857206057d71d39e4431f310348f();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/j;-><clinit>()V");
        }
    }

    public static String safedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175(Advertisement p0) {
        Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/model/Advertisement;->getAdMarketId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/model/Advertisement;->getAdMarketId()Ljava/lang/String;");
        String adMarketId = p0.getAdMarketId();
        startTimeStats.stopMeasure("Lcom/vungle/warren/model/Advertisement;->getAdMarketId()Ljava/lang/String;");
        return adMarketId;
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Placement_isIncentivized_2daf7a76547fa7d44ae85a928d14351a(Placement p0) {
        Logger.d("Vungle|SafeDK: Call> Lcom/vungle/warren/model/Placement;->isIncentivized()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.b)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.b, "Lcom/vungle/warren/model/Placement;->isIncentivized()Z");
        boolean zIsIncentivized = p0.isIncentivized();
        startTimeStats.stopMeasure("Lcom/vungle/warren/model/Placement;->isIncentivized()Z");
        return zIsIncentivized;
    }

    static void safedk_j_clinit_bdab857206057d71d39e4431f310348f() {
        f2666 = 0;
        f2665 = 1;
        f2668 = -6432014296844322041L;
        f2667 = new char[]{'S', 15176, 30273, 45400, 60496, 10082, 25098, 40293, 55370, 4958, 20005, 35112, 50230, 65338, 14849, 29954, 45094, 60162, 9744, 25058, 40160, 55286, 4812, 19863, 39745, 41073, 60792, 10878, 30570, 48135, 63817, 1616, 17224, 34895, 54571, 4647, 24375, 25727, 41223, 60957, 11012, 28730, 48414, 'V', 15218, 30304, 45426, 60528, 10054, 25212, 40199, 'j', 15220, 30298, 45434, 60501, 10061, 25152, 40276, 55387, 4939, 23879, 26231, 11134, 60536, 45420, 31233, 16203, 49217, 34143, 20060, 4912, 54310, 39224, 41534, 26432, 10264, 60695, 46593, 31497, 15607, 49582, 35553, 20473, 4305, 54731, 40640, 41927, 25733, 10726, 47225, 33651, 52855, 56683, 58992, 43892, 27757, 12642, 64085, 48980, 16452, 1367, 'E', 15221, 30332, 45434, 60526, 9987, 25165, 40276, 55372, 4939, 20015, 35107, 50227, 65403, 14883, 29965, 45062, 60178, 9740, 25073, 40165, 55264, 4863, 19916, 35021, 50113, 65218, 14829, 29878, 44974, 60065, 9660, 24718, 39827, 54923, 4487, 'E', 15221, 30332, 45434, 60526, 9987, 25165, 40276, 55372, 4939, 20015, 35107, 50227, 65403, 14883, 29965, 45092, 60174, 9742, 25056, 'C', 15187, 30287, 45386, 60510, 10102, 25214, 40293, 55415, 4977, 19993, 35096, 50182, 65303, 'a', 15223, 30334, 45403, 60541, 10062, 25167, 1660, 15722, 28771, 46967, 60015, 8543, 25690, 39753, 20238, 29720, 14609, 65086, 41750, 26687, 11558, 31426, 16852, 3293, 52169, 38619, 24037, 6394, 59377, 41705, 27125, 13461, 62362, 48798, 34199, 16559, 48102, 32982, 52703, 2777, 22477, 40096, 55790, 9975, 25583, 43240, 62860, 12928, 32656, 17624, 33160, 52903, 2979, 20625, 40357, 55890, 10077, 27729, 43289, 63076, 13156, 30846, 17717, 33375, 52995, 5150, 20756, 40456, 56119, 8237, 27966, 43571, 63282, 13253, 30919, 17862, 45516, 35580, 51189, 243, 24039, 38538, 54212, 11485, 27077, 41666, 65446, 14506, 30138, 20210, 35754, 50308, 399, 23195, 38789, 53368, 11628, 26217, 41846, 64581, 14660, 29256, 20299};
    }

    j(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003d  */
    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˋ */
    public final String mo1972() {
        Vungle vungle;
        int i = f2666 + 101;
        f2665 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 0:
                    vungle = (Vungle) getAgent().getField(Vungle.class, getAgent().createFieldDefBuilder().setTypeToFind(Vungle.class).build()).get(null);
                    int i2 = 92 / 0;
                    switch (vungle != null ? 'H' : '6') {
                        case '6':
                            return null;
                    }
                default:
                    vungle = (Vungle) getAgent().getField(Vungle.class, getAgent().createFieldDefBuilder().setTypeToFind(Vungle.class).build()).get(null);
                    switch (vungle == null ? (char) 0 : (char) 1) {
                        case 1:
                            break;
                        default:
                            return null;
                    }
                    break;
            }
            int i3 = f2665 + 45;
            f2666 = i3 % 128;
            if (i3 % 2 != 0) {
                return (String) getAgent().getField(Vungle.class, getAgent().createFieldDefBuilder().setTypeToFind(String.class).addModifiersToExclude(39).build()).get(vungle);
            }
            return (String) getAgent().getField(Vungle.class, getAgent().createFieldDefBuilder().setTypeToFind(String.class).addModifiersToExclude(8).build()).get(vungle);
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m2007(24, (char) 0, 0).intern(), m2007(19, (char) 39684, 24).intern(), getConnector().getConnectorDisplayName(), e);
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˋ */
    public final void mo1974(Activity activity) {
        int i = f2666 + 17;
        f2665 = i % 128;
        if (i % 2 == 0) {
        }
        this.f2594 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(activity.getIntent(), m2007(9, (char) 56603, 93).intern());
        AdvertisementPresenter advertisementPresenterM2010 = m2010(activity);
        this.f2596 = m2006(advertisementPresenterM2010);
        ((c) this).f2595 = m2005(advertisementPresenterM2010);
        int i2 = f2666 + 17;
        f2665 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˎ */
    public final JSONObject mo1975(Activity activity) {
        JSONObject jSONObjectM2005;
        int i = f2666 + 125;
        f2665 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                jSONObjectM2005 = m2005(m2010(activity));
                break;
            default:
                jSONObjectM2005 = m2005(m2010(activity));
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f2666 + 107;
        f2665 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObjectM2005;
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˋ */
    public final JSONObject mo1973(WebView webView) {
        int i = f2666 + 69;
        f2665 = i % 128;
        switch (i % 2 == 0 ? 'M' : (char) 21) {
            case 'M':
                int i2 = 9 / 0;
                break;
        }
        int i3 = f2665 + 115;
        f2666 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 21 : '\t') {
            default:
                int i4 = 20 / 0;
            case 21:
                return null;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2666 + 57;
        f2665 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupActivityListener(mo1970(VungleActivity.class.getName(), m2007(8, (char) 0, 43).intern()));
        int i2 = f2666 + 95;
        f2665 = i2 % 128;
        switch (i2 % 2 == 0 ? 'M' : 'C') {
            case 'C':
                break;
            default:
                int i3 = 13 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        int i = f2665 + 53;
        f2666 = i % 128;
        switch (i % 2 != 0 ? '1' : (char) 17) {
            case 17:
                mo1971(m2007(8, (char) 0, 43).intern());
                break;
            default:
                mo1971(m2007(19, (char) 0, 6).intern());
                break;
        }
        int i2 = f2666 + 35;
        f2665 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 11) {
            case 1:
                int i3 = 5 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2666 + 31;
        f2665 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                getAgent().removeActivityListener(mo1970(VungleActivity.class.getName(), m2007(30, (char) 0, 33).intern()));
                break;
            default:
                getAgent().removeActivityListener(mo1970(VungleActivity.class.getName(), m2007(8, (char) 0, 43).intern()));
                break;
        }
        int i2 = f2665 + 99;
        f2666 = i2 % 128;
        if (i2 % 2 != 0) {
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
    /* JADX WARN: Type inference failed for: r1v10 */
    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˊ */
    public final JSONObject mo1970(String str, String str2) {
        int i = f2665 + 105;
        f2666 = i % 128;
        ?? r0 = i % 2 != 0 ? 5 : 43;
        try {
            switch (r0) {
                case 43:
                    JSONObject jSONObjectMo1970 = super.mo1970(str, str2);
                    jSONObjectMo1970.put(m2007(10, (char) 0, 51).intern(), getWebViewJs());
                    r0 = jSONObjectMo1970;
                    break;
                default:
                    JSONObject jSONObjectMo1971 = super.mo1970(str, str2);
                    jSONObjectMo1971.put(m2007(97, (char) 0, 88).intern(), getWebViewJs());
                    r0 = jSONObjectMo1971;
                    break;
            }
        } catch (JSONException e) {
            LogUtils.LogError(m2007(24, (char) 0, 0).intern(), new StringBuilder().append(m2007(29, (char) 23810, 61).intern()).append(e).append(m2007(3, (char) 47193, 90).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i2 = f2666 + 57;
        f2665 = i2 % 128;
        switch (i2 % 2 == 0 ? '<' : (char) 1) {
            default:
                ?? r1 = 0;
                int length = r1.length;
            case 1:
                return r0;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private AdvertisementPresenter m2010(Activity activity) {
        int i = f2665 + 81;
        f2666 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            AdvertisementPresenter advertisementPresenter = (AdvertisementPresenter) getAgent().getField(VungleActivity.class, getAgent().createFieldDefBuilder().setTypeToFind(AdvertisementPresenter.class).build()).get(activity);
            int i2 = f2665 + 101;
            f2666 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return advertisementPresenter;
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m2007(24, (char) 0, 0).intern(), m2007(36, (char) 0, 102).intern(), getConnector().getConnectorDisplayName(), e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (safedk_Placement_isIncentivized_2daf7a76547fa7d44ae85a928d14351a(r0) != false) goto L17;
     */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.soomla.traceback.Advertising.AdType m2006(com.vungle.warren.presenter.AdvertisementPresenter r7) {
        /*
            r6 = this;
            r2 = 24
            r3 = 0
            if (r7 == 0) goto L90
            r0 = r3
        L6:
            switch(r0) {
                case 0: goto Lc;
                default: goto L9;
            }
        L9:
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.VIDEO
        Lb:
            return r0
        Lc:
            com.soomla.traceback.IAgent r0 = r6.getAgent()     // Catch: java.lang.Exception -> L6a
            com.soomla.traceback.FieldDefinitionBuilder r0 = r0.createFieldDefBuilder()     // Catch: java.lang.Exception -> L6a
            java.lang.Class<com.vungle.warren.model.Placement> r1 = com.vungle.warren.model.Placement.class
            com.soomla.traceback.FieldDefinitionBuilder r0 = r0.setTypeToFind(r1)     // Catch: java.lang.Exception -> L6a
            com.soomla.traceback.FieldDefinition r0 = r0.build()     // Catch: java.lang.Exception -> L6a
            com.soomla.traceback.IAgent r1 = r6.getAgent()     // Catch: java.lang.Exception -> L6a
            java.lang.Class r4 = r7.getClass()     // Catch: java.lang.Exception -> L6a
            java.lang.reflect.Field r0 = r1.getField(r4, r0)     // Catch: java.lang.Exception -> L6a
            java.lang.Object r0 = r0.get(r7)     // Catch: java.lang.Exception -> L6a
            com.vungle.warren.model.Placement r0 = (com.vungle.warren.model.Placement) r0     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L93
            r1 = r2
        L33:
            switch(r1) {
                case 24: goto L37;
                default: goto L36;
            }
        L36:
            goto L9
        L37:
            int r1 = com.soomla.traceback.integrations.vungle.j.f2666
            int r1 = r1 + 9
            int r4 = r1 % 128
            com.soomla.traceback.integrations.vungle.j.f2665 = r4
            int r1 = r1 % 2
            if (r1 != 0) goto L60
            boolean r0 = safedk_Placement_isIncentivized_2daf7a76547fa7d44ae85a928d14351a(r0)     // Catch: java.lang.Exception -> L6a
            r1 = 76
            int r1 = r1 / 0
            if (r0 == 0) goto L9
        L4d:
            int r0 = com.soomla.traceback.integrations.vungle.j.f2666
            int r0 = r0 + 71
            int r1 = r0 % 128
            com.soomla.traceback.integrations.vungle.j.f2665 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L67
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.REWARDED_VIDEO     // Catch: java.lang.Exception -> L6a
            r1 = 9
            int r1 = r1 / 0
            goto Lb
        L60:
            boolean r0 = safedk_Placement_isIncentivized_2daf7a76547fa7d44ae85a928d14351a(r0)     // Catch: java.lang.Exception -> L6a
            if (r0 == 0) goto L9
            goto L4d
        L67:
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.REWARDED_VIDEO     // Catch: java.lang.Exception -> L6a
            goto Lb
        L6a:
            r0 = move-exception
            com.soomla.traceback.IAgent r1 = r6.getAgent()
            java.lang.String r2 = m2007(r2, r3, r3)
            java.lang.String r2 = r2.intern()
            r4 = 20
            r5 = 138(0x8a, float:1.93E-43)
            java.lang.String r3 = m2007(r4, r3, r5)
            java.lang.String r3 = r3.intern()
            com.soomla.traceback.SoomlaConnector r4 = r6.getConnector()
            java.lang.String r4 = r4.getConnectorDisplayName()
            r1.sendErrorForIntegration(r2, r3, r4, r0)
            goto L9
        L90:
            r0 = 1
            goto L6
        L93:
            r1 = 88
            goto L33
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.vungle.j.m2006(com.vungle.warren.presenter.AdvertisementPresenter):com.soomla.traceback.Advertising$AdType");
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0028 A[PHI: r0
      0x0028: PHI (r0v4 com.vungle.warren.model.Advertisement) = (r0v3 com.vungle.warren.model.Advertisement), (r0v10 com.vungle.warren.model.Advertisement) binds: [B:13:0x0024, B:7:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject m2005(AdvertisementPresenter advertisementPresenter) {
        Advertisement advertisementM2009;
        int i;
        JSONObject jSONObjectM2008;
        String strSafedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175;
        Object obj = null;
        int i2 = f2665 + 51;
        f2666 = i2 % 128;
        if (i2 % 2 == 0) {
            advertisementM2009 = m2009(advertisementPresenter);
            switch (advertisementM2009 != null ? (char) 1 : (char) 0) {
                case 1:
                    i = f2665 + 23;
                    f2666 = i % 128;
                    if (i % 2 != 0) {
                    }
                    jSONObjectM2008 = m2008(advertisementM2009);
                    strSafedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175 = safedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175(advertisementM2009);
                    if (!TextUtils.isEmpty(strSafedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175)) {
                        jSONObjectM2008.put(this.EVENT_KEY_ADVERTISER_ID, strSafedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175);
                        jSONObjectM2008.put(this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                        break;
                    }
                    return jSONObjectM2008;
                default:
                    return null;
            }
        }
        advertisementM2009 = m2009(advertisementPresenter);
        super.hashCode();
        switch (advertisementM2009 != null ? '6' : 'X') {
            case '6':
                i = f2665 + 23;
                f2666 = i % 128;
                if (i % 2 != 0) {
                }
                jSONObjectM2008 = m2008(advertisementM2009);
                strSafedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175 = safedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175(advertisementM2009);
                if (!TextUtils.isEmpty(strSafedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175)) {
                    try {
                        jSONObjectM2008.put(this.EVENT_KEY_ADVERTISER_ID, strSafedk_Advertisement_getAdMarketId_e2ede494dc5f16715fb5d1621bc62175);
                        jSONObjectM2008.put(this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                        break;
                    } catch (JSONException e) {
                    }
                }
                return jSONObjectM2008;
            default:
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:9:0x003c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x003d. Please report as an issue. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject m2008(Advertisement advertisement) {
        int i;
        char c;
        JSONObject jSONObject = new JSONObject();
        try {
            Map map = (Map) getAgent().getField(Advertisement.class, getAgent().createFieldDefBuilder().setTypeToFind(Map.class).build()).get(advertisement);
            switch (map != null ? '(' : 'B') {
                case '(':
                    int i2 = f2665 + 9;
                    f2666 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    try {
                        jSONObject.put(this.EVENT_KEY_DESTINATION_URL, map.get(m2007(14, (char) 0, 158).intern()));
                        jSONObject.put(m2007(7, (char) 0, 172).intern(), map.get(m2007(8, (char) 1597, 179).intern()));
                        jSONObject.put(m2007(7, (char) 20335, 187).intern(), map.get(m2007(15, (char) 31363, MainProxy.MICROPHONE_PERMISSION_REQUEST).intern()));
                        break;
                    } catch (JSONException e) {
                        i = f2666 + 101;
                        f2665 = i % 128;
                        if (i % 2 == 0) {
                            c = 1;
                        } else {
                            c = 0;
                        }
                        switch (c) {
                        }
                    }
                    return jSONObject;
                default:
                    i = f2666 + 101;
                    f2665 = i % 128;
                    if (i % 2 == 0) {
                        c = 1;
                    } else {
                        c = 0;
                    }
                    switch (c) {
                    }
                    return jSONObject;
            }
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m2007(24, (char) 0, 0).intern(), m2007(40, (char) 48035, 209).intern(), getConnector().getConnectorDisplayName(), e2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
    
        if (r8 == null) goto L18;
     */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.vungle.warren.model.Advertisement m2009(com.vungle.warren.presenter.AdvertisementPresenter r8) {
        /*
            r7 = this;
            r1 = 0
            r2 = 0
            int r0 = com.soomla.traceback.integrations.vungle.j.f2665
            int r0 = r0 + 71
            int r3 = r0 % 128
            com.soomla.traceback.integrations.vungle.j.f2666 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L5a
            r0 = 0
            super.hashCode()     // Catch: java.lang.Exception -> L5f
            if (r8 == 0) goto L8e
            r0 = 30
        L16:
            switch(r0) {
                case 53: goto L5c;
                default: goto L19;
            }
        L19:
            int r0 = com.soomla.traceback.integrations.vungle.j.f2666
            int r0 = r0 + 123
            int r3 = r0 % 128
            com.soomla.traceback.integrations.vungle.j.f2665 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L25
        L25:
            com.soomla.traceback.IAgent r0 = r7.getAgent()     // Catch: java.lang.Exception -> L5f
            com.soomla.traceback.FieldDefinitionBuilder r0 = r0.createFieldDefBuilder()     // Catch: java.lang.Exception -> L5f
            java.lang.Class<com.vungle.warren.model.Advertisement> r3 = com.vungle.warren.model.Advertisement.class
            com.soomla.traceback.FieldDefinitionBuilder r0 = r0.setTypeToFind(r3)     // Catch: java.lang.Exception -> L5f
            com.soomla.traceback.FieldDefinition r0 = r0.build()     // Catch: java.lang.Exception -> L5f
            com.soomla.traceback.IAgent r3 = r7.getAgent()     // Catch: java.lang.Exception -> L5f
            java.lang.Class r4 = r8.getClass()     // Catch: java.lang.Exception -> L5f
            java.lang.reflect.Field r0 = r3.getField(r4, r0)     // Catch: java.lang.Exception -> L5f
            java.lang.Object r0 = r0.get(r8)     // Catch: java.lang.Exception -> L5f
            com.vungle.warren.model.Advertisement r0 = (com.vungle.warren.model.Advertisement) r0     // Catch: java.lang.Exception -> L5f
            int r3 = com.soomla.traceback.integrations.vungle.j.f2665
            int r3 = r3 + 95
            int r4 = r3 % 128
            com.soomla.traceback.integrations.vungle.j.f2666 = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L91
        L55:
            switch(r2) {
                case 0: goto L89;
                default: goto L59;
            }
        L59:
            return r0
        L5a:
            if (r8 != 0) goto L19
        L5c:
        L5d:
            r0 = r1
            goto L59
        L5f:
            r0 = move-exception
            com.soomla.traceback.IAgent r3 = r7.getAgent()
            r4 = 24
            java.lang.String r2 = m2007(r4, r2, r2)
            java.lang.String r2 = r2.intern()
            r4 = 27
            r5 = 45449(0xb189, float:6.3688E-41)
            r6 = 249(0xf9, float:3.49E-43)
            java.lang.String r4 = m2007(r4, r5, r6)
            java.lang.String r4 = r4.intern()
            com.soomla.traceback.SoomlaConnector r5 = r7.getConnector()
            java.lang.String r5 = r5.getConnectorDisplayName()
            r3.sendErrorForIntegration(r2, r4, r5, r0)
            goto L5c
        L89:
            super.hashCode()
            goto L59
        L8e:
            r0 = 53
            goto L16
        L91:
            r2 = 1
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.vungle.j.m2009(com.vungle.warren.presenter.AdvertisementPresenter):com.vungle.warren.model.Advertisement");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m2007(int i, char c, int i2) {
        int i3 = 0;
        int i4 = f2666 + 85;
        f2665 = i4 % 128;
        char[] cArr = i4 % 2 == 0 ? new char[i] : new char[i];
        while (true) {
            switch (i3 < i ? (char) 0 : (char) 1) {
                case 0:
                    cArr[i3] = (char) ((((long) f2667[i2 + i3]) ^ (((long) i3) * f2668)) ^ ((long) c));
                    i3++;
                    break;
                default:
                    String str = new String(cArr);
                    int i5 = f2665 + 81;
                    f2666 = i5 % 128;
                    switch (i5 % 2 != 0 ? 'T' : '\f') {
                        default:
                            Object obj = null;
                            super.hashCode();
                        case '\f':
                            return str;
                    }
                    break;
            }
        }
    }
}
