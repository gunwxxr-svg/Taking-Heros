package com.appnext.base.a.c;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class a extends e<com.appnext.base.a.b.a> {
    private static final String COLUMN_PACKAGE_NAME = "p";
    public static final String gs = "category_table";
    private static final String gt = "c";
    private String[] gu = {"p", gt};

    public static String bl() {
        return "create table category_table ( p text, c integer)";
    }

    public long a(com.appnext.base.a.b.a aVar) {
        return super.a(gs, b(aVar));
    }

    public long a(JSONArray jSONArray) {
        return super.a(gs, jSONArray);
    }

    public void delete() {
        super.delete(gs);
    }

    public void Z(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e.a.Equals);
        super.a(gs, new String[]{"p"}, new String[]{str}, arrayList);
    }

    public List<com.appnext.base.a.b.a> bm() {
        return super.ah(gs);
    }

    public List<com.appnext.base.a.b.a> aa(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e.a.Equals);
        return super.a(gs, new String[]{"p"}, new String[]{str}, null, arrayList);
    }

    private ContentValues b(com.appnext.base.a.b.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("p", aVar.getPackageName());
        contentValues.put(gt, aVar.aW());
        return contentValues;
    }

    @Override // com.appnext.base.a.c.e
    protected String[] bn() {
        return this.gu;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.appnext.base.a.c.e
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.appnext.base.a.b.a b(Cursor cursor) {
        return new com.appnext.base.a.b.a(cursor.getString(cursor.getColumnIndex("p")), Integer.valueOf(cursor.getInt(cursor.getColumnIndex(gt))));
    }
}
