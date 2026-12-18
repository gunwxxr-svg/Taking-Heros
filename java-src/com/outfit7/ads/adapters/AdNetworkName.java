package com.outfit7.ads.adapters;

import com.adcolony.sdk.AdColonyAppOptions;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public enum AdNetworkName {
    NONE(""),
    S2S("s2s"),
    _360("360"),
    WOOBI("Woobi"),
    INNERACTIVE("Inneractive"),
    APPSFLYER("AppsFlyer"),
    DOMOB("Domob"),
    IRONSOURCE("Ironsource"),
    BEE7("Bee7"),
    INMOBI(BaseAdManager.AD_PROVIDER_INMOBI),
    APPLIFIER("Applifier"),
    POKKT("Pokkt"),
    THIRDPRESENCE("Thirdpresence"),
    SPONSORPAY("SponsorPay"),
    MYTARGET("MyTarget"),
    APPGRADE("Appgrade"),
    TAPJOY("Tapjoy"),
    ADX("Adx"),
    IQZONE("IQzone"),
    TAPSENSE("TapSense"),
    WAPSTART("WapStart"),
    LIFESTREET("LifeStreet"),
    MICROSOFT("Microsoft"),
    FACEBOOK("Facebook"),
    MDOTM("MdotM"),
    VSERV("Vserv"),
    MACHINEZONE("MachineZone"),
    NASMEDIA("Nasmedia"),
    LENOVO("Lenovo"),
    JINKEADX("JinkeAdx"),
    ADCOLONY("AdColony"),
    OPENX("OpenX"),
    SMARTSTREAM("SmartStream"),
    ZPLAY("Zplay"),
    MOPUB(AdColonyAppOptions.MOPUB),
    SEVENTYNINE("SeventyNine"),
    FYBER(AdColonyAppOptions.FYBER),
    UC("Uc"),
    ADMARVEL(AdColonyAppOptions.ADMARVEL),
    SPOTX("SpotX"),
    OUTFIT7("Outfit7"),
    ADWORDS("AdWords"),
    BAIDU("Baidu"),
    VUNGLE("Vungle"),
    SNW("SnW"),
    GIONE("Gione"),
    DUOKU("Duoku"),
    NEXAGE("Nexage"),
    NAZARA("Nazara"),
    NATIVEX("NativeX"),
    PUBNATIVE("PubNative"),
    MPOINT("MPoint"),
    WANDOUJIA("Wandoujia"),
    XIAOMI("Xiaomi"),
    CHARTBOOST("Chartboost"),
    JINKE("Jinke"),
    APPLIFT("AppLift"),
    REVMOB("RevMob"),
    AARKI("Aarki"),
    ADSYOLO("AdsYolo"),
    DELIADS("DeliAds"),
    APPONBOARD("AppOnboard"),
    MOBVISTA("Mobvista"),
    AERSERV("AerServ"),
    SUPERAWESOME("SuperAwesome"),
    MEZZOMEDIA("MezzoMedia"),
    SMAATO(Values.MEDIATION_AGENT),
    TODACELL("Todacell"),
    APPLOVIN("AppLovin"),
    DMG("Dmg"),
    SMADEX("Smadex"),
    IGAWORKS("Igaworks"),
    MOBFOX("MobFox"),
    HYPRMX("HyprMX"),
    TAPTICA("Taptica"),
    TREMOR("Tremor"),
    VIVO("Vivo"),
    OPPO("Oppo"),
    APPRECIATE("Appreciate"),
    LIVERAIL("LiveRail"),
    MANAGE("Manage"),
    IAD("iAd"),
    SUPERSONICADS(IronSourceConstants.IRONSOURCE_CONFIG_NAME),
    CHEETAH("Cheetah"),
    PML("Pml"),
    VDOPIA("Vdopia"),
    YUMI("Yumi"),
    LEADBOLT("Leadbolt"),
    MADHOUSE("Madhouse"),
    DISPLAYIO("DisplayIO"),
    LOOPME("LoopMe"),
    ADMOB(AdColonyAppOptions.ADMOB),
    LETV("Letv");

    private static final Map<String, AdNetworkName> lookup = new HashMap();
    private final String text;

    static {
        for (AdNetworkName d : values()) {
            lookup.put(d.toString(), d);
        }
    }

    AdNetworkName(String text) {
        this.text = text;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.text;
    }

    public static AdNetworkName get(String abbreviation) {
        return lookup.get(abbreviation);
    }
}
