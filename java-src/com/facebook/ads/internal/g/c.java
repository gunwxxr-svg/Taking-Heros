package com.facebook.ads.internal.g;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: loaded from: classes3.dex */
    public static class a {
        public String a;
        public String b;
        public boolean c;

        public a(String str, String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = z;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0029 A[Catch: all -> 0x0080, Exception -> 0x0082, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:5:0x0023, B:11:0x0037, B:7:0x0029, B:16:0x006a), top: B:29:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0072 -> B:28:0x0036). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0074 -> B:28:0x0036). Please report as a decompilation issue!!! */
    public static a a(ContentResolver contentResolver) throws Throwable {
        Cursor cursorQuery;
        a aVar;
        try {
            try {
                cursorQuery = contentResolver.query(Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider"), new String[]{"aid", "androidid", "limit_tracking"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            aVar = new a(cursorQuery.getString(cursorQuery.getColumnIndex("aid")), cursorQuery.getString(cursorQuery.getColumnIndex("androidid")), Boolean.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("limit_tracking"))).booleanValue());
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        } else {
                            aVar = new a(null, null, false);
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                        }
                    } catch (Exception e) {
                        aVar = new a(null, null, false);
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                    }
                } else {
                    aVar = new a(null, null, false);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            cursorQuery = null;
            aVar = new a(null, null, false);
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return aVar;
    }
}
