package com.soomla.traceback.integrations.vungle;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.IAgent;
import com.soomla.traceback.SoomlaConnector;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends SoomlaConnector {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f2614;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static char f2615;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f2616;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char f2617;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static char f2618;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static char f2619;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/d;-><clinit>()V");
            safedk_d_clinit_0937099f2c5a50dfeccec22baf5c3683();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/d;-><clinit>()V");
        }
    }

    static void safedk_d_clinit_0937099f2c5a50dfeccec22baf5c3683() {
        f2616 = 0;
        f2614 = 1;
        f2619 = (char) 55038;
        f2617 = (char) 3804;
        f2615 = (char) 959;
        f2618 = (char) 61928;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public abstract String mo1981();

    public d(Context context, IAgent iAgent) {
        super(context, iAgent);
    }

    @Override // com.soomla.traceback.IConnector
    public void initialize() {
        int i = f2614 + 41;
        f2616 = i % 128;
        if (i % 2 != 0) {
        }
        loadWebViewJs(m1980("⣩\u20fcᏨ\ue4dc\udb54矢帜䭈䆆敳賢峠岸뿨廡툢⬨濥뫒흎䀕푨⬨濥ꞎ蛦ᚁ秋㍈躶塰Ҋ뉠팈푐ި䝬袄匇批\ued89\uf6f4푐ި뜴\ue598\uf8da揩\ue509溞뚚訜偼斘蝿\ud8a6넊댐嵀Y뤅꾆춰ꗉ撧\uf8c6⇼蛖Ꮸ\ue4dc\udb54矢帜䭈✁㜸嵀Y㍩뱕⪛\u05ec炦暠ⳓ某뚚訜偼斘蝿\ud8a6༆毁잾ꄡ\uf4ec➁靲\ue215푐ި켈굹㗐\ue06d♷䔵殍迀뒮\uf1f8\uf678ꨱ霈쨮縴灇깬홲\udb54矢帜䭈\ue134鉉縴灇뛚ḋ⯫ퟮ\ued89\uf6f4褗뙠\uefb2턂❼\ued19熅癔ᚁ秋殍迀뒮\uf1f8\uf776辊ᚁ秋殍迀뒮\uf1f8\ud9e7劻它땈ᩌ呱\ue5ab妎꿧⢧嵀Y賢峠踩\u0a0eꞈ粸\uf156囩\u1af7ᶿ\udb54矢帜䭈떟䧮ᚁ秋殍迀뒮\uf1f8\uec52忳\uf67eǡ꼱峁잪턀⯫ퟮ\uf6b3ⵅ홨\udf79褗뙠\ud8ac䛿ﶛ\ue9b3獎碭㝻\uf288䜐랞嚔䬘ຽ\udd57嵀Y賢峠澓㑅읱葲倽⺑㑤\udfeb첦ꚹ룾\uf40d഼鼛䩉ᐇᚁ秋\ue062猃ᚁ秋\uea5b汝Ꮸ\ue4dc晘ᬋ꿧⢧\udc93倽澓㑅읱葲뫤\udf64㟸楚耎䯢뚚訜偼斘௯䚫舢㭫⯫ퟮ\uf6b3ⵅ홨\udf79褗뙠\ud8ac䛿\udc93倽슍䪫\udfa3䌥\uab17鍫퍮ۘ펁뢤\ue642\uf165闻猼뚚訜ꃅచ䆆敳\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋㭴ꠄ⯫ퟮ\uf6b3ⵅ홨\udf79褗뙠\ud8ac䛿룑쥎旇ਹ稨㵒齽呴\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋徐ꋳ縴灇뛚ḋ⯫ퟮ\ued89\uf6f4גּ溚獎碭츏⏏呭똞殍迀뒮\uf1f8犞鋉\ue0db\uf7e4\ue863\udbdc䉇\ueaac\uf8da揩뫒흎䀕푨⬨濥ꞎ蛦ᚁ秋徧ꁟ\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋ീ\u2fe3層\ue056徐ꋳ⯫ퟮ\uf6b3ⵅ홨\udf79霿㝶ᾉ燀﹑쐅躏\udd4f\ud858尋霈쨮縴灇龵䱕匇批\ued89\uf6f4푐ި뜴\ue598\uf8da揩弚黎㟸楚啠鞮=뚾\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋ീ\u2fe3層\ue056鑐拟❼\ued19熅癔\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋\ue642\uf165霈쨮縴灇ᡗ므惨鈰뫒흎䀕푨⬨濥ꞎ蛦ᚁ秋ਈి剩\uf83e㇅듍猢燼ࣸ瞡縴灇筌퇪筌퇪䆆敳⯫ퟮ\uf6b3ⵅ홨\udf79霿㝶ᾉ燀﹑쐅뷑랧熅癔\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋秘⮝ᰬⅎ㎥鲎✸궾ꏉ依튁㹖푐ި\ued0fݼⳓ某뚚訜偼斘蝿\ud8a6뢂\uf05b푬垱༆毁\uf278ပ嵀YИ\uebe4긞罳匇批\ued89\uf6f4푐ި뜴\ue598\uf8da揩Ĉ갶뚚訜偼斘蝿\ud8a6뢂\uf05b푬垱༆毁쐥ڞ導鋁㾯ｊ뤅꾆䜐랞ᅀ㥛匇批\ued89\uf6f4푐ި뜴\ue598\uf8da揩餫坌旇ਹ\uf300ﰕ倽⺑\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋徐ꋳ⯫ퟮ\uf6b3ⵅ홨\udf79霿㝶ᾉ燀ﺦ鮧읎볋獎碭즱孀⮦\ud9dc띥餋좭\uf145匇批\ued89\uf6f4푐ި뜴\ue598\uf8da揩✓跮⯫ퟮ잾ꄡИ\uebe4긞罳匇批\ued89\uf6f4푐ި뜴\ue598\uf8da揩獎碭ফ뢰繆㓕\ud808䪊\ue642\uf165躏\udd4f\udf72\uf1b6ደ兠猢燼稁쓿懱궥뾂㤗娵⡀倵䳚塰Ҋ\uf8da揩忽쮛\u1942㣯슍䪫\udfa3䌥\uab17鍫펁뢤홎鄖ደ兠猢燼圐맋塰Ҋ뉠팈㟸楚ൔᛁ舢㭫\u0ff5蕍䀕푨⬨濥ꞎ蛦ᚁ秋ീ\u2fe3層\ue056徐ꋳ휏錌Ꮸ\ue4dc晘ᬋ芟飅ꌴ\udc28넌熥븱엵횻뭦\ud858尋霈쨮縴灇耎䯢뚚訜偼斘蝿\ud8a6뢂\uf05b푬垱\uf511䆬靲\ue215푐ި켈굹㗐\ue06d♷䔵殍迀뒮\uf1f8秌䳐ꅡ䂷\ue0db\uf7e4\ue863\udbdc䉇\ueaac\uf8da揩뫒흎䀕푨⬨濥ꞎ蛦ᚁ秋徧ꁟ犡溿⮦\ud9dc읱葲䒟겠펁뢤⯫ퟮ\uf6b3ⵅ홨\udf79霿㝶ᾉ燀﹑쐅㝻\uf288䜐랞嚔䬘ຽ\udd57嵀Y賢峠澓㑅읱葲倽⺑㑤\udfeb첦ꚹ룾\uf40d഼鼛䩉ᐇᚁ秋\ue062猃ᚁ秋\uea5b汝Ꮸ\ue4dc晘ᬋ꿧⢧\udc93倽澓㑅읱葲뫤\udf64뤅꾆稨㵒ᚁ秋㟸楚ൔᛁ\u0ff5蕍筌퇪\ued89\uf6f4푐ި뜴\ue598\uf8da揩펁뢤휏錌Ꮸ\ue4dc晘ᬋ芟飅蔵꣡넌熥븱엵").intern(), m1980("穟ᦠ縴灇ᖦｿ푐ި┪러\u0d65ꘋ\udfa3䌥\uab17鍫").intern(), m1980("爷\ue49d鱇딞").intern());
        int i2 = f2614 + 19;
        f2616 = i2 % 128;
        switch (i2 % 2 != 0 ? '-' : '\b') {
            case '\b':
                break;
            default:
                int i3 = 48 / 0;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Switch 'out' block B:12:0x002a for B:15:0x002e already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1980(String str) {
        Object charArray;
        int i = f2616 + 61;
        f2614 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                if (str != null) {
                    charArray = str.toCharArray();
                } else {
                    charArray = str;
                }
                break;
            default:
                int i2 = 7 / 0;
                switch (str != null ? (char) 19 : (char) 26) {
                    case 26:
                        charArray = str;
                        break;
                    default:
                        charArray = str.toCharArray();
                        break;
                }
                break;
        }
        char[] cArr = (char[]) charArray;
        char[] cArr2 = new char[cArr.length];
        char[] cArr3 = new char[2];
        int i3 = 0;
        while (true) {
            switch (i3 < cArr.length ? (char) 7 : 'G') {
                case 'G':
                    break;
                default:
                    int i4 = f2616 + 53;
                    f2614 = i4 % 128;
                    if (i4 % 2 == 0) {
                        cArr3[1] = cArr[i3];
                        cArr3[0] = cArr[i3 >> 0];
                        a.m1956(cArr3, f2617, f2619, f2615, f2618);
                        cArr2[i3] = cArr3[0];
                        cArr2[i3 >>> 0] = cArr3[0];
                        i3 += 28;
                    } else {
                        cArr3[0] = cArr[i3];
                        cArr3[1] = cArr[i3 + 1];
                        a.m1956(cArr3, f2617, f2619, f2615, f2618);
                        cArr2[i3] = cArr3[0];
                        cArr2[i3 + 1] = cArr3[1];
                        i3 += 2;
                    }
                    break;
            }
            return new String(cArr2, 1, (int) cArr2[0]);
        }
    }
}
