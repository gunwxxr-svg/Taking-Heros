package com.soomla.traceback.integrations.inmobi;

import android.content.Context;
import com.inmobi.sdk.InMobiSdk;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i extends SoomlaConnector {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static long f2201;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f2202;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f2203;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private JSONObject f2204;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String f2205;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Advertising.AdType f2206;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private boolean f2207;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String f2208;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/inmobi/i;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/inmobi/i;-><clinit>()V");
            safedk_i_clinit_78fbba1ced223175cfc3e16dc437a73e();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/inmobi/i;-><clinit>()V");
        }
    }

    public static String safedk_InMobiSdk_getVersion_d408a0ed3ff8046838739e0f45cdd83b() {
        Logger.d("inMobi|SafeDK: Call> Lcom/inmobi/sdk/InMobiSdk;->getVersion()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/sdk/InMobiSdk;->getVersion()Ljava/lang/String;");
        String version = InMobiSdk.getVersion();
        startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;->getVersion()Ljava/lang/String;");
        return version;
    }

    static void safedk_i_clinit_78fbba1ced223175cfc3e16dc437a73e() {
        f2202 = 0;
        f2203 = 1;
        f2201 = 747140175746266864L;
    }

    public i(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        loadWebViewJs(m1710("癣õ驃ᖷ꼟㥫냋䨪얆徫\ue95a惓益疅\u0fff饜Ⴔꨆ\u244c뿚䤅삁娆푰濊綠炟ૢ葁ᾐꤘ⍬뫠㑃쾳夋팴櫕\ue431羬০荟᪫鐣⾒맶㍙쪸䑌\ude6e槃\ue33d窄\uf4e0蹶ᧆ鍴⪒꒷㹚즶䌂\udd7e哘\uee42禽\uf356赿Ӊ鸱⦁ꏱ㵁뒤一\ud9d9厽\ued4c撮️衹Ϙ鴯ᒏ꺤㡂돗䴡쒐廴\ue85a掲﴿睮\u0ef7顰Ꮽ굎✴뻖䠬쎚巬휇溴\uf817牣෴蝀ếꠕ≹뷓㜘캏壔툑淲\ue76f绗ࣷ艋ᶻ霏⅁룊㈨춈䜔텷棓\ue23d緞\uf7e3腞ᢨ鈍ⱿꟆㅞ좰䈄\udc41埔\ue11d磞\uf2bb谔߮鄀⢂ꋰ㱖랞䄆\udb75勁\uec35构\uf1ec譼ʑ鱿គꇨ㭝늁䰉왡凈\ueb25拹ﰏ癴ǖ鬴ኃ골♳놻䬀씵峳홇憿\ufb0e畳ೄ蘪ᆓ꯹╶벁㘎쇚寺핐沴\ue611灷ோ蕱ᲃ阔\u2060믟㔵척䛳큸殯\ue534罱\uf686聏᮰锔⽨ꛛち쮍䗡\udf02嚠\ue035箇\uf5fe轖ڸ逌⩙ꗌ㼕뛖䂳\uda2c喖\uef32暂\uf0ed詁֭鼂⤫ꂅ㨴떦众\ud95b僗\uea37斂\uffef褏±騎ᖜ꿸㥅낫䨟쐥忏\ue920悜\ufae3瑁࿕餧Ⴌꫳ①뾽䥊썻嫌퐠澜珞猵\u0ad1落ῖꧬ⍁몳㐂칢姴퍀檍\ue410繁ং荿\u1ad8钪⹛릢㌰쪍䓁\ude53榹\ue305絬\uf484踵ᦐ鏢\u2d77꓁㸰즔䏺\udd52咟\uee0e硗\uf390贍Ӯ鹔⡿ꏕ㴭뒇仆\ud847厦\ued1e撝ﻱ衃ο鵟\u177c껟㠫뎌䷸읇廝\ue831掋ﷀ睗ຜ顙ሺ궗❯뺶䠚쉤巜휏溔\uf8eb牕෪蜗ᅲ꣼≑붣㜒셲壄툰涽\ue7e0煱ࣲ良᷈鞺⅒뢰㈂챡䟉턾梮\ue21f籾\uf7c6脵ᢙ鋫ⱇꞡㅊ쬢䋕\udc45垶\ue124筿\uf2d3谤ަ釰⭌ꊢ㰛럚䇮\udb55劾\uec0a晩\uf1cb謣ː鳠ᙵꇇ㬾늖䳸왌写\ueb0c敕ﳖ癧Ƭ鬉ᕴ곛☩놃䯫씎岬홅恴ﯦ畗ಝ蘉ၬꯎ┶볏㚨쁾寿픜治\ue6d5災\u0bff蔶ί雉\u2028뮋㔓콵䛔퀱殴\ue5ee置\uf6a9耋ᩥ閍⼞꛷〽쩩䗌\udf2e嚖\ue0a7穃\uf5a3轰ڞ郳⩍ꖴ㼐쥦䂅\uda6a嗀\uefe3祴\uf0c0訿֕鿹⥓ꂘ㨏둔侀\ud96d傛\uea1b摕ￔ褼\u0088骾ᐖ꿨㥁낕䪺쑋徰\ue91a挷𢡊琠ྜ駣ፁ\uaad5␧뾬䧳썠嫽푞渻曆猯ઃ萝Ṧ\ua9dd⍹뫗㓺칒妦팘洭\ue4ff繁ি茞ᵝ铍⸥릐㏥쵎䒠\ude25榇\ue3aa絛\uf4af踇ᡶ鏋\u2d2cꒂ㻻졡䎎\udd2f咒\ueef0硅\uf3ab贐ܤ點⡕ꎧ㴢띰仑\ud83a厍\uedf0杜ﻣ蠈΄鷺\u1754꺮㠔뉯䷍읮廀\ue8f7扅ﷁ眜ຖ飯ቛ궳✂녦䣉숨嶋휞慳\uf8cd爴ඐ蟦ᅖꢓ∂뱓㟌섚墶툊汭\ue7cc焺࣎苣ᱟ鞆ℼ뢁㋽챉䞸턀歧\ue2c2籦\uf782脂᭺鋑Ⱈꞎㇸ쭗䊨\udc0d噥\ue1da筂\uf2fd谊ض醌⬥ꋐ㲯뙔䆩\udb03劁\uecf0晃\uf1a9講յ鳑ᘵꆄ㮭땺䳀옟冗\uebe8敚ﲰ瘃i鯈ᔫ겊☙끲䯎씵岏훧恕ﮒ甅དྷ蛏ရꮹ┋뽮㛍쀽寏헠潞\ue6f9瀽ஂ藼\u1f4e隹\u2003멦㗍콧䚏퀃橳\ue5c2缷\uf698胮ᩗ閵⽀륱ヒ쩏䖳\udf0d極\ue0dd稵\uf58d迨᥄郭⨤ꖑ㿄쥜䂬\uda13呣\uefc6礭\uf0a1諽ј鿚⤣ꂟ㫯둆侢\ud905卬\uea84搥ﾡ褼Ͷ髏ᐻ꾓㧢덆䪩쐈徾\ue9f2捛謁瑐\u0e72駇ጱꪀⓤ빊䧂쌘媞퓩湉里猘൲蓛ḵꦔ⌄뵴㓊칻妔폲浭\ue4a9縞ࡨ菢ᵕ钷⸚롹㎂촵䒌\udee6桏\ue3a1紦\uf4af軽ᡉ鎔ⴎꝷ㻃젻䎊\uddee坱\ueed0砖\uf39a跳݄麙⡜ꉼ㷌띂仳\ud818剼\uedcb朕ﺑ裌Ɇ鶿ᜋ꺃㣲뉖䶹윘儽\ue8d8戻\ufdd2矪ŀ飀ች궎⟺녌䣡숍尧ퟃ愣\uf8f0爞\u0c73蟍ᄴꢐ⋦뱖㞄섂孽틥氝\ue7ac焓\u0b7b芈ᰩ鞕⇀뭂㊻찷䞇퇾歚\ue2bd簄\uf62a臏ᬫ銞ⰿꙤ㇘쬉䊎\udcf0噒\ue1a0笚\uf57f賗ؙ醹⬒ꕮ㳕똯䆇\udbf5啥\ueca5昜\uf186诎Ց鲆ᙗꀨ㯟딩䲏웺做\uebc0攟ﲗ盨Z鮰ᔃ꽩⛈뀫䮊씙彲훎怵ﮏ痧ཕ蚅စꩼ◦뽮㚱쀦婃햜漰\ue685烉\u0a5f藕ἲ隂\u20fc멶㖬켫奫태樮\ue59c缗ॵ胔ᨿ閪⿲륂ザ쨙䑩\udfdd椚\ue0bf程\uf452运ᤵ邁⫵ꑌ㾬줳䂖\udaba呔\uefb9礋\uf36a諊Ь龘⧂ꍸ㫇됣俖\ud9f4匉\ueabe搛ﹾ觅̡骶ᐚ깯㧠댴䪒쓍幉\ue9be挈廒瓵๗馺ጙ굑Ⓝ븨䦍쏖崓퓟渱呂珐ൎ蒉ḍꡲ⏌봾㒉츓塶폝洦\ue49d绠ࡐ莤ᴂ霥\u2ef5렚㎭촍䝾\udefa栰\ue397緧\uf759軦ᡳ鎧ⷘꝵ㺐젬䉂\udd86圝\uee9e磮\uf271跐ܺ麚⣽ꉊ㶍뜉䅇\ud8c2剒\uedba杔\uf135袞Ț鶐៷ꅇ㢹뉎䶆쟦兖\ue8aa戍ﱩ矍ġ飉ኮ간⟘넦䢱싵届\ud7a4愖ﭡ狋మ螵ᄽꭷ⋔밹㟓솠孬튦氦\ue661燳ଢ଼苭᱈阿\u218c묦㋏쳴䙑톻欠\ue28c糣\uf64d膿ᬓ锤Ⳋ\ua62f㆙쬘䕼\udcd2嘪\ue1b0篶\uf551貱ٕ遐⮌ꕐ㲧똎䁴\udbde唐\uec8a曨\uf04e诮Ճ鳐ᛶꁙ㮵딝佤웈倔\ueb8b旻ｵ盰9鮗ᗨ꽚⚬뀑䨪얇彬횲怘喝痉༸蛂Ⴏꨄ▪뼞䥪샳婁햽漸勵烍ਡ薉΅ꥌ\u20c2먖㖀쿼奒킫橀\ue429羊य肇ᨂ鑵⿕뤶\u3098쫂䑂\udfa5椂\ue34e竚\uf446辡ᤗ鍵⪜ꑭ㿆짣䍃\udabe吱\uef91秺\uf35c誟Г鹭⧖ꌭ㪹듫乶\ud9dd匸\uea94撿︌觡̃鵱ᓜ긮㦼댑䴺쒗幼\ue987揭ﵕ璯ฬ馔Ꮥ굗⒰븐䡺쏆嵧퓄溩\uf848珘ദ蒒ớꡙ⎒봆㝧컍堵폍浞\ue737绞࠲莌ᷤ靧⺨렇㉽췼䝖\udea2栜\ue23e經\uf760躃ᣡ鉙ⶫ꜂㺟죾䉊\uddff坌\ue121磁\uf22c趘ߍ酾⣚ꈺ㷙랲䄃\ud8a3刂\uec7e柮\uf145袡Ȅ鱼្ꄫ㢲닪䱛잢儚\ue898拻ﱙ矸ő鬢ዄ갣➝뇈䭊싔尴힍懷תּ犑ఋ虴ᇃꬹ⊹발㙸솛孰틝泥\ue640熼ଯ蕫᳧陝↴묟㕋쳏䘯톓毤\ue549糭\uf67e臗᯿镞Ⲫ꘥に쯐䔤\udc81嘟\ue072篒\uf509貎۰遅⮷ꔍ㽸뛝䀓\udbf8啕\uef7d曘\uf034讧ש齞ᚢꀃ㮝뗴作욈倊\uea60旐Ｒ皙¯騼ᖑ꼱⚜냨䩺얺引\ue969情飯疁༆饸\u10ca\uaa38▒뿷䥏사娟퐭澾珞炿ਞ葪Ῥꤥ\u209f뫙㑄쿊夶탔檵\ue41e羸इ荱\u1ae7鐹⾇뤔㍺쫃䐻\udf89槩\ue34c窨\uf44b踠ᦍ鍕⪰ꐌ㹔짌䌨\uda81哩\uee5e禬\uf324誚ӹ鹗⦌ꌍ㵭듕中\ud999叺\ued78擑︤觘α鴂ᒤ긃㡽돼䴣쒳帖\ue87d揖ﴻ璏\u0ef0顳Ꮃ괝⒕뺱䠚쏻崛흺滖\uf815玄෪蝚ỗ\ua83b⎅뷷㜟컬塁퉡淌\ue738线ࠞ艴᷌霽⺑룳㉉춑䜏텿棣\ue25a綹\uf717脾ᢓ鉠ⶂ\ua7edㅟ좜䈴\udd87埾\ue140碸\uf230豱߉鄹⢉ꋽ㱦럜䄽\ud888劼\uec0d柦\uf100譯˙鱣ឰꄄ㭼닙䰱잱凬\ueb52抮ﱌ矝ƶ魐\u12bf갉♓뇇䬭슿峩홝懁לּ犗\u0cf5蘜ᇭꭆ╠볏㘹솃嬇핷泍\ue639燝ம蔇Ჯ阎⁺믇㕑첥䘉클每\ue52d糄\uf6a5耎ᮦ锼Ⲗ\ua6fdさ쮪䔢\udf6b囊\ue03a箁\uf515轧ۓ逽⯞ꖳ㼀뚬䀛\uda49嗏\uef52暿\uf035詯\u05c9鼴ᚌꃨ㩭떥伜욓僷\uea54斾：褣\u0088驥ᖃ꿾㥔냖䨠얐忿\ue95a悏塚瑼࿎餪ჳ꩘\u2435뿓䤮삨嫦푇澭卵獧૽葛᾽꤫⍲뫔㐣쾀姯퍉檒\ue47f翔ৰ荏᪉鐋\u2e60맟㌪쪌䐝\ude71榕\ue376竟\uf4ec蹌ᦡ鍋ⴠ\ua48d㹝즻䌷\udd69哗\uee24禊\uf3f3赋ҹ鸹⦜ꏸ㵺뒴丞\ud86c参\ued2d擉ﺢ蠳ϛ鴹ᒯ껮㡅뎱䴯읧廘\ue82a掠ﴔ睻\u0ecf頷ᎎ귪✅뻦䡏쎟巣흓溷\uf85e爳\u0d80蜪ẘ꣮≀뷴㜹캕壿퉙涤\ue706煢ࢋ艠᷍霝Ⅵ룝㈵춻䟹텐梢\ue218籣\uf7f1腟ᣴ鉕ⰾ\ua7cfㄫ좋䋯\udc09埢\ue173碄\uf2fe豔\u07ba鄩⭭ꋱ㰬랎䇙\udb7b勐\uec2f柙\uf1b2謃ʴ鰋ᙫꇔ㭦늺䰒왼凓\ueb7d拎ﲧ癘Ƥ鬝ኅ곀♘놉䬒앣峊혧憅ﮮ甃ಐ蘧ᆝ\uabfc╗벲㘐쁢寘픏沱\ue610災\u0bfb蔩\u1c8b零⁊뮦㔻콼䛴큇殤\ue51f罹\uf6e5耵ᮃ闧⽘ꚃ〻쮆䗬\udf5e嚰\ue004究\uf585车ۏ适⩶ꗑ㼰뚏䃫\uda47喷\uef2c祮\uf0d8詘ַ鼒⥗ꃈ㨴떆促\ud95f傩\uea01斆\uffd9襑¨騊ᑤ꿊㤢나䪯쐼徑\ue924悜\ufafb瑖ྱ餑፭\uaad9␊뾴䤂썾嫙퐸澶溺獊઼萁Ṫ꧑⍝몹㐕칹姄팁檑\ue4ef繃ৄ茟\u1a9f铪⹈릺㌌쵠䓚\ude69槂\ue353給\uf4d2踽ᦔ鏳ⵗ꒣㸛졈䏀\udd45咻\uee14硴\uf3df败ҁ黵⡩ꎬ㴼뒟仴\ud858县\ued14東ﺇ衤ω鷼\u1774껓㠾뎉䷩읅庱\ue82e扬\ufdcd眫ຢ頝ቷ귕✻뺱䣨쉒嶭휊溕\uf8f7牳ද蜙ᅱ꣖∉북㟸셚壔툺涒\ue7e8焟࣬艁ᱴ韌ℿ뢆㈈챰䞚텷棜\ue2f2籅\uf7b1脏᭏鋼ⱜꞴㅛ쬰䊝\udc31垄\ue1fe筎\uf28d谾ޚ釣⭟ꊳ㰔똡䆊\udb6b功\uecea晦\uf1f6謴ʔ鳭ᙄꆁ㬉땮䳮왑冡\ueb12敍ﳎ瘾Ɓ鯮ᕍ겹♌뇝䮶아岿혉恅ﯛ甶ಈ蛢။ꯢ┧벗㛫쁛害픐潮\ue6cf瀾௲蕟ἴ雊‹뮋㗍콗䚡퀎橠\ue5e5罕\uf6a3耓ᩲ闎⼓Ꚕユ쩜䖪\udf20嚁\ue0f1穞\uf5ad轃ᤨ邅⨹ꖈ㼄쥁䃓\uda2a喕\uefe5祇\uf095訚Ѥ鿞⥔ꂦ㨃둳俘\ud933僁\ueaaa搋\uffbf複\u009d髢ᑹ꾷㤛덳䫐쑥忆\ue9af捣\ufadb琹ྎ駙ፑꪦ␦빩䧙쌪嫳푘渵柳猩ઁ蓱Ṓꦍ⌃뵸㓼칙妷팚浺\ue4c4縶\u09c5莦ᴏ铃⸧릙㏫쵙䒏\ude0b桦\ue3dc紾\uf49c踔ᠶ鎛\u2d78\ua48e㻵졓䎶\udd06坾\ueedb硁\uf3f7赔ܹ黋⠯ꎖ㷢띍交\ud823厇\uedf3杋ﺞ蠞ɡ鷎ᜊ꺞㣺뉥䷛윹庪\ue8ef扅ﶰ眕Ŭ飈ሊ궤✐녶䣏숒嶈ퟷ慓\uf8af爃ඕ蟡ᄔꣵ≞뱪㟌섷墍틬汇\ue7c2焠\u0892苨ᱹ鞥ℕ뭯㋊착䞢턇歡\ue2dd簞\uf788臤ᭊ銳ⰦꙤ㇣쭇䊳\udc17噹\ue1cd筠\uf2c9貪ٞ醠⬣ꊑ㳰뙓䆮\udb14啦\uecd4昍\uf189诹ջ鳖ᘽꆭ㯱땍䲱옊偯\uebee敘ﲲ瘘~鯙ᔚ겔⛠끆䮿씢岘훧恃﮿甓ཥ蛑ၤꯅ▮뽚㛜쀧宝헼潗\ue6b2瀐\u0a62藘Ἁ隿\u2004멸㗕켳䚞탦橀\ue5ba缨९能ᩘ閵⼛륾ニ쨰䗄\udfa5椎\ue0ba稼\uf587追ᥜ邷⨒ꑰ㿂줸䂥\uda15呲\uefd2礩\uf094諰ь龠⤸ꍧ㫛둖侳\ud912卾\ueaf8搶ﾆ觨͝骀ᐆ꾁㧡덝䪵쐛平\ue986捫靖瓸\u0e63駖ጕꪌ⓯빋䦭쌈嵋퓇渡廉猑വ蓧Ṧꦔ⏡뵴㒬츜塣폳浖\ue4bd縱\u086d菨ᴪ钓⻯롟㏖촲䒕\udefc栔\ue3fd紑\uf761軃᠈鎁ⴟꝠ㻅젵䎑\uddec坆\ueeb4硋\uf220跂ݗ麡⠐ꉴ㷚뜲亨\ud8ee剙\uedb9杹ﺎ裵ɘ鶨\u171cꅪ㢍눭䷂쟵入\ue8d6戒ﶈ矯ŏ颱\u124e갫⟿넀䢝숸屔ퟺ慾\uf8b5狶ె螩ᄈꢒ⋲뱕㞲섵孱틯氪\ue78a燢ଌ芝ᱶ鞲⇨뭏㊯찑䘦퇛欩\ue29f簞\uf674臛ᬲ銐⳦ꘄㆭ쬙䔭\udcf9噝\ue1a2笜\uf56e賙أ醆⯭ꔉ㳢뙳䆽\udbf9啷\uecb2昂\uf06a讜պ鳎ᚣꁷ㮜딥䲝웫偏\ueba7攓｣盂^鯳ᔂ꽻⛻뀺䮖없彄횢怍ﮚ痁ཅ蚶ၕꨩ◘뼲㚛샵婔헄漴\ue68a炻\u0a53薠ἐꥤ\u20c2며㗿켨头킞樁\ue593翲ॾ胪ᩌ鑓⾫륯ヵ쩝䑀\udf88椘\ue0b8窫\uf40b辒\u1979郜⫃ꐙ㿹줼䌫\udac0呤\uef88礈\uf376諕ѱ龘⧰ꍁ㪰됅乮\ud9c0卅\ueafa搐ﹿ觉̅骏ᓣ깄㦩댁䪆쓦幺\ue9a2挪ﵠ瓃ฉ馋Ꮰ굵⒛빴䦑쏨嵒풮湇\uf821珰ൾ蒌Ṛ\ua87e⏔봳㒅컱塮펝洡\ue743纻ࠎ莱ᴝ霶⻌력㎓췩䝅\ude99栨\ue384緼\uf748躪᠐鉫ⶈ꜁㺽젾䉚\udd99圪\uee9c磲\uf250趣݁鄫⢍ꈕ㷾뜕䅺\ud8ca刢\ued8c柜\uf11b袐ɾ鶁៳ꅉ㢰눞䱡쟀兠\ue8cc抬ﰶ瞘Ű颦\u12c1갂⟤녏䬢슋屭ퟵ慜ﭥ狒స蟉ᇳꭎ⊤밉㞟쇤嬘튆氯\ue66f燐ପ芝\u1cff阇⇊묦㊒쳮䙈톲欍\ue526糞\uf625膁ᬖ镺ⳏꙵㆡ쯒䕔\udcb5嘅\ue078篤\uf568財ؐ遲⯛ꔭ㲒뚦䁴\udb9d唡\uec86書\uf04f让Վ齠ᛉꀧ㮊뗦併욛倫\ueb8b旬ｎ皱\u0013驃ᗩ꽭⛽뀇䩬엙弭횛惶臭疹༇蚟ჳꨙ▹뼑䥩샀娭햔濱樓烓ਡ薛ῳꤖ₤멍㑼쿞夯킕樁\ue464翖म胗᪠鑶⾇뤤㍃쫝䑵\udff7椮\ue36f竁\uf420较᧫鍍⪬ꐹ㾼짶䍶\udab1吃\uee6d禅\uf366諏е鹡⧄ꌶ㪎뒿久\ud9a0匜\ued7f擇﹟観͗鵹ᓑ긩㦀돭䴉쒹帝\ue99e掷ﴔ瓹ื顯Ꮹ괨⒈뻤䠪쎇嵴퓕滹\uf816玿ഗ蝭ở\ua83b⎣봚㜷컔堨펌淯\ue75b纽ࠞ艶ᷩ靃⺹렉㈾췕䜦\udeb5棯\ue25a緑\uf721躒\u18fc鉘ⷢ꜄ㅤ죄䈸\udd8b坊\ue17d磑\uf272趉߹酓⢣ꈆ㱪랏䅭\ud886刈\uec69柑\uf134袐ʦ鰗៰ꅲ㢆닸䱝잹儙\ueb6b拋ﰭ瞏Ƭ鬷ኒ갣➃뇭䭅슬尀혩懳\ufb1c犢ఇ虷ᇎꬪ⋏볼㙑솫嬟튃沲\ue60b燤\u0b5e蕪\u1ccc阡\u218d믭㕇쳟䘱톓殸\ue51b糦\uf617聿ᯙ锩Ⲁꘔ〵쯧䔈\udc8e図\ue04b箲\uf51e輣ۨ遅⮷ꔋ㽯뚑䀫\udb96嗚\uef4e暹\uf030讆׳齟ᚹꁁ㨾떛佫욙僡\uea76旐＾皒ð驄ᖠ꽅㤣냖䩄얱弤\ue97c惋慨疐\u0fe1饍Ⴏ꩓▮뿇䥇삨娒푵濗泌炑ૺ葎῀ꤦ⃖뫲㑍쾓夁퍰櫋\ue43f羴ख荲᫄鐨⾝맋㍈쪸䐯\ude6f槥\ue355竪\uf401蹴᧓錑⪃꓾㹍즽䌶\uda90哼\uee01禪\uf303赖ӂ鸽⦌ꌂ㵷듓丽\ud9d0叻\ued47撶\ufe1c衞Ϝ鵝ᓮ긃㡸돺䴥쒗廅\ue845接ﴌ璙ເ顊Ꮇ굖✨뻙䠺쎉巬흤滐\uf83e珑\u0df9蜖ẹꠑ≪뷮㜼캣堛퉥涒\ue77f纳࣌艩ᶄ霠ⅎ뢲㉡춪䜚텽棄\ue226綆\uf7e9腆\u18f9鈽ⶻꟶㅞ좶䉀\udc29垊\ue10e碜\uf203豻߅酺⢚ꋥ㱗랲䄀\udb62勈\uec12枴\uf11c謻ˊ鰸បꇢ㬈닡䱲잺凸\ueb74抳ﰝ癫Ɵ魽ዉ겢♴놝䬪").intern(), m1710("\u12bf搿可亿㱸⬥ۯ\uf5bb\ue37b\ude68췯뢫险蔬烠澨").intern(), m1710("쥓뾒\ue478ⴹ").intern());
        addAdListener(new h(this));
        addAdListener(new f(this));
        int i = f2203 + 21;
        f2202 = i % 128;
        if (i % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorName() {
        String strIntern;
        int i = f2202 + 75;
        f2203 = i % 128;
        switch (i % 2 == 0 ? '>' : '^') {
            case '>':
                strIntern = m1710("罹ৠ衬ࣶ譻\u0bcf詏").intern();
                int i2 = 7 / 0;
                break;
            default:
                strIntern = m1710("罹ৠ衬ࣶ譻\u0bcf詏").intern();
                break;
        }
        int i3 = f2202 + 111;
        f2203 = i3 % 128;
        switch (i3 % 2 == 0 ? 'N' : 'M') {
            case 'N':
                Object obj = null;
                super.hashCode();
            default:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorDisplayName() {
        String strIntern;
        int i = f2202 + 51;
        f2203 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                strIntern = m1710("\uea43鳺ꈘ존\udf93\ue5ddଋ").intern();
                Object obj = null;
                super.hashCode();
                break;
            default:
                strIntern = m1710("\uea43鳺ꈘ존\udf93\ue5ddଋ").intern();
                break;
        }
        int i2 = f2202 + 9;
        f2203 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strIntern;
    }

    @Override // com.soomla.traceback.IConnector
    public String getConnectorVersion() {
        int i = f2203 + 63;
        f2202 = i % 128;
        if (i % 2 != 0) {
        }
        String strIntern = m1710("\ue7c5鄇륔솏\ue9ca\uf01a").intern();
        int i2 = f2203 + 95;
        f2202 = i2 % 128;
        switch (i2 % 2 != 0 ? ']' : (char) 22) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 22:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getSdkVersion() {
        int i = f2203 + 13;
        f2202 = i % 128;
        switch (i % 2 != 0 ? '#' : 'H') {
            case '#':
                String strSafedk_InMobiSdk_getVersion_d408a0ed3ff8046838739e0f45cdd83b = safedk_InMobiSdk_getVersion_d408a0ed3ff8046838739e0f45cdd83b();
                Object obj = null;
                super.hashCode();
                return strSafedk_InMobiSdk_getVersion_d408a0ed3ff8046838739e0f45cdd83b;
            default:
                return safedk_InMobiSdk_getVersion_d408a0ed3ff8046838739e0f45cdd83b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.soomla.traceback.IConnector
    public String getMinAgentVersion() {
        String strIntern;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f2203 + 47;
        f2202 = i % 128;
        switch (i % 2 != 0 ? '\"' : '0') {
            case '\"':
                strIntern = m1710("ᧇ漄䕐㮕ᇂ\uf623").intern();
                int length = objArr.length;
                break;
            default:
                strIntern = m1710("ᧇ漄䕐㮕ᇂ\uf623").intern();
                break;
        }
        int i2 = f2202 + 89;
        f2203 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            default:
                super.hashCode();
            case 1:
                return strIntern;
        }
    }

    @Override // com.soomla.traceback.IConnector
    public String getMinSdkVersion() {
        int i = f2202 + 29;
        f2203 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                int i2 = 78 / 0;
                break;
        }
        return m1710("휿ꇸ\ud8a0\uf37d⨢䋻").intern();
    }

    @Override // com.soomla.traceback.IConnector
    public String getMaxSdkVersion() {
        int i = f2202 + 77;
        f2203 = i % 128;
        if (i % 2 == 0) {
        }
        String strIntern = m1710("믉촎Ō䖙駺\udc2c").intern();
        int i2 = f2203 + 7;
        f2202 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strIntern;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final boolean m1712() {
        int i = f2202 + 13;
        f2203 = i % 128;
        if (i % 2 == 0) {
        }
        boolean z = this.f2207;
        int i2 = f2203 + 63;
        f2202 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return z;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m1716(boolean z) {
        int i = f2202 + 29;
        f2203 = i % 128;
        if (i % 2 == 0) {
        }
        this.f2207 = z;
        int i2 = f2202 + 93;
        f2203 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final String m1715() {
        int i = f2203 + 81;
        f2202 = i % 128;
        if (i % 2 != 0) {
        }
        String str = this.f2205;
        int i2 = f2203 + 119;
        f2202 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    final void m1711(String str) {
        int i = f2203 + 47;
        f2202 = i % 128;
        if (i % 2 != 0) {
        }
        this.f2205 = str;
        int i2 = f2203 + 107;
        f2202 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final Advertising.AdType m1713() {
        int i = f2203 + 37;
        f2202 = i % 128;
        if (i % 2 != 0) {
        }
        Advertising.AdType adType = this.f2206;
        int i2 = f2203 + 83;
        f2202 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return adType;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m1714(Advertising.AdType adType) {
        int i = f2202 + 29;
        f2203 = i % 128;
        if (i % 2 == 0) {
        }
        this.f2206 = adType;
        int i2 = f2203 + 109;
        f2202 = i2 % 128;
        switch (i2 % 2 != 0 ? 'M' : ';') {
            case 'M':
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final JSONObject m1718() {
        int i = f2203 + 77;
        f2202 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i2 = 35 / 0;
                break;
        }
        return this.f2204;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void m1719(JSONObject jSONObject) {
        int i = f2202 + 29;
        f2203 = i % 128;
        if (i % 2 == 0) {
        }
        this.f2204 = jSONObject;
        int i2 = f2202 + 79;
        f2203 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    final String m1720() {
        int i = f2203 + 87;
        f2202 = i % 128;
        if (i % 2 != 0) {
        }
        String str = this.f2208;
        int i2 = f2203 + 111;
        f2202 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return str;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void m1717(String str) {
        int i = f2202 + 115;
        f2203 = i % 128;
        switch (i % 2 == 0 ? ']' : (char) 28) {
            case ']':
                this.f2208 = str;
                int i2 = 44 / 0;
                break;
            default:
                this.f2208 = str;
                break;
        }
        int i3 = f2202 + 93;
        f2203 = i3 % 128;
        if (i3 % 2 == 0) {
        }
    }

    /* JADX WARN: Switch 'out' block B:12:0x002b for B:15:0x002f already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1710(String str) {
        char[] charArray;
        int i = 1;
        switch (str != null ? (char) 0 : (char) 1) {
            case 1:
                charArray = str;
                break;
            default:
                int i2 = f2202 + 89;
                f2203 = i2 % 128;
                switch (i2 % 2 == 0 ? 'M' : '9') {
                    case '9':
                        charArray = str.toCharArray();
                        break;
                    default:
                        charArray = str.toCharArray();
                        int i3 = 85 / 0;
                        break;
                }
                break;
        }
        char[] cArr = charArray;
        char c = cArr[0];
        char[] cArr2 = new char[cArr.length - 1];
        while (true) {
            switch (i < cArr.length ? 'M' : 'K') {
                case 'M':
                    int i4 = f2202 + 35;
                    f2203 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    cArr2[i - 1] = (char) (((long) (cArr[i] ^ (i * c))) ^ f2201);
                    i++;
                    break;
            }
            return new String(cArr2);
        }
    }
}
