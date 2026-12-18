package com.smaato.soma.internal.requests;

import android.content.Context;
import com.smaato.soma.internal.requests.gdprutils.SubjectToGdpr;

/* JADX INFO: loaded from: classes3.dex */
public class SomaGdprFetcher {
    public static boolean isDeviceIdAccessEnabled(Context context) {
        if (isSubjectToGdprDisabledOrUnknown(context)) {
            return true;
        }
        if (GdprFetcher.getConsentString(context).length() == 0) {
            return false;
        }
        if (GdprFetcher.arePurposesAndVendorsValid(context)) {
            return GdprFetcher.getPurposeConsentForPurposeId(context, 1) && GdprFetcher.getVendorConsentForVendorId(context, 82);
        }
        return true;
    }

    public static boolean isLocationAccessEnabled(Context context) {
        if (isSubjectToGdprDisabledOrUnknown(context)) {
            return true;
        }
        if (GdprFetcher.getConsentString(context).length() == 0) {
            return false;
        }
        if (GdprFetcher.arePurposesAndVendorsValid(context)) {
            return GdprFetcher.getPurposeConsentForPurposeId(context, 1) && GdprFetcher.getPurposeConsentForPurposeId(context, 3) && GdprFetcher.getVendorConsentForVendorId(context, 82);
        }
        return true;
    }

    private static boolean isSubjectToGdprDisabledOrUnknown(Context context) {
        return SubjectToGdpr.CMPGDPRDisabled.getValue().equals(GdprFetcher.getSubjectToGdpr(context)) || SubjectToGdpr.CMPGDPRUnknown.getValue().equals(GdprFetcher.getSubjectToGdpr(context));
    }
}
