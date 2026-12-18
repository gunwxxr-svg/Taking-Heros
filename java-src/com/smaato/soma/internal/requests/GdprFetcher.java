package com.smaato.soma.internal.requests;

import android.content.Context;
import android.preference.PreferenceManager;
import com.smaato.soma.internal.requests.gdprutils.SubjectToGdpr;
import com.smaato.soma.internal.utilities.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
class GdprFetcher {
    private static final String CMP_PRESENT = "IABConsent_CMPPresent";
    private static final String CONSENT_STRING = "IABConsent_ConsentString";
    private static final String PURPOSES = "IABConsent_ParsedPurposeConsents";
    private static final String SUBJECT_TO_GDPR = "IABConsent_SubjectToGDPR";
    private static final String VENDORS = "IABConsent_ParsedVendorConsents";

    GdprFetcher() {
    }

    static String getSubjectToGdpr(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(SUBJECT_TO_GDPR, SubjectToGdpr.CMPGDPRUnknown.getValue());
    }

    static String getConsentString(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(CONSENT_STRING, "");
    }

    static boolean getCmpPresentValue(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(CMP_PRESENT, false);
    }

    static String getVendorsString(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(VENDORS, "");
    }

    static String getPurposesString(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(PURPOSES, "");
    }

    static boolean getVendorConsentForVendorId(Context context, int vendorId) {
        String vendors = getVendorsString(context);
        return vendors.length() >= vendorId && isConsentGivenForValue(vendors.charAt(vendorId + (-1)));
    }

    static boolean getPurposeConsentForPurposeId(Context context, int purposeIds) {
        String purposes = getPurposesString(context);
        return purposes.length() >= purposeIds && isConsentGivenForValue(purposes.charAt(purposeIds + (-1)));
    }

    static boolean arePurposesAndVendorsValid(Context context) {
        return (isParsedVendorConsentsInvalid(context) || isParsedPurposesConsentsInvalid(context)) ? false : true;
    }

    private static boolean isConsentGivenForValue(char value) {
        return '1' == value;
    }

    private static boolean isParsedPurposesConsentsInvalid(Context context) {
        String purposes = getPurposesString(context);
        return StringUtils.isEmpty(purposes) || !purposes.matches("[01]+");
    }

    private static boolean isParsedVendorConsentsInvalid(Context context) {
        String vendors = getVendorsString(context);
        return StringUtils.isEmpty(vendors) || !vendors.matches("[01]+");
    }
}
