package com.soomla.traceback.integrations.unityads;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;
import com.unity3d.ads.UnityAds;

/* JADX INFO: loaded from: classes.dex */
final class j extends SoomlaConnector {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f2583;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char f2584;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static char f2585;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f2586;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static char f2587;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char f2588;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/j;-><clinit>()V");
            safedk_j_clinit_ab5547441e3c95b7b932afbff093b102();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/j;-><clinit>()V");
        }
    }

    public static String safedk_UnityAds_getVersion_dfe535ec5c4752907946f2207a3196bb() {
        Logger.d("UnityAds|SafeDK: Call> Lcom/unity3d/ads/UnityAds;->getVersion()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.unity3d.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.unity3d.ads", "Lcom/unity3d/ads/UnityAds;->getVersion()Ljava/lang/String;");
        String version = UnityAds.getVersion();
        startTimeStats.stopMeasure("Lcom/unity3d/ads/UnityAds;->getVersion()Ljava/lang/String;");
        return version;
    }

    static void safedk_j_clinit_ab5547441e3c95b7b932afbff093b102() {
        f2586 = 0;
        f2583 = 1;
        f2588 = (char) 30395;
        f2585 = (char) 31509;
        f2584 = (char) 44548;
        f2587 = (char) 21487;
    }

    public j(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public final void initialize() {
        loadWebViewJs(m1955("₪ۑ坍諢\ufe6e䳅ꌙ峣큲啫\ue50c悪㔇꒨헩已㩷棗ⱓﴺ䔡ꃪ흄ᓰ휥뼲誒璵\ua956ﶝꋣᗱ㸻ﾸ纫櫴≢뾍\u1249짆柦\uee82貂ò\u09baឌ짞뜋즀⩨\ue50c悪㔇꒨헩已㩷棗ⱓﴺ䔡ꃪ흄ᓰ휥뼲誒璵\ua956ﶝꋣᗱ붿K칌矸ퟩᲽ秉홚ଲ蜭楞䏹≢뾍ﭽ₅븟풳猧ꠦ\ufe6e䳅\ud8b9ሤⴚ恋䘦\udf9f\ua956ﶝ嬘㻛붿Kᢓ뮉씗廸則囚\udaa7ኣ尝彎ࡼ櫫솞杲齷琌뵊\u1257\uf2cc团\ue098퇮ウ곖ꥻ黱媵\ueaa4楞䏹≢뾍ﭽ₅\uf2d2榁䍦☬\u05f9⾸\ue3f4쎥䝣嵖ԭछ姝ໝ갤朇坍諢\ufe6e䳅ꌙ峣큲啫\uf1e5\ue644猧ꠦ\ufe6e䳅\ud8b9ሤⴚ恋䘦\udf9f\ua956ﶝ嬘㻛붿Kᢓ뮉舭▇墽膭尝彎鶣怅賰濥傝믏꒯ಱ씗廸則囚\udaa7ኣ䃳횧魒憮ȏ㝦ﶍ\u0e74ಫ䕛檵웳훣맰媵\ueaa4钷ꈚݙ韇斉予쎐낂苧掠㷄㥶\ue1b1漋\ue99d\uf199酃䝼几⏺\uf14b応歄芠觬\ueed3颥냇\udc11齩쪰\ue87c\udb1c蠴㮔漂짞뜋즀⩨鋘堊\uf806\uee6d\u1ad2䳯≢뾍ꋣᗱ◫㹒\uf634㏺逍\uee5f즀⩨ಎ咜颥냇\udc11齩쪰\ue87c䪯\uf3b1瘪䏌Ɽ켠즀⩨쑥녓컼돞갤朇ꛋ腋\uf806\uee6d\u1ad2䳯≢뾍㢋鷑\ue764鼤≮簢˳⯒갤朇飮Ⲻ씗廸秉홚澮㙺檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀쏐孎㸻ﾸ墽膭檀饚ꝸ焓尝彎ࡼ櫫䰊拵篴ᆮ焲轥㢋鷑欅亯㙒惌\udbe9哿거敩㸰幰娲鋆⁗盋檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀쏐孎㸻ﾸ墽膭檀饚ꝸ焓尝彎ࡼ櫫䰊拵篴ᆮ焲轥㜈ꀷ妌\udd7c\ud85f꣄Ӧ妯ꨣೢ\ue77eᨽ⎟깫\u09baឌᐵֱ檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀\ue224᧢㸻ﾸ墽膭ҰᲿ⎟깫\u09baឌ၍\ue3b7坍諢檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀᪕᳒ռ쏁᷂न柦\uee82鶣怅\udca4麻坍諢\ude31䃏\u05f9⾸鶣怅\udb99늏䮵\uebd3⏒傢\u09baឌ舭▇ꮫ氟씗廸秉홚帝뎬㔇꒨헩已㩷棗ⱓﴺ䔡ꃪ흄ᓰ휥뼲誒璵\ua956ﶝꐐꨚ\udb1c蠴ᓦ壼䮵\uebd3ꏨ｛誒璵\ua956ﶝ℆ᐄﵟ䄪䮵\uebd3ﰋ춟⊈쌕䓉㐮鶣怅䨅끳\uf806\uee6d韲ᒼ듼餗貂ò\ue382㌼䮵\uebd3娲鋆鍅첮\ue45a\uf779칌矸餲䝢䃳횧䓉㐮鶣怅\udb81ﭦ≢뾍㼬헠裐븎≷嵆ಎ咜쑥녓坍諢檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀᪕᳒ռ쏁᷂न柦\uee82鶣怅\udca4麻坍諢\ude31䃏\u05f9⾸鶣怅\udb99늏⎟깫즀⩨໑띒\u09baឌ舭▇ꮫ氟씗廸秉홚帝뎬㔇꒨헩已㩷棗ⱓﴺ䔡ꃪ흄ᓰ휥뼲誒璵\ua956ﶝꐐꨚ\udb1c蠴㮔漂짞뜋즀⩨ㄢ딵竂撎ᢓ뮉刃觲\ua956ﶝㄳ텝鄟⇑ⵇ䎶\ue1b1漋控ᶟ梹뉠\u2e6e呩嬘㻛띬迣ﯟ췍\uf5b7廵\ud9a3\uea3f竂撎ᢓ뮉刃觲\ua956ﶝㄳ텝躸Ꮸ玽㿹\uf29b\ueb43뺡\uf1ea\uf29b\ueb43┟ꀓ\uf5b7廵\ue8c1匨ꖶ＜\uf5b7廵ꥫႠ\u0ee8殈\uf5b7廵왙莾짺㻟檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀᪕᳒쳵芘࠶嶪\udc76圌糭홿㔘秜뱔㊰\ueebd怦韲ᒼ熤\uef67貂ò䦺䟀竂撎ᢓ뮉刃觲\ua956ﶝㄳ텝푫쵮\uf730\uf4c8껬\u0cd4\uf04d吂猪⯨\udb1c蠴㔇꒨聪갑瘪䏌岲眴\ueddc㡛仅ቪ뙦敜惲虃螈砠ᢓ뮉ﴪ熲ꕊꚬ\ue85e\ue096ࡼ櫫솞杲齷琌钇켓ᖌ莟聪갑瘪䏌\ue135櫦䮵\uebd3閤Ю≮簢늴둕뱔㊰\ueebd怦韲ᒼ熤\uef67䙹쌸誒璵\ua956ﶝ钇켓⯢︴猧ꠦ\ufe6e䳅\ud8b9ሤ䖋渼㐦啑쒢㒬푫쵮䃳횧ᒨ\u173f≢뾍\ue382㌼䮵\uebd3ꫛ闃깢\uf25a誒璵\ua956ﶝ己㙞㤛㯞ԭछ鼁\uf59b\uea28ૺ즀⩨\ue098퇮ꏨ｛誒璵\ua956ﶝ밻碀푫쵮裐븎≷嵆ಎ咜쑥녓坍諢昵妢\uf806\uee6d\u1ad2䳯≢뾍扦ׂ㺪\udd45㇜⋝嘊ꏠ㸻ﾸ둂銤\uf806\uee6d븟풳猧ꠦ\ufe6e䳅楋똀妌\udd7c齷琌妌\udd7c\ud85f꣄䧄벾\ua956ﶝ䮵\uebd3娲鋆⁗盋檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀쏐孎㸻ﾸ墽膭檀饚ꝸ焓尝彎ࡼ櫫䰊拵篴ᆮ焲轥㜈ꀷ妌\udd7c\ud85f꣄䧄벾\ua956ﶝ䮵\uebd3娲鋆扎\udf34쒣\udb9c\uf806\uee6d\u1ad2䳯≢뾍扦ׂ㺪\udd45ռ쏁嘊ꏠ㸻ﾸ\ueaec怟뒫뾧\uf14b応佭ܠ씗廸秉홚昵妢\uf806\uee6d\u1ad2䳯≢뾍扦ׂ㺪\udd45쳵芘轞ꇸ쒣\udb9c\uf806\uee6d\u1ad2䳯≢뾍扦ׂ㺪\udd45쳵芘\ue40d㼀쏐孎ᐵֱ檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀᪕᳒㇜⋝\ue40d㼀纫櫴檵웳ᇁ\ue349씗廸則囚\udaa7ኣ氍ഫ뾂웺檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀᪕᳒㇜⋝\ue40d㼀纫櫴檵웳ᇁ\ue349컿ᤔ➋\uf8cc絷\ue2d1ꕊꚬ℆ᐄꂺ鍫ꚁܩ\uf423卓粂ဳᧈ낎粂ဳ⁗盋纫櫴\ue5f0鋆\u0aca쀂\ue439\udd4c밻碀푫쵮≷嵆ಎ咜쑥녓坍諢昵妢\uf806\uee6d\u1ad2䳯≢뾍扦ׂ㺪\udd45㇜⋝嘊ꏠ㸻ﾸ둂銤\uf806\uee6d븟풳猧ꠦ\ufe6e䳅楋똀妌\udd7c齷琌妌\udd7c\ud85f꣄ؚ팗\ueebd怦\ue098퇮傝믏ꀛ忉⁗盋檀饚㎿硘ݙ韇齷琌ᖣ㱮\ue40d㼀쏐孎㸻ﾸ墽膭檀饚ꝸ焓尝彎ࡼ櫫䰊拵篴ᆮ焲轥㜈ꀷ妌\udd7c\ud85f꣄ؚ팗\ueebd怦\ue098퇮傝믏ꀛ忉扎\udf34쒣\udb9c\uf806\uee6d\u1ad2䳯≢뾍扦ׂ㺪\udd45ռ쏁嘊ꏠ㸻ﾸ癠痶䮵\uebd3㱆\ue4d8\ue283䉊밗࢞\ue382㌼䮵\uebd3娲鋆씗廸秉홚帝뎬㔇꒨헩已㩷棗ⱓﴺ䔡ꃪ흄ᓰ휥뼲誒璵\ua956ﶝꐐꨚ\udb1c蠴糭홿㔘秜뱔㊰\ueebd怦韲ᒼ熤\uef67貂ò昵妢\uf806\uee6d\u1ad2䳯≢뾍扦ׂ㺪\udd45쳵芘\ue40d㼀쏐孎푫쵮裐븎㞶ॱ\ue1b1漋控ᶟ\ue7f4㴨씗廸䃳횧⩷芨脮属틦촯ᶕ菼蔊鵘䂌\ueb48㢎윌䠩꣪ꥻ黱䍦☬ꥻ黱\uf423卓猧ꠦ\ufe6e䳅\ud8b9ሤ氬\ude4b\udc79秫⩷芨脮属\udaa7ኣ柦\uee82\uf6a1驂ݙ韇斉予쎐낂苧掠㷄㥶\ue1b1漋\ue99d\uf199猒ȵ\udc79秫\ue85e\ue096ࡼ櫫솞杲齷琌ꎟ锇钇켓猪⯨훇矕猧ꠦ\ufe6e䳅\ud8b9ሤⴚ恋䘦\udf9f\ua956ﶝ嬘㻛붿Kᢓ뮉礒䒒ݙ韇斉予쎐낂苧掠㷄㥶\ue1b1漋\ue99d\uf199꾢齱欅亯韲ᒼ\uef5a耇尝彎ࡼ櫫솞杲齷琌뵊\u1257\uf2cc团\ue098퇮ウ곖ꥻ黱\u181a鋎즀⩨栉㭪刃觲\ua956ﶝꐐꨚ灑ꄚ\ue64c㋮≢뾍\ue764鼤炋\uf2fb鳍❚ﴪ熲ꕊꚬ좡嘯尝彎轒륃\ue99d\uf199띬迣씗廸尝彎ࡼ櫫솞杲齷琌뵊\u1257\uf2cc团\ue098퇮ウ곖ꥻ黱ᄘ\udc56\ue64c㋮≢뾍\ue764鼤炋\uf2fb鳍❚ﴪ熲ꕊꚬ妌\udd7c蛼ฬ䁿諸\uf09eச猧ꠦ\ufe6e䳅\ud8b9ሤⴚ恋䘦\udf9f\ua956ﶝ嬘㻛붿Kᢓ뮉ꦉ⸑嘶흮옻ᾫ䮵\uebd3㯠槓푫쵮\uf85f뛝秉홚颲Ѷ柦\uee82쯆\uffd9꧱\ud9b0헩已歄芠誒璵䝣嵖ԭछ姝ໝᐵֱ楞䏹≢뾍ﭽ₅岸箢\ue1b1漋斖㲘䍦☬檵웳훣맰ᄘ\udc56탂쫉ꥻ黱쀦禒≢뾍씗廸楞䏹≢뾍ﭽ₅岸箢\ue1b1漋斖㲘䍦☬檵웳훣맰ᄘ\udc56탂쫉ꥻ黱쀦禒≢뾍鄟⇑痑蕚䍦☬䓉㐮\ue3f4쎥ຒ喌ԭछ姝ໝ\ue45a\uf779칌矸ừ烊秉홚颲Ѷ柦\uee82쯆\uffd9꧱\ud9b0헩已歄芠誒璵䝣嵖ԭछ姝ໝ씗廸飊죝틦촯則囚\udaa7ኣ\ue919呞队㘝嬘㻛\ufe6e䳅쑥녓谧ᥢ楞䏹≢뾍ﭽ₅岸箢\ue1b1漋斖㲘䍦☬檵웳훣맰猪⯨၍\ue3b7坍諢楞䏹≢뾍ﭽ₅岸箢\ue1b1漋斖㲘䍦☬檵웳훣맰鸿符\ue919呞队㘝嬘㻛\ufe6e䳅嘊ꏠ㸻ﾸ楞䏹≢뾍ﭽ₅\uf2d2榁䍦☬\u05f9⾸\ue3f4쎥䝣嵖ԭछ姝ໝ씗廸楞䏹≢뾍ﭽ₅岸箢\ue1b1漋斖㲘䍦☬檵웳훣맰鸿符\ue919呞队㘝嬘㻛\ufe6e䳅嘊ꏠ䃳횧魒憮ȏ㝦ﶍ\u0e74ಫ䕛檵웳훣맰ퟩᲽ裐븎≷嵆ಎ咜짞뜋즀⩨천憉檵웳훣맰從Ｕ\ud997朗≢뾍่엨娽뤷ಎ咜䪯\uf3b1瘪䏌Ɽ켠즀⩨ㄢ딵脮属ꌙ峣밗࢞\ufdd1駐柦\uee82쉊ӣ柦\uee82쯆\uffd9績낙၍\ue3b7坍諢楞䏹≢뾍ﭽ₅礒䒒⋽ꒂ\ueeac㽗궽◇脮属ꌙ峣밗࢞\uef5a耇\ue919呞队㘝嬘㻛\ufe6e䳅\ue9c6쿖\uf760惌瘪䏌Ɽ켠즀⩨쉊ӣ柦\uee82쯆\uffd9퍥\udb57脮属\udfa4ያ柦\uee82쉊ӣ柦\uee82쯆\uffd9ꉼ慞\ue919呞队㘝嬘㻛\ufe6e䳅࠶嶪၍\ue3b7坍諢楞䏹≢뾍ﭽ₅젿承脮属ꌙ峣밗࢞六瓊䑉쬤柦\uee82쯆\uffd9퍥\udb57脮属嶞ભ㸻ﾸ똡쾓柦\uee82쯆\uffd9꧱\ud9b0᩷Ḷƨ끖ﶍ\u0e74샗訶檵웳훣맰猪⯨ᴸᇾ柦\uee82쯆\uffd9ꉼ慞\ue919呞队㘝嬘㻛\ufe6e䳅\ue40d㼀楞䏹≢뾍ﭽ₅\ud97d\uee20队㘝嘊ꏠ䃳횧魒憮ȏ㝦ﶍ\u0e74ಫ䕛檵웳훣맰ڃ\uee4a䝣嵖ԭछ姝ໝ짶땵尝彎ᤑꩅ\ue941栕\ue77eᨽ巨\ud990\uf4a9ꀭ兏礑裐븎曋帑坍諢䝣嵖ԭछ姝ໝ짶땵尝彎협\udb30㼄\udded\uf4a9ꀭ兏礑裐븎裐븎則囚\udaa7ኣ䃳횧ᚬ똅\ud8b9ሤ悝壦㲢ﮱ竂撎陳\ue252ᤑꩅ几⏺\uf14b応歄芠觬\ueed3䦺䟀竂撎ᢓ뮉刃觲\ua956ﶝㄳ텝씗廸䃳횧ᒨ\u173f≢뾍\ue382㌼䮵\uebd3ꫛ闃깢\uf25a誒璵\ua956ﶝ己㙞㬙죓뱔㊰\ueebd怦韲ᒼ熤\uef67貂ò\ue382㌼䮵\uebd3娲鋆ᴁ밺竂撎ᢓ뮉刃觲\ua956ﶝㄳ텝堯Ԏ竂撎ᢓ뮉刃觲\ua956ﶝㄳ텝鍅첮\uf85f뛝几⏺\uf14b応歄芠觬\ueed3\ue50c悪ⵇ䎶\ue1b1漋控ᶟ梹뉠\u2e6e呩嬘㻛띬迣┨\udd6b\u2e6e呩嬘㻛䘸\uf0e9⎟깫檵웳≮簢씗廸則囚\udaa7ኣ\u1ad2䳯껬\u0cd4ﬧᓈ┨\udd6b\u2e6e呩嬘㻛꾢齱依檵䷞ﭫዒ厈\ue941栕柦\uee82\udf8dይ갤朇坍諢\u1ad2䳯껬\u0cd4唁媓ꕥ쩔듼餗氍ഫ谧ᥢ\u1ad2䳯껬\u0cd4滱抈\ue224᧢ⴈ퍞듼餗氍ഫ谧ᥢ⬇\uec8e鳍❚\uf86a\ue0c5즀⩨\ue50c悪⏃ꪀ듼餗탅䦭杖\ue4ea暻쀋螈砠่엨尝彎轒륃\ue99d\uf199띬迣㶣\uf52a\ufde3骨짞뜋즀⩨\ue50c悪鴛죣\uf2cc团⎟깫娽뤷溫醑쌊楼依檵㩮⼁\uee39阍ᚨȻ䔈晶ꚧ\udce0ⓒ⟡롧\ua7ce᷂न┟ꀓ\uf599\ue365⋔孢⻡첑잌ጱ틆襁\ue283䉊鳍❚ꤹ旦䫷녱\uf806\uee6d롧\ua7ce䫷녱絷\ue2d1ꕊꚬ롧\ua7ce\ue40d㼀ҡ◎厗뭜ꥫႠ淎埩᪇욠즀⩨\ue50c悪ⵇ䎶\ue1b1漋控ᶟ㸰幰ၳ嶯侚곑ꁸ뷄\ue1b1漋控ᶟ帝뎬鴛죣\uf2cc团⎟깫娽뤷溫醑쌊楼依檵潩盘秉홚帝뎬ⵇ䎶\ue1b1漋控ᶟ㸰幰씗廸\uf4a9ꀭ⨏小푡\uda34╷\ue198㸰幰䞴볦粂ဳ䛣ꀇⵇ䎶\ue1b1漋控ᶟ㸰幰㇜⋝륔녑컿ᤔ㔇꒨聪갑瘪䏌岲眴\ueddc㡛仅ቪ뙦敜惲虃螈砠ᢓ뮉ﴪ熲ꕊꚬ\ue85e\ue096ࡼ櫫솞杲齷琌钇켓ᖌ莟聪갑瘪䏌쟘咞柦\uee82閤Ю≮簢鋘堊絷\ue2d1ꕊꚬ쌭ᦥ\ue1e9ﾤ们\ue69d\uf806\uee6d롞翁즀⩨\uf367⌾✆퐣\udc79秫\ue85e\ue096ࡼ櫫솞杲齷琌\uf8c0ꖱ钇켓⬇\uec8e鳍❚潩盘\uf4a9ꀭ⨏小푡\uda34\uf1b1㜤\uf85f뛝則囚\udaa7ኣ姝ໝ壦ତ\u2450碄จ敗쁪穱\ue283䉊่엨尝彎轒륃\ue99d\uf199띬迣씗廸\ue941栕\udf3d֎則囚\udaa7ኣ焲轥\u05f9⾸ᤑꩅ楞䏹≢뾍ﭽ₅\uf2d2榁䍦☬\u05f9⾸\ue3f4쎥魥跜릶䑥聪갑䮵\uebd3譂塯ሸ刄猧ꠦ☼볿꽊䫽ꍮ넥┨\udd6b\uf8cbൗ꾢齱㼴글\ue1b1漋곃棈欅亯艓㵒흄ᓰ\uf4a9ꀭㄳ텝갤朇坍諢\ufe6e䳅ꌙ峣큲啫늴둕洽듷ԭछ舭▇墽膭尝彎鶣怅賰濥傝믏꒯ಱ씗廸\uf4a9ꀭ⨏小푡\uda34陨\u1aef洽듷ԭछ\ud977䲇洽듷ԭछꦉ⸑洽듷ࡼ櫫롴鱘ꦉ⸑洽듷\ueebd怦己㙞ᴕ偀뤷\ue1b9⎑毲\uf730\uf4c8䋒챡裐븎秉홚帝뎬겫丨鼁\uf59b직\ua9db줰ⷞ௯f턈讆㸻ﾸ纫櫴≢뾍\u1249짆柦\uee82貂ò\u09baឌ짞뜋즀⩨\ue50c悪ན雠竂撎\uec75ᑞ쌊楼依檵㩮⼁\uee39阍ᚨȻ䔈晶ꚧ\udce0ⓒ⟡롧\ua7ce\ud9a3\uea3f竂撎⟎禥\uf599\ue365删쉙\ue2e8䥄\ue764鼤ꤹ旦䫷녱\uf806\uee6d롧\ua7ce躄ｍ흄ᓰ\uf4a9ꀭ롧\ua7ce趧싆蛼ฬ扦ׂⓒ⟡鶣怅\ue283䉊\uea5cᡅ扦ׂᤰ结ԭछ쮜嫌ҡ◎玽㿹ʝ⩾ୄ멹則囚\udaa7ኣ䃳횧蕪籿껬\u0cd4齑ؼꋣᗱ줰ⷞ௯f篴ᆮ姝ໝ砒Ꜽ\ue764鼤刃觲\ua956ﶝ\udf6f॥ꁤⰽ\uea11䤯撤≙刃觲岲眴秉홚螈砠刃觲\u09baឌ㇜⋝᷂न\uf586ୢ큣㚓㷄㥶ꁸ뷄\ue1b1漋控ᶟ帝뎬ན雠竂撎\uec75ᑞ쌊楼依檵潩盘秉홚帝뎬ⵇ䎶\ue1b1漋控ᶟ㸰幰씗廸\uf4a9ꀭ⨏小푡\uda34\uf760惌柦\uee82娽뤷쌭ᦥ⡃\ue2e0䃳횧蕪籿껬\u0cd4齑ؼ扦ׂ쏐孎裐븎曋帑坍諢\ufe6e䳅ꌙ峣큲啫쉊ӣ柦\uee82쯆\uffd9꧱\ud9b0᩷Ḷƨ끖ﶍ\u0e74꧱\ud9b0꽊䫽氍ഫ\uf4a9ꀭ\ua956ﶝ\ud8b9ሤ\ue85e\ue096ࡼ櫫魥跜\uf730\uf4c8จ敗௯f羚峩魥跜裱ல\ue283䉊⬧㇠鱑ڥꍮ넥ꚁܩ蕪籿阿쎤侚곑舭▇墽膭尝彎鶣怅賰濥傝믏꒯ಱᐵֱ楞䏹≢뾍ﭽ₅\uf2d2榁䍦☬\u05f9⾸\ue3f4쎥魥跜릶䑥聪갑䮵\uebd3譂塯ሸ刄猧ꠦ☼볿꽊䫽ꍮ넥┨\udd6b\uf8cbൗ꾢齱㼴글\ue1b1漋곃棈\ue2ad䐧헩已↹ٓ劙\udf5d즀⩨\uf367⌾ᘱ緮㸻ﾸṦ骻씗廸\uf4a9ꀭ⨏小푡\uda34\ue50c悪⏃ꪀ듼餗탅䦭杖\ue4ea暻쀋螈砠颲Ѷ柦\uee82쯆\uffd9꧱\ud9b0᩷Ḷƨ끖ﶍ\u0e74꧱\ud9b0꽊䫽氍ഫ\uf4a9ꀭ\ua956ﶝ\ud8b9ሤ\ue85e\ue096ࡼ櫫魥跜\uf730\uf4c8จ敗௯f羚峩魥跜裱ல\ue283䉊⬧㇠鱑ڥꍮ넥ꚁܩ蕪籿阿쎤侚곑푫쵮㞶ॱ\ue1b1漋控ᶟ\ue7f4㴨씗廸䃳횧⩷芨脮属틦촯ᶕ菼蔊鵘䂌\ueb48㢎윌䠩꣪ꥻ黱䍦☬ꥻ黱\uf423卓猧ꠦ\ufe6e䳅\ud8b9ሤ氬\ude4b\udc79秫⩷芨脮属\udaa7ኣ姝ໝ\u2e6e呩柦\uee82\uf8d4갏䃳횧탅䦭⬧糂\ue1b1漋丑컲\udc79秫\ue85e\ue096ࡼ櫫솞杲齷琌롴鱘钇켓猪⯨ⴈ퍞듼餗氍ഫ鐳ꌜ裐븎\udc76圌\u2450碄จ敗쁪穱\ue283䉊됀侱듼餗ꋲ\ue25b탅䦭⬧糂\ue1b1漋\uf570ज푫쵮則囚\udaa7ኣ觬\ueed3ꋲ\ue25b뵊\u1257\uf2cc团Ỗ簊轒륃貂ò่엨尝彎轒륃\ue99d\uf199띬迣씗廸\ue941栕\udf3d֎則囚\udaa7ኣ䃳횧탅䦭⬧糂\ue1b1漋ᵧㅑ姝ໝ壦ତ\u2450碄จ敗쁪穱\ue283䉊㼬헠\udc76圌\u2450碄จ敗쁪穱\ue283䉊躸Ꮸ㯠槓ᇁ\ue349뒛ѽ傝믏㠛精쁪穱\ue098퇮す\ue0c4姝ໝ壦ତ馡妅埽㵝潩盘䃳횧탅䦭ザ⦁颟\uda5b\u218c擔䮵\uebd3檀饚鶣怅\udda9﨏揸押\uf806\uee6dҰᲿ傝믏\ua956ﶝ\u200e\ufae5\ueddc㡛ᛌㅓ⎟깫檵웳≮簢秉홚\uef5a耇䃳횧탅䦭⬧糂\ue1b1漋经璿\ue9c6쿖㞶ॱ\ue1b1漋控ᶟ\ue7f4㴨씗廸裐븎\uf361\ue5ad").intern(), m1955("睦衤즀⩨\uf7ac塁嬘㻛팷蓰尝彎ࡼ櫫镒̀齷琌").intern(), m1955("躲毆⡙䂏").intern());
        addAdListener(new f(this));
        int i = f2583 + 41;
        f2586 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorName() {
        int i = f2586 + 57;
        f2583 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1955("暭ᛍ猧ꠦ\ufe6e䳅焲轥裧\uebcf").intern();
        int i2 = f2586 + 19;
        f2583 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorDisplayName() {
        int i = f2586 + 91;
        f2583 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1955("ョꕚ猧ꠦ\ufe6e䳅\ud8b9ሤ裧\uebcf").intern();
        int i2 = f2583 + 73;
        f2586 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getConnectorVersion() {
        String strIntern;
        int i = f2583 + 53;
        f2586 = i % 128;
        switch (i % 2 != 0 ? '8' : 'W') {
            case 'W':
                strIntern = m1955("⍺䠋⡙䂏ஃ㩕").intern();
                break;
            default:
                strIntern = m1955("⍺䠋⡙䂏ஃ㩕").intern();
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f2583 + 45;
        f2586 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public final String getSdkVersion() {
        String strSafedk_UnityAds_getVersion_dfe535ec5c4752907946f2207a3196bb;
        int i = f2583 + 47;
        f2586 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : 'X') {
            case 'X':
                strSafedk_UnityAds_getVersion_dfe535ec5c4752907946f2207a3196bb = safedk_UnityAds_getVersion_dfe535ec5c4752907946f2207a3196bb();
                break;
            default:
                strSafedk_UnityAds_getVersion_dfe535ec5c4752907946f2207a3196bb = safedk_UnityAds_getVersion_dfe535ec5c4752907946f2207a3196bb();
                int i2 = 44 / 0;
                break;
        }
        int i3 = f2586 + 83;
        f2583 = i3 % 128;
        switch (i3 % 2 == 0 ? 'b' : (char) 18) {
            case 'b':
                Object obj = null;
                super.hashCode();
            default:
                return strSafedk_UnityAds_getVersion_dfe535ec5c4752907946f2207a3196bb;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinAgentVersion() {
        int i = f2586 + 75;
        f2583 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1955("ㅲ弍⡙䂏⡙䂏").intern();
        int i2 = f2586 + 53;
        f2583 = i2 % 128;
        switch (i2 % 2 == 0 ? '$' : ')') {
            case '$':
                Object obj = null;
                super.hashCode();
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMinSdkVersion() {
        int i = f2586 + 87;
        f2583 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1955("↹뾌⡙䂏⡙䂏").intern();
        int i2 = f2586 + 61;
        f2583 = i2 % 128;
        switch (i2 % 2 == 0 ? 'H' : '\r') {
            default:
                Object obj = null;
                super.hashCode();
            case '\r':
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public final String getMaxSdkVersion() {
        String strIntern;
        int i = f2583 + 51;
        f2586 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 0:
                strIntern = m1955("↹뾌潨㬞⡙䂏").intern();
                break;
            default:
                strIntern = m1955("↹뾌潨㬞⡙䂏").intern();
                Object obj = null;
                super.hashCode();
                break;
        }
        int i2 = f2586 + 15;
        f2583 = i2 % 128;
        switch (i2 % 2 == 0 ? 'K' : 'W') {
            default:
                int i3 = 4 / 0;
            case 'W':
                return strIntern;
        }
    }

    /* JADX WARN: Switch 'out' block B:11:0x002e for B:14:0x0033 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1955(String str) {
        char[] charArray;
        int i = f2583 + 1;
        f2586 = i % 128;
        if (i % 2 != 0) {
        }
        switch (str != null ? (char) 11 : '\"') {
            case '\"':
                charArray = str;
                break;
            default:
                charArray = str.toCharArray();
                break;
        }
        char[] cArr = charArray;
        char[] cArr2 = new char[cArr.length];
        char[] cArr3 = new char[2];
        int i2 = f2586 + 99;
        f2583 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        int i3 = 0;
        while (true) {
            switch (i3 < cArr.length ? (char) 25 : 'M') {
                case 'M':
                    break;
                default:
                    int i4 = f2586 + 101;
                    f2583 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    cArr3[0] = cArr[i3];
                    cArr3[1] = cArr[i3 + 1];
                    e.m1911(cArr3, f2585, f2588, f2584, f2587);
                    cArr2[i3] = cArr3[0];
                    cArr2[i3 + 1] = cArr3[1];
                    i3 += 2;
                    break;
            }
            return new String(cArr2, 1, (int) cArr2[0]);
        }
    }
}
