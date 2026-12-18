package com.soomla.traceback.integrations.chartboost;

import android.content.Context;
import com.chartboost.sdk.Chartboost;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
class b extends SoomlaConnector {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char[] f2068;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f2069;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f2070;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f2071;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/chartboost/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/chartboost/b;-><clinit>()V");
            safedk_b_clinit_5d6ff6844bef5dcab7fdddc389a34840();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/chartboost/b;-><clinit>()V");
        }
    }

    public static String safedk_Chartboost_getSDKVersion_080e4eca3638cfa6a5a5d507a3de610f() {
        Logger.d("Chartboost|SafeDK: Call> Lcom/chartboost/sdk/Chartboost;->getSDKVersion()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Chartboost;->getSDKVersion()Ljava/lang/String;");
        String sDKVersion = Chartboost.getSDKVersion();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/Chartboost;->getSDKVersion()Ljava/lang/String;");
        return sDKVersion;
    }

    static void safedk_b_clinit_5d6ff6844bef5dcab7fdddc389a34840() {
        f2071 = 0;
        f2069 = 1;
        f2070 = 4924358278697590852L;
        char[] cArr = new char[1331];
        ByteBuffer.wrap("!p\u0001'aðA¹ r\u0080+àáÀ¤#\u0016\u0003\u0000c\u0096CÓ¢]\u0082\u0004âÛÂ\u0084%5\u0005æe·Du¤(\u0084¢ä\u00adÇ\"'\u0004\u0007\u009eg\u008aF\u0013¦\u001d\u0086Ôæ\u008fÉX)¶\t¼h#H\u0001¨Û\u0088ùëzË8+Ï\u000b\u0089jXJ\u0015ªÔ\u008aÊíXÍ\u000b-¤\f2l;L§¬´\u008f,ï=Ïú/\u009a\u000e[n\nN\u0092®\u0092\u0091\u000bñBÑÉ0+\u0010cp¥P¹³:\u0093'ó Ó¦2S\u0012\u001crÙR\u008eµN\u0095YõÍÕÁ4}\u0014»t°W4·6\u0097÷÷½Öb6^\u0016ÆvÕY_¹=\u0099Áù³Ø\u00048å\u0018¢{r[3»ò\u009bêú!Ú\u0011:\u0094\u001aÕ}b]'½û\u009dÍüIÜC<\u008d\u001f\"\u007f\u0003_³¿»\u009eaþ/Þþ>\u0095aZAV¡È\u0081ÏàYÀ\u0013 Ø\u0003sc&Cë£¨\u0082hâbÂà\"·\u0005Pe\u0007EÐ¥\u0099\u0084Rä\u000bÄÁ$\u0084\u0007vgûGö¦h\u0086jæöÆç)q\t\u0000iÓI\u008c¨\u001a\u0088\bè\u009fÈ\u009c+\u0004\u000bókªJ{ª9\u008a®ê¶Í'-q\rÄm\u0097LJ¬\u000f\u008cÔì\u008cÏ\u000e/\u0004\u000fén|N\u0005®«\u008e\u009bñ8Ñ 1ÿ\u0011\u009ap^P\u0003°Î\u0090\u008eóKÓ\u001d3\u0084\u0012qr7Rê²\u0093\u0095kõ2ÕË5²\u0014Bt\u0000Tß´Ç\u0097@÷\u0017×À7\u0089\u0016\"vûV±¹t\u0099nùðÙç8q\u0018\u0000xÓX\u008c»\u001a\u009b\u0012û\u009fÛ\u0087:\u0002\u001a¹z¼]{½\"\u009dòýÿÜ&<\"\u001cÂ|\u0086_N¿\t\u009f\u0099ÿ¹Þp>H\u001eñA4¡\u0003\u0081±áïÀ- )\u0000¦`\u0084C\u001b£E\u0083Óã\u0080Â\n\"\u001a\u0002\u0083edE7¥ê\u0085¯ätÄ,$õ\u0004®gSG\u0001§Ê\u0087¯æTÆ\u000e&\u0094\u0006\u008ei3Iñ©±\u0088~è#È×(\u009c\u000bCk5KÝ«\u0093\u008aJê\tÊÌ*\u008b\rDmâMú¬j\u008csìûÌù/g\u000f,o\u009eO\u009c®\u0003\u008e\u0013î\u008eÎÍ1M\u0011\u0006q¿Pq°5\u0090Ïð´Ón3t\u0013ªsÑR\u001a²%\u0092äòÁÕ\u007f5E\u0015\u0083t1T}´ù\u0094ö÷t×k7§\u0017¸vSV\u0006¶Ë\u0096\u0088ùHÙ\u00199Ê\u0019\u008fx%Xæ¸\u008b\u009bhû*Û¸; \u001a&z\u0014ZÛº\u009a\u009dsý\u0002Ý\u0098=\u0087\u001c\u0002|¹\\°¿w\u009f>ÿÏß¦>4\u001ej~\u0091^Ú\u0081eá$Á\u0081!¿\u0000\u0005`C@ñ£=\u00839ã¶Ã´\"+\u0002bbéB\u0097¥_\u0085\u000eåÛÅ\u008f$E\u0004\u0000dãGr§h\u0087÷çòÆ)&!\u0006ïf§IF©\u0013\u0089×é\u009dÈH(+\bÊhÐKv«µ\u008böêAÊ\u0018*¥\n\u0093m!M_\u00ad\u0095\u008dÑì]ÌJ,Ð\fÇo\u0006Oõ¯ \u008e{î;Îò.«\u0011xq/Qÿ±\u0096\u0090\u0004ð\u0013Ð\u008e0Í\u0013Ms\u0018S³²s\u0092*òóÒ°5g\u0015\u0007uîUÌ´\u0012\u0094Yô\u0092Ô½7|\u0017Iw÷V=¶{\u0096¹öõÙa9n\u0019üyãX\u001a¸\u0002\u0098Òø\u009bÛ_;\u0003\u001bÌ{\u0086Z3ºÛ\u009aºý Ý/=ª\u001dá|z\\\u001a¼Ó\u009c\u0087ÿ[ß\u0004?Î\u001f\u008b~c^ò¾èá>Á}!®\u0001\u0099`P@m ë\u0080Ùã\u0017Ã]#\u0089\u0003\u0085b\u0002B\u0018¢ÿ\u0085oåeÅì%§\u0004pdnDä¤Ú\u0087WçCÇÜ'\u0093\u0006Lf\rFÞ©\u007f\u0089=éðÉò(t\bkhõH¬«Y\u008b\u0000ë\u0096Ë\u008c*G\n\u0010j\u008eJ\u009e\u00adk\u008dÉí\u0083Ì6,(\f¿lþO1¯\u0018\u008f\u008eï\u008cÎ\u0014.\n\u000eÇn\u0080QM±â\u0091ºð%Ð40\u00ad\u0010és'Sz³\u008a\u0093ÏòLÒ!2È\u0012¿u\u0000U\u0003µ¸\u0094vô;Ôâ4\u0089\u0017dwfW¨·É\u0096\u0010öWÖ\u009c6À\u0019Py5YÄ¸K\u0098|ø÷Ø´;b\u001b'{ö[\u0085ºP\u009aZú\u009cÚ\u009c=I\u001d\f}Ú]\u0099¼x\u009cõü±ßu?!\u001fî\u007f«^k¾\u0006\u009eÛþ\u008d!\u0014\u0001\u0005aÍA\u0083 \b\u0080¿àîÃ.#|\u0003 c¶B ¢#\u0082Øâ\u0096Å[%\u0002\u0005ée\u0084D\u0006¤\u0018\u0084\u008dç|Ç\u0003'³\u0007úf2Fh¦¬\u0086\u0082é\u001cÉ\u000e)Ï\t\u0095hJHF¨Ø\u008bMë<ËÃ+ó\n=j0Jëª¾\u008dCí\u0000ÍÐ-Ú\fRl\u001fL\u0086¬\u008c\u008f#ïüÏ½.n\u000e/níN ±\"\u0091\u0004ñ\u009eÑ\u008a0\u0013\u0010\u001dpÄP\u0081³X\u0093¾ó¤Ò\u007f2(\u0012¦r¬U3µ\u0011\u0095ëõÞÔ[4G\u0014\u0096tÙWK·V\u0097¢ö<Ö26ÿ\u0016¨yeY:¹â\u0099ÍøWØU8\u0091\u0018Ï{L[S»Ä\u009a8ú1Úñ:´\u001de}#]ú½â\u009cUüZÜÌ<Ö\u001fR\u007f9_Ë¿·\u009e\u007fþ»Þå\u0001ha#Aö¡»\u0080xà\u0018À\u0092 \u0090\u0003GcNCÐ£Â\u0082qâ´Âº%j\u0005.eöEø¤!\u0084eä\u0094ÄÞ'\u001c\u0007\u0012gÒG\u0096¦^\u0086\u0019æìÉ=)q\t¸i\u009bH+¨g\u0088±è\u0084ËW+\n\u000bÏk\u0094JLªF\u008aÄí+Í4-ë\r´leL6¬ç\u008c¥ïXÏZ/Ì\u000fÖnRNK®Õ\u008e\u008cñ9Ñà1ö\u0010lp'Pð°î\u0093dóKÓ\u00823Å\u0012TrZRÖ²À\u0095FõóÕ¼4y\u0014.tîTù·`\u0097a÷\u009d×Û6X\u0016\u0015vÔVÊ¹X\u0099\u000bù¤Ø28;\u0018§xö[9»+\u009b¶û\u0084Ú\u001c:\u0012\u001aßz\u0088]E½\u001a\u009dÂü-Ü7<µ\u001cñ\u007f/_9¿ø\u009f«þDÞR>Ý\u001eÇAR¡9\u0081Àá·Àz û\u0000ãchC\u001d£ç\u0083\u0093â1Â\u001f\"Ô\u0002Öe\nEZ¥\u009f\u0085\u0087ä\u0004Äÿ$¼\u0007zg?Gþ§\u008d\u0086hæbÆÕ&Û\t\u0017i\bIÃ©\u0096\u0088[è\u0018È¸+2\u000b7kçK´ªg\u008a:êÿÊ\u0084-\\\r^mÔM\u0093¬N\u008c\u0002ì×Ï>/7\u000f²o\u0081N$®2\u008eâî«ÑO1\\\u0011Ùq\u0095PI°\u0005\u0090Âð\u008fÓx3ñ\u0013±rwRd²®\u0092ìõcÕ\u001b5Â\u0015\u008ct_T\u0015´Ñ\u0094\u0087÷E×ø7ü\u0016\u007fv*Vö¶±\u0099hù&ÙÏ9\u0097\u0018LxTXÅ¸\u008d\u009bCûHÛú:0\u001a)zèZ²½`\u009dcýäÝ\u009c<\u001c\u001c\u0012|Ü\\\u0095¿V\u009f\u0003ÿÏÞr>;\u001eÿ~ô¡e\u0081-áãÁå U\u0000\u001e`×@\u0099£M\u0083Mã\u008cÃÆ\"t\u0002ñb¶E{¥4\u0085öå¬Äe$\u0019\u0004Ád\u008aG\u0014§\u0007\u0087Ãç\u009cÆA&ÿ\u0006üipI?©ò\u0089íè|È>(Ô\bÐk\u0012KX«Ô\u008b\u008fê\u0000Ê\u000b*·\r`m5Mó\u00adè\u008clì+Ìþ,Ù\u000fDoOO\u0095¯\u0087\u008eFî\u001dÎ\u00881:\u0011pqíQ¿°e\u00907ðüÐ¯3\u001b\u0013\u0011sÒS\u0093²E\u0092\tò\u0080Ò\u00895$\u0015ýu\u00adTi´/\u0094ìô½×~7\u0017\u0017Þw\u0092V\u0014¶\u0005\u0096Íö\u0083Ù\u00059õ\u0019¾xwX9¸í\u0098àû\"Ûh;Õ\u001b\u009ezWZ\u0019ºÍ\u009aÌýBÝ\u0003=°\u001cf|1\\ü¼ \u009f,ÿ'ßå?Ù\u001eD~O^\u0095¾\u0085áCÁ\u0003!Ú\u0000w`;@ù ´\u0083Yã!Ãâ#£\u0002Ub\u0019B\u009c¢Ö\u0085\u0004å\u0016Å\u0080%\u0087\u00047düD¿§}\u0087#ç¬Ç\u00ad&e\u0006\u001bf\u0090FÒ©\u0018\u0089\u0011éÐÉ\u009a(H\b»h¼Kt«t\u008bêë¤Ê}*>\nÛj\u0097MZ\u00ad\u0013\u008dÇíÌÌM,\u0005\f»o=O:¯ó\u008fµîrÎ\".ë\u000e\u008fqsQ\u001a±\u0098\u0091»ð\u000bÐG0\u0095\u0013ms6Sû³©\u0092rò\u0017Òü2¦\u0015\fu\u001cUÃµÀ\u0094]ô\u0007ÔÜ4\u0098\u00179wàWä¶8\u0096\u0005öîÖ§9i\u0019\u001dy\u0092Y\u008b¸H\u0098\nø\u0082Ø\u0080;E\u001bâ{òZxº5\u009aóú¬Ýj=h\u001d\u009a}\u0087\\L¼\u0016\u009cÕüØßK?\u0017\u001f«~o^(¾û\u009e´Á\"!;\u0001þa©@Q \u001c\u0080\u0087à\u0088ÃG#\u0019\u0003\u008abdB~¢ê\u0082çå`Å7%à\u0005©dBD\u001b¤Ñ\u0084\u0094ç\u000eÇK'Õ\u0007\u0098f3Fæ¦«\u0089hé(Éù)¡\b0hTHÇ¨\u008a\u008beë\u0005ËÀ+Ì\n\u0006jàJè\u00ad<\u008dkí¨Íò, \fxl\u0094L\u008f¯C\u008fAïÒÏÊ.\u0007\u000eQ\u0000p %@ú`¸\u0081~¡1Áêá¯\u0002\u000f\"\u0007BÀb\u008d\u0083B£\u0000ÃÚã\u0093\u0004/$÷D¼\u0094¬´÷Ô%t\u0096TÙ4\u001c\u0014Kõ\u0091ÕÃµ\u0002\u0095Fv¦VåÑDñ+\u0091î±¹Pcp1\u0010ð0´ÓTó\u0017\u00003 j@¸`â\u0081\"\u00006 j@¹`â\u0081 \u00003 j@¸`â\u0081 oñO\u00ad/{\u000f%îç\u00007 j@»`â\u0081 ".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1331);
        f2068 = cArr;
    }

    b(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        loadUtilsJs(m1625(1264, 0, (char) 8470).intern(), m1625(19, 1264, (char) 0).intern(), m1625(3, 1283, (char) 38045).intern());
        addAdListener(new c(this));
        int i = f2069 + 43;
        f2071 = i % 128;
        switch (i % 2 != 0 ? '\t' : 'Y') {
            case 'Y':
                break;
            default:
                int i2 = 27 / 0;
                break;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        int i = f2071 + 89;
        f2069 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1625(10, 1286, (char) 29941).intern();
        int i2 = f2071 + 51;
        f2069 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        int i = f2069 + 43;
        f2071 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1625(10, 1296, (char) 53511).intern();
        int i2 = f2071 + 77;
        f2069 = i2 % 128;
        switch (i2 % 2 == 0 ? ']' : 'Z') {
            case ']':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        int i = f2071 + 55;
        f2069 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1625(5, 1306, (char) 0).intern();
        int i2 = f2069 + 15;
        f2071 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                int i3 = 36 / 0;
            case 0:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        int i = f2071 + 115;
        f2069 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            String strSafedk_Chartboost_getSDKVersion_080e4eca3638cfa6a5a5d507a3de610f = safedk_Chartboost_getSDKVersion_080e4eca3638cfa6a5a5d507a3de610f();
            int i2 = f2071 + 119;
            f2069 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return strSafedk_Chartboost_getSDKVersion_080e4eca3638cfa6a5a5d507a3de610f;
        } catch (Error e) {
            return m1625(5, 1311, (char) 0).intern();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        int i = f2069 + 9;
        f2071 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return m1625(5, 1316, (char) 0).intern();
            default:
                return m1625(4, 13286, (char) 0).intern();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        int i = f2071 + 59;
        f2069 = i % 128;
        switch (i % 2 == 0 ? '.' : 'A') {
            case '.':
                return m1625(4, 15275, (char) 28615).intern();
            default:
                return m1625(5, 1321, (char) 28615).intern();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        int i = f2071 + 27;
        f2069 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1625(5, 1326, (char) 0).intern();
        int i2 = f2071 + 97;
        f2069 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                Object obj = null;
                super.hashCode();
            default:
                return strIntern;
        }
    }

    /* JADX WARN: Switch 'out' block B:9:0x0021 for B:11:0x0024 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1625(int i, int i2, char c) {
        int i3 = 0;
        int i4 = f2069 + 123;
        f2071 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        char[] cArr = new char[i];
        int i5 = f2069 + 81;
        f2071 = i5 % 128;
        switch (i5 % 2 != 0 ? (char) 0 : (char) 1) {
        }
        while (true) {
            switch (i3 < i ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i6 = f2071 + 79;
                    f2069 = i6 % 128;
                    if (i6 % 2 == 0) {
                        cArr[i3] = (char) ((((long) f2068[i2 % i3]) * (((long) i3) / f2070)) | ((long) c));
                        i3 += 126;
                    } else {
                        cArr[i3] = (char) ((((long) f2068[i2 + i3]) ^ (((long) i3) * f2070)) ^ ((long) c));
                        i3++;
                    }
                    break;
            }
            return new String(cArr);
        }
    }
}
