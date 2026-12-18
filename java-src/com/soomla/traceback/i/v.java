package com.soomla.traceback.i;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.support.v4.view.PointerIconCompat;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.gms.drive.MetadataChangeSet;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.AdAction;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.EventExpander;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.InstallBroadcastReceiver;
import com.soomla.traceback.JsContext;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LocalEventManager;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.OnValueReceivedListener;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.UidReadyCallback;
import com.soomla.traceback.UserAdActionsCallback;
import com.soomla.traceback.ViewFilter;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: ˎˎ, reason: contains not printable characters */
    private static char[] f1595;

    /* JADX INFO: renamed from: ˎˏ, reason: contains not printable characters */
    private static int f1596;

    /* JADX INFO: renamed from: ˏˎ, reason: contains not printable characters */
    private static int f1597;

    /* JADX INFO: renamed from: ͺॱ, reason: contains not printable characters */
    private static long f1598;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private af f1599;

    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    private boolean f1600;

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    private Thread f1605;

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    private x f1608;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private z f1609;

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    private ao f1610;

    /* JADX INFO: renamed from: ˊˋ, reason: contains not printable characters */
    private bm f1611;

    /* JADX INFO: renamed from: ˊᐝ, reason: contains not printable characters */
    private t f1613;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private av f1614;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private m f1617;

    /* JADX INFO: renamed from: ˋᐝ, reason: contains not printable characters */
    private bj f1618;

    /* JADX INFO: renamed from: ˌ, reason: contains not printable characters */
    private o f1619;

    /* JADX INFO: renamed from: ˍ, reason: contains not printable characters */
    private n f1620;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private ap f1622;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private Context f1623;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private Thread.UncaughtExceptionHandler f1624;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private l f1626;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private HandlerThread f1627;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private List<bl> f1628;

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    private Thread f1630;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private Handler f1632;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f1603 = false;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private boolean f1601 = false;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private boolean f1629 = false;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f1631 = false;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private ak f1612 = null;

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    private BlockingQueue<bl> f1606 = new PriorityBlockingQueue();

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    private az f1607 = null;

    /* JADX INFO: renamed from: ʼॱ, reason: contains not printable characters */
    private be f1602 = null;

    /* JADX INFO: renamed from: ʽॱ, reason: contains not printable characters */
    private bg f1604 = null;

    /* JADX INFO: renamed from: ˋˊ, reason: contains not printable characters */
    private boolean f1615 = false;

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    private final Set<String> f1616 = new HashSet();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private ae f1625 = new ae();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private aj f1621 = new aj();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v;-><clinit>()V");
            safedk_v_clinit_208d097c5b1d4f0b26c93bbc592e3b96();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v;-><clinit>()V");
        }
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    static void safedk_v_clinit_208d097c5b1d4f0b26c93bbc592e3b96() {
        f1597 = 0;
        f1596 = 1;
        f1598 = 6338202139101280208L;
        char[] cArr = new char[2694];
        ByteBuffer.wrap("\u0000C·±oÃ'\u0018ß%\u0097@N\u0092\u0006ß¾ãv5.Så\u0083\u009d¯Uâ\u0000S·\u009foï'=ß\f\u0097QNÀ\u0006ã¾ïv?.Må\u009c\u009d¡UÄ\r\u0012ÅQ}c4µìÂ¤\u0011\\#\u0014{\u0000C·±oÎ'Wß4\u00970N\u0089\u0006Þ¾év$.Iå\u0091\u009d¬Uù\r\u001aÅU} 4ýì\u0080¤#\\/\u0014\u007fË\u008d\u0083Ü;áó\u0004«Rb\u0091\u001a£Òõ\u008a\u0002BQúc±»i\u0080!\u0007Ù!\u0091cHÀ\u0000Ã¸èp%(Tß\u0094\u0097¯Oç\u0007\u000e¿\u001e<\f\u008bàS\u0090\u001bBãs«.rë:\u009d\u0082¾Jl\u0012\u001aÙÍ¡þi¬1TùOA6\büÐß\u0098N`s(=÷Ú¿\u008e\u0007»Ïv\u0097_^Æ&ñî¦¶K~\u0006Æ>\u008dãU\u0096\u001dUåz\u00ad+t\u0091\u0000S·¿oÏ'\u001dß,\u0097qN´\u0006Â¾áv3.Eå\u0092\u009d¡Uó\r\u000bÅ\u0010}w4±ìÓ¤P\\!\u0014|Ë\u0092\u0083Õ;áó4«YbÐ\u001a³Òø\u008a\u0015BDúd±¿i×!\u001eÙn\u0000S·¿oÏ'\u001dß,\u0097qN´\u0006Â¾áv3.Eå\u0092\u009d¡Uó\r\u000bÅ\u0010}w4±ìÓ¤P\\.\u0014uË\u0096\u0083Õ;òóp«Ib\u009e\u001a©Òä\u008a\tBQúl±¹iÚ!\u0015Ù$\u00910HÍ\u0000\u0090¸îp?(\u0000ß\u009e\u0097¥Oõ\u0007\u0004¿\u0010wt.¿æ\u0080\u009e\u0003V(\u000eeÅ\u0094}Ô5ïí'¥N\\Þ¬W\u001b\u0083ÃÜ\u008b s\u000b;Fâ·ª÷\u0012ÌÚ\u0004\u0082mbüÕ\u001b\rkE¦½\u008bõ\u0089,*daÜL\u0014\u009dLí\u0087 ÿ\u00177Noù§í\u001fÖV\u001e\u008ew\u0080À7\u0007ïq§´_\u0082\u0000e·¢oÍ'\u0003ß'Xìï+7J\u007f\u0096\u0087\u00adÏü\u009c©+nó\u001f»ÈCç\u0000E·¢oÒ'\u001fß2\u00970N\u0081\u0006Ô¾äv9.Nå\u0097\u009dàUõ\r\u0012ÅB}o4¢ì\u0080¤\u001d\\%\u0014cË\u0093\u0083Ñ;çó5\u0000t· oÿ'\u0015ß2\u0097bN\u008f\u0006Â\u0000C·±oÎ'Wß4\u00970N\u0093\u0006Õ¾ôvp.Uå\u0083\u009d¥Uâ\r@ÅY}d4ðì\u008d¤P\\\u0013\u0014\u007fË\u008f\u0083Ý;ìó1«tb\u0082\u001a¡Òó\u008a\u0005BRúa±³iË!PÙ7\u0091qH\u0093\u0000\u0090¸óp8(Uß\u0084\u0097¤Oÿ\u0007\u0017¿^w.¨=\u001fÛÇ±\u008f4wI?\u0001æ÷® \u0016ÄÞ]\u0086*Mý5Ðý\u009d¥em8Õ\r\u009cÎD¡\f4ôw¼\u001bcë+¹\u0093\u0088[U\u0003\u0010Êæ²Åz\u0097\"aê6R\u0005\u0019×Á¯\u00894qF9\u0011àâ¨»\u0010\u0096ØQ\u0080dw÷?Åç\u0098¯h\u0017=ß\n\u0086ÓNä63þW¦\u0011mðÕ\u0081\u009d\u0097EQ\r6ôÝ¼ÀdÓ\u0000t· oÿ'\u0003ß%\u0097cN\u0093\u0006ï¾åv>.D¨\u008b\u001flÇ\u001c\u008fÑwü?þæ]®\u001b\u0016:Þê\u0086\u0087MP5iý~¥Ûm\u008dÕ«\u009clD'\fÚô®òEE\u0082\u009dòÕ?-\u0012e1¼ÀôÅLó\u00845ÜR\u0017Ðo\u0089§Ôÿ@7Y\u008fsÆð\u001eÎV\u0005®,æ|9Îq\u0090ÉÐ\u0001<YE\u0090\u0091è³ õx@°]\baC»\u009bÅÓP+3ceº\u0092òÕJ \u0082$ÚO-Ðe°½ñõ\u0013MC\u0085 Ü±\u0014\u0080l\u0006¤!ü|7\u0089\u008fÔÇ \u001f>WO®\u009eæí>þv\u0015Î\\\u0006lYð\u0091Õé\u0003!%yb°À\bù@Ä\u0098pÐT+\u009fcà»Ãó\u000fK_\u0083mÚ¼\u0012Áj$¢2úqM\u0083\u0085ÕÝâ\u00151mC¤\u009büî:¾\u008daU\u0006\u001dÛå÷\u00ad¦tQ<\b\u0084qLö\u0014\u0090ßZ§1o87Þÿ\u0081G«\u0000E·\u0082oò'?ß\u0012\u00971NÀ\u0006é¾ïv%.\u0007å\u0082\u009d¥U°\r\u0015ÅC}i4¾ìÇ¤P\\4\u0014xË\u0085\u0083\u0090;äó5«Fb\u0091\u001aµÒü\u008a\u0014B\u0010úu±£iÅ!\u0002Ù`\u0091YH¤\u0000\u0090\u0000.·ðoð'\u001cß%\u0097qN\u0093\u0006Õ¾ v=.Aå\u009b\u009d¥U°\r\u0013ÅE}r4µì\u0080¤\u0004\\/\u00140Ë\u0090\u0083Ñ;óó#«\u0000b\u0091\u001aàÒå\u008a\u000eBYúq±¥iÅ!PÙ5\u0091cH\u0085\u0000Â¸ p\u0019(dßÐ\u0097¦Oÿ\u0007\u0012¿\u0010we.±æÃ\u009e\u0018V`\u000eeÅ\u0093}Õ5òíp¥T\\\u009f\u0014àÌÃ\u0084\u000f<_ôm«¼cÁ\u001b$Ó2\u008bqB\u0083úÕ²âj1\"CÙ\u009b\u0091î\u0000[·±o\u008d'\nß\u0001\u0097=Nº\u0006\u0080¾\u00advi.\rå¯\u009dïUÍ\rJ\u0000E·\u0082oò'?ß\u0012\u00971NÀ\u0006Å¾óv5.RåÐ\u009d\u0089UÔ\r@\u0085Ó2@ê<¢íZÇ\u0012\u0082Ëz\u0083-;\u0000ó\u0083«º`o\u0018_Ð\u0006\u0088ô@¢ø\u009f±\u0003i0!ëÙÒ\u0091\u0091Nr\u0006 ¾\u0007vÆ.¡çp\u009f\u001dWC\u000fÃÇ¯\u007f\u00964Bì ¤æ\\\u0093\u0014\u008eÍr\u0085(=\u0016õ\u0083\u00ad Zv\u0012AÊ\u0006\u0082³:·ò\u009c«\u0003c#\u001bâÓÀ\u008b\u0090@3ø\"°ShÖ  Ùf\u0091AIC\u0001Ú¹\u0087qÓ.@æ<\u009eíVÇ\u000e\u0082Çz\u007f-7\u001aïÍ§´\\#\u0014\\Ì\r\u0084ÿ<ºôÓ\u00ad@e;\u001dâÕÁ\u008d\u0090:3ò%ª\u0001bÌ\u001a¾Ó#\u008bhC\u0002û¾³¹k² \u000eØ\t\u0090³H\u009e\u0000Ú¹>q\u001c)\\áþ\u0099óVw\u000e\\ÆC~À6¬î\u009c§N_?\u0017âÏç\u0087\u0091<rô ¬\u0016dÁ\u001c²Õ`\u008dXEM\u0000Y·¿oÕ'\u0002ß`\u0097CN\u008f\u0006ß¾ív<.AåÐ\u009dµUã\r\u0005ÅB} 4\u0099ìä¤P\\)\u0014cËÚ\u0083\u0090³é\u0004\u0002Ü=\u0094»l\u0094$Èý*µ-\rqÅ\u0084\u009dëV(.]æh¾«vèÎÓ\u0087\u0019_=\u0017\u0081ï\u0092§Êx.0-\u0088Z@\u0082\u0018½Ñ9©\u0012a\r9µñùIÉ\u0002\u001dÚ'\u0092âjÒ\"Ùû/³l\u000b^Ã\u0088\u009bÿl,$\u001eüF´ó\fþÄÒ\u009d\u0002Up-ãå\u0091½Ìv}Î \u0086\u0003^Í\u0016Äï\"§\b\u007f_7ý\u008fìGÍ\u0018\u001dÐ=¨à`Ã8\u008dñ\u000eIh\u0001IÙ\u0099\u0091ôj#\"\u001aú^²ý\n Â\u0083\u009bMSX+£ã\u0089»È\f/Ä-\u009cDT\u0082,èå?½]uXÍ®\u0085è]Ï\u0016MîT¦\u0089m/Úø\u0002\u0092J\u0018²uú3#Õk\u0085Ó\u008f\u001br\u0000C·±oÎ'Wß4\u00970N\u0093\u0006Õ¾ôvp.Tå\u0095\u009d³Uä\r@Å]}o4´ìÅ¤P\\m\u00140Ë³\u0083ß;ïó=«Lb\u0091\u001a\u0094Òâ\u008a\u0001BSúe±²iÁ!\u0013Ù+\u00910H\u0097\u0000Ñ¸ópp(Sß\u0098\u0097µOä\u0007\u0004¿_ww.¾æ\u008ehqß\u0099\u0007ïO8·\\ÿ_&¹nøÖ\u009c\u001e\u0018Fy\u008d¿õ\u0088=\u008ce1\u00adc\u0015X\\\u0089\u0084¼Ì.4\u0019|J£³ëþSÙ\u009bLÃu\n¢r\u0095ºØâ5*m\u0092PÙ\u0085\u0001æI%±\u0012ùK ýûaL¾\u0094ÄÜ\u0002$/lyµ\u0084ý\u009eEé\u008d>ÕT\u001e\u0095f®®äöN>Q\u0086cÏ¤\u0017É_\u001f§.ï>0¢xñÀÔ\b\u0004Pe\u0099¢á\u0099)Ïq#¹x\u0001AJ\u009e\u0092çÚ5\"\u0004\u0000f·¼oÁ'\u0017ßn\u0097vN\u0089\u0006Â¾óv$.så\u0095\u009d¥Uþ\u001d'ªðr\u008d:BÂdçfP¹\u0088ÔÐÛg\u0012¿c\u0000f·£\u0000p·¥oÉ'\u0014*B\u009d¥EÕ\r\u0018õ5½7d\u0086,Ó\u0094ã\\>\u0004IÏ\u0090·ç\u007fñ'\u000eïEWt\u001e£Æ\u0087\u008e\u001ev)>dá\u0093©Ö\u0011ëÙ;\u0081\bH\u009b0¦øä \u0013h\u0017Ðr\u009b§CÃ\u000b\u0016ó3»rbÇ*Ã\u0092îZ:\u0002Bõ×½³eø-G\u0095]]t\u0004¸ÌÉ\u0000C·±oÎ'Wß4\u00970N\u0081\u0006Ô¾ävp.Tå\u0091\u009d§Uã\r@Å\u001d} 4\u0083ìÏ¤\u001f\\-\u0014|Ë\u0081\u0083ä;òó1«Cb\u0095\u001a¢Òñ\u008a\u0003B[ú ±§iÁ!\u0003Ù`\u0091cH\u0088\u0000Å¸ôp4(Oß\u0087\u0097®O¾\u0000a·´oÄ'$ß!\u0097wN\u0093\u0006\u0090¾óv8.Oå\u0085\u009d¬Uô\r@ÅR}e4ðìÕ¤\u0003\\%\u0014tËÀ\u0083Ñ;æó$«Eb\u0082\u001aàÒù\u008a\u000eBYút±¹iÁ!\u001cÙ)\u0091jH\u0089\u0000Þ¸çpp(sß\u009f\u0097¯Oý\u0007\f¿QwT.¢æÁ\u009e\u0013V%\u000erÅ\u0081}Ó5ë\u0000E·¢oÒ'\u001fß2\u00970N\u0081\u0006Ô¾äv9.Nå\u0097\u009dàUä\r\u0001ÅW} \u0000.·ðoô'\u0011ß'\u0097cNÀ\u0006Ó¾áv>.Nå\u009f\u009d´U°\r\u0002ÅU} 4¼ìÏ¤\u001e\\'\u0014uË\u0092\u0083\u0090;ôó8«Ab\u009e\u001aàÒ¥\u008aPB\u0010úc±¸iÁ!\u0002Ù3\u0091>aÎÖ\u001b\u000ekF\u0080¾\u009böÞ/(gl\u0000E·¢oÒ'\u001fß2\u00970N\u0081\u0006Ô¾äv9.Nå\u0097\u009dàUä\r\u0001ÅW}s4ð\u0000C·±oÎ'Wß4\u00970N\u0092\u0006Õ¾ív?.Vå\u0095\u009dàUä\r\u0001ÅW}s4ðì\u008d¤P\\\u0013\u0014\u007fË\u008f\u0083Ý;ìó1«tb\u0082\u001a¡Òó\u008a\u0005BRúa±³iË!PÙ7\u0091qH\u0093\u0000\u0090¸óp8(Uß\u0084\u0097¤Oÿ\u0007\u0017¿^w.k\u001bÜÜ\u0004¤Lv´_ü\u001c%Ým¸Õ\u008e\u001dJEi\u008eêöÁ>\u0096f|®5\u0016\r_\u0099\u0087«Ï|7\t\u007f\f úè¼P\u008d\u0098\u0019À(\tÿqÝ¹\u009cá{)y\u0091\u0000Ú×\u0002 Jm²@ú\u0018#åk°Ó\u0093\u001bPC'´þü\u0089$ªlfÔ6\u001c\u0004EÕ\u008d¨õM=[e\u0018®ê\u0016¼^\u008b\u0086XÎ*7ò\u0000r·µoÍ'\u001fß6\u0097uN¿\u0006Ä¾áv7.S\u0000E·¢oÒ'\u001fß2\u00970N\u0092\u0006Õ¾ív?.Vå\u0099\u009d®U÷\r@ÅD}a4·ìÓ¤P\u0087\u00030ñè\u008e \u0017Xt\u0010pÉÓ\u0081\u00959´ñ0©\u0001bÔ\u001a Ò¼\u008aIB\u0003ú4³õk\u008e#UÛr\u0093pL\u008d\u0004Ð¼\u0093t\u007f,\u000fåÝ\u009dìU±\rtÅ\u0002}!6óî\u0085¦R^a\u00163ÏË\u0087Ð?·÷q¯\u0013X\u0090\u0010óÈ¸\u0080U8\u0004ð$©ÿa\u0097\u0019^Ñ.Ú\nmøµ\u0087ý\u001e\u0005}My\u0094ÎÜ\u009cd½¬9ô\u001c?ÊGì\u008f«×\t\u001f\u0018§-î¹6\u0088~Z\u0086}Î0\u0011ÆY\u0097áº)9qD¸\u0099ÀÚ\b¶PF\u0098\u0014 %kø³½ûK\u0003hK:\u0092ÌÚ\u009bb¨ªzò\u0002\u0005\u0099Mþ\u0095¸ÝZeY\u00ad:ôñ<\u009cDM\u008cmÔ6\u001fÞ§\u0097ïç\u0000g·µoÔ'%ß3\u0097uN\u0092\u0006ñ¾äv\u0011.Cå\u0084\u009d©Uÿ\r\u000eÅC} 4£ìÈ¤\u001f\\5\u0014|Ë\u0084\u0083\u0090;âó5«\u0000b\u0085\u001a³Òõ\u008a\u0004B\u0010úa±¶iÔ!\u0015Ù2\u00910H\u0089\u0000Þ¸ép$(Iß\u0091\u0097¬Où\u0007\u001a¿Ywn.·æ\u0080\u009e#V/\u000e\u007fÅ\u008d}Ü5áí\u0004¥R\\\u0091\u0014£Ìõ\u0084\u0002<Qôc«»\u0000A·¼oÒ'\u0015ß!\u0097tN\u0099\u0006\u0090¾æv5.Tå\u0093\u009d¨Uù\r\u000eÅW} 4¹ìÎ¤\u0003\\)\u0014wË\u0088\u0083Ä;ó<é\u008b>SS\u001b\u0099ã§«ør\u0014:C\u0082.J³\u0012ÁÙ\u0013¡(iu\u0000E·¢oÒ'\u001fß2\u00970N\u0087\u0006Õ¾ôv$.Iå\u009e\u009d§U°\r\u0015ÅC}e4¢ì\u0080¤\u0011\\$\u00140Ë\u0081\u0083Ó;ôó9«Ob\u009e\u001a³Ò°\u008a\u0006BBúo±½i\u0080!\u0013Ù!\u0091sH\u0088\u0000Õª\u0099\u001dUÅ%\u008dñuÂ=Ûä>¬n\u0014\u0018ÜÏ\u0084¢Oh7Vÿ\t§åo²×ß\u009eRF>\u000eîöÜ¾Ïa}) \u0091^YÂ\u0001¾Èi°^x\u0013 åè²²¦\u0005AÝ1\u0095ümÑ%Óüd´6\f\u0017ÄÇ\u009cªW}/DçS¿öw Ï\u0086\u0086A^c\u0016òîÇ¦Óyb10\u0089\u0017AÚ\u0019¬Ð}¨P\u0000i·¾oÔ'\u0015ß2\u0097~N\u0081\u0006Ü¾ v5.Rå\u0082\u009d¯Uâ\u0000C·±oÎ'Wß4\u00970N\u008f\u0006Æ¾åv\".Rå\u0099\u009d¤Uõ\r@ÅS}o4¥ìÎ¤\u0004\\2\u0014iËÀ\u0083Ó;ïó4«EbÐ\u001aíÒ°\u008a3B_úo±½iÌ!\u0011Ù\u0014\u0091bH\u0081\u0000Ó¸åp2(Aß\u0093\u0097«O°\u0007\u0017¿Qws.ðæÓ\u009e\u0018V5\u000edÅ\u0084}ß5÷í>¥\u000e\u0000C·±oÎ'Wß4\u00970N\u0093\u0006Õ¾îv4.\u0000å\u0099\u009d®U½\r\u0001Å@}p4ðìÐ¤\u0005\\2\u0014sË\u0088\u0083Ñ;óó5«\u0000b\u0095\u001a¶Òõ\u008a\u000eBDú ±ýi\u0080!#Ù/\u0091\u007fH\u008d\u0000Ü¸áp\u0004(Rß\u0091\u0097£Oõ\u0007\u0002¿Qwc.»æ\u0080\u009e\u0007V!\u000ecÅÀ}Ã5èí%¥T\\\u0094\u0014¯Ìç\u0084\u000e<\u001e\u0000i·¤oÅ'\u001d\u008fg8µàÞ¨\u0004P2ö5Aó\u0099\u0084ÑT\u0000i·±oÐ'/ß#\u0097\u007fN\u008d\u0006À¾ìv5.Tå\u0095\u009d¤|\u0016Ëñ\u0013\u0081[L£aëc2Ðz\u0091Â¶\nbR\u0007\u0099Êáý)¤q\u0013¹*\u0001\u0012HÓ\u0090ÓØI `h,·Ý\u0000a·³oÔ'\u0019ß/\u0097~N\u0093\u0000f·¼oÁ'\u0017ßn\u0097qN\u0094\u0006Ä¾òv\u0003.Eå\u009e\u009d´U¾ j\u0017¯Ïß\u0087\t\u007f\u00147iî\u0088¦Í\u001eï\u0090x'¯ÿÜ\u0000t·£oÄø%Oò\u0097\u0098ßE\u009fô(\u0013ðc¸®@\u0083\b\u0081Ñ\"\u0099d!Eé\u0095±øz/\u0002\u0016Ê\u0001\u0092°ZõâÅ«\u0013sx;£Ã\u0084\u008bÕT8\u001cn¤_lÁ4õý \u0085\u0005M@\u0000t·±oÇ'\u0003*¤\u009dCE3\rþõÓ½Ñd`,5\u0094\u0005\\Ø\u0004¯Ïv·\u0001\u007f\u0005'àï¶W\u0092\u001e\u000bÆa\u000b]¼«dÐ,\u0010Ô'\u009c~EÉ\rÍµæ}y%Zî\u009c\u0096§^ý\u0006IÎ\\v\u007f?¼çÇ¯\rWs\u001f9\u0000 ·§oÉ'\u0004ß(\u00970N\u0085\u0006È¾ôv\".AåÐ\u009d©Uþ\r\u0006Å_}: i\u0097\u0094Oþ\u0007>ÿ\f·On©&ô\u009eÃV\u001a\u000e-\u0000 ·µoÖ'\u0015ß.\u0097dNÀ\u0006\u009d¾ v4.Iå\u0094\u009d®U·\r\u0014Å\u0010}p4±ìÓ¤\u0003\\`\u0014dË\u0088\u0083Â;åó#«Hb\u009f\u001a¬Òô\u0000S·µoÎ'\u0014ß)\u0097~N\u0087\u0006\u0090¾åv&.Eå\u009e\u009d´Uã\r@ÅV}r4¿ìÍ¤P\\#\u0014qË\u0083\u0083Ø;åf¸Ñ{\t\u0018AÃ¹éñ¾¶\u000b\u0001óÙ\u0098\u0091\u001cim!|øß°\u0089\b¯À\u007f\u0098\tSÏ+ÿãü»^s\u0019Ë?\u0082ìZ\u0083\u0012Rê\u007f¢9}\u008c5\u009a\u008d£En\u001dLÔÏ¬éd²<Hô9L:\u0007ùß\u0082\u0097Ho-\u0000S·¿oÍ'\u0015ß4\u0097xN\u0089\u0006Þ¾çvp.Wå\u0095\u009d®Uä\r@ÅG}r4¿ìÎ¤\u0017\\`\u0014gË\u0089\u0083Ä;èóp«Sb\u0095\u001a®Òô\u008a%BFúe±¾iÔ!^Ù`\u0091WH\u008f\u0000Ä¸ p\"(Eß\u0083\u0097°Oÿ\u0007\u000e¿Cwe.êæ\u00805ñ\u0000U·¾oÁ'\u0012ß,\u0097uNÀ\u0006Ä¾ïvp.Så\u0095\u009d®Uô\r@Åd}e4¼ìÅ¤\u0000\\/\u0014bË\u0094\u0083\u0090;åó&«Eb\u009e\u001a´Òª\u008a@]°êV27zç\u0082ÊÊ\u009d\u0013d[sã\u0016+Ãsã¸qÀQ\b\u001cPâ\u0098· \u0080iR±0ùç\u0001\u0083I\u0081\u0096fÞ0f\u0006®Úöµ?vGQ\u008f]\u0000a·¾oÄ'\u0002ß/\u0097yN\u0084\u0006\u009e¾îv5.TåÞ\u009d£Uÿ\r\u000eÅ^}.4\u0093ìï¤>\\\u000e\u0014UË£\u0083ä;Éó\u0006«ib¤\u001a\u0099ÒÏ\u008a#BxúA±\u009eiç!5[Pì¡4\u009e|\u000b\u0084&Ìz\u0015\u008c]Ïå¾-'uP¾\u0088Æ±\u000e®V\u0018\u009eA&loî·Ûÿ\u0018\u0007;O`\u0090\u008aØ\u0094`¾\u0000t· oÿ'\u0019ß.\u0097yN\u0094\u0000C·¿oÕ'\u001cß$\u0097~NÇ\u0006Ä¾ v2.Uå\u0099\u009d¬Uô\r@ÅU}v4µìÎ¤\u0004\\`\u0014`Ë\u008f\u0083Ã;ôó\u0014«Ab\u0084\u001a¡Ò¾8ã\u008f<W@\u001f\u0098\u0000t·¢oÁ'\u0013ß%\u0097rN\u0081\u0006Ó¾ëm¨Úy\u0002\bJÓ\u0000C·¿oÕ'\u001cß$\u0097~NÇ\u0006Ä¾ v2.Uå\u0099\u009d¬Uô\r@ÅU}v4µìÎ¤\u0004\\`\u0014`Ë\u008f\u0083Ã;ôó\u0014«Ab\u0084\u001a¡Ò¾\u008a@BUúr±¢iÏ!\u0002Ùz\u00910\u0093g$³üì´\u0010L6\u0004pÝ\u0080\u0095ü-àå7½Rv\u0091\u000e§\"¦\u0095AM1\u0005üýÑµÓlj$=\u009cCTÒ\f³Çc¿ww\u001c/Áç²_\u0080\u0016XÎ$\u0086á~Ì6\u0086ém¡7\u0000r·µoÆ'\u0015ß2\u0097bN\u0085\u0006Â\u0000n·¥oÌ'\u001c\u0000c·¿oÍ'^ß!\u0097~N\u0084\u0006Â¾ïv9.DåÞ\u009d¶Uõ\r\u000eÅT}i4¾ìÇ¤^\\\t\u0014^Ë³\u0083ä;Áó\u001c«lb¯\u001a\u0092ÒÕ\u008a&BuúR±\u0082iå!\"\u0000E·¢oÒ'\u001fß2\u00970N\u0093\u0006Õ¾îv4.Iå\u009e\u009d§U°\r\u0001ÅS}t4¹ìÏ¤\u001e\\`\u0014sË\u008f\u0083Ý;®ó1«Nb\u0094\u001a²Òÿ\u008a\tBTú.±¦iÅ!\u001eÙ$\u0091yH\u008e\u0000×¸®p\u0019(nß£\u0097\u0094OÑ\u0007,¿|w_.\u0082æå\u009e6V\u0005\u000eBÅ²}õ5Òíp¥T\\\u009f\u0014à\u0000E·¢oÒ'\u001fß2\u00970N\u0089\u0006Þ¾ v\u0019.Nå\u0083\u009d´Uñ\r\fÅ\\}B4¢ìÏ¤\u0011\\$\u0014sË\u0081\u0083Ã;ôó\u0002«Eb\u0093\u001a¥Òù\u008a\u0016BUúréU^¤\u0086ÅÎ\u000068~m§\u0082ï\u009b".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2694);
        f1595 = cArr;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0016  */
    /* JADX INFO: renamed from: ʼॱ, reason: contains not printable characters */
    static /* synthetic */ int m1253(v vVar) {
        int i;
        switch (!vVar.f1629 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = f1597 + 19;
                f1596 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                    case 0:
                        switch (vVar.f1599 == null ? (char) 0 : (char) 1) {
                            case 1:
                                i = f1596 + 37;
                                f1597 = i % 128;
                                if (i % 2 != 0) {
                                }
                                return vVar.f1599.m636();
                        }
                    default:
                        int i3 = 11 / 0;
                        switch (vVar.f1599 != null ? '.' : (char) 4) {
                            case '.':
                                i = f1596 + 37;
                                f1597 = i % 128;
                                if (i % 2 != 0) {
                                }
                                return vVar.f1599.m636();
                        }
                }
            default:
                return 100;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static /* synthetic */ void m1256(v vVar) {
        int i = f1596 + 29;
        f1597 = i % 128;
        switch (i % 2 != 0 ? 'X' : '\\') {
            case '\\':
                vVar.m1286();
                break;
            default:
                vVar.m1286();
                int i2 = 37 / 0;
                break;
        }
        int i3 = f1596 + 111;
        f1597 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ʽॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m1257(v vVar) {
        int i = f1597 + 81;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                if (vVar.f1604.m933() < vVar.f1599.m633()) {
                    return true;
                }
                break;
            default:
                int iM933 = vVar.f1604.m933();
                int iM633 = vVar.f1599.m633();
                Object obj = null;
                super.hashCode();
                switch (iM933 < iM633 ? 'U' : '7') {
                    case '7':
                        break;
                    default:
                        return true;
                }
                break;
        }
        int i2 = f1596 + 63;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ˈ, reason: contains not printable characters */
    static /* synthetic */ af m1260(v vVar) {
        int i = f1596 + 41;
        f1597 = i % 128;
        switch (i % 2 != 0 ? 'Q' : '2') {
            case 'Q':
                int i2 = 19 / 0;
                break;
        }
        return vVar.f1599;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1270(v vVar, bm bmVar) {
        LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), m1282(2324, (char) 24035, 30).intern());
        IntentFilter intentFilter = new IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, m1282(2354, (char) 0, 36).intern());
        vVar.f1623.registerReceiver(bmVar, intentFilter);
        int i = f1597 + 49;
        f1596 = i % 128;
        switch (i % 2 != 0 ? 'X' : (char) 14) {
            case 14:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˊᐝ, reason: contains not printable characters */
    static /* synthetic */ bj m1274(v vVar) {
        int i = f1597 + 107;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                return vVar.f1618;
            default:
                bj bjVar = vVar.f1618;
                Object obj = null;
                super.hashCode();
                return bjVar;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0013 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1282(int i, char c, int i2) {
        int i3 = f1597 + 19;
        f1596 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? (char) 1 : (char) 0) {
                case 1:
                    int i5 = f1596 + 23;
                    f1597 = i5 % 128;
                    switch (i5 % 2 != 0 ? '?' : (char) 27) {
                        case '?':
                            cArr[i4] = (char) ((((long) f1595[i - i4]) + (((long) i4) | f1598)) / ((long) c));
                            i4 += 15;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f1595[i + i4]) ^ (((long) i4) * f1598)) ^ ((long) c));
                            i4++;
                            break;
                    }
                    break;
            }
            return new String(cArr);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1295(v vVar, bl blVar) {
        List<String> listM639 = vVar.f1599.m639();
        JSONObject jSONObjectM964 = blVar.m964();
        Iterator<String> it = listM639.iterator();
        int i = f1596 + 99;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        while (true) {
            switch (it.hasNext() ? (char) 24 : ' ') {
                case ' ':
                    blVar.m965(vVar.f1599.m630());
                    vVar.f1604.m934(blVar);
                    vVar.m1286();
                    if (s.m1210().m1218()) {
                        int i2 = f1597 + 11;
                        f1596 = i2 % 128;
                        switch (i2 % 2 == 0 ? ';' : (char) 3) {
                            case 3:
                                LocalEventManager.post(vVar.f1623, bb.f1220, blVar.m964(), new Object[0]);
                                break;
                            default:
                                LocalEventManager.post(vVar.f1623, bb.f1220, blVar.m964(), new Object[0]);
                                break;
                        }
                        return;
                    }
                    return;
                default:
                    jSONObjectM964.remove(it.next());
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    static /* synthetic */ void m1302(v vVar) {
        int i = f1596 + 1;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                if (vVar.f1615) {
                    vVar.m1252();
                    vVar.m1320();
                    vVar.m1344(m1282(2507, (char) 37651, 13).intern(), new JSONObject(), (JSONObject) null, true);
                }
                break;
            default:
                int i2 = 50 / 0;
                if (vVar.f1615) {
                    vVar.m1252();
                    vVar.m1320();
                    vVar.m1344(m1282(2507, (char) 37651, 13).intern(), new JSONObject(), (JSONObject) null, true);
                }
                break;
        }
        vVar.f1615 = false;
        int i3 = f1597 + 53;
        f1596 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                int i4 = 50 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1309(v vVar, Context context) {
        context.registerReceiver(new AnonymousClass9(vVar), new IntentFilter(m1282(1055, (char) 64256, 37).intern()));
        int i = f1597 + 31;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1343(String str, JSONObject jSONObject) {
        Object[] objArr = null;
        int i = f1597 + 41;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        m1344(str, jSONObject, (JSONObject) null, true);
        int i2 = f1596 + 37;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? 'W' : '/') {
            case '/':
                break;
            default:
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static /* synthetic */ n m1247(v vVar) {
        n nVar;
        int i = f1597 + 115;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 3 : 'U') {
            case 'U':
                nVar = vVar.f1620;
                break;
            default:
                nVar = vVar.f1620;
                int i2 = 21 / 0;
                break;
        }
        int i3 = f1596 + 71;
        f1597 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return nVar;
    }

    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m1250(v vVar) {
        int i = f1596 + 43;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                vVar.f1600 = false;
                return false;
            default:
                vVar.f1600 = false;
                return false;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static /* synthetic */ Thread.UncaughtExceptionHandler m1251(v vVar) {
        int i = f1596 + 51;
        f1597 = i % 128;
        switch (i % 2 != 0 ? '(' : (char) 18) {
            case '(':
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = vVar.f1624;
                Object obj = null;
                super.hashCode();
                return uncaughtExceptionHandler;
            default:
                return vVar.f1624;
        }
    }

    /* JADX INFO: renamed from: ʾ, reason: contains not printable characters */
    static /* synthetic */ t m1258(v vVar) {
        t tVar;
        int i = f1596 + 11;
        f1597 = i % 128;
        switch (i % 2 != 0 ? 'C' : 'P') {
            case 'P':
                tVar = vVar.f1613;
                break;
            default:
                tVar = vVar.f1613;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1596 + 113;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return tVar;
    }

    /* JADX INFO: renamed from: ʿ, reason: contains not printable characters */
    static /* synthetic */ Thread m1259(v vVar) {
        int i = f1596 + 37;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                vVar.f1605 = null;
                break;
            default:
                vVar.f1605 = null;
                int i2 = 75 / 0;
                break;
        }
        int i3 = f1596 + 21;
        f1597 = i3 % 128;
        switch (i3 % 2 != 0 ? 'S' : (char) 6) {
            default:
                int i4 = 42 / 0;
            case 6:
                return null;
        }
    }

    /* JADX INFO: renamed from: ˉ, reason: contains not printable characters */
    static /* synthetic */ x m1261(v vVar) {
        int i = f1596 + 115;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        x xVar = vVar.f1608;
        int i2 = f1596 + 23;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return xVar;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ Context m1262(v vVar, Context context) {
        int i = f1597 + 89;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        vVar.f1623 = context;
        int i2 = f1596 + 87;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 9 / 0;
            case 1:
                return context;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ af m1264(v vVar, af afVar) {
        int i = f1596 + 77;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.f1599 = afVar;
        int i2 = f1597 + 85;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                int i3 = 70 / 0;
            case 0:
                return afVar;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ av m1266(v vVar) {
        int i = f1597 + 83;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        av avVar = vVar.f1614;
        int i2 = f1597 + 61;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return avVar;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ x m1267(v vVar, x xVar) {
        int i = f1597 + 121;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                vVar.f1608 = xVar;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                vVar.f1608 = xVar;
                break;
        }
        int i2 = f1596 + 81;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return xVar;
    }

    /* JADX INFO: renamed from: ˊˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m1271(v vVar) {
        int i = f1597 + 25;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        boolean zM1249 = vVar.m1249();
        int i2 = f1596 + 53;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return zM1249;
    }

    /* JADX INFO: renamed from: ˊˋ, reason: contains not printable characters */
    static /* synthetic */ bg m1272(v vVar) {
        bg bgVar;
        int i = f1596 + 73;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                bgVar = vVar.f1604;
                break;
            default:
                bgVar = vVar.f1604;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1596 + 69;
        f1597 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                int i3 = 62 / 0;
            default:
                return bgVar;
        }
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m1273(v vVar) {
        int i = f1596 + 69;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                vVar.f1603 = true;
                break;
            default:
                vVar.f1603 = true;
                break;
        }
        int i2 = f1597 + 115;
        f1596 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                int i3 = 89 / 0;
            default:
                return true;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ be m1275(v vVar, be beVar) {
        int i = f1596 + 65;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.f1602 = beVar;
        int i2 = f1597 + 93;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? '=' : 'D') {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 'D':
                return beVar;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ bj m1276(v vVar, bj bjVar) {
        int i = f1596 + 75;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.f1618 = bjVar;
        int i2 = f1597 + 83;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 0:
                return bjVar;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ bl m1277(v vVar, String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        bl blVarM1289;
        int i = f1597 + 33;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                blVarM1289 = vVar.m1289(str, jSONObject, jSONObject2, jSONObject3);
                int i2 = 51 / 0;
                break;
            default:
                blVarM1289 = vVar.m1289(str, jSONObject, jSONObject2, jSONObject3);
                break;
        }
        int i3 = f1596 + 45;
        f1597 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return blVarM1289;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ bm m1278(v vVar, bm bmVar) {
        int i = f1597 + 37;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                vVar.f1611 = bmVar;
                return bmVar;
            default:
                vVar.f1611 = bmVar;
                Object obj = null;
                super.hashCode();
                return bmVar;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ m m1279(v vVar) {
        int i = f1596 + 53;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                m mVar = vVar.f1617;
                Object[] objArr = null;
                int length = objArr.length;
                return mVar;
            default:
                return vVar.f1617;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ m m1280(v vVar, m mVar) {
        int i = f1596 + 121;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                vVar.f1617 = mVar;
                return mVar;
            default:
                vVar.f1617 = mVar;
                Object obj = null;
                super.hashCode();
                return mVar;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ o m1281(v vVar, o oVar) {
        int i = f1596 + 81;
        f1597 = i % 128;
        switch (i % 2 != 0 ? '?' : 'B') {
            case '?':
                vVar.f1619 = oVar;
                Object[] objArr = null;
                int length = objArr.length;
                return oVar;
            default:
                vVar.f1619 = oVar;
                return oVar;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ boolean m1283(v vVar, boolean z) {
        int i = f1596 + 83;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.f1629 = z;
        int i2 = f1596 + 111;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˋˊ, reason: contains not printable characters */
    static /* synthetic */ List m1284(v vVar) {
        int i = f1597 + 29;
        f1596 = i % 128;
        switch (i % 2 == 0 ? 'M' : '8') {
            case 'M':
                List<bl> list = vVar.f1628;
                Object[] objArr = null;
                int length = objArr.length;
                return list;
            default:
                return vVar.f1628;
        }
    }

    /* JADX INFO: renamed from: ˋˋ, reason: contains not printable characters */
    static /* synthetic */ void m1285(v vVar) {
        int i = f1597 + 23;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        vVar.m1286();
        int i2 = f1597 + 91;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    static /* synthetic */ void m1287(v vVar) {
        int i = f1597 + 125;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        vVar.m1252();
        int i2 = f1597 + 15;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˍ, reason: contains not printable characters */
    static /* synthetic */ List m1288(v vVar) {
        int i = f1597 + 43;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        vVar.f1628 = null;
        int i2 = f1597 + 81;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ l m1290(v vVar, l lVar) {
        int i = f1596 + 83;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.f1626 = lVar;
        int i2 = f1596 + 77;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 11 : 'R') {
            case 11:
                Object obj = null;
                super.hashCode();
            default:
                return lVar;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ JSONObject m1291(v vVar, String str) {
        int i = f1597 + 51;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                return vVar.m1254(str);
            default:
                JSONObject jSONObjectM1254 = vVar.m1254(str);
                Object obj = null;
                super.hashCode();
                return jSONObjectM1254;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1293(v vVar) {
        try {
            vVar.f1615 = true;
            vVar.m1344(m1282(416, (char) 0, 11).intern(), new JSONObject(), (JSONObject) null, false);
            synchronized (vVar) {
                if (vVar.f1632 != null) {
                    vVar.f1632.removeCallbacksAndMessages(null);
                }
                vVar.m1255();
            }
        } catch (Exception e) {
            bo.m976(m1282(14, (char) 0, 22).intern(), m1282(2520, (char) 8931, 24).intern(), e, false);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1294(v vVar, Application application, Activity activity, String str, String str2, boolean z) {
        int i = f1596 + 91;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                vVar.m1308(application, activity, str, str2, true, z);
                break;
            default:
                vVar.m1308(application, activity, str, str2, false, z);
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ ap m1297(v vVar) {
        int i = f1597 + 25;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        ap apVar = vVar.f1622;
        int i2 = f1596 + 67;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? '@' : 'D') {
            default:
                Object obj = null;
                super.hashCode();
            case 'D':
                return apVar;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ t m1298(v vVar, t tVar) {
        int i = f1597 + 23;
        f1596 = i % 128;
        switch (i % 2 == 0 ? '+' : ']') {
            case '+':
                vVar.f1613 = tVar;
                Object obj = null;
                super.hashCode();
                break;
            default:
                vVar.f1613 = tVar;
                break;
        }
        int i2 = f1597 + 53;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return tVar;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ Thread.UncaughtExceptionHandler m1299(v vVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        int i = f1597 + 85;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        vVar.f1624 = uncaughtExceptionHandler;
        int i2 = f1596 + 53;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? 'W' : '0') {
            case 'W':
                int i3 = 93 / 0;
            default:
                return uncaughtExceptionHandler;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1301(v vVar, Context context, String str, boolean z) {
        int i = f1596 + 65;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.m1269(context, str, true, false, z);
        int i2 = f1596 + 37;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 24 : 'M') {
            case 'M':
                break;
            default:
                int i3 = 36 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    static /* synthetic */ void m1303(v vVar) {
        int i = f1597 + 59;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                vVar.m1255();
                break;
            default:
                vVar.m1255();
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1596 + 3;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ ae m1304(v vVar) {
        int i = f1597 + 5;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        ae aeVar = vVar.f1625;
        int i2 = f1596 + 119;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return aeVar;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ ao m1305(v vVar, ao aoVar) {
        int i = f1597 + 5;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        vVar.f1610 = aoVar;
        int i2 = f1597 + 77;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return aoVar;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ az m1306(v vVar, az azVar) {
        int i = f1597 + 81;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                vVar.f1607 = azVar;
                Object[] objArr = null;
                int length = objArr.length;
                return azVar;
            default:
                vVar.f1607 = azVar;
                return azVar;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ bg m1307(v vVar, bg bgVar) {
        int i = f1597 + 33;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                vVar.f1604 = bgVar;
                Object[] objArr = null;
                int length = objArr.length;
                return bgVar;
            default:
                vVar.f1604 = bgVar;
                return bgVar;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m1311(v vVar, boolean z) {
        int i = f1597 + 25;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                vVar.f1615 = z;
                return z;
            default:
                vVar.f1615 = z;
                int i2 = 11 / 0;
                return z;
        }
    }

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    static /* synthetic */ void m1312(v vVar) {
        int i = f1596 + 121;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.m1320();
        int i2 = f1597 + 75;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    static /* synthetic */ Handler m1313(v vVar) {
        int i = f1596 + 31;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                return vVar.f1632;
            default:
                Handler handler = vVar.f1632;
                Object obj = null;
                super.hashCode();
                return handler;
        }
    }

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    static /* synthetic */ BlockingQueue m1314(v vVar) {
        BlockingQueue<bl> blockingQueue;
        int i = f1596 + 75;
        f1597 = i % 128;
        switch (i % 2 != 0 ? '-' : '\'') {
            case '-':
                blockingQueue = vVar.f1606;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                blockingQueue = vVar.f1606;
                break;
        }
        int i2 = f1596 + 85;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 4 : (char) 7) {
            case 4:
                int i3 = 24 / 0;
            default:
                return blockingQueue;
        }
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    static /* synthetic */ z m1316(v vVar) {
        int i = f1596 + 35;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        z zVar = vVar.f1609;
        int i2 = f1596 + 99;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return zVar;
    }

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    static /* synthetic */ bj m1317(v vVar) {
        int i = f1596 + 37;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        bj bjVar = vVar.f1618;
        int i2 = f1596 + 117;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? '+' : ')') {
            case '+':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return bjVar;
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    static /* synthetic */ aj m1318(v vVar) {
        int i = f1597 + 65;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        aj ajVarM1265 = vVar.m1265();
        int i2 = f1597 + 107;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 1:
                return ajVarM1265;
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    static /* synthetic */ List m1319(JSONObject jSONObject) throws JSONException {
        List<AdAction> listM1248;
        int i = f1596 + 71;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                listM1248 = m1248(jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                listM1248 = m1248(jSONObject);
                break;
        }
        int i2 = f1597 + 95;
        f1596 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 91 / 0;
            case 0:
                return listM1248;
        }
    }

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    static /* synthetic */ Thread m1321(v vVar) {
        int i = f1596 + 23;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        vVar.f1630 = null;
        int i2 = f1596 + 11;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return null;
    }

    v() {
        new ab();
        this.f1609 = ab.m585();
        this.f1614 = new av();
        this.f1622 = new ap(this.f1614);
        this.f1620 = new n();
        this.f1627 = new HandlerThread(m1282(0, (char) 0, 14).intern());
        SoomlaThreadBridge.threadStart(this.f1627);
        this.f1632 = new Handler(this.f1627.getLooper());
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1333(Application application, String str, String str2, boolean z) {
        int i = f1597 + 27;
        f1596 = i % 128;
        switch (i % 2 == 0 ? 'F' : (char) 3) {
            case 'F':
                m1308(application, null, str, str2, false, z);
                break;
            default:
                m1308(application, null, str, str2, false, z);
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1362(Activity activity, String str, String str2, boolean z) {
        int i = f1596 + 39;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                m1308(activity.getApplication(), activity, str, str2, false, z);
                break;
            default:
                m1308(activity.getApplication(), activity, str, str2, true, z);
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1363(Application application, String str, String str2, boolean z) {
        Object[] objArr = null;
        int i = f1597 + 31;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                m1265().m676();
                m1308(application, null, str, str2, false, z);
                break;
            default:
                m1265().m676();
                m1308(application, null, str, str2, false, z);
                break;
        }
        int i2 = f1596 + 51;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? '^' : (char) 14) {
            case '^':
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1332(Activity activity, String str, String str2, boolean z) {
        int i = f1597 + 67;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        m1265().m676();
        m1308(activity.getApplication(), activity, str, str2, false, z);
        int i2 = f1596 + 47;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 17 : '7') {
            case '7':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1350(Application application, String str, boolean z) {
        int i = f1597 + 53;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                m1308(application, null, str, null, true, z);
                break;
            default:
                m1308(application, null, str, null, false, z);
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1349(Activity activity, String str, boolean z) {
        int i = f1596 + 31;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        m1308(activity.getApplication(), activity, str, null, true, z);
        int i2 = f1597 + 111;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1308(final Application application, final Activity activity, final String str, final String str2, boolean z, final boolean z2) {
        switch (m1367() ? 'I' : (char) 28) {
            case 28:
                if (this.f1603) {
                    int i = f1596 + 55;
                    f1597 = i % 128;
                    if (i % 2 == 0) {
                        LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), m1282(84, (char) 15455, 39).intern());
                    } else {
                        LogUtils.LogDebug(m1282(33, (char) 0, 123).intern(), m1282(122, (char) 15455, 61).intern());
                    }
                    break;
                } else if (!z) {
                    SoomlaThreadBridge.threadStart(new Thread(new SafeRunnable() { // from class: com.soomla.traceback.i.v.3

                        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                        private static int f1657;

                        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                        private static int f1658;

                        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                        private static char[] f1659;

                        /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                        private static long f1660;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$3;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$3;-><clinit>()V");
                                safedk_v$3_clinit_fff20aa9053f3f0a80d4ec7e7639249b();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$3;-><clinit>()V");
                            }
                        }

                        static void safedk_v$3_clinit_fff20aa9053f3f0a80d4ec7e7639249b() {
                            f1658 = 0;
                            f1657 = 1;
                            f1660 = 6237327945726761724L;
                            f1659 = new char[]{'S', 6835, 13751, 20665, 27580, 34477, 41416, 48311, 55183, 62131, 3509, 10424, 17329, 24216, 31162, 38053, 44963, 51929, 58842, 213, 7123, 14023, 4993, 2369, 9797, 17227, 30798, 38239, 45678, 44868, 50259, 57709, 7791, 15204, 20579, 19837, 27249, 34614, 48251, 55552, 62979, 4882, 2059, 9503, 16918, 32543, 37896, 45351, 44580, 52001, 57452, 7536, 14964, 17304, 22898, 30309, 4981, 10358, 50541, 57952, 65290, 37902, 45362, 20023, 27487, 'p', 7459, 14953, 55140, 60539, 35155, 42512, 17172, 22623, 29967, 4622, 12061, 50186, 57715, 65056, 39730, 45099, 19755, 27239, 1855, 7210, 14784, 54979, 62454, 35024, 42439, 17090, 24470, 29915, 4577, 12002, 52222, 57534, 64930, 39590, 47019, 19658, 27013, 1682, 9109, 14475, 54672, 62151, 36764, 42118, 16807, 24255, 31739, 4267, 11686, 51892, 59327, 64642, 39516, 46931, 19550, 26882, 1623, 9045, 14430, 54602, 62003, 36704, 42098, 16755, 24175, 31527, 4201, 11626, 51795, 59155, 64530, 39180, 46592, 21254, 26649, 1291, 8758, 16179, 54394, 61822, 36450, 28534, 30085, 23179, 16273, 1160, 59794, 52891, 54237, 47256, 40376, 25313, 18306, 11444, 12706, 5809, 64432, 49283, 42442, 35548, 28616, 'H', 6827, 13757, 20610, 27541, 34434, 41372, 48279, 'e', 6794, 13725, 20634, 27524, 34498, 'S', 6803, 13719, 20633, 27548, 34445, 41404, 48278, 55169, 62143, 3517, 10422, 17329, 24239, 31139, 38116, 44979, 51912, 58841, 198, 7108, 14021, 20934, 27843, 34688, 41722, 48631, 55526, 62384, 3833, 10746, 17640, 24506, 31324, 8816, 14523, 6079, 29358, 18871, 42233, 33716, 40639, 62908, 53405, 12164, 2688, 24969, 31888, 23431, 46744, 36251, 59630, 51117, 8914, 14826, 5366, 29680, 20221, 42484, 32905, 40953, 64211, 53700, 11482, 3032, 26323, 32212, 22570, 46886};
                        }

                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            Context context;
                            boolean z3;
                            boolean z4;
                            try {
                                LogUtils.LogDebug(m1371(0, (char) 0, 22).intern(), m1371(22, (char) 5074, 31).intern());
                                ae aeVarM1304 = v.m1304(v.this);
                                ap apVarM1297 = v.m1297(v.this);
                                av avVarM1266 = v.m1266(v.this);
                                m mVarM1280 = v.m1280(v.this, m.m1152(application, activity));
                                v.m1279(v.this).m1158(new q() { // from class: com.soomla.traceback.i.v.3.2
                                    @Override // com.soomla.traceback.i.q
                                    /* JADX INFO: renamed from: ˏ */
                                    public final void mo1209() {
                                        v.m1293(v.this);
                                    }
                                });
                                j jVar = new j(mVarM1280);
                                o oVarM1281 = v.m1281(v.this, new o(v.this, jVar));
                                bo.m978(oVarM1281);
                                v.m1283(v.this, z2);
                                if (z2) {
                                    int i2 = f1657 + 117;
                                    f1658 = i2 % 128;
                                    if (i2 % 2 != 0) {
                                    }
                                    LogUtils.ExtLogError(m1371(0, (char) 0, 22).intern(), m1371(53, (char) 17359, 94).intern());
                                }
                                try {
                                    Class.forName(m1371(147, (char) 28439, 20).intern());
                                } catch (Throwable th) {
                                }
                                bq.m989(activity);
                                v.m1318(v.this).m679(str);
                                Context applicationContext = application.getApplicationContext();
                                v.m1262(v.this, applicationContext);
                                bj bjVarM1276 = v.m1276(v.this, new bj(applicationContext, aeVarM1304.m605(), "B0r1sW@sH3re"));
                                v.m1307(v.this, new bg(m1371(167, (char) 0, 8).intern(), m1371(175, (char) 0, 6).intern(), bjVarM1276));
                                bm bmVarM1278 = v.m1278(v.this, new bm(applicationContext));
                                t tVarM1298 = v.m1298(v.this, new t(applicationContext, bjVarM1276));
                                x xVarM1267 = v.m1267(v.this, new x(applicationContext, bmVarM1278, tVarM1298, v.m1318(v.this), aeVarM1304, apVarM1297));
                                v.m1306(v.this, new az(applicationContext));
                                af afVarM1264 = v.m1264(v.this, new af(applicationContext, bjVarM1276, xVarM1267));
                                afVarM1264.m632(v.m1275(v.this, new be(applicationContext, afVarM1264, bjVarM1276, bmVarM1278, aeVarM1304)));
                                v.m1305(v.this, new ao());
                                v.m1290(v.this, new l(applicationContext, avVarM1266, afVarM1264, mVarM1280, oVarM1281, jVar));
                                LogUtils.LogDebug(m1371(0, (char) 0, 22).intern(), new StringBuilder().append(m1371(181, (char) 0, 34).intern()).append(aeVarM1304.m606()).toString());
                                v vVar = v.this;
                                switch (activity != null ? 'S' : (char) 2) {
                                    case 'S':
                                        context = activity;
                                        break;
                                    default:
                                        int i3 = f1657 + 107;
                                        f1658 = i3 % 128;
                                        context = i3 % 2 == 0 ? applicationContext : applicationContext;
                                        break;
                                }
                                String str3 = str2;
                                switch (activity != null ? (char) 1 : (char) 0) {
                                    case 0:
                                        z3 = false;
                                        break;
                                    default:
                                        z3 = true;
                                        break;
                                }
                                v.m1301(vVar, context, str3, z3);
                                v vVar2 = v.this;
                                if (activity == null) {
                                    int i4 = f1657 + 93;
                                    f1658 = i4 % 128;
                                    if (i4 % 2 != 0) {
                                    }
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                v.m1311(vVar2, z4);
                                v.m1316(v.this).m1418(applicationContext, v.this);
                                v.m1299(v.this, Thread.getDefaultUncaughtExceptionHandler());
                                Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.soomla.traceback.i.v.3.4

                                    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                    private static int f1669;

                                    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                    private static int f1670;

                                    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                    private static int f1671;

                                    static {
                                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$3$4;-><clinit>()V");
                                        if (DexBridge.isSDKEnabled("com.soomla")) {
                                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$3$4;-><clinit>()V");
                                            safedk_v$3$4_clinit_36b0235b3c4784d762ba927e33d307a3();
                                            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$3$4;-><clinit>()V");
                                        }
                                    }

                                    static void safedk_v$3$4_clinit_36b0235b3c4784d762ba927e33d307a3() {
                                        f1670 = 0;
                                        f1669 = 1;
                                        f1671 = 1378563714;
                                    }

                                    @Override // java.lang.Thread.UncaughtExceptionHandler
                                    public final void uncaughtException(Thread thread, Throwable th2) {
                                        int i5 = f1669 + 13;
                                        f1670 = i5 % 128;
                                        if (i5 % 2 != 0) {
                                        }
                                        bo.m973(m1372((char) 0, "醉ᨧ\uf314鴹贁ꜳ\ue09b\ua4ca⬻䝹빨郢摞Ṧ⮲\uf26e䈷럢ꐆ䇀\ud96e\ue457", "聿༼횂㸨", 0, "\u0000\u0000\u0000\u0000").intern(), m1372((char) 29095, "\uf083㒵ﻵ⾅楳萛℄\udd3c䛌맂\uf765硶焓煏ꏃ䀅ﻏﳣ", "᪈\ue5eeꞴ\uf071", 0, "\u0000\u0000\u0000\u0000").intern(), m1372((char) 0, "䢾嘙暒\uf2d6㱹ߒ襺ⱻ\ue829", "㏋欂辴⏑", -1268055501, "\u0000\u0000\u0000\u0000").intern(), th2);
                                        v.m1293(v.this);
                                        v.m1251(v.this).uncaughtException(thread, th2);
                                        int i6 = f1669 + 103;
                                        f1670 = i6 % 128;
                                        switch (i6 % 2 != 0 ? (char) 1 : (char) 0) {
                                            case 1:
                                                int i7 = 38 / 0;
                                                break;
                                        }
                                    }

                                    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
                                    /* JADX WARN: Code duplicated, block: B:25:0x0080  */
                                    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                        */
                                    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                    private static java.lang.String m1372(char r10, java.lang.String r11, java.lang.String r12, int r13, java.lang.String r14) {
                                        /*
                                            r3 = 0
                                            int r0 = com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.f1670
                                            int r0 = r0 + 31
                                            int r1 = r0 % 128
                                            com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.f1669 = r1
                                            int r0 = r0 % 2
                                            if (r0 != 0) goto L92
                                            r0 = 83
                                        Lf:
                                            switch(r0) {
                                                case 83: goto L7c;
                                                default: goto L12;
                                            }
                                        L12:
                                            if (r14 == 0) goto L96
                                            r0 = 30
                                        L16:
                                            switch(r0) {
                                                case 30: goto L80;
                                                default: goto L19;
                                            }
                                        L19:
                                            r0 = r14
                                        L1a:
                                            r2 = r0
                                            char[] r2 = (char[]) r2
                                            if (r12 == 0) goto L86
                                            char[] r0 = r12.toCharArray()
                                        L23:
                                            char[] r0 = (char[]) r0
                                            if (r11 == 0) goto L88
                                            char[] r1 = r11.toCharArray()
                                        L2b:
                                            char[] r1 = (char[]) r1
                                            java.lang.Object r0 = r0.clone()
                                            char[] r0 = (char[]) r0
                                            java.lang.Object r2 = r2.clone()
                                            char[] r2 = (char[]) r2
                                            char r4 = r0[r3]
                                            r4 = r4 ^ r10
                                            char r4 = (char) r4
                                            r0[r3] = r4
                                            r4 = 2
                                            char r5 = r2[r4]
                                            char r6 = (char) r13
                                            int r5 = r5 + r6
                                            char r5 = (char) r5
                                            r2[r4] = r5
                                            int r4 = r1.length
                                            char[] r5 = new char[r4]
                                        L4a:
                                            if (r3 >= r4) goto L8a
                                            int r6 = com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.f1670
                                            int r6 = r6 + 119
                                            int r7 = r6 % 128
                                            com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.f1669 = r7
                                            int r6 = r6 % 2
                                            if (r6 != 0) goto L58
                                        L58:
                                            com.soomla.traceback.i.a.m575(r0, r2, r3)
                                            char r6 = r1[r3]
                                            int r7 = r3 + 3
                                            int r7 = r7 % 4
                                            char r7 = r0[r7]
                                            r6 = r6 ^ r7
                                            long r6 = (long) r6
                                            int r8 = com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.f1671
                                            long r8 = (long) r8
                                            long r6 = r6 ^ r8
                                            int r6 = (int) r6
                                            char r6 = (char) r6
                                            r5[r3] = r6
                                            int r3 = r3 + 1
                                            int r6 = com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.f1670
                                            int r6 = r6 + 117
                                            int r7 = r6 % 128
                                            com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.f1669 = r7
                                            int r6 = r6 % 2
                                            if (r6 != 0) goto L4a
                                            goto L4a
                                        L7c:
                                            r0 = 0
                                            int r0 = r0.length
                                            if (r14 == 0) goto L90
                                        L80:
                                            char[] r14 = r14.toCharArray()
                                            r0 = r14
                                            goto L1a
                                        L86:
                                            r0 = r12
                                            goto L23
                                        L88:
                                            r1 = r11
                                            goto L2b
                                        L8a:
                                            java.lang.String r0 = new java.lang.String
                                            r0.<init>(r5)
                                            return r0
                                        L90:
                                            r0 = r14
                                            goto L1a
                                        L92:
                                            r0 = 88
                                            goto Lf
                                        L96:
                                            r0 = 62
                                            goto L16
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.v.AnonymousClass3.AnonymousClass4.m1372(char, java.lang.String, java.lang.String, int, java.lang.String):java.lang.String");
                                    }
                                });
                                v.m1297(v.this).m782();
                                v.m1247(v.this).m1190(applicationContext, tVarM1298, oVarM1281);
                                v.m1270(v.this, bmVarM1278);
                                v.m1309(v.this, applicationContext);
                                bt.m1042(applicationContext, bb.f1207, new LocalEvent() { // from class: com.soomla.traceback.i.v.3.5
                                    @Override // com.soomla.traceback.LocalEvent
                                    public final void onEvent(JSONObject jSONObject, Object... objArr) {
                                        v.m1256(v.this);
                                    }
                                });
                                bt.m1042(applicationContext, bb.f1204, new LocalEvent() { // from class: com.soomla.traceback.i.v.3.3
                                    @Override // com.soomla.traceback.LocalEvent
                                    public final void onEvent(JSONObject jSONObject, Object... objArr) {
                                        v.m1302(v.this);
                                    }
                                });
                                v.m1287(v.this);
                                v.m1312(v.this);
                                v.m1303(v.this);
                                v.m1273(v.this);
                            } catch (Exception e) {
                                bo.m976(m1371(0, (char) 0, 22).intern(), m1371(215, (char) 8757, 35).intern(), e, true);
                            }
                        }

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static String m1371(int i2, char c, int i3) {
                            int i4 = f1657 + 113;
                            f1658 = i4 % 128;
                            if (i4 % 2 != 0) {
                            }
                            char[] cArr = new char[i3];
                            int i5 = 0;
                            while (true) {
                                switch (i5 < i3 ? (char) 1 : (char) 0) {
                                    case 1:
                                        cArr[i5] = (char) ((((long) f1659[i2 + i5]) ^ (((long) i5) * f1660)) ^ ((long) c));
                                        i5++;
                                        break;
                                    default:
                                        String str3 = new String(cArr);
                                        int i6 = f1657 + 85;
                                        f1658 = i6 % 128;
                                        switch (i6 % 2 != 0 ? '6' : 'K') {
                                            default:
                                                Object obj = null;
                                                super.hashCode();
                                            case 'K':
                                                return str3;
                                        }
                                        break;
                                }
                            }
                        }
                    }));
                    break;
                } else {
                    SoomlaThreadBridge.threadStart(new Thread(new AnonymousClass1(application.getApplicationContext(), new UidReadyCallback() { // from class: com.soomla.traceback.i.v.5
                        @Override // com.soomla.traceback.UidReadyCallback
                        public final void onUidReady(String str3) {
                            v.m1294(v.this, application, activity, str, str3, z2);
                        }
                    })));
                    int i2 = f1597 + 115;
                    f1596 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                }
                break;
            default:
                LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(36, (char) 0, 48).intern());
                int i3 = f1596 + 101;
                f1597 = i3 % 128;
                switch (i3 % 2 != 0 ? 'X' : 'K') {
                    case 'X':
                        Object obj = null;
                        super.hashCode();
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private synchronized aj m1265() {
        aj ajVar;
        int i = f1597 + 43;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                ajVar = this.f1621;
                break;
            default:
                ajVar = this.f1621;
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f1597 + 11;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return ajVar;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final synchronized void m1331() {
        int i = f1597 + 65;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        m1310(false);
        int i2 = f1596 + 87;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? '/' : (char) 7) {
            case '/':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                break;
        }
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1337(boolean z) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f1597 + 43;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                m1265().m677(z);
                break;
            default:
                m1265().m677(z);
                super.hashCode();
                break;
        }
        int i2 = f1596 + 11;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 18 : (char) 20) {
            case 20:
                break;
            default:
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.v$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass1 extends SafeRunnable {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final /* synthetic */ UidReadyCallback f1633;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private /* synthetic */ Context f1635;

        AnonymousClass1(Context context, UidReadyCallback uidReadyCallback) {
            this.f1635 = context;
            this.f1633 = uidReadyCallback;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            final String strM998 = bq.m998(this.f1635);
            new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.v.1.4
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    AnonymousClass1.this.f1633.onUidReady(strM998);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private synchronized void m1310(boolean z) {
        synchronized (this) {
            int i = f1596 + 77;
            f1597 = i % 128;
            if (i % 2 != 0) {
            }
            try {
                switch (m1367() ? '-' : '\f') {
                    case '-':
                        int i2 = f1597 + 45;
                        f1596 = i2 % 128;
                        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                            case 0:
                                LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(123, (char) 0, 37).intern());
                                break;
                            default:
                                LogUtils.ExtLogError(m1282(MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, (char) 0, 5).intern(), m1282(73, (char) 0, 91).intern());
                                break;
                        }
                        break;
                    default:
                        if (this.f1603) {
                            if (!z) {
                                m1344(m1282(220, (char) 44067, 11).intern(), new JSONObject(), (JSONObject) null, true);
                            }
                            this.f1601 = true;
                            ax.m872(this.f1623).m878();
                            this.f1626.m1145();
                            this.f1617.mo1157();
                            an.m753();
                            this.f1607.m890();
                            this.f1607 = null;
                            break;
                        } else {
                            LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(GridNativeAdView.MIN_CELL_SIZE_IN_DP, (char) 0, 60).intern());
                            int i3 = f1597 + 87;
                            f1596 = i3 % 128;
                            if (i3 % 2 == 0) {
                            }
                        }
                        break;
                }
            } catch (Exception e) {
                bo.m976(m1282(14, (char) 0, 22).intern(), m1282(231, (char) 25273, 19).intern(), e, true);
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final synchronized boolean m1367() {
        boolean z;
        int i = f1597 + 51;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        z = this.f1601;
        int i2 = f1597 + 55;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? '(' : '?') {
            default:
                Object obj = null;
                super.hashCode();
            case '?':
                break;
        }
        throw th;
        return z;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1335(String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z) {
        synchronized (this.f1616) {
            if (!this.f1616.contains(str3) || z || this.f1599.m627()) {
                this.f1616.add(str3);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(m1282(250, (char) 32933, 5).intern(), str);
                    jSONObject2.put(m1282(255, (char) 0, 5).intern(), str2);
                    jSONObject2.put(m1282(260, (char) 22665, 6).intern(), str3);
                    if (!TextUtils.isEmpty(str4)) {
                        jSONObject2.put(m1282(266, (char) 40140, 5).intern(), str4);
                    }
                    br.m1014(jSONObject2, this.f1626.m1141());
                    if (jSONObject != null) {
                        br.m1014(jSONObject2, jSONObject);
                    }
                } catch (JSONException e) {
                    LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(271, (char) 0, 26).intern(), e);
                }
                m1344(m1282(297, (char) 0, 8).intern(), jSONObject2, (JSONObject) null, true);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00f3 A[Catch: Exception -> 0x0057, TRY_LEAVE, TryCatch #0 {Exception -> 0x0057, blocks: (B:3:0x0006, B:10:0x0020, B:12:0x0039, B:16:0x0084, B:19:0x0089, B:22:0x008f, B:25:0x0096, B:26:0x0099, B:29:0x00a8, B:31:0x00ac, B:34:0x00b6, B:35:0x00b9, B:42:0x00f3, B:49:0x0124, B:37:0x00e4, B:54:0x0136, B:36:0x00c3), top: B:66:0x0006 }] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1355(String str) {
        boolean z;
        int i;
        try {
            switch (m1367() ? (char) 0 : (char) 1) {
                case 1:
                    switch (!this.f1603 ? (char) 1 : (char) 0) {
                        case 1:
                            LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(354, (char) 43108, 62).intern());
                            break;
                        default:
                            switch (str == null ? (char) 0 : (char) 1) {
                                case 0:
                                    int i2 = f1597 + 31;
                                    f1596 = i2 % 128;
                                    if (i2 % 2 == 0) {
                                        String strM683 = m1265().m683();
                                        Object obj = null;
                                        super.hashCode();
                                        switch (strM683 == null ? (char) 0 : (char) 1) {
                                            case 0:
                                                break;
                                            default:
                                                z = true;
                                                break;
                                        }
                                    } else {
                                        if (m1265().m683() != null) {
                                            z = true;
                                        }
                                        break;
                                    }
                                default:
                                    switch (str != null ? ')' : '\t') {
                                        default:
                                            switch (!str.equals(m1265().m683()) ? (char) 1 : (char) 0) {
                                                case 0:
                                                    break;
                                                default:
                                                    z = true;
                                                    break;
                                            }
                                        case '\t':
                                            z = false;
                                            break;
                                    }
                                    break;
                            }
                            boolean zMo1154 = this.f1617.mo1154();
                            switch (z ? (char) 11 : 'N') {
                                case 11:
                                    int i3 = f1597 + 35;
                                    f1596 = i3 % 128;
                                    if (i3 % 2 == 0) {
                                        Object obj2 = null;
                                        super.hashCode();
                                        if (zMo1154) {
                                            m1344(m1282(416, (char) 0, 11).intern(), new JSONObject(), (JSONObject) null, true);
                                            i = f1597 + 75;
                                            f1596 = i % 128;
                                            if (i % 2 == 0) {
                                            }
                                        }
                                    } else if (zMo1154) {
                                        m1344(m1282(416, (char) 0, 11).intern(), new JSONObject(), (JSONObject) null, true);
                                        i = f1597 + 75;
                                        f1596 = i % 128;
                                        if (i % 2 == 0) {
                                        }
                                    }
                                    break;
                            }
                            m1269(this.f1623, str, z, true, zMo1154);
                            break;
                    }
                    break;
                default:
                    int i4 = f1596 + 109;
                    f1597 = i4 % 128;
                    if (i4 % 2 == 0) {
                        LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(IronSourceConstants.OFFERWALL_OPENED, (char) 0, 49).intern());
                    } else {
                        LogUtils.ExtLogError(m1282(30, (char) 0, 6).intern(), m1282(2574, (char) 0, 42).intern());
                    }
                    break;
            }
        } catch (Exception e) {
            bo.m976(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(427, (char) 43214, 21).intern()).append(str).toString(), e, true);
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m1269(Context context, String str, boolean z, final boolean z2, final boolean z3) {
        String strIntern = m1282(14, (char) 0, 22).intern();
        final String strM683 = m1265().m683();
        m1265().m682(str);
        switch (str == null ? 'R' : 'M') {
            case 'R':
                int i = f1596 + 69;
                f1597 = i % 128;
                if (i % 2 != 0) {
                }
                LogUtils.ExtLogError(strIntern, m1282(448, (char) 61952, 93).intern());
                break;
            default:
                if (str.equals(m1282(541, (char) 15071, 17).intern())) {
                    LogUtils.ExtLogError(strIntern, new StringBuilder().append(m1282(558, (char) 0, 40).intern()).append(str).append(m1282(598, (char) 0, 77).intern()).toString());
                } else if (!str.matches(m1282(675, (char) 0, 15).intern())) {
                    LogUtils.ExtLogError(strIntern, new StringBuilder().append(m1282(690, (char) 0, 15).intern()).append(str).append(m1282(705, (char) 34291, 126).intern()).toString());
                } else {
                    LogUtils.ExtLogInfo(strIntern, new StringBuilder().append(m1282(831, (char) 0, 24).intern()).append(str).toString());
                    LogUtils.ExtLogInfo(strIntern, m1282(855, (char) 46013, 100).intern());
                }
                break;
        }
        if (z) {
            this.f1608.m1386(this.f1618.m948(m1282(955, (char) 27974, 10).intern()));
            this.f1626.m1138(context, new SafeRunnable() { // from class: com.soomla.traceback.i.v.2

                /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                private static int f1649;

                /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                private static long f1650;

                /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                private static int f1651;

                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                private static char[] f1652;

                static {
                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$2;-><clinit>()V");
                    if (DexBridge.isSDKEnabled("com.soomla")) {
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$2;-><clinit>()V");
                        safedk_v$2_clinit_c75f2345f69acc298f97339bb685170d();
                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$2;-><clinit>()V");
                    }
                }

                static void safedk_v$2_clinit_c75f2345f69acc298f97339bb685170d() {
                    f1649 = 0;
                    f1651 = 1;
                    f1650 = -2740577526411182836L;
                    f1652 = new char[]{59916, 22276, 36927, 56629, 7718, 23341, 33860, 'n', 48505, 31348, 14152, 't', 48508, 31303, 14167, 62549, 45391, 28219, 11019, 59411, 42264, 25113, 8182, 56548};
                }

                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    String strIntern2;
                    Object[] objArr = null;
                    v vVar = v.this;
                    String strIntern3 = m1370(0, (char) 60024, 7).intern();
                    v vVar2 = v.this;
                    if (z2) {
                        switch (strM683 != null ? (char) 0 : (char) 1) {
                            case 1:
                                strIntern2 = m1370(7, (char) 0, 4).intern();
                                break;
                            default:
                                int i2 = f1649 + 125;
                                f1651 = i2 % 128;
                                switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                                    case 0:
                                        strIntern2 = strM683;
                                        break;
                                    default:
                                        strIntern2 = strM683;
                                        int length = objArr.length;
                                        break;
                                }
                                break;
                        }
                    } else {
                        strIntern2 = null;
                    }
                    vVar.m1343(strIntern3, v.m1291(vVar2, strIntern2));
                    if (z3) {
                        v.this.m1343(m1370(11, (char) 0, 13).intern(), new JSONObject());
                        int i3 = f1651 + 5;
                        f1649 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                    }
                }

                /* JADX WARN: Switch 'out' block B:8:0x0015 for B:10:0x0018 already processed. Defaulting to fallback option. */
                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                private static String m1370(int i2, char c, int i3) {
                    char[] cArr;
                    int i4 = f1649 + 1;
                    f1651 = i4 % 128;
                    switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 1:
                            cArr = new char[i3];
                            break;
                        default:
                            cArr = new char[i3];
                            break;
                    }
                    int i5 = 0;
                    while (true) {
                        switch (i5 < i3 ? (char) 1 : (char) 0) {
                            case 0:
                                break;
                            default:
                                int i6 = f1649 + 87;
                                f1651 = i6 % 128;
                                if (i6 % 2 == 0) {
                                }
                                cArr[i5] = (char) ((((long) f1652[i2 + i5]) ^ (((long) i5) * f1650)) ^ ((long) c));
                                i5++;
                                break;
                        }
                        return new String(cArr);
                    }
                }
            });
        }
        int i2 = f1597 + 111;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1327(boolean z) {
        int i = f1597 + 105;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        switch (m1367() ? 'K' : '6') {
            case '6':
                switch (this.f1603 ? '*' : '<') {
                    case '<':
                        this.f1631 = z;
                        break;
                    default:
                        LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW, (char) 26684, 39).intern());
                        break;
                }
                break;
            default:
                int i2 = f1596 + 93;
                f1597 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(965, (char) 0, 51).intern());
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final boolean m1347() {
        boolean z;
        Object obj = null;
        int i = f1596 + 41;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 25 : '\'') {
            case 25:
                z = this.f1631;
                super.hashCode();
                break;
            default:
                z = this.f1631;
                break;
        }
        int i2 = f1597 + 99;
        f1596 = i2 % 128;
        switch (i2 % 2 != 0 ? 'R' : '\'') {
            default:
                super.hashCode();
            case 'R':
                return z;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.v$9, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass9 extends BroadcastReceiver {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private /* synthetic */ v f1699;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass9(v vVar) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$9;-><init>(Lcom/soomla/traceback/i/v;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(vVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$9;-><init>(Lcom/soomla/traceback/i/v;)V");
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$9;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$9;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_v$9_onReceive_f4c5272cdf8b20ac538e45faaa202755(context, intent);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$9;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass9(v p1, StartTimeStats p2) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$9;-><init>(Lcom/soomla/traceback/i/v;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/i/v$9;-><init>(Lcom/soomla/traceback/i/v;)V")) {
                this.f1699 = p1;
            } else {
                this.f1699 = p1;
            }
        }

        public void safedk_v$9_onReceive_f4c5272cdf8b20ac538e45faaa202755(Context p0, Intent p1) {
            bq.m1004(p1);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private JSONObject m1254(String str) {
        JSONObject jSONObject = new JSONObject();
        boolean zIsEmpty = TextUtils.isEmpty(this.f1618.m948(m1282(1092, (char) 0, 14).intern()));
        switch (zIsEmpty ? (char) 31 : '\f') {
            case 31:
                this.f1618.m950(m1282(1092, (char) 0, 14).intern(), m1282(1106, (char) 7489, 5).intern());
                break;
        }
        long jM1241 = this.f1613.m1241(this.f1623.getPackageName());
        long jM1240 = this.f1613.m1240(this.f1623.getPackageName());
        if (jM1241 > 0) {
            try {
                jSONObject.put(m1282(1111, (char) 59136, 3).intern(), jM1241);
                int i = f1597 + 27;
                f1596 = i % 128;
                switch (i % 2 == 0 ? '*' : '5') {
                }
            } catch (JSONException e) {
                LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(1123, (char) 10759, 51).intern(), e);
            }
            LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(1123, (char) 10759, 51).intern(), e);
            this.f1609.m1421(this.f1623, jSONObject);
            br.m1014(jSONObject, this.f1626.m1141());
            return jSONObject;
        }
        if (jM1240 > 0) {
            int i2 = f1596 + 57;
            f1597 = i2 % 128;
            switch (i2 % 2 != 0 ? 'C' : (char) 26) {
                case 'C':
                    jSONObject.put(m1282(2738, (char) 53431, 5).intern(), jM1240);
                    break;
                default:
                    jSONObject.put(m1282(1114, (char) 53431, 3).intern(), jM1240);
                    break;
            }
        }
        if (zIsEmpty) {
            int i3 = f1596 + 73;
            f1597 = i3 % 128;
            if (i3 % 2 != 0) {
                jSONObject.put(m1282(9462, (char) 0, 4).intern(), true);
            } else {
                jSONObject.put(m1282(1117, (char) 0, 2).intern(), true);
            }
        }
        jSONObject.put(m1282(1119, (char) 0, 4).intern(), str);
        this.f1609.m1421(this.f1623, jSONObject);
        br.m1014(jSONObject, this.f1626.m1141());
        return jSONObject;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1365(List<String> list) {
        try {
            if (m1367()) {
                int i = f1597 + 117;
                f1596 = i % 128;
                switch (i % 2 == 0 ? (char) 26 : '\\') {
                    case '\\':
                        LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(1174, (char) 0, 46).intern());
                        break;
                    default:
                        LogUtils.ExtLogError(m1282(45, (char) 0, 24).intern(), m1282(28849, (char) 0, 84).intern());
                        break;
                }
            }
            if (!this.f1603) {
                LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(1220, (char) 0, 57).intern());
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (str.length() > 50) {
                    LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(1277, (char) 0, 17).intern()).append(str).append(m1282(1294, (char) 0, 38).intern()).toString());
                } else {
                    arrayList.add(str);
                }
            }
            String strIntern = m1282(1332, (char) 25007, 8).intern();
            switch (arrayList.size() > 0 ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    m1344(strIntern, m1268(arrayList), (JSONObject) null, true);
                    int i2 = f1596 + 79;
                    f1597 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    break;
            }
        } catch (Exception e) {
            bo.m976(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(1340, (char) 0, 18).intern()).append(list).toString(), e, true);
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1345(List<String> list) {
        Object[] objArr = null;
        try {
            switch (m1367() ? (char) 1 : (char) 0) {
                case 1:
                    LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(1358, (char) 0, 49).intern());
                    break;
                default:
                    if (!this.f1603) {
                        int i = f1596 + 47;
                        f1597 = i % 128;
                        if (i % 2 != 0) {
                        }
                        LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(1407, (char) 27497, 60).intern());
                    } else {
                        String strIntern = m1282(1467, (char) 0, 11).intern();
                        if (list != null && list.size() > 0) {
                            m1344(strIntern, m1268(list), (JSONObject) null, true);
                        }
                        int i2 = f1597 + 117;
                        f1596 = i2 % 128;
                        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                            case 0:
                                int length = objArr.length;
                        }
                    }
                    break;
            }
        } catch (Exception e) {
            bo.m976(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(1478, (char) 0, 20).intern()).append(list).toString(), e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002a, code lost:
    
        if (m1367() != false) goto L14;
     */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m1351(com.soomla.traceback.AdListener r5) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            int r2 = com.soomla.traceback.i.v.f1597
            int r2 = r2 + 79
            int r3 = r2 % 128
            com.soomla.traceback.i.v.f1596 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L5e
            r2 = r1
        Lf:
            switch(r2) {
                case 0: goto L22;
                default: goto L12;
            }
        L12:
            boolean r2 = r4.m1367()
            if (r2 == 0) goto L19
            r0 = r1
        L19:
            switch(r0) {
                case 0: goto L2c;
                default: goto L1c;
            }
        L1c:
            com.soomla.traceback.i.n r0 = r4.f1620
            r0.m1191(r5)
        L21:
            return
        L22:
            boolean r0 = r4.m1367()
            r2 = 50
            int r2 = r2 / 0
            if (r0 == 0) goto L1c
        L2c:
            r0 = 14
            r2 = 22
            java.lang.String r0 = m1282(r0, r1, r2)
            java.lang.String r0 = r0.intern()
            r1 = 1498(0x5da, float:2.099E-42)
            r2 = 34624(0x8740, float:4.8519E-41)
            r3 = 53
            java.lang.String r1 = m1282(r1, r2, r3)
            java.lang.String r1 = r1.intern()
            com.soomla.traceback.LogUtils.ExtLogError(r0, r1)
            int r0 = com.soomla.traceback.i.v.f1597
            int r0 = r0 + 13
            int r1 = r0 % 128
            com.soomla.traceback.i.v.f1596 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L5c
        L57:
            r0 = 23
            int r0 = r0 / 0
            goto L21
        L5c:
            goto L21
        L5e:
            r2 = r0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.v.m1351(com.soomla.traceback.AdListener):void");
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1353(final UserAdActionsCallback userAdActionsCallback) {
        String strIntern = m1282(14, (char) 0, 22).intern();
        try {
            if (m1367()) {
                int i = f1596 + 53;
                f1597 = i % 128;
                if (i % 2 != 0) {
                }
                String strIntern2 = m1282(1551, (char) 55881, 57).intern();
                LogUtils.ExtLogError(strIntern, strIntern2);
                userAdActionsCallback.onAdActionsFailed(strIntern2);
                return;
            }
            switch (!this.f1603 ? (char) 1 : (char) 0) {
                case 0:
                    switch (this.f1600 ? '-' : (char) 3) {
                        case '-':
                            int i2 = f1596 + 3;
                            f1597 = i2 % 128;
                            switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                                case 0:
                                    String strIntern3 = m1282(1674, (char) 0, 25).intern();
                                    LogUtils.ExtLogError(strIntern, strIntern3);
                                    userAdActionsCallback.onAdActionsFailed(strIntern3);
                                    break;
                                default:
                                    String strIntern4 = m1282(13294, (char) 0, 35).intern();
                                    LogUtils.ExtLogError(strIntern, strIntern4);
                                    userAdActionsCallback.onAdActionsFailed(strIntern4);
                                    break;
                            }
                            return;
                        default:
                            this.f1600 = true;
                            try {
                                if (!this.f1618.m946(m1282(1699, (char) 15488, 14).intern(), this.f1599.m642())) {
                                    List<AdAction> listM1248 = m1248(new JSONObject(this.f1618.m948(m1282(1699, (char) 15488, 14).intern())));
                                    this.f1600 = false;
                                    userAdActionsCallback.onAdActionsReceived(listM1248);
                                    int i3 = f1597 + 53;
                                    f1596 = i3 % 128;
                                    if (i3 % 2 == 0) {
                                    }
                                    return;
                                }
                            } catch (Exception e) {
                                bo.m976(strIntern, m1282(1713, (char) 0, 40).intern(), e, true);
                            }
                            this.f1608.m1390(m1282(1753, (char) 43761, 32).intern(), new r() { // from class: com.soomla.traceback.i.v.6

                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                private static int f1680;

                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private static char f1681;

                                /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                                private static char[] f1682;

                                /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
                                private static int f1683;

                                static {
                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$6;-><clinit>()V");
                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$6;-><clinit>()V");
                                        safedk_v$6_clinit_0bad4bcee843c1cb3276e17addb6f966();
                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$6;-><clinit>()V");
                                    }
                                }

                                static void safedk_v$6_clinit_0bad4bcee843c1cb3276e17addb6f966() {
                                    f1680 = 0;
                                    f1683 = 1;
                                    f1682 = new char[]{'S', 'O', 'M', 'L', 'A', ' ', 'o', 'm', 'l', 'a', 'T', 'r', 'c', 'e', 'b', 'k', 'u', 's', 'f', 'y', 'i', 'v', 'd', 'n', 'g', 'h', 't', ':', '.', 'E', 'p', 'U', 'V', 'W', 'X', 'Y'};
                                    f1681 = (char) 6;
                                }

                                @Override // com.soomla.traceback.i.r
                                /* JADX INFO: renamed from: ˏ */
                                public final void mo645(JSONObject jSONObject) {
                                    int i4 = f1683 + 25;
                                    f1680 = i4 % 128;
                                    if (i4 % 2 != 0) {
                                    }
                                    try {
                                        LogUtils.LogDebug(m1373("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u0001\u008e\u008e\b\t\n\u000b\u0006\n\r\u000e\u000f\b\r\u0010", 22, (byte) 31).intern(), m1373("\u0004\f¿¿\u000e\f\f\u0017\u000e\n\u0007\u0014\u000b\u0011\u000e\r\u000e\u0013\u0013\u000f\u0017\u0004\u0015\u0012\u000e\u0017\u0019\u001a\u001d\u000e\u0096", 31, (byte) 92).intern(), jSONObject);
                                        List<AdAction> listM1319 = v.m1319(jSONObject);
                                        v.m1317(v.this).m944(m1373("\u0015\u0012\u000e\u0017\u0019\u001a\u001d\u000e\u0018\u0010\u0006\u000f\u001f\u0013", 14, (byte) 16).intern(), jSONObject.toString());
                                        v.m1250(v.this);
                                        userAdActionsCallback.onAdActionsReceived(listM1319);
                                        int i5 = f1683 + 75;
                                        f1680 = i5 % 128;
                                        if (i5 % 2 != 0) {
                                        }
                                    } catch (Exception e2) {
                                        String string = new StringBuilder().append(m1373("#\u0011\u0006\u0007\u0011\u000b!\u0006\u0011\u0017\u0015\u0012\u001d\u0000\u0015\u0012\u000e\u0017\u0019\u001a\u001d\u000e\u0000\u0017\u0006\u0007\u000b\u0001\f\u000e\t\u0017\u0011\u0007\u001d\u0003", 36, (byte) 50).intern()).append(e2.getLocalizedMessage()).toString();
                                        LogUtils.LogError(m1373("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u0001\u008e\u008e\b\t\n\u000b\u0006\n\r\u000e\u000f\b\r\u0010", 22, (byte) 31).intern(), string);
                                        userAdActionsCallback.onAdActionsFailed(string);
                                    }
                                }

                                @Override // com.soomla.traceback.i.r
                                /* JADX INFO: renamed from: ॱ */
                                public final void mo646(bi biVar) {
                                    int iM940;
                                    v.m1250(v.this);
                                    switch (biVar != null ? '$' : 'b') {
                                        case '$':
                                            int i4 = f1683 + 85;
                                            f1680 = i4 % 128;
                                            switch (i4 % 2 != 0 ? (char) 0 : (char) 1) {
                                                case 1:
                                                    iM940 = biVar.m939().m940();
                                                    break;
                                                default:
                                                    iM940 = biVar.m939().m940();
                                                    int i5 = 21 / 0;
                                                    break;
                                            }
                                            int i6 = f1680 + 117;
                                            f1683 = i6 % 128;
                                            if (i6 % 2 == 0) {
                                            }
                                            break;
                                        default:
                                            iM940 = -1;
                                            break;
                                    }
                                    String string = new StringBuilder().append(m1373("#\u0011\u0006\u0007\u0011\u000b\u0019\f¹¹\u0015\u0012\u001d\u0000\u0015\u0012\u000e\u0017\u0019\u001a\u001d\u000e\u0000\u0017\u0006\u0007\u000b\u0001\f\u000e\t\u0017\u0011\u0007\u001d\u0003", 36, (byte) 69).intern()).append(iM940).toString();
                                    LogUtils.LogError(m1373("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u0001\u008e\u008e\b\t\n\u000b\u0006\n\r\u000e\u000f\b\r\u0010", 22, (byte) 31).intern(), string);
                                    userAdActionsCallback.onAdActionsFailed(string);
                                }

                                /* JADX WARN: Code duplicated, block: B:27:0x0066 A[PHI: r1 r2
                                  0x0066: PHI (r1v20 char) = (r1v15 char), (r1v36 char) binds: [B:36:0x00a5, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]
                                  0x0066: PHI (r2v6 char) = (r2v1 char), (r2v15 char) binds: [B:36:0x00a5, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Code duplicated, block: B:29:0x0078  */
                                /* JADX WARN: Code duplicated, block: B:31:0x007d  */
                                /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[PHI: r1 r2
                                  0x00a8: PHI (r1v16 char) = (r1v15 char), (r1v36 char) binds: [B:36:0x00a5, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]
                                  0x00a8: PHI (r2v2 char) = (r2v1 char), (r2v15 char) binds: [B:36:0x00a5, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
                                /* JADX WARN: Code duplicated, block: B:38:0x00b3 A[DONT_INVERT] */
                                /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
                                /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
                                /* JADX WARN: Code duplicated, block: B:42:0x00e7  */
                                /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
                                private static String m1373(String str, int i4, byte b) {
                                    char[] charArray;
                                    char c;
                                    char c2;
                                    int iM1099;
                                    int iM1102;
                                    int iM10910;
                                    int iM1103;
                                    char c3;
                                    int i5 = f1680 + 63;
                                    f1683 = i5 % 128;
                                    if (i5 % 2 == 0) {
                                    }
                                    if (str != null) {
                                        charArray = str.toCharArray();
                                        int i6 = f1680 + 59;
                                        f1683 = i6 % 128;
                                        if (i6 % 2 == 0) {
                                        }
                                    } else {
                                        charArray = str;
                                    }
                                    char[] cArr = charArray;
                                    char[] cArr2 = f1682;
                                    char c4 = f1681;
                                    char[] cArr3 = new char[i4];
                                    switch (i4 % 2 != 0 ? (char) 31 : '_') {
                                        case 31:
                                            i4--;
                                            cArr3[i4] = (char) (cArr[i4] - b);
                                            break;
                                    }
                                    switch (i4 > 1 ? ')' : 'R') {
                                        case ')':
                                            for (int i7 = 0; i7 < i4; i7 += 2) {
                                                int i8 = f1680 + 35;
                                                f1683 = i8 % 128;
                                                if (i8 % 2 != 0) {
                                                    c = cArr[i7];
                                                    c2 = cArr[i7 + 1];
                                                    switch (c == c2 ? '\'' : '&') {
                                                        case '&':
                                                            iM1099 = d.m1099(c, c4);
                                                            iM1102 = d.m1102(c, c4);
                                                            iM10910 = d.m1099(c2, c4);
                                                            iM1103 = d.m1102(c2, c4);
                                                            if (iM1102 == iM1103) {
                                                                c3 = 'M';
                                                            } else {
                                                                c3 = '.';
                                                            }
                                                            switch (c3) {
                                                                case '.':
                                                                    if (iM1099 == iM10910) {
                                                                        int iM1100 = d.m1100(iM1102, c4);
                                                                        int iM1101 = d.m1100(iM1103, c4);
                                                                        int iM1104 = d.m1101(iM1099, iM1100, c4);
                                                                        int iM1105 = d.m1101(iM10910, iM1101, c4);
                                                                        cArr3[i7] = cArr2[iM1104];
                                                                        cArr3[i7 + 1] = cArr2[iM1105];
                                                                    } else {
                                                                        int iM1106 = d.m1101(iM1099, iM1103, c4);
                                                                        int iM1107 = d.m1101(iM10910, iM1102, c4);
                                                                        cArr3[i7] = cArr2[iM1106];
                                                                        cArr3[i7 + 1] = cArr2[iM1107];
                                                                    }
                                                                    break;
                                                                default:
                                                                    int iM1108 = d.m1100(iM1099, c4);
                                                                    int iM1109 = d.m1100(iM10910, c4);
                                                                    int iM11010 = d.m1101(iM1108, iM1102, c4);
                                                                    int iM11011 = d.m1101(iM1109, iM1103, c4);
                                                                    cArr3[i7] = cArr2[iM11010];
                                                                    cArr3[i7 + 1] = cArr2[iM11011];
                                                                    break;
                                                            }
                                                            break;
                                                        default:
                                                            cArr3[i7] = (char) (c - b);
                                                            cArr3[i7 + 1] = (char) (c2 - b);
                                                            break;
                                                    }
                                                } else {
                                                    c = cArr[i7];
                                                    c2 = cArr[i7 >>> 1];
                                                    switch (c == c2 ? '\"' : '\b') {
                                                        case '\"':
                                                            cArr3[i7] = (char) (c - b);
                                                            cArr3[i7 + 1] = (char) (c2 - b);
                                                            break;
                                                        default:
                                                            iM1099 = d.m1099(c, c4);
                                                            iM1102 = d.m1102(c, c4);
                                                            iM10910 = d.m1099(c2, c4);
                                                            iM1103 = d.m1102(c2, c4);
                                                            if (iM1102 == iM1103) {
                                                                c3 = 'M';
                                                            } else {
                                                                c3 = '.';
                                                            }
                                                            switch (c3) {
                                                                case '.':
                                                                    if (iM1099 == iM10910) {
                                                                        int iM11012 = d.m1100(iM1102, c4);
                                                                        int iM11013 = d.m1100(iM1103, c4);
                                                                        int iM11014 = d.m1101(iM1099, iM11012, c4);
                                                                        int iM11015 = d.m1101(iM10910, iM11013, c4);
                                                                        cArr3[i7] = cArr2[iM11014];
                                                                        cArr3[i7 + 1] = cArr2[iM11015];
                                                                    } else {
                                                                        int iM11016 = d.m1101(iM1099, iM1103, c4);
                                                                        int iM11017 = d.m1101(iM10910, iM1102, c4);
                                                                        cArr3[i7] = cArr2[iM11016];
                                                                        cArr3[i7 + 1] = cArr2[iM11017];
                                                                    }
                                                                    break;
                                                                default:
                                                                    int iM11018 = d.m1100(iM1099, c4);
                                                                    int iM11019 = d.m1100(iM10910, c4);
                                                                    int iM110110 = d.m1101(iM11018, iM1102, c4);
                                                                    int iM110111 = d.m1101(iM11019, iM1103, c4);
                                                                    cArr3[i7] = cArr2[iM110110];
                                                                    cArr3[i7 + 1] = cArr2[iM110111];
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            }
                                            break;
                                    }
                                    return new String(cArr3);
                                }
                            });
                            return;
                    }
                default:
                    int i4 = f1597 + 107;
                    f1596 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    String strIntern5 = m1282(1608, (char) 0, 66).intern();
                    LogUtils.ExtLogError(strIntern, strIntern5);
                    userAdActionsCallback.onAdActionsFailed(strIntern5);
                    return;
            }
            bo.m976(strIntern, m1282(1785, (char) 45795, 29).intern(), e, true);
            userAdActionsCallback.onAdActionsFailed(m1282(1814, (char) 0, 14).intern());
        } catch (Exception e2) {
            bo.m976(strIntern, m1282(1785, (char) 45795, 29).intern(), e2, true);
            userAdActionsCallback.onAdActionsFailed(m1282(1814, (char) 0, 14).intern());
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1342(String str) {
        int i = f1597 + 63;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        switch (m1367() ? ',' : ':') {
            case ':':
                m1265().m684(str);
                break;
            default:
                int i2 = f1597 + 3;
                f1596 = i2 % 128;
                switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                    case 1:
                        LogUtils.ExtLogError(m1282(97, (char) 0, 4).intern(), m1282(20540, (char) 0, 88).intern());
                        break;
                    default:
                        LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(1828, (char) 0, 59).intern());
                        break;
                }
                int i3 = f1597 + 63;
                f1596 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1356(String str, double d, String str2) {
        switch (m1367() ? (char) 1 : (char) 0) {
            case 1:
                int i = f1596 + 45;
                f1597 = i % 128;
                switch (i % 2 != 0 ? (char) 16 : ']') {
                    case ']':
                        LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), m1282(1887, (char) 0, 64).intern());
                        break;
                    default:
                        LogUtils.ExtLogError(m1282(40, (char) 0, 6).intern(), m1282(27398, (char) 0, 76).intern());
                        break;
                }
                break;
            default:
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(m1282(1951, (char) 0, 4).intern(), str);
                    jSONObject.put(m1282(1955, (char) 36631, 5).intern(), d);
                    jSONObject.put(m1282(1960, (char) 63062, 4).intern(), str2);
                    m1344(m1282(1964, (char) 0, 13).intern(), jSONObject, (JSONObject) null, true);
                    int i2 = f1596 + 9;
                    f1597 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                } catch (JSONException e) {
                    LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(1977, (char) 31827, 23).intern(), e);
                    return;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1354(Object obj, Advertising.AdType adType, String str) {
        int i = f1596 + 5;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        ak akVarM1315 = m1315();
        switch (akVarM1315 != null ? 'W' : '\\') {
            case '\\':
                break;
            default:
                akVarM1315.m691(obj, adType, str);
                break;
        }
        int i2 = f1596 + 81;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 7 : '-') {
            case '-':
                break;
            default:
                Object obj2 = null;
                super.hashCode();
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
    public final void m1334(java.lang.Object r5, com.soomla.traceback.Advertising.AdType r6, java.lang.String r7) {
        /*
            r4 = this;
            r2 = 1
            r1 = 0
            int r0 = com.soomla.traceback.i.v.f1597
            int r0 = r0 + 101
            int r3 = r0 % 128
            com.soomla.traceback.i.v.f1596 = r3
            int r0 = r0 % 2
            if (r0 != 0) goto L38
            r0 = r1
        Lf:
            switch(r0) {
                case 1: goto L2c;
                default: goto L12;
            }
        L12:
            com.soomla.traceback.i.ak r0 = r4.m1315()
            r1 = 31
            int r1 = r1 / 0
            if (r0 == 0) goto L2b
        L1c:
            r0.m689(r5, r6, r7)
            int r0 = com.soomla.traceback.i.v.f1597
            int r0 = r0 + 99
            int r1 = r0 % 128
            com.soomla.traceback.i.v.f1596 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L2b
        L2b:
            return
        L2c:
            com.soomla.traceback.i.ak r0 = r4.m1315()
            if (r0 == 0) goto L36
        L32:
            switch(r2) {
                case 1: goto L1c;
                default: goto L35;
            }
        L35:
            goto L2b
        L36:
            r2 = r1
            goto L32
        L38:
            r0 = r2
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.v.m1334(java.lang.Object, com.soomla.traceback.Advertising$AdType, java.lang.String):void");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1323(Object obj, Advertising.AdType adType, String str) {
        ak akVarM1315 = m1315();
        switch (akVarM1315 != null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i = f1596 + 73;
                f1597 = i % 128;
                if (i % 2 != 0) {
                }
                akVarM1315.m690(obj, adType, str);
                break;
        }
        int i2 = f1597 + 87;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e A[Catch: all -> 0x004f, PHI: r0
      0x002e: PHI (r0v6 android.content.Context) = (r0v5 android.content.Context), (r0v7 android.content.Context) binds: [B:22:0x0048, B:14:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000f, B:9:0x0014, B:10:0x0017, B:12:0x0023, B:13:0x0026, B:15:0x002e, B:21:0x0046, B:16:0x0035), top: B:29:0x0003 }] */
    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private synchronized ak m1315() {
        ak akVar;
        Context context;
        synchronized (this) {
            int i = f1597 + 49;
            f1596 = i % 128;
            if (i % 2 == 0) {
            }
            switch (this.f1612 == null ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i2 = f1596 + 45;
                    f1597 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 0:
                            context = this.f1623;
                            if (context != null) {
                                this.f1612 = new ak(context);
                            }
                            break;
                        default:
                            context = this.f1623;
                            int i3 = 22 / 0;
                            if (context != null) {
                                this.f1612 = new ak(context);
                            }
                            break;
                    }
                    break;
            }
            akVar = this.f1612;
            int i4 = f1597 + 43;
            f1596 = i4 % 128;
            if (i4 % 2 == 0) {
            }
        }
        return akVar;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x001b  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static java.util.List<com.soomla.traceback.AdAction> m1248(org.json.JSONObject r5) throws org.json.JSONException {
        /*
            r0 = 0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 2000(0x7d0, float:2.803E-42)
            r3 = 7
            java.lang.String r2 = m1282(r2, r0, r3)
            java.lang.String r2 = r2.intern()
            org.json.JSONArray r2 = r5.getJSONArray(r2)
        L15:
            int r3 = r2.length()
            if (r0 >= r3) goto L36
            com.soomla.traceback.i.ay r3 = new com.soomla.traceback.i.ay
            org.json.JSONObject r4 = r2.getJSONObject(r0)
            r3.<init>(r4)
            r1.add(r3)
            int r0 = r0 + 1
            int r3 = com.soomla.traceback.i.v.f1597
            int r3 = r3 + 43
            int r4 = r3 % 128
            com.soomla.traceback.i.v.f1596 = r4
            int r3 = r3 % 2
            if (r3 != 0) goto L15
            goto L15
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.v.m1248(org.json.JSONObject):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1325(String str, Map<String, String> map) {
        Object obj = null;
        Object[] objArr = 0;
        int i = f1596 + 71;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                m1357(str, map, (String) null);
                break;
            default:
                m1357(str, map, (String) null);
                int length = (objArr == true ? 1 : 0).length;
                break;
        }
        int i2 = f1596 + 49;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? 'Q' : (char) 7) {
            case 'Q':
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1357(String str, Map<String, String> map, String str2) {
        Object obj = null;
        int i = f1597 + 83;
        f1596 = i % 128;
        switch (i % 2 == 0 ? 'M' : (char) 15) {
            case 'M':
                super.hashCode();
                if (map == null) {
                    return;
                }
                break;
            default:
                if (map == null) {
                    return;
                }
                break;
        }
        String hexString = Integer.toHexString(map.hashCode());
        String strM948 = this.f1618.m948(new StringBuilder().append(m1282(2007, (char) 0, 14).intern()).append(str).toString());
        switch (!TextUtils.isEmpty(strM948) ? 'a' : 'G') {
            case 'a':
                int i2 = f1596 + 31;
                f1597 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                if (strM948.equals(hexString)) {
                    return;
                }
                break;
        }
        this.f1618.m950(new StringBuilder().append(m1282(2007, (char) 0, 14).intern()).append(str).toString(), hexString);
        m1344(m1282(2021, (char) 40971, 9).intern(), m1292(str, map, str2), (JSONObject) null, true);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static JSONObject m1292(String str, Map<String, String> map, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(m1282(2030, (char) 36876, 3).intern(), str);
            jSONObject.put(m1282(2033, (char) 0, 3).intern(), new JSONObject(map));
            jSONObject.put(m1282(2036, (char) 63569, 4).intern(), str2);
            int i = f1596 + 39;
            f1597 = i % 128;
            if (i % 2 != 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(2040, (char) 40881, 30).intern(), e);
        }
        return jSONObject;
    }

    /* JADX WARN: Switch 'out' block B:11:0x0028 for B:14:0x0030 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static JSONObject m1268(List<String> list) {
        JSONObject jSONObject = new JSONObject();
        if (list != null) {
            int i = f1597 + 59;
            f1596 = i % 128;
            if (i % 2 == 0) {
            }
            switch (list.size() == 0 ? (char) 24 : '^') {
                case 24:
                    break;
                default:
                    JSONArray jSONArray = new JSONArray();
                    Iterator<String> it = list.iterator();
                    while (true) {
                        switch (it.hasNext() ? '>' : '\'') {
                            case '\'':
                                break;
                            default:
                                int i2 = f1597 + 125;
                                f1596 = i2 % 128;
                                if (i2 % 2 == 0) {
                                }
                                jSONArray.put(it.next());
                                break;
                        }
                        try {
                            jSONObject.put(m1282(2070, (char) 0, 4).intern(), jSONArray);
                        } catch (JSONException e) {
                            LogUtils.ExtLogError(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2074, (char) 10977, 19).intern()).append(e.getLocalizedMessage()).toString());
                        }
                        break;
                    }
                    break;
            }
            return jSONObject;
        }
        return jSONObject;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:12:0x0034. Please report as an issue. */
    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private synchronized void m1252() {
        int i = f1597 + 121;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                Thread thread = this.f1630;
                Object obj = null;
                super.hashCode();
                if (thread == null) {
                }
                break;
            default:
                if (this.f1630 == null) {
                }
                break;
        }
        this.f1630 = new Thread(new SafeRunnable() { // from class: com.soomla.traceback.i.v.8

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static int f1695;

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static int[] f1696;

            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static int f1697;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$8;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$8;-><clinit>()V");
                    safedk_v$8_clinit_e22afc9c5f0f067c22a1935e7dfee11a();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$8;-><clinit>()V");
                }
            }

            static void safedk_v$8_clinit_e22afc9c5f0f067c22a1935e7dfee11a() {
                f1695 = 0;
                f1697 = 1;
                f1696 = new int[]{-441715387, 272147914, 1504093894, -172288988, -460011796, -1640724400, -590609852, 204553453, -1309405031, -587851041, -1627459691, -1923252157, -1269837508, -781760387, -987107329, -1891705227, -543991197, 2138614769};
            }

            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                LogUtils.LogDebug(m1375(new int[]{-983251841, 721275384, 202201831, -1724681464, 610616385, -1052828465, 13351996, -2042123631, 817435860, -104691437, 673647962, 761046469}, 22).intern(), m1375(new int[]{-671168937, 958680725, 911156396, -1112811350, -1245470117, 1393505289, -1043184626, -157862123, -486671215, 1522204097, 2031648096, 1099620468, 2121376113, -1847848109, 190719943, 151612028, 777574509, -245908199, -1900778186, -1974214007, 1321612611, -1536255701, 772506948, 1032297210, 1601845027, -860224595}, 52).intern());
                while (!Thread.currentThread().isInterrupted()) {
                    try {
                        v.m1295(v.this, (bl) v.m1314(v.this).take());
                    } catch (InterruptedException e) {
                        LogUtils.LogError(m1375(new int[]{-983251841, 721275384, 202201831, -1724681464, 610616385, -1052828465, 13351996, -2042123631, 817435860, -104691437, 673647962, 761046469}, 22).intern(), m1375(new int[]{-671168937, 958680725, 911156396, -1112811350, -1245470117, 1393505289, -1043184626, -157862123, -486671215, 1522204097, 1699226370, 920502442, 250605101, -1996938407, -1141769881, -273221961, 1513686993, -755334412, 2033881486, 535459563, -1376231, 963136480, 649268801, -864577169, 2102566708, -573207801, 1313056781, -1759894124, 684728240, 1277796633, 1036537118, -700894470}, 62).intern());
                        synchronized (v.this) {
                            v.m1321(v.this);
                            return;
                        }
                    }
                }
            }

            /* JADX WARN: Switch 'out' block B:5:0x0021 for B:8:0x0025 already processed. Defaulting to fallback option. */
            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static String m1375(int[] iArr, int i2) {
                int i3 = f1695 + 97;
                f1697 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f1696.clone();
                int i4 = 0;
                while (true) {
                    switch (i4 < iArr.length ? (char) 1 : (char) 0) {
                        case 1:
                            int i5 = f1697 + 77;
                            f1695 = i5 % 128;
                            if (i5 % 2 != 0) {
                            }
                            cArr[0] = (char) (iArr[i4] >> 16);
                            cArr[1] = (char) iArr[i4];
                            cArr[2] = (char) (iArr[i4 + 1] >> 16);
                            cArr[3] = (char) iArr[i4 + 1];
                            h.m1114(cArr, iArr2, false);
                            cArr2[i4 << 1] = cArr[0];
                            cArr2[(i4 << 1) + 1] = cArr[1];
                            cArr2[(i4 << 1) + 2] = cArr[2];
                            cArr2[(i4 << 1) + 3] = cArr[3];
                            i4 += 2;
                            break;
                    }
                    String str = new String(cArr2, 0, i2);
                    int i6 = f1695 + 103;
                    f1697 = i6 % 128;
                    if (i6 % 2 == 0) {
                    }
                    return str;
                }
            }
        });
        SoomlaThreadBridge.threadStart(this.f1630);
        int i2 = f1597 + 21;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? 'C' : (char) 7) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0019 A[Catch: all -> 0x0041, TryCatch #0 {, blocks: (B:3:0x0001, B:6:0x000f, B:7:0x0012, B:9:0x0019, B:10:0x002a, B:15:0x0039), top: B:22:0x0001 }] */
    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private synchronized void m1320() {
        int i = f1596 + 43;
        f1597 = i % 128;
        switch (i % 2 != 0 ? '\r' : 'O') {
            case 'O':
                if (this.f1605 == null) {
                    this.f1605 = new Thread(new SafeRunnable() { // from class: com.soomla.traceback.i.v.10

                        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                        private static int f1638;

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static char f1639;

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static char f1640;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static char f1641;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static char f1642;

                        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                        private static int f1643;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$10;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$10;-><clinit>()V");
                                safedk_v$10_clinit_a6f13594087cc6e9a7a45a9d18bc5c23();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$10;-><clinit>()V");
                            }
                        }

                        static void safedk_v$10_clinit_a6f13594087cc6e9a7a45a9d18bc5c23() {
                            f1643 = 0;
                            f1638 = 1;
                            f1640 = (char) 56017;
                            f1641 = (char) 13638;
                            f1639 = (char) 8539;
                            f1642 = (char) 28234;
                        }

                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            LogUtils.LogDebug(m1368("\uf4d1쓫腳ೈ훛귺᫊Ḏ쮏둶瑀\udf99됣돠慦\uee1bאָ먎買驽אָ먎虘勬").intern(), m1368("뒙簕אָ먎턏ᖺ\u0c75돽ⷍᷬ\udefc禺ᮦꯥ髯㳶釬恷颽鑌循ﰆ㠱\udf98焓퓎텎\uf3d8\ue09dƵ㠱\udf98恌\uf2e2焓퓎謷熧農昇袡뜺鷐\uf1b1뢷䅎אָ먎턏ᖺ䔭\ueaf5㦩쏱").intern());
                            while (!Thread.currentThread().isInterrupted()) {
                                try {
                                    synchronized (v.this) {
                                        try {
                                            v.this.wait();
                                            v.m1313(v.this).removeCallbacksAndMessages(null);
                                            v.m1313(v.this).postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.i.v.10.3

                                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                                private static long f1645;

                                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                                private static int f1646;

                                                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                                private static int f1647;

                                                static {
                                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$10$3;-><clinit>()V");
                                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$10$3;-><clinit>()V");
                                                        safedk_v$10$3_clinit_4c90e2b5ba65f9166cfbda8f0c714d8c();
                                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$10$3;-><clinit>()V");
                                                    }
                                                }

                                                static void safedk_v$10$3_clinit_4c90e2b5ba65f9166cfbda8f0c714d8c() {
                                                    f1646 = 0;
                                                    f1647 = 1;
                                                    f1645 = -6127664689972791816L;
                                                }

                                                @Override // com.soomla.traceback.i.w
                                                public final void safeRun() {
                                                    synchronized (v.this) {
                                                        try {
                                                            v.m1303(v.this);
                                                        } catch (Throwable th) {
                                                            LogUtils.LogError(m1369("썥盎㍽ﾘ렡敍⇧\ue21b꺃欚ᑥ탂鴨妸ᨪ읡菉䰮ࢇ㗥\uf67d닒缽").intern(), m1369("瘡쎜姈ퟩ洓אָ焞转ҕ銿⣖\ua6fa㰚䨲쀖干힞涬\ufbc4燿輟խ鍈⥽ꚏ㲬䪂샠帅퐦扎\uf862").intern(), th);
                                                        }
                                                    }
                                                }

                                                /* JADX WARN: Failed to find 'out' block for switch in B:10:0x002d. Please report as an issue. */
                                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                                private static String m1369(String str) {
                                                    char[] charArray;
                                                    int i2 = 1;
                                                    int i3 = f1647 + 119;
                                                    f1646 = i3 % 128;
                                                    if (i3 % 2 != 0) {
                                                    }
                                                    if (str != null) {
                                                        int i4 = f1647 + 7;
                                                        f1646 = i4 % 128;
                                                        if (i4 % 2 != 0) {
                                                        }
                                                        charArray = str.toCharArray();
                                                        int i5 = f1647 + 121;
                                                        f1646 = i5 % 128;
                                                        switch (i5 % 2 != 0 ? (char) 1 : (char) 0) {
                                                        }
                                                    } else {
                                                        charArray = str;
                                                    }
                                                    char[] cArr = charArray;
                                                    char c = cArr[0];
                                                    char[] cArr2 = new char[cArr.length - 1];
                                                    while (true) {
                                                        switch (i2 < cArr.length ? '\n' : 'H') {
                                                            case 'H':
                                                                return new String(cArr2);
                                                            default:
                                                                cArr2[i2 - 1] = (char) (((long) (cArr[i2] ^ (i2 * c))) ^ f1645);
                                                                i2++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }, v.m1257(v.this) ? v.m1253(v.this) : 0L);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } catch (InterruptedException e) {
                                    LogUtils.LogError(m1368("\uf4d1쓫腳ೈ훛귺᫊Ḏ쮏둶瑀\udf99됣돠慦\uee1bאָ먎買驽אָ먎虘勬").intern(), m1368("ᗙ揠אָ먎턏ᖺ\u0c75돽ⷍᷬ\udefc禺ᮦꯥ髯㳶釬恷颽鑌循ﰆ㠱\udf98ټ딼㙳聾農昇\ue09dƵ埽臆\u0090溠\ue09dƵ⠖껏젏㨽水\ue01b菂䰢뉁蚍⭩䲠끝欚㹬挏⬐\u1af2彤姊髯㳶ƀ臟䔭\ueaf5").intern());
                                    synchronized (v.this) {
                                        v.m1259(v.this);
                                        return;
                                    }
                                }
                            }
                        }

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static String m1368(String str) {
                            char[] charArray = str != null ? str.toCharArray() : str;
                            char[] cArr = new char[charArray.length];
                            char[] cArr2 = new char[2];
                            int i2 = f1638 + 11;
                            f1643 = i2 % 128;
                            if (i2 % 2 != 0) {
                            }
                            int i3 = 0;
                            while (true) {
                                switch (i3 < charArray.length ? '6' : (char) 27) {
                                    case 27:
                                        String str2 = new String(cArr, 1, (int) cArr[0]);
                                        int i4 = f1643 + 55;
                                        f1638 = i4 % 128;
                                        switch (i4 % 2 == 0 ? ' ' : (char) 29) {
                                            default:
                                                Object[] objArr = null;
                                                int length = objArr.length;
                                            case 29:
                                                return str2;
                                        }
                                        break;
                                    default:
                                        cArr2[0] = charArray[i3];
                                        cArr2[1] = charArray[i3 + 1];
                                        i.m1115(cArr2, f1641, f1640, f1639, f1642);
                                        cArr[i3] = cArr2[0];
                                        cArr[i3 + 1] = cArr2[1];
                                        i3 += 2;
                                        break;
                                }
                            }
                        }
                    });
                    SoomlaThreadBridge.threadStart(this.f1605);
                }
                break;
            default:
                int i2 = 6 / 0;
                if (this.f1605 == null) {
                    this.f1605 = new Thread(new SafeRunnable() { // from class: com.soomla.traceback.i.v.10

                        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                        private static int f1638;

                        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                        private static char f1639;

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static char f1640;

                        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                        private static char f1641;

                        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                        private static char f1642;

                        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                        private static int f1643;

                        static {
                            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$10;-><clinit>()V");
                            if (DexBridge.isSDKEnabled("com.soomla")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$10;-><clinit>()V");
                                safedk_v$10_clinit_a6f13594087cc6e9a7a45a9d18bc5c23();
                                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$10;-><clinit>()V");
                            }
                        }

                        static void safedk_v$10_clinit_a6f13594087cc6e9a7a45a9d18bc5c23() {
                            f1643 = 0;
                            f1638 = 1;
                            f1640 = (char) 56017;
                            f1641 = (char) 13638;
                            f1639 = (char) 8539;
                            f1642 = (char) 28234;
                        }

                        @Override // com.soomla.traceback.i.w
                        public final void safeRun() {
                            LogUtils.LogDebug(m1368("\uf4d1쓫腳ೈ훛귺᫊Ḏ쮏둶瑀\udf99됣돠慦\uee1bאָ먎買驽אָ먎虘勬").intern(), m1368("뒙簕אָ먎턏ᖺ\u0c75돽ⷍᷬ\udefc禺ᮦꯥ髯㳶釬恷颽鑌循ﰆ㠱\udf98焓퓎텎\uf3d8\ue09dƵ㠱\udf98恌\uf2e2焓퓎謷熧農昇袡뜺鷐\uf1b1뢷䅎אָ먎턏ᖺ䔭\ueaf5㦩쏱").intern());
                            while (!Thread.currentThread().isInterrupted()) {
                                try {
                                    synchronized (v.this) {
                                        try {
                                            v.this.wait();
                                            v.m1313(v.this).removeCallbacksAndMessages(null);
                                            v.m1313(v.this).postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.i.v.10.3

                                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                                private static long f1645;

                                                /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                                                private static int f1646;

                                                /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                                                private static int f1647;

                                                static {
                                                    Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$10$3;-><clinit>()V");
                                                    if (DexBridge.isSDKEnabled("com.soomla")) {
                                                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                                        startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$10$3;-><clinit>()V");
                                                        safedk_v$10$3_clinit_4c90e2b5ba65f9166cfbda8f0c714d8c();
                                                        startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$10$3;-><clinit>()V");
                                                    }
                                                }

                                                static void safedk_v$10$3_clinit_4c90e2b5ba65f9166cfbda8f0c714d8c() {
                                                    f1646 = 0;
                                                    f1647 = 1;
                                                    f1645 = -6127664689972791816L;
                                                }

                                                @Override // com.soomla.traceback.i.w
                                                public final void safeRun() {
                                                    synchronized (v.this) {
                                                        try {
                                                            v.m1303(v.this);
                                                        } catch (Throwable th) {
                                                            LogUtils.LogError(m1369("썥盎㍽ﾘ렡敍⇧\ue21b꺃欚ᑥ탂鴨妸ᨪ읡菉䰮ࢇ㗥\uf67d닒缽").intern(), m1369("瘡쎜姈ퟩ洓אָ焞转ҕ銿⣖\ua6fa㰚䨲쀖干힞涬\ufbc4燿輟խ鍈⥽ꚏ㲬䪂샠帅퐦扎\uf862").intern(), th);
                                                        }
                                                    }
                                                }

                                                /* JADX WARN: Failed to find 'out' block for switch in B:10:0x002d. Please report as an issue. */
                                                /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                                                private static String m1369(String str) {
                                                    char[] charArray;
                                                    int i3 = 1;
                                                    int i4 = f1647 + 119;
                                                    f1646 = i4 % 128;
                                                    if (i4 % 2 != 0) {
                                                    }
                                                    if (str != null) {
                                                        int i5 = f1647 + 7;
                                                        f1646 = i5 % 128;
                                                        if (i5 % 2 != 0) {
                                                        }
                                                        charArray = str.toCharArray();
                                                        int i6 = f1647 + 121;
                                                        f1646 = i6 % 128;
                                                        switch (i6 % 2 != 0 ? (char) 1 : (char) 0) {
                                                        }
                                                    } else {
                                                        charArray = str;
                                                    }
                                                    char[] cArr = charArray;
                                                    char c = cArr[0];
                                                    char[] cArr2 = new char[cArr.length - 1];
                                                    while (true) {
                                                        switch (i3 < cArr.length ? '\n' : 'H') {
                                                            case 'H':
                                                                return new String(cArr2);
                                                            default:
                                                                cArr2[i3 - 1] = (char) (((long) (cArr[i3] ^ (i3 * c))) ^ f1645);
                                                                i3++;
                                                                break;
                                                        }
                                                    }
                                                }
                                            }, v.m1257(v.this) ? v.m1253(v.this) : 0L);
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                } catch (InterruptedException e) {
                                    LogUtils.LogError(m1368("\uf4d1쓫腳ೈ훛귺᫊Ḏ쮏둶瑀\udf99됣돠慦\uee1bאָ먎買驽אָ먎虘勬").intern(), m1368("ᗙ揠אָ먎턏ᖺ\u0c75돽ⷍᷬ\udefc禺ᮦꯥ髯㳶釬恷颽鑌循ﰆ㠱\udf98ټ딼㙳聾農昇\ue09dƵ埽臆\u0090溠\ue09dƵ⠖껏젏㨽水\ue01b菂䰢뉁蚍⭩䲠끝欚㹬挏⬐\u1af2彤姊髯㳶ƀ臟䔭\ueaf5").intern());
                                    synchronized (v.this) {
                                        v.m1259(v.this);
                                        return;
                                    }
                                }
                            }
                        }

                        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                        private static String m1368(String str) {
                            char[] charArray = str != null ? str.toCharArray() : str;
                            char[] cArr = new char[charArray.length];
                            char[] cArr2 = new char[2];
                            int i3 = f1638 + 11;
                            f1643 = i3 % 128;
                            if (i3 % 2 != 0) {
                            }
                            int i4 = 0;
                            while (true) {
                                switch (i4 < charArray.length ? '6' : (char) 27) {
                                    case 27:
                                        String str2 = new String(cArr, 1, (int) cArr[0]);
                                        int i5 = f1643 + 55;
                                        f1638 = i5 % 128;
                                        switch (i5 % 2 == 0 ? ' ' : (char) 29) {
                                            default:
                                                Object[] objArr = null;
                                                int length = objArr.length;
                                            case 29:
                                                return str2;
                                        }
                                        break;
                                    default:
                                        cArr2[0] = charArray[i4];
                                        cArr2[1] = charArray[i4 + 1];
                                        i.m1115(cArr2, f1641, f1640, f1639, f1642);
                                        cArr[i4] = cArr2[0];
                                        cArr[i4 + 1] = cArr2[1];
                                        i4 += 2;
                                        break;
                                }
                            }
                        }
                    });
                    SoomlaThreadBridge.threadStart(this.f1605);
                }
                break;
        }
        int i3 = f1596 + 21;
        f1597 = i3 % 128;
        if (i3 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1344(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, boolean z) {
        double dM628;
        int i = f1596 + 115;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        if (m1367()) {
            return;
        }
        if (!this.f1629) {
            switch (m1282(297, (char) 0, 8).intern().equals(str) ? (char) 1 : (char) 0) {
                case 1:
                    double dRandom = Math.random() * 100.0d;
                    if (!this.f1629 && this.f1599 != null) {
                        int i2 = f1597 + 65;
                        f1596 = i2 % 128;
                        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                            case 0:
                                dM628 = this.f1599.m628();
                                break;
                            default:
                                dM628 = this.f1599.m628();
                                int i3 = 36 / 0;
                                break;
                        }
                    } else {
                        dM628 = 100.0d;
                    }
                    if (dRandom >= dM628) {
                        LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2132, (char) 8237, 11).intern()).append(str).append(m1282(2143, (char) 0, 30).intern()).toString());
                        return;
                    }
                    break;
            }
        }
        LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2093, (char) 2825, 22).intern()).append(str).append(m1282(2115, (char) 0, 17).intern()).toString(), jSONObject);
        final JSONObject jSONObjectM1389 = this.f1608.m1389(jSONObject);
        SafeRunnable safeRunnable = new SafeRunnable() { // from class: com.soomla.traceback.i.v.7

            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
            private static char[] f1686;

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private static long f1687;

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private static int f1688;

            /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
            private static int f1689;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/v$7;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/v$7;-><clinit>()V");
                    safedk_v$7_clinit_95467f85931cfbbbe433e1daf5fec7c5();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/v$7;-><clinit>()V");
                }
            }

            static void safedk_v$7_clinit_95467f85931cfbbbe433e1daf5fec7c5() {
                f1689 = 0;
                f1688 = 1;
                f1687 = 7941675002014914892L;
                f1686 = new char[]{61438, 13998, 23930, 25604, 35537, 53648, 63557, 7914, 9634, 19566, 37688, 47493, 49244, 59173, 3575, 21688, 31502, 33220, 43159, 53096, 5694, 15610, 47726, 25347, 2252, 12772, 57187, 33849, 44422, 19280, 28713, 6626, 50879, 60484, 38357, 45706, 22637, 314, 11924, 54284, 64783, 39661, 17316, 26996, 5768, 16282, 58721, 33313, 44029, 20766, 32336, 25995, 48335, 55126, 60983, 248, 23483, 29206, 38107, 44974, 50787, 6515, 13197, 19010, 27991, 34800, 57018, 61721, 3025, 8854, 17789, 40050, 'T', 55614, 45793, 35725, 25950, 15899, 6120, 61792, 51727, 41868, 31883, 22049, 12286, 2232, 57864, 47889, 38070, 28265, 18230, 8400, 63952, 54091, 44257, 34208, 24392, 14412, 4566, 60261, 50237, 40441, 30418, 20500, 52984, 6127, 31789, 17754, 43908, 61673, 55662, 16289, 1246, 27912, 45569, 39092, 57603, 50787, 11405, 30152, 23156, 41138, 35247, 60928, 14080, 7566, 25133, 19309, 37276, 63192, 57160, 9649, 2806, 21289, 47190, 40592, 59248, 52344, 4769, 31703, 16404, 43333, 36855, 54314, 15697, 910, 26833, 45370, 38880, 64735, 50444, 10827, 28896, 22828, 48737, 33946, 60871, 12876, 6315, 25057, 17950, 44888, 62921, 't', 55612, 45767, 35735, 25941, 15887, 6075, 61771, 51731, 41944, 31897, 22070, 12260, 't', 55612, 45767, 35735, 25941, 15887, 6075, 61771, 51717, 41922, 31900, 'a', 55612, 45800, 35735, 22967, 32972, 60184, 53881, 15536, 26542, 20059, 43138, 37878, 64055, 9572, 4049, 30274, 20807, 48052, 58101, 52550, 14239, 7878, 31034, 41063, 35498, 62810, 56406, 1715, 25085, 18465, 45719, 40389, 50187, 12090, 2469, 28701, 23371, 34180, 60642, 55160, 15918, 't', 55612, 45767, 35725, 25950, 15893, 6076, 1596, 57207, 46265, 36255, 25366, 14412, 4590, 63282, 52348, 42397};
            }

            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                if (v.m1260(v.this).m643().contains(str)) {
                    LogUtils.LogDebug(m1374(22, 0, (char) 61357).intern(), new StringBuilder().append(m1374(29, 22, (char) 47648).intern()).append(str).append(m1374(21, 51, (char) 26027).intern()).toString());
                    int i4 = f1688 + 49;
                    f1689 = i4 % 128;
                    switch (i4 % 2 != 0 ? 'T' : '1') {
                        case '1':
                            break;
                        default:
                            Object obj = null;
                            super.hashCode();
                            break;
                    }
                    return;
                }
                LogUtils.LogDebug(m1374(22, 0, (char) 61357).intern(), new StringBuilder().append(m1374(32, 72, (char) 0).intern()).append(str).toString());
                bl blVarM1277 = v.m1277(v.this, str, jSONObjectM1389, jSONObject, jSONObject2);
                if (blVarM1277 == null) {
                    int i5 = f1688 + 93;
                    f1689 = i5 % 128;
                    if (i5 % 2 != 0) {
                    }
                    LogUtils.LogError(m1374(22, 0, (char) 61357).intern(), m1374(59, 104, (char) 52944).intern());
                    return;
                }
                switch (!str.equals(m1374(13, 163, (char) 0).intern()) ? (char) 1 : (char) 0) {
                    default:
                        int i6 = f1689 + 69;
                        f1688 = i6 % 128;
                        if (i6 % 2 == 0) {
                        }
                        if (!str.equals(m1374(11, 176, (char) 0).intern())) {
                            if (str.equals(m1374(7, 229, (char) 0).intern())) {
                                v.m1274(v.this).m950(m1374(10, 236, (char) 1621).intern(), new StringBuilder().append(v.m1261(v.this).m1388()).toString());
                            }
                            break;
                        }
                    case 0:
                        try {
                            blVarM1277.m964().put(m1374(4, 187, (char) 0).intern(), v.m1258(v.this).m1236().size());
                        } catch (Exception e) {
                            LogUtils.LogError(m1374(22, 0, (char) 61357).intern(), new StringBuilder().append(m1374(38, 191, (char) 23026).intern()).append(e.getLocalizedMessage()).toString());
                        }
                        break;
                }
                v.m1314(v.this).add(blVarM1277);
                v.m1258(v.this).m1242();
            }

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static String m1374(int i4, int i5, char c) {
                char[] cArr;
                int i6;
                int i7;
                int i8 = f1688 + 83;
                f1689 = i8 % 128;
                switch (i8 % 2 != 0 ? (char) 22 : '2') {
                    case '2':
                        cArr = new char[i4];
                        i6 = 0;
                        break;
                    default:
                        cArr = new char[i4];
                        i6 = 1;
                        break;
                }
                while (i6 < i4) {
                    int i9 = f1689 + 31;
                    f1688 = i9 % 128;
                    switch (i9 % 2 == 0 ? (char) 2 : (char) 18) {
                        case 2:
                            cArr[i6] = (char) ((((long) f1686[i5 / i6]) | (((long) i6) | f1687)) - ((long) c));
                            i7 = i6 + 2;
                            break;
                        default:
                            cArr[i6] = (char) ((((long) f1686[i5 + i6]) ^ (((long) i6) * f1687)) ^ ((long) c));
                            i7 = i6 + 1;
                            break;
                    }
                    i6 = i7;
                }
                return new String(cArr);
            }
        };
        switch (!z ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                if (bq.m986()) {
                    safeRunnable.run();
                    int i4 = f1596 + 109;
                    f1597 = i4 % 128;
                    switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
                        case 0:
                            break;
                        default:
                            Object obj = null;
                            super.hashCode();
                            break;
                    }
                    return;
                }
                break;
        }
        SoomlaThreadBridge.threadStart(new Thread(safeRunnable));
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0043 A[Catch: all -> 0x0070, DONT_GENERATE, TryCatch #0 {, blocks: (B:7:0x0039, B:9:0x003f, B:13:0x0045, B:14:0x004c, B:11:0x0043), top: B:36:0x0039 }] */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private void m1255() {
        if (TextUtils.isEmpty(m1265().m683())) {
            return;
        }
        LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), m1282(2173, (char) 0, 25).intern());
        Queue<bl> queueM936 = this.f1604.m936(this.f1599.m633());
        synchronized (this) {
            if (queueM936 != null) {
                if (!queueM936.isEmpty() && this.f1628 == null) {
                    this.f1628 = new ArrayList();
                    while (true) {
                        bl blVarPoll = queueM936.poll();
                        if (blVarPoll == null) {
                            break;
                        }
                        if (TextUtils.isEmpty(blVarPoll.m962())) {
                            blVarPoll.m961(m1265().m683());
                        }
                        this.f1628.add(blVarPoll);
                    }
                    synchronized (this) {
                        if (this.f1628.isEmpty()) {
                            this.f1628 = null;
                        } else {
                            SoomlaThreadBridge.threadStart(new Thread(new SafeRunnable() { // from class: com.soomla.traceback.i.v.4
                                @Override // com.soomla.traceback.i.w
                                public final void safeRun() {
                                    boolean zM1271 = v.m1271(v.this);
                                    if (zM1271) {
                                        Iterator it = v.m1284(v.this).iterator();
                                        while (it.hasNext()) {
                                            v.m1272(v.this).m935((bl) it.next());
                                        }
                                    }
                                    synchronized (v.this) {
                                        v.m1288(v.this);
                                    }
                                    if (zM1271) {
                                        v.m1285(v.this);
                                    }
                                }
                            }));
                        }
                    }
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:51:0x0110 A[Catch: Exception -> 0x0031, TRY_LEAVE, TryCatch #0 {Exception -> 0x0031, blocks: (B:3:0x0006, B:4:0x0011, B:8:0x0023, B:14:0x0060, B:17:0x0085, B:18:0x0088, B:21:0x009a, B:30:0x00bb, B:33:0x00c8, B:34:0x00cb, B:40:0x00e4, B:58:0x014b, B:59:0x0151, B:51:0x0110, B:57:0x012d, B:46:0x00fe, B:49:0x010c, B:45:0x00f7), top: B:66:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b A[Catch: Exception -> 0x0031, TryCatch #0 {Exception -> 0x0031, blocks: (B:3:0x0006, B:4:0x0011, B:8:0x0023, B:14:0x0060, B:17:0x0085, B:18:0x0088, B:21:0x009a, B:30:0x00bb, B:33:0x00c8, B:34:0x00cb, B:40:0x00e4, B:58:0x014b, B:59:0x0151, B:51:0x0110, B:57:0x012d, B:46:0x00fe, B:49:0x010c, B:45:0x00f7), top: B:66:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0151 A[Catch: Exception -> 0x0031, TRY_LEAVE, TryCatch #0 {Exception -> 0x0031, blocks: (B:3:0x0006, B:4:0x0011, B:8:0x0023, B:14:0x0060, B:17:0x0085, B:18:0x0088, B:21:0x009a, B:30:0x00bb, B:33:0x00c8, B:34:0x00cb, B:40:0x00e4, B:58:0x014b, B:59:0x0151, B:51:0x0110, B:57:0x012d, B:46:0x00fe, B:49:0x010c, B:45:0x00f7), top: B:66:0x0006 }] */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private boolean m1249() {
        String strM626;
        int i;
        int i2;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<bl> it = this.f1628.iterator();
            while (it.hasNext()) {
                int i3 = f1597 + 93;
                f1596 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                jSONArray.put(it.next().m964());
            }
            JSONObject jSONObjectM1384 = this.f1608.m1384(this.f1608.m1385(), false, false);
            jSONObjectM1384.put(m1282(2198, (char) 26333, 6).intern(), jSONArray);
            ae aeVar = this.f1625;
            switch (!this.f1629 ? (char) 1 : (char) 0) {
                case 1:
                    int i4 = f1597 + 73;
                    f1596 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    strM626 = this.f1599.m626();
                    break;
                default:
                    strM626 = this.f1599.m624();
                    int i5 = f1597 + 91;
                    f1596 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    break;
            }
            bi biVarM953 = bk.m953(jSONObjectM1384, aeVar.m604(strM626));
            switch (biVarM953 != null ? 'Z' : 'A') {
                case 'Z':
                    int i6 = f1596 + 17;
                    f1597 = i6 % 128;
                    switch (i6 % 2 != 0 ? 'L' : '\'') {
                        case '\'':
                            switch (biVarM953.m939().m940() >= 200 ? (char) 30 : '7') {
                                case 30:
                                    if (biVarM953.m939().m940() <= 299) {
                                        i = f1597 + 81;
                                        f1596 = i % 128;
                                        if (i % 2 == 0) {
                                        }
                                        LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), m1282(2204, (char) 46668, 37).intern(), jSONArray);
                                        return true;
                                    }
                                    break;
                            }
                            if (biVarM953.m939().m940() == 403) {
                                i2 = f1596 + 123;
                                f1597 = i2 % 128;
                                if (i2 % 2 != 0) {
                                    m1310(true);
                                    return false;
                                }
                                m1310(true);
                                return true;
                            }
                            LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2241, (char) 0, 51).intern()).append(biVarM953.m939().m940()).append(m1282(2292, (char) 13777, 1).intern()).append(biVarM953.m939().m941()).toString());
                            break;
                        default:
                            switch (biVarM953.m939().m940() >= 11863 ? (char) 0 : (char) 1) {
                                case 0:
                                    if (biVarM953.m939().m940() <= 299) {
                                        i = f1597 + 81;
                                        f1596 = i % 128;
                                        if (i % 2 == 0) {
                                        }
                                        LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), m1282(2204, (char) 46668, 37).intern(), jSONArray);
                                        return true;
                                    }
                                    break;
                            }
                            if (biVarM953.m939().m940() == 403) {
                                i2 = f1596 + 123;
                                f1597 = i2 % 128;
                                if (i2 % 2 != 0) {
                                    m1310(true);
                                    return false;
                                }
                                m1310(true);
                                return true;
                            }
                            LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2241, (char) 0, 51).intern()).append(biVarM953.m939().m940()).append(m1282(2292, (char) 13777, 1).intern()).append(biVarM953.m939().m941()).toString());
                            break;
                    }
                    break;
            }
        } catch (Exception e) {
            LogUtils.LogError(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2293, (char) 0, 31).intern()).append(e.toString()).toString());
        }
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private bl m1289(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        String strOptString;
        String strIntern;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
            LogUtils.LogDebug(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2390, (char) 23326, 25).intern()).append(str).toString());
        }
        try {
            JSONObject jSONObjectM1384 = this.f1608.m1384(jSONObject, true, str.equals(m1282(2415, (char) 0, 7).intern()));
            switch (jSONObjectM1384 == null ? '4' : 'P') {
                case '4':
                    int i = f1597 + 79;
                    f1596 = i % 128;
                    if (i % 2 == 0) {
                        LogUtils.LogError(m1282(51, (char) 0, 72).intern(), m1282(21269, (char) 0, 18).intern());
                        return null;
                    }
                    LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(2422, (char) 0, 30).intern());
                    return null;
                default:
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put(m1282(2452, (char) 14477, 4).intern(), str);
                    br.m1014(jSONObject4, jSONObject2);
                    String strIntern2 = m1282(2456, (char) 0, 9).intern();
                    switch (jSONObject3 != null ? (char) 1 : (char) 0) {
                        case 0:
                            strOptString = strIntern2;
                            break;
                        default:
                            int i2 = f1597 + 13;
                            f1596 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            strOptString = jSONObject3.optString(bb.f1173);
                            jSONObject4.put(bb.f1189, jSONObject3.optString(bb.f1189, null));
                            break;
                    }
                    switch (TextUtils.isEmpty(strOptString) ? (char) 21 : 'V') {
                        case 'V':
                            strIntern = strOptString;
                            break;
                        default:
                            strIntern = m1282(2465, (char) 28102, 4).intern();
                            break;
                    }
                    jSONObject4.put(bb.f1162, strIntern);
                    if (!jSONObject4.has(bb.f1167)) {
                        int i3 = f1597 + 9;
                        f1596 = i3 % 128;
                        if (i3 % 2 == 0) {
                            jSONObject4.put(bb.f1167, strIntern);
                            int i4 = 18 / 0;
                        } else {
                            jSONObject4.put(bb.f1167, strIntern);
                        }
                    }
                    br.m1014(jSONObject4, jSONObjectM1384);
                    return new bl(bg.m929(jSONObject4), false);
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2469, (char) 0, 38).intern()).append(e.getLocalizedMessage()).toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private synchronized void m1286() {
        int i = f1597 + 15;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                notify();
                Object obj = null;
                super.hashCode();
                break;
            default:
                notify();
                break;
        }
        int i2 = f1597 + 63;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x0166  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0045 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0045 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m1300(Context context, Intent intent) {
        int i;
        char c;
        if (intent != null) {
            try {
                if (z.m1414(context)) {
                    return;
                }
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, m1282(2544, (char) 0, 8).intern());
                if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 == null) {
                    strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = m1282(2552, (char) 0, 4).intern();
                }
                z.m1413(context, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                for (ResolveInfo resolveInfo : context.getPackageManager().queryBroadcastReceivers(new Intent(m1282(2556, (char) 0, 36).intern()), 0)) {
                    try {
                        switch (((PackageItemInfo) resolveInfo.activityInfo).packageName.equals(context.getPackageName()) ? '5' : 'b') {
                            case '5':
                                int i2 = f1597 + 55;
                                f1596 = i2 % 128;
                                if (i2 % 2 != 0) {
                                    switch (m1282(2556, (char) 0, 36).intern().equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent)) ? (char) 1 : (char) 0) {
                                        case 1:
                                            break;
                                        default:
                                            continue;
                                    }
                                    i = f1596 + 37;
                                    f1597 = i % 128;
                                    if (i % 2 != 0) {
                                        c = '<';
                                    } else {
                                        c = 'F';
                                    }
                                    switch (c) {
                                        case 'F':
                                            if (!InstallBroadcastReceiver.class.getName().equals(((PackageItemInfo) resolveInfo.activityInfo).name)) {
                                                ((BroadcastReceiver) Class.forName(((PackageItemInfo) resolveInfo.activityInfo).name).newInstance()).onReceive(context, intent);
                                            }
                                            break;
                                        default:
                                            int i3 = 14 / 0;
                                            if (!InstallBroadcastReceiver.class.getName().equals(((PackageItemInfo) resolveInfo.activityInfo).name)) {
                                                ((BroadcastReceiver) Class.forName(((PackageItemInfo) resolveInfo.activityInfo).name).newInstance()).onReceive(context, intent);
                                            }
                                            break;
                                    }
                                } else if (!m1282(32598, (char) 0, 62).intern().equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent))) {
                                    break;
                                } else {
                                    i = f1596 + 37;
                                    f1597 = i % 128;
                                    if (i % 2 != 0) {
                                        c = '<';
                                    } else {
                                        c = 'F';
                                    }
                                    switch (c) {
                                        case 'F':
                                            if (!InstallBroadcastReceiver.class.getName().equals(((PackageItemInfo) resolveInfo.activityInfo).name)) {
                                                ((BroadcastReceiver) Class.forName(((PackageItemInfo) resolveInfo.activityInfo).name).newInstance()).onReceive(context, intent);
                                            }
                                            break;
                                        default:
                                            int i4 = 14 / 0;
                                            if (!InstallBroadcastReceiver.class.getName().equals(((PackageItemInfo) resolveInfo.activityInfo).name)) {
                                                ((BroadcastReceiver) Class.forName(((PackageItemInfo) resolveInfo.activityInfo).name).newInstance()).onReceive(context, intent);
                                            }
                                            break;
                                    }
                                }
                                break;
                        }
                    } catch (Throwable th) {
                        LogUtils.LogError(m1282(14, (char) 0, 22).intern(), new StringBuilder().append(m1282(2592, (char) 0, 61).intern()).append(((PackageItemInfo) resolveInfo.activityInfo).name).toString(), th);
                    }
                }
            } catch (Throwable th2) {
                LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(2653, (char) 0, 33).intern());
                LogUtils.LogError(m1282(14, (char) 0, 22).intern(), m1282(2686, (char) 59665, 8).intern(), th2);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final String m1339(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        String strM925;
        int i = f1596 + 107;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                strM925 = this.f1602.m925(str, str2, onValueReceivedListener);
                int i2 = 43 / 0;
                break;
            default:
                strM925 = this.f1602.m925(str, str2, onValueReceivedListener);
                break;
        }
        int i3 = f1596 + 67;
        f1597 = i3 % 128;
        switch (i3 % 2 != 0 ? '%' : 'Z') {
            case '%':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return strM925;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final String m1330(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        int i = f1596 + 45;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        String strM924 = this.f1602.m924(str, str2, onValueReceivedListener);
        int i2 = f1596 + 17;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object obj = null;
                super.hashCode();
            case 0:
                return strM924;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final JsContext m1328(String str) {
        ba baVar = new ba(this.f1607, str);
        int i = f1596 + 5;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return baVar;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final <T> ObjectField<T> m1329(Field field, Object obj) {
        ObjectField<T> objectFieldM765;
        int i = f1597 + 39;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                objectFieldM765 = this.f1610.m765(field, obj);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                objectFieldM765 = this.f1610.m765(field, obj);
                break;
        }
        int i2 = f1597 + 125;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return objectFieldM765;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final <T> ObjectField<T> m1338(Object obj, ObjectFieldChecker objectFieldChecker, FieldGetter fieldGetter, List<String> list, int i, boolean z) {
        int i2 = f1597 + 67;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        ObjectField<T> objectFieldM766 = this.f1610.m766(obj, objectFieldChecker, fieldGetter, list, i, z);
        int i3 = f1597 + 97;
        f1596 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
            default:
                int i4 = 28 / 0;
            case 1:
                return objectFieldM766;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1358(JSONObject jSONObject) {
        int i = f1596 + 103;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                this.f1626.m1142(jSONObject);
                break;
            default:
                this.f1626.m1142(jSONObject);
                int i2 = 94 / 0;
                break;
        }
        int i3 = f1597 + 83;
        f1596 = i3 % 128;
        switch (i3 % 2 == 0 ? '\"' : '(') {
            case '(':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1359(JSONObject jSONObject, EventExpander eventExpander) {
        int i = f1596 + 87;
        f1597 = i % 128;
        switch (i % 2 != 0 ? 'J' : (char) 24) {
            case 24:
                this.f1626.m1140(jSONObject, eventExpander);
                break;
            default:
                this.f1626.m1140(jSONObject, eventExpander);
                int i2 = 36 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1336(JSONObject jSONObject) {
        int i = f1597 + 69;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1626.m1148(jSONObject);
        int i2 = f1597 + 29;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1326(JSONObject jSONObject) {
        int i = f1596 + 117;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        this.f1626.m1144(jSONObject);
        int i2 = f1597 + 105;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 24 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1346(JSONObject jSONObject) {
        int i = f1596 + 19;
        f1597 = i % 128;
        switch (i % 2 != 0 ? ']' : 'I') {
            case 'I':
                this.f1626.m1139(jSONObject);
                break;
            default:
                this.f1626.m1139(jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1366(JSONObject jSONObject) {
        int i = f1597 + 85;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1626.m1146(jSONObject);
        int i2 = f1597 + 81;
        f1596 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1360(JSONObject jSONObject, ViewFilter viewFilter) {
        int i = f1596 + 75;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        this.f1626.m1149(jSONObject, viewFilter);
        int i2 = f1596 + 53;
        f1597 = i2 % 128;
        switch (i2 % 2 != 0 ? 'R' : '8') {
            case 'R':
                int i3 = 39 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final void m1322(JSONObject jSONObject) {
        int i = f1597 + 79;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                this.f1626.m1137(jSONObject);
                break;
            default:
                this.f1626.m1137(jSONObject);
                int i2 = 92 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1341(FrameListener frameListener) {
        int i = f1597 + 113;
        f1596 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1626.m1143(frameListener);
        int i2 = f1597 + 69;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1352(FrameListener frameListener) {
        int i = f1597 + 63;
        f1596 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                this.f1626.m1147(frameListener);
                Object obj = null;
                super.hashCode();
                break;
            default:
                this.f1626.m1147(frameListener);
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static WebView m1296(Activity activity, int i, String str) {
        int i2 = f1596 + 73;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        WebView webView = (WebView) bs.m1016(activity, WebView.class, i, str);
        int i3 = f1596 + 79;
        f1597 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        return webView;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static <E extends View> E m1263(View view, Class<E> cls, boolean z) {
        E e;
        int i = f1596 + 25;
        f1597 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                e = (E) bs.m1022(view, cls, z);
                int i2 = 63 / 0;
                break;
            default:
                e = (E) bs.m1022(view, cls, z);
                break;
        }
        int i3 = f1597 + 35;
        f1596 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 16 : '^') {
            case 16:
                Object obj = null;
                super.hashCode();
            default:
                return e;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1324(String str) {
        int i = f1597 + 103;
        f1596 = i % 128;
        switch (i % 2 == 0 ? '<' : (char) 29) {
            case '<':
                this.f1625.m602(str);
                int i2 = 56 / 0;
                break;
            default:
                this.f1625.m602(str);
                break;
        }
        int i3 = f1596 + 1;
        f1597 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 7 : 'H') {
            case 'H':
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1364(String str) {
        int i = f1596 + 111;
        f1597 = i % 128;
        switch (i % 2 != 0 ? '-' : '^') {
            case '^':
                this.f1625.m607(str);
                break;
            default:
                this.f1625.m607(str);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final JSONObject m1348() {
        JSONObject jSONObjectM783;
        int i = f1596 + 41;
        f1597 = i % 128;
        switch (i % 2 != 0 ? '_' : 'Y') {
            case 'Y':
                jSONObjectM783 = this.f1622.m783();
                break;
            default:
                jSONObjectM783 = this.f1622.m783();
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1596 + 81;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return jSONObjectM783;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1340(Application application, String str, String str2) {
        int i = f1596 + 57;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        m1265().m676();
        m1308(application, null, str, str2, false, false);
        int i2 = f1596 + 81;
        f1597 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1361(Activity activity, String str, String str2) {
        int i = f1596 + 19;
        f1597 = i % 128;
        if (i % 2 != 0) {
        }
        m1265().m676();
        m1308(activity.getApplication(), activity, str, str2, false, false);
        int i2 = f1597 + 81;
        f1596 = i2 % 128;
        switch (i2 % 2 == 0 ? '*' : 'M') {
            case 'M':
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }
}
