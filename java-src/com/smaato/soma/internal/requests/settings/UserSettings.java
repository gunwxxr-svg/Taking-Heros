package com.smaato.soma.internal.requests.settings;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class UserSettings implements UserSettingsInterface {
    private String mCity;
    private String mKeywordList;
    private String mRegion;
    private String mSearchQuery;
    private Gender mUserGender = Gender.UNSET;
    private int mAge = 0;
    private double mLatitude = 0.0d;
    private double mLongitude = 0.0d;
    private boolean mUserProfileEnabled = true;
    private boolean mCOPPA = false;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class Gender {
        private static final /* synthetic */ Gender[] $VALUES = null;
        public static final Gender FEMALE = null;
        public static final Gender MALE = null;
        public static final Gender UNSET = null;
        private final String value;

        static {
            Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;-><clinit>()V");
            safedk_UserSettings$Gender_clinit_552a0522a622b7ab5af5c9b13e39be91();
            startTimeStats.stopMeasure("Lcom/smaato/soma/internal/requests/settings/UserSettings$Gender;-><clinit>()V");
        }

        public static Gender valueOf(String name) {
            return (Gender) Enum.valueOf(Gender.class, name);
        }

        public static Gender[] values() {
            return (Gender[]) $VALUES.clone();
        }

        static void safedk_UserSettings$Gender_clinit_552a0522a622b7ab5af5c9b13e39be91() {
            UNSET = new Gender("UNSET", 0, "");
            MALE = new Gender("MALE", 1, "m");
            FEMALE = new Gender("FEMALE", 2, "f");
            $VALUES = new Gender[]{UNSET, MALE, FEMALE};
        }

        private Gender(String str, int i, String value) {
            super(str, i);
            this.value = value;
        }

        public String getValue() {
            return this.value;
        }

        public static Gender getValueForString(String string) {
            for (int i = 0; i < values().length; i++) {
                Gender value = values()[i];
                if (value.value.equalsIgnoreCase(string)) {
                    return value;
                }
            }
            return null;
        }
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public Gender getUserGender() {
        return this.mUserGender;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setUserGender(Gender userGender) {
        if (userGender == null) {
            throw new IllegalArgumentException("userGender must not be null");
        }
        this.mUserGender = userGender;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public int getAge() {
        return this.mAge;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setAge(int age) {
        this.mAge = age;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public String getKeywordList() {
        return this.mKeywordList;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setKeywordList(String keywordList) {
        this.mKeywordList = keywordList;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public String getSearchQuery() {
        return this.mSearchQuery;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setSearchQuery(String searchQuery) {
        this.mSearchQuery = searchQuery;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public String getRegion() {
        return this.mRegion;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setRegion(String region) {
        this.mRegion = region;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public String getCity() {
        return this.mCity;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setCity(String city) {
        this.mCity = city;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public double getLatitude() {
        return this.mLatitude;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setLatitude(double latitude) {
        this.mLatitude = latitude;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public double getLongitude() {
        return this.mLongitude;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setLongitude(double longitude) {
        this.mLongitude = longitude;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public boolean getuserProfileEnabled() {
        return this.mUserProfileEnabled;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setuserProfileEnabled(boolean userProfileEnabled) {
        this.mUserProfileEnabled = userProfileEnabled;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public void setCOPPA(boolean value) {
        this.mCOPPA = value;
    }

    @Override // com.smaato.soma.internal.requests.settings.UserSettingsInterface
    public int isCOPPA() {
        return this.mCOPPA ? 1 : 0;
    }
}
