package org.codehaus.jackson.map.util;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes5.dex */
public class ISO8601DateFormat extends DateFormat {
    private static Calendar CALENDAR = null;
    private static NumberFormat NUMBER_FORMAT = null;
    private static final long serialVersionUID = 1;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/util/ISO8601DateFormat;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/util/ISO8601DateFormat;-><clinit>()V");
            safedk_ISO8601DateFormat_clinit_3543612dc90b8789d56a225a6520431f();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/util/ISO8601DateFormat;-><clinit>()V");
        }
    }

    static void safedk_ISO8601DateFormat_clinit_3543612dc90b8789d56a225a6520431f() {
        CALENDAR = new GregorianCalendar();
        NUMBER_FORMAT = new DecimalFormat();
    }

    public ISO8601DateFormat() {
        this.numberFormat = NUMBER_FORMAT;
        this.calendar = CALENDAR;
    }

    @Override // java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer toAppendTo, FieldPosition fieldPosition) {
        String value = ISO8601Utils.format(date);
        toAppendTo.append(value);
        return toAppendTo;
    }

    @Override // java.text.DateFormat
    public Date parse(String source, ParsePosition pos) {
        pos.setIndex(source.length());
        return ISO8601Utils.parse(source);
    }

    @Override // java.text.DateFormat, java.text.Format
    public Object clone() {
        return this;
    }
}
