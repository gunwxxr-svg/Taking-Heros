package com.hyprmx.android.sdk.utility;

import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes4.dex */
public abstract class OnJSEventListener {
    public void log(String message) {
        String[] strArrSplit = message.split(System.getProperty("line.separator"));
        HyprMXLog.d("Log message: [");
        for (String str : strArrSplit) {
            HyprMXLog.d(str);
        }
        HyprMXLog.d(Constants.RequestParameters.RIGHT_BRACKETS);
    }

    public void payoutComplete() {
    }

    public void closeOfferViewer() {
    }

    public void pageReady() {
    }

    public void setRecoveryUrl(String recoveryUrl) {
    }

    public void throwBoomerang(String webTrafficObjectString) {
    }

    public void notifyVideoEnd() {
    }

    public void onError() {
    }

    public void offerDidComplete() {
    }

    public void onHyprMXFailedToLoadError() {
    }
}
