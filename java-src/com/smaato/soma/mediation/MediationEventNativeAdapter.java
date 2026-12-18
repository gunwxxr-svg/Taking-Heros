package com.smaato.soma.mediation;

import android.app.Activity;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;

/* JADX INFO: loaded from: classes2.dex */
public class MediationEventNativeAdapter {
    private static final String TAG = "MediationEventNativeAdapter";

    private MediationEventNativeAdapter() {
    }

    public static void loadNativeAd(String className, MediationNetworkInfo mediationNetworkInfo, Activity activity, MediationEventNative.MediationEventNativeListener customEventNativeListener) {
        Debugger.showLog(new LogMessage(TAG, "Attempting to invoke custom event: " + className, 1, DebugCategory.DEBUG));
        try {
            MediationEventNative customEventNative = MediationEventNativeAdapterFactory.create(className);
            try {
                customEventNative.loadMediationNative(activity, customEventNativeListener, null, mediationNetworkInfo);
            } catch (Exception e) {
                Debugger.showLog(new LogMessage(TAG, "Loading custom event native threw an error.", 1, DebugCategory.ERROR));
                customEventNativeListener.onNativeAdFailed(ErrorCode.ADAPTER_NOT_FOUND);
            }
        } catch (Exception e2) {
            Debugger.showLog(new LogMessage(TAG, "Failed to load Custom Event Native class: " + className, 1, DebugCategory.ERROR));
            customEventNativeListener.onNativeAdFailed(ErrorCode.ADAPTER_NOT_FOUND);
        }
    }
}
