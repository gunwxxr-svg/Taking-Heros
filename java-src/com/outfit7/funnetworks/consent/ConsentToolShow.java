package com.outfit7.funnetworks.consent;

import java.util.EnumSet;

/* JADX INFO: loaded from: classes2.dex */
public enum ConsentToolShow {
    SHOW,
    NO_SHOW,
    FIRST_TIME,
    AGE_GATE_FAIL,
    INVALID_CONSENT_TIME,
    EXPIRED_CONSENT_TIME,
    NEW_CONSENT;

    public static boolean isShow(EnumSet<ConsentToolShow> flags) {
        return flags.contains(SHOW);
    }

    public static boolean isFirstTime(EnumSet<ConsentToolShow> flags) {
        return flags.contains(FIRST_TIME);
    }

    public static boolean isNewConsent(EnumSet<ConsentToolShow> flags) {
        return !flags.contains(FIRST_TIME) && flags.contains(NEW_CONSENT);
    }
}
