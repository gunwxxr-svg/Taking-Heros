package com.google.obf;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fq extends ew<Date> {
    public static final ex a = new ex() { // from class: com.google.obf.fq.1
        @Override // com.google.obf.ex
        public <T> ew<T> a(eg egVar, gd<T> gdVar) {
            if (gdVar.a() == Date.class) {
                return new fq();
            }
            return null;
        }
    };
    private final DateFormat b = DateFormat.getDateTimeInstance(2, 2, Locale.US);
    private final DateFormat c = DateFormat.getDateTimeInstance(2, 2);

    @Override // com.google.obf.ew
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date read(ge geVar) throws IOException {
        if (geVar.f() != gf.NULL) {
            return a(geVar.h());
        }
        geVar.j();
        return null;
    }

    private synchronized Date a(String str) {
        Date dateA;
        try {
            dateA = this.c.parse(str);
        } catch (ParseException e) {
            try {
                dateA = this.b.parse(str);
            } catch (ParseException e2) {
                try {
                    dateA = gc.a(str, new ParsePosition(0));
                } catch (ParseException e3) {
                    throw new eu(str, e3);
                }
            }
        }
        return dateA;
    }

    @Override // com.google.obf.ew
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized void write(gg ggVar, Date date) throws IOException {
        try {
            if (date == null) {
                ggVar.f();
            } else {
                ggVar.b(this.b.format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
