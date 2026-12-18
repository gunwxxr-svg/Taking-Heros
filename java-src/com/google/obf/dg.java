package com.google.obf;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes3.dex */
public interface dg extends dj {
    public static final dx<String> a = new dx<String>() { // from class: com.google.obf.dg.1
        @Override // com.google.obf.dx
        public boolean a(String str) {
            String strB = ea.b(str);
            return (TextUtils.isEmpty(strB) || (strB.contains("text") && !strB.contains(MimeTypes.TEXT_VTT)) || strB.contains("html") || strB.contains("xml")) ? false : true;
        }
    };

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    public static final class b extends a {
        public final String c;

        /* JADX WARN: Illegal instructions before constructor call */
        public b(String str, db dbVar) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "Invalid content type: ".concat(strValueOf) : new String("Invalid content type: "), dbVar, 1);
            this.c = str;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    public static final class c extends a {
        public final int c;
        public final Map<String, List<String>> d;

        public c(int i, Map<String, List<String>> map, db dbVar) {
            super(new StringBuilder(26).append("Response code: ").append(i).toString(), dbVar, 1);
            this.c = i;
            this.d = map;
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes.dex */
    public static class a extends IOException {
        public final int a;
        public final db b;

        public a(String str, db dbVar, int i) {
            super(str);
            this.b = dbVar;
            this.a = i;
        }

        public a(IOException iOException, db dbVar, int i) {
            super(iOException);
            this.b = dbVar;
            this.a = i;
        }

        public a(String str, IOException iOException, db dbVar, int i) {
            super(str, iOException);
            this.b = dbVar;
            this.a = i;
        }
    }
}
