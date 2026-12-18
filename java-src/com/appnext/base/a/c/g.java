package com.appnext.base.a.c;

import android.content.ContentValues;
import android.database.Cursor;
import com.appnext.base.b.m;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class g extends e<com.appnext.base.a.b.e> {
    private static final String gK = "latitude";
    private static final String gL = "longitude";
    private static final String gM = "additional_data";
    private static final String gN = "date";
    private static final String gO = "times_type";
    public static final String gs = "times_location_table";
    private String[] gu = {"latitude", "longitude", gM, "date"};

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    private static final class a {
        private static final /* synthetic */ a[] $VALUES = null;
        public static final a AfterNoon = null;
        public static final a Morning = null;
        public static final a Night = null;
        private String mValue;

        static {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/a/c/g$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/a/c/g$a;-><clinit>()V");
            safedk_g$a_clinit_50d22e79980cae35fff526762ecfaa0c();
            startTimeStats.stopMeasure("Lcom/appnext/base/a/c/g$a;-><clinit>()V");
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        static void safedk_g$a_clinit_50d22e79980cae35fff526762ecfaa0c() {
            Morning = new a("Morning", 0, "morning");
            AfterNoon = new a("AfterNoon", 1, "afternoon");
            Night = new a("Night", 2, "night");
            $VALUES = new a[]{Morning, AfterNoon, Night};
        }

        private a(String str, int i, String str2) {
            super(str, i);
            this.mValue = str2;
        }

        public String getValue() {
            return this.mValue;
        }
    }

    public static String bl() {
        return "create table times_location_table ( latitude real, longitude real, additional_data text, date integer, times_type text)";
    }

    public long a(com.appnext.base.a.b.e eVar) {
        a(a.Morning);
        return super.a(gs, a(eVar, a.Morning));
    }

    public long b(com.appnext.base.a.b.e eVar) {
        a(a.AfterNoon);
        return super.a(gs, a(eVar, a.AfterNoon));
    }

    public long c(com.appnext.base.a.b.e eVar) {
        a(a.Night);
        return super.a(gs, a(eVar, a.Night));
    }

    public void delete() {
        super.delete(gs);
    }

    public List<com.appnext.base.a.b.e> bp() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e.a.Equals);
        return super.a(gs, new String[]{gO}, new String[]{String.valueOf(a.Morning.getValue())}, ai("date"), arrayList);
    }

    public List<com.appnext.base.a.b.e> bq() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e.a.Equals);
        return super.a(gs, new String[]{gO}, new String[]{String.valueOf(a.AfterNoon.getValue())}, ai("date"), arrayList);
    }

    public List<com.appnext.base.a.b.e> br() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e.a.Equals);
        return super.a(gs, new String[]{gO}, new String[]{String.valueOf(a.Night.getValue())}, ai("date"), arrayList);
    }

    protected ContentValues a(com.appnext.base.a.b.e eVar, a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("latitude", eVar.bi());
        contentValues.put("longitude", eVar.bj());
        contentValues.put(gM, eVar.bk());
        contentValues.put("date", Long.valueOf(eVar.getDate().getTime()));
        contentValues.put(gO, aVar.getValue());
        return contentValues;
    }

    @Override // com.appnext.base.a.c.e
    protected String[] bn() {
        return this.gu;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.appnext.base.a.c.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public com.appnext.base.a.b.e b(Cursor cursor) {
        return new com.appnext.base.a.b.e(Double.valueOf(cursor.getDouble(cursor.getColumnIndex("latitude"))), Double.valueOf(cursor.getDouble(cursor.getColumnIndex("longitude"))), cursor.getString(cursor.getColumnIndex(gM)), m.d(cursor.getInt(cursor.getColumnIndex("date"))));
    }

    private void a(a aVar) {
        super.f(gs, ("date NOT IN (SELECT date FROM times_location_table WHERE times_type like '" + aVar.getValue() + "' ORDER BY date DESC LIMIT 1 ) ") + " AND times_type like '" + aVar.getValue() + "'");
    }
}
