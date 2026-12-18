package com.outfit7.talkingfriends.billing;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class VerificationData {
    private double moneySpentInAllApps;
    private double moneySpentInRequestedApp;

    public static VerificationData parseVerificationResponse(JSONObject verificationResponse) {
        try {
            VerificationData verificationData = new VerificationData();
            JSONObject rVD = verificationResponse.getJSONObject("rVD");
            JSONObject purchasesInfo = rVD.getJSONObject("pI");
            verificationData.moneySpentInRequestedApp = purchasesInfo.getDouble("mSIRA");
            verificationData.moneySpentInAllApps = purchasesInfo.getDouble("mSIAAs");
            return verificationData;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public double getMoneySpentInRequestedApp() {
        return this.moneySpentInRequestedApp;
    }

    public double getMoneySpentInAllApps() {
        return this.moneySpentInAllApps;
    }
}
