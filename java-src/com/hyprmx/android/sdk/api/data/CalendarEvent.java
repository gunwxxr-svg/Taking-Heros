package com.hyprmx.android.sdk.api.data;

import android.support.v4.app.NotificationCompat;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hyprmx.android.sdk.utility.Utils;
import com.my.target.i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CalendarEvent {
    public final String description;
    public final String end;
    public final String id;
    public final String location;
    public final CalendarRepeatRule recurrence;
    public final String reminder;
    public final String start;
    public final String status;
    public final String summary;
    public final String transparency;

    public static CalendarEvent fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        return new CalendarEvent(Utils.optString(jSONObject, "id"), Utils.optString(jSONObject, "description"), Utils.optString(jSONObject, i.LOCATION), Utils.optString(jSONObject, "summary"), Utils.optString(jSONObject, "start"), Utils.optString(jSONObject, TtmlNode.END), Utils.optString(jSONObject, "status"), Utils.optString(jSONObject, "transparency"), Utils.optString(jSONObject, NotificationCompat.CATEGORY_REMINDER), CalendarRepeatRule.fromJson(Utils.optString(jSONObject, "recurrence")));
    }

    CalendarEvent(String id, String description, String location, String summary, String start, String end, String status, String transparency, String reminder, CalendarRepeatRule recurrence) {
        this.id = id;
        this.description = description;
        this.location = location;
        this.summary = summary;
        this.start = start;
        this.end = end;
        this.status = status;
        this.transparency = transparency;
        this.reminder = reminder;
        this.recurrence = recurrence;
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class CalendarRepeatRule {
        public final short[] daysInMonth;
        public final short[] daysInWeek;
        public final short[] daysInYear;
        public final String exceptionDates;
        public final String expires;
        public final String frequency;
        public final short interval;
        public final short[] monthsInYear;
        public final short[] weeksInMonth;

        public static CalendarRepeatRule fromJson(String jsonString) throws JSONException {
            if (jsonString == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(jsonString);
            return new CalendarRepeatRule(Utils.optString(jSONObject, "frequency"), (short) jSONObject.optDouble("interval"), Utils.optString(jSONObject, "expires"), Utils.optString(jSONObject, "exceptionDates"), toShortArray(jSONObject.optJSONArray("daysInWeek")), toShortArray(jSONObject.optJSONArray("daysInMonth")), toShortArray(jSONObject.optJSONArray("daysInYear")), toShortArray(jSONObject.optJSONArray("weeksInMonth")), toShortArray(jSONObject.optJSONArray("monthsInYear")));
        }

        static short[] toShortArray(JSONArray array) throws JSONException {
            if (array == null) {
                return null;
            }
            int length = array.length();
            short[] sArr = new short[length];
            for (int i = 0; i < length; i++) {
                sArr[i] = (short) array.getDouble(i);
            }
            return sArr;
        }

        CalendarRepeatRule(String frequency, short interval, String expires, String exceptionDates, short[] daysInWeek, short[] daysInMonth, short[] daysInYear, short[] weeksInMonth, short[] monthsInYear) {
            this.frequency = frequency;
            this.interval = interval;
            this.expires = expires;
            this.exceptionDates = exceptionDates;
            this.daysInWeek = daysInWeek;
            this.daysInMonth = daysInMonth;
            this.daysInYear = daysInYear;
            this.weeksInMonth = weeksInMonth;
            this.monthsInYear = monthsInYear;
        }
    }
}
