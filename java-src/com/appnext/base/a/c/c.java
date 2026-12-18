package com.appnext.base.a.c;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c extends e<com.appnext.base.a.b.c> {
    private static final String COLUMN_STATUS = "status";
    private static final String gA = "service_key";
    private static final String gB = "exact";
    private static final String gC = "data";
    public static final String gs = "config_table";
    public static final String gv = "key";
    private static final String gw = "sample";
    private static final String gx = "sample_type";
    private static final String gy = "cycle";
    private static final String gz = "cycle_type";
    private String[] gu = {"key", "status", gw, gx, gy, gz, gB, "service_key", "data"};

    public static String bl() {
        return "create table config_table ( key text primary key, status text not null default 'off', sample text not null default '1', sample_type text not null default '',cycle text not null default '1', cycle_type text not null default 'once', exact text not null default 'false', service_key text not null default '', data text not null default '')";
    }

    public long b(JSONArray jSONArray) {
        return super.a(gs, jSONArray);
    }

    public long a(JSONObject jSONObject) {
        return super.a(gs, jSONObject);
    }

    public void delete() {
        super.delete(gs);
    }

    public void ab(String str) {
        if (!TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(e.a.Equals);
            super.a(gs, new String[]{"key"}, new String[]{str}, arrayList);
        }
    }

    public List<com.appnext.base.a.b.c> bm() {
        return super.ah(gs);
    }

    public com.appnext.base.a.b.c ac(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(e.a.Equals);
        List listA = super.a(gs, new String[]{"key"}, new String[]{str}, null, arrayList);
        if (listA == null || listA.size() <= 0) {
            return null;
        }
        return (com.appnext.base.a.b.c) listA.get(0);
    }

    @Override // com.appnext.base.a.c.e
    protected String[] bn() {
        return this.gu;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.appnext.base.a.c.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.appnext.base.a.b.c b(Cursor cursor) {
        String string = cursor.getString(cursor.getColumnIndex("key"));
        return new com.appnext.base.a.b.c(cursor.getString(cursor.getColumnIndex("status")), cursor.getString(cursor.getColumnIndex(gw)), cursor.getString(cursor.getColumnIndex(gx)), cursor.getString(cursor.getColumnIndex(gy)), cursor.getString(cursor.getColumnIndex(gz)), Boolean.valueOf(cursor.getString(cursor.getColumnIndex(gB))).booleanValue(), string, cursor.getString(cursor.getColumnIndex("service_key")), cursor.getString(cursor.getColumnIndex("data")));
    }
}
