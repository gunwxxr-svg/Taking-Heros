package com.bee7.gamewall;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.bee7.sdk.common.util.SharedPreferencesHistoryHelper;
import com.bee7.sdk.publisher.FrequencyCappingConfiguration;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferDefaultIconListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Utils {
    private static final String TAG = null;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/Utils;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/Utils;-><clinit>()V");
            safedk_Utils_clinit_246553432d20b1795b5afbca89bf21e5();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/Utils;-><clinit>()V");
        }
    }

    static void safedk_Utils_clinit_246553432d20b1795b5afbca89bf21e5() {
        TAG = Utils.class.getName();
    }

    public static List<AppOffer> generateTestData(int numOfItems, final boolean installed) {
        List<AppOffer> testList = new ArrayList<>();
        for (int i = 0; i < numOfItems; i++) {
            final int finalI = i;
            AppOffer appOffer = new AppOffer() { // from class: com.bee7.gamewall.Utils.1
                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public boolean showUserRatings() {
                    return true;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public double getUserRating() {
                    return ((double) finalI) / 2.0d;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public boolean getTestMode() {
                    return false;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public String getId() {
                    return installed ? "appOffer.connected.id." + finalI : "appOffer.offer.id." + finalI;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public long getCampaignId() {
                    return finalI;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public String getLocalizedName() {
                    StringBuffer name = new StringBuffer(installed ? "Connected " : "Offer ");
                    for (int j = 0; j < finalI; j++) {
                        name.append(finalI);
                    }
                    name.append("");
                    return name.toString();
                }

                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0016 -> B:4:0x000b). Please report as a decompilation issue!!! */
                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public URL getIconUrl(AppOffer.IconUrlSize size) {
                    URL url;
                    try {
                        switch (AnonymousClass2.$SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize[size.ordinal()]) {
                            case 1:
                                url = new URL("http://storage.googleapis.com/bee7/gamewall.default.icon/icon120.png");
                                break;
                            case 2:
                                url = new URL("http://storage.googleapis.com/bee7/gamewall.default.icon/icon240.png");
                                break;
                            default:
                                url = null;
                                break;
                        }
                    } catch (MalformedURLException e) {
                        com.bee7.sdk.common.util.Logger.debug(Utils.TAG, "MalformedURLException getIconUrl: {0}", e.getMessage());
                    }
                    return url;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public int getPriority() {
                    return finalI;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public AppOffer.State getState() {
                    return installed ? AppOffer.State.CONNECTED : AppOffer.State.NOT_CONNECTED;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public boolean isShowGameWallTitle() {
                    return true;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public JSONObject toJson() {
                    return null;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public void getDefaultIconBitmap(Context context, AppOffer.IconUrlSize iconSize, AppOfferDefaultIconListener listener) {
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public boolean showVideoButton() {
                    return true;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public String getVideoUrl() {
                    switch (finalI) {
                        case 0:
                            return "http://cdn.bee7.com/bee7/hls/CandyCrushSoda20s/CandyCrushSoda20s.m3u8";
                        case 1:
                            return "http://cdn.bee7.com/bee7/hls/ClashOfKings15s/ClashOfKings15s.m3u8";
                        case 2:
                            return "http://cdn.bee7.com/bee7/hls/CookieJam/CookiJam30s.m3u8";
                        case 3:
                        default:
                            return "http://cdn.bee7.com/bee7/hls/PandaPop/PandaPop15s.m3u8";
                        case 4:
                            return "http://cdn.bee7.com/bee7/hls/DragonCity15s/DragonCity15s.m3u8";
                        case 5:
                            return "http://cdn.bee7.com/bee7/hls/HeroesCharge15s/HeroesCharge15s.m3u8";
                        case 6:
                            return "http://cdn.bee7.com/bee7/hls/JellyBlast30s/jelly_blast_video_2.m3u8";
                    }
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public String getCreativeUrl() {
                    switch (finalI) {
                        case 0:
                            return "http://cdn.bee7.com/bee7/hls/VideoEndCreativeImages/CandyCrushSodaSaga1280x800.jpg";
                        case 1:
                            return "http://cdn.bee7.com/bee7/hls/VideoEndCreativeImages/ClashOfKings1024-768.jpg";
                        case 2:
                            return "http://cdn.bee7.com/bee7/hls/VideoEndCreativeImages/CookieJam1903-0.png";
                        case 3:
                        default:
                            return "http://cdn.bee7.com/bee7/hls/VideoEndCreativeImages/PandaPop640x560_WormholePanda.jpg";
                        case 4:
                            return "http://cdn.bee7.com/bee7/hls/VideoEndCreativeImages/DragonCity2000x1125_end_card_play.jpg";
                        case 5:
                            return "http://cdn.bee7.com/bee7/hls/VideoEndCreativeImages/HeroesCharge720x800.png";
                        case 6:
                            return "http://cdn.bee7.com/bee7/hls/VideoEndCreativeImages/JellyBlast1024x768.jpg";
                    }
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public int getVideoReward() {
                    return finalI;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public String getLocalizedShortName() {
                    StringBuffer name = new StringBuffer("Short ");
                    for (int j = 0; j < finalI; j++) {
                        name.append(finalI);
                    }
                    return name.toString();
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public String getLocalizedDescription() {
                    return "Description " + finalI;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public boolean isInnerApp() {
                    return false;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public void startInnerApp() {
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public Drawable getIconDrawable() {
                    return null;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public long getLastPlayedTimestamp(Context context) {
                    return SharedPreferencesHistoryHelper.getLastPlayedTimestamp(context, getId());
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public void updateLastPlayedTimestamp(Context context) {
                    SharedPreferencesHistoryHelper.updateLastPlayedTimestamp(context, getId());
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public void setPriority(int priority) {
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public double getScore() {
                    return 0.0d;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public double getAdjScore() {
                    return 0.0d;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public int getImpCnt() {
                    return 0;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public double getImpProb() {
                    return 1.0d;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public FrequencyCappingConfiguration.OfferType getOfferType() {
                    return null;
                }

                @Override // com.bee7.sdk.publisher.appoffer.AppOffer
                public double getFreqCapProbImpForIdx(int idx) {
                    return 0.0d;
                }
            };
            testList.add(appOffer);
        }
        return testList;
    }

    /* JADX INFO: renamed from: com.bee7.gamewall.Utils$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize = null;

        static {
            Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/Utils$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/Utils$2;-><clinit>()V");
                safedk_Utils$2_clinit_bb33322f9ae97a8087df995efad44afb();
                startTimeStats.stopMeasure("Lcom/bee7/gamewall/Utils$2;-><clinit>()V");
            }
        }

        static void safedk_Utils$2_clinit_bb33322f9ae97a8087df995efad44afb() {
            $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize = new int[AppOffer.IconUrlSize.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize[AppOffer.IconUrlSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$appoffer$AppOffer$IconUrlSize[AppOffer.IconUrlSize.LARGE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public static Map<? extends GameWallConfiguration.LayoutType, ? extends List<GameWallConfiguration.UnitType>> generateTestDataForLayout(int numOfItems) {
        Map<GameWallConfiguration.LayoutType, List<GameWallConfiguration.UnitType>> layoutTypeListMap = new HashMap<>();
        List<GameWallConfiguration.UnitType> unitTypes = new ArrayList<>();
        unitTypes.add(GameWallConfiguration.UnitType.OFFER_LIST);
        unitTypes.add(GameWallConfiguration.UnitType.OFFER_LIST);
        unitTypes.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        if (unitTypes.size() < numOfItems) {
            for (int i = unitTypes.size(); i < numOfItems; i++) {
                unitTypes.add(GameWallConfiguration.UnitType.OFFER_BANNER);
            }
        }
        layoutTypeListMap.put(GameWallConfiguration.LayoutType.PORTRAIT, unitTypes);
        List<GameWallConfiguration.UnitType> unitTypes2 = new ArrayList<>();
        unitTypes2.add(GameWallConfiguration.UnitType.OFFER_LIST);
        unitTypes2.add(GameWallConfiguration.UnitType.OFFER_LIST);
        unitTypes2.add(GameWallConfiguration.UnitType.OFFER_LIST);
        unitTypes2.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes2.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes2.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        if (unitTypes2.size() < numOfItems) {
            for (int i2 = unitTypes2.size(); i2 < numOfItems; i2++) {
                unitTypes2.add(GameWallConfiguration.UnitType.OFFER_BANNER);
            }
        }
        layoutTypeListMap.put(GameWallConfiguration.LayoutType.LANDSCAPE_LEFT, unitTypes2);
        List<GameWallConfiguration.UnitType> unitTypes3 = new ArrayList<>();
        unitTypes3.add(GameWallConfiguration.UnitType.OFFER_LIST);
        unitTypes3.add(GameWallConfiguration.UnitType.OFFER_LIST);
        unitTypes3.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes3.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes3.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        unitTypes3.add(GameWallConfiguration.UnitType.OFFER_BANNER);
        if (unitTypes3.size() < numOfItems) {
            for (int i3 = unitTypes3.size(); i3 < numOfItems; i3++) {
                unitTypes3.add(GameWallConfiguration.UnitType.OFFER_BANNER);
            }
        }
        layoutTypeListMap.put(GameWallConfiguration.LayoutType.LANDSCAPE_RIGHT, unitTypes3);
        return layoutTypeListMap;
    }

    public static int getNumberOfItemsInGwUnitListHolder(Context context) {
        try {
            ViewGroup view = (ViewGroup) ViewGroup.inflate(context, R.layout.gamewall_unit_offer_list, null);
            com.bee7.sdk.common.util.Logger.debug("getNumberOfItemsInGwUnitListHolder", "getNumberOfItemsInGwUnitListHolder: " + view.getChildCount(), new Object[0]);
            int cnt = 0;
            for (int i = 0; i < view.getChildCount(); i++) {
                View item = view.getChildAt(i);
                if (item instanceof GameWallUnitOfferListItem) {
                    cnt++;
                }
            }
            return cnt;
        } catch (Exception e) {
            return 3;
        }
    }

    public static boolean isPortrate(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public static String convertToSimpleNames(List<GameWallUnitOfferList.OfferTypePair> appOffers) {
        if (appOffers != null && !appOffers.isEmpty()) {
            String names = "";
            for (GameWallUnitOfferList.OfferTypePair pair : appOffers) {
                if (appOffers.indexOf(pair) > 0) {
                    names = names + ", ";
                }
                names = names + pair.appOffer.getLocalizedName();
            }
            return names;
        }
        return "App offers list is empty";
    }

    public static String convertToSimpleNamesListAppOffer(List<AppOffer> appsNotInstalled) {
        if (appsNotInstalled != null && !appsNotInstalled.isEmpty()) {
            String names = "";
            for (AppOffer appOffer : appsNotInstalled) {
                if (appsNotInstalled.indexOf(appOffer) > 0) {
                    names = names + ", ";
                }
                names = names + appOffer.getLocalizedName();
            }
            return names;
        }
        return "App offers list is empty";
    }

    public static String convertToSimpleNamesListUnitType(List<GameWallConfiguration.UnitType> unitTypes) {
        if (unitTypes != null && !unitTypes.isEmpty()) {
            String names = "";
            for (GameWallConfiguration.UnitType unitType : unitTypes) {
                if (unitTypes.indexOf(unitType) > 0) {
                    names = names + ", ";
                }
                names = names + unitType;
            }
            return names;
        }
        return "Unit Type list is empty";
    }
}
