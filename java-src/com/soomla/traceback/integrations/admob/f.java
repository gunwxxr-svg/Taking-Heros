package com.soomla.traceback.integrations.admob;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
class f extends SoomlaConnector {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f1802;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f1803;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f1804;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f1805;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private String f1806;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/admob/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/admob/f;-><clinit>()V");
            safedk_f_clinit_0110c00be761d00595def36a5c9e2e86();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/admob/f;-><clinit>()V");
        }
    }

    static void safedk_f_clinit_0110c00be761d00595def36a5c9e2e86() {
        f1802 = 0;
        f1805 = 1;
        f1804 = -7879450190615880703L;
        char[] cArr = new char[2169];
        ByteBuffer.wrap("¬\u0080p\u0092\u0014\u008a8\u0086Ü\u0096à\u008a\u0084\u008f¨\u008fLÎ\u0010\u009b4\u008eØ¾ü\u008f\u0080\u009f¤\u009dH\u0099l·0\u0093Ô¹ø\u009a\u009c\u0090 ¹D\u0083hÙ\f×Ð\u0084ô\u008a\u0098\u009c¼\u0088@Ûd\u0099\b\u009d,\u008bð¨\u0094¦¸\u008f\\±`\u008a\u0004®(µÌ«\u0090½´ªX¬|©\u0000®$õÈ¾ì¿°¹T°xº\u001c¥ ýÄ·è¾\u008c±P¸t°\u0018¸<\u009bÀ¿ä«\u0088\u0093¬Õpî\u0014Ê8ÑÜÇàÑ\u0084Æ¨ÀLÍ\u0010Ê4\u0097ØÄüÌ\u0080\u0083¤ÜHÐlÆ0ÒÔÛøÓ\u009c\u0092 ÒDÔhü\fÑÐÝôö\u0098Î¼ó@ÕdÌ\bÜ,ôðá\u0094å¸æ\\ç`¢\u0004½(¼Ì¬\u0090ú´âXé|ï\u0000í$áÈçìó°óT¶x¼\u001cé äÄùèÿ\u008cúPðtë\u0018³<ýÀôä÷\u0088þ¬\np\u0002\u0014%8\u0001Ü\u0011à)\u0084\u0013¨(L\u0000\u0010\u001b4\tØ\u001fü\f\u0080\n¤\u000bH\flK0\fÔ\u0013ø\u0010\u009c\u0006 0D\u001ch\u0018\f\u001dÐ\u0014ô/\u0098\u0014¼\u001d@\u0015d\u0019\b\u0015,5ð}\u0094\"¸0\\,` \u00044((Ì!\u0090!´dX,|8\u0000,$aÈ2ì7°3T\u0019x:\u001c0 \u0019Ä#è\u0018\u008c0P+t9\u0018/<<À:ä;\u0088<¬\bp@\u0014A8QÜaàO\u0084I¨BLE\u0010|4EØJüD\u0080J¤DHZl\u001e0VÔFøR\u009c\u001b ND\u001ch_\fQÐKôU\u0098[¼C@\u0001d^\bL,hðd\u0094p¸l\\m`m\u0004((`Ì|\u0090h´%Xv|~\u0000y$qÈrì\u007f°qT<xt\u001c` tÄ>èx\u008cpP{ty\u0018e<UÀ}ä0\u0088;\u00ad\u0081q\u008a\u0015\u00979\u0082ÝØáÌ\u0085Ï©\u008cM\u0081\u0011\u008d5\u0085Ù\u0081ý\u008f\u0081\u008a¥\u008cI\u009amØ1\u0090Õ\u009bù\u009a\u009d\u0095¡\u009fE\u0095iß\r\u009dÑ\u0090õ\u0091\u0099Ò½\u0095A\u008be\u009d\t\u0097-äñî\u0095ù¹ø]òaê\u0005»)µÍ¬\u0091\u008cµ Y¤}©\u0001 %àÉ²íµ±»U½y¶\u001d¹!\u0086Å¢é½\u008däQ¾u®\u0019º=ôÁ¨å\u00ad\u0089»\u00adÕqÓ\u0015Ö9ÌÝÌáÄ\u0085\u0088©\u0091M\u0082\u0011â5ÍÙÙýÂ\u0081\u0085¥ÅIÀmØ1\u009fÕ\u0085ù\u0085\u009d\u0080¡\u0087E\u009ciÐ\rÌÑØõ\u0092\u0099Ñ½ßAÕeß\tÍ-îñ®\u0095\u00ad¹©]áaï\u0005ë)òÍü\u0091ìµ¶Y¯}à\u0001ø%¥Éçíù±ãUýyó\u001dë!±Åíé¸\u008dãQâuÿ\u0019ü=îÁøåð\u0089±\u00ad\u0003qN\u0015\u001f9\u0018Ý\u0003á\u0007\u0085-©\u000eM\f\u0011%5\u001fÙ$ý\u0004\u0081\u001f¥\rI\u001bm\u00101\u0016Õ\u0017ù\u0010\u009d\\¡\u001dE\u001fi\u0005\r\u0017Ñ\u0019õ\u0005\u0099U½\u001bA\te\u001f\tP-;ñ:\u00959¹3]#a1\u0005`)5Í,\u0091\fµ Y$})\u0001 %\u001dÉ;í:±jU\u000fyw\u001d:!'Å$é!\u008ddQpus\u0019*=-Á,åv\u0089>\u00adIqH\u0015C9IÝGáB\u0085D©RMK\u0011]5ZÙDýI\u0081N¥[I\u0007mU1XÕYù\u001a\u009dB¡REWiT\r_Ñ[õ\u0013\u0099\\½YAWeS\t\u001b-*ñ%\u0095l¹q]vas\u0005s);Í!\u0091 µ{Yz}}\u0001%%oÉfíy±pUxyp\u001ds!wÅcét\u008dlQiuu\u0019~=\u007fÁhå6\u0089z®\u0089r\u008a\u0016Ë:\u0095Þ\u0083â\u0084\u0086\u0085ª\u0080N\u008a\u0012À6\u008dÚ\u008eþ\u0086\u0082\u0080¦ÊJ´nÍ2\u0081Ö\u0095ú\u0087\u009eÒ¢\u0087F\u0092j¸\u000e\u0090Ò\u0099ö\u0093\u009a¨¾\u0088B\u0097fÅ\nÛ.®ò³\u0096°ºµ^±bù\u0006ï*îÎ¹\u0092¸¶»Zã~\u00ad\u0002¤&§Ê®îº²²Vúz¶\u001e½\"¾Æÿê°\u008eºR¬vó\u001a\u00ad>¨Â¾æ¾\u008a¼®ÔrÂ\u0016Ê:ÆÞÇâÐ\u0086\u008fª\u0083N\u0095\u0012Ù6ÍÚßþ\u008a\u0082ß¦ÊJènÚ2ÛÖ÷úÙ\u009eÙ¢ÀF\u008djÅ\u000eÌÒÊöÙ\u009a\u0086¾ÌBÚfÊ\n\u0099.òòå\u0096éºé^¿bå\u0006õ*ïÎí\u0092û¶åZâ~ä\u0002£&íÊ îí²áVõzç\u001e²\"þÆõêâ\u008eíRþvû\u001aø>§Âþæ¶\u008aý®\u0007r\u0013\u0016\u0005:^Þ\u0016â\u0011\u0086\u0019ª\u001aN\u0007\u0012\t6DÚ'þ9\u0082$¦&JGn\u00062\u0016Ö\u0006ú\u0006\u009e\u0017¢[F\u001dj\u0014\u000e\rÒ\fö\u001d\u009a\u001a¾\u001fBUf\u000b\n\f.$ò4\u00960º7^jb.\u0006%*2Î=\u0092.¶+Z(~d\u0002\"&&Ê-î3²/V\u001bz3\u001ez\"qÆ+ês\u008ewRvvu\u001as>>Â:æ,\u008a8®\brJ\u0016A:QÞJâL\u0086DªoNO\u0012B6IÚ\u0010þ\u0017\u0082\u0016¦\nJhnr2hÖwúy\u009e{¢pF{jt\u000ezÒ\u001dö\u0015\u009aF¾NBYf{\nU.oòd\u0096oº-^yb`\u0006l*jÎ}\u0092}¶oZ7~(\u0002a&{Ê$îb²uVyzy\u001e0\"nÆ9êl\u008ecR|v}\u001ai>yÂsæ0\u008a|¯\u0094s\u0095\u0017Í;\u009eß\u009fã\u009e\u0087Û«\u0096O\u0087\u0013\u00817\u0088Û\u0082ÿ\u009d\u0083Å§\u0089K\u008do\u00923²×\u0082û\u0090\u009f\u009c£\u0087G¼k\u0098\u000f\u008dÓ\u008b÷\u0099\u009b\u0093¿\u009fC\u0089gÐ\u000bÛ/«ó¢\u0097·»¶_£c¤\u0007¥+ãÏâ\u0093»·®[ \u007f¦\u0003â'óË¿ï·³¥Wô{¼\u001f´#¡Ç±ë¼\u008f»S¬wá\u001b¹?µÃ¸ç\u00ad\u008b´¯ÃsÉ\u0017Ð;\u008bßÅãÆ\u0087Ô«äOÂ\u0013Ê7ÁÛÈÿÄ\u0083ß§ÛKëoÏ3ã×ÕûÒ\u009fü£ÒGÝkÔ\u000f\u0096Ó\u009d÷Õ\u009bû¿ÈCÚgÕ\u000bÜ/¤ó®\u0097¿»ã_ícñ\u0007¨+÷Ïï\u0093ý·¬[ä\u007f·\u0003»'³Ëàïª³þWò{ç\u001fó#þÇõëâ\u008f°Sówù\u001bó?ýÃïçð\u008b¢¯\u000fsL\u0017O;Lß\u0019ã\u0017\u0087\u0012«\u0018O\u0015\u0013\u00067\nÛ\u001fÿ\u000b\u0083\u0006§\rK\u001ao-3\u001e×)û[\u009f\u0011£\u001cG\u001ek\u0005\u000f\u001bÓ\u0011÷\b\u009b*¿\u0013C\u0015g\u001c\u000b\u0016/1ói\u0097%»!_&c\u0006\u00076+$Ï \u0093;·\u0000[$\u007f9\u0003?'-Ë'ï3³%W|{w\u001f?#6Ç#ë\"\u008f?S8w9\u001b\u007f?vÃ/ç:\u008b4¯Js\u000e\u0017Y;FßCãW\u0087C«IO\u0006\u0013J7^Û_ÿ\u0003\u0083P§UKTo_3Q×\u001cûA\u009fK£CGUk^\u000fXÓ\u001f÷T\u009b\\¿TC_gT\u000b\\/Eók\u0097m»f_ic\"\u0007=+<Ï,\u0093z·b[i\u007fo\u0003m'aËgïs³sW6{<\u001fi#eÇqëc\u008f>S~wx\u001bP?uÃyçP\u008bx¨\u0088L\u0083\u0010\u00884\u0080Ø¡ü\u008f\u0080\u0089¤\u0082H\u0085lÒ0\u0084Ô\u008cø\u0084\u009c\u008f \u0084D\u008chµ\f\u009bÐ\u009dô\u0096\u0098\u0099¼È@\u0098d\u0090\b\u0090,\u009bð\u0090\u0094\u0098¸¹\\\u0097`\u0091\u0004\u009a(\u00adÌú\u0090¢´°X¬| \u0000´$¨È¡ì¡°äT£x«\u001c¦ \u00adÄàè\u00ad\u008c£P¦t¬\u0018©<ºÀ¶äù\u0088°¬¾p±\u0014¸8çÜæàå\u0084û¨ÇLÓ\u0010Ð4×ØËüÁ\u0080Õ¤ÕHÇlÀ0ÂÔîøÆ\u009cÂ ËDÂh\u0094\fËÐÈôÛ\u0098Ó¼Þ@Õd\u008c\b\u0083,\u0082ð\u009e\u0094Ê¸Ò\\Â`ì\u0004Ñ(ïÌô\u0090Å´áXÁ|ï\u0000é$âÈåì\u00ad°¥Töxþ\u001cé ËÄåèÿ\u008côPÿt½\u0018é<ðÀüäø\u0088ý¬ôpÉ\u0014ï8öÜ¡àº\u0084ñ¨\u0012L\u0013\u0010\u00144\u0016ØXüL\u0080O¤\u0016H\u0019l\u00180BÔ\nø\u0005\u009c\u0004 \u000fD\u0005h\u0013\fYÐ\u0017ô\u001a\u0098\u001f¼\\@\u0011d\u0015\b\r,Pð\f\u0094\u000f¸\u001f\\\u001d`\u001d\u0004\u000b(#Ì)\u0090'´ X1|l\u0000b$mÈ-ì#°'T>x8\u001c( rÄkè<\u008c$Pyt=\u00181<?À;äs\u0088#¬vp!\u0014 89Ü:à,\u0084:¨NL\u000f\u0010A4\fØYü^\u0080A¤EHcl@0NÔeøK\u009cE LDEhS\ftÐXô\\\u0098Q¼X@\u001edP\bN,OðP\u0094D¸\u0012\\O`P\u0004P(uÌ+\u0090e´wXe|v\u0000m$dÈ`ì{°\u007fT$xw\u001cv |Ä{èo\u008clPbtt\u0018`<3Àdäs\u0088S¬~pn\u0014v8\u007fÜoàJ\u0084|©\u0081M\u0082\u0011\u009c5ØÙÍý\u008e\u0081\u0081¥\u0093I\u0085m\u008a1\u0098Õ×ù±\u009dÄ¡µE²iÙ\rªÑ\u0090õ\u0090\u0099\u0086½\u0092A\u0099e\u009d\t\u008d-¤ñÃ\u0095 ¹\u0093]\u009faÅ\u0005¢)\u0098Í\u009b\u0091\u0098µ\u0099Yà}ä\u0001\u009d%êÉáí¨±÷U»y«\u001d¹!èÅ½é´\u008d\u0087Q¸u´\u0019«=\u0081Áµå¶\u0089»\u00ad§qá\u0015ò9²Ý¯á¬\u0085©©ÕM\u0098\u0011\u009e5þÙ\u008dýþ\u0081û¥\u008eIómß1ÀÕÌùÓ\u009dð¡\u0086EôiÑ\rØÑÛõÒ\u0099Þ½ÖAëe\u009f\tã-ÜñÓ\u0095Ð¹á]\u0094aå\u0005Ê)òÍè\u0091öµàYÙ}¬\u0001Ý%àÉþíÿ±ÿUÖy¥\u001dÖ!ìÅìéâ\u008döQýuù\u0019á=ÈÁ¯åÌ\u0089÷\u00adûq¡\u0015Æ9ÄÝÇáÄ\u0085Å©DM@\u001195NÙMý\u0004\u0081[¥\u0017I\u000fm\u001d1LÕ\u0019ù\b\u009d*¡\u0018E\u0019i?\r\u0013Ñ&õ\u0010\u0099\u0015½\u0016A\beL\tQ-$ñ \u0095!¹&]Ya_\u0005$)'Í7\u00914µ\fY&}\u0018\u0001\u001c%\u001dÉ\u0012ím±kU\u0010y\u0011\u001d\u0015!\u0014Å\u0015é\n\u008duQsu\b\u0019y=\bÁ\få\r\u0089\u0002\u00ad}q{\u0015\u00009\u0001Ý\u0005á\u0004\u0085\u0005©zM\u0005\u0011\u00035xÙ\týx\u0081|¥}Irm\r1\u000bÕpù\u0005\u009dL¡\u0013E_iW\rEÑ\u0014õA\u0099P½rATed\tL-Sñn\u0095X¹]]^a@\u0005\u0004))Íf\u0091`µpYp}o\u0001=%ZÉPíS±PUQy(\u001d,!UÅ\"é9\u008dpQ/uc\u0019s=aÁ0åe\u0089|\u00adRq}\u0015i9yÝsá}\u0085jªÛN\u0083\u0012\u008b6\u0086Ú\u0097þ\u008e\u0082\u0085¦\u008fJ\u009anÁ2\u008bÖ\u0088ú\u009e\u009e®¢\u0084F\u008cj\u009b\u000e\u0092Ò\u009aö\u0081\u009a\u0081¾±B\u0089f¥\n\u009f.\u0098ò²\u0096\u009cº\u0097^\u009ebÐ\u0006Û*®Î³\u0092©¶©Zà~ê\u0002\u009b&ñÊ\u0093îá²¥V£z¤\u001e®\"ºÆ\u0081ê\u0082\u008e\u009aR\u0098vû\u001a¿>²Â¤æ²\u008a¶®÷r¨\u0016¿:\u0097Þºâª\u0086²ªÃNÓ\u0012ö6ÀÚÅþÆ\u0082Ø¦\u0088J\u0095nÆ2ÊÖ\u0085ú\u008b\u009eß¢ÊFäj×\u000eÃÒ×öÝ\u009a×¾ÀB\u0099fÊ\nÊ.Ýòñ\u0096ÜºÎ^ØbÐ\u0006Ü*õÎº\u0092à¶êZá~ö\u0002í&äÊàîû²¢Vêzï\u001eÿ\"ÍÆåêó\u008eúRñvû\u001aæ>àÂÒæè\u008aÊ®þrû\u0016Ó:ûÞöâý\u0086±ªDN\u000f\u0012\u00106\bÚ\u000eþA\u0082I¦:J^n22BÖ\u0004ú\u0004\u009e\u0005¢\rF\u001bj>\u000e#Ò9ö9\u009a\\¾\u001eB\u0011f\u0005\n\u001d.\u0017òT\u0096\tº\u0018^+b\u0014\u0006\u0018*?Î\u0015\u0092!¶\"Z'~;\u0002i&<Ê'î)²dV9z(\u001e\u0006\")Æ=ê5\u008e?R1v&\u001a{>(Â$æ3\u008a\u0017®2r,\u0016\u0019:;Þ/â9\u0086dª]NA\u0012M6KÚCþO\u0082u¦SJBn\u00152XÖOúg\u009eJ¢\\FJj^\u000eRÒGön\u009a\u0002¾nBMfL\n[.SòO\u0096XºA^ObZ\u0006t*gÎs\u0092g¶mZg~p\u0002=&eÊaîl²yV`zo\u001ee\"|Æ'êq\u008erR`vP\u001a~>vÂ}æt\u008ap®kro\u0016_:cÞOây\u0086~«¨O\u0086\u0013\u00897\u0080ÛÊÿÁ\u0083\u0088§\u0095K\u0083o\u00833Î×Äû±\u009fÛ£µGÇk\u009f\u000f\u0099Ó\u009a÷\u0090\u009b\u0080¿»C¤g¼\u000b²/Ñó\u0091\u0097\u009c»\u008e_\u0098c\u0090\u0007Ñ+²Ï¥\u0093\u0085·µ[²\u007f\u008a\u0003¤'\u0093Ë«ï¨³©Wµ{ã\u001fð#¡Ç¯ëþ\u008f£S¶w\u0098\u001b³?§Ã³ç¹\u008b»¯¬sõ\u0017¦;®ß¹ã\u0091\u0087´«ÖOã\u0013Å7ÑÛÃÿ\u009e\u0083Û§ÀKÊoÙ3Å×Éû\u0090\u009fß£ÊGäk×\u000fÃÓ×÷Ý\u009b×¿ÀCëg\u0081\u000bã/\u0091óÏ\u0097Í»Ö_ÒcÌ\u0007\u0091+òÏå\u0093É·ä[ö\u007fà\u0003è'äËýïÔ³¼WÐ{Ñ\u001f»#ÕÇ ëÍ\u008f¤SÉw¹\u001bó?÷Ãæçø\u008bê¯¥s\u00ad\u0017à;çßþãô\u0087ê«\u0003O\u001c\u0013\u00107\u0007Û/ÿ\u0002\u0083\u0014§\u0002K\u0006o\n3\u001f×Pû\u000e\u009f\u0004£\u000bG\u001ck\u001b\u000f\u0012Ó\u001a÷\u0001\u009b\\¿\u0014C\u0015g\u0005\u000b;/\u0013ó\u0019\u0097\u0010»\u001f_\u0015c\f\u0007\n+\u0004Ï>\u0093\u0010·$[%\u007f\r\u0003!',Ë+ïg³nW%{>\u001f&#$Çkë\u007f\u008f\fSdw\b\u001b|?:Ã>ç?\u008b;¯-s\u0014\u0017\t;\u0017ß\u0017ãv\u00874«GOS\u0013G7MÛ\nÿW\u0083B§`KJoz3^×Aûx\u009fN£OGLkN\u000f\u001eÓ\u000f÷\\\u009bT¿\u001bCDgS\u000bs/^óH\u0097^»R_^cK\u0007\u0010+}Ïs\u0093f·L[o\u007fs\u0003D'`Ëzïn³1Wv{n\u001fn#{Ç}ëC\u008feSxw/\u001bv?vÃsç~\u008bz¯zsI\u0017O;SßXãw\u0087t¤\u0096H\u0088l\u008a0\u0080Ô\u008cø\u0097\u009cÈ \u0095D\u008ch¢\f\u008dÐ\u0099ô\u0089\u0098\u0083¼\u008d@\u009ad\u00ad\bÇ,©ðÛ\u0094\u0081¸\u0086\\\u0092`\u0082\u0004\u008a(\u008dÌ\u0095\u0090\u0093´\u009dXÓ|Î\u0000Ð$ïÈºì¹°¸T¿x¾\u001c£  Äºè¬\u008c¤Påt¯\u0018â<³À´ä«\u0088£¬¶p\u0086\u0014·8§Ü¥à¡\u0084\u009f¨»L\u0091\u0010²4¸Ø\u0091ü«\u0080ñ¤\u008fH\u009c\u0095îIþ-î\u0001éåôÙþ½ê\u0091êu¹)ö\rðáøÅý¹ñ\u00001Ü/¸2°{l\u007f\bu$vÀ|\u0000AÜe¸O\u0094lpf9\u0003å\u001f\u0081\u0003\u00ad\u001dI\u0006\u0000EÜO¸C\u0094ApHL@(BwÚ«ÆÏÛãÄ\u0007Ý\u00009Ü/¸:\u0094-p4\u00001Ü6¸,\u00943p*L5".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2169);
        f1803 = cArr;
    }

    f(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        loadWebViewJs(m1476((char) 44262, 2114, 0).intern(), m1476((char) 38302, 14, 2114).intern(), m1476((char) 0, 3, 2128).intern());
        addAdListener(new g(this));
        addAdListener(new b(this));
        addAdListener(new i(this));
        addAdListener(new j(this));
        addAdListener(new h(this));
        int i = f1802 + 71;
        f1805 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        int i = f1805 + 115;
        f1802 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                return m1476((char) 45082, 2, 8091).intern();
            default:
                return m1476((char) 45082, 5, 2131).intern();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        int i = f1802 + 103;
        f1805 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1476((char) 0, 5, 2136).intern();
        int i2 = f1802 + 15;
        f1805 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        String strIntern;
        int i = f1802 + 69;
        f1805 = i % 128;
        switch (i % 2 == 0 ? 'B' : '7') {
            case '7':
                strIntern = m1476((char) 14640, 5, 2141).intern();
                break;
            default:
                strIntern = m1476((char) 14640, 5, 23354).intern();
                break;
        }
        int i2 = f1805 + 101;
        f1802 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        int i = f1802 + 3;
        f1805 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1476((char) 0, 7, 2146).intern();
        int i2 = f1805 + 91;
        f1802 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                int i3 = 10 / 0;
            case 0:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        int i = f1802 + 11;
        f1805 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1476((char) 30697, 5, 2153).intern();
        int i2 = f1805 + 55;
        f1802 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        int i = f1802 + 25;
        f1805 = i % 128;
        switch (i % 2 == 0 ? ' ' : 'V') {
            case ' ':
                return m1476((char) 0, 5, 32633).intern();
            default:
                return m1476((char) 0, 5, 2158).intern();
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        String strIntern;
        int i = f1805 + 113;
        f1802 = i % 128;
        switch (i % 2 != 0 ? (char) 22 : 'B') {
            case 'B':
                strIntern = m1476((char) 0, 6, 2163).intern();
                break;
            default:
                strIntern = m1476((char) 0, 62, 25138).intern();
                break;
        }
        int i2 = f1805 + 27;
        f1802 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 71 / 0;
            default:
                return strIntern;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final String m1477() {
        int i = f1805 + 125;
        f1802 = i % 128;
        if (i % 2 != 0) {
        }
        String str = this.f1806;
        int i2 = f1805 + 43;
        f1802 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1478(String str) {
        int i = f1805 + 53;
        f1802 = i % 128;
        if (i % 2 != 0) {
        }
        switch (this.f1806 == null ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                int i2 = f1802 + 51;
                f1805 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                this.f1806 = str;
                int i3 = f1802 + 33;
                f1805 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                break;
        }
        int i4 = f1805 + 5;
        f1802 = i4 % 128;
        if (i4 % 2 != 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0013 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static String m1476(char c, int i, int i2) {
        char[] cArr = new char[i];
        int i3 = f1802 + 79;
        f1805 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        int i4 = 0;
        while (true) {
            switch (i4 < i ? (char) 0 : (char) 1) {
                case 0:
                    int i5 = f1802 + 125;
                    f1805 = i5 % 128;
                    switch (i5 % 2 == 0 ? '\"' : (char) 31) {
                        case 31:
                            cArr[i4] = (char) ((((long) f1803[i2 + i4]) ^ (((long) i4) * f1804)) ^ ((long) c));
                            i4++;
                            break;
                        default:
                            cArr[i4] = (char) ((((long) f1803[i2 << i4]) * (((long) i4) ^ f1804)) & ((long) c));
                            i4 += 58;
                            break;
                    }
                    break;
            }
            return new String(cArr);
        }
    }
}
