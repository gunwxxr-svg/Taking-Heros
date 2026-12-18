package com.smaato.soma.internal.utilities;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.my.target.i;
import com.smaato.soma.CrashReportTemplate;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SomaCalendar {
    private String description;
    private String end;
    private String exceptionDates;
    private String frequency;
    private String id;
    private String location;
    private JSONObject recurrence;
    private String start;
    private String status;
    private String summary;

    public SomaCalendar(final JSONObject calendar) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.utilities.SomaCalendar.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                SomaCalendar.this.id = calendar.optString("id");
                SomaCalendar.this.summary = calendar.optString("summary");
                SomaCalendar.this.description = calendar.optString("description");
                SomaCalendar.this.start = calendar.optString("start");
                SomaCalendar.this.end = calendar.optString(TtmlNode.END);
                JSONObject recurrence = calendar.optJSONObject("recurrence");
                if (recurrence != null) {
                    SomaCalendar.this.frequency = recurrence.optString("frequency");
                }
                SomaCalendar.this.location = calendar.optString(i.LOCATION);
                SomaCalendar.this.status = calendar.optString("status");
                SomaCalendar.this.exceptionDates = calendar.optString("exceptionDates");
                return null;
            }
        }.execute();
    }

    public final String getId() {
        return this.id;
    }

    public final void setId(String id) {
        this.id = id;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final void setSummary(String summary) {
        this.summary = summary;
    }

    public final String getDescription() {
        return this.description;
    }

    public final void setDescription(String description) {
        this.description = description;
    }

    public final String getStart() {
        return this.start;
    }

    public final void setStart(String start) {
        this.start = start;
    }

    public final String getEnd() {
        return this.end;
    }

    public final void setEnd(String end) {
        this.end = end;
    }

    public final JSONObject getRecurrence() {
        return this.recurrence;
    }

    public final void setRecurrence(JSONObject recurrence) {
        this.recurrence = recurrence;
    }

    public final String getFrequency() {
        return this.frequency;
    }

    public final void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    public final String getLocation() {
        return this.location;
    }

    public final void setLocation(String location) {
        this.location = location;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String status) {
        this.status = status;
    }

    public final String getExceptionDates() {
        return this.exceptionDates;
    }

    public final void setExceptionDates(String exceptionDates) {
        this.exceptionDates = exceptionDates;
    }
}
