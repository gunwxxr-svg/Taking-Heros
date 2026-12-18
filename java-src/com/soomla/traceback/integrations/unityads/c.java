package com.soomla.traceback.integrations.unityads;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;
import com.unity3d.ads2.UnityAds;

/* JADX INFO: loaded from: classes2.dex */
class c extends SoomlaConnector {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int f2497;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static long f2498;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int f2499;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/unityads/c;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/unityads/c;-><clinit>()V");
            safedk_c_clinit_2c5be3546add58826c8325e8b54dc261();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/unityads/c;-><clinit>()V");
        }
    }

    static void safedk_c_clinit_2c5be3546add58826c8325e8b54dc261() {
        f2499 = 0;
        f2497 = 1;
        f2498 = -4423740211701102297L;
    }

    public c(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        loadWebViewJs(m1909("ᄼ㐥ꍔꢀꍏ鈵\udd60ﯳ䰐饚\u173f\u0b8c옪览㝝동ꄊ걵ꎖὤ\ue254使ྥⶑ뀷휯䬵ꐀ䖍䬣꒜촀땩퇐뽈漐綔ꅁꭎ\u0a0e缪ⴌ뮤ꖩ\uf537樑Ꟶ\udd0a\uebeb灂궂똽繄\udb92翷ĝ파䅐蕛༧\udd24\u07b3굠אָ\uabfe攵\ue1f5\ue98dૣᢄ줾\uf4e4뜼鏷㐟䈠娀\u0dbc\uf0ff쥾念혘Էﶪ㪆쟴鳿ੇ衘ꄅ諮帙￥얝㩧엄膑\udefa凎闒뭏栣檒\uf2f3난쒚\u0cd8ଋꘁ츹쮉鍀㬸\ue5c0퇘捆䟦\uf1bcﳵ㵤鱱ꈥ꿸\ued69爪饿睯븬堫\udef3䝍覔\uef3b颐䬦껉飭ኛ\uec2c볬ﭥ \ue8a4ᐼ嚘앋\ueae7\ue1af厞⺬헸樵\uf74f\uf605釋䞉圷䡢䫦嵩շᾇ弤豜覀᠇䭖ା悼ㇸ餆껋蜹蘽㮢쮏醍ﴸ圎荸ኆ쓢襝ᡅ䡨亰\ud936턍\ue449垃쐚鷌邥䢹벯\ueae4쌰ᙷᕑ࣌鋽ㄼ뚗\uf871ᅮ䨫㊥㩱ﬤ\uffde\uf395謚◭\uf1d6肯ꦥ竸摄隱귷狚鍐陴ꌌྤ먊ퟰ\uf166⏁뻶ᔨ紅㷤ὃ⧸唰뽏캸怋䙳訳㕨魦Ƴ좡\uf7ed\ue870ϳ\uf2df\udaeb\ua6fc쎆倆넊㧽\ud88a\uf7a4趟fʰ\uf1a1红\uf71fⵕᲗ䞢盥蹟虍镬쏘䄤ၝ\ude51᩶쳚ৗ퀲㲹蘿탂蚷\uf7ee샫\uec9c⚀艌ዌ暣욠찾혃ⱨϦ늸\ue624鷤덕讍駍㬤࣯勖諟Ｍꭰؒ躡檭䶒๙\u0a63㪜颀䳁\uf532왝澼䳥ᅳ⮾殐㾠ꫴ✈\ufdd0땻㷲츈㮦ĵ\u1fff䫹\uf603㫳ꝰ浥榕ᇔ\uf7a0\ue4b4ꔇ\ue61a徻绨댌䪄岠澈ꊁ\uf7f0䩥㭔翬鳙軰Ꟊ⡼둼ɔ匲붹\ue54f⪉車瓕\uedad蠂薍딳প缨\udab0괥뿰콴묋\udc01㑗櫞겋軰⻭苖땳↽䢝㾿\ue1a1嚱訔⧭툼唵韔ᯕ搵ﲩ톍檞뗱仩렠꽌\udf04ᖂ䆭ꂶ똣刧닳\ueb28\ueff0᬴ﵤ艕陒㋑깺煡쨃痲Ἑ픹鮥勲镩⢸㭏ᇌ厡\ua8db\ud84d쬭쌽䩒\uf597䗰噱琤쬫ɍ柿⫤톟熔鞿䊟蠱\uf454᳛챯㽢Ł埦ᠷᴅׇ괉謠ᖬ䢔堿딨죹ỉ珬듊셔ဋ흙\uf61f狼ﵐ\ue54a࣡䞿ᰛ息략\ue27a쳲⡵ゴ泦쀁攥ꌁﭐ㊮뇆匀쉑睔籋䑄듏뵊쑡安Ỿ綻ⶇᬦ肠恼\ue0f6\ue17d懶它씑\uf12c慄\uf19bᗐ\ueb5c国ꋠ쾀쏵皳뒮滈륲掞빢애踎\ue65d눵㭅ꨓ軹ȃ컼吥⟱挗벜\u16fcᘙ\ue759巧툒놗羭船ꕒ柧\ueab6뵽\u2e6f褟霤锤øﯧ癫\ue4d3ꨫ㴚藏潻鄦ꡦ脧썶됤溧ﻓꩽ숨쥎憕\uaa3d星铆豽ꊇ헇볼ᣜ吜㠍㊑ዬ\uf70b휮㝯뵎䁞끮\uda0c㝶舨\ude1f\udcee뼙늺㼥慤婄彡焂쫯Ö坝퍱ᆪ⑥ሸ꼿稝䍓\uee37\u09d2䦚\uf121䂋\uedca낎恮띙\u0c65ᇒ鉨ﳸ鞥\u0af8\uda92颇ත郬䚁㮬ื欭譕誐剮읛诈\udcb5≗맏ċ囦跼猄\ua956厸苾쟪⾰䉚떰䦧\ueabeХṍ菦잵낌㻢䲩\uddd1\ue8c9\u2da7쬺ਰఛ匩憑ሼ춫ळꁁ铂ｘ醙菙眔￡\ue495ϟ壓㎤Ⓓ꼐靵贳旤皮㏼ҳ亨굎얆碧䉭˵\u0085ힲ⻒\u058c릀\ud937䭬列\uf2cf䒁뚯\uf4cc굳⮊隫៌ࣥ\ue45aⅮ觯\ue04eꙡ탆㕟혒庘릜데\ueae4ʎ笤ĥ⦭巠硜ꥷ\ue146汩\uea15妔簄͖蓠墺\ue1d0逌\uf1b9螖墚䘃┳⏗㯦욪₲쎹铸諞ꀢ\ua97e㣤齢妑둺㻇㩃\u2061ሸ\uf792깼\ud874ѣ뒭良䚆\uf850錧⚍\uef8f蒺\uf006\ue523ⵍ䕐䜲챦㚞ⲫ踰ؼ쒹\ue486ᾧ㿃쒫챔⅀\uf036䥮渔⾳\ue46c薉텢䖴텬⁼곳갑禗굚銛챮蕾案ﳥ븆Ꮪ菌熶٭谖﮼\uda99㱽䔰˺枢⦎\udc41뮷ⶂ輛籰芩\uea55ꝝ뱌\udcb5ڮ\u2d72쳟씻ꑈ鲊䃼ꃑ㈫儡觻恜瓤덳팢붰澀贜\ue95b腿촱椢\ue70cﭮ\ue9d3쐉\ud9f9艙䷰鴓䨉⮾⩕⑳ᯫᱣ嬒＾\uf43d혈ⅽ갲쏔\ue6fd죱ᖙ┸\uf81a㧖苌꼻렡봻\ueec0\uf14a撟䞊⦲㱤졮鉝鮷ﱘ銿ぜ⇶ꡅ뢄洺未␂⊮䤯㢱熓\ueb29ｗ侄饵⎍럦턕ᔌ砤൝泬\uf43d䰯઼쬱\udd83\uf4ca莎ႇ툟\udc45䤏鎒饷ৱ㏹禋ᕟ\ue53a範ꞽ্\u20ce梗퓊슊塭皃좖䣌㎫⁓趮컈汎罀㟪\uf02d᧸䀃疛涀\ud922⸜ꩶ\uf28d\udc07莢꪿\udc44噭\u0b97\udc8c꺟ᐨ漑ś甘읒\uf48cꁨ\ue7e9㺾\ue6c5\ude0e蠴곅㕫꒐⏠隒뼅튟捀\udc82艭饉ꢃ蛦쮯༐禘斓ހᦫ뾥⇮꒮ꄽꐣ뾝\u0de3凷\uf15a\uea75ﰔ쁦정锒矞釠搥\ueee5떢鑃䧐撁儏⦿嬰ጧ괦丙裠ᚿ\u0be3뛻변㓮瞷\ue10c異Ἱ糷\udbee\uec82ꗇᩍ\udce7딾簎㉳ᆃ㐙\ue65fꙍ㚽鯆サ\uef70\uf7b8怫迴ᔔڳ뢡煷ꗁ⺗\u0ecf\uf4eb신톕셔\uec10Ҳ\u2437\u192c璑ﷄ팧覕\uf7c4௬\ud830붝㈮ଚ軥ꑻ淙\uec20\uf127ݠ㑎뷟\uf13c桝ҫ婽巯ю遯\ueeab\ued01앫\ue3fc圮\uf3d8ဿꁪﾜղ˹ꦈ\u0991覉\uf3c8囄泧왆甬幪鈔⮴肜糴▇뭛颒邲藊笕᪅铄\ue621磁贌\uf665ኧ⧣汀핲\uf8c5돬묦ﵼ鉂䵀\ue4af崦쿆\u001d쓊\u1afd꺂铽㸕몜菊ሎ臭\udbfbᮇ升ਃណࢇ濾\uf3ebꍱ\ufae1䔆Ѽ획哢ꑥ퓳ꌦ㤁寽什\udfdaṚ䓨ꊄ䬯浏\uda29틓㋣얥랼⣿䒰㫤⥽酒騪⎾⫑ᕱ痒渆雵㍔\udfa7ቆ뺓\uf6b0톆霵\udead깡┨㥺斤ꥊ熢巢ⰰ嶞렒䃑䷻츜\ue4e4孂ᑹꤏ脒賈\ue3bd㮓猍⬍杨얭\uf055\uec72ㇹԉḶ츱\ud8b6駩받뽵靂閿蜠씄\u086d찪В葤눂\ue451\udca3䳷␖䵗ഖ縒醙䓟ᒉ錡ⓗ羟舠㗸ឰ⥕㟣칶\ue590撞쬢鴛㮏検캟䋯煩죲ޔ\uaac3⚐℣犝쳉矘\uee05⣸춐⎏\uf505秊减기\u0cfaힲ鼽\udb33￭\ue08c떧儲㢖뾧凚빾ᦪ\u242dﻣ㬒ᑎ\udc3d\uef84鈃ᦽꓤ겏ﴌ뿅\uf0a9廗跻ꐟ⟾騂\uee61닱懤鹫癨뿣ꩋᣆ\uf12c\uf100碧ª乗羶宽獰쉘鍕鑡濚뤐䣢㤁よ详ࣾ맲嬮㗪黹䓃ᕟᏄ횿\udfc6䰰趵\ud882趾瀠魵Ԣ\ue3ef痿黺៸껶\ue92a蟪햙\ue312뙊때㏊밡펊༳씫Ṵꨮ\ue37b\uf46a᠍粅閙폳몌㇯礠Ϧ㷄휔\u0557䯼仕뾜ѹ\uf8d7ཿ펁懽\udc2eꏑ༥븑效\uf8d6刳폗哆蔿ꛀ藘藖\uf21f鰾ꀭ\ue2fd\ud7ad\uf22c６畗剈앟\uf7cf名䋠暰剁틚ᶄ\uf787뵁\uebad℗ㅓ⥀顊엺\ue85b颐ꖧ\u0a4e變줫㣟瞾уᒚ娈ᣀ뉂≜≤㓮㵴ൊ⁚砭슢Ⴓ岩濑碑첼煙ꡦ捃謷悩⊬\uaafd䅌䬋䡩\uec20듄蕹촡뻯၂⎚쭸셙薇즌韨\uee67醻ᄠꕸ㎛\uf2a7\uf7f3ꎥ抑銕㮚ⶩ먇⭸ꍭ愝ﳠ枩괏ᲆ짺箠젉웩鯝ޏᦼ쎟쇧蠘᮹昻곑\uf3bf稰Ǜ뱟䰄骎ﺿ텷쫫㻧낎ꪉ惄㢮嵐뼙ꎤ뀧浴ꐲ瘅뱬\udf35ᵝ䝋쾊\uf0f8\ud914\uee18\ueb50걶젨릏㚢获귉俸褺䝁僢\uf50aБꏅ咄\ude43밋궔\uf6da欤䑰룉κᡆ韣崈\u085c婼熤郆\u1aae피㿒ꁮ\ue373矌襘ᷓ麷\uf8e0脂坍蓊箤삛\uec40縍薲枡\udae8暪䏉ጣ骚灴呥处퉲Ņ뺕숽퍶▃拙朎\uf380⥼࣫䮸㒦攝퐧\u0cd9묘鿟\ue9c7㶼噣ꗎᴿ胐ら灧랷퓻ᆥ맘푷郒腦͞⼮턦탡岩\ue266뉃䋰愳㐽\udd70\uf132જ┷ퟻ\ue4be⬷묟\ud892\u0ad1뗞䃄깉㠜辛ᬀ핊줢蚻福鵕庇嬓갹ђ∪\ue687嚓\ue79f\ue0fe엄䎏篐\ue356瞫좏\ue8d8ꋶ\uf2ae阵禌떮॑✷캫\uee5d悭Ọ깻怏ꅘᘷ礰孫掟\udfbc憯ᧁ重抍\uf199碮\uf4a6\ue6b4♳栳\ud8b4⣹ꤴ똆擫ꠉ鶳툀☳㷪⦝ᖀ眆됢ǉ泬撡兢\uee1cࣳ깶縜酙噿ꆬ扤\ud87cᙥ矯ꮹ朡\ue370ճ\uefa0쌖鈬잒ꍢ곖穃潞⯎䃥\udfa0䓟絚䴢ꪤ\uf21d\uf115丵躉餍ꉺﺓ\uf503⹙阄엙ꔪ笽䨤迍섲蓓８\ue8eb\udc49찍\ueab3콹\ude28킻ᡂ䖃㚿歜ᡳ╍㮄㚪\ue770㳰䳦䒼㉰瓆䳌晰坸훩㖰惼ﶿ\uaaf7গ瘖쓻ᶋﭞ瀪獁鼫哣啋\uee86⢶㪔厊唬ꔨ쯜\uf502骸袷쓕૭ꤴ섶躰隨\uf639\u0012끮ᒼ謉磃䫿긓텐\ue073ꦽ匜\uf7d7蓶覰壾\uf282圐㡽䙢惁데\ueb1a欄捯\uf4b5꽚恠흫킑ꄣᒨბᘃ椄囷諆\ua63c쒇ﶄ\u0fdc㶂쯉\ue9a3运깻剨ݯ핺\ue88a鮁ဠ鉂䐁件씍僤ꚜ곱䝜굶江衃᧻铮\ue913\u31ec䥌怗퓞\uf616ࠑ쿑\udb4d\ue458ፄႶ舚⦓㴐髸㼔Ⱆ瘤ᇈᢸ몺孒ͪ㛖憊힐ᓦ瘣쑆냪삱韟酫푆뫡ぃ寏蚺⭰귇쇬쎷焌簖\udac8ꭄ뫅堒꼇\uea6b幈㠪녏믩⤧峦聊ⳙฦԕ깐\udd52\ua6fc\u3101캁哌\udda4ﱣ伳伔䱾䁏嘩㚰赃┱ᦻ檞趡烌鰡嫭뮪埮ݒ㪖庘ᯎ懳쀫\u0984\uf8ce\uda8f䔬⸼䃔㨴Ϙ戤ⴗ叿頜茆ꝕ\uf371♇⩏굮㗏ﯶ\udea3\ud8a1鹏錉涑煟奖龐彄뾫\uddf5炓惱Ɵ苋\uf33a칅ｹ圂Ģ\uebd9Ⲿ⺸힂ꔳ࣠둭〺푀죐\ueda3嚴\ue08f‛忶뜺﨡㦱䢓醦\ue1e6뉆髽꧓ꭏ⨤䮆秿ﹸ게豱尬潋蠴ȣ쫎桌㊊례癧٢롚쀲\ue54d䪧墣糰䵻鞹\uea0dऺ㚂㤗댰寯및⧝䐕쉋閎Ᵽ蜙齨請\udf6f࿙匇⢥缯粑ﶒ䨛腤濗볼濎䉢雡\udda5蝹鬰獇\ud83f偘斪荺इ\udcf0봍澤뱩\uabfb詯䘿ऍࢧ㓧ꘟ膚鯣ᄘꂨ炣ϭ\ue3b3㇢좟微衢甫Ӹꊯ閨ᄊ䯞륉ꪑ⚜爡㿴ᇴ㼪ૹ뽧ᛇ婲楩懍趍㻄\uf8e7㔌뼦쳺ﵝ絧鉲\ue31f\ue23d뉿憧鿖蠑ꏐ뚌\uf8a3䒠ꇫ싋ː閲싥脶䊮\uea7e\ue265븇髢꒚㈎⅘졔\uda06ᰭ\uf3d9粴疡织\uf20c\udf36鐉ⱸ쳭孆疤\udbbb\ufe1b㍛惭撔攺ᴃ韢짹蔐奞\u0fdfꚿ濟ऌ\ue86e砋쇬ꆴ機⩞욊눺菣\u09bb孔\ude9d⟺釔\u0ffb棫⋙䁗ꂢ齌虥돔푯ꕭ㿧にᣐ鏯츧㢈몀ㆳ┗刢醀츱➮]⹉ㄜ嚾ສ霑췻顜\ue91fꗻ㋤\uf25c\uebb4\u243d̋発ﰏ㲣딋岧鴙\udbd8채㭜磿礅牤净ꝇ漞醥兤\ue8e3佦⽙\ue2d4ႋ岳ܪ鿉\uedd4㘡姄鶞膵\ue974턠攸Ꞔ⍱瑛\ue45e䞗퉛ো蟃ᆨ䀼ᒇ꜓\udd6c샃꒼샋髚脄\ue2ba섎슻\ue546䂄ཨㇳꮛ裕\uf8efೡᢄ廰ቔ켇쑀䟩\udb36⁸ꃧ㮸樍큅㊥噡\ue8af剥ฮ둛ʛ㒓唀㉚ｴ\ue416㤱鱨炮医塗쬔Ȝ鬣锬㲘였캱\ue430\uf39e㬝\uf75e殑腓휨쥱\uf882릌퀽륮\uf7a2痿䂯ꫜ显㳆튶ာ熻Ꞽ뜖ѻ댖➬䊲叔硒抠츷컘\ud97e⏮ᐰꭉ愹豄ㅩ陰齽ễ\uf46d颹䦴釗吚擊䉜鱌훘ꖓ꡴\ue106\ueb65纙ₔ帼젷Ⴐ媓筪\uecc6ꝺ쥱䷮䋄슎夻㷀냵္\uf476褏ꚥ꽮랎댊ᴖ緯䉜緟\u0a29䀉릲㈛Ϻ\udf02撘䵧洗ୖ땽\uda8e\uf4ab\u05f5윀蹩랴鑁\uea87덼\ueb68ᔬ䦤㹢팽栩\ue838汳ᥙ\uedfbⲎ膲ਔ㢁쬹憝륝㷸馷膓억\ud85c껮\uec32ဌ㺤ƭ禀\ue8d5䙿萡ⵍ滭剹\ued64\uf786⓰鰪\ue078\uea0b恾䇣ῷᗔ\ued6e馻嗗룒騌轵\ue40e戏危멠\ud9f5ѿ쫷䪨삏\u0fdcꢿ哆靻훑ꏶ㻪抹䒿怣뫢삳\udc31⹆㼷孾鼍꾿桭蕱ᚪ㑹㹊䳈\ueaf5\ue12c\ue2e4啳낱횄ꬻ䷈\ue099ﵜ㤬\udcb9\ue70e廓郤쨛\ue4e1碖\uefb2錴\ue318\udb78鋬ᜑ潩ử䋔쑚\uf323郍ắ뽘竣ᗣ\u10cb\ue5ac䓐莪瓫䗜叶\udf4e뻨뜋뚼才情㞬\ue596㤣쎼\ue5d5䩿넧針\ue1f7駈\udf06\u2d99兌ࠍ⎨\uec1b䉔銛\ue0f9䙉魍\ue132뇯枷데鎼ീ횯ཆS촏屨杴윤䗬᫅䯰\ued29楉삯ꡚۈ\ueaae䓟ᖫ真䀶꽽䳲꿠횛●`刧먟䢔ꂋ噄砉\u0c11䥀➈慝쏥ﲦ盥⹗⇹뽋‖ꬁ欚⩺\uf23c売诼ᣭ焤︽\uf777㸇樓Ừ肃膭\uf404⧭̛᷊\ufdd7䮘\u1af3烂府摟ᦚ嗆Ẑ븾妍曽緮ꐇ罆舊ﴵ\ue138\ued99熶ᷘ㊳鯗㉂\uefd5⺒론瑱\ue570沒⋙斯䖚䷉⨈ﴽﾠ؇\ue8b7\u1ae5쩾숚\u20c3㤆\uf23bဌ姧㺦벊檻㋌잾鵽彽➸ﺚ뛔\u31eb젮Զ쮭伓㴑ꛍ뤩覸禲腇掋㙯\uf8f4鮇蓭畁䆘姼蜰\ue6bbⴝ\udfe1䣳䭤捀ⳕ⭳青⧃匰謏콎᷁퇶棁䤲猘斒烄ὼ᧼럗₴젍㱚\ue2f2䦻\ud96e슳废ッ㠓\ue27cപ\ue8e6尧됀\ud8a1떃ޞᬎ吧䗏嵮듏\uf291卑䣲瀆갊䑣뼡\uee69完Ѱ絲걱갽㣏ᆩ\uf53c뒡֠Ṡ唤슻欲澸펷Ⱉ\uf5f1傮㔲ᧀ\ue656ု▘갠鎬色螊ᝌ\ue3cb믪ﰓꑈਗ਼ǭ\uedc6⡙銎鯑ᓝރ㿔髥\uf09aࡷ\uf320ݐ萎蚙㔭ﶸ쵥ổꁲ擨⃕摦臶㞓鎷ꀊ勩\ud9c3\ue966婅䭿\uded8䕱ᰖ璢澷ɝ윯\ue498툳섨삐\uf1d0넆溒俖\u0b52\ue206\ufe1aȩ걔燶艄䶓\ueb11撁敕䯔\ue1b4ɠ\udc9c⇰ヷ邏ႍﱓ岺閟ꁭ➵墳㠃㏥齏ۚ\ueb84鵛ᷠ룷浼㫗\ue6a4検妣䝎㌎\ud870鼊ᚸ⁙鸃ൣ䒫첺섀臇谎\ue0bc㋂垦쎆뱨ⲻ钺溦잘\ud962㋏\u181eﳥᕜ킹嘕შ微햞㏾\ue709ῌᩳ\udebe쬉訪ຣꚌ\ud98eᗊ䪋械왁쇋\uec51ѷ\uebd8ᗘἠⷒ瓮厬獺爋䮄鷢䟖\udb99䤛涻쯵뵄\ue79e\ue4b0ᅫ줪ꮺ\u0383씷ɠ莏ԩ姃䗐៑旑ﾽ袨깫ٚ帗淾쒦Ꞽ\ud90b喷᜔⦿⇔쏚葢ㇵ铷쇘\ua48e伴ᬶ뷙丘䇁秮覥ʨ펭ﺠ뭻ꋿ峪븚\uf5ac牧\uea48쮱쀆鸫胥辤\uef11\uf0db놽Ϣ럤畑⌯\uf5b8乄∹尸錩津铺놭뒤얄㬕ꭓ規교씾㩳Ῠ犂ﵝ䵻\ue223Ḿ᧣覈憴\uf2a1괸躏䁇겭繓ﴐꉱ鐄完\ue9ab왎⠆螞ᐺ䣶莞槳彸벦枋偼䪎䤨卝闅돢끌鏈췪诙\uf241铳Ȧ彺䬙致\uebcf竪跿䴘ꋡ舾ྉ҈抃ಫ⺱\ue326回럠辰其톾㦘᪂貌\uf20d危㎕꙳跇\ue90a葁\uf740벴犴\udbc0鎏颗唖蘽烲뼉ݵ꼱荮䥁㡫䙧ⁱ䷏\ud80f굦剐媔\u2cf5슟匽⼭똓\udc43㻑摘鱱ᕥ\ud881䡸\u0893\uf3d3⼴䙄ꜚ蘤뽸ퟯ┐錴ফ䅪\udc3e怫Ἢ畦쒫楬⬟ಅꢿ詆\udb5f㟉▗ﯝ⊁璦籶╙␛ឧ\uf387㼲鏷킅࿕\udcb9䌳茵藺呲懄륊ॄ䓈퀽\ue13fဋ㶿뽭춈ﱴ崻삄㺼葕\ue438ᄆ啉𥉉ᘨ꩞㨞퍌㠂ⷾ\ue1ca\u181d᭮\uea58췫붃ퟤ졧뉻\udca2㫂\uf299ऽ沺㸊\u0b04칐䜄猣헧锛뿩\uf31d䵕䘂벫\uef0e㱝䦇✢鎌\ue316ꯆ\ue769菓咍\ue0a4灉夹䔂졑汉珼䌐ᒇꄹ䑮뺄\udd84园앉Ӕᇜﾬ쓬樑Õഋ学䘭ᑦ毸樸䲇᧳ᳩ라럞룅쭢믽胂Ლ쎍踅ᆖ쒭퀗引㴽䃞줮顜曘겑徯䒫㸝戏袴넦ﱖନ䒅\u173f\ue86e\uf873ꀲ闊ꗹ\ue27d鶴暝骉హ䙠걁\ue206뎷鸕긒㻜窎趗苆뤎\ue6a6्⒣ꜧ嶭毬䩦渻討㱊㠚牍㪆㇞趂⬝脄\uef2dלּ\ue812쌍껭\ue4c3\ud880쬞纹ഛ梪볌䁹앿惿顎ᝫ㷶ᾯᐘᝲ⤨暹\u2e7c廞뵁瘤䍫졩腡랙톟ᯇ《釂从ႍͼ輦튵戤餾䭱㑻죘\ue647禭분⺷ᅔ쓳䉗ꟽլ켟楜Ê뿇⛅츂鶹䱯陴\ude1a\u0a61絜ૄ릤\ufefe웕䬙흑\ufae2ꉅ燷覮њ겲\ue14d望ꆧ氰뿔蕵ᔕ蹈쉟\ue9ebꃮ艂\u1f46\udf88乗᠃\uf037轲\udd64\ue390ᰄ患ⰰď\uf1dd앀布봯\ud93dመ佴픾莄톢㵐蔀犵㫯葾\ueda6亱✡阏ᓉ뾿ẏ\ue955撚ﾯ䲳サ䥞畩臙쥴\ude57炃齨禀崋៤珯늧ʃ炚ㇿ㨥ŒӖ耘ե朡ﰢꑉꀟ忲衧\ufe53\ud886傜嘪磨ᓦﱇ꼯깕什哱\ue5a0㾉\ufaeb\ud8a2外儉䨭ﭫ읬⊳彅䢹䰼낄ⷍ샜喙姏굽㐶숤\uf136\b㒎因溋쇸伩쌘\ue192Έ챩韅듧䆱嵟紁絆\ude24⺾ㆎ阨숝닸䔣ᄏ讽ឨ≘\u1adfᠪ拖졊뀐ﰳ\ue775ᙗ\ue0ee馺뽁䁦\u0e6f譅\ue9e6擞냞\ude41䍠츛Ἕ䫕橸Ჩ\ud85e閠궣췑㱤죃\uf41e腓繓偛䚙爑䫊삪\ude19ᄩ䤟菱灝睅낟㱢ꫩ蔻뾍⊕囹ฮ잾", (char) 0, "㵦础튂篨", 0, "줧⛱랷슛").intern(), m1909("獑ई\udd88띬ぷᵝ뿮ᇨ珗칢䠫偍세釡␥횦樰", (char) 23121, "\ud9f1\ued75儑啚", 300774873, "줧⛱랷슛").intern(), m1909("䨂苨삃", (char) 55254, "㢈\ue214홂ח", 1122112568, "줧⛱랷슛").intern());
        addAdListener(new h(this));
        int i = f2499 + 125;
        f2497 = i % 128;
        if (i % 2 == 0) {
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        String strIntern;
        int i = f2497 + 95;
        f2499 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                strIntern = m1909("햬\uf148䀾វ쒾뉰侀岞", (char) 0, "ኤ\uf444쒅\ue704", 0, "줧⛱랷슛").intern();
                break;
            default:
                strIntern = m1909("햬\uf148䀾វ쒾뉰侀岞", (char) 0, "ኤ\uf444쒅\ue704", 0, "줧⛱랷슛").intern();
                break;
        }
        int i2 = f2499 + 49;
        f2497 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 4 : (char) 18) {
            case 4:
                int i3 = 31 / 0;
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        int i = f2497 + 107;
        f2499 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1909("企乫㒟笱㚽晢ఢ䵵䣁ᰏ莲᧮젉谦\udb04ⳟ", (char) 52802, "埍掙䈽鋎", 0, "줧⛱랷슛").intern();
        int i2 = f2497 + 49;
        f2499 = i2 % 128;
        switch (i2 % 2 != 0 ? '_' : 'S') {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 'S':
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        int i = f2499 + 3;
        f2497 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1909("捤\udc9d\uf262⭸\u2002", (char) 17450, "ꈤ녮⩾쥄", 2125557410, "줧⛱랷슛").intern();
        int i2 = f2497 + 55;
        f2499 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 60 / 0;
            case 1:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        int i = f2499 + 11;
        f2497 = i % 128;
        switch (i % 2 == 0 ? 'J' : (char) 7) {
            case 'J':
                int i2 = 27 / 0;
                break;
        }
        return UnityAds.getVersion();
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        String strIntern;
        int i = f2499 + 123;
        f2497 = i % 128;
        switch (i % 2 == 0 ? 'B' : '3') {
            case 'B':
                strIntern = m1909("㹚⍐塍䴼\uf72e", (char) 50973, "댤갸ᵄ滇", 1152137395, "줧⛱랷슛").intern();
                Object obj = null;
                super.hashCode();
                break;
            default:
                strIntern = m1909("㹚⍐塍䴼\uf72e", (char) 50973, "댤갸ᵄ滇", 1152137395, "줧⛱랷슛").intern();
                break;
        }
        int i2 = f2497 + 31;
        f2499 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        int i = f2497 + 21;
        f2499 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1909("嵏찼溾侈㗩", (char) 27389, "᜕氵\ufde1\ue36a", -513002217, "줧⛱랷슛").intern();
        int i2 = f2497 + 115;
        f2499 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        int i = f2497 + 35;
        f2499 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                String strIntern = m1909("瞄\uf351撀ᩅᇧ", (char) 29506, "飩夘䈚\ue973", 442046616, "줧⛱랷슛").intern();
                Object obj = null;
                super.hashCode();
                return strIntern;
            default:
                return m1909("瞄\uf351撀ᩅᇧ", (char) 29506, "飩夘䈚\ue973", 442046616, "줧⛱랷슛").intern();
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1909(String str, char c, String str2, int i, String str3) {
        char[] charArray;
        Object charArray2;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        if (str2 != null) {
            int i2 = f2497 + 109;
            f2499 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            charArray = str2.toCharArray();
            int i3 = f2497 + 19;
            f2499 = i3 % 128;
            if (i3 % 2 != 0) {
            }
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        switch (str != null ? (char) 0 : (char) 1) {
            case 0:
                charArray2 = str.toCharArray();
                break;
            default:
                charArray2 = str;
                break;
        }
        char[] cArr2 = (char[]) charArray2;
        char[] cArr3 = (char[]) cArr.clone();
        char[] cArr4 = (char[]) charArray3.clone();
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length = cArr2.length;
        char[] cArr5 = new char[length];
        int i4 = 0;
        while (true) {
            switch (i4 < length ? ']' : 'J') {
                case ']':
                    b.m1908(cArr3, cArr4, i4);
                    cArr5[i4] = (char) (((long) (cArr2[i4] ^ cArr3[(i4 + 3) % 4])) ^ f2498);
                    i4++;
                    break;
                default:
                    return new String(cArr5);
            }
        }
    }
}
