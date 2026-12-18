package com.bee7.sdk.publisher;

import android.content.Context;
import com.bee7.sdk.common.util.Logger;
import com.bee7.sdk.common.util.SharedPreferencesFrequencyCapHelper;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.bee7.sdk.publisher.appoffer.AppOfferImpl;
import com.bee7.sdk.publisher.appoffer.AppOfferWithResult;
import com.bee7.sdk.publisher.appoffer.AppOffersModel;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FrequencyCapHelper {
    protected final String TAG = getClass().getName();
    private List<AppOffer> adOffers;
    private List<AppOffer> bfOffers;
    private FrequencyCappingConfiguration configuration;
    private Context context;
    private List<AppOffer> xpOffers;

    public static boolean saveAppOffersImpressions(Context context, List<AppOfferWithResult> offers) {
        if (context == null || offers == null || offers.isEmpty()) {
            return false;
        }
        SharedPreferencesFrequencyCapHelper helper = new SharedPreferencesFrequencyCapHelper(context);
        return helper.saveAppOffersImpressions(offers);
    }

    public FrequencyCapHelper(Context ctx) {
        this.context = ctx;
    }

    private Map<String, Integer> getAppOffersImpressions() {
        if (this.context == null) {
            return new HashMap();
        }
        SharedPreferencesFrequencyCapHelper helper = new SharedPreferencesFrequencyCapHelper(this.context);
        return helper.getAppOffersImpressions();
    }

    public void setConfiguration(FrequencyCappingConfiguration configuration) {
        this.configuration = configuration;
        if (this.configuration.isReset() && this.context != null) {
            SharedPreferencesFrequencyCapHelper helper = new SharedPreferencesFrequencyCapHelper(this.context);
            helper.reset();
        }
    }

    public boolean isEnabled() {
        return this.configuration != null && this.configuration.isEnabled();
    }

    public List<AppOffer> adjustAppOffersOrder(List<AppOffer> offers, AppOffersModel.AppOffersState state) {
        if (offers == null || offers.isEmpty() || !isEnabled() || state.equals(AppOffersModel.AppOffersState.CONNECTED_ONLY)) {
            return offers;
        }
        Logger.debug(this.TAG, "adjustAppOffersOrder start", new Object[0]);
        ArrayList<AppOffer> tmpOffers = new ArrayList<>(offers);
        Map<String, Integer> impressions = getAppOffersImpressions();
        for (AppOffer offer : tmpOffers) {
            AppOfferImpl offerImpl = (AppOfferImpl) offer;
            if (impressions.containsKey(offer.getId())) {
                int impCnt = impressions.get(offerImpl.getId()).intValue();
                double impProb = offerImpl.getFreqCapProbImpForIdx(impCnt);
                offerImpl.updateScore(impCnt, impProb);
                Logger.debug(this.TAG, "adjusting score for {0} , score: {1} , impressions: {2} , adjScore: {3}", offer.getId(), Double.valueOf(offer.getScore()), Integer.valueOf(impCnt), Double.valueOf(offer.getAdjScore()));
            } else {
                offerImpl.updateScore(0, 1.0d);
                Logger.debug(this.TAG, "using score for {0} , score: {1}", offer.getId(), Double.valueOf(offerImpl.getScore()));
            }
        }
        List<AppOffer> resOffers = fillSlotPlan(tmpOffers);
        if (state.equals(AppOffersModel.AppOffersState.NOT_CONNECTED_ONLY) || state.equals(AppOffersModel.AppOffersState.PENDING_INSTALL_ONLY) || state.equals(AppOffersModel.AppOffersState.NOT_CONNECTED_AND_PENDING_INSTALL)) {
            Logger.debug(this.TAG, "Adjusted returns offers without connected", new Object[0]);
        } else {
            Logger.debug(this.TAG, "Adjusted returns offers with connected", new Object[0]);
            for (AppOffer offer2 : offers) {
                if (offer2.getState().equals(AppOffer.State.CONNECTED)) {
                    resOffers.add(offer2);
                }
            }
        }
        Logger.debug(this.TAG, "adjustAppOffersOrder done", new Object[0]);
        return resOffers;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01be  */
    /* JADX WARN: Code duplicated, block: B:46:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:47:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x020c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0212  */
    /* JADX WARN: Code duplicated, block: B:52:0x0222  */
    /* JADX WARN: Code duplicated, block: B:53:0x0243  */
    /* JADX WARN: Code duplicated, block: B:54:0x0260  */
    /* JADX WARN: Code duplicated, block: B:63:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:65:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x0301  */
    /* JADX WARN: Code duplicated, block: B:67:0x031e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0324  */
    /* JADX WARN: Code duplicated, block: B:71:0x0334  */
    /* JADX WARN: Code duplicated, block: B:72:0x0355  */
    /* JADX WARN: Code duplicated, block: B:73:0x0372  */
    protected List<AppOffer> fillSlotPlan(ArrayList<AppOffer> offers) {
        AppOffer fillOffer;
        AppOffer fillOffer2;
        AppOffer fillOffer3;
        AppOffer fillOffer4;
        Logger.debug(this.TAG, "fillSlotPlan start", new Object[0]);
        ArrayList<AppOffer> resOffers = new ArrayList<>(this.configuration.getMaxPositions());
        splitOffersBySlotPlan(offers);
        sortOffersByGroup();
        Iterator<AppOffer> adOffersIt = this.adOffers.iterator();
        Iterator<AppOffer> xpOffersIt = this.xpOffers.iterator();
        Iterator<AppOffer> bfOffersIt = this.bfOffers.iterator();
        if (this.configuration.getSlotPlan() != null && !this.configuration.getSlotPlan().isEmpty()) {
            Logger.debug(this.TAG, "fillSlotPlan has items", new Object[0]);
            List<FrequencyCappingConfiguration.OfferType> sp = this.configuration.getSlotPlan();
            for (FrequencyCappingConfiguration.OfferType spItem : sp) {
                switch (AnonymousClass2.$SwitchMap$com$bee7$sdk$publisher$FrequencyCappingConfiguration$OfferType[spItem.ordinal()]) {
                    case 1:
                        Logger.debug(this.TAG, "Fill ad slot", new Object[0]);
                        if (adOffersIt.hasNext()) {
                            AppOffer fillOffer5 = adOffersIt.next();
                            if (fillOffer5.getAdjScore() > 0.0d) {
                                resOffers.add(fillOffer5);
                                Logger.debug(this.TAG, "filled ad offer {0} adjScore {1}", fillOffer5.getId(), Double.valueOf(fillOffer5.getAdjScore()));
                            } else {
                                Logger.debug(this.TAG, "skipped ad offer {0} adjScore {1}", fillOffer5.getId(), Double.valueOf(fillOffer5.getAdjScore()));
                                if (xpOffersIt.hasNext()) {
                                    fillOffer4 = xpOffersIt.next();
                                    if (fillOffer4.getAdjScore() > 0.0d) {
                                        resOffers.add(fillOffer4);
                                        Logger.debug(this.TAG, "filled xp offer {0} adjScore {1}", fillOffer4.getId(), Double.valueOf(fillOffer4.getAdjScore()));
                                    } else {
                                        Logger.debug(this.TAG, "skipped xp offer {0} adjScore {1}", fillOffer4.getId(), Double.valueOf(fillOffer4.getAdjScore()));
                                        if (bfOffersIt.hasNext()) {
                                            fillOffer3 = bfOffersIt.next();
                                            if (fillOffer3.getAdjScore() > 0.0d) {
                                                resOffers.add(fillOffer3);
                                                Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                                            } else {
                                                Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                                                Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                            }
                                        } else {
                                            Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                        }
                                    }
                                } else if (bfOffersIt.hasNext()) {
                                    fillOffer3 = bfOffersIt.next();
                                    if (fillOffer3.getAdjScore() > 0.0d) {
                                        resOffers.add(fillOffer3);
                                        Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                                    } else {
                                        Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                                        Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                    }
                                } else {
                                    Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                }
                            }
                        } else if (xpOffersIt.hasNext()) {
                            fillOffer4 = xpOffersIt.next();
                            if (fillOffer4.getAdjScore() > 0.0d) {
                                resOffers.add(fillOffer4);
                                Logger.debug(this.TAG, "filled xp offer {0} adjScore {1}", fillOffer4.getId(), Double.valueOf(fillOffer4.getAdjScore()));
                            } else {
                                Logger.debug(this.TAG, "skipped xp offer {0} adjScore {1}", fillOffer4.getId(), Double.valueOf(fillOffer4.getAdjScore()));
                                if (bfOffersIt.hasNext()) {
                                    fillOffer3 = bfOffersIt.next();
                                    if (fillOffer3.getAdjScore() > 0.0d) {
                                        resOffers.add(fillOffer3);
                                        Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                                    } else {
                                        Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                                        Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                    }
                                } else {
                                    Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                }
                            }
                        } else if (bfOffersIt.hasNext()) {
                            fillOffer3 = bfOffersIt.next();
                            if (fillOffer3.getAdjScore() > 0.0d) {
                                resOffers.add(fillOffer3);
                                Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                            } else {
                                Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer3.getId(), Double.valueOf(fillOffer3.getAdjScore()));
                                Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                            }
                        } else {
                            Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                        }
                        break;
                    case 2:
                        Logger.debug(this.TAG, "Fill xp slot", new Object[0]);
                        if (xpOffersIt.hasNext()) {
                            AppOffer fillOffer6 = xpOffersIt.next();
                            if (fillOffer6.getAdjScore() > 0.0d) {
                                resOffers.add(fillOffer6);
                                Logger.debug(this.TAG, "filled xp offer {0} adjScore {1}", fillOffer6.getId(), Double.valueOf(fillOffer6.getAdjScore()));
                            } else {
                                Logger.debug(this.TAG, "skipped xp offer {0} adjScore {1}", fillOffer6.getId(), Double.valueOf(fillOffer6.getAdjScore()));
                                if (adOffersIt.hasNext()) {
                                    fillOffer2 = adOffersIt.next();
                                    if (fillOffer2.getAdjScore() > 0.0d) {
                                        resOffers.add(fillOffer2);
                                        Logger.debug(this.TAG, "filled ad offer {0} adjScore {1}", fillOffer2.getId(), Double.valueOf(fillOffer2.getAdjScore()));
                                    } else {
                                        Logger.debug(this.TAG, "skipped ad offer {0} adjScore {1}", fillOffer2.getId(), Double.valueOf(fillOffer2.getAdjScore()));
                                        if (bfOffersIt.hasNext()) {
                                            fillOffer = bfOffersIt.next();
                                            if (fillOffer.getAdjScore() > 0.0d) {
                                                resOffers.add(fillOffer);
                                                Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                                            } else {
                                                Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                                                Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                            }
                                        } else {
                                            Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                        }
                                    }
                                } else if (bfOffersIt.hasNext()) {
                                    fillOffer = bfOffersIt.next();
                                    if (fillOffer.getAdjScore() > 0.0d) {
                                        resOffers.add(fillOffer);
                                        Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                                    } else {
                                        Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                                        Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                    }
                                } else {
                                    Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                }
                            }
                        } else if (adOffersIt.hasNext()) {
                            fillOffer2 = adOffersIt.next();
                            if (fillOffer2.getAdjScore() > 0.0d) {
                                resOffers.add(fillOffer2);
                                Logger.debug(this.TAG, "filled ad offer {0} adjScore {1}", fillOffer2.getId(), Double.valueOf(fillOffer2.getAdjScore()));
                            } else {
                                Logger.debug(this.TAG, "skipped ad offer {0} adjScore {1}", fillOffer2.getId(), Double.valueOf(fillOffer2.getAdjScore()));
                                if (bfOffersIt.hasNext()) {
                                    fillOffer = bfOffersIt.next();
                                    if (fillOffer.getAdjScore() > 0.0d) {
                                        resOffers.add(fillOffer);
                                        Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                                    } else {
                                        Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                                        Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                    }
                                } else {
                                    Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                                }
                            }
                        } else if (bfOffersIt.hasNext()) {
                            fillOffer = bfOffersIt.next();
                            if (fillOffer.getAdjScore() > 0.0d) {
                                resOffers.add(fillOffer);
                                Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                            } else {
                                Logger.debug(this.TAG, "skipped bf offer {0} adjScore {1}", fillOffer.getId(), Double.valueOf(fillOffer.getAdjScore()));
                                Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                            }
                        } else {
                            Logger.debug(this.TAG, "No offer to fill", new Object[0]);
                        }
                        break;
                }
                if (resOffers.size() >= this.configuration.getMaxPositions()) {
                    Logger.debug(this.TAG, "Filled enough offers", new Object[0]);
                }
            }
        } else {
            Logger.debug(this.TAG, "fillSlotPlan no items", new Object[0]);
            while (adOffersIt.hasNext()) {
                AppOffer fillOffer7 = adOffersIt.next();
                if (fillOffer7.getAdjScore() <= 0.0d) {
                    break;
                }
                resOffers.add(fillOffer7);
                Logger.debug(this.TAG, "filled ad offer {0} adjScore {1}", fillOffer7.getId(), Double.valueOf(fillOffer7.getAdjScore()));
                if (resOffers.size() >= this.configuration.getMaxPositions()) {
                    Logger.debug(this.TAG, "Filled enough offers", new Object[0]);
                    break;
                }
            }
        }
        if (resOffers.size() < this.configuration.getMaxPositions()) {
            Logger.debug(this.TAG, "Fill additional ad offers", new Object[0]);
            while (adOffersIt.hasNext()) {
                AppOffer fillOffer8 = adOffersIt.next();
                if (fillOffer8.getAdjScore() > 0.0d) {
                    resOffers.add(fillOffer8);
                    Logger.debug(this.TAG, "filled ad offer {0} adjScore {1}", fillOffer8.getId(), Double.valueOf(fillOffer8.getAdjScore()));
                    if (resOffers.size() >= this.configuration.getMaxPositions()) {
                        Logger.debug(this.TAG, "Filled enough offers", new Object[0]);
                    }
                }
            }
        }
        if (resOffers.size() < this.configuration.getMaxPositions()) {
            Logger.debug(this.TAG, "Fill additional bf offers", new Object[0]);
            while (bfOffersIt.hasNext()) {
                AppOffer fillOffer9 = bfOffersIt.next();
                if (fillOffer9.getAdjScore() > 0.0d) {
                    resOffers.add(fillOffer9);
                    Logger.debug(this.TAG, "filled bf offer {0} adjScore {1}", fillOffer9.getId(), Double.valueOf(fillOffer9.getAdjScore()));
                    if (resOffers.size() >= this.configuration.getMaxPositions()) {
                        Logger.debug(this.TAG, "Filled enough offers", new Object[0]);
                    }
                }
            }
        }
        Logger.debug(this.TAG, "fillSlotPlan done, offers: {0}", Integer.valueOf(resOffers.size()));
        return resOffers;
    }

    /* JADX INFO: renamed from: com.bee7.sdk.publisher.FrequencyCapHelper$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$bee7$sdk$publisher$FrequencyCappingConfiguration$OfferType = null;

        static {
            com.safedk.android.utils.Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/sdk/publisher/FrequencyCapHelper$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.bee7")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.bee7", "Lcom/bee7/sdk/publisher/FrequencyCapHelper$2;-><clinit>()V");
                safedk_FrequencyCapHelper$2_clinit_d152fca7ef2aa4318df5cf8b0436c64d();
                startTimeStats.stopMeasure("Lcom/bee7/sdk/publisher/FrequencyCapHelper$2;-><clinit>()V");
            }
        }

        static void safedk_FrequencyCapHelper$2_clinit_d152fca7ef2aa4318df5cf8b0436c64d() {
            $SwitchMap$com$bee7$sdk$publisher$FrequencyCappingConfiguration$OfferType = new int[FrequencyCappingConfiguration.OfferType.values().length];
            try {
                $SwitchMap$com$bee7$sdk$publisher$FrequencyCappingConfiguration$OfferType[FrequencyCappingConfiguration.OfferType.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$bee7$sdk$publisher$FrequencyCappingConfiguration$OfferType[FrequencyCappingConfiguration.OfferType.CROSS_PROMO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    protected void splitOffersBySlotPlan(ArrayList<AppOffer> offers) {
        Logger.debug(this.TAG, "splitOffersBySlotPlan", new Object[0]);
        int xpCnt = 0;
        if (this.configuration.getSlotPlan() != null) {
            for (FrequencyCappingConfiguration.OfferType spItem : this.configuration.getSlotPlan()) {
                if (spItem.equals(FrequencyCappingConfiguration.OfferType.CROSS_PROMO)) {
                    xpCnt++;
                }
            }
        }
        Logger.debug(this.TAG, "xPromo slots cnt {0}", Integer.valueOf(xpCnt));
        this.adOffers = new ArrayList();
        this.xpOffers = new ArrayList();
        this.bfOffers = new ArrayList();
        Iterator<AppOffer> offersI = offers.iterator();
        List<FrequencyCappingConfiguration.OfferType> sp = this.configuration.getSlotPlan();
        if (sp != null && !sp.isEmpty()) {
            boolean xpSelected = false;
            for (FrequencyCappingConfiguration.OfferType spItem2 : sp) {
                if (!offersI.hasNext()) {
                    Logger.debug(this.TAG, "Used all offers", new Object[0]);
                } else {
                    AppOffer offer = offersI.next();
                    if (offer.getState().equals(AppOffer.State.CONNECTED)) {
                        Logger.debug(this.TAG, "skipped connected {0}", offer.getId());
                    } else {
                        switch (AnonymousClass2.$SwitchMap$com$bee7$sdk$publisher$FrequencyCappingConfiguration$OfferType[spItem2.ordinal()]) {
                            case 1:
                                Logger.debug(this.TAG, "Check with ad slot", new Object[0]);
                                if (offer.getOfferType().equals(FrequencyCappingConfiguration.OfferType.REGULAR)) {
                                    this.adOffers.add(offer);
                                    Logger.debug(this.TAG, "add regular {0}", offer.getId());
                                } else if (xpCnt > this.xpOffers.size()) {
                                    this.xpOffers.add(offer);
                                    Logger.debug(this.TAG, "add xpromo {0}", offer.getId());
                                } else {
                                    this.bfOffers.add(offer);
                                    Logger.debug(this.TAG, "add back fill {0}", offer.getId());
                                }
                                break;
                            case 2:
                                Logger.debug(this.TAG, "Check with xp slot", new Object[0]);
                                if (offer.getOfferType().equals(FrequencyCappingConfiguration.OfferType.REGULAR)) {
                                    this.adOffers.add(offer);
                                    Logger.debug(this.TAG, "add regular {0}", offer.getId());
                                    xpSelected = true;
                                } else if (xpSelected || xpCnt <= this.xpOffers.size()) {
                                    this.bfOffers.add(offer);
                                    Logger.debug(this.TAG, "add back fill {0}", offer.getId());
                                } else {
                                    this.xpOffers.add(offer);
                                    Logger.debug(this.TAG, "add xpromo {0}", offer.getId());
                                }
                                break;
                        }
                    }
                }
            }
        }
        Logger.debug(this.TAG, "adding remaining offers", new Object[0]);
        while (offersI.hasNext()) {
            AppOffer offer2 = offersI.next();
            if (offer2.getState().equals(AppOffer.State.CONNECTED)) {
                Logger.debug(this.TAG, "skipped connected {0}", offer2.getId());
            } else {
                switch (AnonymousClass2.$SwitchMap$com$bee7$sdk$publisher$FrequencyCappingConfiguration$OfferType[offer2.getOfferType().ordinal()]) {
                    case 1:
                        this.adOffers.add(offer2);
                        Logger.debug(this.TAG, "add regular {0}", offer2.getId());
                        break;
                    case 2:
                        this.bfOffers.add(offer2);
                        Logger.debug(this.TAG, "add back fill {0}", offer2.getId());
                        break;
                }
            }
        }
        Logger.debug(this.TAG, "splitOffersBySlotPlan done", new Object[0]);
    }

    protected void sortOffersByGroup() {
        Logger.debug(this.TAG, "sortOffersByGroup ads", new Object[0]);
        sortGroup(this.adOffers, true);
        Logger.debug(this.TAG, "sortOffersByGroup xp", new Object[0]);
        sortGroup(this.xpOffers, true);
        Logger.debug(this.TAG, "sortOffersByGroup bf", new Object[0]);
        sortGroup(this.bfOffers, true);
    }

    protected void sortGroup(List<AppOffer> group, final boolean comparePriority) {
        if (group != null && !group.isEmpty()) {
            Logger.debug(this.TAG, "sortGroup", new Object[0]);
            Collections.sort(group, new Comparator<AppOffer>() { // from class: com.bee7.sdk.publisher.FrequencyCapHelper.1
                @Override // java.util.Comparator
                public int compare(AppOffer lhs, AppOffer rhs) {
                    if (comparePriority && lhs.getAdjScore() == rhs.getAdjScore()) {
                        return lhs.getPriority() - rhs.getPriority();
                    }
                    return lhs.getAdjScore() < rhs.getAdjScore() ? 1 : -1;
                }
            });
        }
    }
}
