package com.google.obf;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public final class fx extends ew<Date> {
    public static final ex a = new ex() { // from class: com.google.obf.fx.1
        @Override // com.google.obf.ex
        public <T> ew<T> a(eg egVar, gd<T> gdVar) {
            if (gdVar.a() == Date.class) {
                return new fx();
            }
            return null;
        }
    };
    private final DateFormat b = new SimpleDateFormat("MMM d, yyyy");

    @Override // com.google.obf.ew
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized Date read(ge geVar) throws IOException {
        Date date;
        if (geVar.f() == gf.NULL) {
            geVar.j();
            date = null;
        } else {
            try {
                date = new Date(this.b.parse(geVar.h()).getTime());
            } catch (ParseException e) {
                throw new eu(e);
            }
        }
        return date;
    }

    @Override // com.google.obf.ew
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized void write(gg ggVar, Date date) throws IOException {
        ggVar.b(date == null ? null : this.b.format((java.util.Date) date));
    }
}
