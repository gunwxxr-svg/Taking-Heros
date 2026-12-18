package com.ironsource.sdk.data;

import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;

/* JADX INFO: loaded from: classes2.dex */
public class AdUnitsReady extends SSAObj {
    private static String FIRST_CAMPAIGN_CREDITS;
    private static String NUM_OF_AD_UNITS;
    private static String PRODUCT_TYPE;
    private static String TOTAL_NUMBER_CREDITS;
    private static String TYPE;
    private String mFirstCampaignCredits;
    private String mNumOfAdUnits;
    private boolean mNumOfAdUnitsExist;
    private String mProductType;
    private String mTotalNumberCredits;
    private String mType;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/data/AdUnitsReady;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/data/AdUnitsReady;-><clinit>()V");
            safedk_AdUnitsReady_clinit_ab8ef6fe9a66de2728502afe177c7599();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/data/AdUnitsReady;-><clinit>()V");
        }
    }

    static void safedk_AdUnitsReady_clinit_ab8ef6fe9a66de2728502afe177c7599() {
        TYPE = "type";
        NUM_OF_AD_UNITS = "numOfAdUnits";
        FIRST_CAMPAIGN_CREDITS = "firstCampaignCredits";
        TOTAL_NUMBER_CREDITS = "totalNumberCredits";
        PRODUCT_TYPE = Constants.ParametersKeys.PRODUCT_TYPE;
    }

    public AdUnitsReady(String value) {
        super(value);
        if (containsKey(TYPE)) {
            setType(getString(TYPE));
        }
        if (containsKey(NUM_OF_AD_UNITS)) {
            setNumOfAdUnits(getString(NUM_OF_AD_UNITS));
            setNumOfAdUnitsExist(true);
        } else {
            setNumOfAdUnitsExist(false);
        }
        if (containsKey(FIRST_CAMPAIGN_CREDITS)) {
            setFirstCampaignCredits(getString(FIRST_CAMPAIGN_CREDITS));
        }
        if (containsKey(TOTAL_NUMBER_CREDITS)) {
            setTotalNumberCredits(getString(TOTAL_NUMBER_CREDITS));
        }
        if (containsKey(PRODUCT_TYPE)) {
            setProductType(getString(PRODUCT_TYPE));
        }
    }

    public String getType() {
        return this.mType;
    }

    public void setType(String type) {
        this.mType = type;
    }

    public String getNumOfAdUnits() {
        return this.mNumOfAdUnits;
    }

    public void setNumOfAdUnits(String numOfAdUnits) {
        this.mNumOfAdUnits = numOfAdUnits;
    }

    public String getFirstCampaignCredits() {
        return this.mFirstCampaignCredits;
    }

    public void setFirstCampaignCredits(String firstCampaignCredits) {
        this.mFirstCampaignCredits = firstCampaignCredits;
    }

    public String getTotalNumberCredits() {
        return this.mTotalNumberCredits;
    }

    public void setTotalNumberCredits(String totalNumberCredits) {
        this.mTotalNumberCredits = totalNumberCredits;
    }

    private void setNumOfAdUnitsExist(boolean value) {
        this.mNumOfAdUnitsExist = value;
    }

    public boolean isNumOfAdUnitsExist() {
        return this.mNumOfAdUnitsExist;
    }

    public String getProductType() {
        return this.mProductType;
    }

    public void setProductType(String productType) {
        this.mProductType = productType;
    }
}
