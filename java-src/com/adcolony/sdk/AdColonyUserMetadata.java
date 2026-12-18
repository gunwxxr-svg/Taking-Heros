package com.adcolony.sdk;

import android.location.Location;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AdColonyUserMetadata {
    public static final String USER_EDUCATION_ASSOCIATES_DEGREE = "associates_degree";
    public static final String USER_EDUCATION_BACHELORS_DEGREE = "bachelors_degree";
    public static final String USER_EDUCATION_GRADE_SCHOOL = "grade_school";
    public static final String USER_EDUCATION_GRADUATE_DEGREE = "graduate_degree";
    public static final String USER_EDUCATION_HIGH_SCHOOL_DIPLOMA = "high_school_diploma";
    public static final String USER_EDUCATION_SOME_COLLEGE = "some_college";
    public static final String USER_EDUCATION_SOME_HIGH_SCHOOL = "some_high_school";
    public static final String USER_FEMALE = "female";
    public static final String USER_MALE = "male";
    public static final String USER_MARRIED = "married";
    public static final String USER_SINGLE = "single";
    static final int a = 128;
    JSONArray b = y.b();
    JSONObject c = y.a();
    Location d;

    public AdColonyUserMetadata setUserGender(@NonNull String gender) {
        if (aw.d(gender)) {
            setMetadata("adc_gender", gender);
        }
        return this;
    }

    public String getUserGender() {
        return y.b(this.c, "adc_gender");
    }

    public AdColonyUserMetadata setUserAge(@IntRange(from = 0, to = 130) int age) {
        setMetadata("adc_age", age);
        return this;
    }

    public int getUserAge() {
        return y.c(this.c, "adc_age");
    }

    public AdColonyUserMetadata setUserMaritalStatus(@NonNull String status) {
        if (aw.d(status)) {
            setMetadata("adc_marital_status", status);
        }
        return this;
    }

    public String getUserMaritalStatus() {
        return y.b(this.c, "adc_marital_status");
    }

    public AdColonyUserMetadata setUserAnnualHouseholdIncome(@IntRange(from = 0) int income) {
        setMetadata("adc_household_income", income);
        return this;
    }

    public int getUserAnnualHouseholdIncome() {
        return y.c(this.c, "adc_household_income");
    }

    public AdColonyUserMetadata setUserEducation(@NonNull String education) {
        if (aw.d(education)) {
            setMetadata("adc_education", education);
        }
        return this;
    }

    public String getUserEducation() {
        return y.b(this.c, "adc_education");
    }

    public AdColonyUserMetadata setUserZipCode(@NonNull String zip) {
        if (aw.d(zip)) {
            setMetadata("adc_zip", zip);
        }
        return this;
    }

    public String getUserZipCode() {
        return y.b(this.c, "adc_zip");
    }

    public AdColonyUserMetadata setUserLocation(@NonNull Location location) {
        this.d = location;
        setMetadata("adc_longitude", location.getLongitude());
        setMetadata("adc_latitude", location.getLatitude());
        setMetadata("adc_speed", location.getSpeed());
        setMetadata("adc_altitude", location.getAltitude());
        setMetadata("adc_time", location.getTime());
        setMetadata("adc_accuracy", location.getAccuracy());
        return this;
    }

    public Location getUserLocation() {
        return this.d;
    }

    public AdColonyUserMetadata addUserInterest(@NonNull String interest) {
        if (aw.d(interest)) {
            y.a(this.b, interest);
            y.a(this.c, "adc_interests", this.b);
        }
        return this;
    }

    public AdColonyUserMetadata clearUserInterests() {
        this.b = y.b();
        y.a(this.c, "adc_interests", this.b);
        return this;
    }

    public String[] getUserInterests() {
        String[] strArr = new String[this.b.length()];
        for (int i = 0; i < this.b.length(); i++) {
            strArr[i] = y.c(this.b, i);
        }
        return strArr;
    }

    public AdColonyUserMetadata setMetadata(@NonNull String key, boolean value) {
        if (aw.d(key)) {
            y.a(this.c, key, value);
        }
        return this;
    }

    public Object getMetadata(@NonNull String key) {
        return y.a(this.c, key);
    }

    public AdColonyUserMetadata setMetadata(@NonNull String key, double value) {
        if (aw.d(key)) {
            y.a(this.c, key, value);
        }
        return this;
    }

    public AdColonyUserMetadata setMetadata(@NonNull String key, @NonNull String value) {
        if (aw.d(value) && aw.d(key)) {
            y.a(this.c, key, value);
        }
        return this;
    }
}
