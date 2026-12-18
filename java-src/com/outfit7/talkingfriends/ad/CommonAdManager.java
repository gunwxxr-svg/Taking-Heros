package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import com.outfit7.funnetworks.FunNetworks;

/* JADX INFO: loaded from: classes.dex */
abstract class CommonAdManager {
    CommonAdManager(AdInterfaces.AdManagerCallback adManagerCallback, int idActiveAd, int idInactiveAd) {
        FunNetworks.LIBRARY_VERSION = "12.11.17";
        FunNetworks.setBuild("free");
    }

    public static void setAgeGateUserGender(Activity activity, int userGender) {
    }
}
