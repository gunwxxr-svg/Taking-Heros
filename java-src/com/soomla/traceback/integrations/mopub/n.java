package com.soomla.traceback.integrations.mopub;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.LocalBroadcastManager;
import android.text.TextUtils;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mopub.common.AdReport;
import com.mopub.mobileads.BaseHtmlWebView;
import com.mopub.mobileads.MraidActivity;
import com.mopub.mobileads.MraidVideoPlayerActivity;
import com.mopub.mobileads.VastTracker;
import com.mopub.mobileads.VastVideoConfig;
import com.mopub.mraid.MraidBridge;
import com.mopub.mraid.MraidController;
import com.mopub.mraid.TBMraidBridge;
import com.mopub.network.AdResponse;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaNetworkBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.CallbackSafeRunnable;
import com.soomla.traceback.JsCallback;
import com.soomla.traceback.JsonResultListener;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.SoomlaConnector;
import com.soomla.traceback.WebViewClientWrapper;
import com.tonyodev.fetch.FetchService;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
abstract class n extends h {

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static char[] f2345;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static int f2346;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static long f2347;

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    private static int f2348;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private BroadcastReceiver f2349;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Context f2350;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private String f2351;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject f2352;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private JSONObject f2353;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private JSONObject f2354;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject f2355;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String f2356;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private boolean f2357;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private JSONObject f2358;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f2359;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/n;-><clinit>()V");
            safedk_n_clinit_cb064720afe43d72f2171d114af51c19();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/n;-><clinit>()V");
        }
    }

    public static boolean safedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a(BaseHtmlWebView p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/BaseHtmlWebView;->wasClicked()Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/BaseHtmlWebView;->wasClicked()Z");
        boolean zWasClicked = p0.wasClicked();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/BaseHtmlWebView;->wasClicked()Z");
        return zWasClicked;
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    /* JADX INFO: renamed from: safedk_TBMraidBridge_ॱ_ffa0698555a56fd75a336bf6f56babd8, reason: contains not printable characters */
    public static boolean m1814safedk_TBMraidBridge__ffa0698555a56fd75a336bf6f56babd8(MraidBridge p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mraid/TBMraidBridge;->ॱ(Lcom/mopub/mraid/MraidBridge;)Z");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mraid/TBMraidBridge;->ॱ(Lcom/mopub/mraid/MraidBridge;)Z");
        boolean zM572 = TBMraidBridge.m572(p0);
        startTimeStats.stopMeasure("Lcom/mopub/mraid/TBMraidBridge;->ॱ(Lcom/mopub/mraid/MraidBridge;)Z");
        return zM572;
    }

    public static String safedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f(VastVideoConfig p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/VastVideoConfig;->getClickThroughUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoConfig;->getClickThroughUrl()Ljava/lang/String;");
        String clickThroughUrl = p0.getClickThroughUrl();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoConfig;->getClickThroughUrl()Ljava/lang/String;");
        return clickThroughUrl;
    }

    public static String safedk_VastVideoConfig_getDspCreativeId_da8739f63301f38fb93e8a9e791124f1(VastVideoConfig p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/VastVideoConfig;->getDspCreativeId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoConfig;->getDspCreativeId()Ljava/lang/String;");
        String dspCreativeId = p0.getDspCreativeId();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoConfig;->getDspCreativeId()Ljava/lang/String;");
        return dspCreativeId;
    }

    public static List safedk_VastVideoConfig_getImpressionTrackers_b386596d47683f7ca72d0a1119a885e2(VastVideoConfig p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/VastVideoConfig;->getImpressionTrackers()Ljava/util/List;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (List) DexBridge.generateEmptyObject("Ljava/util/List;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoConfig;->getImpressionTrackers()Ljava/util/List;");
        List<VastTracker> impressionTrackers = p0.getImpressionTrackers();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoConfig;->getImpressionTrackers()Ljava/util/List;");
        return impressionTrackers;
    }

    public static String safedk_VastVideoConfig_getNetworkMediaFileUrl_54fcc040ddc142b194bae2ca46233a76(VastVideoConfig p0) {
        Logger.d("MoPub|SafeDK: Call> Lcom/mopub/mobileads/VastVideoConfig;->getNetworkMediaFileUrl()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mopub")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/mobileads/VastVideoConfig;->getNetworkMediaFileUrl()Ljava/lang/String;");
        String networkMediaFileUrl = p0.getNetworkMediaFileUrl();
        startTimeStats.stopMeasure("Lcom/mopub/mobileads/VastVideoConfig;->getNetworkMediaFileUrl()Ljava/lang/String;");
        return networkMediaFileUrl;
    }

    static void safedk_n_clinit_cb064720afe43d72f2171d114af51c19() {
        f2346 = 0;
        f2348 = 1;
        f2347 = 205432701139724614L;
        char[] cArr = new char[643];
        ByteBuffer.wrap("øõQ®ªZ\u0003/]ô¶±\u000fSX\u0000²Ãá\u0092HØ³\u0010\u001a\rD\u0084¯À\u0016%An«£\u0012©},§\u0090\u000eÍy\u0016 J\n\u0085u¿Ü>\u0007sq·Øì\u0003=m\u0086ÔÏ?\bfSÐ\u0084;òb5Í17¦\u009eçÉX3\u0094\u009aÖ\u0000m©4Ríû»¥|Nd÷\u008b ÅJSó\u001a\u009cÓFqï-\u0000m©4Ríû»¥|Nd÷\u008b ÅJEó\u0005\u009cÙFaï=\u0098ýA ëu\u0094\r=Åæ\u0080\u0090]9\u000bâÛ8ä\u0091½jdÃ2\u009dõvíÏ\u0002\u0098LrÊË\u009a¤A~Ä×³ ny8Óý¬\u009d\u0005NÞ\u0011¨Ò\u0001\u009eÚY´Ý\r±æv¿/\tðâ\u0099»U\u0014\u000eîØG\u0080q\u009fØÛ#\u000e\u008aUÔ\u0088?\u0096\u0086yÑ7;¤\u0082íí 7\u0099\u009eÉé\u00140j\u009a\u0087åóL0&#\u008fgt²Ýé\u00834h*ÑÅ\u0086\u008bl\u0018ÕYº\u009b` ÉJ¾¯gûÍ0î}G\u0004¼Ý\u0015\u008bKL<¢\u0095øn2Çn\u0099¥rîËu\u009cVv®Ï× 8z\u0091Óð¤\u0011}Q×\u008e¨ã\u0001$Úi¬ª\u0005ýÞ&°\u0094\t×â-»N\r\u009eæç¿<\u0010qê Cù\u0014sî\u0096GÎ\u0018\u0006\u008e\u009e'ïÜ%uf+±À¥y\u0018.TÄ\u009f}Ù\u0012\u000eÈ·aô\u0016uÏle\u00ad\u001aÒ³\u001eh\\\u001eÉ·Ål\u0017\u0002°»üPk\t`¿¨TÉ\r\u0006¢WXÏñÖ¦~\\¿õáª Cfù²®\u0085GQ\u0000M©)RÜû§¥z\u0000E©4Rþû½¥jN~÷× \u008fJ^ó\u0012\u009cÕFlï/\u0098®A¢ës\u0094\u0004=Ãæ\u0083\u0090\u00129\u001bâÑ\u008ci5:Þü\u0087³1hÚ\u0007\u0083Ì,ÎÖQ\u007f\f(¥Òh{8àrI\u0003²É\u001b\u008aE]®I\u0017ô@¸ªs\u00135|â¦[\u000f\u0018x\u0099¡\u0082\u000bIt\u0005Ýô\u0006«pjÙ=\u0002ýl\u0013Õ\u001b>Õg\u008eÑF:ucÒÌ«6b\u009f$È\u00932p\u009b\u0018ÄÑ-\u0086\u0097_À:)é\u0092¾ü;%k\u0000m©6RÍû¶¥LN'÷Ô \u008f\u0000v©/Rèû·¥wN\u0001÷Ò \u0083JUó\u0001\u009cãFaï$\u0098ïA§ëi\u0094?=Èæ\u008d\u0090_9\u001d\u0000E©4Rþû½¥jN~÷Ã \u008fJDó\u0002\u009cÕFlï/\u0098®A¡ëh\u0094\f=\u0086æ\u008a\u0090@9\u0017âÓ\u008c$5\u001cÞñ\u0087¥1hÚ6\u0083Ú,\u008fÖW\u007f\u0011(¥Òt{v$²\u0000a©\"Rùû¼¥qN*÷û \u0083JTùeP&«ï\u0002¤\\s·/\u000eÐY±³@\n\u000beÈ¿c\u0000h©2Røû¢¥\"Nq÷\u008b \u0087J@ó\u000e\u009c\u0092Foï'\u0098þA¡ëx\u0094N=Åæ\u0083\u0090_\u0000h©2Røû¢¥kNd÷\u008b ÅJ]ó\u0006\u009cÄF,ï%\u0098áA¤ëo\u0094\u0002=\u0088æ\u008f\u0090]9\u0015ªô\u0003¯øQQ8\u000fñä\u0084]O\n\u0016àÈY\u009b6LìíE´2^ë)\u0000m©6RÚû»¥|N;÷Ë ¿JBó\u001aýiT2¯Á\u0006»Xl³\u000e\nÒ]\u0085·G\u0000v©/Rèû·¥wN\u0001÷Ñ \u0098J\\[³òÂ\t\b Kþ\u009c\u0015\u0088¬5ûy\u0011²¨ôÇ#\u001d\u009a´ÙÃX\u001aC°\u0088ÏÄf5½jË«bü¹<×ÒnÚ\u0085\u0014ÜOj\u0087\u0081´Ø\u0013wj\u008d£$åsR\u0089¦ Ó\u007f\u0000\u0096K,\u0087{Â\u00920)gG¹\u009eï5FC¿\u009aÛ1\u0016HEæ =ùT.ã}9ôP¨rQÛ\u0015 Î\u0089²×O<\u001b\u0085æÒ\u00918c\u0081$îã4U\u009d\nêÑ3\u008d\u0099Bæ\u0012Oñ\u0094®âe\u0000v©'Rÿû¦¥GN(÷Í \u008eJUó\u0019\u009cãFaï'\u0098àA²ës\u0094\u0007\u0000n©'Røû»¥nN;÷û \u009cJQó\u0005\u009cÈF]ï>\u0098çA°ë\u007f\u0094\u000f=ùæ\u008f\u0090]9\u0016âØ\u008cm5-\u0000m©6Rôûü¥uN1÷Ô \u009fJRóX\u009cßFmï%à\u008eI¸²v\u001b*E ®ú\u0017\u0000@Jª\u0093\u0013\u0099|V¦ý\u000f·x3¡t\u000b²t\u009eÝ\u001b\u0006Sp\u0092ÙÝ\u0002\flúÕù>/gkÑã:éc&Ì\u001c6Ã\u009f÷È;2ÿ\u009b²Äh".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 643);
        f2345 = cArr;
    }

    /* JADX INFO: renamed from: ˊ */
    abstract void mo1768(Activity activity, Runnable runnable);

    /* JADX INFO: renamed from: ˋ */
    abstract Advertising.AdType mo1769();

    /* JADX INFO: renamed from: ˋ */
    abstract boolean mo1770(Activity activity);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static /* synthetic */ String m1815(n nVar) {
        String str;
        Object obj = null;
        Object[] objArr = 0;
        int i = f2348 + 61;
        f2346 = i % 128;
        switch (i % 2 != 0 ? ' ' : ']') {
            case ']':
                str = nVar.f2351;
                break;
            default:
                str = nVar.f2351;
                int length = (objArr == true ? 1 : 0).length;
                break;
        }
        int i2 = f2348 + 85;
        f2346 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                super.hashCode();
            case 1:
                return str;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1816(n nVar, JSONObject jSONObject) {
        int i = f2346 + 119;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        nVar.f2358 = jSONObject;
        int i2 = f2346 + 15;
        f2348 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 7 / 0;
            default:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1817(n nVar) {
        JSONObject jSONObject;
        int i = f2348 + 65;
        f2346 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                jSONObject = nVar.f2352;
                break;
            default:
                jSONObject = nVar.f2352;
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f2346 + 73;
        f2348 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static /* synthetic */ boolean m1818(n nVar) {
        int i = f2348 + 125;
        f2346 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                nVar.f2359 = true;
                return true;
            default:
                nVar.f2359 = true;
                return true;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1819(n nVar) {
        int i = f2346 + 33;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObject = nVar.f2355;
        int i2 = f2346 + 1;
        f2348 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1820(n nVar, JSONObject jSONObject) {
        int i = f2346 + 115;
        f2348 = i % 128;
        switch (i % 2 == 0 ? '#' : 'U') {
            case '#':
                nVar.f2353 = jSONObject;
                Object obj = null;
                super.hashCode();
                return jSONObject;
            default:
                nVar.f2353 = jSONObject;
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1822(n nVar, JSONObject jSONObject) {
        int i = f2348 + 25;
        f2346 = i % 128;
        if (i % 2 != 0) {
        }
        nVar.m1835(jSONObject);
        int i2 = f2346 + 49;
        f2348 = i2 % 128;
        switch (i2 % 2 == 0 ? 'N' : 'Z') {
            case 'Z':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ boolean m1823(n nVar) {
        int i = f2346 + 61;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        nVar.f2357 = true;
        int i2 = f2348 + 115;
        f2346 = i2 % 128;
        switch (i2 % 2 != 0 ? 'Q' : '5') {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case '5':
                return true;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1825(n nVar) {
        int i = f2346 + 73;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObject = nVar.f2358;
        int i2 = f2348 + 99;
        f2346 = i2 % 128;
        switch (i2 % 2 != 0 ? 'C' : '$') {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case '$':
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1826(n nVar, JSONObject jSONObject) {
        int i = f2346 + 1;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        nVar.f2355 = jSONObject;
        int i2 = f2348 + 51;
        f2346 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1829(n nVar) {
        int i = f2346 + 109;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObject = nVar.f2353;
        int i2 = f2346 + 43;
        f2348 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1830(n nVar, JSONObject jSONObject) {
        int i = f2348 + 27;
        f2346 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                nVar.f2352 = jSONObject;
                break;
            default:
                nVar.f2352 = jSONObject;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f2348 + 69;
        f2346 = i2 % 128;
        switch (i2 % 2 != 0 ? '6' : (char) 1) {
            case '6':
                int i3 = 90 / 0;
            default:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ String m1832(n nVar) {
        int i = f2346 + 91;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        String str = nVar.f2356;
        int i2 = f2348 + 53;
        f2346 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                int i3 = 21 / 0;
            case 0:
                return str;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ String m1833(n nVar, String str) {
        int i = f2346 + 79;
        f2348 = i % 128;
        switch (i % 2 == 0 ? 'C' : (char) 18) {
            case 18:
                nVar.f2356 = str;
                return str;
            default:
                nVar.f2356 = str;
                Object obj = null;
                super.hashCode();
                return str;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1834(n nVar, JSONObject jSONObject) {
        int i = f2346 + 23;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        nVar.f2354 = jSONObject;
        int i2 = f2348 + 51;
        f2346 = i2 % 128;
        switch (i2 % 2 != 0 ? 'L' : (char) 30) {
            case 'L':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m1836(n nVar) {
        boolean z;
        int i = f2346 + 103;
        f2348 = i % 128;
        switch (i % 2 == 0 ? '*' : (char) 5) {
            case 5:
                z = nVar.f2359;
                break;
            default:
                z = nVar.f2359;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f2348 + 91;
        f2346 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return z;
    }

    n(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m1837(final JSONObject jSONObject, Activity activity) {
        this.f2358 = null;
        this.f2359 = false;
        this.f2357 = false;
        this.f2354 = null;
        this.f2355 = null;
        mo1768(activity, new SafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.n.4
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                if (n.m1825(n.this) != null) {
                    n.this.getAgent().copyJSONEntries(n.m1825(n.this), jSONObject, true);
                }
                n.m1830(n.this, n.this.getAgent().copyJSONObject(jSONObject, true));
                n.this.getAgent().copyJSONEntries(jSONObject, n.m1829(n.this));
                n.this.sendEvent(n.this.EVENT_AD_DISPLAYED, n.this.m1775(jSONObject, n.this.mo1769(), n.m1832(n.this), n.m1819(n.this)));
                n.m1823(n.this);
                if (n.m1825(n.this) != null && !n.m1836(n.this)) {
                    n.m1818(n.this);
                    n.this.sendEvent(n.this.EVENT_IMP_EXTRA, n.this.m1775(n.this.getAgent().copyJSONObject(n.m1825(n.this)), n.this.mo1769(), n.m1832(n.this), n.m1819(n.this)));
                }
            }
        });
        int i = f2346 + 113;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1844(JSONObject jSONObject, final WebView webView) {
        int i = f2346 + 41;
        f2348 = i % 128;
        if (i % 2 == 0) {
        }
        switch (!m1838(jSONObject) ? 'K' : 'V') {
            case 'K':
                int i2 = f2348 + 79;
                f2346 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                switch (this.f2354 != null ? (char) 0 : (char) 1) {
                    case 0:
                        final String strOptString = this.f2354.optString(m1824((char) 63640, 9, 0).intern());
                        if (!TextUtils.isEmpty(strOptString)) {
                            postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.n.3

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private static int f2370;

                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private static int f2371;

                                /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                                private static int f2372;

                                static {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/n$3;-><clinit>()V");
                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/n$3;-><clinit>()V");
                                        safedk_n$3_clinit_12ef5a8bf78d166f83bb8ce458a9963e();
                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/n$3;-><clinit>()V");
                                    }
                                }

                                static void safedk_n$3_clinit_12ef5a8bf78d166f83bb8ce458a9963e() {
                                    f2371 = 0;
                                    f2372 = 1;
                                    f2370 = 176;
                                }

                                @Override // com.soomla.traceback.i.w
                                public final void safeRun() {
                                    SoomlaNetworkBridge.webviewLoadUrl(webView, new StringBuilder().append(m1847("\uffff\u0011ￗ\u0011\r\u0006\u000f\u0000\u0010\ufffe\u0013\ufffe\u0007ￄￅ\u0011\u000b\u0002\u0013￢\n\f\u0011\u0010\u0012￠\ufffe\u000f\u0011\u0015￢\r\n￦\u0001\u000b\u0002\ufff0", 275, 13, 38, true).intern()).append(strOptString).append(m1847("\ufffb\r\ufff9", 222, 2, 3, false).intern()).toString());
                                    int i3 = f2371 + 5;
                                    f2372 = i3 % 128;
                                    switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                                        case 1:
                                            break;
                                        default:
                                            Object[] objArr = null;
                                            int length = objArr.length;
                                            break;
                                    }
                                }

                                /* JADX WARN: Code duplicated, block: B:11:0x0020  */
                                /* JADX WARN: Code duplicated, block: B:17:0x0044  */
                                /* JADX WARN: Code duplicated, block: B:8:0x0018  */
                                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                    */
                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private static java.lang.String m1847(java.lang.String r7, int r8, int r9, int r10, boolean r11) {
                                    /*
                                        r3 = 1
                                        r2 = 0
                                        int r0 = com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2371
                                        int r0 = r0 + 75
                                        int r1 = r0 % 128
                                        com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2372 = r1
                                        int r0 = r0 % 2
                                        if (r0 != 0) goto L3d
                                        r0 = 58
                                        int r0 = r0 / 0
                                        if (r7 == 0) goto L95
                                        r0 = 7
                                    L15:
                                        switch(r0) {
                                            case 7: goto L44;
                                            default: goto L18;
                                        }
                                    L18:
                                        r0 = r7
                                    L19:
                                        char[] r0 = (char[]) r0
                                        char[] r1 = new char[r10]
                                        r4 = r2
                                    L1e:
                                        if (r4 >= r10) goto L4a
                                        char r5 = r0[r4]
                                        int r5 = r5 + r8
                                        char r5 = (char) r5
                                        r1[r4] = r5
                                        char r5 = r1[r4]
                                        int r6 = com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2370
                                        int r5 = r5 - r6
                                        char r5 = (char) r5
                                        r1[r4] = r5
                                        int r4 = r4 + 1
                                        int r5 = com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2372
                                        int r5 = r5 + 111
                                        int r6 = r5 % 128
                                        com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2371 = r6
                                        int r5 = r5 % 2
                                        if (r5 == 0) goto L1e
                                        goto L1e
                                    L3d:
                                        if (r7 == 0) goto L9b
                                        r0 = 50
                                    L41:
                                        switch(r0) {
                                            case 31: goto L18;
                                            default: goto L44;
                                        }
                                    L44:
                                        char[] r7 = r7.toCharArray()
                                        r0 = r7
                                        goto L19
                                    L4a:
                                        if (r9 <= 0) goto L5b
                                        char[] r0 = new char[r10]
                                        java.lang.System.arraycopy(r1, r2, r0, r2, r10)
                                        int r4 = r10 - r9
                                        java.lang.System.arraycopy(r0, r2, r1, r4, r9)
                                        int r4 = r10 - r9
                                        java.lang.System.arraycopy(r0, r9, r1, r2, r4)
                                    L5b:
                                        if (r11 == 0) goto L8a
                                        int r0 = com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2371
                                        int r0 = r0 + 117
                                        int r4 = r0 % 128
                                        com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2372 = r4
                                        int r0 = r0 % 2
                                        if (r0 != 0) goto L98
                                        r0 = 71
                                    L6b:
                                        switch(r0) {
                                            case 86: goto L92;
                                            default: goto L6e;
                                        }
                                    L6e:
                                        char[] r0 = new char[r10]
                                        r2 = r3
                                    L71:
                                        if (r2 >= r10) goto L8b
                                        int r3 = com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2371
                                        int r3 = r3 + 21
                                        int r4 = r3 % 128
                                        com.soomla.traceback.integrations.mopub.n.AnonymousClass3.f2372 = r4
                                        int r3 = r3 % 2
                                        if (r3 != 0) goto L7f
                                    L7f:
                                        int r3 = r10 - r2
                                        int r3 = r3 + (-1)
                                        char r3 = r1[r3]
                                        r0[r2] = r3
                                        int r2 = r2 + 1
                                        goto L71
                                    L8a:
                                        r0 = r1
                                    L8b:
                                        java.lang.String r1 = new java.lang.String
                                        r1.<init>(r0)
                                        return r1
                                    L92:
                                        char[] r0 = new char[r10]
                                        goto L71
                                    L95:
                                        r0 = r3
                                        goto L15
                                    L98:
                                        r0 = 86
                                        goto L6b
                                    L9b:
                                        r0 = 31
                                        goto L41
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.n.AnonymousClass3.m1847(java.lang.String, int, int, int, boolean):java.lang.String");
                                }
                            });
                        }
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m1838(JSONObject jSONObject) {
        int i;
        char c;
        Object obj = null;
        if (!jSONObject.has(this.EVENT_KEY_SOURCE_URL)) {
            switch (!jSONObject.has(this.EVENT_KEY_FINAL_URL) ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i2 = f2346 + 9;
                    f2348 = i2 % 128;
                    if (i2 % 2 == 0) {
                        boolean zHas = jSONObject.has(this.EVENT_KEY_DESTINATION_URL);
                        super.hashCode();
                        if (!zHas) {
                            if (jSONObject.has(this.EVENT_KEY_ADVERTISER_ID)) {
                                c = 1;
                            } else {
                                c = 0;
                            }
                            switch (c) {
                                case 1:
                                    if (!jSONObject.has(this.EVENT_KEY_EMPTY)) {
                                        return false;
                                    }
                            }
                        }
                        break;
                    } else {
                        switch (!jSONObject.has(this.EVENT_KEY_DESTINATION_URL) ? (char) 0 : (char) 1) {
                            case 1:
                                break;
                            default:
                                if (jSONObject.has(this.EVENT_KEY_ADVERTISER_ID)) {
                                    c = 0;
                                } else {
                                    c = 1;
                                }
                                switch (c) {
                                    case 1:
                                        if (!jSONObject.has(this.EVENT_KEY_EMPTY)) {
                                            return false;
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                    break;
            }
        }
        this.f2358 = getAgent().copyJSONObject(jSONObject, true);
        if (!this.f2359) {
            int i3 = f2348 + 125;
            f2346 = i3 % 128;
            switch (i3 % 2 != 0 ? '#' : 'G') {
                case '#':
                    boolean z = this.f2357;
                    super.hashCode();
                    if (z) {
                        i = f2346 + 79;
                        f2348 = i % 128;
                        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                            case 0:
                                this.f2359 = true;
                                sendEvent(this.EVENT_IMP_EXTRA, m1775(jSONObject, mo1769(), this.f2356, this.f2355));
                                break;
                            default:
                                this.f2359 = true;
                                sendEvent(this.EVENT_IMP_EXTRA, m1775(jSONObject, mo1769(), this.f2356, this.f2355));
                                break;
                        }
                    }
                    break;
                default:
                    if (this.f2357) {
                        i = f2346 + 79;
                        f2348 = i % 128;
                        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                            case 0:
                                this.f2359 = true;
                                sendEvent(this.EVENT_IMP_EXTRA, m1775(jSONObject, mo1769(), this.f2356, this.f2355));
                                break;
                            default:
                                this.f2359 = true;
                                sendEvent(this.EVENT_IMP_EXTRA, m1775(jSONObject, mo1769(), this.f2356, this.f2355));
                                break;
                        }
                    }
                    break;
            }
        }
        int i4 = f2346 + 43;
        f2348 = i4 % 128;
        if (i4 % 2 == 0) {
        }
        return true;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1840(Context context) {
        this.f2350 = context;
        IntentFilter intentFilter = new IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, m1824((char) 57841, 35, 9).intern());
        this.f2349 = new AnonymousClass1(this);
        LocalBroadcastManager.getInstance(this.f2350).registerReceiver(this.f2349, intentFilter);
        int i = f2348 + 43;
        f2346 = i % 128;
        switch (i % 2 != 0 ? (char) 31 : 'A') {
            case 'A':
                break;
            default:
                int i2 = 43 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.mopub.n$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass1 extends BroadcastReceiver {

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final /* synthetic */ n f2360;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(n nVar) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/n$1;-><init>(Lcom/soomla/traceback/integrations/mopub/n;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(nVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/n$1;-><init>(Lcom/soomla/traceback/integrations/mopub/n;)V");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/n$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/n$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_n$1_onReceive_c812478aa86e4c241ca40653c7e9a565(context, intent);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/n$1;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass1(n p1, StartTimeStats p2) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/n$1;-><init>(Lcom/soomla/traceback/integrations/mopub/n;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/integrations/mopub/n$1;-><init>(Lcom/soomla/traceback/integrations/mopub/n;)V")) {
                this.f2360 = p1;
            } else {
                this.f2360 = p1;
            }
        }

        public void safedk_n$1_onReceive_c812478aa86e4c241ca40653c7e9a565(Context p0, Intent p1) {
            this.f2360.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.mopub.n.1.1

                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static long f2361;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static int f2362;

                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static int f2363;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/n$1$1;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/n$1$1;-><clinit>()V");
                        safedk_n$1$1_clinit_e8934273d89313b69d0629e0d11d0115();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/n$1$1;-><clinit>()V");
                    }
                }

                static void safedk_n$1$1_clinit_e8934273d89313b69d0629e0d11d0115() {
                    f2363 = 0;
                    f2362 = 1;
                    f2361 = -5840211852631582374L;
                }

                /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0040. Please report as an issue. */
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    int i = f2362 + 35;
                    f2363 = i % 128;
                    if (i % 2 != 0) {
                    }
                    JSONObject jSONObjectCopyJSONObject = AnonymousClass1.this.f2360.getAgent().copyJSONObject(n.m1817(AnonymousClass1.this.f2360));
                    try {
                        jSONObjectCopyJSONObject.put(AnonymousClass1.this.f2360.EVENT_KEY_CLICK_URL, n.m1815(AnonymousClass1.this.f2360));
                        int i2 = f2362 + 33;
                        f2363 = i2 % 128;
                        switch (i2 % 2 != 0 ? 'W' : '0') {
                        }
                    } catch (JSONException e) {
                        LogUtils.LogError(m1845("뼯䏊熗\ued3f‾쒠滱\ufff2̟ꘚ큸\uf5b2墚䞢箨↬㔴૽柯炎徊쪨컽辪南\uf35a鍵褟꺊봘쩎ꙿၚ\u200e쭏䙴", "奚䛞晃껳", (char) 0, "\udbcc榅嚻ї", 0).intern(), new StringBuilder().append(m1845("ଅ諲ᙷ糽篿ॵ䊸눹仈旻\uef12㟱欧ഓ樈\uf3ea㷜\uebc6祈䰾懳㏐斅䣁ˮ", "奚䛞晃껳", (char) 0, "緩\u0bc4㍢㒛", 1644938365).intern()).append(e.getLocalizedMessage()).toString());
                    }
                    n.m1822(AnonymousClass1.this.f2360, jSONObjectCopyJSONObject);
                }

                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static String m1845(String str, String str2, char c, String str3, int i) {
                    Object charArray;
                    char[] charArray2;
                    Object charArray3;
                    switch (str3 != null ? (char) 0 : (char) 1) {
                        case 0:
                            charArray = str3.toCharArray();
                            break;
                        default:
                            charArray = str3;
                            break;
                    }
                    char[] cArr = (char[]) charArray;
                    switch (str2 != null ? (char) 0 : (char) 1) {
                        case 1:
                            charArray2 = str2;
                            break;
                        default:
                            int i2 = f2362 + 115;
                            f2363 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            charArray2 = str2.toCharArray();
                            break;
                    }
                    char[] cArr2 = charArray2;
                    switch (str != null ? (char) 16 : (char) 14) {
                        case 16:
                            int i3 = f2363 + 47;
                            f2362 = i3 % 128;
                            switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
                                case 0:
                                    charArray3 = str.toCharArray();
                                    break;
                                default:
                                    charArray3 = str.toCharArray();
                                    Object obj = null;
                                    super.hashCode();
                                    break;
                            }
                            break;
                        default:
                            charArray3 = str;
                            break;
                    }
                    char[] cArr3 = (char[]) charArray3;
                    char[] cArr4 = (char[]) cArr.clone();
                    char[] cArr5 = (char[]) cArr2.clone();
                    cArr4[0] = (char) (cArr4[0] ^ c);
                    cArr5[2] = (char) (cArr5[2] + ((char) i));
                    int length = cArr3.length;
                    char[] cArr6 = new char[length];
                    int i4 = f2362 + 81;
                    f2363 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    for (int i5 = 0; i5 < length; i5++) {
                        a.m1747(cArr4, cArr5, i5);
                        cArr6[i5] = (char) (((long) (cArr3[i5] ^ cArr4[(i5 + 3) % 4])) ^ f2361);
                    }
                    return new String(cArr6);
                }
            });
        }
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
    final void m1842(org.json.JSONObject r8, android.webkit.WebView r9, com.soomla.traceback.WebViewClientWrapper r10) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.n.m1842(org.json.JSONObject, android.webkit.WebView, com.soomla.traceback.WebViewClientWrapper):void");
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1835(JSONObject jSONObject) {
        int i = f2348 + 123;
        f2346 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = 0 / 0;
                if (this.f2358 != null) {
                    getAgent().copyJSONEntries(jSONObject, this.f2358);
                }
                break;
            default:
                switch (this.f2358 == null ? (char) 1 : (char) 0) {
                    case 1:
                        break;
                    default:
                        getAgent().copyJSONEntries(jSONObject, this.f2358);
                        break;
                }
                break;
        }
        sendEvent(this.EVENT_AD_CLICKED, m1775(jSONObject, mo1769(), this.f2356, this.f2355));
        int i3 = f2348 + 37;
        f2346 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0077 -> B:27:0x0049). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean m1827(WebView webView, WebViewClientWrapper webViewClientWrapper) {
        boolean zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a;
        int length = 0;
        length = 0;
        length = 0;
        length = 0;
        try {
            switch (webView.getClass().getName().contains(m1824((char) 60976, 5, 145).intern()) ? (char) 0 : (char) 1) {
                case 1:
                    switch (webView instanceof BaseHtmlWebView ? (char) 1 : (char) 0) {
                        case 1:
                            int i = f2348 + 67;
                            f2346 = i % 128;
                            if (i % 2 != 0) {
                            }
                            zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a = safedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a((BaseHtmlWebView) webView);
                            break;
                        default:
                            int i2 = f2346 + 117;
                            f2348 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a = length;
                            break;
                    }
                    break;
                default:
                    int i3 = f2346 + 27;
                    f2348 = i3 % 128;
                    if (i3 % 2 != 0) {
                        WebViewClient wrappedWebViewClient = webViewClientWrapper.getWrappedWebViewClient();
                        zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a = m1814safedk_TBMraidBridge__ffa0698555a56fd75a336bf6f56babd8((MraidBridge) getAgent().getFirstFieldOfType(wrappedWebViewClient, MraidBridge.class).get(wrappedWebViewClient));
                    } else {
                        WebViewClient wrappedWebViewClient2 = webViewClientWrapper.getWrappedWebViewClient();
                        boolean zM1814safedk_TBMraidBridge__ffa0698555a56fd75a336bf6f56babd8 = m1814safedk_TBMraidBridge__ffa0698555a56fd75a336bf6f56babd8((MraidBridge) getAgent().getFirstFieldOfType(wrappedWebViewClient2, MraidBridge.class).get(wrappedWebViewClient2));
                        Object[] objArr = null;
                        length = objArr.length;
                        zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a = zM1814safedk_TBMraidBridge__ffa0698555a56fd75a336bf6f56babd8;
                    }
                    break;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1824((char) 15601, 36, 150).intern(), new StringBuilder().append(m1824((char) 36571, 40, 186).intern()).append(e.getLocalizedMessage()).toString(), m1824(length == true ? (char) 1 : (char) 0, 5, 226).intern(), e);
        }
        return zSafedk_BaseHtmlWebView_wasClicked_d22ab28545757ec12a44c0c5849a502a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0094  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1839() {
        JSONObject jSONObjectCopyJSONObject;
        JSONObject jSONObject;
        int i;
        char c;
        int i2 = f2346 + 27;
        f2348 = i2 % 128;
        try {
            switch (i2 % 2 == 0 ? 'c' : ';') {
                case ';':
                    jSONObjectCopyJSONObject = getAgent().copyJSONObject(this.f2352);
                    if (this.f2358 != null) {
                        jSONObject = jSONObjectCopyJSONObject;
                        getAgent().copyJSONEntries(jSONObject, this.f2358);
                        i = f2346 + 29;
                        f2348 = i % 128;
                        if (i % 2 == 0) {
                            c = 27;
                        } else {
                            c = '(';
                        }
                        switch (c) {
                            case '(':
                                jSONObjectCopyJSONObject = jSONObject;
                                break;
                            default:
                                jSONObjectCopyJSONObject = jSONObject;
                                break;
                        }
                    }
                    break;
                default:
                    jSONObjectCopyJSONObject = getAgent().copyJSONObject(this.f2352);
                    JSONObject jSONObject2 = this.f2358;
                    Object[] objArr = null;
                    int length = objArr.length;
                    if (jSONObject2 != null) {
                        jSONObject = jSONObjectCopyJSONObject;
                        getAgent().copyJSONEntries(jSONObject, this.f2358);
                        i = f2346 + 29;
                        f2348 = i % 128;
                        if (i % 2 == 0) {
                            c = 27;
                        } else {
                            c = '(';
                        }
                        switch (c) {
                            case '(':
                                jSONObjectCopyJSONObject = jSONObject;
                                break;
                            default:
                                jSONObjectCopyJSONObject = jSONObject;
                                break;
                        }
                    }
                    break;
            }
            sendEvent(this.EVENT_VIDEO_COMPLETED, m1775(jSONObjectCopyJSONObject, mo1769(), this.f2356, this.f2355));
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1824((char) 15601, 36, 150).intern(), m1824((char) 0, 35, 231).intern(), m1824((char) 0, 5, 226).intern(), e);
        }
    }

    /* JADX INFO: renamed from: ˎ */
    void mo1802(JSONObject jSONObject, Activity activity) {
        Object[] objArr = null;
        int i = f2348 + 41;
        f2346 = i % 128;
        if (i % 2 != 0) {
            boolean zMo1770 = mo1770(activity);
            int length = objArr.length;
            if (zMo1770) {
            }
        } else if (mo1770(activity)) {
            return;
        }
        switch (this.f2358 != null ? (char) 6 : 'I') {
            case 'I':
                break;
            default:
                getAgent().copyJSONEntries(jSONObject, this.f2358);
                int i2 = f2346 + 35;
                f2348 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                break;
        }
        sendEvent(this.EVENT_AD_CLOSED, m1775(jSONObject, mo1769(), this.f2356, this.f2355));
        this.f2356 = null;
        this.f2351 = null;
        this.f2352 = null;
        switch (this.f2349 != null ? '9' : 'D') {
            case 'D':
                break;
            default:
                LocalBroadcastManager.getInstance(this.f2350).unregisterReceiver(this.f2349);
                this.f2350 = null;
                this.f2349 = null;
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1843(MraidActivity mraidActivity, Runnable runnable) {
        try {
            Field firstFieldOfType = getAgent().getFirstFieldOfType((Class) mraidActivity.getClass(), MraidController.class, false);
            firstFieldOfType.setAccessible(true);
            MraidController mraidController = (MraidController) firstFieldOfType.get(mraidActivity);
            Field firstFieldOfType2 = getAgent().getFirstFieldOfType(MraidController.class, AdReport.class);
            firstFieldOfType2.setAccessible(true);
            AdReport adReport = (AdReport) firstFieldOfType2.get(mraidController);
            Field firstFieldOfType3 = getAgent().getFirstFieldOfType(adReport, AdResponse.class);
            firstFieldOfType3.setAccessible(true);
            AdResponse adResponse = (AdResponse) firstFieldOfType3.get(adReport);
            m1778(adResponse, new AnonymousClass5(adResponse, runnable));
            int i = f2348 + 113;
            f2346 = i % 128;
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1824((char) 15601, 36, 150).intern(), new StringBuilder().append(m1824((char) 57399, 43, 266).intern()).append(e.getLocalizedMessage()).toString(), m1824((char) 0, 5, 226).intern(), e);
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1841(MraidVideoPlayerActivity mraidVideoPlayerActivity, VastVideoConfig vastVideoConfig, final Runnable runnable) {
        String str;
        Exception e;
        try {
            this.f2355 = new JSONObject();
            this.f2355.put(m1824((char) 0, 8, 309).intern(), safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(mraidVideoPlayerActivity.getIntent()).getString(m1824((char) 0, 21, FetchService.ACTION_PRIORITY).intern()));
            if (vastVideoConfig == null) {
                this.f2355.put(m1824((char) 0, 10, 451).intern(), safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(mraidVideoPlayerActivity.getIntent()).getString(m1824((char) 0, 9, 470).intern()));
                runnable.run();
                return;
            }
            this.f2353 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it = safedk_VastVideoConfig_getImpressionTrackers_b386596d47683f7ca72d0a1119a885e2(vastVideoConfig).iterator();
            while (it.hasNext()) {
                int i = f2348 + 35;
                f2346 = i % 128;
                switch (i % 2 != 0 ? 'R' : '^') {
                    case '^':
                        str = (String) getAgent().getFirstFieldOfType(VastTracker.class, String.class).get((VastTracker) it.next());
                        break;
                    default:
                        str = null;
                        try {
                            String str2 = (String) getAgent().getFirstFieldOfType(VastTracker.class, String.class).get((VastTracker) it.next());
                            Object[] objArr = null;
                            try {
                                int length = objArr.length;
                                str = str2;
                            } catch (Exception e2) {
                                e = e2;
                                str = str2;
                                getAgent().sendErrorForIntegration(m1824((char) 15601, 36, 150).intern(), new StringBuilder().append(m1824((char) 0, 36, 338).intern()).append(e.getLocalizedMessage()).toString(), m1824((char) 0, 5, 226).intern(), e);
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                        break;
                }
                if (str != null) {
                    if (this.f2356 == null) {
                        Uri uri = Uri.parse(str);
                        String queryParameter = uri.getQueryParameter(m1824((char) 0, 9, 374).intern());
                        if (queryParameter != null) {
                            int i2 = f2348 + 111;
                            f2346 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            this.f2356 = queryParameter;
                        }
                        this.f2355.put(m1824((char) 63640, 9, 0).intern(), uri.getQueryParameter(m1824((char) 63748, 12, 383).intern()));
                    }
                    jSONArray.put(str);
                    if (!str.startsWith(m1824((char) 0, 20, 395).intern())) {
                        int i3 = f2346 + 11;
                        f2348 = i3 % 128;
                        if (i3 % 2 == 0) {
                        }
                        switch (str.startsWith(m1824((char) 0, 21, 415).intern()) ? '(' : '^') {
                            case '(':
                                break;
                            default:
                                continue;
                        }
                    }
                    String strSafedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f = safedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f(vastVideoConfig);
                    if (this.f2358 == null) {
                        int i4 = f2346 + 81;
                        f2348 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                        this.f2358 = m1774(str, strSafedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f);
                    }
                }
            }
            this.f2355.put(m1824((char) 43673, 15, 436).intern(), safedk_VastVideoConfig_getDspCreativeId_da8739f63301f38fb93e8a9e791124f1(vastVideoConfig));
            this.f2355.put(m1824((char) 0, 10, 451).intern(), safedk_VastVideoConfig_getNetworkMediaFileUrl_54fcc040ddc142b194bae2ca46233a76(vastVideoConfig));
            this.f2353.put(m1824((char) 64772, 9, 461).intern(), jSONArray);
            this.f2351 = safedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f(vastVideoConfig);
            if (this.f2355.has(m1824((char) 63640, 9, 0).intern())) {
                runnable.run();
                return;
            }
            String strSafedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f2 = safedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f(vastVideoConfig);
            if (!TextUtils.isEmpty(strSafedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f2)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(this.EVENT_KEY_DESTINATION_URL, strSafedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f2);
                    int i5 = f2348 + 79;
                    f2346 = i5 % 128;
                    if (i5 % 2 != 0) {
                    }
                } catch (JSONException e4) {
                }
                this.f2358 = jSONObject;
            }
            jSONArray.put(safedk_VastVideoConfig_getClickThroughUrl_0a1eb0e9c4e6f3abf2237f5a20a4d24f(vastVideoConfig));
            callUtilsJsFunction(new JsCallback() { // from class: com.soomla.traceback.integrations.mopub.n.2

                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static int f2365;

                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static char[] f2366;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static int f2367;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/mopub/n$2;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/mopub/n$2;-><clinit>()V");
                        safedk_n$2_clinit_96e22e4f95516e49015aaab9d78ca528();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/mopub/n$2;-><clinit>()V");
                    }
                }

                static void safedk_n$2_clinit_96e22e4f95516e49015aaab9d78ca528() {
                    f2365 = 0;
                    f2367 = 1;
                    f2366 = new char[]{'9', 'k', 'k', 'r', 'p', '2', 'l', 'j', 'Q', 'Z', 'k', 'i', 'i', 'l', 's', 'n', 'Z', '\\', 'f', 'e', 'n', 'n', 'n', 's', 'r', 'k', 'l', 'q', '[', 'U', 'k', 'b', '_', '^', '6', '0', 'F', 'L', 'N', 'O', 'Q', '1', 'k', 'b', '_', '^', '0', 'b', '\\', 'a', 'k', 'n', 'b', 219, 242, 240, 240, 201, 200, 232, 233, 242, 238, 235, 234, 195, 197, 238, 201, 201, 235, 236, 244, 240, 240, 202, 195, 236, 240, 238, 198, 195, 230, 236, 229, 219, 234, 243, 224, 217, 228, 230, 229, 234, 238, 236, 238, 217, 210, 234, 234};
                }

                /* JADX WARN: Code duplicated, block: B:20:0x00bd A[Catch: Exception -> 0x00eb, TRY_LEAVE, TryCatch #0 {Exception -> 0x00eb, blocks: (B:3:0x0003, B:5:0x001f, B:10:0x0074, B:16:0x009b, B:19:0x00ba, B:20:0x00bd, B:26:0x0124), top: B:35:0x0003 }] */
                @Override // com.soomla.traceback.JsCallback
                public final void onResult(String str3) {
                    int i6;
                    try {
                        JSONObject jSONObject2 = new JSONObject(str3);
                        if (!jSONObject2.has(m1846("\u0000\u0001\u0001\u0000\u0001", new int[]{0, 5, 0, 1}, false).intern())) {
                            n.this.getAgent().copyJSONEntries(n.m1819(n.this), jSONObject2);
                            if (n.m1832(n.this) == null) {
                                int i7 = f2367 + 57;
                                f2365 = i7 % 128;
                                switch (i7 % 2 != 0 ? (char) 0 : (char) 1) {
                                    case 0:
                                        switch (n.m1819(n.this).has(m1846("\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{46, 6, 0, 0}, true).intern()) ? (char) 1 : (char) 0) {
                                            case 1:
                                                n.m1833(n.this, n.m1819(n.this).optString(m1846("\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{46, 6, 0, 0}, false).intern(), null));
                                                i6 = f2367 + 57;
                                                f2365 = i6 % 128;
                                                if (i6 % 2 != 0) {
                                                }
                                                break;
                                        }
                                        break;
                                    default:
                                        switch (n.m1819(n.this).has(m1846("\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{46, 6, 0, 0}, false).intern()) ? (char) 23 : (char) 6) {
                                            case 6:
                                                break;
                                            default:
                                                n.m1833(n.this, n.m1819(n.this).optString(m1846("\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{46, 6, 0, 0}, false).intern(), null));
                                                i6 = f2367 + 57;
                                                f2365 = i6 % 128;
                                                if (i6 % 2 != 0) {
                                                }
                                                break;
                                        }
                                        break;
                                }
                            }
                        } else {
                            n.this.getAgent().sendErrorForIntegration(m1846("\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000", new int[]{5, 36, 0, 0}, true).intern(), (String) jSONObject2.remove(m1846("\u0000\u0001\u0001\u0000\u0001", new int[]{0, 5, 0, 1}, false).intern()), m1846("\u0000\u0001\u0001\u0001\u0000", new int[]{41, 5, 0, 5}, true).intern(), null, jSONObject2);
                            int i8 = f2367 + 81;
                            f2365 = i8 % 128;
                            if (i8 % 2 != 0) {
                            }
                        }
                    } catch (Exception e5) {
                        n.this.getAgent().sendErrorForIntegration(m1846("\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000", new int[]{5, 36, 0, 0}, true).intern(), m1846("\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001", new int[]{52, 49, 128, 0}, false).intern(), m1846("\u0000\u0001\u0001\u0001\u0000", new int[]{41, 5, 0, 5}, true).intern(), e5);
                    }
                    runnable.run();
                }

                @Override // com.soomla.traceback.JsCallback
                public final void onError(String str3) {
                    int i6 = f2365 + 69;
                    f2367 = i6 % 128;
                    if (i6 % 2 == 0) {
                    }
                    n.this.getAgent().sendErrorForIntegration(m1846("\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000", new int[]{5, 36, 0, 0}, true).intern(), str3, m1846("\u0000\u0001\u0001\u0001\u0000", new int[]{41, 5, 0, 5}, true).intern(), null);
                    runnable.run();
                    int i7 = f2365 + 83;
                    f2367 = i7 % 128;
                    if (i7 % 2 == 0) {
                    }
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
                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static java.lang.String m1846(java.lang.String r12, int[] r13, boolean r14) {
                    /*
                        Method dump skipped, instruction units count: 262
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.mopub.n.AnonymousClass2.m1846(java.lang.String, int[], boolean):java.lang.String");
                }
            }, m1824((char) 29238, 20, 533).intern(), jSONArray.toString());
        } catch (Exception e5) {
            getAgent().sendErrorForIntegration(m1824((char) 15601, 36, 150).intern(), new StringBuilder().append(m1824((char) 23542, 54, 479).intern()).append(e5.getLocalizedMessage()).toString(), m1824((char) 0, 5, 226).intern(), e5);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static VastVideoConfig m1831(Activity activity) {
        VastVideoConfig vastVideoConfig;
        int i = f2348 + 57;
        f2346 = i % 128;
        if (i % 2 != 0) {
        }
        Serializable serializable = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).getSerializable(m1824((char) 0, 17, 553).intern());
        if (serializable == null) {
            int i2 = f2346 + 1;
            f2348 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    serializable = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).getSerializable(m1824((char) 0, 24, 570).intern());
                    break;
                default:
                    serializable = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(activity.getIntent()).getSerializable(m1824((char) 0, 38, 9254).intern());
                    break;
            }
        }
        if (serializable != null) {
            switch (serializable instanceof VastVideoConfig ? 'R' : (char) 17) {
                case 'R':
                    vastVideoConfig = (VastVideoConfig) serializable;
                    break;
                default:
                    vastVideoConfig = null;
                    break;
            }
        } else {
            vastVideoConfig = null;
        }
        int i3 = f2348 + 95;
        f2346 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                int i4 = 24 / 0;
            case 1:
                return vastVideoConfig;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.mopub.n$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass5 implements JsonResultListener {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private /* synthetic */ Runnable f2379;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private /* synthetic */ AdResponse f2380;

        public static String safedk_AdResponse_getAdUnitId_d6a47ee51f640d9d82af9538a440af47(AdResponse p0) {
            Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
            String adUnitId = p0.getAdUnitId();
            startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getAdUnitId()Ljava/lang/String;");
            return adUnitId;
        }

        public static String safedk_AdResponse_getClickTrackingUrl_eb4e8206fc64b0ebdb6a0b9ca64c7787(AdResponse p0) {
            Logger.d("MoPub|SafeDK: Call> Lcom/mopub/network/AdResponse;->getClickTrackingUrl()Ljava/lang/String;");
            if (!DexBridge.isSDKEnabled("com.mopub")) {
                return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mopub", "Lcom/mopub/network/AdResponse;->getClickTrackingUrl()Ljava/lang/String;");
            String clickTrackingUrl = p0.getClickTrackingUrl();
            startTimeStats.stopMeasure("Lcom/mopub/network/AdResponse;->getClickTrackingUrl()Ljava/lang/String;");
            return clickTrackingUrl;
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

        AnonymousClass5(AdResponse adResponse, Runnable runnable) {
            this.f2380 = adResponse;
            this.f2379 = runnable;
        }

        @Override // com.soomla.traceback.JsonResultListener
        public final void onResult(JSONObject jSONObject) {
            n.m1833(n.this, safedk_AdResponse_getAdUnitId_d6a47ee51f640d9d82af9538a440af47(this.f2380));
            n.m1826(n.this, jSONObject);
            n.m1820(n.this, n.this.m1776(this.f2380));
            n.m1834(n.this, jSONObject);
            String strM1828 = n.m1828(safedk_AdResponse_getStringBody_c642c93ac67effd476a31be23f2f5d92(this.f2380));
            if (strM1828 == null) {
                Iterator<String> it = n.this.m1779(this.f2380).iterator();
                do {
                    if (it.hasNext()) {
                        strM1828 = h.m1773(it.next());
                    } else {
                        strM1828 = null;
                        break;
                    }
                } while (strM1828 == null);
            }
            if (jSONObject.has(n.this.EVENT_KEY_DESTINATION_URL)) {
                n.m1816(n.this, n.this.m1780(jSONObject));
            } else {
                n.m1821(n.this, strM1828, safedk_AdResponse_getClickTrackingUrl_eb4e8206fc64b0ebdb6a0b9ca64c7787(this.f2380));
            }
            this.f2379.run();
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ String m1828(String str) {
        String strIntern = m1824((char) 0, 13, 594).intern();
        switch (str.contains(strIntern) ? (char) 0 : (char) 1) {
            default:
                int i = f2346 + 73;
                f2348 = i % 128;
                if (i % 2 == 0) {
                }
                int iIndexOf = str.indexOf(strIntern);
                Matcher matcher = Pattern.compile(m1824((char) 57552, 36, 607).intern()).matcher(str.substring(iIndexOf - 10, iIndexOf + 1000));
                switch (matcher.matches() ? (char) 0 : (char) 1) {
                    case 0:
                        String strGroup = matcher.group(1);
                        int i2 = f2348 + 63;
                        f2346 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        return strGroup;
                }
            case 1:
                return null;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1821(n nVar, String str, String str2) {
        if (nVar.f2358 == null) {
            int i = f2346 + 107;
            f2348 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    nVar.f2358 = nVar.m1774(str, str2);
                    break;
                default:
                    nVar.f2358 = nVar.m1774(str, str2);
                    int i2 = 84 / 0;
                    break;
            }
        }
        int i3 = f2346 + 37;
        f2348 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 15 : 'R') {
            case 15:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:7:0x001d for B:9:0x0020 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1824(char c, int i, int i2) {
        int i3 = f2346 + 59;
        f2348 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i];
        int i4 = f2348 + 29;
        f2346 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        int i5 = 0;
        while (true) {
            switch (i5 < i ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i6 = f2348 + 111;
                    f2346 = i6 % 128;
                    switch (i6 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 1:
                            cArr[i5] = (char) ((((long) f2345[i2 % i5]) - (((long) i5) | f2347)) + ((long) c));
                            i5 += 108;
                            break;
                        default:
                            cArr[i5] = (char) ((((long) f2345[i2 + i5]) ^ (((long) i5) * f2347)) ^ ((long) c));
                            i5++;
                            break;
                    }
                    break;
            }
            return new String(cArr);
        }
    }
}
