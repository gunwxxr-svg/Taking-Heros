package com.mintegral.msdk;

import android.text.TextUtils;
import com.appnext.base.b.i;
import com.bee7.sdk.publisher.PublisherWorker;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.mopub.common.AdType;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MIntegralUser {
    private Integer a;
    private Integer b;
    private Integer c;
    private a d;
    private String e;

    public void setGender(int i) {
        this.a = Integer.valueOf(i);
    }

    public void setAge(int i) {
        this.b = Integer.valueOf(i);
    }

    public void setPay(int i) {
        this.c = Integer.valueOf(i);
    }

    public void setLat(double d) {
        if (this.d == null) {
            this.d = new a();
        }
        this.d.a(d);
    }

    public void setLng(double d) {
        if (this.d == null) {
            this.d = new a();
        }
        this.d.b(d);
    }

    public void setCustom(String str) {
        this.e = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MIntegralUser mIntegralUser = (MIntegralUser) obj;
        if (this.a.equals(mIntegralUser.a) && this.b.equals(mIntegralUser.b) && this.c.equals(mIntegralUser.c) && this.d.equals(mIntegralUser.d)) {
            return this.e.equals(mIntegralUser.e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public String toString() {
        return "MIntegralUser{gender=" + this.a + ", age=" + this.b + ", pay=" + this.c + ", gps=" + this.d + ", custom='" + this.e + "'}";
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        private double a = -1000.0d;
        private double b = -1000.0d;

        public final double a() {
            return this.a;
        }

        public final void a(double d) {
            this.a = d;
        }

        public final double b() {
            return this.b;
        }

        public final void b(double d) {
            this.b = d;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return Double.compare(aVar.a, this.a) == 0 && Double.compare(aVar.b, this.b) == 0;
        }

        public final int hashCode() {
            long jDoubleToLongBits = Double.doubleToLongBits(this.a);
            int i = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
            long jDoubleToLongBits2 = Double.doubleToLongBits(this.b);
            return (i * 31) + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
        }

        public final String toString() {
            return "GPS{lat=" + this.a + ", lng=" + this.b + '}';
        }
    }

    public static String toJSON(MIntegralUser mIntegralUser) {
        if (mIntegralUser == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (mIntegralUser.a != null) {
                jSONObject.put(PublisherWorker.PREF_AGE_GATE_GENDER_KEY, mIntegralUser.a);
            }
            if (mIntegralUser.b != null) {
                jSONObject.put(IronSourceSegment.AGE, mIntegralUser.b);
            }
            if (mIntegralUser.c != null) {
                jSONObject.put(IronSourceSegment.PAYING, mIntegralUser.c);
            }
            if (mIntegralUser.d != null) {
                JSONObject jSONObject2 = new JSONObject();
                if (mIntegralUser.d.a() != -1000.0d) {
                    jSONObject2.put(i.ki, mIntegralUser.d.a());
                }
                if (mIntegralUser.d.b() != -1000.0d) {
                    jSONObject2.put("lng", mIntegralUser.d.b());
                }
                jSONObject.put("gps", jSONObject2);
            }
            if (!TextUtils.isEmpty(mIntegralUser.e)) {
                jSONObject.put(AdType.CUSTOM, mIntegralUser.e);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (jSONObject.length() != 0) {
            return jSONObject.toString();
        }
        return null;
    }

    public static MIntegralUser getMintegralUser(String str) {
        MIntegralUser mIntegralUser;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            mIntegralUser = new MIntegralUser();
            try {
                if (jSONObject.has(IronSourceSegment.AGE)) {
                    mIntegralUser.setAge(jSONObject.optInt(IronSourceSegment.AGE));
                }
                if (jSONObject.has(PublisherWorker.PREF_AGE_GATE_GENDER_KEY)) {
                    mIntegralUser.setGender(jSONObject.optInt(PublisherWorker.PREF_AGE_GATE_GENDER_KEY));
                }
                if (jSONObject.has(IronSourceSegment.PAYING)) {
                    mIntegralUser.setPay(jSONObject.optInt(IronSourceSegment.PAYING));
                }
                if (jSONObject.has(AdType.CUSTOM)) {
                    mIntegralUser.setCustom(jSONObject.optString(AdType.CUSTOM));
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("gps");
                if (jSONObjectOptJSONObject != null) {
                    a aVar = new a();
                    aVar.a(jSONObjectOptJSONObject.optDouble(i.ki, -1000.0d));
                    aVar.b(jSONObjectOptJSONObject.optDouble("lng", -1000.0d));
                    mIntegralUser.d = aVar;
                    return mIntegralUser;
                }
                return mIntegralUser;
            } catch (JSONException e) {
                e = e;
                e.printStackTrace();
                return mIntegralUser;
            }
        } catch (JSONException e2) {
            e = e2;
            mIntegralUser = null;
        }
    }
}
