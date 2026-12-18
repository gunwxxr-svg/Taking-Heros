package com.soomla.traceback.integrations.inmobi;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.hyprmx.android.sdk.utility.ViewId;
import com.inmobi.ads.AdUnit;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.ads.NativeVideoView;
import com.inmobi.rendering.InMobiAdActivity;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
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
import com.soomla.traceback.SoomlaConnector;
import com.tonyodev.fetch.FetchConst;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class f extends b {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char[] f2146;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f2147;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f2148;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static long f2149;

    /* JADX INFO: loaded from: classes4.dex */
    interface c {
        /* JADX INFO: renamed from: ˎ */
        boolean mo1699(String str);
    }

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/f;-><clinit>()V");
            safedk_f_clinit_3ff3f63abfab5fadfc55903a8b8b5898();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/f;-><clinit>()V");
        }
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    static void safedk_f_clinit_3ff3f63abfab5fadfc55903a8b8b5898() {
        f2148 = 0;
        f2147 = 1;
        f2149 = 2871087490056517035L;
        char[] cArr = new char[542];
        ByteBuffer.wrap("\u0000IõÅë\u001bánÖÎÌ>ÂK·Ã\u00ad,£f\u0098Ü\u008e*\u0084pyÆo.elZÑP7\u0000:\u0000aõÏë\u0017ábÖØÌ>Ât·Ä\u00ad,£z\u0098à\u008e8\u0084iyÊ\u0000iõÅë\"ádÖËÌ%Âc·Ù\u00ad1£l\u0098À\u008e\u0012\u0084ayÖÈ\u001f=\u00ad#w)\u001b\u001e\u0090\u0004L\n\u001d\u007f½eNk\u0002\u0000Sõäë\u0019áLÖàÌ\u0016Â\"·ä\u00ad6£N\u0098Á\u008e;\u0084myæo4eqZÕP)Fu;Å15's\u001cÛ\u0012<\bdýÿó7ézÞÀÔ:Êd¿Ðµ\u0012\u009f\u0011j\u008dtp~:I\u008aS#]5(\u008b2i<6\u0007\u008e\u0011d\u001b>æ\u009cð.ú\"Å\u0081Ï{Ù'¤\u0095®(¸#\u0083\u0087\u008d{\u0097=b\u008alyvgAÀÖ\u0019#¿=O\u0000cõÄë;á/ÖÅÌ9Âo·Â\u00ad:£j\u0098\u0080\u008e+\u0084ayÁo>e`ZÂP2Fh;Ö1r'N\u001cÜ\u0012\u0010\bgýÑó7éHÞÐÔ\u001eÊi¿Áµ\t«} ß\u0096\u0015\u008cu\u0081\u0099w'mUbìX1NOCæ9%/K$å\u001a&\u0010_\u0005õû2ñPæõÜ)ÒWÇï½7³Z¨ð\u009e-\u0094Q\u0089ç¾0K\u0097Uh_|h\u0096rj|<\t\u0091\u0013i\u001d9&Ó0x:2Ç\u0092ÑmÛ3ä\u0091îaø;\u0085\u0085\u008f!\u0099\u001d¢\u008f¬C¶4C\u0082MdW\u001b`\u0083jMt:\u0001\u0092\u000bZ\u0015.\u001e\u008c(F2&?ÊÉxÓ\u0010Ü´æqð\rýº\u0087h\u0091\u001e\u009a»¤y®\u0014»»EpO\u0010X°bal\u0013y¢|6\u0089ª\u0097W\u009d\u001dª\u00ad°\u0004¾\u0003Ë»Ñ[ß\u001cä¼òIø\u001e\u0005²\u0013N\u0019V&µ,A:\u0011G§M@[T`\u00adnGt\b\u0081´\u008fH\u0095\u0014¢¢¨^¶\n\u0000cõÄë;á/ÖÅÌ9Âo·Â\u00ad:£j\u0098\u0080\u008e+\u0084ayÁo>e`ZÂP2Fh;Ö1r'N\u001cÜ\u0012\u0010\bgýÑó7éHÞÐÔ\u001eÊi¿Áµ\t«} ß\u0096\u0015\u008cu\u0081\u0099w'mUbìX1NOCæ9%/K$å\u001a$\u0010S\u0005ïû/ñGæõÜ3ÒKÇâ½<³J¨î\u009e,»{N÷P)Z\\müw\fyq\fû\u0016<\u0018X#ù5\u001c\u0000mõÎë\"áiÖÃÌ3\u0000iõÅë5ádÖÂÌ#ÂA·Â\u00ad5£s\u0098Â\u008e<\u0084pyÊo>\u0013Þæyø\u0086ò\u0092Åxß\u0084ÑÒ¤\u007f¾\u0087°×\u008b=Òö'j9\u00973Ý\u0004m\u001eÄ\u0010Öe{\u007f\u009fqÄJt\\\u0084VÐ«<½\u0080·Û\u0088s\u0082\u00ad\u0094Íévã\u009dõÕ\u0000iõØë\u0004ádÖÛÌ6Âp·É\u00ad=£g\u000f\u009cú äÏî\u008eÙ0ÃÝÍ\u009f\u0000UõÅë3áyÖÜÌ2Âa·Ù\u00ad=£g\u0098\u008e\u008e-\u0084}yßo?e%¯\u0097Z\u000bDöN¼y\fc¥m·\u0018\u001a\u0002þ\f¥7\u0015!å+±Ö]ÀéÊ³õ6ÿðé¤\u0094\u0006\u0000Aõïë\táLÖíÌ\u0005ÂI·ø\u00ad\b£\\\u0098ú\u008e\u0000\u0084Tyêo\u0005eLZþP\u0016FY;û1\u000f'H\u001cü\u0000iõÅë;ánÖÎÌ>ÂH·Þ\u00ad7£m\u0000EõÙë$ánÖÞÌwÂk·Ã\u00adx£d\u0098Ë\u008e-\u0084ByÆo(evZÄP\bFr;Ã15'i\u001cÕ\u0012\u001b\bzýÜó3éHÞÐÔ\nÊd¿Üµ\u0014\u0000EõÙë$ánÖÞÌwÂe·È\u00ad,£w\u0098Ç\u008e7\u0084cy\u008fo;eaZýP:Ft;Ú1)'w\u001cæ\u0012$\bxýÖ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 542);
        f2146 = cArr;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1681(f fVar, View view) {
        int i = f2147 + 77;
        f2148 = i % 128;
        if (i % 2 != 0) {
        }
        View.OnClickListener onClickListener = fVar.getAgent().getOnClickListener(view);
        switch (onClickListener != null ? (char) 28 : 'B') {
            case 'B':
                break;
            default:
                int i2 = f2147 + 79;
                f2148 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                if (!(onClickListener instanceof a)) {
                    view.setOnClickListener(fVar.new a(onClickListener));
                    int i3 = f2147 + 51;
                    f2148 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1682(f fVar, JSONObject jSONObject) {
        switch (m1685((char) 0, 15, 349).intern().equals((String) jSONObject.remove(m1685((char) 0, 6, 343).intern())) ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                int i = f2148 + 119;
                f2147 = i % 128;
                if (i % 2 == 0) {
                }
                fVar.m1696(jSONObject);
                int i2 = f2147 + 65;
                f2148 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                break;
        }
        int i3 = f2148 + 45;
        f2147 = i3 % 128;
        switch (i3 % 2 == 0 ? ':' : ')') {
            case ':':
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1683(f fVar, JSONObject jSONObject, Activity activity) {
        boolean z;
        Object[] objArr = null;
        switch (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(activity.getIntent(), m1685((char) 0, 60, 271).intern(), 102) == 102 ? '3' : (char) 23) {
            case '3':
                z = true;
                break;
            default:
                z = false;
                break;
        }
        switch (z ? (char) 0 : (char) 1) {
            case 1:
                switch (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(activity.getIntent(), m1685((char) 0, 60, 271).intern(), 102) == 100 ? '3' : '0') {
                    case '3':
                        int i = f2148 + 7;
                        f2147 = i % 128;
                        if (i % 2 == 0) {
                        }
                        fVar.sendEvent(fVar.EVENT_BROWSER_CLOSED, fVar.m1672(jSONObject, (Advertising.AdType) null, (String) null));
                        break;
                }
                break;
            default:
                int i2 = f2147 + 29;
                f2148 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                switch (((i) fVar.getConnector()).m1712() ? '5' : '7') {
                    case '7':
                        switch (((i) fVar.getConnector()).m1718() != null ? ')' : (char) 28) {
                            case ')':
                                fVar.getAgent().copyJSONEntries(jSONObject, ((i) fVar.getConnector()).m1718());
                                break;
                        }
                        fVar.sendEvent(fVar.EVENT_AD_CLOSED, fVar.m1672(jSONObject, ((i) fVar.getConnector()).m1713(), ((i) fVar.getConnector()).m1715()));
                        break;
                    default:
                        try {
                            jSONObject.put(fVar.EVENT_KEY_AD_HASH, ((i) fVar.getConnector()).m1720());
                            break;
                        } catch (JSONException e2) {
                        }
                        fVar.sendEvent(fVar.EVENT_AD_COLLAPSED, fVar.m1672(jSONObject, ((i) fVar.getConnector()).m1713(), ((i) fVar.getConnector()).m1715()));
                        ((i) fVar.getConnector()).m1716(false);
                        int i3 = f2147 + 27;
                        f2148 = i3 % 128;
                        if (i3 % 2 != 0) {
                            int length = objArr.length;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0013 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1685(char c2, int i, int i2) {
        int i3 = f2148 + 5;
        f2147 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i];
        int i4 = 0;
        while (true) {
            switch (i4 < i ? (char) 1 : (char) 0) {
                case 1:
                    int i5 = f2148 + 75;
                    f2147 = i5 % 128;
                    switch (i5 % 2 == 0 ? 'N' : '2') {
                        case 'N':
                            cArr[i4] = (char) ((((long) f2146[i2 << i4]) / (((long) i4) / f2149)) % ((long) c2));
                            i4 += 53;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f2146[i2 + i4]) ^ (((long) i4) * f2149)) ^ ((long) c2));
                            i4++;
                            break;
                    }
                    break;
            }
            return new String(cArr);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1693(f fVar, View view) {
        fVar.runOnMainThread(fVar.new AnonymousClass13(view));
        int i = f2147 + 81;
        f2148 = i % 128;
        switch (i % 2 != 0 ? '^' : (char) 14) {
            case 14:
                break;
            default:
                int i2 = 39 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1688(f fVar, JSONObject jSONObject) {
        int i = f2147 + 53;
        f2148 = i % 128;
        if (i % 2 != 0) {
        }
        fVar.m1696(jSONObject);
        int i2 = f2147 + 71;
        f2148 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    f(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2147 + 109;
        f2148 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().setupActivityListener(m1692(InMobiAdActivity.class.getName(), m1685((char) 0, 18, 0).intern()));
        int i2 = f2147 + 85;
        f2148 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        String strIntern = m1685((char) 0, 1, 18).intern();
        String strIntern2 = m1685((char) 0, 18, 0).intern();
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.inmobi.f.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1695(f.this, jSONObject, (WebView) getParam(0, objArr), (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.inmobi.f.1
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1694(f.this, jSONObject, (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.inmobi.f.9
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1686(f.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_CUSTOM).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.inmobi.f.6
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1682(f.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(strIntern).append(strIntern2).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.inmobi.f.10
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.m1683(f.this, jSONObject, (Activity) getParam(1, objArr));
            }
        });
        int i = f2148 + 21;
        f2147 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                int i2 = 87 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2148 + 107;
        f2147 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().removeActivityListener(m1692(InMobiAdActivity.class.getName(), m1685((char) 0, 18, 0).intern()));
        int i2 = f2147 + 37;
        f2148 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m1692(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1685((char) 0, 14, 19).intern(), str);
            jSONObject.put(m1685((char) 0, 14, 33).intern(), str2);
            jSONObject.put(m1685((char) 51317, 10, 47).intern(), getWebViewJs());
        } catch (JSONException e2) {
            LogUtils.LogError(m1685((char) 0, 33, 57).intern(), new StringBuilder().append(m1685((char) 40788, 29, 90).intern()).append(e2).append(m1685((char) 54841, 3, 119).intern()).append(e2.getLocalizedMessage()).toString());
        }
        int i = f2147 + 53;
        f2148 = i % 128;
        switch (i % 2 != 0 ? '-' : (char) 24) {
            case '-':
                int i2 = 31 / 0;
            default:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.inmobi.f$13, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass13 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ View f2156;

        AnonymousClass13(View view) {
            this.f2156 = view;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            f.m1681(f.this, this.f2156);
            if (this.f2156 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) this.f2156;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    f.m1693(f.this, viewGroup.getChildAt(i));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1690(JSONObject jSONObject, Activity activity) {
        Advertising.AdType adTypeM1687;
        setCurrentJson(jSONObject);
        Object obj = m1670(activity, InMobiInterstitial.class);
        if (!jSONObject.has(m1685((char) 0, 10, 397).intern())) {
            adTypeM1687 = m1687(obj);
        } else if (jSONObject.optBoolean(m1685((char) 0, 10, 397).intern())) {
            int i = f2147 + 39;
            f2148 = i % 128;
            switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                case 1:
                    adTypeM1687 = Advertising.AdType.REWARDED_VIDEO;
                    int i2 = 89 / 0;
                    break;
                default:
                    adTypeM1687 = Advertising.AdType.REWARDED_VIDEO;
                    break;
            }
        } else {
            adTypeM1687 = Advertising.AdType.INTERSTITIAL;
        }
        String str = m1669(obj);
        JSONObject jSONObjectM1680 = m1680(obj, jSONObject);
        m1671(jSONObject.optString(this.EVENT_KEY_AD_HASH), adTypeM1687, str, jSONObjectM1680, false);
        sendEvent(this.EVENT_AD_DISPLAYED, m1672(jSONObject, adTypeM1687, str));
        switch (jSONObjectM1680 == null ? (char) 1 : (char) 0) {
            case 1:
                break;
            default:
                int i3 = f2148 + 9;
                f2147 = i3 % 128;
                if (i3 % 2 != 0) {
                    getAgent().copyJSONEntries(jSONObject, jSONObjectM1680);
                    sendEvent(this.EVENT_IMP_EXTRA, m1672(jSONObject, adTypeM1687, str));
                } else {
                    getAgent().copyJSONEntries(jSONObject, jSONObjectM1680);
                    sendEvent(this.EVENT_IMP_EXTRA, m1672(jSONObject, adTypeM1687, str));
                    int i4 = 31 / 0;
                }
                break;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00f7 -> B:33:0x006c). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject m1680(Object obj, JSONObject jSONObject) {
        JSONObject jSONObject2;
        ObjectField objectField;
        try {
            JSONObject jSONObject3 = new JSONObject();
            switch (!jSONObject.has(this.EVENT_KEY_DESTINATION_URL) ? '&' : '+') {
                default:
                    int i = f2147 + 73;
                    f2148 = i % 128;
                    if (i % 2 != 0) {
                    }
                    if (!jSONObject.has(this.EVENT_KEY_FINAL_URL)) {
                        switch (jSONObject.has(this.EVENT_KEY_ADVERTISER_ID) ? ':' : '-') {
                            case '-':
                                if (m1684(m1689(obj)) && (objectField = getAgent().getObjectField(obj, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.inmobi.f.11

                                    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                    private static int f2152;

                                    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                    private static int f2153;

                                    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                    private static long f2154;

                                    static {
                                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/f$11;-><clinit>()V");
                                        if (DexBridge.isSDKEnabled("com.soomla")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/f$11;-><clinit>()V");
                                            safedk_f$11_clinit_158c3bbefe11e95eb305be3a25a75fe2();
                                            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/f$11;-><clinit>()V");
                                        }
                                    }

                                    static void safedk_f$11_clinit_158c3bbefe11e95eb305be3a25a75fe2() {
                                        f2152 = 0;
                                        f2153 = 1;
                                        f2154 = 5803157081028040028L;
                                    }

                                    @Override // com.soomla.traceback.ObjectFieldChecker
                                    public final boolean check(ObjectField objectField2) {
                                        switch (objectField2.getField().getType().equals(String.class) ? 'E' : '9') {
                                            case '9':
                                                break;
                                            default:
                                                if (objectField2.getValue() != null) {
                                                    switch (!((String) objectField2.getValue()).startsWith(m1697("\udf2b쨟ꭾ袩榀亱\u2e71ཞ").intern()) ? (char) 0 : (char) 1) {
                                                        default:
                                                            if (((String) objectField2.getValue()).startsWith(m1697("썇홳鎦峽ᠰ알蛌䎂ཋ").intern())) {
                                                            }
                                                        case 1:
                                                            switch (f.this.getAgent().getFirstFieldOfType((Class) objectField2.getField().getDeclaringClass(), List.class) != null ? (char) 14 : '0') {
                                                                case 14:
                                                                    int i2 = f2152 + 13;
                                                                    f2153 = i2 % 128;
                                                                    if (i2 % 2 == 0) {
                                                                    }
                                                                    return true;
                                                            }
                                                    }
                                                }
                                                break;
                                        }
                                        int i3 = f2152 + 95;
                                        f2153 = i3 % 128;
                                        switch (i3 % 2 == 0 ? '-' : '#') {
                                            case '#':
                                                return false;
                                            default:
                                                Object obj2 = null;
                                                super.hashCode();
                                                return false;
                                        }
                                    }

                                    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                    private static String m1697(String str) {
                                        char[] charArray;
                                        int i2 = 1;
                                        int i3 = f2153 + 15;
                                        f2152 = i3 % 128;
                                        if (i3 % 2 != 0) {
                                        }
                                        switch (str != null ? '=' : (char) 19) {
                                            case 19:
                                                charArray = str;
                                                break;
                                            default:
                                                charArray = str.toCharArray();
                                                break;
                                        }
                                        char[] cArr = charArray;
                                        char c2 = cArr[0];
                                        char[] cArr2 = new char[cArr.length - 1];
                                        int i4 = f2153 + 123;
                                        f2152 = i4 % 128;
                                        if (i4 % 2 != 0) {
                                        }
                                        while (i2 < cArr.length) {
                                            int i5 = f2153 + 15;
                                            f2152 = i5 % 128;
                                            switch (i5 % 2 != 0 ? (char) 1 : (char) 0) {
                                                case 0:
                                                    cArr2[i2 - 1] = (char) (((long) (cArr[i2] ^ (i2 * c2))) ^ f2154);
                                                    i2++;
                                                    break;
                                                default:
                                                    cArr2[i2 * 1] = (char) (((long) (cArr[i2] & (i2 * c2))) * f2154);
                                                    i2 += 121;
                                                    break;
                                            }
                                        }
                                        return new String(cArr2);
                                    }
                                }, new FieldGetter() { // from class: com.soomla.traceback.integrations.inmobi.f.3
                                    @Override // com.soomla.traceback.FieldGetter
                                    public final Field[] get(Object obj2) {
                                        return f.this.getAgent().getFields(obj2, true);
                                    }
                                }, Arrays.asList(m1685((char) 5053, 11, 364).intern()), 2)) != null) {
                                    int i2 = f2147 + 111;
                                    f2148 = i2 % 128;
                                    if (i2 % 2 != 0) {
                                    }
                                    jSONObject3.put(this.EVENT_KEY_DESTINATION_URL, objectField.getValue());
                                    int i3 = f2148 + 119;
                                    f2147 = i3 % 128;
                                    if (i3 % 2 == 0) {
                                    }
                                    jSONObject2 = jSONObject3;
                                } else {
                                    jSONObject2 = null;
                                }
                                break;
                        }
                    }
                case '+':
                    jSONObject3.put(this.EVENT_KEY_DESTINATION_URL, jSONObject.remove(this.EVENT_KEY_DESTINATION_URL));
                    jSONObject3.put(this.EVENT_KEY_FINAL_URL, jSONObject.remove(this.EVENT_KEY_FINAL_URL));
                    jSONObject3.put(this.EVENT_KEY_ADVERTISER_ID, jSONObject.remove(this.EVENT_KEY_ADVERTISER_ID));
                    jSONObject3.put(this.EVENT_KEY_ADVERTISER_ID_SOURCE, jSONObject.remove(this.EVENT_KEY_ADVERTISER_ID_SOURCE));
                    jSONObject3.put(this.EVENT_KEY_ADVERTISER_ID_TYPE, jSONObject.remove(this.EVENT_KEY_ADVERTISER_ID_TYPE));
                    jSONObject2 = jSONObject3;
                    break;
            }
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m1685((char) 0, 33, 57).intern(), m1685((char) 53939, 22, 375).intern(), ((i) getConnector()).getConnectorDisplayName(), e2);
        }
        return jSONObject2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033 A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:3:0x0005, B:13:0x002d, B:15:0x0033, B:17:0x004b, B:18:0x004e, B:25:0x00c8), top: B:29:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x004b A[Catch: Exception -> 0x008c, TryCatch #0 {Exception -> 0x008c, blocks: (B:3:0x0005, B:13:0x002d, B:15:0x0033, B:17:0x004b, B:18:0x004e, B:25:0x00c8), top: B:29:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x004e A[Catch: Exception -> 0x008c, TRY_LEAVE, TryCatch #0 {Exception -> 0x008c, blocks: (B:3:0x0005, B:13:0x002d, B:15:0x0033, B:17:0x004b, B:18:0x004e, B:25:0x00c8), top: B:29:0x0005 }] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Advertising.AdType m1687(Object obj) {
        try {
            String strM1689 = m1689(obj);
            String strM1691 = m1691(obj, new c() { // from class: com.soomla.traceback.integrations.inmobi.f.4

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                private static int f2166;

                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static int f2167;

                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static byte[] f2168;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static int f2169;

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static int f2170;

                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                private static int f2171;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/f$4;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/f$4;-><clinit>()V");
                        safedk_f$4_clinit_4a8e5d6eac51483ae5e366b71ced2360();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/f$4;-><clinit>()V");
                    }
                }

                static void safedk_f$4_clinit_4a8e5d6eac51483ae5e366b71ced2360() {
                    f2166 = 0;
                    f2171 = 1;
                    f2169 = 318280059;
                    f2170 = 48;
                    f2168 = new byte[]{0, 0};
                    f2167 = 38394017;
                }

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
                @Override // com.soomla.traceback.integrations.inmobi.f.c
                /* JADX INFO: renamed from: ˎ */
                public final boolean mo1699(java.lang.String r8) {
                    /*
                        r7 = this;
                        r1 = 1
                        r6 = -47
                        r5 = -38393957(0xfffffffffdb6279b, float:-3.0265642E37)
                        r0 = 0
                        r4 = -318280059(0xffffffffed076e85, float:-2.6196304E27)
                        int r2 = com.soomla.traceback.integrations.inmobi.f.AnonymousClass4.f2166
                        int r2 = r2 + 53
                        int r3 = r2 % 128
                        com.soomla.traceback.integrations.inmobi.f.AnonymousClass4.f2171 = r3
                        int r2 = r2 % 2
                        if (r2 != 0) goto L72
                        r2 = 64
                    L18:
                        switch(r2) {
                            case 23: goto L5b;
                            default: goto L1b;
                        }
                    L1b:
                        r2 = 48
                        r3 = 84
                        java.lang.String r2 = m1700(r1, r5, r4, r2, r3)
                        java.lang.String r2 = r2.intern()
                        boolean r2 = r8.startsWith(r2)
                        if (r2 != 0) goto L4c
                    L2d:
                        int r2 = com.soomla.traceback.integrations.inmobi.f.AnonymousClass4.f2171
                        int r2 = r2 + 43
                        int r3 = r2 % 128
                        com.soomla.traceback.integrations.inmobi.f.AnonymousClass4.f2166 = r3
                        int r2 = r2 % 2
                        if (r2 == 0) goto L39
                    L39:
                        r2 = -38393894(0xfffffffffdb627da, float:-3.0265802E37)
                        r3 = -87
                        java.lang.String r2 = m1700(r0, r2, r4, r6, r3)
                        java.lang.String r2 = r2.intern()
                        boolean r2 = r8.startsWith(r2)
                        if (r2 == 0) goto L70
                    L4c:
                        int r0 = com.soomla.traceback.integrations.inmobi.f.AnonymousClass4.f2166
                        int r0 = r0 + 95
                        int r2 = r0 % 128
                        com.soomla.traceback.integrations.inmobi.f.AnonymousClass4.f2171 = r2
                        int r0 = r0 % 2
                        if (r0 != 0) goto L58
                    L58:
                    L59:
                        r0 = r1
                    L5a:
                        return r0
                    L5b:
                        r2 = 90
                        java.lang.String r2 = m1700(r0, r5, r4, r6, r2)
                        java.lang.String r2 = r2.intern()
                        boolean r2 = r8.startsWith(r2)
                        if (r2 != 0) goto L75
                        r2 = 7
                    L6c:
                        switch(r2) {
                            case 7: goto L2d;
                            default: goto L6f;
                        }
                    L6f:
                        goto L4c
                    L70:
                        goto L5a
                    L72:
                        r2 = 23
                        goto L18
                    L75:
                        r2 = 46
                        goto L6c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.inmobi.f.AnonymousClass4.mo1699(java.lang.String):boolean");
                }

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static String m1700(byte b, int i, int i2, int i3, short s) {
                    int i4;
                    int i5;
                    short[] sArr = null;
                    StringBuilder sb = new StringBuilder();
                    int i6 = i3 + f2170;
                    boolean z = i6 == -1;
                    switch (z ? 'M' : (char) 30) {
                        case 30:
                            i4 = i6;
                            break;
                        default:
                            if (f2168 == null) {
                                i4 = (short) (sArr[f2169 + i2] + f2170);
                                break;
                            } else {
                                int i7 = f2166 + 23;
                                f2171 = i7 % 128;
                                switch (i7 % 2 == 0 ? '\'' : (char) 30) {
                                    case '\'':
                                        i4 = (byte) (f2168[i2 >> f2169] << f2170);
                                        break;
                                    default:
                                        i4 = (byte) (f2168[f2169 + i2] + f2170);
                                        break;
                                }
                            }
                            break;
                    }
                    if (i4 > 0) {
                        int i8 = (z ? 1 : 0) + f2169 + ((i2 + i4) - 2);
                        char c2 = (char) (f2167 + i);
                        sb.append(c2);
                        int i9 = i8;
                        int i10 = 1;
                        while (i10 < i4) {
                            int i11 = f2171 + 53;
                            f2166 = i11 % 128;
                            if (i11 % 2 != 0) {
                            }
                            switch (f2168 != null ? (char) 1 : (char) 0) {
                                case 1:
                                    int i12 = f2171 + 13;
                                    f2166 = i12 % 128;
                                    if (i12 % 2 != 0) {
                                    }
                                    i5 = i9 - 1;
                                    c2 = (char) (c2 + (((byte) (f2168[i9] + s)) ^ b));
                                    break;
                                default:
                                    i5 = i9 - 1;
                                    c2 = (char) (c2 + (((short) (sArr[i9] + s)) ^ b));
                                    int i13 = f2171 + 89;
                                    f2166 = i13 % 128;
                                    if (i13 % 2 != 0) {
                                    }
                                    break;
                            }
                            sb.append(c2);
                            i10++;
                            i9 = i5;
                        }
                    }
                    return sb.toString();
                }
            });
            switch (strM1691 != null ? (char) 1 : (char) 0) {
                case 1:
                    int i = f2147 + 65;
                    f2148 = i % 128;
                    switch (i % 2 != 0 ? '#' : 'N') {
                        case '#':
                            boolean zM1684 = m1684(strM1689);
                            Object obj2 = null;
                            super.hashCode();
                            if (zM1684) {
                                if (new JSONObject(strM1691).has(m1685((char) 4078, 7, IronSourceConstants.BANNER_AD_READY_RESULT).intern())) {
                                    return Advertising.AdType.REWARDED_VIDEO;
                                }
                            } else {
                                getAgent().sendErrorForIntegration(m1685((char) 0, 33, 57).intern(), new StringBuilder().append(m1685((char) 0, 16, IronSourceConstants.BANNER_PLACEMENT_CAPPED).intern()).append(strM1689).toString(), ((i) getConnector()).getConnectorDisplayName(), null);
                            }
                            break;
                        default:
                            if (m1684(strM1689)) {
                                if (new JSONObject(strM1691).has(m1685((char) 4078, 7, IronSourceConstants.BANNER_AD_READY_RESULT).intern())) {
                                    return Advertising.AdType.REWARDED_VIDEO;
                                }
                            } else {
                                getAgent().sendErrorForIntegration(m1685((char) 0, 33, 57).intern(), new StringBuilder().append(m1685((char) 0, 16, IronSourceConstants.BANNER_PLACEMENT_CAPPED).intern()).append(strM1689).toString(), ((i) getConnector()).getConnectorDisplayName(), null);
                            }
                            break;
                    }
                    break;
            }
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m1685((char) 0, 33, 57).intern(), m1685((char) 45010, 20, 430).intern(), ((i) getConnector()).getConnectorDisplayName(), e2);
        }
        Advertising.AdType adType = Advertising.AdType.INTERSTITIAL;
        int i2 = f2148 + 65;
        f2147 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return adType;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m1684(String str) {
        int i = f2148 + 43;
        f2147 = i % 128;
        if (i % 2 != 0) {
            switch (!m1685((char) 0, 23, ViewId.LEARN_MORE_CONTROLLER_VIEW_ID).intern().equals(str) ? (char) 1 : (char) 0) {
                case 1:
                    break;
                default:
                    return true;
            }
        } else if (m1685((char) 0, 65, 27067).intern().equals(str)) {
            return true;
        }
        int i2 = f2148 + 33;
        f2147 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                return m1685((char) 0, 10, 473).intern().equals(str);
            default:
                switch (m1685((char) 0, 15, 29228).intern().equals(str) ? (char) 0 : (char) 1) {
                    case 0:
                        return true;
                    default:
                        return false;
                }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:20:0x0093. Please report as an issue. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String m1691(Object obj, c cVar) {
        int i = f2147 + 21;
        f2148 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            Iterator<Field> it = getAgent().getFields(obj.getClass(), getAgent().createFieldDefBuilder().setTypeToFind(String.class).searchForExactType(false).searchInSuperclass(true).build()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next().get(obj);
                if (str != null) {
                    switch (cVar.mo1699(str) ? '2' : 'I') {
                        case 'I':
                            break;
                        default:
                            return str;
                    }
                }
            }
            int i2 = f2147 + 35;
            f2148 = i2 % 128;
            switch (i2 % 2 != 0 ? '(' : (char) 23) {
            }
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m1685((char) 0, 33, 57).intern(), m1685((char) 0, 33, 483).intern(), ((i) getConnector()).getConnectorDisplayName(), e2);
        }
        return null;
    }

    /* JADX INFO: Removed unreachable split cross block B:35:0x006d */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[Catch: Exception -> 0x0088, FALL_THROUGH, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0088, blocks: (B:3:0x0002, B:7:0x0033, B:13:0x004b, B:20:0x0064, B:23:0x006e, B:26:0x007d), top: B:33:0x0002 }] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String m1689(Object obj) {
        String strM1691;
        try {
            try {
                Field field = getAgent().getField(obj.getClass(), getAgent().createFieldDefBuilder().setTypeToFind(AdUnit.AdMarkupType.class).searchInSuperclass(true).build());
                if (field != null) {
                    int i = f2148 + 115;
                    f2147 = i % 128;
                    if (i % 2 == 0) {
                    }
                    AdUnit.AdMarkupType adMarkupType = (AdUnit.AdMarkupType) field.get(obj);
                    switch (adMarkupType != null ? (char) 1 : (char) 0) {
                        default:
                            int i2 = f2147 + 115;
                            f2148 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            if (adMarkupType == AdUnit.AdMarkupType.AD_MARKUP_TYPE_INM_JSON) {
                                int i3 = f2147 + 7;
                                f2148 = i3 % 128;
                                switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                                    case 1:
                                        strM1691 = m1685((char) 0, 10, 473).intern();
                                        break;
                                    default:
                                        strM1691 = m1685((char) 0, 64, 11175).intern();
                                        break;
                                }
                            }
                        case 0:
                            strM1691 = m1691(obj, new c() { // from class: com.soomla.traceback.integrations.inmobi.f.2

                                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                                private static int f2158;

                                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                                private static int f2159;

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private static int f2160;

                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private static int f2161;

                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private static byte[] f2162;

                                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                private static int f2163;

                                static {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/f$2;-><clinit>()V");
                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/f$2;-><clinit>()V");
                                        safedk_f$2_clinit_b26249beb6e237dda378b1092de7a47e();
                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/f$2;-><clinit>()V");
                                    }
                                }

                                static void safedk_f$2_clinit_b26249beb6e237dda378b1092de7a47e() {
                                    f2159 = 0;
                                    f2158 = 1;
                                    f2163 = -579195208;
                                    f2160 = 111;
                                    f2162 = new byte[]{-1, -4, 41, -31, 7, -13, 2, -1, 5, -1, -7, 12, 0, 0};
                                    f2161 = -579843047;
                                }

                                @Override // com.soomla.traceback.integrations.inmobi.f.c
                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                public final boolean mo1699(String str) {
                                    if (!str.equals(m1698((byte) 0, 579843152, 579195208, FetchConst.ERROR_UNKNOWN, (short) 0).intern())) {
                                        int i4 = f2159 + 13;
                                        f2158 = i4 % 128;
                                        switch (i4 % 2 == 0 ? 'X' : '(') {
                                            case 'X':
                                                switch (str.equals(m1698((byte) 0, 579843151, 579195217, 41, (short) 0).intern()) ? (char) 1 : (char) 0) {
                                                    case 1:
                                                        break;
                                                    default:
                                                        return false;
                                                }
                                                break;
                                            default:
                                                switch (str.equals(m1698((byte) 0, 579843151, 579195217, FetchConst.ERROR_WRITE_PERMISSION_DENIED, (short) 0).intern()) ? '#' : '_') {
                                                    case '#':
                                                        break;
                                                    default:
                                                        return false;
                                                }
                                                break;
                                        }
                                    }
                                    int i5 = f2158 + 113;
                                    f2159 = i5 % 128;
                                    if (i5 % 2 != 0) {
                                    }
                                    return true;
                                }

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
                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                private static java.lang.String m1698(byte r10, int r11, int r12, int r13, short r14) {
                                    /*
                                        Method dump skipped, instruction units count: 226
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.inmobi.f.AnonymousClass2.m1698(byte, int, int, int, short):java.lang.String");
                                }
                            });
                            break;
                    }
                } else {
                    strM1691 = m1691(obj, new c() { // from class: com.soomla.traceback.integrations.inmobi.f.2

                        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                        private static int f2158;

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        private static int f2159;

                        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                        private static int f2160;

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static int f2161;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static byte[] f2162;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static int f2163;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/f$2;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/f$2;-><clinit>()V");
                                safedk_f$2_clinit_b26249beb6e237dda378b1092de7a47e();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/f$2;-><clinit>()V");
                            }
                        }

                        static void safedk_f$2_clinit_b26249beb6e237dda378b1092de7a47e() {
                            f2159 = 0;
                            f2158 = 1;
                            f2163 = -579195208;
                            f2160 = 111;
                            f2162 = new byte[]{-1, -4, 41, -31, 7, -13, 2, -1, 5, -1, -7, 12, 0, 0};
                            f2161 = -579843047;
                        }

                        @Override // com.soomla.traceback.integrations.inmobi.f.c
                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        public final boolean mo1699(String str) {
                            if (!str.equals(m1698((byte) 0, 579843152, 579195208, FetchConst.ERROR_UNKNOWN, (short) 0).intern())) {
                                int i4 = f2159 + 13;
                                f2158 = i4 % 128;
                                switch (i4 % 2 == 0 ? 'X' : '(') {
                                    case 'X':
                                        switch (str.equals(m1698((byte) 0, 579843151, 579195217, 41, (short) 0).intern()) ? (char) 1 : (char) 0) {
                                            case 1:
                                                break;
                                            default:
                                                return false;
                                        }
                                        break;
                                    default:
                                        switch (str.equals(m1698((byte) 0, 579843151, 579195217, FetchConst.ERROR_WRITE_PERMISSION_DENIED, (short) 0).intern()) ? '#' : '_') {
                                            case '#':
                                                break;
                                            default:
                                                return false;
                                        }
                                        break;
                                }
                            }
                            int i5 = f2158 + 113;
                            f2159 = i5 % 128;
                            if (i5 % 2 != 0) {
                            }
                            return true;
                        }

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
                            */
                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static java.lang.String m1698(byte r10, int r11, int r12, int r13, short r14) {
                            /*
                                Method dump skipped, instruction units count: 226
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.inmobi.f.AnonymousClass2.m1698(byte, int, int, int, short):java.lang.String");
                        }
                    });
                }
            } catch (Exception e2) {
                getAgent().sendErrorForIntegration(m1685((char) 0, 33, 57).intern(), m1685((char) 0, 26, 516).intern(), ((i) getConnector()).getConnectorDisplayName(), e2);
                return null;
            }
        } catch (NoClassDefFoundError e3) {
        }
        return strM1691;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x007d  */
    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1696(JSONObject jSONObject) {
        int i;
        char c2;
        int i2 = f2147 + 53;
        f2148 = i2 % 128;
        if (i2 % 2 == 0) {
            if (((i) getConnector()).m1718() != null) {
                i = f2148 + 77;
                f2147 = i % 128;
                if (i % 2 == 0) {
                    c2 = 0;
                } else {
                    c2 = 1;
                }
                switch (c2) {
                    case 1:
                        getAgent().copyJSONEntries(jSONObject, ((i) getConnector()).m1718());
                        break;
                    default:
                        getAgent().copyJSONEntries(jSONObject, ((i) getConnector()).m1718());
                        Object[] objArr = null;
                        int length = objArr.length;
                        break;
                }
            }
        } else {
            int i3 = 24 / 0;
            switch (((i) getConnector()).m1718() != null ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    i = f2148 + 77;
                    f2147 = i % 128;
                    if (i % 2 == 0) {
                        c2 = 0;
                    } else {
                        c2 = 1;
                    }
                    switch (c2) {
                        case 1:
                            getAgent().copyJSONEntries(jSONObject, ((i) getConnector()).m1718());
                            break;
                        default:
                            getAgent().copyJSONEntries(jSONObject, ((i) getConnector()).m1718());
                            Object[] objArr2 = null;
                            int length2 = objArr2.length;
                            break;
                    }
                    break;
            }
        }
        sendEvent(this.EVENT_VIDEO_COMPLETED, m1672(jSONObject, ((i) getConnector()).m1713(), ((i) getConnector()).m1715()));
        int i4 = f2148 + 87;
        f2147 = i4 % 128;
        if (i4 % 2 == 0) {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static int f2181;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f2182;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static char[] f2183;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static char f2184;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private View.OnClickListener f2185;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/f$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/f$a;-><clinit>()V");
                safedk_f$a_clinit_765645eb4156a6f5aa9aa41174acc80a();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/f$a;-><clinit>()V");
            }
        }

        static void safedk_f$a_clinit_765645eb4156a6f5aa9aa41174acc80a() {
            f2182 = 0;
            f2181 = 1;
            f2183 = new char[]{'a', 's', 'e', 't', 'O', 'n', 'c', 'l', 'i', 'k', 'S', 'M', 'L', 'A', ' ', 'I', 'o', 'b', 'r', 'E', 'g', 'C', 'J', 'd', 'f'};
            f2184 = (char) 5;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        static /* synthetic */ JSONObject m1701(a aVar) {
            int i = f2182 + 81;
            f2181 = i % 128;
            if (i % 2 == 0) {
            }
            JSONObject jSONObjectM1703 = aVar.m1703();
            int i2 = f2181 + 125;
            f2182 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return jSONObjectM1703;
        }

        a(View.OnClickListener onClickListener) {
            this.f2185 = onClickListener;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            f.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.inmobi.f.a.4

                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static int[] f2187;

                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static int f2188;

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static int f2189;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/f$a$4;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/f$a$4;-><clinit>()V");
                        safedk_f$a$4_clinit_3186ce5bfb30cd87fceeb2ee872411f6();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/f$a$4;-><clinit>()V");
                    }
                }

                static void safedk_f$a$4_clinit_3186ce5bfb30cd87fceeb2ee872411f6() {
                    f2188 = 0;
                    f2189 = 1;
                    f2187 = new int[]{288385700, -1612775746, -500680747, 1761448315, -1807874446, -1199313909, 987930665, 1716941333, -1350488972, -1723029850, 1778826256, 608843814, 1441602009, 1711709796, -631442181, -523059025, 669973099, 532090606};
                }

                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    JSONObject jSONObjectM1701 = a.m1701(a.this);
                    switch (jSONObjectM1701 != null ? (char) 0 : (char) 1) {
                        case 1:
                            break;
                        default:
                            String strOptString = jSONObjectM1701.optString(m1704(new int[]{-1590094147, -993386425, 676085306, -366411343}, 7).intern(), jSONObjectM1701.optString(m1704(new int[]{-1803824729, -478668911, -196943568, -1456003201}, 6).intern()));
                            String[] strArrSplit = strOptString.split(m1704(new int[]{-86931793, 1520163551}, 2).intern());
                            if (strArrSplit.length > 1) {
                                int i = f2189 + 125;
                                f2188 = i % 128;
                                if (i % 2 != 0) {
                                }
                                strOptString = strArrSplit[1];
                            }
                            switch (strOptString.equals(m1704(new int[]{-139160311, -2018045199, 1687919106, 1001283357}, 5).intern()) ? (char) 0 : (char) 1) {
                                case 0:
                                    f.m1686(f.this, f.this.getCurrentJson());
                                    break;
                            }
                            break;
                    }
                    int i2 = f2188 + 69;
                    f2189 = i2 % 128;
                    switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 1:
                            break;
                        default:
                            int i3 = 1 / 0;
                            break;
                    }
                }

                /* JADX WARN: Switch 'out' block B:3:0x0015 for B:6:0x0019 already processed. Defaulting to fallback option. */
                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static String m1704(int[] iArr, int i) {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f2187.clone();
                    int i2 = 0;
                    while (true) {
                        switch (i2 < iArr.length ? (char) 0 : (char) 1) {
                            case 1:
                                break;
                            default:
                                int i3 = f2189 + 53;
                                f2188 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                cArr[0] = (char) (iArr[i2] >> 16);
                                cArr[1] = (char) iArr[i2];
                                cArr[2] = (char) (iArr[i2 + 1] >> 16);
                                cArr[3] = (char) iArr[i2 + 1];
                                com.soomla.traceback.integrations.inmobi.a.m1664(cArr, iArr2, false);
                                cArr2[i2 << 1] = cArr[0];
                                cArr2[(i2 << 1) + 1] = cArr[1];
                                cArr2[(i2 << 1) + 2] = cArr[2];
                                cArr2[(i2 << 1) + 3] = cArr[3];
                                i2 += 2;
                                break;
                        }
                        String str = new String(cArr2, 0, i);
                        int i4 = f2188 + 123;
                        f2189 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                        return str;
                    }
                }
            });
            switch (this.f2185 != null ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i = f2182 + 17;
                    f2181 = i % 128;
                    if (i % 2 == 0) {
                    }
                    this.f2185.onClick(view);
                    int i2 = f2181 + 23;
                    f2182 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    break;
            }
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0079  */
        /* JADX WARN: Code duplicated, block: B:14:0x0085 A[Catch: Exception -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:3:0x0002, B:4:0x0049, B:6:0x004f, B:10:0x0069, B:14:0x0085, B:26:0x00b8, B:35:0x00dd, B:21:0x00a2), top: B:43:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:16:0x0091  */
        /* JADX WARN: Code duplicated, block: B:21:0x00a2 A[Catch: Exception -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:3:0x0002, B:4:0x0049, B:6:0x004f, B:10:0x0069, B:14:0x0085, B:26:0x00b8, B:35:0x00dd, B:21:0x00a2), top: B:43:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x00aa A[PHI: r0
          0x00aa: PHI (r0v28 org.json.JSONObject) = (r0v27 org.json.JSONObject), (r0v33 org.json.JSONObject) binds: [B:22:0x00a8, B:17:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00db  */
        /* JADX WARN: Code duplicated, block: B:41:0x0126  */
        /* JADX WARN: Code duplicated, block: B:42:0x0128  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:47:0x00ce A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:6:0x004f A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:3:0x0002, B:4:0x0049, B:6:0x004f, B:10:0x0069, B:14:0x0085, B:26:0x00b8, B:35:0x00dd, B:21:0x00a2), top: B:43:0x0002 }] */
        /* JADX WARN: Code duplicated, block: B:8:0x005d  */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:8:0x005d
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private org.json.JSONObject m1703() {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.inmobi.f.a.m1703():org.json.JSONObject");
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0050 A[PHI: r1 r2
          0x0050: PHI (r1v41 char) = (r1v15 char), (r1v45 char) binds: [B:44:0x00ef, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
          0x0050: PHI (r2v13 char) = (r2v2 char), (r2v17 char) binds: [B:44:0x00ef, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:25:0x0060 A[PHI: r1 r2
          0x0060: PHI (r1v16 char) = (r1v15 char), (r1v45 char) binds: [B:44:0x00ef, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
          0x0060: PHI (r2v3 char) = (r2v2 char), (r2v17 char) binds: [B:44:0x00ef, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:27:0x0072  */
        /* JADX WARN: Code duplicated, block: B:29:0x0076  */
        /* JADX WARN: Code duplicated, block: B:30:0x0091 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:31:0x0093  */
        /* JADX WARN: Code duplicated, block: B:33:0x0097  */
        /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
        /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:50:0x0100  */
        /* JADX WARN: Code duplicated, block: B:55:0x005a A[DONT_GENERATE, SYNTHETIC] */
        /* JADX WARN: Failed to find 'out' block for switch in B:19:0x0045. Please report as an issue. */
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
        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static java.lang.String m1702(int r12, java.lang.String r13, byte r14) {
            /*
                Method dump skipped, instruction units count: 300
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.inmobi.f.a.m1702(int, java.lang.String, byte):java.lang.String");
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class e implements MediaPlayer.OnCompletionListener {

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private MediaPlayer.OnCompletionListener f2192;

        e(MediaPlayer.OnCompletionListener onCompletionListener) {
            this.f2192 = onCompletionListener;
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public final void onCompletion(MediaPlayer mediaPlayer) {
            f.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.inmobi.f.e.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    f.m1688(f.this, f.this.getCurrentJson());
                }
            });
            if (this.f2192 != null) {
                this.f2192.onCompletion(mediaPlayer);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e A[PHI: r0
      0x003e: PHI (r0v52 android.view.View) = (r0v51 android.view.View), (r0v56 android.view.View) binds: [B:58:0x01a8, B:11:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0087 A[Catch: Exception -> 0x0110, PHI: r1
      0x0087: PHI (r1v27 android.media.MediaPlayer) = (r1v26 android.media.MediaPlayer), (r1v32 android.media.MediaPlayer) binds: [B:41:0x010c, B:20:0x0084] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0110, blocks: (B:13:0x004e, B:17:0x006e, B:20:0x0084, B:21:0x0087, B:23:0x0098, B:40:0x00f9), top: B:67:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0098 A[Catch: Exception -> 0x0110, TRY_LEAVE, TryCatch #0 {Exception -> 0x0110, blocks: (B:13:0x004e, B:17:0x006e, B:20:0x0084, B:21:0x0087, B:23:0x0098, B:40:0x00f9), top: B:67:0x004e }] */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1695(f fVar, JSONObject jSONObject, WebView webView, Activity activity) {
        boolean z;
        final MediaPlayer mediaPlayer;
        final Field firstFieldOfType;
        int i;
        View viewFindViewWithTag;
        char c2 = 1;
        View viewFindViewById = activity.findViewById(R.id.content);
        switch (viewFindViewById != null ? (char) 21 : (char) 11) {
            case 11:
                break;
            default:
                int i2 = f2147 + 11;
                f2148 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 19 : 'F') {
                    case 19:
                        viewFindViewWithTag = viewFindViewById.findViewWithTag(m1685((char) 47922, 113, 5578).intern());
                        if (viewFindViewWithTag instanceof ViewGroup) {
                            viewFindViewWithTag.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.soomla.traceback.integrations.inmobi.f.8
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                                    f.m1693(f.this, view);
                                }
                            });
                            fVar.runOnMainThread(fVar.new AnonymousClass13(viewFindViewWithTag));
                        }
                        break;
                    default:
                        viewFindViewWithTag = viewFindViewById.findViewWithTag(m1685((char) 47922, 12, 331).intern());
                        if (viewFindViewWithTag instanceof ViewGroup) {
                            viewFindViewWithTag.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.soomla.traceback.integrations.inmobi.f.8
                                @Override // android.view.View.OnLayoutChangeListener
                                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                                    f.m1693(f.this, view);
                                }
                            });
                            fVar.runOnMainThread(fVar.new AnonymousClass13(viewFindViewWithTag));
                        }
                        break;
                }
                break;
        }
        try {
            final NativeVideoView nativeVideoView = (NativeVideoView) fVar.getAgent().getFirstFieldOfType(InMobiAdActivity.class, NativeVideoView.class).get(activity);
            if (nativeVideoView != null) {
                int i3 = f2148 + 119;
                f2147 = i3 % 128;
                if (i3 % 2 == 0) {
                    mediaPlayer = (MediaPlayer) fVar.getAgent().getFirstFieldOfType(NativeVideoView.class, MediaPlayer.class, true).get(nativeVideoView);
                    switch (mediaPlayer != null ? (char) 0 : (char) 1) {
                        case 1:
                            break;
                        default:
                            firstFieldOfType = fVar.getAgent().getFirstFieldOfType(NativeVideoView.class, MediaPlayer.OnCompletionListener.class, 0, 16);
                            if (firstFieldOfType != null) {
                                fVar.runOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.inmobi.f.7
                                    @Override // com.soomla.traceback.i.w
                                    public final void safeRun() throws IllegalAccessException {
                                        MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) firstFieldOfType.get(nativeVideoView);
                                        if (onCompletionListener != null) {
                                            e eVar = f.this.new e(onCompletionListener);
                                            firstFieldOfType.set(nativeVideoView, eVar);
                                            mediaPlayer.setOnCompletionListener(eVar);
                                        }
                                    }
                                });
                                i = f2147 + 33;
                                f2148 = i % 128;
                                if (i % 2 != 0) {
                                }
                            }
                            break;
                    }
                } else {
                    mediaPlayer = (MediaPlayer) fVar.getAgent().getFirstFieldOfType(NativeVideoView.class, MediaPlayer.class, false).get(nativeVideoView);
                    if (mediaPlayer != null) {
                        firstFieldOfType = fVar.getAgent().getFirstFieldOfType(NativeVideoView.class, MediaPlayer.OnCompletionListener.class, 0, 16);
                        if (firstFieldOfType != null) {
                            fVar.runOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.inmobi.f.7
                                @Override // com.soomla.traceback.i.w
                                public final void safeRun() throws IllegalAccessException {
                                    MediaPlayer.OnCompletionListener onCompletionListener = (MediaPlayer.OnCompletionListener) firstFieldOfType.get(nativeVideoView);
                                    if (onCompletionListener != null) {
                                        e eVar = f.this.new e(onCompletionListener);
                                        firstFieldOfType.set(nativeVideoView, eVar);
                                        mediaPlayer.setOnCompletionListener(eVar);
                                    }
                                }
                            });
                            i = f2147 + 33;
                            f2148 = i % 128;
                            if (i % 2 != 0) {
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            fVar.getAgent().sendErrorForIntegration(m1685((char) 0, 33, 57).intern(), m1685((char) 31859, 31, PsExtractor.VIDEO_STREAM_MASK).intern(), ((i) fVar.getConnector()).getConnectorDisplayName(), e2);
        }
        if (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(activity.getIntent(), m1685((char) 0, 60, 271).intern(), 102) == 102) {
            int i4 = f2148 + 21;
            f2147 = i4 % 128;
            if (i4 % 2 == 0) {
            }
            z = true;
        } else {
            z = false;
        }
        if (z) {
            switch (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(activity.getIntent(), m1685((char) 0, 62, 122).intern()) ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    if (webView == null) {
                        int i5 = f2147 + 83;
                        f2148 = i5 % 128;
                        if (i5 % 2 != 0) {
                        }
                        fVar.m1690(jSONObject, activity);
                    }
                    break;
            }
            return;
        }
        switch (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(activity.getIntent(), m1685((char) 0, 60, 271).intern(), 102) == 100 ? 'Z' : '&') {
            case '&':
                c2 = 0;
                break;
            default:
                int i6 = f2147 + 121;
                f2148 = i6 % 128;
                if (i6 % 2 != 0) {
                }
                break;
        }
        if (c2 != 0) {
            try {
                jSONObject.put(fVar.EVENT_KEY_CLICK_URL, safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(activity.getIntent(), m1685((char) 48723, 56, 184).intern()));
            } catch (JSONException e3) {
            }
            fVar.sendEvent(fVar.EVENT_BROWSER_DISPLAYED, fVar.m1672(jSONObject, (Advertising.AdType) null, (String) null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1694(f fVar, JSONObject jSONObject, Activity activity) {
        boolean z = true;
        int i = f2147 + 21;
        f2148 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                if (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(activity.getIntent(), m1685((char) 0, 59, 32574).intern(), 19) != 104) {
                    z = false;
                }
                break;
            default:
                switch (safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(activity.getIntent(), m1685((char) 0, 60, 271).intern(), 102) == 100 ? (char) 1 : (char) 0) {
                    case 1:
                        break;
                    default:
                        z = false;
                        break;
                }
                break;
        }
        if (z) {
            return;
        }
        int i2 = f2147 + 95;
        f2148 = i2 % 128;
        if (i2 % 2 == 0) {
            fVar.m1690(jSONObject, activity);
            return;
        }
        fVar.m1690(jSONObject, activity);
        Object[] objArr = null;
        int length = objArr.length;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1686(f fVar, JSONObject jSONObject) {
        int i = f2148 + 95;
        f2147 = i % 128;
        try {
            switch (i % 2 == 0 ? 'E' : 'c') {
                case 'E':
                    jSONObject.put(fVar.EVENT_KEY_AD_HASH, ((i) fVar.getConnector()).m1720());
                    Object obj = null;
                    super.hashCode();
                    break;
                default:
                    jSONObject.put(fVar.EVENT_KEY_AD_HASH, ((i) fVar.getConnector()).m1720());
                    break;
            }
            int i2 = f2148 + 101;
            f2147 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        } catch (JSONException e2) {
        }
        switch (((i) fVar.getConnector()).m1718() != null ? (char) 0 : (char) 1) {
            case 0:
                fVar.getAgent().copyJSONEntries(jSONObject, ((i) fVar.getConnector()).m1718());
                break;
        }
        fVar.sendEvent(fVar.EVENT_AD_CLICKED, fVar.m1672(jSONObject, ((i) fVar.getConnector()).m1713(), ((i) fVar.getConnector()).m1715()));
    }
}
