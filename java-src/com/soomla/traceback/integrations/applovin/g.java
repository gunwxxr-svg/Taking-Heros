package com.soomla.traceback.integrations.applovin;

import android.app.Activity;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.outfit7.talkingtom.BuildConfig;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.ConnectorAdListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import com.upsight.mediation.al.adview.ALInterstitialActivity;
import com.upsight.mediation.al.adview.AdViewController;
import com.upsight.mediation.al.adview.AppLovinAdView;
import com.upsight.mediation.al.impl.sdk.AppLovinAdImpl;
import com.upsight.mediation.al.impl.sdk.AppLovinAdServiceImpl;
import com.upsight.mediation.al.sdk.AppLovinAd;
import com.upsight.mediation.al.sdk.AppLovinAdClickListener;
import com.upsight.mediation.al.sdk.AppLovinAdDisplayListener;
import com.upsight.mediation.al.sdk.AppLovinAdRewardListener;
import com.upsight.mediation.al.sdk.AppLovinAdType;
import com.upsight.mediation.al.sdk.AppLovinAdVideoPlaybackListener;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class g extends ConnectorAdListener {

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private static int f1986;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static long f1987;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private static char[] f1988;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private static int f1989;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private AppLovinAd f1990;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f1991;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String f1992;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private long f1993;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private Set<String> f1994;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean f1995;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject f1996;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject f1997;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private boolean f1998;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f1999;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f2000;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private AppLovinAd f2001;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/g;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/g;-><clinit>()V");
            safedk_g_clinit_9d4e5331158e980f8e583f3725479f12();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/g;-><clinit>()V");
        }
    }

    static void safedk_g_clinit_9d4e5331158e980f8e583f3725479f12() {
        f1986 = 0;
        f1989 = 1;
        f1987 = -6407213625681759076L;
        char[] cArr = new char[836];
        ByteBuffer.wrap("\u0000:à\u0082Ô-\u0089\u008f}u2õç¸Û\u001c\u0090ÌDK9Îîµ¢\u001e\u0097ÝKF\u00008õ\u0085©v\u009eëRH\u00079ü\u0080°aeÍZ¬\u000e%Ã\u009b·hlÙ!¢\u0015\u0001Êø¾Yñ$Å\u008b\u0098)lÓ#Sö\u001eÊº\u0081jUí(hÿ\u0013³¸\u0086{Zà\u0011\u009eä#¸Ð\u008fMCî\u0016\u009fí&¡ÇtkK\n\u001f\u0086Ò7¦Û}z0\u001d\u0004©³]\u0087ÄÚE.\u008ba8´Y\u0088âÃ\u0011\u0017¨j9½jñéÄ\u0001\u0018µ29\u0006¢[\u001c¯áàG5.\t\u0099B`\u0096ÙëC<&p¯Ee\u0099ÅÕ&á£¼ H÷\u0007uÒ.î\u008e¥mqÏ\fDgÞSD\u000eöú(µ¾`Å\\U\u0017\u0086Ã.¾ ið%s\u0010\u0092Ì\"\u0087Mrû\u009cy¨ùõ]\u0001³N\u0016\u009bg§¢ì(8¿E%\u0092WÞßë\n7¶|î\u0089aÕ\u009câ\u001f.¼{ÿ\u0080~Ìª\u0019+&]rþ¿sË\u009c\u0010;]H\u0000E4îiJ\u009d»Ò\u0002\u0007,;Ëp6¤\u0085Ù\u001d\u000elBÝw>«\u008bà¨\u0015WI¥~(²\u008dçä\u001c\u0010P¼\u0085\tºvîÁ#QW«\u008cNÁ0\u0000 4±i\u0018\u0000v4õi]\u009d£Ò3\u0007`;Ép7¤\u0093Ù2\u000eyBÙw50P\u0004ûY_\u00ad®â\u001779\u000bÚ@4\u0094\u0081é\u001d>drÏG\"\u009bÙÐü%UyõN-\u0082\u0084×à,I`¶µ\u001a\u008a+Þ\u0095\u0013\tsÙGt\u001aÐî ¡\u0087tâHY\u0003²h\u0005\\®\u0001\nõûºBolS\u008f\u0018aÌÔ±Hf1*\u009a\u001fwÃ\u008c\u0088¸}\b!á\u0016\u007fÚÝ\u008f¹t\u00158âí\\Ò~\u0086ÀK\\=È\tcTÇ 6ï\u008f:¡\u0006WM¬\u0099\u001dä\u009d3ô\u007fZJ´\u0096\u000fÝb(\u0089t.C½\u008f\u001cÚz!Öma¸\u0089\u0087àÓ^\u001eÅj0±\u0097üøÈS\u0017ÿcI®-(\u000f\u001c¤A\u0000µñúH/f\u0013\u0090Xk\u008cÚñZ&3j\u009d_s\u0083ÈÈ¥=NaüV\u007f\u009aÖÏ»4\u0015x¦\u00adR\u0092\"Æ\u008b\u000b\u000f\u007fð¤_é9Ý\u008d\u0002\"vÂ»£à%Ô\u0086\u0019{MÔ²£ç\u0010+´\u0010\nD\u0096\u0000E4îiJ\u009d»Ò\u0002\u0007,;Úp!¤\u0090Ù\u0010\u000eyB×w9«\u0082àï\u0015\u0004I¡~8²Øçæ\u001cUP»\u0085\tºvîÄ#\u001cW´\u008c\u001dÁcõØ*-^\u008a\u0093åÈnü\u00821teÐ\u0000E4îiJ\u009d»Ò\u0002\u0007,;Úp!¤\u0090Ù\u0010\u000eyB×w9«\u0082àï\u0015\u0004I¬~5²\u008bçà\u001cUP¢\u0085\rºvîÓ#\u0006Wø\u008cT\u0000a4øi\u0018\u009d°Ò\u0019\u0007\u007f;Øp(¤\u0081Ù\u0005\u000e}BÐ\u0000<4ôiL\u009d¹Ò\u001c\u0081zµüèO\u001c S_\u0086<êlÞá\u0083Ewµ8\u0012íwÑÌ\u009a'NÃ3\u0012äz¨Ô\u009drA\u008e\nõÿ]£¢\u0094$X\u0081\rôöRº£o\fPe\u0004È\u0000a4ìiH\u009d¸Ò\u001f\u0007z;Áp*¤ÎÙ\u001f\u000ewBÙÏ\u0003û¨¦\fRý\u001dDÈjô\u0089¿gkÒ\u0016NÁ7\u008d\u009c¸qd\u008a/\u00adÚ\u000e\u0086ï±y}Õ(\u0087Ó\u0004\u009fæJ\u000eu$!\u0094ì\u0015\u0098óC\u0012\u000e\u0017:\u009aå~\u0091î\\©\u0007,3\u0097þ|ª÷U®\u0000a4øi\u0018\u009d·Ò\u001c\u0007e;Ëp/¤\u0085Ù\u0018P\u0018d\u00819aÍÎ\u0082eW\u001ak¢ Xôý\u0000d4õiY\u009d¸Ò\u001f\u0007k;\u0088p%¤\u0084Ù\\\u000e|BÝw#«\u009càä\u0015EI¹~9²\u009c\u0000d4õiY\u009d¸Ò\u001f\u0007k;\u0088p%¤\u0084Ù\\\u000e{BØw9«\u008fàã\u0015AI¤\u0000d4õiY\u009d¸Ò\u001f\u0007k;\u0088p%¤\u0084Ù\\\u000e{BØw?«\u009fàí\u0015@r(F\u0083\u001b'ïÖ ouAI¢\u0002LÖù«e|\u001c0·\u0005ZÙ¡\u0092¤g-;û\fXÀð\u0095\u008en\u001e\"Î÷kÈ\u001d\u009c¿Q>%Ùþu³\u0018\u0087³X\u0005,ïá\u009fº\u001e\u008e¸C\u0019\u0017üè\u0085½\u0013qÀJh\u001eæÓÏ¤y_HkÅ6aÂ\u0091\u008d6XSdè/\u0003ûó\u0086zQ\u001e\u001dþ(\u0016ô¨¿\u008fJl\u0016\u0099!\u0005í½¸ÒCo\u000f\u008cÚ/å\u0003±ú|q\b\u009a\u0000h4èiL\u009d¤ÒJ\u0007#;\u0087p%¤\u0090Ù\f\u000etBÛw&«\u0085àæ\u0015\nI£~3²\u0095ç»\u001c_P¼\u0085\u001cºkîÕ#HWµ\u008c\u001bÁrõÅ*$^\u0081aªU'\b\u0083üs³Ôf±Z\n\u0011áÅ\u0011¸\u0098oü#\f\u0016ÿÊL\u0081lt\u008c(g\u001føÓ@\u0086:}¤1fäÇ\u0000/4ðiY\u009d¡Ò\u001e\u0007o;Àpk'D\u0013ïNKººõ\u0003 -\u001cÎW \u0083\u0095þ\t)peÛP6\u008cÍÇÈ2Un±Y\u0011\u0095\u0096Àã;Xw£¢(\u009daÉ\u0081\u0004[p««\u001aæ|Ò\u008d\r-y\u008c´àïqÛÖ\u00162BÑ½ÚèL$§\u001f7K\u0094\u0086üñB-ë\u0018M\u0015!!°|9\u0088ðÇd\u00125.\u0098eaQ*e»82Ìû\u0083hV.j\u0099!j\u0000a4ðiq\u009d§Ò&\u0007e;Ìp!¤\u008fÖßâN¿ÇK\u000e\u0004\u0087ÑÖû`Ïñ\u0092if¹)\u0010ünÀÌ\u008b(_\u0084\"\u0013õmâMÖÊ\u008bw\u007f\u009b¢\u0019\u0096\u0098Ë\"?Ðpn¿Æ\u008bmÖÉ\"8m\u0081¸¯\u0084HÏµ\u001b\u0006f\u009e±ïý^È½\u0014\b_+ªÂö5Áº\r\u0015Xc£\u0093ï%:\u0098\u0005èQM\u0000c4óiU\u009dúÒ\u0011\u0007|;Øp(¤\u008fÙ\n\u000eqBÚw~\u0000E4îiJ\u009d»Ò\u0002\u00076;\u0088".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 836);
        f1988 = cArr;
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static /* synthetic */ boolean m1589(g gVar) {
        int i = f1989 + 21;
        f1986 = i % 128;
        switch (i % 2 != 0 ? '`' : 'L') {
            case 'L':
                return gVar.f1991;
            default:
                boolean z = gVar.f1991;
                Object[] objArr = null;
                int length = objArr.length;
                return z;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ Advertising.AdType m1590(AppLovinAd appLovinAd) {
        Object obj = null;
        switch (appLovinAd != null ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                int i = f1986 + 79;
                f1989 = i % 128;
                if (i % 2 == 0) {
                }
                switch (appLovinAd.getType().equals(AppLovinAdType.INCENTIVIZED) ? (char) 1 : (char) 0) {
                    case 0:
                        break;
                    default:
                        int i2 = f1989 + 109;
                        f1986 = i2 % 128;
                        if (i2 % 2 == 0) {
                            return Advertising.AdType.REWARDED_VIDEO;
                        }
                        Advertising.AdType adType = Advertising.AdType.REWARDED_VIDEO;
                        super.hashCode();
                        return adType;
                }
                break;
        }
        Advertising.AdType adType2 = Advertising.AdType.INTERSTITIAL;
        int i3 = f1986 + 115;
        f1989 = i3 % 128;
        if (i3 % 2 != 0) {
            return adType2;
        }
        super.hashCode();
        return adType2;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1594(g gVar, AppLovinAd appLovinAd, JSONObject jSONObject) {
        JSONObject jSONObjectM1607;
        int i = f1986 + 21;
        f1989 = i % 128;
        switch (i % 2 == 0 ? (char) 17 : '`') {
            case '`':
                jSONObjectM1607 = gVar.m1607(appLovinAd, jSONObject);
                break;
            default:
                jSONObjectM1607 = gVar.m1607(appLovinAd, jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1989 + 93;
        f1986 = i2 % 128;
        switch (i2 % 2 != 0 ? 'U' : (char) 24) {
            default:
                int i3 = 51 / 0;
            case 24:
                return jSONObjectM1607;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m1598(g gVar) {
        int i = f1986 + 77;
        f1989 = i % 128;
        if (i % 2 == 0) {
        }
        boolean z = gVar.f1999;
        int i2 = f1989 + 75;
        f1986 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1605(g gVar) {
        int i = f1989 + 93;
        f1986 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return gVar.f1996;
            default:
                JSONObject jSONObject = gVar.f1996;
                Object obj = null;
                super.hashCode();
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1606(g gVar, JSONObject jSONObject) {
        int i = f1989 + 87;
        f1986 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                gVar.f1996 = jSONObject;
                int i2 = 43 / 0;
                return jSONObject;
            default:
                gVar.f1996 = jSONObject;
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1612(g gVar, AppLovinAd appLovinAd) {
        int i = f1989 + 21;
        f1986 = i % 128;
        if (i % 2 != 0) {
        }
        gVar.m1617(appLovinAd);
        int i2 = f1989 + 25;
        f1986 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ boolean m1614(g gVar) {
        int i = f1986 + 79;
        f1989 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                gVar.f1999 = false;
                return false;
            default:
                gVar.f1999 = true;
                return true;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ Set m1615(g gVar) {
        int i = f1986 + 49;
        f1989 = i % 128;
        if (i % 2 == 0) {
        }
        Set<String> set = gVar.f1994;
        int i2 = f1986 + 109;
        f1989 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return set;
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m1619(g gVar) {
        int i = f1986 + 99;
        f1989 = i % 128;
        if (i % 2 == 0) {
        }
        gVar.f1991 = true;
        int i2 = f1989 + 65;
        f1986 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 0 / 0;
            default:
                return true;
        }
    }

    g(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f1994 = new HashSet();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f1986 + 113;
        f1989 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupActivityListener(m1593());
        getAgent().setupDialogListener(m1599());
        int i2 = f1986 + 107;
        f1989 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f1989 + 51;
        f1986 = i % 128;
        if (i % 2 != 0) {
        }
        getAgent().removeActivityListener(m1593());
        getAgent().removeDialogListener(m1599());
        int i2 = f1989 + 3;
        f1986 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 55 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject m1593() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1592((char) 45884, 14, 63).intern(), ALInterstitialActivity.class.getName());
            jSONObject.put(m1592((char) 12880, 14, 77).intern(), m1592((char) 57540, 32, 1).intern());
            jSONObject.put(m1592((char) 54604, 10, 91).intern(), getWebViewJs());
            jSONObject.put(m1592((char) 26539, 16, 101).intern(), true);
        } catch (JSONException e2) {
            LogUtils.LogError(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 0, 29, 146).intern()).append(e2).append(m1592((char) 0, 3, 175).intern()).append(e2.getLocalizedMessage()).toString());
        }
        int i = f1989 + 89;
        f1986 = i % 128;
        if (i % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0074. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private JSONObject m1599() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1592((char) 0, 13, 178).intern(), AppLovinAdView.class.getName());
            jSONObject.put(m1592((char) 12880, 14, 77).intern(), m1592((char) 61794, 30, 33).intern());
            jSONObject.put(m1592((char) 54604, 10, 91).intern(), getWebViewJs());
            jSONObject.put(m1592((char) 26539, 16, 101).intern(), true);
            int i = f1989 + 61;
            f1986 = i % 128;
            switch (i % 2 != 0 ? 'O' : '&') {
            }
        } catch (JSONException e2) {
            LogUtils.LogError(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 0, 29, 146).intern()).append(e2).append(m1592((char) 0, 3, 175).intern()).append(e2.getLocalizedMessage()).toString());
        }
        int i2 = f1989 + 93;
        f1986 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private String m1610(Object obj) {
        String str;
        int i = f1989 + 31;
        f1986 = i % 128;
        try {
            switch (i % 2 != 0 ? 'c' : (char) 1) {
                case 'c':
                    Field firstFieldOfType = getAgent().getFirstFieldOfType(obj.getClass(), String.class, 0, 20);
                    firstFieldOfType.setAccessible(false);
                    str = (String) firstFieldOfType.get(obj);
                    break;
                default:
                    Field firstFieldOfType2 = getAgent().getFirstFieldOfType(obj.getClass(), String.class, 0, 16);
                    firstFieldOfType2.setAccessible(true);
                    str = (String) firstFieldOfType2.get(obj);
                    break;
            }
            int i2 = f1989 + 31;
            f1986 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return str;
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 26688, 26, 225).intern()).append(e2.getLocalizedMessage()).toString(), m1592((char) 29592, 8, 217).intern(), e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.applovin.g$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    final class AnonymousClass3 extends SafeRunnable {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private /* synthetic */ AppLovinAd f2012;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ JSONObject f2013;

        AnonymousClass3(JSONObject jSONObject, AppLovinAd appLovinAd) {
            this.f2013 = jSONObject;
            this.f2012 = appLovinAd;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            g.m1606(g.this, g.this.getAgent().copyJSONObject(this.f2013));
            g.m1605(g.this).remove(g.this.EVENT_KEY_TIMESTAMP);
            g.this.sendEvent(g.this.EVENT_IMP_EXTRA, g.m1594(g.this, this.f2012, this.f2013));
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0048 A[Catch: Exception -> 0x011a, PHI: r0
      0x0048: PHI (r0v16 java.lang.reflect.Field) = (r0v14 java.lang.reflect.Field), (r0v33 java.lang.reflect.Field) binds: [B:40:0x00f1, B:17:0x0046] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x011a, blocks: (B:4:0x0010, B:9:0x001b, B:16:0x0038, B:18:0x0048, B:39:0x00e5, B:7:0x0017), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0064 A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:20:0x0056, B:22:0x0064, B:24:0x0078, B:27:0x009d, B:29:0x00a1, B:35:0x00bd, B:37:0x00d4, B:45:0x0102, B:44:0x00fc), top: B:61:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0078 A[Catch: Exception -> 0x0167, TryCatch #1 {Exception -> 0x0167, blocks: (B:20:0x0056, B:22:0x0064, B:24:0x0078, B:27:0x009d, B:29:0x00a1, B:35:0x00bd, B:37:0x00d4, B:45:0x0102, B:44:0x00fc), top: B:61:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x009c  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd A[Catch: Exception -> 0x0167, TRY_ENTER, TryCatch #1 {Exception -> 0x0167, blocks: (B:20:0x0056, B:22:0x0064, B:24:0x0078, B:27:0x009d, B:29:0x00a1, B:35:0x00bd, B:37:0x00d4, B:45:0x0102, B:44:0x00fc), top: B:61:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fc A[Catch: Exception -> 0x0167, LOOP:1: B:23:0x0076->B:44:0x00fc, LOOP_END, TRY_ENTER, TryCatch #1 {Exception -> 0x0167, blocks: (B:20:0x0056, B:22:0x0064, B:24:0x0078, B:27:0x009d, B:29:0x00a1, B:35:0x00bd, B:37:0x00d4, B:45:0x0102, B:44:0x00fc), top: B:61:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0102 A[Catch: Exception -> 0x0167, TRY_LEAVE, TryCatch #1 {Exception -> 0x0167, blocks: (B:20:0x0056, B:22:0x0064, B:24:0x0078, B:27:0x009d, B:29:0x00a1, B:35:0x00bd, B:37:0x00d4, B:45:0x0102, B:44:0x00fc), top: B:61:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x015d  */
    /* JADX WARN: Code duplicated, block: B:56:0x0163  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00a0 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1608(AppLovinAd appLovinAd) {
        Field field;
        String str;
        String str2;
        URI uri;
        char c2;
        int i;
        String strIntern;
        int iIndexOf;
        int iIndexOf2;
        String strSubstring;
        char c3;
        int i2 = f1986 + 87;
        f1989 = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                boolean z = this.f1995;
                Object[] objArr = null;
                int length = objArr.length;
                if (z) {
                    return;
                }
            } else if (this.f1995) {
                return;
            }
            Field[] declaredFields = appLovinAd.getClass().getDeclaredFields();
            int length2 = declaredFields.length;
            int i3 = 0;
            while (true) {
                switch (i3 < length2 ? '(' : '\b') {
                    case '\b':
                        int i4 = f1989 + 39;
                        f1986 = i4 % 128;
                        if (i4 % 2 != 0) {
                        }
                        return;
                    default:
                        int i5 = f1986 + 99;
                        f1989 = i5 % 128;
                        if (i5 % 2 == 0) {
                            field = declaredFields[i3];
                            boolean zEquals = field.getType().equals(String.class);
                            Object[] objArr2 = null;
                            int length3 = objArr2.length;
                            if (zEquals) {
                                field.setAccessible(true);
                                str = (String) field.get(appLovinAd);
                                try {
                                    if (str.contains(m1592((char) 0, 5, 403).intern())) {
                                        strIntern = m1592((char) 33042, 6, IronSourceConstants.BANNER_AD_CLICKED).intern();
                                        iIndexOf = str.indexOf(strIntern);
                                        while (true) {
                                            if (iIndexOf > 0) {
                                                int length4 = iIndexOf + strIntern.length();
                                                iIndexOf2 = str.indexOf(34, length4);
                                                strSubstring = str.substring(length4, iIndexOf2);
                                                if (strSubstring.contains(m1592((char) 59917, 25, IronSourceConstants.BANNER_PLACEMENT_CAPPED).intern())) {
                                                    c3 = 1;
                                                } else {
                                                    c3 = 0;
                                                }
                                                switch (c3) {
                                                    case 1:
                                                        iIndexOf = str.indexOf(strIntern, iIndexOf2);
                                                        break;
                                                    default:
                                                        str2 = strSubstring;
                                                        break;
                                                }
                                            } else {
                                                str2 = str;
                                            }
                                        }
                                    } else {
                                        str2 = str;
                                    }
                                    uri = new URI(str2);
                                    if (uri.getHost() != null) {
                                        c2 = ';';
                                    } else {
                                        c2 = 'A';
                                    }
                                    switch (c2) {
                                        case 'A':
                                            continue;
                                            continue;
                                        default:
                                            i = f1986 + 123;
                                            f1989 = i % 128;
                                            if (i % 2 == 0) {
                                                if (uri.getHost().contains(m1592((char) 0, 12, 439).intern())) {
                                                    continue;
                                                }
                                                this.f1997 = new JSONObject();
                                                this.f1997.put(this.EVENT_KEY_DESTINATION_URL, str2);
                                                return;
                                            }
                                            if (uri.getHost().contains(m1592((char) 0, 93, 21063).intern())) {
                                                continue;
                                                continue;
                                            }
                                            this.f1997 = new JSONObject();
                                            this.f1997.put(this.EVENT_KEY_DESTINATION_URL, str2);
                                            return;
                                    }
                                } catch (Exception e2) {
                                }
                            } else {
                                continue;
                            }
                        } else {
                            field = declaredFields[i3];
                            if (field.getType().equals(String.class)) {
                                field.setAccessible(true);
                                str = (String) field.get(appLovinAd);
                                if (str.contains(m1592((char) 0, 5, 403).intern())) {
                                    strIntern = m1592((char) 33042, 6, IronSourceConstants.BANNER_AD_CLICKED).intern();
                                    iIndexOf = str.indexOf(strIntern);
                                    while (true) {
                                        if (iIndexOf > 0) {
                                            int length5 = iIndexOf + strIntern.length();
                                            iIndexOf2 = str.indexOf(34, length5);
                                            strSubstring = str.substring(length5, iIndexOf2);
                                            if (strSubstring.contains(m1592((char) 59917, 25, IronSourceConstants.BANNER_PLACEMENT_CAPPED).intern())) {
                                                c3 = 0;
                                            } else {
                                                c3 = 1;
                                            }
                                            switch (c3) {
                                                case 1:
                                                    iIndexOf = str.indexOf(strIntern, iIndexOf2);
                                                    break;
                                                default:
                                                    str2 = strSubstring;
                                                    break;
                                            }
                                        } else {
                                            str2 = str;
                                        }
                                    }
                                } else {
                                    str2 = str;
                                }
                                uri = new URI(str2);
                                if (uri.getHost() != null) {
                                    c2 = ';';
                                } else {
                                    c2 = 'A';
                                }
                                switch (c2) {
                                    case 'A':
                                        continue;
                                        continue;
                                    default:
                                        i = f1986 + 123;
                                        f1989 = i % 128;
                                        if (i % 2 == 0) {
                                            if (uri.getHost().contains(m1592((char) 0, 12, 439).intern())) {
                                                continue;
                                            }
                                            this.f1997 = new JSONObject();
                                            this.f1997.put(this.EVENT_KEY_DESTINATION_URL, str2);
                                            return;
                                        }
                                        if (uri.getHost().contains(m1592((char) 0, 93, 21063).intern())) {
                                            continue;
                                            continue;
                                        }
                                        this.f1997 = new JSONObject();
                                        this.f1997.put(this.EVENT_KEY_DESTINATION_URL, str2);
                                        return;
                                }
                            } else {
                                continue;
                            }
                        }
                        i3++;
                        break;
                }
                getAgent().sendErrorForIntegration(m1592((char) 39978, 29, 117).intern(), m1592((char) 53062, 38, 451).intern(), m1592((char) 29592, 8, 217).intern(), e);
            }
        } catch (Exception e3) {
            getAgent().sendErrorForIntegration(m1592((char) 39978, 29, 117).intern(), m1592((char) 53062, 38, 451).intern(), m1592((char) 29592, 8, 217).intern(), e3);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1617(AppLovinAd appLovinAd) {
        Object obj = null;
        int i = f1986 + 87;
        f1989 = i % 128;
        if (i % 2 == 0) {
        }
        if (this.f1990 == null) {
            return;
        }
        LogUtils.LogDebug(m1592((char) 39978, 29, 117).intern(), m1592((char) 20601, 9, 499).intern());
        JSONObject jSONObject = new JSONObject();
        switch (this.f1996 != null ? 'F' : 'c') {
            case 'c':
                break;
            default:
                int i2 = f1989 + 101;
                f1986 = i2 % 128;
                switch (i2 % 2 != 0 ? '\n' : '+') {
                    case '\n':
                        getAgent().copyJSONEntries(jSONObject, this.f1996);
                        super.hashCode();
                        break;
                    default:
                        getAgent().copyJSONEntries(jSONObject, this.f1996);
                        break;
                }
                break;
        }
        sendEvent(this.EVENT_AD_CLOSED, m1607(appLovinAd, jSONObject));
        this.f1990 = null;
        this.f1992 = null;
        this.f1991 = false;
        this.f1995 = false;
        this.f1997 = null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private AdViewController m1591(AppLovinAdView appLovinAdView) {
        AdViewController adViewController;
        int i = f1989 + 85;
        f1986 = i % 128;
        try {
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    adViewController = appLovinAdView.getAdViewController();
                    break;
                default:
                    adViewController = appLovinAdView.getAdViewController();
                    Object obj = null;
                    super.hashCode();
                    break;
            }
            return adViewController;
        } catch (Throwable th) {
            try {
                Field firstFieldOfType = getAgent().getFirstFieldOfType(appLovinAdView, AdViewController.class);
                firstFieldOfType.setAccessible(true);
                return (AdViewController) firstFieldOfType.get(appLovinAdView);
            } catch (Exception e2) {
                getAgent().sendErrorForIntegration(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 29293, 44, BuildConfig.VERSION_CODE).intern()).append(e2.getLocalizedMessage()).toString(), m1592((char) 29592, 8, 217).intern(), e2);
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:50:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private boolean m1604(String str) {
        boolean z;
        char c2;
        int i = f1989 + 101;
        f1986 = i % 128;
        switch (i % 2 != 0 ? '\"' : (char) 15) {
            case '\"':
                int i2 = 24 / 0;
                if (this.f1994.contains(str)) {
                    return false;
                }
                break;
            default:
                switch (!this.f1994.contains(str) ? (char) 0 : (char) 1) {
                    case 0:
                        break;
                    default:
                        return false;
                }
                break;
        }
        if (!TextUtils.isEmpty(str)) {
            String strIntern = m1592((char) 24361, 27, IronSourceError.BANNER_NO_ADS_TO_SHOW2).intern();
            switch (!str.startsWith(m1592((char) 0, 32, 631).intern()) ? 'N' : 'W') {
                default:
                    if (!str.startsWith(m1592((char) 25035, 23, 663).intern())) {
                        int i3 = f1989 + 83;
                        f1986 = i3 % 128;
                        switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
                            case 0:
                                boolean zStartsWith = str.startsWith(strIntern);
                                Object[] objArr = null;
                                int length = objArr.length;
                                if (!zStartsWith) {
                                    z = true;
                                    break;
                                } else if (str.startsWith(new StringBuilder().append(strIntern).append(AppLovinAdServiceImpl.URI_TRACK_CLICK_IMMEDIATELY).toString())) {
                                    if (str.startsWith(new StringBuilder().append(strIntern).append(m1592((char) 0, 8, 686).intern()).toString())) {
                                        c2 = 1;
                                    } else {
                                        c2 = 0;
                                    }
                                    switch (c2) {
                                        case 0:
                                            break;
                                        default:
                                            z = true;
                                            break;
                                    }
                                } else {
                                    z = true;
                                    break;
                                }
                                break;
                            default:
                                if (!str.startsWith(strIntern)) {
                                    z = true;
                                    break;
                                } else if (str.startsWith(new StringBuilder().append(strIntern).append(AppLovinAdServiceImpl.URI_TRACK_CLICK_IMMEDIATELY).toString())) {
                                    z = true;
                                    break;
                                } else {
                                    if (str.startsWith(new StringBuilder().append(strIntern).append(m1592((char) 0, 8, 686).intern()).toString())) {
                                        c2 = 1;
                                    } else {
                                        c2 = 0;
                                    }
                                    switch (c2) {
                                        case 0:
                                            break;
                                        default:
                                            z = true;
                                            break;
                                    }
                                }
                                break;
                        }
                    }
                case 'W':
                    int i4 = f1986 + 87;
                    f1989 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    z = false;
                    break;
            }
            if (!z) {
                return false;
            }
        }
        this.f1994.add(str);
        postDelayedOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.10
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                g.m1615(g.this).clear();
            }
        }, 100L);
        return true;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private AppLovinAd m1609(WebView webView) {
        AppLovinAd appLovinAd;
        int i = f1986 + 89;
        f1989 = i % 128;
        try {
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    Field firstFieldOfType = getAgent().getFirstFieldOfType(webView, AppLovinAd.class);
                    firstFieldOfType.setAccessible(true);
                    appLovinAd = (AppLovinAd) firstFieldOfType.get(webView);
                    break;
                default:
                    Field firstFieldOfType2 = getAgent().getFirstFieldOfType(webView, AppLovinAd.class);
                    firstFieldOfType2.setAccessible(true);
                    appLovinAd = (AppLovinAd) firstFieldOfType2.get(webView);
                    break;
            }
            return appLovinAd;
        } catch (Exception e2) {
            getAgent().sendErrorForIntegration(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 9985, 46, 694).intern()).append(e2.getLocalizedMessage()).toString(), m1592((char) 29592, 8, 217).intern(), e2);
            return null;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject m1607(AppLovinAd appLovinAd, JSONObject jSONObject) {
        String strIntern;
        Advertising.AdType adType;
        Integer numValueOf;
        int i;
        try {
            jSONObject.put(m1592((char) 5440, 8, 740).intern(), appLovinAd.getType());
            jSONObject.put(m1592((char) 20811, 8, 748).intern(), appLovinAd.getSize());
            jSONObject.put(m1592((char) 0, 9, 756).intern(), appLovinAd.isVideoAd());
            jSONObject.put(m1592((char) 54974, 6, 765).intern(), appLovinAd.getAdIdNumber());
            String strIntern2 = m1592((char) 64257, 11, 771).intern();
            switch (this.f1992 != null ? (char) 0 : (char) 1) {
                case 0:
                    strIntern = this.f1992;
                    break;
                default:
                    strIntern = m1592((char) 57891, 4, 782).intern();
                    break;
            }
            jSONObject.put(strIntern2, strIntern);
            switch (appLovinAd != null ? (char) 0 : (char) 1) {
                default:
                    if (appLovinAd.getType().equals(AppLovinAdType.INCENTIVIZED)) {
                        adType = Advertising.AdType.REWARDED_VIDEO;
                        break;
                    }
                case 1:
                    adType = Advertising.AdType.INTERSTITIAL;
                    break;
            }
            jSONObject.put(this.EVENT_KEY_AD_HASH, Integer.toHexString(appLovinAd.hashCode()));
            String str = this.EVENT_KEY_AD_TYPE;
            switch (adType != null ? (char) 0 : (char) 1) {
                case 1:
                    int i2 = f1986 + 55;
                    f1989 = i2 % 128;
                    numValueOf = i2 % 2 != 0 ? null : null;
                    break;
                default:
                    int i3 = f1986 + 53;
                    f1989 = i3 % 128;
                    switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            numValueOf = Integer.valueOf(adType.getValue());
                            break;
                        default:
                            numValueOf = Integer.valueOf(adType.getValue());
                            Object obj = null;
                            super.hashCode();
                            break;
                    }
                    break;
            }
            jSONObject.put(str, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, getConnector().getConnectorName());
            jSONObject.put(this.EVENT_KEY_IV, m1592((char) 41514, 5, 786).intern());
            jSONObject.put(this.EVENT_KEY_SIV, getConnector().getSdkVersion());
            if (appLovinAd instanceof AppLovinAdImpl) {
                int i4 = f1989 + 111;
                f1986 = i4 % 128;
                if (i4 % 2 != 0) {
                }
                if (!jSONObject.has(this.EVENT_KEY_CLICK_URL)) {
                    int i5 = f1986 + 67;
                    f1989 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
                    switch (TextUtils.isEmpty(appLovinAdImpl.getClickDestinationUrl()) ? (char) 1 : (char) 0) {
                        case 0:
                            jSONObject.put(this.EVENT_KEY_CLICK_URL, appLovinAdImpl.getClickDestinationUrl());
                        default:
                            i = f1989 + 91;
                            f1986 = i % 128;
                            if (i % 2 != 0) {
                            }
                            return jSONObject;
                    }
                }
            }
            i = f1989 + 91;
            f1986 = i % 128;
            if (i % 2 != 0) {
            }
        } catch (Throwable th) {
            getAgent().sendErrorForIntegration(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 49027, 25, 791).intern()).append(th.getLocalizedMessage()).toString(), m1592((char) 29592, 8, 217).intern(), th);
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0086 A[Catch: IllegalAccessException -> 0x00dc, TRY_ENTER, TRY_LEAVE, TryCatch #0 {IllegalAccessException -> 0x00dc, blocks: (B:17:0x0032, B:19:0x0041, B:20:0x004d, B:21:0x0051, B:23:0x0059, B:26:0x0067, B:27:0x006a, B:31:0x0086, B:35:0x009a, B:37:0x00b9), top: B:47:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b9 A[Catch: IllegalAccessException -> 0x00dc, TRY_LEAVE, TryCatch #0 {IllegalAccessException -> 0x00dc, blocks: (B:17:0x0032, B:19:0x0041, B:20:0x004d, B:21:0x0051, B:23:0x0059, B:26:0x0067, B:27:0x006a, B:31:0x0086, B:35:0x009a, B:37:0x00b9), top: B:47:0x0032 }] */
    /* JADX WARN: Switch 'out' block B:12:0x0028 for B:14:0x002b already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1618(final Object obj, int i, Set<Object> set) {
        int i2;
        int i3;
        int i4;
        if (i == 7 || obj == null) {
            return;
        }
        int i5 = f1989 + 67;
        f1986 = i5 % 128;
        if (i5 % 2 != 0) {
        }
        if (set.contains(obj)) {
            return;
        }
        set.add(obj);
        Field[] fields = getAgent().getFields(obj);
        int length = fields.length;
        int i6 = 0;
        while (true) {
            switch (i6 < length ? (char) 0 : (char) 1) {
                case 0:
                    final Field field = fields[i6];
                    try {
                        field.setAccessible(true);
                        if (!AppLovinAdRewardListener.class.isAssignableFrom(field.getType())) {
                            if (field.get(obj) instanceof WeakReference) {
                                switch (((WeakReference) field.get(obj)).get() != null ? 'J' : (char) 14) {
                                    case 14:
                                        if (field.get(obj) instanceof Object) {
                                            i3 = f1986 + 49;
                                            f1989 = i3 % 128;
                                            if (i3 % 2 == 0) {
                                            }
                                            if (field.get(obj).getClass().getName().startsWith(m1592((char) 0, 13, 816).intern())) {
                                                m1618(field.get(obj), i + 1, set);
                                                i4 = f1986 + 11;
                                                f1989 = i4 % 128;
                                                if (i4 % 2 == 0) {
                                                }
                                            }
                                        }
                                        i2 = f1986 + 69;
                                        f1989 = i2 % 128;
                                        if (i2 % 2 == 0) {
                                        }
                                        break;
                                    default:
                                        m1618(((WeakReference) field.get(obj)).get(), i + 1, set);
                                        int i7 = f1989 + 49;
                                        f1986 = i7 % 128;
                                        if (i7 % 2 != 0) {
                                        }
                                        break;
                                }
                            } else {
                                if (field.get(obj) instanceof Object) {
                                    i3 = f1986 + 49;
                                    f1989 = i3 % 128;
                                    if (i3 % 2 == 0) {
                                    }
                                    if (field.get(obj).getClass().getName().startsWith(m1592((char) 0, 13, 816).intern())) {
                                        m1618(field.get(obj), i + 1, set);
                                        i4 = f1986 + 11;
                                        f1989 = i4 % 128;
                                        if (i4 % 2 == 0) {
                                        }
                                    }
                                }
                                i2 = f1986 + 69;
                                f1989 = i2 % 128;
                                if (i2 % 2 == 0) {
                                }
                            }
                        } else {
                            field.setAccessible(true);
                            postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.8
                                @Override // com.soomla.traceback.i.w
                                public final void safeRun() throws Exception {
                                    AppLovinAdRewardListener appLovinAdRewardListener = (AppLovinAdRewardListener) field.get(obj);
                                    if (!(appLovinAdRewardListener instanceof e)) {
                                        field.set(obj, g.this.new e(appLovinAdRewardListener));
                                    }
                                }
                            });
                        }
                    } catch (IllegalAccessException e2) {
                        LogUtils.LogError(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 0, 7, 829).intern()).append(e2.getLocalizedMessage()).toString());
                    }
                    i6++;
                    break;
            }
            return;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class c implements AppLovinAdDisplayListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private AppLovinAdDisplayListener f2044;

        c(AppLovinAdDisplayListener appLovinAdDisplayListener) {
            this.f2044 = appLovinAdDisplayListener;
        }

        public final void adDisplayed(final AppLovinAd appLovinAd) {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.c.2
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    g.m1595(g.this, appLovinAd);
                }
            });
            if (this.f2044 != null) {
                this.f2044.adDisplayed(appLovinAd);
            }
        }

        public final void adHidden(final AppLovinAd appLovinAd) {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.c.5
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    g.m1612(g.this, appLovinAd);
                }
            });
            if (this.f2044 != null) {
                this.f2044.adHidden(appLovinAd);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class a implements AppLovinAdClickListener {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private AppLovinAdClickListener f2027;

        a(AppLovinAdClickListener appLovinAdClickListener) {
            this.f2027 = appLovinAdClickListener;
        }

        public final void adClicked(final AppLovinAd appLovinAd) {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.a.2

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                private static int f2029;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                private static int f2030;

                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static int f2031;

                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static char[] f2032;

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static boolean f2033;

                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                private static boolean f2034;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/g$a$2;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/g$a$2;-><clinit>()V");
                        safedk_g$a$2_clinit_08d4a04df0f8e49b8938299d793f3720();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/g$a$2;-><clinit>()V");
                    }
                }

                static void safedk_g$a$2_clinit_08d4a04df0f8e49b8938299d793f3720() {
                    f2029 = 0;
                    f2030 = 1;
                    f2032 = new char[]{393, 405, 402, 400, 358, 399};
                    f2034 = true;
                    f2033 = true;
                    f2031 = 291;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v16 */
                /* JADX WARN: Type inference failed for: r0v17 */
                /* JADX WARN: Type inference failed for: r0v18 */
                /* JADX WARN: Type inference failed for: r0v19, types: [org.json.JSONObject] */
                /* JADX WARN: Type inference failed for: r0v23 */
                /* JADX WARN: Type inference failed for: r0v27 */
                /* JADX WARN: Type inference failed for: r0v29 */
                /* JADX WARN: Type inference failed for: r0v30 */
                /* JADX WARN: Type inference failed for: r1v12, types: [com.soomla.traceback.IAgent] */
                /* JADX WARN: Type inference failed for: r1v9, types: [com.soomla.traceback.integrations.applovin.g] */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    int i = f2029 + 125;
                    f2030 = i % 128;
                    if (i % 2 == 0) {
                    }
                    if (g.m1590(appLovinAd) != Advertising.AdType.REWARDED_VIDEO) {
                        switch (!g.m1598(g.this) ? '$' : (char) 27) {
                            case '$':
                                int i2 = f2030 + 117;
                                f2029 = i2 % 128;
                                ?? r0 = i2 % 2 != 0 ? 1 : 91;
                                try {
                                    switch (r0) {
                                        case 91:
                                            JSONObject jSONObjectM1600 = g.m1600(g.this, appLovinAd);
                                            jSONObjectM1600.put(m1620(null, 127, null, "\u0086\u0085\u0084\u0083\u0082\u0081").intern(), true);
                                            r0 = jSONObjectM1600;
                                            break;
                                        default:
                                            JSONObject jSONObjectM1601 = g.m1600(g.this, appLovinAd);
                                            jSONObjectM1601.put(m1620(null, 9, null, "\u0086\u0085\u0084\u0083\u0082\u0081").intern(), true);
                                            r0 = jSONObjectM1601;
                                            break;
                                    }
                                    break;
                                } catch (JSONException e) {
                                }
                                switch (g.m1605(g.this) != null ? (char) 11 : (char) 20) {
                                    case 20:
                                        break;
                                    default:
                                        g.this.getAgent().copyJSONEntries(r0, g.m1605(g.this));
                                        int i3 = f2029 + 17;
                                        f2030 = i3 % 128;
                                        if (i3 % 2 == 0) {
                                        }
                                        break;
                                }
                                g.this.sendEvent(g.this.EVENT_AD_CLICKED, r0);
                                break;
                        }
                    }
                    int i4 = f2030 + 111;
                    f2029 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                }

                /* JADX WARN: Code duplicated, block: B:8:0x0016  */
                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static String m1620(String str, int i, int[] iArr, String str2) throws UnsupportedEncodingException {
                    Object bytes;
                    char[] charArray;
                    int i2 = 0;
                    int i3 = f2029 + 87;
                    f2030 = i3 % 128;
                    if (i3 % 2 == 0) {
                        Object[] objArr = null;
                        int length = objArr.length;
                        switch (str2 != null ? 'V' : '-') {
                            case '-':
                                bytes = str2;
                                break;
                            default:
                                bytes = str2.getBytes("ISO-8859-1");
                                break;
                        }
                    } else if (str2 == null) {
                        bytes = str2;
                    } else {
                        bytes = str2.getBytes("ISO-8859-1");
                    }
                    byte[] bArr = (byte[]) bytes;
                    if (str != null) {
                        int i4 = f2029 + 29;
                        f2030 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                        charArray = str.toCharArray();
                    } else {
                        charArray = str;
                    }
                    char[] cArr = charArray;
                    char[] cArr2 = f2032;
                    int i5 = f2031;
                    if (!f2034) {
                        if (!f2033) {
                            int length2 = iArr.length;
                            char[] cArr3 = new char[length2];
                            int i6 = 0;
                            while (true) {
                                switch (i6 < length2 ? (char) 0 : (char) 1) {
                                    case 1:
                                        return new String(cArr3);
                                    default:
                                        cArr3[i6] = (char) (cArr2[iArr[(length2 - 1) - i6] - i] - i5);
                                        i6++;
                                        break;
                                }
                            }
                        } else {
                            int i7 = f2030 + 5;
                            f2029 = i7 % 128;
                            if (i7 % 2 != 0) {
                            }
                            int length3 = cArr.length;
                            char[] cArr4 = new char[length3];
                            while (i2 < length3) {
                                cArr4[i2] = (char) (cArr2[cArr[(length3 - 1) - i2] - i] - i5);
                                i2++;
                            }
                            return new String(cArr4);
                        }
                    } else {
                        int i8 = f2029 + 87;
                        f2030 = i8 % 128;
                        if (i8 % 2 == 0) {
                        }
                        int length4 = bArr.length;
                        char[] cArr5 = new char[length4];
                        while (i2 < length4) {
                            cArr5[i2] = (char) (cArr2[bArr[(length4 - 1) - i2] + i] - i5);
                            i2++;
                        }
                        return new String(cArr5);
                    }
                }
            }, true);
            if (this.f2027 != null) {
                this.f2027.adClicked(appLovinAd);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class b implements AppLovinAdVideoPlaybackListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private AppLovinAdVideoPlaybackListener f2038;

        b(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
            this.f2038 = appLovinAdVideoPlaybackListener;
        }

        public final void videoPlaybackBegan(final AppLovinAd appLovinAd) {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.b.2
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    g.m1614(g.this);
                    g.m1595(g.this, appLovinAd);
                    g.this.sendEvent(g.this.EVENT_VIDEO_STARTED, g.m1600(g.this, appLovinAd));
                }
            });
            if (this.f2038 != null) {
                this.f2038.videoPlaybackBegan(appLovinAd);
            }
        }

        public final void videoPlaybackEnded(final AppLovinAd appLovinAd, double d, final boolean z) {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.b.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    if (z) {
                        JSONObject jSONObject = new JSONObject();
                        if (g.m1605(g.this) != null) {
                            g.this.getAgent().copyJSONEntries(jSONObject, g.m1605(g.this));
                        }
                        g.this.sendEvent(g.this.EVENT_VIDEO_COMPLETED, g.m1594(g.this, appLovinAd, jSONObject));
                    }
                }
            });
            if (this.f2038 != null) {
                this.f2038.videoPlaybackEnded(appLovinAd, d, z);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class e implements AppLovinAdRewardListener {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private AppLovinAdRewardListener f2051;

        e(AppLovinAdRewardListener appLovinAdRewardListener) {
            this.f2051 = appLovinAdRewardListener;
        }

        public final void userRewardVerified(final AppLovinAd appLovinAd, final Map map) {
            g.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.e.3

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                private static boolean f2052;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                private static int f2053;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                private static int f2054;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static int f2055;

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static char[] f2056;

                /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                private static boolean f2057;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/g$e$3;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/g$e$3;-><clinit>()V");
                        safedk_g$e$3_clinit_32e8338cb97c9f0340298dbaa62a89ad();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/g$e$3;-><clinit>()V");
                    }
                }

                static void safedk_g$e$3_clinit_32e8338cb97c9f0340298dbaa62a89ad() {
                    f2054 = 0;
                    f2053 = 1;
                    f2056 = new char[]{339, 326, 344, 322, 325, 334, 336, 342, 335, 341, 346, 337, 324};
                    f2057 = true;
                    f2052 = true;
                    f2055 = 225;
                }

                /* JADX WARN: Failed to find 'out' block for switch in B:13:0x0097. Please report as an issue. */
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    int i = f2053 + 7;
                    f2054 = i % 128;
                    if (i % 2 != 0) {
                    }
                    g.m1595(g.this, appLovinAd);
                    switch (!g.m1589(g.this) ? (char) 6 : 'O') {
                        case 'O':
                            break;
                        default:
                            g.m1619(g.this);
                            JSONObject jSONObjectM1600 = g.m1600(g.this, appLovinAd);
                            try {
                                jSONObjectM1600.put(m1621(null, 127, null, "\u0085\u0081\u0084\u0083\u0082\u0081").intern(), Double.parseDouble((String) map.get(m1621(null, 127, null, "\u008a\u0089\u0088\u0087\u0086\u0084").intern())));
                                jSONObjectM1600.put(m1621(null, 127, null, "\u0082\u008c\u008b\u008a\u0081").intern(), (String) map.get(m1621(null, 127, null, "\u008b\u008d\u0089\u0082\u0081\u0081\u0088\u008d").intern()));
                                int i2 = f2054 + 59;
                                f2053 = i2 % 128;
                                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                                }
                            } catch (Exception e) {
                            }
                            g.this.sendEvent(g.this.EVENT_AD_REWARDED, jSONObjectM1600);
                            break;
                    }
                }

                /* JADX WARN: Code duplicated, block: B:39:0x0099  */
                /* JADX WARN: Switch 'out' block B:16:0x0033 for B:18:0x0037 already processed. Defaulting to fallback option. */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static java.lang.String m1621(java.lang.String r8, int r9, int[] r10, java.lang.String r11) {
                    /*
                        Method dump skipped, instruction units count: 218
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.applovin.g.e.AnonymousClass3.m1621(java.lang.String, int, int[], java.lang.String):java.lang.String");
                }
            });
            if (this.f2051 != null) {
                this.f2051.userRewardVerified(appLovinAd, map);
            }
        }

        public final void userOverQuota(AppLovinAd appLovinAd, Map map) {
            if (this.f2051 != null) {
                this.f2051.userOverQuota(appLovinAd, map);
            }
        }

        public final void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            if (this.f2051 != null) {
                this.f2051.userRewardRejected(appLovinAd, map);
            }
        }

        public final void validationRequestFailed(AppLovinAd appLovinAd, int i) {
            if (this.f2051 != null) {
                this.f2051.validationRequestFailed(appLovinAd, i);
            }
        }

        public final void userDeclinedToViewAd(AppLovinAd appLovinAd) {
            if (this.f2051 != null) {
                this.f2051.userDeclinedToViewAd(appLovinAd);
            }
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 57540, 32, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g gVar = g.this;
                getParam(0, objArr);
                g.m1611(gVar, (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 57540, 32, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.7
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1602(g.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 57540, 32, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.6
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1613(g.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 57540, 32, 1).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.9
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1601(g.this);
            }
        });
        registerForEvent(this.EVENT_ACTIVITY_CREATED, new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.15
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1616(g.this, (Activity) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 61794, 30, 33).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.13
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1597(g.this, jSONObject, (WebView) getParam(0, objArr), (AppLovinAdView) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 61794, 30, 33).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.14
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1602(g.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 61794, 30, 33).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.12
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1603(g.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1592((char) 0, 1, 0).intern()).append(m1592((char) 61794, 30, 33).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.g.11
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                g.m1596(g.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        int i = f1986 + 7;
        f1989 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1611(g gVar, Activity activity) {
        int i = f1989 + 107;
        f1986 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            gVar.f1993 = gVar.getAgent().currentTimeInMilis();
            gVar.f1999 = false;
            Field firstFieldOfType = gVar.getAgent().getFirstFieldOfType(activity, AppLovinAdView.class);
            firstFieldOfType.setAccessible(true);
            AppLovinAdView appLovinAdView = (AppLovinAdView) firstFieldOfType.get(activity);
            if (appLovinAdView != null) {
                final AdViewController adViewController = appLovinAdView.getAdViewController();
                final Field firstFieldOfType2 = gVar.getAgent().getFirstFieldOfType(adViewController, AppLovinAdDisplayListener.class);
                firstFieldOfType2.setAccessible(true);
                gVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.g.4
                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() throws Exception {
                        AppLovinAdDisplayListener appLovinAdDisplayListener = (AppLovinAdDisplayListener) firstFieldOfType2.get(adViewController);
                        if (!(appLovinAdDisplayListener instanceof c)) {
                            adViewController.setAdDisplayListener(g.this.new c(appLovinAdDisplayListener));
                        }
                    }
                });
                int i2 = f1986 + 71;
                f1989 = i2 % 128;
                if (i2 % 2 == 0) {
                }
            }
        } catch (Exception e2) {
            gVar.getAgent().sendErrorForIntegration(m1592((char) 39978, 29, 117).intern(), new StringBuilder().append(m1592((char) 0, 28, 363).intern()).append(e2.getLocalizedMessage()).toString(), m1592((char) 29592, 8, 217).intern(), e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1602(g gVar, JSONObject jSONObject) {
        AppLovinAd appLovinAd;
        AppLovinAd appLovinAd2;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        if (gVar.f1990 != null) {
            int i = f1989 + 93;
            f1986 = i % 128;
            if (i % 2 != 0) {
                appLovinAd2 = gVar.f1990;
                boolean z = gVar.f1995;
                int length = (objArr2 == true ? 1 : 0).length;
                if (z) {
                    return;
                }
            } else {
                appLovinAd2 = gVar.f1990;
                if (gVar.f1995) {
                    return;
                }
            }
            gVar.f1995 = true;
            gVar.f1997 = null;
            gVar.postOnConnectorThread(gVar.new AnonymousClass3(jSONObject, appLovinAd2));
            return;
        }
        switch (gVar.f2001 != null ? (char) 0 : (char) 25) {
            case 25:
                gVar.f1997 = jSONObject;
                break;
            default:
                int i2 = f1989 + 65;
                f1986 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 0:
                        appLovinAd = gVar.f2001;
                        if (gVar.f1995) {
                        }
                        break;
                    default:
                        appLovinAd = gVar.f2001;
                        boolean z2 = gVar.f1995;
                        int length2 = objArr.length;
                        if (z2) {
                        }
                        break;
                }
                gVar.f1995 = true;
                gVar.f1997 = null;
                gVar.postOnConnectorThread(gVar.new AnonymousClass3(jSONObject, appLovinAd));
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0042  */
    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1613(g gVar, JSONObject jSONObject) {
        int i;
        int i2 = f1989 + 113;
        f1986 = i2 % 128;
        if (i2 % 2 == 0) {
            gVar.f1999 = true;
            switch (gVar.m1604(jSONObject.optString(gVar.EVENT_KEY_CLICK_URL)) ? '*' : (char) 20) {
                case '*':
                    LogUtils.LogDebug(m1592((char) 39978, 29, 117).intern(), m1592((char) 0, 10, 489).intern());
                    if (gVar.f1996 != null) {
                        gVar.getAgent().copyJSONEntries(jSONObject, gVar.f1996);
                        i = f1986 + 59;
                        f1989 = i % 128;
                        if (i % 2 == 0) {
                        }
                    }
                    gVar.sendEvent(gVar.EVENT_AD_CLICKED, gVar.m1607(gVar.f1990, jSONObject));
                    break;
            }
        } else {
            gVar.f1999 = false;
            switch (gVar.m1604(jSONObject.optString(gVar.EVENT_KEY_CLICK_URL)) ? '^' : 'T') {
                case 'T':
                    break;
                default:
                    LogUtils.LogDebug(m1592((char) 39978, 29, 117).intern(), m1592((char) 0, 10, 489).intern());
                    if (gVar.f1996 != null) {
                        gVar.getAgent().copyJSONEntries(jSONObject, gVar.f1996);
                        i = f1986 + 59;
                        f1989 = i % 128;
                        if (i % 2 == 0) {
                        }
                    }
                    gVar.sendEvent(gVar.EVENT_AD_CLICKED, gVar.m1607(gVar.f1990, jSONObject));
                    break;
            }
        }
        int i3 = f1986 + 81;
        f1989 = i3 % 128;
        if (i3 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1601(g gVar) {
        Object[] objArr = null;
        if (gVar.f1990 != null) {
            int i = f1986 + 105;
            f1989 = i % 128;
            switch (i % 2 == 0 ? (char) 19 : ',') {
                case ',':
                    gVar.m1617(gVar.f1990);
                    break;
                default:
                    gVar.m1617(gVar.f1990);
                    int i2 = 77 / 0;
                    break;
            }
        }
        gVar.f1998 = false;
        gVar.f1995 = false;
        gVar.f1997 = null;
        int i3 = f1989 + 7;
        f1986 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0093. Please report as an issue. */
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
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1616(com.soomla.traceback.integrations.applovin.g r11, android.app.Activity r12) {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.applovin.g.m1616(com.soomla.traceback.integrations.applovin.g, android.app.Activity):void");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1597(g gVar, JSONObject jSONObject, WebView webView, AppLovinAdView appLovinAdView) {
        JSONObject jSONObject2;
        AppLovinAd appLovinAd;
        Object obj = null;
        gVar.f2001 = gVar.m1609(webView);
        gVar.m1608(gVar.f2001);
        switch (!gVar.f1998 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                if (gVar.f2001 != null) {
                    int i = f1989 + 67;
                    f1986 = i % 128;
                    if (i % 2 != 0) {
                    }
                    if (gVar.f2001.getAdIdNumber() != -1) {
                        LogUtils.LogDebug(m1592((char) 39978, 29, 117).intern(), m1592((char) 0, 19, IronSourceError.ERROR_CODE_INIT_FAILED).intern());
                        gVar.f2000 = true;
                        gVar.f1992 = gVar.m1610(gVar.m1591(appLovinAdView));
                        gVar.f1996 = null;
                        String str = gVar.EVENT_AD_DISPLAYED;
                        AppLovinAd appLovinAdM1609 = gVar.m1609(webView);
                        switch (appLovinAdM1609 != null ? 'P' : 'I') {
                            case 'P':
                                int i2 = f1989 + 101;
                                f1986 = i2 % 128;
                                switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                                    case 1:
                                        gVar.sendEvent(str, gVar.m1607(appLovinAdM1609, jSONObject));
                                        break;
                                    default:
                                        gVar.sendEvent(str, gVar.m1607(appLovinAdM1609, jSONObject));
                                        super.hashCode();
                                        break;
                                }
                                break;
                        }
                        switch (gVar.f1997 != null ? (char) 23 : 'T') {
                            case 'T':
                                break;
                            default:
                                int i3 = f1989 + 51;
                                f1986 = i3 % 128;
                                if (i3 % 2 != 0) {
                                    jSONObject2 = gVar.f1997;
                                    appLovinAd = gVar.f2001;
                                    int i4 = 81 / 0;
                                    if (gVar.f1995) {
                                    }
                                } else {
                                    jSONObject2 = gVar.f1997;
                                    appLovinAd = gVar.f2001;
                                    if (gVar.f1995) {
                                    }
                                }
                                gVar.f1995 = true;
                                gVar.f1997 = null;
                                gVar.postOnConnectorThread(gVar.new AnonymousClass3(jSONObject2, appLovinAd));
                                break;
                        }
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1603(g gVar, JSONObject jSONObject, WebView webView) {
        if (gVar.f2000) {
            gVar.f1999 = true;
            if (gVar.m1604(jSONObject.optString(gVar.EVENT_KEY_CLICK_URL))) {
                int i = f1986 + 75;
                f1989 = i % 128;
                if (i % 2 == 0) {
                }
                LogUtils.LogDebug(m1592((char) 39978, 29, 117).intern(), m1592((char) 0, 17, IronSourceError.ERROR_NON_EXISTENT_INSTANCE).intern());
                if (gVar.f1996 != null) {
                    int i2 = f1989 + 63;
                    f1986 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            gVar.getAgent().copyJSONEntries(jSONObject, gVar.f1996);
                            int i3 = 71 / 0;
                            break;
                        default:
                            gVar.getAgent().copyJSONEntries(jSONObject, gVar.f1996);
                            break;
                    }
                }
                String str = gVar.EVENT_AD_CLICKED;
                AppLovinAd appLovinAdM1609 = gVar.m1609(webView);
                switch (appLovinAdM1609 != null ? (char) 21 : '3') {
                    case '3':
                        break;
                    default:
                        gVar.sendEvent(str, gVar.m1607(appLovinAdM1609, jSONObject));
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1596(g gVar, JSONObject jSONObject, WebView webView) {
        Object obj = null;
        switch (gVar.f2000 ? (char) 20 : (char) 17) {
            case 17:
                break;
            default:
                LogUtils.LogDebug(m1592((char) 39978, 29, 117).intern(), m1592((char) 0, 16, 544).intern());
                gVar.f2000 = false;
                switch (gVar.f1996 != null ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        int i = f1986 + 73;
                        f1989 = i % 128;
                        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                            case 1:
                                gVar.getAgent().copyJSONEntries(jSONObject, gVar.f1996);
                                break;
                            default:
                                gVar.getAgent().copyJSONEntries(jSONObject, gVar.f1996);
                                super.hashCode();
                                break;
                        }
                        break;
                }
                String str = gVar.EVENT_AD_CLOSED;
                AppLovinAd appLovinAdM1609 = gVar.m1609(webView);
                if (appLovinAdM1609 != null) {
                    int i2 = f1989 + 25;
                    f1986 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    gVar.sendEvent(str, gVar.m1607(appLovinAdM1609, jSONObject));
                }
                gVar.f1992 = null;
                gVar.f1995 = false;
                gVar.f1997 = null;
                gVar.f2001 = null;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1595(g gVar, AppLovinAd appLovinAd) {
        gVar.f1990 = appLovinAd;
        gVar.m1608(appLovinAd);
        if (gVar.f1993 > 0) {
            LogUtils.LogDebug(m1592((char) 39978, 29, 117).intern(), m1592((char) 0, 12, 391).intern());
            JSONObject jSONObjectM1607 = gVar.m1607(appLovinAd, new JSONObject());
            try {
                jSONObjectM1607.put(gVar.EVENT_KEY_TIMESTAMP, gVar.f1993);
            } catch (JSONException e2) {
            }
            gVar.f1996 = null;
            gVar.sendEvent(gVar.EVENT_AD_DISPLAYED, jSONObjectM1607);
            gVar.f1993 = 0L;
            switch (gVar.f1997 != null ? (char) 14 : '>') {
                case '>':
                    break;
                default:
                    JSONObject jSONObject = gVar.f1997;
                    if (!gVar.f1995) {
                        gVar.f1995 = true;
                        gVar.f1997 = null;
                        gVar.postOnConnectorThread(gVar.new AnonymousClass3(jSONObject, appLovinAd));
                        int i = f1989 + 95;
                        f1986 = i % 128;
                        if (i % 2 != 0) {
                        }
                    }
                    break;
            }
        }
        int i2 = f1986 + 85;
        f1989 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1600(g gVar, AppLovinAd appLovinAd) {
        JSONObject jSONObjectM1607 = gVar.m1607(appLovinAd, new JSONObject());
        int i = f1989 + 85;
        f1986 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object obj = null;
                super.hashCode();
            case 0:
                return jSONObjectM1607;
        }
    }

    /* JADX WARN: Switch 'out' block B:8:0x0015 for B:10:0x0018 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1592(char c2, int i, int i2) {
        char[] cArr;
        int i3 = f1989 + 17;
        f1986 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                cArr = new char[i];
                break;
            default:
                cArr = new char[i];
                break;
        }
        int i4 = 0;
        while (true) {
            switch (i4 < i ? (char) 0 : (char) 1) {
                case 0:
                    int i5 = f1986 + 59;
                    f1989 = i5 % 128;
                    switch (i5 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            cArr[i4] = (char) ((((long) f1988[i2 + i4]) ^ (((long) i4) * f1987)) ^ ((long) c2));
                            i4++;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f1988[i2 * i4]) + (((long) i4) - f1987)) / ((long) c2));
                            i4 += 66;
                            break;
                    }
                    break;
            }
            return new String(cArr);
        }
    }
}
