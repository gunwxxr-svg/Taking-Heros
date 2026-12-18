package com.google.obf;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
final class eb implements el<Date>, et<Date> {
    private final DateFormat a;
    private final DateFormat b;

    eb() {
        this(DateFormat.getDateTimeInstance(2, 2, Locale.US), DateFormat.getDateTimeInstance(2, 2));
    }

    eb(String str) {
        this(new SimpleDateFormat(str, Locale.US), new SimpleDateFormat(str));
    }

    public eb(int i, int i2) {
        this(DateFormat.getDateTimeInstance(i, i2, Locale.US), DateFormat.getDateTimeInstance(i, i2));
    }

    eb(DateFormat dateFormat, DateFormat dateFormat2) {
        this.a = dateFormat;
        this.b = dateFormat2;
    }

    @Override // com.google.obf.et
    public em a(Date date, Type type, es esVar) {
        er erVar;
        synchronized (this.b) {
            erVar = new er(this.a.format(date));
        }
        return erVar;
    }

    @Override // com.google.obf.el
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date b(em emVar, Type type, ek ekVar) throws eq {
        if (!(emVar instanceof er)) {
            throw new eq("The date should be a string value");
        }
        Date dateA = a(emVar);
        if (type != Date.class) {
            if (type == Timestamp.class) {
                return new Timestamp(dateA.getTime());
            }
            if (type == java.sql.Date.class) {
                return new java.sql.Date(dateA.getTime());
            }
            throw new IllegalArgumentException(getClass() + " cannot deserialize to " + type);
        }
        return dateA;
    }

    private Date a(em emVar) {
        Date dateA;
        synchronized (this.b) {
            try {
                dateA = this.b.parse(emVar.b());
            } catch (ParseException e) {
                try {
                    dateA = this.a.parse(emVar.b());
                } catch (ParseException e2) {
                    try {
                        dateA = gc.a(emVar.b(), new ParsePosition(0));
                    } catch (ParseException e3) {
                        throw new eu(emVar.b(), e3);
                    }
                }
            }
        }
        return dateA;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(eb.class.getSimpleName());
        sb.append('(').append(this.b.getClass().getSimpleName()).append(')');
        return sb.toString();
    }
}
