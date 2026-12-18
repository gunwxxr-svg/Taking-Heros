package com.outfit7.funnetworks.consent;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.outfit7.funnetworks.agegate.AgeGateInfo;
import com.outfit7.funnetworks.grid.ConsentGrid;
import com.outfit7.funnetworks.grid.GridConsentDto;
import com.outfit7.funnetworks.grid.UserAcquisitionConfiguration;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.codehaus.jackson.type.TypeReference;

/* JADX INFO: loaded from: classes.dex */
public class ConsentTool {
    private static final String SHARED_PREFERENCES_NAME = "consent_preferences";
    static final String SHARED_PREF_CONSENT_BEEN_SHOWN_BEFORE = "has_been_shown";
    static final String SHARED_PREF_CONSENT_MAP = "consent_providers";
    private static final String TAG = ConsentTool.class.getSimpleName();
    private static ConsentTool singleton;
    Map<String, Consent> cachedConsentMap;
    private Context context;
    private Util.IPredicate<Consent, Long> unseenFilter = new Util.IPredicate<Consent, Long>() { // from class: com.outfit7.funnetworks.consent.ConsentTool.1
        @Override // com.outfit7.funnetworks.util.Util.IPredicate
        public boolean apply(Consent consent, Long validPeriod) {
            return !consent.isShown();
        }
    };

    /* JADX WARN: Type inference failed for: r2v1, types: [com.outfit7.funnetworks.consent.ConsentTool$2] */
    public static AnonymousClass2 safedk_ConsentTool$2_init_4883cd6d336206b69422f787ae49b9bc(ConsentTool p0) {
        Logger.d("FasterXMLJackson|SafeDK: Call> Lcom/outfit7/funnetworks/consent/ConsentTool$2;-><init>(Lcom/outfit7/funnetworks/consent/ConsentTool;)V");
        if (!DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.fasterxml.jackson", "Lcom/outfit7/funnetworks/consent/ConsentTool$2;-><init>(Lcom/outfit7/funnetworks/consent/ConsentTool;)V");
        ?? r2 = new TypeReference<HashMap<String, Consent>>() { // from class: com.outfit7.funnetworks.consent.ConsentTool.2
        };
        startTimeStats.stopMeasure("Lcom/outfit7/funnetworks/consent/ConsentTool$2;-><init>(Lcom/outfit7/funnetworks/consent/ConsentTool;)V");
        return r2;
    }

    public static EnumSet safedk_EnumSet_of_cf53c0f610fb54c9275ff36ca990c423(Enum p0, Enum p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;");
        if (p0 != null && p1 != null) {
            return EnumSet.of(p0, p1);
        }
        return (EnumSet) DexBridge.generateEmptyObject("Ljava/util/EnumSet;");
    }

    public static EnumSet safedk_EnumSet_of_f9bc8673cfca143c1e99b27f110d6954(Enum p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;");
        return p0 == null ? (EnumSet) DexBridge.generateEmptyObject("Ljava/util/EnumSet;") : EnumSet.of(p0);
    }

    private ConsentTool(Context context) {
        this.context = context;
    }

    public void onReceiveNewGrid() {
        Map<String, Consent> consentMap = getConsents();
        List<GridConsentDto> gridConsents = new ArrayList<>(ConsentGrid.getInstance(this.context).getGridConsents());
        for (GridConsentDto gridConsent : gridConsents) {
            Consent existingConsent = consentMap.get(gridConsent.getId());
            if (existingConsent != null) {
                existingConsent.setDisplayName(gridConsent.getDisplayName());
            } else {
                consentMap.put(gridConsent.getId(), new Consent(gridConsent.getId(), gridConsent.getDisplayName()));
            }
        }
        setConsentMap(consentMap);
    }

    void setConsentMap(Map<String, Consent> consentMap) {
        this.cachedConsentMap = consentMap;
        try {
            this.context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit().putString(SHARED_PREF_CONSENT_MAP, Util.ObjToJSONString(consentMap)).apply();
        } catch (IOException e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Unable to serialize and save consents. Changed consents are lost", (Throwable) e);
        }
        if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Saved consent: \"%s\"", (Object) consentMap.values());
        }
    }

    Map<String, Consent> getConsents() {
        if (this.cachedConsentMap != null) {
            return this.cachedConsentMap;
        }
        String data = this.context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getString(SHARED_PREF_CONSENT_MAP, null);
        if (data != null) {
            try {
                this.cachedConsentMap = (Map) Util.JSONStringToObj(data, safedk_ConsentTool$2_init_4883cd6d336206b69422f787ae49b9bc(this));
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Restored contents from file: \"%s\"", (Object) this.cachedConsentMap);
            } catch (IOException e) {
                com.outfit7.funnetworks.util.Logger.warning(TAG, "Unable to read stored consents", (Throwable) e);
            }
        } else {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "No saved content");
        }
        if (this.cachedConsentMap == null) {
            this.cachedConsentMap = new HashMap();
        }
        return this.cachedConsentMap;
    }

    boolean hasConsentToolBeenShownBefore() {
        return this.context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).getBoolean(SHARED_PREF_CONSENT_BEEN_SHOWN_BEFORE, false);
    }

    void saveConsentToolBeenShownBefore(boolean shownBefore) {
        this.context.getSharedPreferences(SHARED_PREFERENCES_NAME, 0).edit().putBoolean(SHARED_PREF_CONSENT_BEEN_SHOWN_BEFORE, shownBefore).apply();
    }

    boolean isAnyInvalidConsent() {
        ConsentGrid consentGrid = ConsentGrid.getInstance(this.context);
        for (Consent consent : getConsents().values()) {
            if (!consent.isValid(consentGrid.getConsentValidPeriod(), consentGrid.getConsentBaseTime(), this.context)) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Consent for: '%s' invalid. Valid period: '%d' ConsentBaseTime: '%s'", consent, Long.valueOf(consentGrid.getConsentValidPeriod()), Long.valueOf(consentGrid.getConsentBaseTime()));
                return true;
            }
        }
        return false;
    }

    boolean isAnyExpiredConsent() {
        ConsentGrid consentGrid = ConsentGrid.getInstance(this.context);
        for (Consent consent : getConsents().values()) {
            if (consent.isExpired(consentGrid.getConsentValidPeriod(), this.context)) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Consent for: '%s' expired. Valid period: '%d'", consent, Long.valueOf(consentGrid.getConsentValidPeriod()));
                return true;
            }
        }
        return false;
    }

    boolean isAnyBeforeBaseTimeConsent() {
        ConsentGrid consentGrid = ConsentGrid.getInstance(this.context);
        for (Consent consent : getConsents().values()) {
            if (!consent.isTimestampValid(consentGrid.getConsentBaseTime())) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Consent for: '%s' invalid. ConsentBaseTime: '%d'", consent, Long.valueOf(consentGrid.getConsentBaseTime()));
                return true;
            }
        }
        return false;
    }

    boolean isAnyNotShownConsents() {
        for (Consent consent : getConsents().values()) {
            if (!consent.isShown()) {
                com.outfit7.funnetworks.util.Logger.debug(TAG, "Consent '%s' not shown before", (Object) consent);
                return true;
            }
        }
        return false;
    }

    public static ConsentTool getInstance(Context context) {
        if (singleton == null) {
            synchronized (ConsentTool.class) {
                if (singleton == null) {
                    singleton = new ConsentTool(context.getApplicationContext());
                }
            }
        }
        return singleton;
    }

    @Deprecated
    public ShowConsent mustShowConsentTool() {
        EnumSet<ConsentToolShow> consentToolShow = getShowConsentTool();
        if (ConsentToolShow.isShow(consentToolShow)) {
            boolean consentToolShownBefore = hasConsentToolBeenShownBefore();
            ShowConsent returnValue = consentToolShownBefore ? ShowConsent.SHOW_NOT_FIRST_TIME : ShowConsent.SHOW_FIRST_TIME;
            com.outfit7.funnetworks.util.Logger.debug(TAG, "mustShowConsentTool returning: '%s'", (Object) returnValue.name());
            return returnValue;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Don't show consent tool, value of consent tool show: '%s'", (Object) consentToolShow);
        return ShowConsent.DONT_SHOW;
    }

    public EnumSet<ConsentToolShow> getShowConsentTool() {
        if (!AgeGateInfo.getStoredAgeGatePassed(this.context)) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "mustShowConsentTool - AgeGate not passed. Don't show consent tool");
            return safedk_EnumSet_of_cf53c0f610fb54c9275ff36ca990c423(ConsentToolShow.NO_SHOW, ConsentToolShow.AGE_GATE_FAIL);
        }
        EnumSet<ConsentToolShow> result = EnumSet.noneOf(ConsentToolShow.class);
        if (isAnyBeforeBaseTimeConsent()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "mustShowConsentTool - Invalid consent time. Show consent tool");
            result.add(ConsentToolShow.INVALID_CONSENT_TIME);
        }
        if (isAnyExpiredConsent()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "mustShowConsentTool - Expired consent. Show consent tool");
            result.add(ConsentToolShow.EXPIRED_CONSENT_TIME);
        }
        if (isAnyNotShownConsents()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "mustShowConsentTool - New consent. Show consent tool");
            result.add(ConsentToolShow.NEW_CONSENT);
        }
        if (!result.isEmpty()) {
            result.add(ConsentToolShow.SHOW);
            if (!hasConsentToolBeenShownBefore()) {
                result.add(ConsentToolShow.FIRST_TIME);
                return result;
            }
            return result;
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "mustShowConsentTool - Don't show consent tool");
        return safedk_EnumSet_of_f9bc8673cfca143c1e99b27f110d6954(ConsentToolShow.NO_SHOW);
    }

    public List<GameEngineConsentDto> getConsents(ConsentFromSceneType calledFromScene) {
        if (AgeGateInfo.getStoredAgeGatePassed(this.context)) {
            List<Consent> consents = new ArrayList<>(getConsents().values());
            if (isAnyInvalidConsent()) {
                for (Consent consent : consents) {
                    consent.setApproved(false);
                }
            } else {
                ConsentGrid consentGrid = ConsentGrid.getInstance(this.context);
                switch (calledFromScene) {
                    case SETTINGS:
                        break;
                    default:
                        consents = (List) Util.filter(consents, Long.valueOf(consentGrid.getConsentValidPeriod()), this.unseenFilter);
                        break;
                }
            }
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Providing consent list: '%s'", (Object) consents);
            return consentsToGameEngineConsents(consents);
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "AgeGate not passed - getConsents returning empty");
        return new ArrayList();
    }

    private List<GameEngineConsentDto> consentsToGameEngineConsents(Collection<Consent> values) {
        List<GameEngineConsentDto> gameEngineConsents = new ArrayList<>(values.size());
        for (Consent consent : values) {
            gameEngineConsents.add(new GameEngineConsentDto(consent.getId(), consent.getDisplayName(), consent.isApproved()));
        }
        return gameEngineConsents;
    }

    public void setConsents(List<GameEngineConsentDto> gameEngineConsents) {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Received consents: '%s'", (Object) gameEngineConsents);
        Map<String, Consent> consentMap = getConsents();
        if (gameEngineConsents != null) {
            long timestamp = Util.getVerifiedCurrentTimestamp(this.context);
            for (GameEngineConsentDto gameEngineConsent : gameEngineConsents) {
                Consent consent = consentMap.get(gameEngineConsent.getId());
                if (consent != null) {
                    consent.setDisplayName(gameEngineConsent.getDisplayName());
                    consent.setApproved(gameEngineConsent.isApproved());
                    consent.setTimestamp(timestamp);
                    consent.setShown(true);
                }
            }
        }
        setConsentMap(consentMap);
        saveConsentToolBeenShownBefore(true);
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.outfit7.funnetworks.consent.ConsentTool.3
            @Override // java.lang.Runnable
            public void run() {
                EventBus.getInstance().fireEvent(CommonEvents.CONSENT_CHANGED);
            }
        });
    }

    public boolean isConsentRequired() {
        ConsentGrid consentGrid = ConsentGrid.getInstance(this.context);
        return AgeGateInfo.getStoredAgeGatePassed(this.context) && consentGrid.isConsentRequired();
    }

    public boolean haveConsent(String consentId) {
        Consent consent;
        if (AgeGateInfo.getStoredAgeGatePassed(this.context) && (consent = getConsents().get(consentId)) != null) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Asking for consent id: '%s' consent: '%s'", consentId, consent);
            ConsentGrid consentGrid = ConsentGrid.getInstance(this.context);
            return consent.isValidApproved(consentGrid.getConsentValidPeriod(), consentGrid.getConsentBaseTime(), this.context);
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "AgeGate not passed or null consent - haveConsent: 'false'");
        return false;
    }

    public boolean hasAppsFlyerConsent() {
        com.outfit7.funnetworks.util.Logger.debug(TAG, "Asking for AppsFlyer consent");
        String[] appsFlyerConsents = UserAcquisitionConfiguration.getInstance(this.context).getAppsFlyerConsents();
        if (appsFlyerConsents == null) {
            return false;
        }
        for (String consentId : appsFlyerConsents) {
            if (!haveConsent(consentId)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public enum ShowConsent {
        DONT_SHOW(0),
        SHOW_FIRST_TIME(1),
        SHOW_NOT_FIRST_TIME(2);

        private final int value;

        ShowConsent(int value) {
            this.value = value;
        }

        public int getValue() {
            return this.value;
        }
    }

    public boolean isGdprCountry() {
        ConsentGrid consentGrid = ConsentGrid.getInstance(this.context);
        return consentGrid.isConsentRequired();
    }
}
