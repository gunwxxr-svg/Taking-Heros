package com.soomla.traceback.i;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.EventExpander;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.IConnector;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.soomla.traceback.ViewFilter;
import com.tonyodev.fetch.FetchService;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f1472;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f1473;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static long f1474;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static char[] f1475;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private IAgent f1477;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private al f1479;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private af f1480;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private boolean f1478 = false;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private List<IConnector> f1476 = new ArrayList();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/l;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/l;-><clinit>()V");
            safedk_l_clinit_92684f776eaf5c5b8fb9815ae67fa014();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/l;-><clinit>()V");
        }
    }

    static void safedk_l_clinit_92684f776eaf5c5b8fb9815ae67fa014() {
        f1472 = 0;
        f1473 = 1;
        f1474 = 6221090483986685590L;
        char[] cArr = new char[548];
        ByteBuffer.wrap("áß?L\\ëz\u0018\u0000SÞÙ½c\u009b\u008fz\u0014X¯7¤\u0016YôßÓ(±²\u0090\u0017okMê,[\n¸é-Ç\u0097¦â\u0085CcßB+ \u0096\u0000EÞä½^\u009b\u00adz*XÎ7å\u0016~ôÔÓ/±²\u0090\u0015o(Mî,X\n¿é\u0007Ç\u009f¦â\u0085\u0002cÎB+ \u0096ÿ\tÞy¼É\u009bRy¡\u0000IÞø½E\u009b¶z1X\u008f7è\u0016sôÊÓ/±²\u0090\u0015o(M÷,Z\n¾é\u0005Ç\u0091¦þ\u0085CcÌB' \u008bÿ\u0014Þ0\u0000DÞß½\u007f\u009b\u0083z\u001aX¢7Á\u0016^\u0000CÞù½B\u009b¬z=X\u008d7ð\u0016uôÂÓf±º\u0090\u001dozM¾\u0000 Þÿ½_\u009bâz<X\u00877÷\u0016{ôÒÓ*±¹\u0090\u0016\u0000 Þá½M\u009b±zxX\u008a7í\u0016iôÑÓ$±°\u0090\u0017olM¾,R\n¸é\u000fÇ\u009b¦¬\u0085VcÐB+ Äÿ\tÞu¼Ô\u009bJy·X\u001aöX(øKXm±\u008cy®¼ÁÊàT\u0002ü%\u000bG\u009cfS\u0086\u0085XP;æ\u001d\tü\u0093Þ.±B\u0090ËrzU\u00917Y\u0016¥éÈËJªä\u008c\u0006o·A6 Z\u0003§å|ÄË¦/yºXÂ:f\u001dëÿWÞ»°>\u0093CrüT\f7\u009c\t'è\u0007ËÒ\u00adm\u008cÁn\u000bA½ Æ\u0002\u0019åöÇ\n¦\u009ex?[[:«\u001c3ÿ¹Ñ+°¸\u0093ÊurTú6U\t¶ë)ÊS\u00adì\u008fon\u0094@o#Q\u0002ÛälÇÇ\u0099\u001cx¬[Ä=Q\u001cáþMö\u0082(WKám\u000e\u008c\u0094®)ÁEàÌ\u0002}%\u0096G^f¦\u0099Ï»NÚåü\u0001\u001f\u00ad1:P\u000e\u0000 Þä½I\u009b³z-X\u00877ö\u0016\u007fôÃÓf±\u0088\u0090\u0000oiMý,Q\n¨é\u0001Ç\u0095¦ç\u0085\u0002cÙB) \u0081ÿ\u0014Þd¼\u0086\u009bJy·X\u001a6\u008d\u0015ýôEÒ®±v\u0000 Þ÷½B\u009b¦zxX\u008f7æ\u0016uôÆÓ#±ü\u0090ZokMë,F\n¸é\u0005Ç\u0098¦ø\u0085\u0002cÙB) \u0081ÿ\u0014Þd¼\u0086\u009bUy¡XH\u00003Þ¸½\u001d\u009bìzh-ô\u0000AÞÂ½x\u009b\u0087z\u0016Xº7Í\u0016UôþÓg±ý\u0090So(MÐ,[\nêúy$ªG\u0003aþ\u0080o¢ÃÍ®ìc\u000e\u009e)vKéjG\u0095q·¥Ö\bð³\u0013J=Ê\\»\u007f\u000f\u0099Á¸cÚÒ\u0005\u0003$\u001aF°a*\u0083Æ¢}ÌæïãÒ¹\f\u0019o¹IP¨\u0098ï\u00171ÒR\u007ft\u009e\u0095O·°ØÀù\r\u001bé<\u001e^\u009f\u007fe\u0080L¢ÜÃså\u008d\u00068(³IÏjp\u008cë\u00adYÏ±\u001041\u0007Såtc\u0096\u0080·\u007fÙ\u009aúì\u001bR=º^-`\u009a\u0081\u0095Ñh\u000f½l\u000bJä«~\u0089Ãæ¯Ç&%\u0097\u0002|`ºA\u001a¾\u0010\u009cºý\u0019Ûã8[\u0016ÛwäT\u001f²\u0080\u0093bñÍ.F\u000f=mÎJ\u0000¨ò\u0089Eç\u0096Ä¿%\r\u0003æ`p^Á¿©\u009c$ú\u0089Û~9¼Ó¬\rinÄH%©ô\u008b\u0014ämÅä'O\u0000£b?C\u0090¼¤C\u0097\u009dHþèØU9\u0081\u001b6tGU\u008d·t\u0090\u0084ò\u001bÓµ,Ð\u000e[o÷I\u0018ª³\u0084aåYÆì /\u0000 Þà½I\u009b°z+X\u00877ë\u0016tô\u0090x\u009b¦*Å\u008aãu\u0002í NO7n¼\u008c\u000b«ûÉ`è\u0080èÏ6\u0017U¬sY\u0092\u0097°gß\u0004þ\u0080\u001c1;Í\u0000EÞä½^\u009b\u00adz*XÎ7í\u0016tôÙÓ2±µ\u0090\u0013odM÷,N\n£é\u000eÇ\u0091¦¬\u0085KcÖB: \u0081ÿ\u001dÞb¼Ç\u009bHy»X\u00076\u0090\u0015´\u0088øVe5Ð\u0013=ò©Ð\u0016¿}".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 548);
        f1475 = cArr;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ List m1129(l lVar) {
        int i = f1473 + 85;
        f1472 = i % 128;
        if (i % 2 != 0) {
        }
        lVar.f1476 = null;
        int i2 = f1473 + 59;
        f1472 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0197 A[Catch: ClassNotFoundException -> 0x00e6, Throwable -> 0x0166, TRY_LEAVE, TryCatch #2 {ClassNotFoundException -> 0x00e6, Throwable -> 0x0166, blocks: (B:3:0x0031, B:5:0x006e, B:7:0x00a5, B:9:0x00af, B:14:0x0121, B:17:0x0130, B:20:0x0136, B:24:0x014f, B:47:0x01d1, B:53:0x02cc, B:30:0x018d, B:33:0x0194, B:34:0x0197, B:40:0x01b1, B:43:0x01c2, B:59:0x03bd), top: B:69:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:38:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:40:0x01b1 A[Catch: ClassNotFoundException -> 0x00e6, Throwable -> 0x0166, TRY_ENTER, TryCatch #2 {ClassNotFoundException -> 0x00e6, Throwable -> 0x0166, blocks: (B:3:0x0031, B:5:0x006e, B:7:0x00a5, B:9:0x00af, B:14:0x0121, B:17:0x0130, B:20:0x0136, B:24:0x014f, B:47:0x01d1, B:53:0x02cc, B:30:0x018d, B:33:0x0194, B:34:0x0197, B:40:0x01b1, B:43:0x01c2, B:59:0x03bd), top: B:69:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x01bf A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:43:0x01c2 A[Catch: ClassNotFoundException -> 0x00e6, Throwable -> 0x0166, TryCatch #2 {ClassNotFoundException -> 0x00e6, Throwable -> 0x0166, blocks: (B:3:0x0031, B:5:0x006e, B:7:0x00a5, B:9:0x00af, B:14:0x0121, B:17:0x0130, B:20:0x0136, B:24:0x014f, B:47:0x01d1, B:53:0x02cc, B:30:0x018d, B:33:0x0194, B:34:0x0197, B:40:0x01b1, B:43:0x01c2, B:59:0x03bd), top: B:69:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x03d6  */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x018a. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m1133(l lVar, Context context, List list, String str, String str2) {
        boolean z;
        char c;
        int i;
        int iM1060;
        String strIntern = m1131(23, (char) 0, 4).intern();
        LogUtils.LogDebug(strIntern, new StringBuilder().append(m1131(25, (char) 0, 55).intern()).append(str2).toString());
        try {
            final IConnector iConnector = (IConnector) Class.forName(str2).getConstructor(Context.class, IAgent.class).newInstance(context, lVar.f1477);
            String sdkVersion = iConnector.getSdkVersion();
            if (m1131(8, (char) 0, 80).intern().equals(sdkVersion)) {
                LogUtils.LogDebug(strIntern, new StringBuilder().append(m1131(14, (char) 0, 88).intern()).append(iConnector.getConnectorDisplayName()).append(m1131(12, (char) 0, 102).intern()).toString());
            }
            if (list.contains(iConnector.getConnectorName())) {
                LogUtils.LogDebug(strIntern, new StringBuilder().append(m1131(14, (char) 0, 88).intern()).append(iConnector.getConnectorDisplayName()).append(m1131(29, (char) 0, 114).intern()).toString());
                return;
            }
            switch (!m1131(7, (char) 35005, 541).intern().equals(sdkVersion) ? (char) 0 : (char) 1) {
                case 0:
                    int i2 = f1472 + 93;
                    f1473 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 0:
                            boolean zIsEmpty = TextUtils.isEmpty(sdkVersion);
                            Object obj = null;
                            super.hashCode();
                            switch (!zIsEmpty ? '9' : (char) 1) {
                                case '9':
                                    if (bt.m1060(sdkVersion, iConnector.getMinSdkVersion()) >= 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    switch (c) {
                                        default:
                                            i = f1473 + 25;
                                            f1472 = i % 128;
                                            if (i % 2 != 0) {
                                                if (bt.m1060(sdkVersion, iConnector.getMaxSdkVersion()) <= 0) {
                                                }
                                                break;
                                            } else {
                                                iM1060 = bt.m1060(sdkVersion, iConnector.getMaxSdkVersion());
                                                int i3 = 93 / 0;
                                                if (iM1060 > 0) {
                                                }
                                            }
                                        case 1:
                                            z = false;
                                            break;
                                    }
                                default:
                                    z = false;
                                    break;
                            }
                            break;
                        default:
                            switch (!TextUtils.isEmpty(sdkVersion) ? (char) 0 : (char) 1) {
                                default:
                                    if (bt.m1060(sdkVersion, iConnector.getMinSdkVersion()) >= 0) {
                                        c = 0;
                                    } else {
                                        c = 1;
                                    }
                                    switch (c) {
                                        default:
                                            i = f1473 + 25;
                                            f1472 = i % 128;
                                            if (i % 2 != 0) {
                                                if (bt.m1060(sdkVersion, iConnector.getMaxSdkVersion()) <= 0) {
                                                }
                                                break;
                                            } else {
                                                iM1060 = bt.m1060(sdkVersion, iConnector.getMaxSdkVersion());
                                                int i4 = 93 / 0;
                                                if (iM1060 > 0) {
                                                }
                                            }
                                        case 1:
                                            z = false;
                                            break;
                                    }
                                case 1:
                                    z = false;
                                    break;
                            }
                            break;
                    }
                default:
                    z = true;
                    break;
            }
            if (!z) {
                bt.m1087(context, new StringBuilder().append(m1131(5, (char) 53984, 364).intern()).append(str).append(m1131(36, (char) 61239, 369).intern()).append(str).append(m1131(40, (char) 53576, IronSourceConstants.BANNER_AD_OPENED).intern()).toString());
                bo.m977(strIntern, new StringBuilder().append(str).append(m1131(13, (char) 54156, 445).intern()).append(iConnector.getSdkVersion()).append(m1131(21, (char) 17335, 458).intern()).append(str2).append(m1131(9, (char) 0, 479).intern()).append(iConnector.getConnectorVersion()).toString(), (Throwable) null, true, true);
                LogUtils.ExtLogError(strIntern, new StringBuilder().append(m1131(16, (char) 0, FetchService.ACTION_PRIORITY).intern()).append(str).append(m1131(31, (char) 64089, 333).intern()).toString());
                return;
            }
            if (bt.m1060(m1131(5, (char) 0, FetchService.ACTION_PAUSE).intern(), iConnector.getMinAgentVersion()) >= 0) {
                lVar.f1477.getConnectorHandler().post(new SafeRunnable() { // from class: com.soomla.traceback.i.l.3
                    @Override // com.soomla.traceback.i.w
                    public final void safeRun() {
                        iConnector.initialize();
                    }
                });
                lVar.m1136().add(iConnector);
                return;
            }
            bt.m1087(context, new StringBuilder().append(m1131(12, (char) 62977, 143).intern()).append(str).append(m1131(74, (char) 34469, 155).intern()).toString());
            bo.m977(strIntern, new StringBuilder().append(str).append(m1131(19, (char) 63138, 229).intern()).append(iConnector.getConnectorVersion()).append(m1131(34, (char) 0, 248).intern()).append(iConnector.getMinAgentVersion()).append(m1131(29, (char) 0, 282).intern()).append(m1131(5, (char) 0, FetchService.ACTION_PAUSE).intern()).append(m1131(1, (char) 11741, FetchService.ACTION_QUERY).intern()).toString(), (Throwable) null, true, true);
            LogUtils.ExtLogError(strIntern, new StringBuilder().append(m1131(16, (char) 0, FetchService.ACTION_PRIORITY).intern()).append(str).append(m1131(31, (char) 64089, 333).intern()).toString());
            int i5 = f1472 + 47;
            f1473 = i5 % 128;
            switch (i5 % 2 == 0 ? '8' : (char) 16) {
                case 16:
                    break;
                default:
                    int i6 = 86 / 0;
                    break;
            }
        } catch (ClassNotFoundException e) {
            LogUtils.LogDebug(strIntern, new StringBuilder().append(m1131(12, (char) 30930, 488).intern()).append(str2).append(m1131(10, (char) 59631, 500).intern()).toString());
        } catch (Throwable th) {
            bo.m977(strIntern, new StringBuilder().append(m1131(31, (char) 0, IronSourceError.ERROR_CODE_GENERIC).intern()).append(str2).toString(), th, true, true);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ List m1134(l lVar) {
        List<IConnector> listM1136;
        int i = f1472 + 15;
        f1473 = i % 128;
        switch (i % 2 == 0 ? '.' : (char) 7) {
            case 7:
                listM1136 = lVar.m1136();
                break;
            default:
                listM1136 = lVar.m1136();
                int i2 = 5 / 0;
                break;
        }
        int i3 = f1472 + 37;
        f1473 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        return listM1136;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ af m1135(l lVar) {
        int i = f1473 + 47;
        f1472 = i % 128;
        if (i % 2 != 0) {
        }
        af afVar = lVar.f1480;
        int i2 = f1473 + 47;
        f1472 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return afVar;
    }

    l(Context context, av avVar, af afVar, m mVar, o oVar, j jVar) {
        this.f1480 = afVar;
        this.f1477 = jVar;
        this.f1479 = new al(context, avVar, afVar, mVar, oVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0002, B:7:0x000f, B:8:0x0012, B:10:0x0016, B:15:0x0039, B:20:0x004e), top: B:23:0x0002 }] */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final synchronized void m1138(final Context context, final Runnable runnable) {
        int i;
        synchronized (this) {
            int i2 = f1473 + 79;
            f1472 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    int i3 = 94 / 0;
                    if (!this.f1478) {
                        this.f1478 = true;
                        new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.l.5

                            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                            private static int f1488;

                            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                            private static char f1489;

                            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                            private static int f1490;

                            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                            private static char f1491;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static char f1492;

                            /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                            private static char f1493;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/l$5;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/l$5;-><clinit>()V");
                                    safedk_l$5_clinit_4c60f9c66789dceda0ca4cf4b4c617ee();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/l$5;-><clinit>()V");
                                }
                            }

                            static void safedk_l$5_clinit_4c60f9c66789dceda0ca4cf4b4c617ee() {
                                f1488 = 0;
                                f1490 = 1;
                                f1491 = (char) 33357;
                                f1492 = (char) 26589;
                                f1489 = (char) 30708;
                                f1493 = (char) 13243;
                            }

                            /* JADX WARN: Code duplicated, block: B:9:0x0021  */
                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                                */
                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                /*
                                    r7 = this;
                                    r2 = 0
                                    int r0 = com.soomla.traceback.i.l.AnonymousClass5.f1488
                                    int r0 = r0 + 15
                                    int r1 = r0 % 128
                                    com.soomla.traceback.i.l.AnonymousClass5.f1490 = r1
                                    int r0 = r0 % 2
                                    if (r0 != 0) goto L9b
                                    r0 = 1
                                Le:
                                    switch(r0) {
                                        case 1: goto L8e;
                                        default: goto L11;
                                    }
                                L11:
                                    com.soomla.traceback.i.l r0 = com.soomla.traceback.i.l.this
                                    com.soomla.traceback.i.af r0 = com.soomla.traceback.i.l.m1135(r0)
                                    java.util.List r1 = r0.m623()
                                    java.lang.String[] r0 = com.soomla.traceback.i.au.f1015
                                L1d:
                                    r3 = 53
                                    if (r2 >= r3) goto L7a
                                    r3 = r0[r2]
                                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                                    r4.<init>()
                                    java.lang.Class<com.soomla.traceback.SoomlaTraceback> r5 = com.soomla.traceback.SoomlaTraceback.class
                                    java.lang.Package r5 = r5.getPackage()
                                    java.lang.String r5 = r5.getName()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.String r5 = "덑撪띭Ν⛑\uec98ᔰ莟ഇ镂\ua4c8\u0c11喛繳썶瘝"
                                    java.lang.String r5 = m1150(r5)
                                    java.lang.String r5 = r5.intern()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.String r5 = r3.toLowerCase()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.String r5 = "\ue94f庬桔ᝳ\uf4d2\uea7d肠\uee05\uf4d2\uea7d꼒㠻"
                                    java.lang.String r5 = m1150(r5)
                                    java.lang.String r5 = r5.intern()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.StringBuilder r4 = r4.append(r3)
                                    java.lang.String r4 = r4.toString()
                                    com.soomla.traceback.i.l r5 = com.soomla.traceback.i.l.this
                                    android.content.Context r6 = r2
                                    com.soomla.traceback.i.l.m1133(r5, r6, r1, r3, r4)
                                    int r2 = r2 + 1
                                    int r3 = com.soomla.traceback.i.l.AnonymousClass5.f1488
                                    int r3 = r3 + 87
                                    int r4 = r3 % 128
                                    com.soomla.traceback.i.l.AnonymousClass5.f1490 = r4
                                    int r3 = r3 % 2
                                    if (r3 != 0) goto L1d
                                    goto L1d
                                L7a:
                                    java.lang.Runnable r0 = r3
                                    r0.run()
                                    com.soomla.traceback.i.l r0 = com.soomla.traceback.i.l.this
                                    com.soomla.traceback.i.af r0 = com.soomla.traceback.i.l.m1135(r0)
                                    com.soomla.traceback.i.l$5$5 r1 = new com.soomla.traceback.i.l$5$5
                                    r1.<init>()
                                    r0.m631(r1)
                                    return
                                L8e:
                                    com.soomla.traceback.i.l r0 = com.soomla.traceback.i.l.this
                                    com.soomla.traceback.i.af r0 = com.soomla.traceback.i.l.m1135(r0)
                                    java.util.List r1 = r0.m623()
                                    java.lang.String[] r0 = com.soomla.traceback.i.au.f1015
                                    goto L1d
                                L9b:
                                    r0 = r2
                                    goto Le
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.l.AnonymousClass5.safeRun():void");
                            }

                            /* JADX WARN: Switch 'out' block B:8:0x0012 for B:11:0x0016 already processed. Defaulting to fallback option. */
                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static String m1150(String str) {
                                Object charArray;
                                switch (str != null ? (char) 0 : (char) 1) {
                                    case 0:
                                        int i4 = f1490 + 71;
                                        f1488 = i4 % 128;
                                        if (i4 % 2 == 0) {
                                            charArray = str.toCharArray();
                                        } else {
                                            charArray = str.toCharArray();
                                            int i5 = 53 / 0;
                                        }
                                        break;
                                    default:
                                        charArray = str;
                                        break;
                                }
                                char[] cArr = (char[]) charArray;
                                char[] cArr2 = new char[cArr.length];
                                char[] cArr3 = new char[2];
                                int i6 = 0;
                                while (true) {
                                    switch (i6 < cArr.length ? (char) 1 : (char) 0) {
                                        case 0:
                                            break;
                                        default:
                                            int i7 = f1488 + 91;
                                            f1490 = i7 % 128;
                                            if (i7 % 2 == 0) {
                                                cArr3[0] = cArr[i6];
                                                cArr3[1] = cArr[i6 / 0];
                                                i.m1115(cArr3, f1492, f1491, f1489, f1493);
                                                cArr2[i6] = cArr3[0];
                                                cArr2[i6 * 1] = cArr3[0];
                                                i6 += 65;
                                            } else {
                                                cArr3[0] = cArr[i6];
                                                cArr3[1] = cArr[i6 + 1];
                                                i.m1115(cArr3, f1492, f1491, f1489, f1493);
                                                cArr2[i6] = cArr3[0];
                                                cArr2[i6 + 1] = cArr3[1];
                                                i6 += 2;
                                            }
                                            break;
                                    }
                                    return new String(cArr2, 1, (int) cArr2[0]);
                                }
                            }
                        });
                        i = f1473 + 105;
                        f1472 = i % 128;
                        if (i % 2 != 0) {
                        }
                    }
                    break;
                default:
                    if (!this.f1478) {
                        this.f1478 = true;
                        new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.l.5

                            /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
                            private static int f1488;

                            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
                            private static char f1489;

                            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
                            private static int f1490;

                            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                            private static char f1491;

                            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                            private static char f1492;

                            /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
                            private static char f1493;

                            static {
                                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/l$5;-><clinit>()V");
                                if (DexBridge.isSDKEnabled("com.soomla")) {
                                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/l$5;-><clinit>()V");
                                    safedk_l$5_clinit_4c60f9c66789dceda0ca4cf4b4c617ee();
                                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/l$5;-><clinit>()V");
                                }
                            }

                            static void safedk_l$5_clinit_4c60f9c66789dceda0ca4cf4b4c617ee() {
                                f1488 = 0;
                                f1490 = 1;
                                f1491 = (char) 33357;
                                f1492 = (char) 26589;
                                f1489 = (char) 30708;
                                f1493 = (char) 13243;
                            }

                            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                                */
                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                /*
                                    r7 = this;
                                    r2 = 0
                                    int r0 = com.soomla.traceback.i.l.AnonymousClass5.f1488
                                    int r0 = r0 + 15
                                    int r1 = r0 % 128
                                    com.soomla.traceback.i.l.AnonymousClass5.f1490 = r1
                                    int r0 = r0 % 2
                                    if (r0 != 0) goto L9b
                                    r0 = 1
                                Le:
                                    switch(r0) {
                                        case 1: goto L8e;
                                        default: goto L11;
                                    }
                                L11:
                                    com.soomla.traceback.i.l r0 = com.soomla.traceback.i.l.this
                                    com.soomla.traceback.i.af r0 = com.soomla.traceback.i.l.m1135(r0)
                                    java.util.List r1 = r0.m623()
                                    java.lang.String[] r0 = com.soomla.traceback.i.au.f1015
                                L1d:
                                    r3 = 53
                                    if (r2 >= r3) goto L7a
                                    r3 = r0[r2]
                                    java.lang.StringBuilder r4 = new java.lang.StringBuilder
                                    r4.<init>()
                                    java.lang.Class<com.soomla.traceback.SoomlaTraceback> r5 = com.soomla.traceback.SoomlaTraceback.class
                                    java.lang.Package r5 = r5.getPackage()
                                    java.lang.String r5 = r5.getName()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.String r5 = "덑撪띭Ν⛑\uec98ᔰ莟ഇ镂\ua4c8\u0c11喛繳썶瘝"
                                    java.lang.String r5 = m1150(r5)
                                    java.lang.String r5 = r5.intern()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.String r5 = r3.toLowerCase()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.String r5 = "\ue94f庬桔ᝳ\uf4d2\uea7d肠\uee05\uf4d2\uea7d꼒㠻"
                                    java.lang.String r5 = m1150(r5)
                                    java.lang.String r5 = r5.intern()
                                    java.lang.StringBuilder r4 = r4.append(r5)
                                    java.lang.StringBuilder r4 = r4.append(r3)
                                    java.lang.String r4 = r4.toString()
                                    com.soomla.traceback.i.l r5 = com.soomla.traceback.i.l.this
                                    android.content.Context r6 = r2
                                    com.soomla.traceback.i.l.m1133(r5, r6, r1, r3, r4)
                                    int r2 = r2 + 1
                                    int r3 = com.soomla.traceback.i.l.AnonymousClass5.f1488
                                    int r3 = r3 + 87
                                    int r4 = r3 % 128
                                    com.soomla.traceback.i.l.AnonymousClass5.f1490 = r4
                                    int r3 = r3 % 2
                                    if (r3 != 0) goto L1d
                                    goto L1d
                                L7a:
                                    java.lang.Runnable r0 = r3
                                    r0.run()
                                    com.soomla.traceback.i.l r0 = com.soomla.traceback.i.l.this
                                    com.soomla.traceback.i.af r0 = com.soomla.traceback.i.l.m1135(r0)
                                    com.soomla.traceback.i.l$5$5 r1 = new com.soomla.traceback.i.l$5$5
                                    r1.<init>()
                                    r0.m631(r1)
                                    return
                                L8e:
                                    com.soomla.traceback.i.l r0 = com.soomla.traceback.i.l.this
                                    com.soomla.traceback.i.af r0 = com.soomla.traceback.i.l.m1135(r0)
                                    java.util.List r1 = r0.m623()
                                    java.lang.String[] r0 = com.soomla.traceback.i.au.f1015
                                    goto L1d
                                L9b:
                                    r0 = r2
                                    goto Le
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.l.AnonymousClass5.safeRun():void");
                            }

                            /* JADX WARN: Switch 'out' block B:8:0x0012 for B:11:0x0016 already processed. Defaulting to fallback option. */
                            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
                            private static String m1150(String str) {
                                Object charArray;
                                switch (str != null ? (char) 0 : (char) 1) {
                                    case 0:
                                        int i4 = f1490 + 71;
                                        f1488 = i4 % 128;
                                        if (i4 % 2 == 0) {
                                            charArray = str.toCharArray();
                                        } else {
                                            charArray = str.toCharArray();
                                            int i5 = 53 / 0;
                                        }
                                        break;
                                    default:
                                        charArray = str;
                                        break;
                                }
                                char[] cArr = (char[]) charArray;
                                char[] cArr2 = new char[cArr.length];
                                char[] cArr3 = new char[2];
                                int i6 = 0;
                                while (true) {
                                    switch (i6 < cArr.length ? (char) 1 : (char) 0) {
                                        case 0:
                                            break;
                                        default:
                                            int i7 = f1488 + 91;
                                            f1490 = i7 % 128;
                                            if (i7 % 2 == 0) {
                                                cArr3[0] = cArr[i6];
                                                cArr3[1] = cArr[i6 / 0];
                                                i.m1115(cArr3, f1492, f1491, f1489, f1493);
                                                cArr2[i6] = cArr3[0];
                                                cArr2[i6 * 1] = cArr3[0];
                                                i6 += 65;
                                            } else {
                                                cArr3[0] = cArr[i6];
                                                cArr3[1] = cArr[i6 + 1];
                                                i.m1115(cArr3, f1492, f1491, f1489, f1493);
                                                cArr2[i6] = cArr3[0];
                                                cArr2[i6 + 1] = cArr3[1];
                                                i6 += 2;
                                            }
                                            break;
                                    }
                                    return new String(cArr2, 1, (int) cArr2[0]);
                                }
                            }
                        });
                        i = f1473 + 105;
                        f1472 = i % 128;
                        if (i % 2 != 0) {
                        }
                    }
                    break;
            }
            new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.l.1
                @Override // com.soomla.traceback.i.w
                public final void safeRun() throws Exception {
                    runnable.run();
                }
            });
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final synchronized void m1145() {
        this.f1477.getConnectorHandler().post(new SafeRunnable() { // from class: com.soomla.traceback.i.l.4
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                Iterator it = l.m1132(l.this).iterator();
                while (it.hasNext()) {
                    ((IConnector) it.next()).shutdown();
                }
                l.m1134(l.this).clear();
                l.m1129(l.this);
            }
        });
        int i = f1473 + 1;
        f1472 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0091  */
    /* JADX WARN: Code duplicated, block: B:4:0x0019 A[Catch: JSONException -> 0x0076, LOOP:0: B:4:0x0019->B:10:0x0050, LOOP_START, TryCatch #0 {JSONException -> 0x0076, blocks: (B:3:0x000c, B:4:0x0019, B:6:0x001f, B:13:0x0059), top: B:23:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:6:0x001f A[Catch: JSONException -> 0x0076, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0076, blocks: (B:3:0x000c, B:4:0x0019, B:6:0x001f, B:13:0x0059), top: B:23:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:9:0x004f  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final org.json.JSONObject m1141() {
        /*
            r9 = this;
            r8 = 4
            r1 = 0
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: org.json.JSONException -> L76
            java.util.List r4 = r9.m1136()     // Catch: org.json.JSONException -> L76
            r0.<init>(r4)     // Catch: org.json.JSONException -> L76
            java.util.Iterator r4 = r0.iterator()     // Catch: org.json.JSONException -> L76
        L19:
            boolean r0 = r4.hasNext()     // Catch: org.json.JSONException -> L76
            if (r0 == 0) goto L54
            java.lang.Object r0 = r4.next()     // Catch: org.json.JSONException -> L76
            com.soomla.traceback.IConnector r0 = (com.soomla.traceback.IConnector) r0     // Catch: org.json.JSONException -> L76
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L76
            r5.<init>()     // Catch: org.json.JSONException -> L76
            java.lang.String r6 = com.soomla.traceback.i.bb.f1189     // Catch: org.json.JSONException -> L76
            java.lang.String r7 = r0.getConnectorVersion()     // Catch: org.json.JSONException -> L76
            r5.put(r6, r7)     // Catch: org.json.JSONException -> L76
            java.lang.String r6 = com.soomla.traceback.i.bb.f1175     // Catch: org.json.JSONException -> L76
            java.lang.String r7 = r0.getSdkVersion()     // Catch: org.json.JSONException -> L76
            r5.put(r6, r7)     // Catch: org.json.JSONException -> L76
            java.lang.String r0 = r0.getConnectorName()     // Catch: org.json.JSONException -> L76
            r3.put(r0, r5)     // Catch: org.json.JSONException -> L76
            int r0 = com.soomla.traceback.i.l.f1472
            int r0 = r0 + 41
            int r5 = r0 % 128
            com.soomla.traceback.i.l.f1473 = r5
            int r0 = r0 % 2
            if (r0 != 0) goto L91
            r0 = 1
        L50:
            switch(r0) {
                case 1: goto L19;
                default: goto L53;
            }
        L53:
            goto L19
        L54:
            r0 = 4
            r4 = 57769(0xe1a9, float:8.0952E-41)
            r5 = 0
            java.lang.String r0 = m1131(r0, r4, r5)     // Catch: org.json.JSONException -> L76
            java.lang.String r0 = r0.intern()     // Catch: org.json.JSONException -> L76
            r2.put(r0, r3)     // Catch: org.json.JSONException -> L76
            int r0 = com.soomla.traceback.i.l.f1472
            int r0 = r0 + 89
            int r1 = r0 % 128
            com.soomla.traceback.i.l.f1473 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L93
            r0 = 63
        L72:
            switch(r0) {
                case 63: goto L75;
                default: goto L75;
            }
        L75:
            return r2
        L76:
            r0 = move-exception
            r3 = 23
            java.lang.String r3 = m1131(r3, r1, r8)
            java.lang.String r3 = r3.intern()
            r4 = 28
            r5 = 27
            java.lang.String r1 = m1131(r4, r1, r5)
            java.lang.String r1 = r1.intern()
            com.soomla.traceback.LogUtils.LogError(r3, r1, r0)
            goto L75
        L91:
            r0 = r1
            goto L50
        L93:
            r0 = 72
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.l.m1141():org.json.JSONObject");
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private synchronized List<IConnector> m1136() {
        List<IConnector> list;
        int i = f1473 + 27;
        f1472 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                list = this.f1476;
                break;
            default:
                list = this.f1476;
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1473 + 25;
        f1472 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return list;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1140(JSONObject jSONObject, EventExpander eventExpander) {
        int i = f1473 + 85;
        f1472 = i % 128;
        switch (i % 2 != 0 ? '=' : (char) 2) {
            case 2:
                this.f1479.m717(jSONObject, eventExpander);
                break;
            default:
                this.f1479.m717(jSONObject, eventExpander);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1148(JSONObject jSONObject) {
        int i = f1472 + 21;
        f1473 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1479.m720(jSONObject);
        int i2 = f1473 + 125;
        f1472 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 31 : 'M') {
            case 31:
                int i3 = 56 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1144(JSONObject jSONObject) {
        int i = f1472 + 11;
        f1473 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1479.m716(jSONObject);
        int i2 = f1473 + 89;
        f1472 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 12 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public final void m1139(JSONObject jSONObject) {
        int i = f1473 + 29;
        f1472 = i % 128;
        if (i % 2 != 0) {
        }
        this.f1479.m719(jSONObject);
        int i2 = f1472 + 121;
        f1473 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1146(JSONObject jSONObject) {
        int i = f1472 + 23;
        f1473 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                this.f1479.m724(jSONObject);
                break;
            default:
                this.f1479.m724(jSONObject);
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1149(JSONObject jSONObject, ViewFilter viewFilter) {
        int i = f1472 + 1;
        f1473 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1479.m723(jSONObject, viewFilter);
        int i2 = f1472 + 83;
        f1473 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    public final void m1137(JSONObject jSONObject) {
        int i = f1473 + 23;
        f1472 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                this.f1479.m722(jSONObject);
                break;
            default:
                this.f1479.m722(jSONObject);
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f1472 + 43;
        f1473 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1143(FrameListener frameListener) {
        int i = f1473 + 49;
        f1472 = i % 128;
        switch (i % 2 != 0 ? (char) 30 : '#') {
            case 30:
                this.f1479.m718(frameListener);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                this.f1479.m718(frameListener);
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1147(FrameListener frameListener) {
        int i = f1472 + 49;
        f1473 = i % 128;
        if (i % 2 == 0) {
        }
        this.f1479.m721(frameListener);
        int i2 = f1473 + 109;
        f1472 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m1142(JSONObject jSONObject) {
        int i = f1473 + 67;
        f1472 = i % 128;
        if (i % 2 != 0) {
        }
        this.f1479.m717(jSONObject, (EventExpander) null);
        int i2 = f1472 + 111;
        f1473 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 66 / 0;
                break;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ List m1132(l lVar) {
        ArrayList arrayList = new ArrayList(lVar.m1136());
        int i = f1472 + 7;
        f1473 = i % 128;
        if (i % 2 == 0) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ void m1130(l lVar, final af afVar) {
        lVar.f1477.getConnectorHandler().post(new SafeRunnable() { // from class: com.soomla.traceback.i.l.2
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                List<String> listM623 = afVar.m623();
                ArrayList<IConnector> arrayList = new ArrayList();
                for (String str : listM623) {
                    for (IConnector iConnector : l.m1132(l.this)) {
                        if (iConnector.getConnectorName().equals(str)) {
                            arrayList.add(iConnector);
                        }
                    }
                }
                for (IConnector iConnector2 : arrayList) {
                    iConnector2.shutdown();
                    l.m1134(l.this).remove(iConnector2);
                }
            }
        });
        int i = f1473 + 53;
        f1472 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0011 for B:7:0x0015 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1131(int i, char c, int i2) {
        char[] cArr;
        int i3;
        int i4 = f1473 + 49;
        f1472 = i4 % 128;
        if (i4 % 2 != 0) {
            i3 = 1;
            cArr = new char[i];
        } else {
            cArr = new char[i];
            i3 = 0;
        }
        while (true) {
            switch (i3 < i ? 'G' : (char) 1) {
                case 1:
                    break;
                default:
                    int i5 = f1472 + 61;
                    f1473 = i5 % 128;
                    switch (i5 % 2 == 0 ? ' ' : '@') {
                        case '@':
                            cArr[i3] = (char) ((((long) f1475[i2 + i3]) ^ (((long) i3) * f1474)) ^ ((long) c));
                            i3++;
                            break;
                        default:
                            cArr[i3] = (char) ((((long) f1475[i2 + i3]) * (((long) i3) - f1474)) + ((long) c));
                            i3 += 126;
                            break;
                    }
                    break;
            }
            String str = new String(cArr);
            int i6 = f1473 + 101;
            f1472 = i6 % 128;
            if (i6 % 2 != 0) {
            }
            return str;
        }
    }
}
