package com.soomla.traceback.integrations.applovin;

import android.app.Activity;
import android.support.v4.view.PointerIconCompat;
import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.adview.AdViewController;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinInterstitialActivity;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.impl.sdk.AppLovinAdServiceImpl;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.ironsource.mediationsdk.logger.IronSourceError;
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
import com.tonyodev.fetch.FetchService;
import java.lang.reflect.Field;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class a extends ConnectorAdListener {

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private static char[] f1893;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static long f1894;

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    private static int f1895;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private static int f1896;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String f1897;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private AppLovinAd f1898;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f1899;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private boolean f1900;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private Set<String> f1901;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private long f1902;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject f1903;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject f1904;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private boolean f1905;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f1906;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private WeakHashMap<WebView, String> f1907;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f1908;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private AppLovinAd f1909;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/a;-><clinit>()V");
            safedk_a_clinit_2d69829a186114a7794e7270862d48db();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/a;-><clinit>()V");
        }
    }

    public static void safedk_AdViewController_setAdDisplayListener_a212e1be544748610af76eff4dad0096(AdViewController p0, AppLovinAdDisplayListener p1) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AdViewController;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AdViewController;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
            p0.setAdDisplayListener(p1);
            startTimeStats.stopMeasure("Lcom/applovin/adview/AdViewController;->setAdDisplayListener(Lcom/applovin/sdk/AppLovinAdDisplayListener;)V");
        }
    }

    public static boolean safedk_AppLovinAdType_equals_21fa963d075ee17762f6cda50a7383fb(AppLovinAdType p0, Object p1) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdType;->equals(Ljava/lang/Object;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdType;->equals(Ljava/lang/Object;)Z");
        boolean zEquals = p0.equals(p1);
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdType;->equals(Ljava/lang/Object;)Z");
        return zEquals;
    }

    public static AdViewController safedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26(AppLovinAdView p0) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinAdView;->getAdViewController()Lcom/applovin/adview/AdViewController;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinAdView;->getAdViewController()Lcom/applovin/adview/AdViewController;");
        AdViewController adViewController = p0.getAdViewController();
        startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinAdView;->getAdViewController()Lcom/applovin/adview/AdViewController;");
        return adViewController;
    }

    public static long safedk_AppLovinAd_getAdIdNumber_9ed166923ec506f6605e4346607b3a1b(AppLovinAd p0) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAd;->getAdIdNumber()J");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0L;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAd;->getAdIdNumber()J");
        long adIdNumber = p0.getAdIdNumber();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAd;->getAdIdNumber()J");
        return adIdNumber;
    }

    public static AppLovinAdSize safedk_AppLovinAd_getSize_ab005225057c9c8b992e6c922065b994(AppLovinAd p0) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAd;->getSize()Lcom/applovin/sdk/AppLovinAdSize;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAd;->getSize()Lcom/applovin/sdk/AppLovinAdSize;");
        AppLovinAdSize size = p0.getSize();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAd;->getSize()Lcom/applovin/sdk/AppLovinAdSize;");
        return size;
    }

    public static AppLovinAdType safedk_AppLovinAd_getType_0838b96f442669c192fca8753194b51f(AppLovinAd p0) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAd;->getType()Lcom/applovin/sdk/AppLovinAdType;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAd;->getType()Lcom/applovin/sdk/AppLovinAdType;");
        AppLovinAdType type = p0.getType();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAd;->getType()Lcom/applovin/sdk/AppLovinAdType;");
        return type;
    }

    public static String safedk_AppLovinAd_getZoneId_01ed1a514730957962eec6c7257a5ed3(AppLovinAd p0) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAd;->getZoneId()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAd;->getZoneId()Ljava/lang/String;");
        String zoneId = p0.getZoneId();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAd;->getZoneId()Ljava/lang/String;");
        return zoneId;
    }

    public static boolean safedk_AppLovinAd_isVideoAd_a4db052c83ac0e5682cf94dd99e47523(AppLovinAd p0) {
        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAd;->isVideoAd()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAd;->isVideoAd()Z");
        boolean zIsVideoAd = p0.isVideoAd();
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAd;->isVideoAd()Z");
        return zIsVideoAd;
    }

    static void safedk_a_clinit_2d69829a186114a7794e7270862d48db() {
        f1896 = 0;
        f1895 = 1;
        f1894 = 4867427547362709427L;
        char[] cArr = new char[1226];
        ByteBuffer.wrap("\u0000:DÐ\u000bRÛ\u0087«Äz2Ê\u0098\u009aÊi\u001a9@\u0089´X\u001b(Eø\u0087Hõ\u001f/ï\u0085¿Õ\u000e\u001bÞf®´},Í]\u009d\u0087mí</\u008c\u0083\\Ë#\t\u0000AOÃ\u009f\u0016ïU>£\u008e\tÞ[-\u008b}ÑÍ%\u001c\u008alÔ¼\u0016\fd[¾«\u0014ûDJ\u008a\u009a÷ê%9¸\u0089ÆÙ\u0003)yx§È\u001cüq³óc&\u0013eÂ\u0093r9\"kÑ»\u0081ê1\u001aà \u0090ï@1ðUr5=\u0083ís\u009d.LìüB¬\u0010_Ø\u000f¸¿fnä\u001e\u0084Î]~&µ\u009dú)*æZ\u0088\u008b_;ùk§\u0098eÈ\u0005xÐ©dÙ\u000e\tõ¹\u009aE\u001e\n´ÚFª\u0002{ñËe\u009b,hô8\u008f\u0088Kã¹¬\f|Ï\f\u0082ÝemÑ=¨Î@\u009e1.ðÿq\u008f\u0011_Áï¾¸hHÅ\u0095\u0096Ú9\nìz\u0091«E\u001bûK×¸aè-Xþ\u0089wù\u001b)×\u0099»Îa>ùn\u0091ßj\u000f:\u007fÿ¬M\u001c\u000fLÉ¼µí\u007f\u0000EOÁ\u009f\u0014ïv>¾\u008e_ÞQ-\u0097}ýÍ*\u001c\u008alØ¼\n\fp[ê«\u000eûUJ\u0097\u009aãê99Ü\u0089ßÙ\u0003)gx©È\u0016\u0018]gÛ·´\u0000 O\u009e\u009fF\u0000vOÚ\u009f\u0003ïn>\u008f\u008e\u0013ÞS-\u0096}ëÍ\u0005\u001c\u009flÜ¼\u0001,9c\u008f³hÃ(\u0012ñ¢Pò)\u0001ÑQ¡á`0Õ@§\u0090] \"w÷\u0000aO×\u009f0ïp>©\u008e\bÞb-\u0084}ûÍ \u001c\u009flÖ¼\u0001\u000fv@É\u0090\u001eà\"1¸\u0081\u001aÑW\"\u009crâÂ(\u0013\u0082cÊ³_\u0000uOÀ\u009f\u0003ïN>©\u008e\u001dÞq-\u008d}êÍ$\u001c\u0093lÔ¼'\f{[£«\u0018û^J\u0097kè$lô¹\u0084ÛU\u0013åòµøF-\u0016A¦\u0092w:\u0007r×®g\u009a0\u0006À´\u0090½!*ñR\u0081\u0085R=âm²¨B\u0082\u0013E\u0000AOÃ\u009f\u0016ïu>£\u008e\tÞ[-\u008b\u0000EOÁ\u009f\u0014ïv>¾\u008e_ÞU-\u0080}ìÍ?\u001c\u0097lß¼\u0003\f7[º«\u0011ûQJ\u0080\u009aóê$9\u0099\u0089ÁÙ\u0016)/xè`\u0084/\u0000ÿÕ\u008f·^\u007fî\u009e¾\u0081MA\u001d)\u00adæ|^\f\u0013ÜÌl¸;lË\u009c\u009b\u0092*Nú>\u008aëYVéN¹ÏI½\u0018z¨Îx\u008a\u0007N×0gô6\u0001ÆL\u0010%_¡\u008ftÿ\u0016.Þ\u009e?Î =àm\u0088ÝG\fÿ|²¬m\u001c\u0019KÍ»=ë&Zê\u008a\u0092úL)ó\u0099ïÉr9\u0019hÉØb\b,wà§\u0097\u0017LFº¶¡æiV\u0000\u0085Òõ|%\"\u0094ÚÄ\u00804\u001fc¸²JýÎ-\u001b]y\u008c±<PlO\u009f\u008fÏç\u007f(®\u0090ÞÝ\u000e\u0002¾vé¢\u0019RI^ø\u0088(¹X4\u008b\u0096;×k\f\u009bhÊ£zTªMÕ\u0087\u0005èµ<ä\u0090\u0014ÌD\nôn'óWV\u0000EOÁ\u009f\u0014ïv>¾\u008e_Þ@-\u0080}èÍ'\u001c\u009flÒ¼\r\fy[\u00ad«]û\\J\u008a\u009aåê=9\u0099\u0089ÁÙ\u0007)gx»ÈA\u0018\u000e\u0000aO×\u009fFï}>¥\u008e\fÞB-\u0089}ùÍ2\u001c\u009blÕ\u0000EOÁ\u009f\u0014ïv>¾\u008e_ÞU-\u0080}ìÍ?\u001c\u0097lß¼\u0003\f7[£«\u0010û@J¦\u009aîê=9\u008e\u0089ÎÙB)sxºÈ\u0014\u0018CgÁ·Õ\u00077V\u008a¦áö\u000fFe\u0095¯å\u00175m\u0084»\u0000\u0001O·\u009f&ï\u001a>À\u008evÞ1-î}\u009dÍO\u0000aO×\u009fFïz> \u008e\u0010ÞA-\u0080}üCµ\f\u000bÜÖ¬¤}rÍÉ\u009dÃnU>-\u008eº_K/\tÿÆO¶\u0018wèÍ¸\u0098\tWÙ#\u0000dOÚ\u009f\u0007ïu>£\u008e\u0018Þ\u0012-\u0084}üÍk\u001c\u009dlÝ¼\r\ft[¡«\u0018ûT\u0000dOÚ\u009f\u0007ïu>£\u008e\u0018Þ\u0012-\u0084}üÍk\u001c\u009dlÝ¼\u000b\fd[¯«\u0019\u0000aOÃ\u009f\u0016ïu>£\u008e\tÞ[-\u008b}¢Íd\u001cÑlÒ¼\u000b\fz[ä«\u001cû@J\u0093\u009aúê&9\u008a\u0089ÆÙ\f);x»È\u001f\u0018EgÎ·õ\u0007#V\u0089¦Èö\u0012Fe\u0095¯å\u001a5I\u0084ðÔ÷$=s\u0088ÃÊ\u00130cu²\u009b\u0002\u0016RN\u0000aOÃ\u009f\u0016ïu>£\u008e\tÞ[-\u008b}¢Íd\u001cÑlÒ¼\u000b\fz[ä«\u001cû@J\u0093\u009aúê&9\u008a\u0089ÆÙ\f);x»È\u001f\u0018EgÎ·õ\u0007#V\u0089¦Èö\u0012Fe\u0095¯å\u001a5I\u0084ðÔñ$*s\u0096Ãß\u0013,cp²§\u0002\u0003Ru¡¼ñô\u0000EOÁ\u009f\u0014ïv>¾\u008e_ÞU-\u0080}ìÍ?\u001c\u0097lß¼\u0003\f7[\u008b«\u0019ûfJ\u008a\u009aóê>9¿\u0089ÀÙ\f)axºÈ\u0014\u0018Bg\u008d·ñ\u00075VÚ¦Ëö\u0012F|\u0095«åY5M\u0084»ÔÄ$,s\u009dÃÜ\u0013dc1\u0000aOÃ\u009f\u0016ïu>£\u008e\tÞ[-\u008b}¢Íd\u001cÑlÒ¼\u000b\fz[ä«\u001cû@J\u0093\u009aúê&9\u008a\u0089ÆÙ\f);x»È\u001f\u0018E1Ü~s®¦ÞÝ\u000fB¿äï©\u001c0L\\ü\u008f-&]j\u008d¦=Êj\u0010\u009açÊç{8«OÛÒ\b'¸kè¢\u0018ÎI\tù»)÷V:\u0086B6\u009ag\"\u0097|\u0000hOÇ\u009f\u0012ïi>¿\u008eEÞ\u001d-Ê}ùÍ;\u001c\u008elÝ¼\u000b\fa[£«\u0013û\u001eJ\u0080\u009aùê$9Ó\u0089ÀÙ\u0012)ax§È\u000e\u0018Zg\u008c·û\u0007%V\u0093¦Áö\u0005wX8÷è\"\u0098YI\u008fùu©-Zú\nÉº\bk½\u001bäË {T,ÔÜ,\u008cp=£íÊ\u009d\u0016Nºþö®<^\u000b\u000f\u009b¿$os\u0010þÀËp\u0007!¾Ñò\u0081%1Wâ\u0086\u0092(B{ó\u008aÎÙ\u0081{Q®!Íð\u001b@±\u0010ãã3³\u001a\u0003ÜÒi¢zr¸ÂÄ\u0095]e¦5ä\u00844T]$\u0094÷\u001bGv\u0017¾.\u0083as±«ÁÀ\u0010\u000e °ðö\u0003fþô±\taÙ\u0011±ÀrpÖ \u009fÓW\u0083 3õâ\n\u0092\u000fBÇò¼¥pUÈ\u0005\u008f´gd,\u0014ö\u0000/OÒ\u009f\u0002ïj>©\u008e\rÞD-\u008c}ûÍ.\u001cÑlÒ¼\u000b\fy[¾«\u000fûQJ\u0080\u009aâê\u00169\u009d\u0089ËÃÙ\u008c]\\\u0088,êý\"MÃ\u001dÉî\u001c¾p\u000e£ß\u000b¯C\u007f\u009fÏ«\u0098\u0017h\u00918Ü\u00893Ye)£ú\tJ]\u001a¿êí»t\u000b\u0081ÛÀ¤\u0012teÄû\u0095\u0002eX5\u009d\u0085ãV5&\u0082ö\u0090G\u0014\u0017kç»°2\u0000^Ð§ úqbÁË\u0000aOß\u009f'ï}>\u0098\u008e\u0006ÞB-\u0080\u0084ZËä\u001b\u001ckFº¤\n-Zs©»§\u0011è¯8_H\u001a\u0099ê)fy&\u008aðÚ\u0087\u00ad\u0006â¸2@B\u001a\u0093â#|$½k\u0003»êË©\u001aqªÀú\u008b\tTY!éù8V\u0000nOÆ\u009f\nïuV\u0014\u0019ªÉI¹\u0003h×Øo\u0088\u000e{ôç\u008d¨#xè\b\u0089ÙF\u0000EOÁ\u009f\u0014ïv>¾\u008e_ÞQ-\u0097}ýÍ*\u001c\u008alØ¼\n\fp[ê«\u0018ûFJ\u0086\u009aøê=9Ü\u0089ÅÙ\u0011)zx¦ÈA\u0018\u000egÁ\u0000aO×\u009f9ïp>¨>\u0085q9¡éÑ\u009c\u0000A°Æà \u0013qC\u001fóÎ\"sR>\u0082ì2\u0096es\u0095îÅ¤ti\u0000hOÇ\u009f\u0012ïi>¿\u008e@Þ\b-Ê}·Íe\u001cÔlê¼J\fJ[««\rû@J\u008f\u009aùê?9\u0095\u0089ÁÙ9);x\u0095È\u0018\u0018Ag\u008c·»\u0007iVÐ¦Îö\fFp\u0095©å\u001d5I\u0084âÔ¼$oã~¬Â|\u0012\fgÝºm==ZÎ\u008a\u009eé\u0000EOÁ\u009f\u0014ïv>¾\u008e_Þ[-\u008b}¸Í-\u001c\u0097lß¼\u0000\f][¹«\u0012û^J¬\u009aôê#9\u0099\u0089ÌÙ\u0016)\\x¦È:\u0018JgÛ·´Ñ\\\u009eàN0>Eï\u0098_\u0004\u000fhü©¬Ó\u001c\u001dÍ¯½ïm/ÝA\u008a\u009az,*Z\u009b®KÅ;K\u0000'\\\u0097\u0013/\u0000hOÇ\u009f\u000bïuèq§\u0096w_\u00079Öí\u0000aOÃ\u009f\u0016ïu>£\u008e\tÞ[-\u008b}¶Í(\u001c\u0091lÜ\u0000hOÁ\u009f\u0003ï\u007f>ñ\u008e]\u0000aOÃ\u009f\u0016ïu>£\u008e\tÞ[-\u008b}¶Í(\u001c\u0091lÜ¼K\fx[º«\tû_J\u0096\u009aâê$9\u0093\u0089ÍÙ\u000b)yx\u00adÞ\u0006\u0091\u0082AW15àýP\u0006\u0000Q".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1226);
        f1893 = cArr;
    }

    public static AppLovinAdSize safedk_getSField_AppLovinAdSize_BANNER_514538f6269c34a03a35d696a98a3a50() {
        Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdSize;->BANNER:Lcom/applovin/sdk/AppLovinAdSize;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->BANNER:Lcom/applovin/sdk/AppLovinAdSize;");
        AppLovinAdSize appLovinAdSize = AppLovinAdSize.BANNER;
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->BANNER:Lcom/applovin/sdk/AppLovinAdSize;");
        return appLovinAdSize;
    }

    public static AppLovinAdSize safedk_getSField_AppLovinAdSize_LEADER_067e82d452be8d66aa4674a0cff430f0() {
        Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdSize;->LEADER:Lcom/applovin/sdk/AppLovinAdSize;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->LEADER:Lcom/applovin/sdk/AppLovinAdSize;");
        AppLovinAdSize appLovinAdSize = AppLovinAdSize.LEADER;
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->LEADER:Lcom/applovin/sdk/AppLovinAdSize;");
        return appLovinAdSize;
    }

    public static AppLovinAdSize safedk_getSField_AppLovinAdSize_MREC_7c6a1e5f6e251b2c28272b34c98d07db() {
        Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdSize;->MREC:Lcom/applovin/sdk/AppLovinAdSize;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdSize;->MREC:Lcom/applovin/sdk/AppLovinAdSize;");
        AppLovinAdSize appLovinAdSize = AppLovinAdSize.MREC;
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdSize;->MREC:Lcom/applovin/sdk/AppLovinAdSize;");
        return appLovinAdSize;
    }

    public static AppLovinAdType safedk_getSField_AppLovinAdType_INCENTIVIZED_ad1488da990fb9ebdd0239f639f8eea3() {
        Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/sdk/AppLovinAdType;->INCENTIVIZED:Lcom/applovin/sdk/AppLovinAdType;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdType;->INCENTIVIZED:Lcom/applovin/sdk/AppLovinAdType;");
        AppLovinAdType appLovinAdType = AppLovinAdType.INCENTIVIZED;
        startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdType;->INCENTIVIZED:Lcom/applovin/sdk/AppLovinAdType;");
        return appLovinAdType;
    }

    public static String safedk_getSField_String_URI_TRACK_CLICK_IMMEDIATELY_fa51dea911a0fb1392e2d097e58a0a1b() {
        Logger.d("AppLovin|SafeDK: SField> Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;->URI_TRACK_CLICK_IMMEDIATELY:Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;->URI_TRACK_CLICK_IMMEDIATELY:Ljava/lang/String;");
        String str = AppLovinAdServiceImpl.URI_TRACK_CLICK_IMMEDIATELY;
        startTimeStats.stopMeasure("Lcom/applovin/impl/sdk/AppLovinAdServiceImpl;->URI_TRACK_CLICK_IMMEDIATELY:Ljava/lang/String;");
        return str;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1549(a aVar, String str, AppLovinAd appLovinAd, JSONObject jSONObject) {
        int i = f1895 + 7;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        aVar.sendEvent(str, aVar.m1564(appLovinAd, jSONObject));
        int i2 = f1896 + 65;
        f1895 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0005 for B:5:0x0008 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m1552(int i, int i2, char c2) {
        int i3;
        char[] cArr = new char[i];
        int i4 = 0;
        while (true) {
            switch (i4 < i ? (char) 1 : (char) 0) {
                case 1:
                    int i5 = f1896 + 1;
                    f1895 = i5 % 128;
                    switch (i5 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 0:
                            cArr[i4] = (char) ((((long) f1893[i2 / i4]) * (((long) i4) | f1894)) & ((long) c2));
                            i3 = i4 + 41;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f1893[i2 + i4]) ^ (((long) i4) * f1894)) ^ ((long) c2));
                            i3 = i4 + 1;
                            break;
                    }
                    i4 = i3;
                    break;
            }
            String str = new String(cArr);
            int i6 = f1895 + 65;
            f1896 = i6 % 128;
            if (i6 % 2 != 0) {
                Object obj = null;
                super.hashCode();
            }
            return str;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1555(a aVar, AppLovinAd appLovinAd) {
        JSONObject jSONObjectM1564 = aVar.m1564(appLovinAd, new JSONObject());
        int i = f1895 + 9;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        return jSONObjectM1564;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1566(a aVar, AppLovinAd appLovinAd) {
        JSONObject jSONObject;
        Object[] objArr = null;
        aVar.f1898 = appLovinAd;
        if (!aVar.f1906) {
            int i = f1896 + 3;
            f1895 = i % 128;
            if (i % 2 == 0) {
            }
            aVar.f1904 = aVar.m1554(appLovinAd);
        }
        if (aVar.f1902 > 0) {
            LogUtils.LogDebug(m1552(25, 123, (char) 38341).intern(), m1552(12, 446, (char) 0).intern());
            JSONObject jSONObjectM1564 = aVar.m1564(appLovinAd, new JSONObject());
            try {
                jSONObjectM1564.put(aVar.EVENT_KEY_TIMESTAMP, aVar.f1902);
                int i2 = f1895 + 47;
                f1896 = i2 % 128;
                if (i2 % 2 != 0) {
                }
            } catch (JSONException e) {
            }
            aVar.f1903 = null;
            aVar.sendEvent(aVar.EVENT_AD_DISPLAYED, jSONObjectM1564);
            aVar.f1902 = 0L;
            switch (aVar.f1904 != null ? ' ' : (char) 14) {
                case 14:
                    break;
                default:
                    int i3 = f1895 + 123;
                    f1896 = i3 % 128;
                    switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 0:
                            jSONObject = aVar.f1904;
                            if (aVar.f1906) {
                            }
                            break;
                        default:
                            jSONObject = aVar.f1904;
                            boolean z = aVar.f1906;
                            int length = objArr.length;
                            if (z) {
                            }
                            break;
                    }
                    aVar.f1906 = true;
                    aVar.f1904 = null;
                    aVar.postOnConnectorThread(aVar.new AnonymousClass8(jSONObject, appLovinAd));
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static /* synthetic */ boolean m1526(a aVar) {
        int i = f1895 + 39;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        boolean z = aVar.f1908;
        int i2 = f1895 + 91;
        f1896 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                Object obj = null;
                super.hashCode();
            default:
                return z;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static /* synthetic */ boolean m1529(a aVar) {
        int i = f1895 + 49;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        aVar.f1908 = true;
        int i2 = f1895 + 89;
        f1896 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : 'O') {
            default:
                int i3 = 3 / 0;
            case 'O':
                return true;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1530(a aVar) {
        int i = f1896 + 17;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        JSONObject jSONObject = aVar.f1903;
        int i2 = f1896 + 11;
        f1895 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ long m1535(a aVar, long j) {
        Object obj = null;
        int i = f1895 + 123;
        f1896 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                aVar.f1902 = j;
                super.hashCode();
                break;
            default:
                aVar.f1902 = j;
                break;
        }
        int i2 = f1896 + 59;
        f1895 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                super.hashCode();
            default:
                return j;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ Set m1538(a aVar) {
        int i = f1895 + 73;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        Set<String> set = aVar.f1901;
        int i2 = f1895 + 1;
        f1896 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return set;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1540(a aVar, AppLovinAd appLovinAd) {
        int i = f1895 + 39;
        f1896 = i % 128;
        switch (i % 2 != 0 ? '7' : '\n') {
            case '\n':
                aVar.m1531(appLovinAd);
                break;
            default:
                aVar.m1531(appLovinAd);
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ Advertising.AdType m1545(AppLovinAd appLovinAd) {
        int i = f1896 + 21;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        Advertising.AdType adTypeM1561 = m1561(appLovinAd);
        int i2 = f1896 + 109;
        f1895 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return adTypeM1561;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ boolean m1551(a aVar) {
        int i = f1895 + 67;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        aVar.f1900 = false;
        int i2 = f1896 + 103;
        f1895 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1556(a aVar, JSONObject jSONObject) {
        int i = f1896 + 69;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        aVar.f1903 = jSONObject;
        int i2 = f1896 + 45;
        f1895 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 64 / 0;
            default:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ boolean m1559(a aVar) {
        int i = f1896 + 103;
        f1895 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : 'E') {
            case 'E':
                return aVar.f1900;
            default:
                boolean z = aVar.f1900;
                Object[] objArr = null;
                int length = objArr.length;
                return z;
        }
    }

    a(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
        this.f1901 = new HashSet();
        this.f1907 = new WeakHashMap<>();
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f1896 + 71;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        getAgent().setupActivityListener(m1553());
        getAgent().setupDialogListener(m1563());
        getAgent().setupViewListeners(m1548());
        int i2 = f1895 + 123;
        f1896 = i2 % 128;
        switch (i2 % 2 != 0 ? '#' : ' ') {
            case ' ':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f1895 + 55;
        f1896 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                getAgent().removeActivityListener(m1553());
                getAgent().removeDialogListener(m1563());
                getAgent().removeViewListeners(m1548());
                break;
            default:
                getAgent().removeActivityListener(m1553());
                getAgent().removeDialogListener(m1563());
                getAgent().removeViewListeners(m1548());
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1553() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1552(14, 69, (char) 29268).intern(), AppLovinInterstitialActivity.class.getName());
            jSONObject.put(m1552(14, 83, (char) 46580).intern(), m1552(28, 1, (char) 17553).intern());
            jSONObject.put(m1552(10, 97, (char) 17780).intern(), getWebViewJs());
            jSONObject.put(m1552(16, 107, (char) 58316).intern(), true);
        } catch (JSONException e) {
            LogUtils.LogError(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(29, 148, (char) 0).intern()).append(e).append(m1552(3, 177, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i = f1896 + 1;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m1563() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1552(13, 180, (char) 0).intern(), AppLovinAdView.class.getName());
            jSONObject.put(m1552(14, 83, (char) 46580).intern(), m1552(26, 29, (char) 0).intern());
            jSONObject.put(m1552(10, 97, (char) 17780).intern(), getWebViewJs());
            jSONObject.put(m1552(16, 107, (char) 58316).intern(), true);
        } catch (JSONException e) {
            LogUtils.LogError(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(29, 148, (char) 0).intern()).append(e).append(m1552(3, 177, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i = f1895 + 11;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private JSONObject m1548() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1552(15, 193, (char) 11352).intern(), AppLovinAdView.class.getName());
            jSONObject.put(m1552(13, 208, (char) 0).intern(), m1552(13, 221, (char) 3861).intern());
            jSONObject.put(m1552(14, 83, (char) 46580).intern(), m1552(14, 55, (char) 64560).intern());
            jSONObject.put(m1552(10, 97, (char) 17780).intern(), getWebViewJs());
            jSONObject.put(m1552(16, 107, (char) 58316).intern(), true);
            jSONObject.put(m1552(18, 234, (char) 0).intern(), true);
        } catch (JSONException e) {
            LogUtils.LogError(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(29, 148, (char) 0).intern()).append(e).append(m1552(3, 177, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
        }
        int i = f1895 + 25;
        f1896 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return jSONObject;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private String m1546(Object obj) {
        int i = f1896 + 3;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            Field firstFieldOfType = getAgent().getFirstFieldOfType(obj.getClass(), String.class, 0, 16);
            firstFieldOfType.setAccessible(true);
            String str = (String) firstFieldOfType.get(obj);
            int i2 = f1895 + 123;
            f1896 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return str;
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(25, 285, (char) 0).intern()).append(e.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.applovin.a$8, reason: invalid class name */
    final class AnonymousClass8 extends SafeRunnable {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ AppLovinAd f1932;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private /* synthetic */ JSONObject f1933;

        AnonymousClass8(JSONObject jSONObject, AppLovinAd appLovinAd) {
            this.f1933 = jSONObject;
            this.f1932 = appLovinAd;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            a.m1556(a.this, a.this.getAgent().copyJSONObject(this.f1933, true));
            a.m1549(a.this, a.this.EVENT_IMP_EXTRA, this.f1932, this.f1933);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject m1554(AppLovinAd appLovinAd) {
        try {
            JSONObject jSONObjectPut = new JSONObject().put(this.EVENT_KEY_DESTINATION_URL, m1525(appLovinAd));
            int i = f1896 + 125;
            f1895 = i % 128;
            if (i % 2 == 0) {
            }
            return jSONObjectPut;
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), m1552(38, 458, (char) 0).intern(), m1552(8, 277, (char) 0).intern(), e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m1531(AppLovinAd appLovinAd) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f1896 + 31;
        f1895 = i % 128;
        if (i % 2 == 0) {
            AppLovinAd appLovinAd2 = this.f1898;
            int length = (objArr2 == true ? 1 : 0).length;
            if (appLovinAd2 == null) {
                return;
            }
        } else if (this.f1898 == null) {
            return;
        }
        LogUtils.LogDebug(m1552(25, 123, (char) 38341).intern(), m1552(9, IronSourceError.ERROR_CODE_INVALID_KEY_VALUE, (char) 0).intern());
        JSONObject jSONObject = new JSONObject();
        switch (this.f1903 != null ? '\b' : ')') {
            case ')':
                break;
            default:
                int i2 = f1895 + 37;
                f1896 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                    case 1:
                        getAgent().copyJSONEntries(jSONObject, this.f1903);
                        break;
                    default:
                        getAgent().copyJSONEntries(jSONObject, this.f1903);
                        int length2 = objArr.length;
                        break;
                }
                break;
        }
        sendEvent(this.EVENT_AD_CLOSED, m1564(appLovinAd, jSONObject));
        this.f1898 = null;
        this.f1897 = null;
        this.f1908 = false;
        this.f1906 = false;
        this.f1904 = null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private AdViewController m1536(AppLovinAdView appLovinAdView) {
        int i = f1895 + 97;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            AdViewController adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26 = safedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26(appLovinAdView);
            int i2 = f1896 + 113;
            f1895 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26;
        } catch (Throwable th) {
            try {
                Field firstFieldOfType = getAgent().getFirstFieldOfType(appLovinAdView, AdViewController.class);
                firstFieldOfType.setAccessible(true);
                return (AdViewController) firstFieldOfType.get(appLovinAdView);
            } catch (Exception e) {
                getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(44, 663, (char) 0).intern()).append(e.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e);
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0058  */
    /* JADX WARN: Code duplicated, block: B:18:0x006c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0081  */
    /* JADX WARN: Code duplicated, block: B:22:0x0086  */
    /* JADX WARN: Code duplicated, block: B:34:0x0121  */
    /* JADX WARN: Code duplicated, block: B:42:0x014a  */
    /* JADX WARN: Code duplicated, block: B:46:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0122, code lost:
    
        if (r2 != false) goto L36;
     */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m1568(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.applovin.a.m1568(java.lang.String):boolean");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m1544(AppLovinAd appLovinAd) {
        switch (appLovinAd != null ? (char) 0 : (char) 1) {
            case 1:
                return false;
            default:
                int i = f1896 + 121;
                f1895 = i % 128;
                if (i % 2 == 0) {
                }
                switch (safedk_AppLovinAd_getSize_ab005225057c9c8b992e6c922065b994(appLovinAd) != safedk_getSField_AppLovinAdSize_BANNER_514538f6269c34a03a35d696a98a3a50() ? (char) 0 : (char) 1) {
                    case 0:
                        int i2 = f1896 + 23;
                        f1895 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                        switch (safedk_AppLovinAd_getSize_ab005225057c9c8b992e6c922065b994(appLovinAd) != safedk_getSField_AppLovinAdSize_LEADER_067e82d452be8d66aa4674a0cff430f0() ? (char) 18 : '\t') {
                            case 18:
                                switch (safedk_AppLovinAd_getSize_ab005225057c9c8b992e6c922065b994(appLovinAd) == safedk_getSField_AppLovinAdSize_MREC_7c6a1e5f6e251b2c28272b34c98d07db() ? ',' : 'S') {
                                    case ',':
                                        break;
                                    default:
                                        return false;
                                }
                                break;
                        }
                        break;
                }
                return true;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private AppLovinAd m1537(WebView webView) {
        Object obj = null;
        int i = f1895 + 65;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            Field firstFieldOfType = getAgent().getFirstFieldOfType(webView, AppLovinAd.class);
            firstFieldOfType.setAccessible(true);
            AppLovinAd appLovinAd = (AppLovinAd) firstFieldOfType.get(webView);
            int i2 = f1895 + 61;
            f1896 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    super.hashCode();
                    return appLovinAd;
                default:
                    return appLovinAd;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(46, 910, (char) 50076).intern()).append(e.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e);
            return null;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m1564(AppLovinAd appLovinAd, JSONObject jSONObject) {
        boolean z;
        String strIntern;
        Integer numValueOf = null;
        try {
            jSONObject.put(m1552(8, 956, (char) 0).intern(), safedk_AppLovinAd_getType_0838b96f442669c192fca8753194b51f(appLovinAd));
            jSONObject.put(m1552(8, 964, (char) 33851).intern(), safedk_AppLovinAd_getSize_ab005225057c9c8b992e6c922065b994(appLovinAd));
            jSONObject.put(m1552(9, 972, (char) 42864).intern(), safedk_AppLovinAd_isVideoAd_a4db052c83ac0e5682cf94dd99e47523(appLovinAd));
            String strIntern2 = m1552(6, 981, (char) 44391).intern();
            JSONObject jSONObjectM1527 = m1527(appLovinAd);
            switch (jSONObjectM1527 == null ? '\f' : (char) 4) {
                case 4:
                    if (jSONObjectM1527.length() != 0) {
                        z = false;
                        break;
                    }
                default:
                    z = true;
                    break;
            }
            jSONObject.put(strIntern2, !z ? jSONObjectM1527.optString(m1552(5, 1043, (char) 0).intern(), null) : String.valueOf(safedk_AppLovinAd_getAdIdNumber_9ed166923ec506f6605e4346607b3a1b(appLovinAd)));
            String strIntern3 = m1552(11, 987, (char) 9436).intern();
            switch (m1544(appLovinAd) ? ')' : (char) 31) {
                case 31:
                    switch (this.f1897 != null ? '0' : (char) 2) {
                        case '0':
                            int i = f1895 + 73;
                            f1896 = i % 128;
                            if (i % 2 == 0) {
                                strIntern = this.f1897;
                            } else {
                                strIntern = this.f1897;
                                Object obj = null;
                                super.hashCode();
                            }
                            break;
                        default:
                            strIntern = m1552(4, 998, (char) 0).intern();
                            int i2 = f1896 + 79;
                            f1895 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            break;
                    }
                    break;
                default:
                    int i3 = f1896 + 29;
                    f1895 = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 60 / 0;
                    }
                    strIntern = null;
                    break;
            }
            jSONObject.put(strIntern3, strIntern);
            jSONObject.put(m1552(8, 1002, (char) 22133).intern(), m1560(appLovinAd));
            Advertising.AdType adTypeM1561 = m1561(appLovinAd);
            jSONObject.put(this.EVENT_KEY_AD_HASH, Integer.toHexString(appLovinAd.hashCode()));
            String str = this.EVENT_KEY_AD_TYPE;
            switch (adTypeM1561 != null ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i5 = f1895 + 23;
                    f1896 = i5 % 128;
                    switch (i5 % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            numValueOf = Integer.valueOf(adTypeM1561.getValue());
                            int i6 = 65 / 0;
                            break;
                        default:
                            numValueOf = Integer.valueOf(adTypeM1561.getValue());
                            break;
                    }
                    break;
            }
            jSONObject.put(str, numValueOf);
            jSONObject.put(this.EVENT_KEY_INTEGRATION, getConnector().getConnectorName());
            jSONObject.put(this.EVENT_KEY_IV, m1552(5, PointerIconCompat.TYPE_ALIAS, (char) 59326).intern());
            jSONObject.put(this.EVENT_KEY_SIV, getConnector().getSdkVersion());
            if (!jSONObject.has(this.EVENT_KEY_CLICK_URL)) {
                int i7 = f1895 + 107;
                f1896 = i7 % 128;
                if (i7 % 2 != 0) {
                }
                String strM1525 = m1525(appLovinAd);
                switch (!TextUtils.isEmpty(strM1525) ? (char) 0 : (char) 1) {
                    default:
                        int i8 = f1895 + 13;
                        f1896 = i8 % 128;
                        if (i8 % 2 != 0) {
                        }
                        jSONObject.put(this.EVENT_KEY_CLICK_URL, strM1525);
                    case 1:
                        return jSONObject;
                }
            }
        } catch (Throwable th) {
            getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(28, PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW, (char) 0).intern()).append(th.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), th);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String m1562(AppLovinAd appLovinAd) {
        String firstString;
        Object obj = null;
        boolean z = true;
        JSONObject jSONObjectM1527 = m1527(appLovinAd);
        switch (jSONObjectM1527 != null ? '!' : (char) 15) {
            case '!':
                switch (jSONObjectM1527.length() == 0 ? (char) 0 : (char) 1) {
                    case 0:
                        break;
                    default:
                        z = false;
                        break;
                }
                break;
        }
        if (z) {
            firstString = getAgent().getFirstString(appLovinAd, m1552(40, 1066, (char) 0).intern());
            int i = f1896 + 125;
            f1895 = i % 128;
            if (i % 2 == 0) {
            }
        } else {
            firstString = jSONObjectM1527.optString(m1552(18, 1048, (char) 16102).intern(), null);
            int i2 = f1896 + 75;
            f1895 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 30 : 'Q') {
                default:
                    super.hashCode();
                case 'Q':
                    return firstString;
            }
        }
        return firstString;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private String m1525(AppLovinAd appLovinAd) {
        String strM1569;
        int i;
        int i2 = f1895 + 59;
        f1896 = i2 % 128;
        if (i2 % 2 == 0) {
            strM1569 = m1569(appLovinAd);
            switch (TextUtils.isEmpty(strM1569) ? '\t' : 'K') {
                case '\t':
                    strM1569 = m1570(appLovinAd);
                    i = f1895 + 49;
                    f1896 = i % 128;
                    if (i % 2 != 0) {
                    }
                    break;
            }
        } else {
            strM1569 = m1569(appLovinAd);
            boolean zIsEmpty = TextUtils.isEmpty(strM1569);
            Object obj = null;
            super.hashCode();
            switch (zIsEmpty ? (char) 1 : (char) 0) {
                case 1:
                    strM1569 = m1570(appLovinAd);
                    i = f1895 + 49;
                    f1896 = i % 128;
                    if (i % 2 != 0) {
                    }
                    break;
            }
        }
        if (!TextUtils.isEmpty(strM1569)) {
            return strM1569;
        }
        int i3 = f1895 + 59;
        f1896 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return m1534(appLovinAd);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private String m1569(AppLovinAd appLovinAd) {
        Object[] objArr;
        Object[] objArr2 = null;
        Object[] objArr3 = 0;
        JSONObject jSONObjectM1527 = m1527(appLovinAd);
        switch (jSONObjectM1527 != null ? 'H' : '#') {
            case '#':
                objArr = true;
                break;
            default:
                int i = f1895 + 109;
                f1896 = i % 128;
                switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        int length = jSONObjectM1527.length();
                        int length2 = (objArr3 == true ? 1 : 0).length;
                        switch (length == 0 ? '@' : 'Z') {
                            case '@':
                                objArr = true;
                                break;
                            default:
                                objArr = false;
                                break;
                        }
                        break;
                    default:
                        if (jSONObjectM1527.length() != 0) {
                            objArr = false;
                        } else {
                            objArr = true;
                        }
                        break;
                }
                break;
        }
        if (objArr == true) {
            int i2 = f1895 + 55;
            f1896 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                case 0:
                    return null;
                default:
                    int i3 = 0 / 0;
                    return null;
            }
        }
        String strOptString = jSONObjectM1527.optString(m1552(9, 1106, (char) 58141).intern());
        int i4 = f1896 + 21;
        f1895 = i4 % 128;
        if (i4 % 2 != 0) {
            return strOptString;
        }
        int length3 = objArr2.length;
        return strOptString;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private JSONObject m1527(AppLovinAd appLovinAd) {
        int i;
        boolean z;
        JSONObject jSONObjectM1528 = m1528(appLovinAd);
        if (jSONObjectM1528 != null) {
            switch (jSONObjectM1528.length() == 0 ? (char) 1 : (char) 0) {
                case 0:
                    int i2 = f1896 + 105;
                    f1895 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    z = false;
                    break;
                default:
                    i = f1895 + 25;
                    f1896 = i % 128;
                    if (i % 2 == 0) {
                        z = true;
                    } else {
                        z = true;
                    }
                    break;
            }
        } else {
            i = f1895 + 25;
            f1896 = i % 128;
            if (i % 2 == 0) {
                z = true;
            } else {
                z = true;
            }
        }
        switch (z ? (char) 31 : (char) 19) {
            case 31:
                Field firstFieldOfType = getAgent().getFirstFieldOfType((Class) appLovinAd.getClass(), AppLovinAd.class);
                switch (firstFieldOfType == null ? (char) 1 : (char) 0) {
                    case 1:
                        break;
                    default:
                        try {
                            return m1528((AppLovinAd) firstFieldOfType.get(appLovinAd));
                        } catch (IllegalAccessException e) {
                            return jSONObjectM1528;
                        }
                }
                break;
        }
        return jSONObjectM1528;
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private JSONObject m1528(AppLovinAd appLovinAd) {
        boolean z;
        int i = f1896 + 47;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            Field firstFieldOfType = getAgent().getFirstFieldOfType(appLovinAd.getClass(), JSONObject.class, 0, true, 0, 0, true, -1);
            int i2 = 1;
            while (true) {
                switch (firstFieldOfType != null ? (char) 28 : '&') {
                    case 28:
                        int i3 = f1895 + 111;
                        f1896 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        JSONObject jSONObject = (JSONObject) firstFieldOfType.get(appLovinAd);
                        switch (jSONObject != null ? '\r' : 'J') {
                            case '\r':
                                int i4 = f1896 + 3;
                                f1895 = i4 % 128;
                                if (i4 % 2 == 0) {
                                }
                                switch (jSONObject.length() == 0 ? (char) 26 : 'b') {
                                    case 'b':
                                        z = false;
                                        break;
                                    default:
                                        break;
                                }
                            default:
                                z = true;
                                break;
                        }
                        if (!z) {
                            int i5 = f1895 + 15;
                            f1896 = i5 % 128;
                            if (i5 % 2 != 0) {
                            }
                            if (jSONObject.has(m1552(5, 1043, (char) 0).intern())) {
                                int i6 = f1895 + 51;
                                f1896 = i6 % 128;
                                switch (i6 % 2 != 0 ? (char) 0 : (char) 1) {
                                    case 0:
                                        int i7 = 13 / 0;
                                        return jSONObject;
                                    default:
                                        return jSONObject;
                                }
                            }
                        }
                        int i8 = i2 + 1;
                        firstFieldOfType = getAgent().getFirstFieldOfType(appLovinAd.getClass(), JSONObject.class, i2, true, 0, 0, true, -1);
                        i2 = i8;
                        break;
                    default:
                        break;
                }
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(29, 1115, (char) 0).intern()).append(e.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static String m1570(AppLovinAd appLovinAd) {
        int i = f1896 + 77;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            String string = appLovinAd.toString();
            String strSubstring = string.substring(string.indexOf(m1552(20, 1144, (char) 53567).intern()));
            String strSubstring2 = strSubstring.substring(strSubstring.indexOf(m1552(1, 1164, (char) 0).intern()));
            String strSubstring3 = strSubstring2.substring(1, strSubstring2.indexOf(m1552(2, 1165, (char) 23728).intern()));
            int i2 = f1896 + 95;
            f1895 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return strSubstring3;
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0093  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098 A[Catch: Exception -> 0x0127, TRY_LEAVE, TryCatch #0 {Exception -> 0x0127, blocks: (B:23:0x0069, B:26:0x0085, B:27:0x0088, B:30:0x0095, B:31:0x0098, B:41:0x00e0, B:42:0x00e8, B:37:0x00ba), top: B:60:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00af  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d4 A[PHI: r0
      0x00d4: PHI (r0v12 java.lang.String) = (r0v11 java.lang.String), (r0v18 java.lang.String) binds: [B:38:0x00d2, B:26:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e0 A[Catch: Exception -> 0x0127, TRY_ENTER, TryCatch #0 {Exception -> 0x0127, blocks: (B:23:0x0069, B:26:0x0085, B:27:0x0088, B:30:0x0095, B:31:0x0098, B:41:0x00e0, B:42:0x00e8, B:37:0x00ba), top: B:60:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8 A[Catch: Exception -> 0x0127, TRY_LEAVE, TryCatch #0 {Exception -> 0x0127, blocks: (B:23:0x0069, B:26:0x0085, B:27:0x0088, B:30:0x0095, B:31:0x0098, B:41:0x00e0, B:42:0x00e8, B:37:0x00ba), top: B:60:0x0069 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x011d  */
    /* JADX WARN: Code duplicated, block: B:56:0x011f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private String m1534(AppLovinAd appLovinAd) {
        boolean z;
        String strM1547;
        int i;
        URI uri;
        char c2;
        char c3;
        int i2;
        Object obj = null;
        JSONObject jSONObjectM1527 = m1527(appLovinAd);
        if (jSONObjectM1527 != null) {
            switch (jSONObjectM1527.length() == 0 ? 'b' : (char) 29) {
                case 29:
                    z = false;
                    break;
                default:
                    z = true;
                    break;
            }
        } else {
            z = true;
        }
        if (!z) {
            String strM1548 = m1547(jSONObjectM1527.optString(m1552(4, 1167, (char) 0).intern()));
            int i3 = f1895 + 35;
            f1896 = i3 % 128;
            switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                case 0:
                    return strM1548;
                default:
                    super.hashCode();
                    return strM1548;
            }
        }
        for (Field field : appLovinAd.getClass().getDeclaredFields()) {
            if (field.getType().equals(String.class)) {
                int i4 = f1896 + 37;
                f1895 = i4 % 128;
                if (i4 % 2 == 0) {
                    field.setAccessible(true);
                    try {
                        strM1547 = (String) field.get(appLovinAd);
                        switch (strM1547.contains(m1552(4, 24258, (char) 59469).intern()) ? 'c' : 'K') {
                            case 'c':
                                i = f1895 + 103;
                                f1896 = i % 128;
                                if (i % 2 != 0) {
                                    strM1547 = m1547(strM1547);
                                    int i5 = 3 / 0;
                                } else {
                                    strM1547 = m1547(strM1547);
                                }
                                break;
                        }
                        uri = new URI(strM1547);
                        if (uri.getHost() != null) {
                            c2 = 27;
                        } else {
                            c2 = ';';
                        }
                        switch (c2) {
                            case ';':
                                continue;
                            default:
                                if (uri.getHost().contains(m1552(12, 1176, (char) 0).intern())) {
                                    c3 = 1;
                                } else {
                                    c3 = 0;
                                }
                                switch (c3) {
                                    case 0:
                                        i2 = f1896 + 21;
                                        f1895 = i2 % 128;
                                        if (i2 % 2 == 0) {
                                        }
                                        return strM1547;
                                }
                        }
                    } catch (Exception e) {
                    }
                } else {
                    field.setAccessible(true);
                    strM1547 = (String) field.get(appLovinAd);
                    if (strM1547.contains(m1552(5, 1171, (char) 59469).intern())) {
                        i = f1895 + 103;
                        f1896 = i % 128;
                        if (i % 2 != 0) {
                            strM1547 = m1547(strM1547);
                            int i6 = 3 / 0;
                        } else {
                            strM1547 = m1547(strM1547);
                        }
                    }
                    uri = new URI(strM1547);
                    if (uri.getHost() != null) {
                        c2 = 27;
                    } else {
                        c2 = ';';
                    }
                    switch (c2) {
                        case ';':
                            continue;
                        default:
                            if (uri.getHost().contains(m1552(12, 1176, (char) 0).intern())) {
                                c3 = 0;
                            } else {
                                c3 = 1;
                            }
                            switch (c3) {
                                case 0:
                                    i2 = f1896 + 21;
                                    f1895 = i2 % 128;
                                    if (i2 % 2 == 0) {
                                    }
                                    return strM1547;
                            }
                    }
                }
            }
        }
        int i7 = f1896 + 25;
        f1895 = i7 % 128;
        if (i7 % 2 != 0) {
            return null;
        }
        super.hashCode();
        return null;
    }

    /* JADX WARN: Switch 'out' block B:8:0x0024 for B:10:0x0027 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m1547(String str) {
        Object obj = null;
        int i = f1895 + 113;
        f1896 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1552(6, 1188, (char) 0).intern();
        int iIndexOf = str.indexOf(strIntern);
        switch (iIndexOf < 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = f1895 + 103;
                f1896 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                return null;
        }
        while (true) {
            switch (iIndexOf > 0 ? (char) 0 : (char) 1) {
                case 0:
                    int length = strIntern.length() + iIndexOf;
                    int iIndexOf2 = str.indexOf(34, length);
                    String strSubstring = str.substring(length, iIndexOf2);
                    if (!strSubstring.contains(m1552(25, 1194, (char) 0).intern())) {
                        int i3 = f1895 + 103;
                        f1896 = i3 % 128;
                        if (i3 % 2 == 0) {
                            return strSubstring;
                        }
                        super.hashCode();
                        return strSubstring;
                    }
                    iIndexOf = str.indexOf(strIntern, iIndexOf2);
                    break;
                    break;
                default:
                    return str;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (safedk_AppLovinAdType_equals_21fa963d075ee17762f6cda50a7383fb(safedk_AppLovinAd_getType_0838b96f442669c192fca8753194b51f(r4), safedk_getSField_AppLovinAdType_INCENTIVIZED_ad1488da990fb9ebdd0239f639f8eea3()) != false) goto L19;
     */
    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.soomla.traceback.Advertising.AdType m1561(com.applovin.sdk.AppLovinAd r4) {
        /*
            r2 = 1
            r1 = 0
            if (r4 == 0) goto L68
            r0 = r1
        L5:
            switch(r0) {
                case 1: goto L29;
                default: goto L8;
            }
        L8:
            int r0 = com.soomla.traceback.integrations.applovin.a.f1895
            int r0 = r0 + 35
            int r3 = r0 % 128
            com.soomla.traceback.integrations.applovin.a.f1896 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L42
            com.applovin.sdk.AppLovinAdType r0 = safedk_AppLovinAd_getType_0838b96f442669c192fca8753194b51f(r4)
            com.applovin.sdk.AppLovinAdType r3 = safedk_getSField_AppLovinAdType_INCENTIVIZED_ad1488da990fb9ebdd0239f639f8eea3()
            boolean r0 = safedk_AppLovinAdType_equals_21fa963d075ee17762f6cda50a7383fb(r0, r3)
            r3 = 0
            super.hashCode()
            if (r0 == 0) goto L66
        L26:
            switch(r1) {
                case 0: goto L50;
                default: goto L29;
            }
        L29:
            boolean r0 = m1544(r4)
            if (r0 == 0) goto L63
            int r0 = com.soomla.traceback.integrations.applovin.a.f1895
            int r0 = r0 + 1
            int r1 = r0 % 128
            com.soomla.traceback.integrations.applovin.a.f1896 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L60
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.BANNER
            r1 = 22
            int r1 = r1 / 0
        L41:
            return r0
        L42:
            com.applovin.sdk.AppLovinAdType r0 = safedk_AppLovinAd_getType_0838b96f442669c192fca8753194b51f(r4)
            com.applovin.sdk.AppLovinAdType r1 = safedk_getSField_AppLovinAdType_INCENTIVIZED_ad1488da990fb9ebdd0239f639f8eea3()
            boolean r0 = safedk_AppLovinAdType_equals_21fa963d075ee17762f6cda50a7383fb(r0, r1)
            if (r0 == 0) goto L29
        L50:
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.REWARDED_VIDEO
            int r1 = com.soomla.traceback.integrations.applovin.a.f1895
            int r1 = r1 + 67
            int r2 = r1 % 128
            com.soomla.traceback.integrations.applovin.a.f1896 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L5e
        L5e:
        L5f:
            goto L41
        L60:
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.BANNER
            goto L41
        L63:
            com.soomla.traceback.Advertising$AdType r0 = com.soomla.traceback.Advertising.AdType.INTERSTITIAL
            goto L41
        L66:
            r1 = r2
            goto L26
        L68:
            r0 = r2
            goto L5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.applovin.a.m1561(com.applovin.sdk.AppLovinAd):com.soomla.traceback.Advertising$AdType");
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[Catch: IllegalAccessException -> 0x00b7, PHI: r0
      0x0064: PHI (r0v45 java.lang.reflect.Field) = (r0v17 java.lang.reflect.Field), (r0v46 java.lang.reflect.Field) binds: [B:31:0x0084, B:26:0x0062] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {IllegalAccessException -> 0x00b7, blocks: (B:25:0x0055, B:27:0x0064, B:33:0x0087, B:35:0x008f, B:39:0x00a7, B:43:0x00ed, B:44:0x00fe, B:46:0x0106, B:48:0x0126, B:30:0x0077), top: B:59:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x0086  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f A[Catch: IllegalAccessException -> 0x00b7, TRY_LEAVE, TryCatch #0 {IllegalAccessException -> 0x00b7, blocks: (B:25:0x0055, B:27:0x0064, B:33:0x0087, B:35:0x008f, B:39:0x00a7, B:43:0x00ed, B:44:0x00fe, B:46:0x0106, B:48:0x0126, B:30:0x0077), top: B:59:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe A[Catch: IllegalAccessException -> 0x00b7, TryCatch #0 {IllegalAccessException -> 0x00b7, blocks: (B:25:0x0055, B:27:0x0064, B:33:0x0087, B:35:0x008f, B:39:0x00a7, B:43:0x00ed, B:44:0x00fe, B:46:0x0106, B:48:0x0126, B:30:0x0077), top: B:59:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0106 A[Catch: IllegalAccessException -> 0x00b7, TryCatch #0 {IllegalAccessException -> 0x00b7, blocks: (B:25:0x0055, B:27:0x0064, B:33:0x0087, B:35:0x008f, B:39:0x00a7, B:43:0x00ed, B:44:0x00fe, B:46:0x0106, B:48:0x0126, B:30:0x0077), top: B:59:0x0055 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x013b  */
    /* JADX WARN: Code duplicated, block: B:55:0x0145  */
    /* JADX WARN: Code duplicated, block: B:57:0x014b  */
    /* JADX WARN: Code duplicated, block: B:58:0x014d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0070 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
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
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private void m1543(final java.lang.Object r11, int r12, java.util.Set<java.lang.Object> r13) {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.applovin.a.m1543(java.lang.Object, int, java.util.Set):void");
    }

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static String m1560(AppLovinAd appLovinAd) {
        Object[] objArr = null;
        int i = f1896 + 89;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            String strSafedk_AppLovinAd_getZoneId_01ed1a514730957962eec6c7257a5ed3 = safedk_AppLovinAd_getZoneId_01ed1a514730957962eec6c7257a5ed3(appLovinAd);
            int i2 = f1896 + 63;
            f1895 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 27 : 'E') {
                case 27:
                    int length = objArr.length;
                    return strSafedk_AppLovinAd_getZoneId_01ed1a514730957962eec6c7257a5ed3;
                default:
                    return strSafedk_AppLovinAd_getZoneId_01ed1a514730957962eec6c7257a5ed3;
            }
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class d implements AppLovinAdDisplayListener {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private AppLovinAdDisplayListener f1958;

        public static void safedk_AppLovinAdDisplayListener_adDisplayed_ea2096108d5e4a33bd573c504586f6d1(AppLovinAdDisplayListener p0, AppLovinAd p1) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdDisplayListener;->adDisplayed(Lcom/applovin/sdk/AppLovinAd;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdDisplayListener;->adDisplayed(Lcom/applovin/sdk/AppLovinAd;)V");
                p0.adDisplayed(p1);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdDisplayListener;->adDisplayed(Lcom/applovin/sdk/AppLovinAd;)V");
            }
        }

        public static void safedk_AppLovinAdDisplayListener_adHidden_94670969503c9f4dec490de707016efd(AppLovinAdDisplayListener p0, AppLovinAd p1) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdDisplayListener;->adHidden(Lcom/applovin/sdk/AppLovinAd;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdDisplayListener;->adHidden(Lcom/applovin/sdk/AppLovinAd;)V");
                p0.adHidden(p1);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdDisplayListener;->adHidden(Lcom/applovin/sdk/AppLovinAd;)V");
            }
        }

        d(AppLovinAdDisplayListener appLovinAdDisplayListener) {
            this.f1958 = appLovinAdDisplayListener;
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public final void adDisplayed(final AppLovinAd appLovinAd) {
            a.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.d.3
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    a.m1566(a.this, appLovinAd);
                }
            });
            if (this.f1958 != null) {
                safedk_AppLovinAdDisplayListener_adDisplayed_ea2096108d5e4a33bd573c504586f6d1(this.f1958, appLovinAd);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public final void adHidden(final AppLovinAd appLovinAd) {
            a.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.d.1
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    a.m1540(a.this, appLovinAd);
                }
            });
            if (this.f1958 != null) {
                safedk_AppLovinAdDisplayListener_adHidden_94670969503c9f4dec490de707016efd(this.f1958, appLovinAd);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class b implements AppLovinAdClickListener {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private AppLovinAdClickListener f1942;

        public static void safedk_AppLovinAdClickListener_adClicked_2515a54b8a3276959538a92788591dcf(AppLovinAdClickListener p0, AppLovinAd p1) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdClickListener;->adClicked(Lcom/applovin/sdk/AppLovinAd;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdClickListener;->adClicked(Lcom/applovin/sdk/AppLovinAd;)V");
                p0.adClicked(p1);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdClickListener;->adClicked(Lcom/applovin/sdk/AppLovinAd;)V");
            }
        }

        b(AppLovinAdClickListener appLovinAdClickListener) {
            this.f1942 = appLovinAdClickListener;
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public final void adClicked(final AppLovinAd appLovinAd) {
            a.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.b.3

                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static int[] f1944;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static int f1945;

                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static int f1946;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/a$b$3;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/a$b$3;-><clinit>()V");
                        safedk_a$b$3_clinit_51809791796a0ce15d7aaf378c26a653();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/a$b$3;-><clinit>()V");
                    }
                }

                static void safedk_a$b$3_clinit_51809791796a0ce15d7aaf378c26a653() {
                    f1946 = 0;
                    f1945 = 1;
                    f1944 = new int[]{1230946103, 1322100996, 485059385, 1322065148, -1217775359, 756377029, 364761389, -1692545131, 1131416174, -655629614, 1762666450, 223490680, -843402145, -898032574, -1552797830, -1856543527, 2017305741, -1564457314};
                }

                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    if (a.m1545(appLovinAd) != Advertising.AdType.REWARDED_VIDEO) {
                        int i = f1945 + 91;
                        f1946 = i % 128;
                        if (i % 2 == 0) {
                            switch (!a.m1559(a.this) ? '\f' : '\r') {
                            }
                        } else {
                            int i2 = 17 / 0;
                            switch (!a.m1559(a.this) ? (char) 0 : (char) 1) {
                            }
                        }
                        JSONObject jSONObjectM1555 = a.m1555(a.this, appLovinAd);
                        try {
                            jSONObjectM1555.put(a.this.EVENT_KEY_CLICK_SOURCE, m1571(new int[]{-1190028057, -1636644720, -218995415, -1543641159}, 7).intern());
                        } catch (JSONException e) {
                        }
                        switch (a.m1530(a.this) == null ? (char) 0 : (char) 1) {
                            case 1:
                                int i3 = f1945 + 59;
                                f1946 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                a.this.getAgent().copyJSONEntries(jSONObjectM1555, a.m1530(a.this));
                                break;
                        }
                        a.this.sendEvent(a.this.EVENT_AD_CLICKED, jSONObjectM1555);
                        int i4 = f1946 + 33;
                        f1945 = i4 % 128;
                        if (i4 % 2 == 0) {
                        }
                    }
                }

                /* JADX WARN: Switch 'out' block B:7:0x0026 for B:10:0x002b already processed. Defaulting to fallback option. */
                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static String m1571(int[] iArr, int i) {
                    int i2 = 0;
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f1944.clone();
                    int i3 = f1945 + 17;
                    f1946 = i3 % 128;
                    switch (i3 % 2 != 0 ? '\f' : '8') {
                    }
                    while (true) {
                        switch (i2 < iArr.length ? 'W' : (char) 4) {
                            case 'W':
                                int i4 = f1945 + 115;
                                f1946 = i4 % 128;
                                if (i4 % 2 != 0) {
                                }
                                cArr[0] = (char) (iArr[i2] >> 16);
                                cArr[1] = (char) iArr[i2];
                                cArr[2] = (char) (iArr[i2 + 1] >> 16);
                                cArr[3] = (char) iArr[i2 + 1];
                                com.soomla.traceback.integrations.applovin.b.m1575(cArr, iArr2, false);
                                cArr2[i2 << 1] = cArr[0];
                                cArr2[(i2 << 1) + 1] = cArr[1];
                                cArr2[(i2 << 1) + 2] = cArr[2];
                                cArr2[(i2 << 1) + 3] = cArr[3];
                                i2 += 2;
                                break;
                        }
                        return new String(cArr2, 0, i);
                    }
                }
            }, true);
            if (this.f1942 != null) {
                safedk_AppLovinAdClickListener_adClicked_2515a54b8a3276959538a92788591dcf(this.f1942, appLovinAd);
            }
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.integrations.applovin.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    class C0224a implements AppLovinAdVideoPlaybackListener {

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private AppLovinAdVideoPlaybackListener f1936;

        public static void safedk_AppLovinAdVideoPlaybackListener_videoPlaybackBegan_122f3be53b5bd6f1e17bcf87deeb8984(AppLovinAdVideoPlaybackListener p0, AppLovinAd p1) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;->videoPlaybackBegan(Lcom/applovin/sdk/AppLovinAd;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;->videoPlaybackBegan(Lcom/applovin/sdk/AppLovinAd;)V");
                p0.videoPlaybackBegan(p1);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;->videoPlaybackBegan(Lcom/applovin/sdk/AppLovinAd;)V");
            }
        }

        public static void safedk_AppLovinAdVideoPlaybackListener_videoPlaybackEnded_5ddb547d0eeabcbd255883ea04f7a80f(AppLovinAdVideoPlaybackListener p0, AppLovinAd p1, double p2, boolean p3) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;->videoPlaybackEnded(Lcom/applovin/sdk/AppLovinAd;DZ)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;->videoPlaybackEnded(Lcom/applovin/sdk/AppLovinAd;DZ)V");
                p0.videoPlaybackEnded(p1, p2, p3);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;->videoPlaybackEnded(Lcom/applovin/sdk/AppLovinAd;DZ)V");
            }
        }

        C0224a(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
            this.f1936 = appLovinAdVideoPlaybackListener;
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public final void videoPlaybackBegan(final AppLovinAd appLovinAd) {
            a.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.a.3
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    a.m1551(a.this);
                    a.m1566(a.this, appLovinAd);
                    a.this.sendEvent(a.this.EVENT_VIDEO_STARTED, a.m1555(a.this, appLovinAd));
                }
            });
            if (this.f1936 != null) {
                safedk_AppLovinAdVideoPlaybackListener_videoPlaybackBegan_122f3be53b5bd6f1e17bcf87deeb8984(this.f1936, appLovinAd);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public final void videoPlaybackEnded(final AppLovinAd appLovinAd, double d, final boolean z) {
            a.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.a.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    if (z) {
                        JSONObject jSONObject = new JSONObject();
                        if (a.m1530(a.this) != null) {
                            a.this.getAgent().copyJSONEntries(jSONObject, a.m1530(a.this));
                        }
                        a.m1549(a.this, a.this.EVENT_VIDEO_COMPLETED, appLovinAd, jSONObject);
                    }
                }
            });
            if (this.f1936 != null) {
                safedk_AppLovinAdVideoPlaybackListener_videoPlaybackEnded_5ddb547d0eeabcbd255883ea04f7a80f(this.f1936, appLovinAd, d, z);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class c implements AppLovinAdRewardListener {

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private AppLovinAdRewardListener f1950;

        public static void safedk_AppLovinAdRewardListener_userDeclinedToViewAd_be65897fc855e7f86837748b49312268(AppLovinAdRewardListener p0, AppLovinAd p1) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdRewardListener;->userDeclinedToViewAd(Lcom/applovin/sdk/AppLovinAd;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdRewardListener;->userDeclinedToViewAd(Lcom/applovin/sdk/AppLovinAd;)V");
                p0.userDeclinedToViewAd(p1);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdRewardListener;->userDeclinedToViewAd(Lcom/applovin/sdk/AppLovinAd;)V");
            }
        }

        public static void safedk_AppLovinAdRewardListener_userOverQuota_5af345ccf4745a5aad18a5fe6f41a5bd(AppLovinAdRewardListener p0, AppLovinAd p1, Map p2) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdRewardListener;->userOverQuota(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdRewardListener;->userOverQuota(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
                p0.userOverQuota(p1, p2);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdRewardListener;->userOverQuota(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
            }
        }

        public static void safedk_AppLovinAdRewardListener_userRewardRejected_b95435e1a74413140a4de057d99832fa(AppLovinAdRewardListener p0, AppLovinAd p1, Map p2) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdRewardListener;->userRewardRejected(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdRewardListener;->userRewardRejected(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
                p0.userRewardRejected(p1, p2);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdRewardListener;->userRewardRejected(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
            }
        }

        public static void safedk_AppLovinAdRewardListener_userRewardVerified_ee79691f03d8cbb621e5daede782f312(AppLovinAdRewardListener p0, AppLovinAd p1, Map p2) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdRewardListener;->userRewardVerified(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdRewardListener;->userRewardVerified(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
                p0.userRewardVerified(p1, p2);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdRewardListener;->userRewardVerified(Lcom/applovin/sdk/AppLovinAd;Ljava/util/Map;)V");
            }
        }

        public static void safedk_AppLovinAdRewardListener_validationRequestFailed_f9e54a9a4ca37b2fd341794ac814c9c2(AppLovinAdRewardListener p0, AppLovinAd p1, int p2) {
            Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/sdk/AppLovinAdRewardListener;->validationRequestFailed(Lcom/applovin/sdk/AppLovinAd;I)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/sdk/AppLovinAdRewardListener;->validationRequestFailed(Lcom/applovin/sdk/AppLovinAd;I)V");
                p0.validationRequestFailed(p1, p2);
                startTimeStats.stopMeasure("Lcom/applovin/sdk/AppLovinAdRewardListener;->validationRequestFailed(Lcom/applovin/sdk/AppLovinAd;I)V");
            }
        }

        c(AppLovinAdRewardListener appLovinAdRewardListener) {
            this.f1950 = appLovinAdRewardListener;
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public final void userRewardVerified(final AppLovinAd appLovinAd, final Map map) {
            a.this.onCallbackReceived(new CallbackSafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.c.4

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                private static int f1951;

                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                private static char[] f1952;

                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                private static long f1953;

                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                private static int f1954;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/applovin/a$c$4;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/applovin/a$c$4;-><clinit>()V");
                        safedk_a$c$4_clinit_42396b12adf8b519cac7b21484625694();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/applovin/a$c$4;-><clinit>()V");
                    }
                }

                static void safedk_a$c$4_clinit_42396b12adf8b519cac7b21484625694() {
                    f1951 = 0;
                    f1954 = 1;
                    f1953 = -857693557966694893L;
                    f1952 = new char[]{'r', 5750, 11345, 16984, 22590, 28219, 'a', 5758, 11337, 16972, 22562, 28203, 35914, 39519, 41063, 52849, 54289, 'c', 5734, 11348, 16971, 22569, 28209, 33809, 39676};
                }

                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    int i = f1954 + 119;
                    f1951 = i % 128;
                    if (i % 2 != 0) {
                    }
                    a.m1566(a.this, appLovinAd);
                    switch (a.m1526(a.this) ? (char) 1 : (char) 0) {
                        case 0:
                            int i2 = f1954 + 61;
                            f1951 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            a.m1529(a.this);
                            JSONObject jSONObjectM1555 = a.m1555(a.this, appLovinAd);
                            try {
                                jSONObjectM1555.put(m1572(0, 6, (char) 0).intern(), Double.parseDouble((String) map.get(m1572(6, 6, (char) 0).intern())));
                                jSONObjectM1555.put(m1572(12, 5, (char) 35896).intern(), (String) map.get(m1572(17, 8, (char) 0).intern()));
                                break;
                            } catch (Exception e) {
                            }
                            a.this.sendEvent(a.this.EVENT_AD_REWARDED, jSONObjectM1555);
                            break;
                    }
                }

                /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0013 already processed. Defaulting to fallback option. */
                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                private static String m1572(int i, int i2, char c) {
                    int i3 = 0;
                    char[] cArr = new char[i2];
                    int i4 = f1951 + 41;
                    f1954 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    while (true) {
                        switch (i3 < i2 ? (char) 1 : (char) 0) {
                            case 1:
                                cArr[i3] = (char) ((((long) f1952[i + i3]) ^ (((long) i3) * f1953)) ^ ((long) c));
                                int i5 = i3 + 1;
                                int i6 = f1951 + 115;
                                f1954 = i6 % 128;
                                if (i6 % 2 == 0) {
                                }
                                i3 = i5;
                                break;
                        }
                        String str = new String(cArr);
                        int i7 = f1951 + 61;
                        f1954 = i7 % 128;
                        switch (i7 % 2 == 0 ? 'O' : '4') {
                            default:
                                Object obj = null;
                                super.hashCode();
                            case '4':
                                return str;
                        }
                    }
                }
            });
            if (this.f1950 != null) {
                safedk_AppLovinAdRewardListener_userRewardVerified_ee79691f03d8cbb621e5daede782f312(this.f1950, appLovinAd, map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public final void userOverQuota(AppLovinAd appLovinAd, Map map) {
            if (this.f1950 != null) {
                safedk_AppLovinAdRewardListener_userOverQuota_5af345ccf4745a5aad18a5fe6f41a5bd(this.f1950, appLovinAd, map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public final void userRewardRejected(AppLovinAd appLovinAd, Map map) {
            if (this.f1950 != null) {
                safedk_AppLovinAdRewardListener_userRewardRejected_b95435e1a74413140a4de057d99832fa(this.f1950, appLovinAd, map);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public final void validationRequestFailed(AppLovinAd appLovinAd, int i) {
            if (this.f1950 != null) {
                safedk_AppLovinAdRewardListener_validationRequestFailed_f9e54a9a4ca37b2fd341794ac814c9c2(this.f1950, appLovinAd, i);
            }
        }

        @Override // com.applovin.sdk.AppLovinAdRewardListener
        public final void userDeclinedToViewAd(AppLovinAd appLovinAd) {
            if (this.f1950 != null) {
                safedk_AppLovinAdRewardListener_userDeclinedToViewAd_be65897fc855e7f86837748b49312268(this.f1950, appLovinAd);
            }
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        registerForEventOnMainThread(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1552(1, 0, (char) 0).intern()).append(m1552(28, 1, (char) 17553).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.4
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1539(a.this, (Activity) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(m1552(1, 0, (char) 0).intern()).append(m1552(28, 1, (char) 17553).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.10
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1567(a.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1552(1, 0, (char) 0).intern()).append(m1552(28, 1, (char) 17553).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.12
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1541(a.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1552(1, 0, (char) 0).intern()).append(m1552(28, 1, (char) 17553).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.13
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1565(a.this);
            }
        });
        registerForEvent(this.EVENT_ACTIVITY_CREATED, new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.11
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1532(a.this, (Activity) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1552(1, 0, (char) 0).intern()).append(m1552(26, 29, (char) 0).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.14
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1558(a.this, jSONObject, (WebView) getParam(0, objArr), (AppLovinAdView) getParam(1, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED_EXTRA).append(m1552(1, 0, (char) 0).intern()).append(m1552(26, 29, (char) 0).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.15
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1567(a.this, jSONObject);
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1552(1, 0, (char) 0).intern()).append(m1552(26, 29, (char) 0).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.17
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1533(a.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLOSED).append(m1552(1, 0, (char) 0).intern()).append(m1552(26, 29, (char) 0).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.16
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1557(a.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_DISPLAYED).append(m1552(1, 0, (char) 0).intern()).append(m1552(14, 55, (char) 64560).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.2
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1550(a.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        registerForEvent(new StringBuilder().append(this.EVENT_INTG_AD_CLICKED).append(m1552(1, 0, (char) 0).intern()).append(m1552(14, 55, (char) 64560).intern()).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.applovin.a.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                a.m1542(a.this, jSONObject, (WebView) getParam(0, objArr));
            }
        });
        int i = f1895 + 73;
        f1896 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1539(a aVar, Activity activity) {
        int i = f1896 + 97;
        f1895 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            Field firstFieldOfType = aVar.getAgent().getFirstFieldOfType(activity.getClass(), AppLovinAdView.class, 0, true, 0, 0, true, 3);
            firstFieldOfType.setAccessible(true);
            AppLovinAdView appLovinAdView = (AppLovinAdView) firstFieldOfType.get(activity);
            switch (appLovinAdView != null ? ',' : 'b') {
                case ',':
                    int i2 = f1896 + 67;
                    f1895 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    AdViewController adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26 = safedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26(appLovinAdView);
                    Field firstFieldOfType2 = aVar.getAgent().getFirstFieldOfType(adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26, AppLovinAdDisplayListener.class);
                    try {
                        firstFieldOfType2.setAccessible(true);
                        AppLovinAdDisplayListener appLovinAdDisplayListener = (AppLovinAdDisplayListener) firstFieldOfType2.get(adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26);
                        if (!(appLovinAdDisplayListener instanceof d)) {
                            safedk_AdViewController_setAdDisplayListener_a212e1be544748610af76eff4dad0096(adViewControllerSafedk_AppLovinAdView_getAdViewController_37981726e8799b7076415b7a51efef26, aVar.new d(appLovinAdDisplayListener));
                        }
                    } catch (Exception e) {
                    }
                    break;
            }
            aVar.runOnConnectorThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.9
                @Override // com.soomla.traceback.i.w
                public final void safeRun() throws Exception {
                    a.m1535(a.this, a.this.getAgent().currentTimeInMilis());
                    a.m1551(a.this);
                }
            });
        } catch (Exception e2) {
            aVar.getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(27, 419, (char) 0).intern()).append(e2.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:14:0x0030  */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    /* JADX WARN: Code duplicated, block: B:27:0x0072  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1567(a aVar, JSONObject jSONObject) {
        int i;
        AppLovinAd appLovinAd;
        int i2;
        AppLovinAd appLovinAd2;
        int i3;
        int i4 = f1896 + 39;
        f1895 = i4 % 128;
        if (i4 % 2 != 0) {
            switch (aVar.f1898 != null ? '-' : '%') {
                case '-':
                    i = f1895 + 45;
                    f1896 = i % 128;
                    if (i % 2 != 0) {
                    }
                    appLovinAd = aVar.f1898;
                    if (!aVar.f1906) {
                        aVar.f1906 = true;
                        aVar.f1904 = null;
                        aVar.postOnConnectorThread(aVar.new AnonymousClass8(jSONObject, appLovinAd));
                    }
                    break;
                default:
                    if (aVar.f1909 != null) {
                        aVar.f1904 = jSONObject;
                        break;
                    } else {
                        i2 = f1896 + 57;
                        f1895 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                        appLovinAd2 = aVar.f1909;
                        if (!aVar.f1906) {
                            aVar.f1906 = true;
                            aVar.f1904 = null;
                            aVar.postOnConnectorThread(aVar.new AnonymousClass8(jSONObject, appLovinAd2));
                            i3 = f1895 + 21;
                            f1896 = i3 % 128;
                            if (i3 % 2 != 0) {
                            }
                        }
                    }
                    break;
            }
        }
        int i5 = 50 / 0;
        switch (aVar.f1898 != null ? (char) 0 : (char) 1) {
            case 0:
                i = f1895 + 45;
                f1896 = i % 128;
                if (i % 2 != 0) {
                }
                appLovinAd = aVar.f1898;
                if (!aVar.f1906) {
                    aVar.f1906 = true;
                    aVar.f1904 = null;
                    aVar.postOnConnectorThread(aVar.new AnonymousClass8(jSONObject, appLovinAd));
                }
                break;
            default:
                if (aVar.f1909 != null) {
                    aVar.f1904 = jSONObject;
                    break;
                } else {
                    i2 = f1896 + 57;
                    f1895 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    appLovinAd2 = aVar.f1909;
                    if (!aVar.f1906) {
                        aVar.f1906 = true;
                        aVar.f1904 = null;
                        aVar.postOnConnectorThread(aVar.new AnonymousClass8(jSONObject, appLovinAd2));
                        i3 = f1895 + 21;
                        f1896 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1541(a aVar, JSONObject jSONObject) {
        aVar.f1900 = true;
        switch (aVar.m1568(jSONObject.optString(aVar.EVENT_KEY_CLICK_URL)) ? (char) 6 : '^') {
            case 6:
                LogUtils.LogDebug(m1552(25, 123, (char) 38341).intern(), m1552(10, 496, '`').intern());
                switch (aVar.f1903 != null ? (char) 11 : '`') {
                    case 11:
                        int i = f1895 + 67;
                        f1896 = i % 128;
                        if (i % 2 != 0) {
                        }
                        aVar.getAgent().copyJSONEntries(jSONObject, aVar.f1903);
                        int i2 = f1896 + 109;
                        f1895 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                        break;
                }
                aVar.sendEvent(aVar.EVENT_AD_CLICKED, aVar.m1564(aVar.f1898, jSONObject));
                int i3 = f1896 + 41;
                f1895 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1565(a aVar) {
        Object[] objArr = null;
        switch (aVar.f1898 != null ? (char) 19 : (char) 2) {
            case 2:
                break;
            default:
                int i = f1895 + 51;
                f1896 = i % 128;
                if (i % 2 != 0) {
                }
                aVar.m1531(aVar.f1898);
                break;
        }
        aVar.f1905 = false;
        aVar.f1906 = false;
        aVar.f1904 = null;
        int i2 = f1895 + 47;
        f1896 = i2 % 128;
        switch (i2 % 2 != 0 ? 'E' : '<') {
            case 'E':
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1532(a aVar, Activity activity) {
        int i;
        final AppLovinInterstitialAdDialog appLovinInterstitialAdDialog;
        int i2 = f1896 + 69;
        f1895 = i2 % 128;
        try {
            try {
                try {
                    try {
                        if (i2 % 2 != 0) {
                            switch (activity instanceof AppLovinInterstitialActivity ? 'B' : 'K') {
                            }
                            return;
                        }
                        boolean z = activity instanceof AppLovinInterstitialActivity;
                        Object[] objArr = null;
                        int length = objArr.length;
                        switch (z ? '[' : '$') {
                        }
                        return;
                        final Field firstFieldOfType = aVar.getAgent().getFirstFieldOfType(appLovinInterstitialAdDialog, AppLovinAdClickListener.class);
                        firstFieldOfType.setAccessible(true);
                        aVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.1
                            public static void safedk_AppLovinInterstitialAdDialog_setAdClickListener_45ef7dd7a6eb1f2bccd025ec99c20001(AppLovinInterstitialAdDialog p0, AppLovinAdClickListener p1) {
                                Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                                if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                                    p0.setAdClickListener(p1);
                                    startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdClickListener(Lcom/applovin/sdk/AppLovinAdClickListener;)V");
                                }
                            }

                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() throws Exception {
                                AppLovinAdClickListener appLovinAdClickListener = (AppLovinAdClickListener) firstFieldOfType.get(appLovinInterstitialAdDialog);
                                if (!(appLovinAdClickListener instanceof b)) {
                                    safedk_AppLovinInterstitialAdDialog_setAdClickListener_45ef7dd7a6eb1f2bccd025ec99c20001(appLovinInterstitialAdDialog, a.this.new b(appLovinAdClickListener));
                                }
                            }
                        });
                    } catch (Exception e) {
                        aVar.getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(32, FetchService.ACTION_ENQUEUE, (char) 24769).intern()).append(e.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e);
                    }
                    aVar.m1543(activity, 0, new HashSet<>());
                    int i3 = f1895 + 45;
                    f1896 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                } catch (Exception e2) {
                    aVar.getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(36, 383, (char) 45583).intern()).append(e2.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e2);
                }
                final Field firstFieldOfType2 = aVar.getAgent().getFirstFieldOfType(appLovinInterstitialAdDialog, AppLovinAdVideoPlaybackListener.class);
                firstFieldOfType2.setAccessible(true);
                aVar.postOnMainThread(new SafeRunnable() { // from class: com.soomla.traceback.integrations.applovin.a.3
                    public static void safedk_AppLovinInterstitialAdDialog_setAdVideoPlaybackListener_8b905c0f551bec2ca1c9e1080207757b(AppLovinInterstitialAdDialog p0, AppLovinAdVideoPlaybackListener p1) {
                        Logger.d("AppLovin|SafeDK: Call> Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                            p0.setAdVideoPlaybackListener(p1);
                            startTimeStats.stopMeasure("Lcom/applovin/adview/AppLovinInterstitialAdDialog;->setAdVideoPlaybackListener(Lcom/applovin/sdk/AppLovinAdVideoPlaybackListener;)V");
                        }
                    }

                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() throws Exception {
                        AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener = (AppLovinAdVideoPlaybackListener) firstFieldOfType2.get(appLovinInterstitialAdDialog);
                        if (!(appLovinAdVideoPlaybackListener instanceof C0224a)) {
                            safedk_AppLovinInterstitialAdDialog_setAdVideoPlaybackListener_8b905c0f551bec2ca1c9e1080207757b(appLovinInterstitialAdDialog, a.this.new C0224a(appLovinAdVideoPlaybackListener));
                        }
                    }
                });
            } catch (Exception e3) {
                aVar.getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(41, 342, (char) 4192).intern()).append(e3.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e3);
            }
            if (i % 2 == 0) {
                aVar.f1905 = true;
                Field firstFieldOfType3 = aVar.getAgent().getFirstFieldOfType(activity.getClass(), AppLovinInterstitialAdDialog.class, 0, false, 1, 1, true, 2);
                firstFieldOfType3.setAccessible(false);
                appLovinInterstitialAdDialog = (AppLovinInterstitialAdDialog) firstFieldOfType3.get(activity);
                if (appLovinInterstitialAdDialog == null) {
                    return;
                }
            } else {
                aVar.f1905 = true;
                Field firstFieldOfType4 = aVar.getAgent().getFirstFieldOfType(activity.getClass(), AppLovinInterstitialAdDialog.class, 0, false, 0, 0, true, 2);
                firstFieldOfType4.setAccessible(true);
                appLovinInterstitialAdDialog = (AppLovinInterstitialAdDialog) firstFieldOfType4.get(activity);
                if (appLovinInterstitialAdDialog == null) {
                    return;
                }
            }
            aVar.f1897 = aVar.m1546(appLovinInterstitialAdDialog);
            return;
        } catch (Exception e4) {
            aVar.getAgent().sendErrorForIntegration(m1552(25, 123, (char) 38341).intern(), new StringBuilder().append(m1552(25, 252, (char) 27565).intern()).append(e4.getLocalizedMessage()).toString(), m1552(8, 277, (char) 0).intern(), e4);
            return;
        }
        i = f1896 + 1;
        f1895 = i % 128;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1558(a aVar, JSONObject jSONObject, WebView webView, AppLovinAdView appLovinAdView) {
        JSONObject jSONObject2;
        AppLovinAd appLovinAd;
        Object obj = null;
        aVar.f1909 = aVar.m1537(webView);
        AppLovinAd appLovinAd2 = aVar.f1909;
        if (!aVar.f1906) {
            aVar.f1904 = aVar.m1554(appLovinAd2);
        }
        switch (!aVar.f1905 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                switch (aVar.f1909 != null ? (char) 3 : '_') {
                    case 3:
                        switch (safedk_AppLovinAd_getAdIdNumber_9ed166923ec506f6605e4346607b3a1b(aVar.f1909) != -1 ? (char) 1 : (char) 0) {
                            case 1:
                                int i = f1896 + 47;
                                f1895 = i % 128;
                                if (i % 2 == 0) {
                                }
                                LogUtils.LogDebug(m1552(25, 123, (char) 38341).intern(), m1552(19, 515, (char) 17361).intern());
                                aVar.f1899 = true;
                                aVar.f1897 = aVar.m1546(aVar.m1536(appLovinAdView));
                                aVar.f1903 = null;
                                aVar.sendEvent(aVar.EVENT_AD_DISPLAYED, aVar.m1564(aVar.f1909, jSONObject));
                                switch (aVar.f1904 == null ? (char) 1 : (char) 0) {
                                    case 1:
                                        break;
                                    default:
                                        int i2 = f1895 + 107;
                                        f1896 = i2 % 128;
                                        switch (i2 % 2 != 0 ? '4' : (char) 14) {
                                            case 14:
                                                jSONObject2 = aVar.f1904;
                                                appLovinAd = aVar.f1909;
                                                if (aVar.f1906) {
                                                }
                                                break;
                                            default:
                                                jSONObject2 = aVar.f1904;
                                                appLovinAd = aVar.f1909;
                                                boolean z = aVar.f1906;
                                                super.hashCode();
                                                if (z) {
                                                }
                                                break;
                                        }
                                        aVar.f1906 = true;
                                        aVar.f1904 = null;
                                        aVar.postOnConnectorThread(aVar.new AnonymousClass8(jSONObject2, appLovinAd));
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0076  */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1533(a aVar, JSONObject jSONObject, WebView webView) {
        int i;
        if (aVar.f1899) {
            aVar.f1900 = true;
            if (aVar.m1568(jSONObject.optString(aVar.EVENT_KEY_CLICK_URL))) {
                int i2 = f1895 + 61;
                f1896 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                    case 0:
                        LogUtils.LogDebug(m1552(25, 123, (char) 38341).intern(), m1552(17, 534, (char) 0).intern());
                        if (aVar.f1903 != null) {
                            aVar.getAgent().copyJSONEntries(jSONObject, aVar.f1903);
                            i = f1896 + 43;
                            f1895 = i % 128;
                            if (i % 2 == 0) {
                            }
                        }
                        break;
                    default:
                        LogUtils.LogDebug(m1552(11, 125, (char) 38341).intern(), m1552(5, 2300, (char) 0).intern());
                        switch (aVar.f1903 != null ? '\f' : '=') {
                            case '\f':
                                aVar.getAgent().copyJSONEntries(jSONObject, aVar.f1903);
                                i = f1896 + 43;
                                f1895 = i % 128;
                                if (i % 2 == 0) {
                                }
                                break;
                        }
                        break;
                }
                String str = aVar.EVENT_AD_CLICKED;
                AppLovinAd appLovinAdM1537 = aVar.m1537(webView);
                switch (appLovinAdM1537 != null ? 'C' : (char) 31) {
                    case 'C':
                        int i3 = f1895 + 65;
                        f1896 = i3 % 128;
                        if (i3 % 2 == 0) {
                            aVar.sendEvent(str, aVar.m1564(appLovinAdM1537, jSONObject));
                        } else {
                            aVar.sendEvent(str, aVar.m1564(appLovinAdM1537, jSONObject));
                            Object obj = null;
                            super.hashCode();
                        }
                        break;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1557(a aVar, JSONObject jSONObject, WebView webView) {
        Object obj = null;
        Object[] objArr = 0;
        switch (aVar.f1899 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i = f1895 + 1;
                f1896 = i % 128;
                switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                    case 1:
                        LogUtils.LogDebug(m1552(25, 123, (char) 38341).intern(), m1552(16, 551, (char) 0).intern());
                        aVar.f1899 = false;
                        if (aVar.f1903 != null) {
                            aVar.getAgent().copyJSONEntries(jSONObject, aVar.f1903);
                        }
                        break;
                    default:
                        LogUtils.LogDebug(m1552(115, 9, (char) 38341).intern(), m1552(101, 6155, (char) 0).intern());
                        aVar.f1899 = true;
                        if (aVar.f1903 != null) {
                            aVar.getAgent().copyJSONEntries(jSONObject, aVar.f1903);
                        }
                        break;
                }
                String str = aVar.EVENT_AD_CLOSED;
                AppLovinAd appLovinAdM1537 = aVar.m1537(webView);
                if (appLovinAdM1537 != null) {
                    int i2 = f1896 + 13;
                    f1895 = i2 % 128;
                    switch (i2 % 2 == 0 ? 'L' : '$') {
                        case '$':
                            aVar.sendEvent(str, aVar.m1564(appLovinAdM1537, jSONObject));
                            break;
                        default:
                            aVar.sendEvent(str, aVar.m1564(appLovinAdM1537, jSONObject));
                            int length = (objArr == true ? 1 : 0).length;
                            break;
                    }
                }
                aVar.f1897 = null;
                aVar.f1906 = false;
                aVar.f1904 = null;
                aVar.f1909 = null;
                break;
        }
        int i3 = f1896 + 111;
        f1895 = i3 % 128;
        if (i3 % 2 == 0) {
            super.hashCode();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1550(a aVar, JSONObject jSONObject, WebView webView) {
        AppLovinAd appLovinAdM1537;
        boolean z;
        int i;
        char c2;
        Object obj = null;
        int i2 = f1896 + 81;
        f1895 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                appLovinAdM1537 = aVar.m1537(webView);
                if (!m1544(appLovinAdM1537)) {
                    return;
                }
                break;
            default:
                appLovinAdM1537 = aVar.m1537(webView);
                boolean zM1544 = m1544(appLovinAdM1537);
                super.hashCode();
                if (!zM1544) {
                    return;
                }
                break;
        }
        String strM1562 = aVar.m1562(appLovinAdM1537);
        if (strM1562 != null) {
            int i3 = f1895 + 37;
            f1896 = i3 % 128;
            switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                case 0:
                    switch (!aVar.f1907.values().contains(strM1562) ? (char) 1 : (char) 0) {
                        case 1:
                            i = f1895 + 85;
                            f1896 = i % 128;
                            if (i % 2 != 0) {
                                c2 = '@';
                            } else {
                                c2 = 30;
                            }
                            switch (c2) {
                                case '@':
                                    z = true;
                                    break;
                                default:
                                    z = true;
                                    break;
                            }
                            break;
                        default:
                            z = false;
                            break;
                    }
                    break;
                default:
                    boolean zContains = aVar.f1907.values().contains(strM1562);
                    super.hashCode();
                    if (!zContains) {
                        i = f1895 + 85;
                        f1896 = i % 128;
                        if (i % 2 != 0) {
                            c2 = '@';
                        } else {
                            c2 = 30;
                        }
                        switch (c2) {
                            case '@':
                                z = true;
                                break;
                            default:
                                z = true;
                                break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                    break;
            }
        } else {
            z = false;
        }
        switch (z ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                aVar.getAgent().copyJSONEntries(jSONObject, aVar.m1554(appLovinAdM1537));
                aVar.f1907.put(webView, aVar.m1562(appLovinAdM1537));
                aVar.sendEvent(aVar.EVENT_AD_DISPLAYED, aVar.m1564(appLovinAdM1537, jSONObject));
                break;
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
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1542(com.soomla.traceback.integrations.applovin.a r7, org.json.JSONObject r8, android.webkit.WebView r9) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.integrations.applovin.a.m1542(com.soomla.traceback.integrations.applovin.a, org.json.JSONObject, android.webkit.WebView):void");
    }
}
