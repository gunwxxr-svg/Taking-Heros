package com.soomla.traceback.i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.google.firebase.FirebaseError;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.AdListener;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static char[] f1515;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static long f1516;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private static int f1517;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private static int f1518;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private o f1521;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private Handler f1527;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private t f1529;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private AdListener f1530;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private long f1528 = System.currentTimeMillis();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private long f1523 = 0;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Set<String> f1525 = new HashSet();

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Map<String, Integer> f1522 = new HashMap();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Map<String, Integer> f1526 = new HashMap();

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Map<String, Boolean> f1519 = new HashMap();

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private Handler f1524 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private HandlerThread f1520 = new HandlerThread(m1170(22, 28772, 0).intern());

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/n;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/n;-><clinit>()V");
            safedk_n_clinit_8b700abf4aff8f08c57eb27c381fe2b7();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/n;-><clinit>()V");
        }
    }

    static void safedk_n_clinit_8b700abf4aff8f08c57eb27c381fe2b7() {
        f1517 = 0;
        f1518 = 1;
        f1516 = 7611887200598770349L;
        char[] cArr = new char[761];
        ByteBuffer.wrap("p'2¦õP¸\rzµ=fà\u001e¢°e~(4êÐ\u00adnP\u0016\u0012ÙÕ@\u0098\"Z×\u001d|À'\u0082ÅE\u0085\b'\u0000-BÈ\u0085\"Èsë\u0019©±n}#\u001bá¥¦j{\u00069¯þq³\u0014qß6sÕà\u0097HP\u0084\u001dâß\\\u0098\u0093Eÿ\u0007VÀ\u0088\u008díO&\b\u008aõÂ·+p\u0096=Ìÿ2¸\u0099eÇ\u0000SBâ\u0085\u0015ÈJ\nøM \u0090.Òø\u0015\u0007X{\u009a¬Ý\n \u007fb½¥\u0019èQ*\u0095m\u000b°Oò¹5ðxyº¿ýå@\\\u0082\u0089Å÷\bMMv\u000fìÈ\u001b\u0085[Gõ\u0000rÝ\\\u009fìX?\u0015O×\u009f\u0090;m\u000f/Ïèe¥}g\u0090 ným¿\u008bx\u00975v÷\u009e\u0000aBÉ\u0085\u0005Èd\nÆM\u0004\u0090jÒÒ\u0015\u001cXp\u009a¦\u0000aBÉ\u0085\u0005Èu\nÑM\u0016\u0090oÒÉ\u0015\fXp\u009a¦ZÚ\u0018[ß¶\u0092òPI\u0017\u0096Ê°\u0088VOÑ\u0002üÀ)\u0087\u0093zõ81ÿ\u009d²ßpi7\u0081êË¨:oo\"Éàg§{\u001aÏØ\u001a\u009fdR\u0086\u0010\u0013×o\u008a\u00adHJ\u000f\\Â¢\u0080\u0006GP:¹ù¢¿\u0017r¡1ý÷Eª\u0098iý/zâ\u0095¡÷g.Ú\u009b\u0099å\u0084;Æ\u0099\u0001kL<\u008e\u0087Éf\u00143V\u009b\u0091DÜ?\u001eû\u0000cBÁ\u00853Èd\nßM/\u0090{ÒÖ*\u001dh\u009c¯qâ5 \u008egQºwø\u0091?\u0016r;°î÷T\n2Hö\u008fZÂ\u0018\u0000®GF\u009a\fØý\u001f¨R\u000e\u0090 ×¼j\b¨Ýï£\"A`Ô§¨új8\u008d\u007f\u009b²eðÁ7\u0097J~\u0089eÏÐ\u0002dA2\u0087´Ú_\u0019=_\u008b\u0092TÑ#\u0017øªJ56w\u009e°Rý3?\u008fx_¥:ç\u0087 Zm&\u0000eBÕ\u0085*Èn\nÆM\u0004\u0090}Òú\u0015\u001c\u0000aBÝ\u0085*ÈX\nÝM\u000f\u0090}ÒÏ\u0015\tXy\u009a®Ý\n xmÄ/Eè¨¥ìgW \u0088ý®¿HxÏ5â÷7°\u008dMë\u000f/È\u0083\u0085ÁGw\u0000\u009fÝÕ\u009f$Xq\u0015××y\u0090e-Ñï\u0004¨ze\u0098'\ràq½³\u007fT8Bõ¼·\u0018pN\r§Î¼\u0088\tE½\u0006ëÀm\u009d\u0086^ç\u0018WÕ\u0082\u0096ðP4í\u0084®ÿh)í\u000b¯£ho%\u000eç± g}\b?°ørµ\fwÍ0a\u0000CBÂ\u0085/Èk\nÐM\u000f\u0090)ÒÏ\u0015HXe\u009a°Ý\n lb¨¥\u0004èF*ðm\u0018°Rò£5öxPºþýâ@V\u0082\u0083Åý\b\u001fJ\u008a\u008döÐ4\u0012ÓUÅ\u0098;Ú\u009f\u001dÉ` £;å\u008e(:kl\u00adêð\u00073wuÌ¸\bûx=§\u0080\u0015Ãy\u0097þÕV\u0012\u009a_ý\u009dSÚ\u008e\u0007ðEJ\u0082\u0093Ïï\r9*DhÅ¯(âl ×g\bº.øÈ?Orb°·÷\r\nkH¯\u008f\u0003ÂA\u0000÷G\u001f\u009aUØ¤\u001fñRW\u0090ù×åjQ¨\u0084ïú\"\u0018`\u008d§ñú38Ô\u007fÂ²<ð\u00987ÎJ'\u0089<Ï\u0089\u00025AP\u0087ÑÚ\t\u0019a_Ø\u0092\u0005Ñt\u0017 \u0000iBò\u00859Èk\nÝM\u0002\u0090eÒÞ\u0015\fI×\u000bMÌº\u0081úCT\u0004ÓÙý\u009bM\\\u009e\u0011îÓ>\u0094\u009ai®++ì\u0085¡Òc)$\u008eùß» |61Íó-´t\tÏËW\u008ctAÂ\u0003^Äa\u0099§[\u000e\u001c\\Ñå\u0093HVA\u0014ëÓ\u0001\u009e[\\ý\u001b%ÆJ\u0084öC$öÿ´es\u0092>Òü|»ûfÕ$eã¶®Æl\u0016+²Ö\u0086\u0094\u001aS¢\u001eêÜ\u001e\u009b¦Fü\u0004\u0001Ã[\u008eïLD\u000bW¶ët:3Dþá¼v{W&\u0093äi£pn\u0084,/ës\u0096ÔU\u009b°AòÛ5,xlºÂýE kbÛ¥\bèx*¨m\f\u00908Ò½\u0015\u0013XD\u009a¿Ý\u0018\u0000IB¶\u0085 È[\n»MâðY2Áuâ¸TúÈ=÷`1¢\u0098åÊøsºÉ}9Í\u0015\u008f\u008fHx\u00058Ç\u0096\u0080\u0011]?\u001f\u008fØ\\\u0095,Wü\u0010Xíl¯üh^%\u0003çé _}\u001f?ôø\u0095µ\u0015w®0¯\u008d\u0007O\u0095\b¡Å\u0003\u0087Õ@ª\u001d}ß\u0083\u0098\u009aUn\u0017ÅÐ\u0099\u00ad>nq\u0000aBÉ\u0085\u0005Èd\nØM\u000e\u0090}ÒÞ\u0015\f\u0000vBÄ\u0085>Èb\nÛM>\u0090}ÒÏ\u0015\tXg\u009a¶Ý\n x\u0000vBÄ\u0085>Èb\nÛM>\u0090}ÒÐ\u0015\u0001Xe\u009a²Ý\n x\u00adèïZ( eü§Eà =ó\u007fJ¸\u009bõû70p\u0094\u008döÏ2\b\u008c øâ]%©hÉªAí\u00990ìrZµ\u0095øå:*}\u009b\u0080é¶0ô\u00953a~\u0001¼\u008eûT&>d\u0081£Zî),ÿ\u0000iBÌ\u00858ÈX\n×M\r\u0090aÒÈ\u0015\rXq\u0000vBÄ\u0085?Èp\núM\u0014\u0090c\u009a\u009dØ\u0007\u001fðR°\u0090\u001e×\u0099\n·H\u0007\u008fÔÂ¤\u0000tGÐºäøg?Çr\u009e°\u007f÷ë*\u0087hb¯|â\u009d igsÚ\u008a\u0018N_%\u0092\u0089Ð\u000e\u0017af\u001b$\u0081ãv®6l\u0098+\u001fö1´\u0081sR>\"üò»VFbÊØ\u0088!OÍ\u0002ßÀ&\u0087êZ\u0099\u0018-ßª\u0092Í".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 761);
        f1515 = cArr;
    }

    /* JADX INFO: renamed from: ʻॱ, reason: contains not printable characters */
    static /* synthetic */ void m1163(n nVar, JSONObject jSONObject) {
        int i = f1517 + 69;
        f1518 = i % 128;
        if (i % 2 == 0) {
        }
        nVar.m1177(m1170(10, (char) 0, 691).intern(), jSONObject);
        int i2 = f1518 + 113;
        f1517 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 3 : 'Y') {
            case 3:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    static /* synthetic */ void m1169(com.soomla.traceback.i.n r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.n.m1169(com.soomla.traceback.i.n, org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1170(int i, char c, int i2) {
        int i3 = f1517 + 7;
        f1518 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i];
        int i4 = f1518 + 39;
        f1517 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        int i5 = 0;
        while (true) {
            switch (i5 < i ? (char) 0 : (char) 1) {
                case 0:
                    cArr[i5] = (char) ((((long) f1515[i2 + i5]) ^ (((long) i5) * f1516)) ^ ((long) c));
                    i5++;
                    break;
                default:
                    return new String(cArr);
            }
        }
    }

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    static /* synthetic */ void m1187(n nVar, JSONObject jSONObject) {
        int i = f1517 + 51;
        f1518 = i % 128;
        if (i % 2 == 0) {
        }
        nVar.m1177(m1170(13, (char) 41105, 667).intern(), jSONObject);
        int i2 = f1517 + 103;
        f1518 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    static /* synthetic */ void m1189(n nVar, JSONObject jSONObject) {
        int i = f1518 + 113;
        f1517 = i % 128;
        if (i % 2 != 0) {
        }
        nVar.m1168(jSONObject);
        nVar.m1177(m1170(11, (char) 46681, 680).intern(), jSONObject);
        int i2 = f1518 + 61;
        f1517 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ Handler m1166(n nVar) {
        int i = f1517 + 37;
        f1518 = i % 128;
        if (i % 2 == 0) {
        }
        Handler handler = nVar.f1527;
        int i2 = f1518 + 5;
        f1517 = i2 % 128;
        switch (i2 % 2 != 0 ? '<' : '5') {
            case '<':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return handler;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1167(n nVar, JSONObject jSONObject) {
        int i = f1518 + 95;
        f1517 = i % 128;
        switch (i % 2 != 0 ? '4' : (char) 7) {
            case 7:
                nVar.m1178(jSONObject);
                break;
            default:
                nVar.m1178(jSONObject);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1518 + 13;
        f1517 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1175(n nVar, String str, JSONObject jSONObject) {
        int i = f1518 + 121;
        f1517 = i % 128;
        if (i % 2 != 0) {
        }
        nVar.m1177(str, jSONObject);
        int i2 = f1517 + 27;
        f1518 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    public n() {
        SoomlaThreadBridge.threadStart(this.f1520);
        this.f1527 = new Handler(this.f1520.getLooper());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Code duplicated, block: B:16:0x004b  */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x004c. Please report as an issue. */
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
    private void m1177(java.lang.String r5, org.json.JSONObject r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            int r2 = com.soomla.traceback.i.n.f1517
            int r2 = r2 + 109
            int r3 = r2 % 128
            com.soomla.traceback.i.n.f1518 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L64
            r2 = r0
        Lf:
            switch(r2) {
                case 1: goto L50;
                default: goto L12;
            }
        L12:
            java.lang.String r2 = com.soomla.traceback.i.bb.f1198
            java.lang.String r3 = ""
            java.lang.String r2 = r6.optString(r2, r3)
            java.lang.String r3 = ""
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L66
            r2 = r1
        L23:
            switch(r2) {
                case 0: goto L3a;
                default: goto L26;
            }
        L26:
            java.lang.String r0 = com.soomla.traceback.i.bb.f1221
            r6.optBoolean(r0, r1)
            java.lang.String r0 = com.soomla.traceback.i.bb.f1221
            r6.remove(r0)
            com.soomla.traceback.i.o r0 = r4.f1521
            r0.m1200(r5, r6)
            return
        L36:
            r2 = r0
        L37:
            switch(r2) {
                case 1: goto L26;
                default: goto L3a;
            }
        L3a:
            java.lang.String r2 = com.soomla.traceback.i.bb.f1198
            r6.remove(r2)
            int r2 = com.soomla.traceback.i.n.f1517
            int r2 = r2 + 95
            int r3 = r2 % 128
            com.soomla.traceback.i.n.f1518 = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L4c
            r0 = r1
        L4c:
            switch(r0) {
                case 0: goto L26;
                default: goto L4f;
            }
        L4f:
            goto L26
        L50:
            java.lang.String r2 = com.soomla.traceback.i.bb.f1198
            java.lang.String r3 = ""
            java.lang.String r2 = r6.optString(r2, r3)
            java.lang.String r3 = ""
            boolean r2 = r2.equals(r3)
            int r3 = r1 / 0
            if (r2 == 0) goto L36
            r2 = r1
            goto L37
        L64:
            r2 = r1
            goto Lf
        L66:
            r2 = r0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.n.m1177(java.lang.String, org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1190(Context context, t tVar, o oVar) {
        this.f1529 = tVar;
        this.f1521 = oVar;
        bt.m1042(context, bb.f1160, new d() { // from class: com.soomla.traceback.i.n.5
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1171(n.this);
            }
        });
        bt.m1042(context, bb.f1156, new d() { // from class: com.soomla.traceback.i.n.12
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1167(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1170, new d() { // from class: com.soomla.traceback.i.n.15
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1176(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1163, new d() { // from class: com.soomla.traceback.i.n.13
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1183(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1179, new d() { // from class: com.soomla.traceback.i.n.18
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1179(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1180, new d() { // from class: com.soomla.traceback.i.n.16
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1172(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1168, new d() { // from class: com.soomla.traceback.i.n.20
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1186(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1165, new d() { // from class: com.soomla.traceback.i.n.19
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1164(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1166, new d() { // from class: com.soomla.traceback.i.n.17
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1188(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1172, new d() { // from class: com.soomla.traceback.i.n.1
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            public final void mo1192(JSONObject jSONObject) {
                n.m1162(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1174, new d() { // from class: com.soomla.traceback.i.n.4
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1165(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1176, new d() { // from class: com.soomla.traceback.i.n.3
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1185(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1178, new d() { // from class: com.soomla.traceback.i.n.2
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1182(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1194, new d() { // from class: com.soomla.traceback.i.n.10
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1181(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1186, new d() { // from class: com.soomla.traceback.i.n.6
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1174(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1188, new d() { // from class: com.soomla.traceback.i.n.9
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1169(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1199, new d() { // from class: com.soomla.traceback.i.n.7
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1187(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1203, new d() { // from class: com.soomla.traceback.i.n.8
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1189(n.this, jSONObject);
            }
        });
        bt.m1042(context, bb.f1206, new d() { // from class: com.soomla.traceback.i.n.14
            @Override // com.soomla.traceback.i.n.d
            /* JADX INFO: renamed from: ˊ */
            public final void mo1192(JSONObject jSONObject) {
                n.m1163(n.this, jSONObject);
            }
        });
        int i = f1517 + 27;
        f1518 = i % 128;
        if (i % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1191(AdListener adListener) {
        int i = f1518 + 87;
        f1517 = i % 128;
        switch (i % 2 != 0 ? (char) 26 : ';') {
            case 26:
                this.f1530 = adListener;
                Object obj = null;
                super.hashCode();
                break;
            default:
                this.f1530 = adListener;
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:39:0x00f0. Please report as an issue. */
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
    private void m1178(org.json.JSONObject r9) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.n.m1178(org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private void m1168(JSONObject jSONObject) {
        if (jSONObject.has(bb.f1192) && !jSONObject.has(bb.f1184)) {
            try {
                jSONObject.put(bb.f1184, bt.m1053(jSONObject.optString(bb.f1192)));
            } catch (JSONException e) {
                LogUtils.LogError(m1170(28, (char) 0, 57).intern(), new StringBuilder().append(m1170(35, (char) 18834, 461).intern()).append(e.getLocalizedMessage()).toString());
            }
        }
        String strOptString = jSONObject.optString(bb.f1184);
        switch (TextUtils.isEmpty(strOptString) ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                if (jSONObject.optInt(bb.f1234, -1) == Advertising.AdvertiserIdType.PACKAGE_NAME.getValue()) {
                    int i = f1517 + 49;
                    f1518 = i % 128;
                    if (i % 2 == 0) {
                    }
                    strOptString = jSONObject.optString(bb.f1231);
                    int i2 = f1517 + 27;
                    f1518 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                }
                break;
        }
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        switch (this.f1529.m1239(strOptString) ? '0' : (char) 1) {
            case '0':
                int i3 = f1518 + 81;
                f1517 = i3 % 128;
                try {
                    if (i3 % 2 != 0) {
                        jSONObject.put(m1170(94, (char) 22056, 2396).intern(), false);
                    } else {
                        jSONObject.put(m1170(9, (char) 22056, 496).intern(), true);
                    }
                } catch (JSONException e2) {
                    LogUtils.LogError(m1170(28, (char) 0, 57).intern(), new StringBuilder().append(m1170(38, (char) 63162, IronSourceError.ERROR_CODE_KEY_NOT_SET).intern()).append(e2.getLocalizedMessage()).toString());
                    return;
                }
                break;
            default:
                JSONObject jSONObjectM1009 = br.m1009(jSONObject, true);
                try {
                    jSONObjectM1009.put(m1170(9, (char) 0, 258).intern(), Long.valueOf(jSONObjectM1009.optLong(bb.f1216, System.currentTimeMillis()) + t.f1578));
                    jSONObjectM1009.put(m1170(3, (char) 63504, 576).intern(), jSONObjectM1009.optLong(bb.f1216, System.currentTimeMillis()));
                } catch (JSONException e3) {
                    LogUtils.LogError(m1170(28, (char) 0, 57).intern(), new StringBuilder().append(m1170(38, (char) 52560, 579).intern()).append(e3.getLocalizedMessage()).toString());
                }
                this.f1529.m1237(strOptString, jSONObjectM1009);
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static void m1173(JSONObject jSONObject) {
        String str;
        String strOptString;
        int i = f1517 + 105;
        f1518 = i % 128;
        try {
            if (i % 2 != 0) {
                switch (!jSONObject.has(bb.f1231) ? '7' : '&') {
                }
            } else {
                int i2 = 1 / 0;
                if (jSONObject.has(bb.f1231)) {
                    return;
                }
            }
            String strOptString2 = jSONObject.optString(bb.f1193);
            if (TextUtils.isEmpty(strOptString2)) {
                int i3 = f1518 + 95;
                f1517 = i3 % 128;
                if (i3 % 2 != 0) {
                    strOptString = jSONObject.optString(bb.f1195);
                    int i4 = 80 / 0;
                } else {
                    strOptString = jSONObject.optString(bb.f1195);
                }
                str = strOptString;
            } else {
                str = strOptString2;
            }
            String strM1053 = bt.m1053(str);
            if (!TextUtils.isEmpty(strM1053)) {
                jSONObject.put(bb.f1231, strM1053);
                jSONObject.put(bb.f1234, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
            }
            String strM1038 = bt.m1038(str);
            switch (!TextUtils.isEmpty(strM1038) ? '^' : 'Z') {
                case 'Z':
                    String strM1062 = bt.m1062(str);
                    if (!TextUtils.isEmpty(strM1062)) {
                        int i5 = f1517 + 107;
                        f1518 = i5 % 128;
                        if (i5 % 2 == 0) {
                        }
                        jSONObject.put(bb.f1231, strM1062);
                        jSONObject.put(bb.f1234, Advertising.AdvertiserIdType.DOMAIN.getValue());
                        int i6 = f1517 + 35;
                        f1518 = i6 % 128;
                        if (i6 % 2 == 0) {
                        }
                    }
                    break;
                default:
                    jSONObject.put(bb.f1231, strM1038);
                    jSONObject.put(bb.f1234, Advertising.AdvertiserIdType.AMAZON_ID.getValue());
                    break;
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1170(28, (char) 0, 57).intern(), m1170(33, (char) 45060, 543).intern(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0036 A[PHI: r0 r1
      0x0036: PHI (r0v18 java.lang.Integer) = (r0v12 java.lang.Integer), (r0v23 java.lang.Integer) binds: [B:21:0x0074, B:10:0x0033] A[DONT_GENERATE, DONT_INLINE]
      0x0036: PHI (r1v11 java.lang.String) = (r1v7 java.lang.String), (r1v15 java.lang.String) binds: [B:21:0x0074, B:10:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000f. Please report as an issue. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1180(JSONObject jSONObject) {
        String strIntern;
        Integer num;
        String str;
        int iIntValue;
        int i;
        int i2 = f1517 + 9;
        f1518 = i2 % 128;
        try {
            switch (i2 % 2 == 0 ? (char) 14 : '*') {
                case '*':
                    String strOptString = jSONObject.optString(bb.f1198, "");
                    strIntern = m1170(7, (char) 0, 701).intern();
                    num = this.f1526.get(strOptString);
                    if (num != null) {
                        i = f1517 + 9;
                        f1518 = i % 128;
                        if (i % 2 == 0) {
                        }
                        iIntValue = num.intValue();
                    } else {
                        str = strIntern;
                        iIntValue = 0;
                        strIntern = str;
                    }
                    break;
                default:
                    String strOptString2 = jSONObject.optString(bb.f1198, "");
                    strIntern = m1170(109, (char) 0, FirebaseError.ERROR_NO_SUCH_PROVIDER).intern();
                    num = this.f1526.get(strOptString2);
                    switch (num != null ? (char) 21 : '?') {
                        case '?':
                            str = strIntern;
                            iIntValue = 0;
                            strIntern = str;
                            break;
                        default:
                            i = f1517 + 9;
                            f1518 = i % 128;
                            if (i % 2 == 0) {
                            }
                            iIntValue = num.intValue();
                            break;
                    }
                    break;
            }
            jSONObject.put(strIntern, iIntValue);
            int i3 = f1518 + 3;
            f1517 = i3 % 128;
            if (i3 % 2 != 0) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1170(28, (char) 0, 57).intern(), new StringBuilder().append(m1170(30, (char) 39640, 708).intern()).append(e.getLocalizedMessage()).toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030 A[FALL_THROUGH] */
    /* JADX WARN: Instruction removed from duplicated block: B:12:0x0030, please report this as an issue */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private void m1184(JSONObject jSONObject) {
        boolean z;
        int i = f1518 + 61;
        f1517 = i % 128;
        try {
            if (i % 2 != 0) {
                int i2 = 75 / 0;
                if (jSONObject.has(bb.f1181)) {
                    return;
                }
            } else if (jSONObject.has(bb.f1181)) {
                return;
            }
            Advertising.AdType adTypeFromInt = Advertising.AdType.fromInt(jSONObject.getInt(bb.f1205));
            if (adTypeFromInt != Advertising.AdType.BANNER) {
                switch (adTypeFromInt != Advertising.AdType.NATIVE ? (char) 0 : (char) 1) {
                    case 0:
                        int i3 = f1517 + 89;
                        f1518 = i3 % 128;
                        if (i3 % 2 == 0) {
                        }
                        switch (adTypeFromInt != Advertising.AdType.NATIVE_HTML ? (char) 1 : (char) 0) {
                            case 1:
                                z = adTypeFromInt != Advertising.AdType.EXTERNAL;
                                break;
                            default:
                                break;
                        }
                    default:
                        break;
                }
            }
            switch (z ? (char) 1 : (char) 0) {
                case 1:
                    jSONObject.put(bb.f1181, jSONObject.optLong(bb.f1216, System.currentTimeMillis()) - this.f1528);
                    int i4 = f1518 + 33;
                    f1517 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    return;
                default:
                    return;
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1170(28, (char) 0, 57).intern(), new StringBuilder().append(m1170(13, (char) 26206, 738).intern()).append(bb.f1181).append(m1170(10, (char) 51960, 751).intern()).append(e.getLocalizedMessage()).toString());
        }
        LogUtils.LogError(m1170(28, (char) 0, 57).intern(), new StringBuilder().append(m1170(13, (char) 26206, 738).intern()).append(bb.f1181).append(m1170(10, (char) 51960, 751).intern()).append(e.getLocalizedMessage()).toString());
    }

    /* JADX INFO: loaded from: classes4.dex */
    abstract class d extends LocalEvent {
        /* JADX INFO: renamed from: ˊ */
        abstract void mo1192(JSONObject jSONObject);

        private d() {
        }

        /* synthetic */ d(n nVar, byte b) {
            this();
        }

        @Override // com.soomla.traceback.LocalEvent
        public void onEvent(final JSONObject jSONObject, final Object... objArr) {
            n.m1166(n.this).post(new SafeRunnable() { // from class: com.soomla.traceback.i.n.d.5
                @Override // com.soomla.traceback.i.w
                public final void safeRun() {
                    d.this.mo1192(jSONObject);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1171(n nVar) {
        int i = f1517 + 115;
        f1518 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                nVar.f1528 = System.currentTimeMillis();
                Object obj = null;
                super.hashCode();
                break;
            default:
                nVar.f1528 = System.currentTimeMillis();
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1176(n nVar, JSONObject jSONObject) {
        int i = f1517 + 75;
        f1518 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                nVar.m1177(m1170(38, (char) 54657, 103).intern(), jSONObject);
                break;
            default:
                nVar.m1177(m1170(19, (char) 54657, 38).intern(), jSONObject);
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x002a. Please report as an issue. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ void m1183(n nVar, final JSONObject jSONObject) {
        nVar.m1184(jSONObject);
        m1173(jSONObject);
        try {
            if (jSONObject.has(bb.f1216)) {
                jSONObject.put(bb.f1216, jSONObject.optLong(bb.f1216) + 5);
            }
            int i = f1517 + 115;
            f1518 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1170(28, (char) 0, 57).intern(), m1170(23, (char) 19763, 85).intern(), e);
        }
        new Handler().postDelayed(new SafeRunnable() { // from class: com.soomla.traceback.i.n.11

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private static int f1533;

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static char[] f1534;

            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            private static int f1535;

            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static long f1536;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/n$11;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/n$11;-><clinit>()V");
                    safedk_n$11_clinit_ec437a192decf2347af4275f7840f9fd();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/n$11;-><clinit>()V");
                }
            }

            static void safedk_n$11_clinit_ec437a192decf2347af4275f7840f9fd() {
                f1535 = 0;
                f1533 = 1;
                f1536 = 6341987483437505793L;
                f1534 = new char[]{'i', 7532, 14962, 22364, 29793, 37245, 44658, 52085, 59497};
            }

            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                int i2 = f1535 + 41;
                f1533 = i2 % 128;
                switch (i2 % 2 == 0 ? '2' : ']') {
                    case ']':
                        n.m1175(n.this, m1193(9, (char) 0, 0).intern(), jSONObject);
                        break;
                    default:
                        n.m1175(n.this, m1193(19, (char) 0, 0).intern(), jSONObject);
                        break;
                }
            }

            /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static String m1193(int i2, char c, int i3) {
                int i4;
                int i5 = f1535 + 111;
                f1533 = i5 % 128;
                if (i5 % 2 == 0) {
                }
                char[] cArr = new char[i2];
                int i6 = 0;
                while (true) {
                    switch (i6 < i2 ? 'D' : (char) 7) {
                        case 'D':
                            int i7 = f1533 + 15;
                            f1535 = i7 % 128;
                            switch (i7 % 2 != 0 ? 'P' : '4') {
                                case 'P':
                                    cArr[i6] = (char) ((((long) f1534[i3 << i6]) % (((long) i6) - f1536)) ^ ((long) c));
                                    i4 = i6 + 20;
                                    break;
                                default:
                                    cArr[i6] = (char) ((((long) f1534[i3 + i6]) ^ (((long) i6) * f1536)) ^ ((long) c));
                                    i4 = i6 + 1;
                                    break;
                            }
                            i6 = i4;
                            break;
                    }
                    return new String(cArr);
                }
            }
        }, 5L);
        int i2 = f1517 + 91;
        f1518 = i2 % 128;
        switch (i2 % 2 == 0 ? 'V' : (char) 22) {
            case 'V':
                int i3 = 53 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m1179(n nVar, JSONObject jSONObject) {
        int i = f1517 + 89;
        f1518 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                nVar.m1177(m1170(117, (char) 0, 34).intern(), jSONObject);
                break;
            default:
                nVar.m1177(m1170(11, (char) 0, 108).intern(), jSONObject);
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1172(n nVar, JSONObject jSONObject) {
        int i = f1517 + 35;
        f1518 = i % 128;
        switch (i % 2 == 0 ? '.' : '$') {
            case '.':
                nVar.m1184(jSONObject);
                nVar.m1177(m1170(104, (char) 0, 108).intern(), jSONObject);
                break;
            default:
                nVar.m1184(jSONObject);
                nVar.m1177(m1170(11, (char) 0, 119).intern(), jSONObject);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x014c  */
    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    static /* synthetic */ void m1186(n nVar, JSONObject jSONObject) {
        boolean z;
        String strIntern;
        boolean z2;
        int iIntValue;
        JSONObject jSONObjectM1010 = br.m1010(jSONObject);
        String strOptString = jSONObject.optString(bb.f1198, "");
        boolean zOptBoolean = jSONObject.optBoolean(bb.f1229);
        switch (!zOptBoolean ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Integer num = nVar.f1522.get(strOptString);
                Map<String, Integer> map = nVar.f1522;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    iIntValue = num.intValue();
                    int i = f1517 + 59;
                    f1518 = i % 128;
                    if (i % 2 == 0) {
                    }
                }
                map.put(strOptString, Integer.valueOf(iIntValue + 1));
                break;
        }
        m1173(jSONObject);
        nVar.m1168(jSONObject);
        try {
            Advertising.AdType adTypeFromInt = Advertising.AdType.fromInt(jSONObject.getInt(bb.f1205));
            if (adTypeFromInt == Advertising.AdType.BANNER || adTypeFromInt == Advertising.AdType.NATIVE) {
                z2 = false;
            } else {
                int i2 = f1518 + 9;
                f1517 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                if (adTypeFromInt == Advertising.AdType.NATIVE_HTML || adTypeFromInt == Advertising.AdType.EXTERNAL) {
                    z2 = false;
                } else {
                    int i3 = f1517 + 101;
                    f1518 = i3 % 128;
                    z2 = i3 % 2 == 0 ? true : true;
                }
            }
            try {
                if (!jSONObject.has(bb.f1181)) {
                    switch (z2 ? '5' : '-') {
                        case '-':
                            break;
                        default:
                            jSONObject.put(bb.f1181, jSONObject.optLong(bb.f1216, System.currentTimeMillis()) - nVar.f1528);
                            break;
                    }
                }
                switch (!zOptBoolean ? (char) 1 : (char) 0) {
                    case 1:
                        if (nVar.f1522.get(strOptString).intValue() > 1) {
                            jSONObject.put(m1170(8, (char) 0, 191).intern(), nVar.f1522.get(strOptString));
                            break;
                        }
                    default:
                        z = z2;
                        break;
                }
            } catch (JSONException e) {
                z = z2;
                LogUtils.LogError(m1170(28, (char) 0, 57).intern(), m1170(49, (char) 10846, 199).intern());
            }
        } catch (JSONException e2) {
            z = false;
        }
        switch (jSONObject.optBoolean(bb.f1221) ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                switch (z ? '\\' : 'L') {
                    case 'L':
                        break;
                    default:
                        if (!nVar.f1525.contains(strOptString)) {
                            int i4 = f1518 + 121;
                            f1517 = i4 % 128;
                            if (i4 % 2 == 0) {
                                nVar.m1178(jSONObjectM1010);
                            } else {
                                nVar.m1178(jSONObjectM1010);
                                int i5 = 78 / 0;
                            }
                        }
                        break;
                }
                break;
        }
        if (zOptBoolean) {
            strIntern = m1170(11, (char) 33880, 180).intern();
        } else {
            strIntern = m1170(10, (char) 13655, 248).intern();
            int i6 = f1517 + 57;
            f1518 = i6 % 128;
            if (i6 % 2 == 0) {
            }
        }
        nVar.m1177(strIntern, jSONObject);
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static /* synthetic */ void m1164(n nVar, JSONObject jSONObject) {
        int i = f1518 + 93;
        f1517 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                jSONObject.remove(m1170(36, (char) 0, 32725).intern());
                nVar.m1177(m1170(42, (char) 0, 5787).intern(), jSONObject);
                break;
            default:
                jSONObject.remove(m1170(9, (char) 0, 258).intern());
                nVar.m1177(m1170(13, (char) 0, 267).intern(), jSONObject);
                break;
        }
        int i2 = f1517 + 69;
        f1518 = i2 % 128;
        switch (i2 % 2 != 0 ? '=' : (char) 1) {
            case 1:
                int i3 = 25 / 0;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025  */
    /* JADX WARN: Code duplicated, block: B:13:0x0029 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:24:0x0072 A[Catch: JSONException -> 0x0098, TRY_ENTER, TryCatch #0 {JSONException -> 0x0098, blocks: (B:6:0x0012, B:9:0x0021, B:12:0x0026, B:24:0x0072, B:27:0x0078, B:29:0x007c, B:32:0x0081, B:14:0x002a, B:19:0x0040, B:34:0x0085, B:38:0x00b7), top: B:48:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c A[Catch: JSONException -> 0x0098, TryCatch #0 {JSONException -> 0x0098, blocks: (B:6:0x0012, B:9:0x0021, B:12:0x0026, B:24:0x0072, B:27:0x0078, B:29:0x007c, B:32:0x0081, B:14:0x002a, B:19:0x0040, B:34:0x0085, B:38:0x00b7), top: B:48:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0084 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d7  */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000f. Please report as an issue. */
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
    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    static /* synthetic */ void m1188(com.soomla.traceback.i.n r6, org.json.JSONObject r7) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.n.m1188(com.soomla.traceback.i.n, org.json.JSONObject):void");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030 A[Catch: JSONException -> 0x00a6, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00a6, blocks: (B:4:0x000e, B:8:0x0028, B:10:0x0030, B:14:0x0040, B:17:0x0046, B:18:0x0049, B:37:0x0093, B:41:0x00c3, B:28:0x007a), top: B:47:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:45:0x00db  */
    /* JADX WARN: Code duplicated, block: B:49:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0064. Please report as an issue. */
    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static /* synthetic */ void m1162(n nVar, JSONObject jSONObject) {
        int i;
        char c;
        boolean z = true;
        int i2 = f1517 + 63;
        f1518 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        try {
            Advertising.AdType adTypeFromInt = Advertising.AdType.fromInt(jSONObject.getInt(bb.f1205));
            if (adTypeFromInt != Advertising.AdType.BANNER) {
                int i3 = f1518 + 105;
                f1517 = i3 % 128;
                if (i3 % 2 == 0) {
                    switch (adTypeFromInt != Advertising.AdType.NATIVE ? (char) 0 : (char) 1) {
                        case 1:
                            z = false;
                            break;
                        default:
                            if (adTypeFromInt == Advertising.AdType.NATIVE_HTML) {
                                z = false;
                            } else {
                                i = f1518 + 105;
                                f1517 = i % 128;
                                if (i % 2 != 0) {
                                }
                                if (adTypeFromInt != Advertising.AdType.EXTERNAL) {
                                    c = 24;
                                } else {
                                    c = 'I';
                                }
                                switch (c) {
                                    case 'I':
                                        z = false;
                                }
                            }
                            break;
                    }
                } else {
                    Advertising.AdType adType = Advertising.AdType.NATIVE;
                    Object obj = null;
                    super.hashCode();
                    if (adTypeFromInt == adType) {
                        z = false;
                    } else if (adTypeFromInt == Advertising.AdType.NATIVE_HTML) {
                        i = f1518 + 105;
                        f1517 = i % 128;
                        if (i % 2 != 0) {
                        }
                        if (adTypeFromInt != Advertising.AdType.EXTERNAL) {
                            c = 24;
                        } else {
                            c = 'I';
                        }
                        switch (c) {
                            case 'I':
                                z = false;
                                break;
                        }
                    } else {
                        z = false;
                    }
                }
            } else {
                z = false;
            }
            switch (!jSONObject.has(bb.f1181) ? 'C' : (char) 18) {
                case 'C':
                    if (z) {
                        int i4 = f1518 + 55;
                        f1517 = i4 % 128;
                        if (i4 % 2 == 0) {
                            jSONObject.put(bb.f1181, jSONObject.optLong(bb.f1216, System.currentTimeMillis()) - nVar.f1528);
                        } else {
                            jSONObject.put(bb.f1181, jSONObject.optLong(bb.f1216, System.currentTimeMillis()) | nVar.f1528);
                        }
                    }
                    break;
            }
            int i5 = f1518 + 109;
            f1517 = i5 % 128;
            switch (i5 % 2 != 0 ? '\r' : ' ') {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1170(28, (char) 0, 57).intern(), m1170(50, (char) 0, 343).intern());
        }
        nVar.m1177(m1170(11, (char) 38815, 393).intern(), jSONObject);
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static /* synthetic */ void m1165(n nVar, JSONObject jSONObject) {
        boolean z;
        int i = f1518 + 25;
        f1517 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            Advertising.AdType adTypeFromInt = Advertising.AdType.fromInt(jSONObject.getInt(bb.f1205));
            if (adTypeFromInt != Advertising.AdType.BANNER) {
                switch (adTypeFromInt != Advertising.AdType.NATIVE ? (char) 0 : (char) 1) {
                    case 1:
                        z = false;
                        break;
                    default:
                        if (adTypeFromInt == Advertising.AdType.NATIVE_HTML || adTypeFromInt == Advertising.AdType.EXTERNAL) {
                            z = false;
                        } else {
                            int i2 = f1517 + 63;
                            f1518 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            int i3 = f1518 + 43;
                            f1517 = i3 % 128;
                            z = i3 % 2 == 0 ? true : true;
                        }
                        break;
                }
            } else {
                z = false;
            }
            switch (!jSONObject.has(bb.f1181) ? 'F' : (char) 26) {
                case 26:
                    break;
                default:
                    switch (z ? '!' : (char) 3) {
                        case 3:
                            break;
                        default:
                            int i4 = f1518 + 3;
                            f1517 = i4 % 128;
                            switch (i4 % 2 != 0 ? (char) 1 : (char) 0) {
                                case 1:
                                    jSONObject.put(bb.f1181, jSONObject.optLong(bb.f1216, System.currentTimeMillis()) - nVar.f1528);
                                    break;
                                default:
                                    jSONObject.put(bb.f1181, jSONObject.optLong(bb.f1216, System.currentTimeMillis()) - nVar.f1528);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1170(28, (char) 0, 57).intern(), m1170(48, (char) 10759, 404).intern());
        }
        nVar.m1177(m1170(9, (char) 0, 452).intern(), jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b A[FALL_THROUGH] */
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
    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    static /* synthetic */ void m1185(com.soomla.traceback.i.n r8, org.json.JSONObject r9) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.n.m1185(com.soomla.traceback.i.n, org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    static /* synthetic */ void m1182(n nVar, JSONObject jSONObject) {
        int i = f1518 + 117;
        f1517 = i % 128;
        if (i % 2 != 0) {
        }
        String strOptString = jSONObject.optString(bb.f1198, "");
        switch (jSONObject.optBoolean(bb.f1221) ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                int i2 = f1517 + 3;
                f1518 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                switch (!nVar.f1525.contains(strOptString) ? (char) 22 : (char) 11) {
                    case 11:
                        break;
                    default:
                        switch (jSONObject.optLong(bb.f1216, System.currentTimeMillis()) - nVar.f1523 > 2000 ? (char) 0 : (char) 1) {
                            case 0:
                                nVar.m1178(br.m1010(jSONObject));
                                int i3 = f1518 + 89;
                                f1517 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                break;
                        }
                        break;
                }
                break;
        }
        nVar.m1184(jSONObject);
        m1173(jSONObject);
        if (nVar.f1530 != null) {
            int i4 = f1517 + 117;
            f1518 = i4 % 128;
            if (i4 % 2 == 0) {
                nVar.f1530.adClosed(jSONObject.optString(bb.f1173), Advertising.AdType.fromInt(jSONObject.optInt(bb.f1205)));
                int i5 = 65 / 0;
            } else {
                nVar.f1530.adClosed(jSONObject.optString(bb.f1173), Advertising.AdType.fromInt(jSONObject.optInt(bb.f1205)));
            }
        }
        nVar.m1177(m1170(9, (char) 0, 617).intern(), jSONObject);
        nVar.f1525.remove(strOptString);
        nVar.f1523 = jSONObject.optLong(bb.f1216, System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    static /* synthetic */ void m1181(n nVar, JSONObject jSONObject) {
        int iIntValue;
        int iIntValue2;
        String strOptString = jSONObject.optString(bb.f1198, "");
        nVar.f1519.put(strOptString, Boolean.TRUE);
        Map<String, Integer> map = nVar.f1526;
        Integer num = nVar.f1526.get(strOptString);
        switch (num != null ? (char) 1 : (char) 0) {
            case 0:
                iIntValue = 0;
                break;
            default:
                int i = f1518 + 3;
                f1517 = i % 128;
                if (i % 2 != 0) {
                }
                iIntValue = num.intValue();
                int i2 = f1517 + 107;
                f1518 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                break;
        }
        map.put(strOptString, Integer.valueOf(iIntValue + 1));
        Integer num2 = nVar.f1526.get(strOptString);
        switch (num2 != null ? (char) 1 : (char) 0) {
            case 1:
                iIntValue2 = num2.intValue();
                break;
            default:
                iIntValue2 = 0;
                break;
        }
        switch (iIntValue2 > 1 ? (char) 19 : 'Y') {
            case 19:
                int i3 = f1517 + 43;
                f1518 = i3 % 128;
                if (i3 % 2 != 0) {
                    nVar.m1180(jSONObject);
                } else {
                    nVar.m1180(jSONObject);
                    Object[] objArr = null;
                    int length = objArr.length;
                }
                break;
        }
        nVar.m1184(jSONObject);
        nVar.m1177(m1170(13, (char) 0, 626).intern(), jSONObject);
    }

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    static /* synthetic */ void m1174(n nVar, JSONObject jSONObject) {
        int iIntValue;
        int i = f1518 + 67;
        f1517 = i % 128;
        if (i % 2 != 0) {
        }
        Integer num = nVar.f1526.get(jSONObject.optString(bb.f1198, ""));
        switch (num != null ? ':' : '^') {
            case '^':
                iIntValue = 0;
                break;
            default:
                iIntValue = num.intValue();
                break;
        }
        switch (iIntValue > 1 ? '7' : '\'') {
            case '\'':
                break;
            default:
                int i2 = f1518 + 95;
                f1517 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                nVar.m1180(jSONObject);
                break;
        }
        nVar.m1184(jSONObject);
        nVar.m1177(m1170(13, (char) 0, 639).intern(), jSONObject);
    }
}
