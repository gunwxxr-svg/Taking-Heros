package iqzone;

import android.content.Context;
import android.preference.PreferenceManager;

/* JADX INFO: compiled from: CMPStorage.java */
/* JADX INFO: loaded from: classes3.dex */
public class cl {
    public static String a(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString("IABConsent_ConsentString", "");
    }

    public static void a(Context context, String consentString) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString("IABConsent_ConsentString", consentString).apply();
    }

    public static ct b(Context context) {
        String subjectToGdpr = PreferenceManager.getDefaultSharedPreferences(context).getString("IABConsent_SubjectToGDPR", ct.a.a());
        return ct.a(subjectToGdpr);
    }

    public static void a(Context context, ct subjectToGdpr) {
        PreferenceManager.getDefaultSharedPreferences(context).edit().putString("IABConsent_SubjectToGDPR", subjectToGdpr.a()).apply();
    }
}
