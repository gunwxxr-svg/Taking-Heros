package com.mintegral.msdk.base.b;

import android.content.ContentValues;
import android.database.Cursor;
import com.mintegral.msdk.base.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SettingCampaignDao.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends a {
    private static s b;

    private s(h hVar) {
        super(hVar);
    }

    public static s a(h hVar) {
        if (b == null) {
            b = new s(hVar);
        }
        return b;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0040 A[Catch: all -> 0x0044, TryCatch #1 {, blocks: (B:5:0x0004, B:13:0x002b, B:24:0x0040, B:25:0x0043, B:20:0x0037), top: B:35:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x004d  */
    public final synchronized int c() {
        Cursor cursorQuery;
        int i;
        try {
            cursorQuery = a().query("settingCampaign", new String[]{" count(*) "}, null, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            i = cursorQuery.getInt(0);
                        } else {
                            i = 0;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                            i = 0;
                        } else {
                            i = 0;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            } else {
                i = 0;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return i;
    }

    public final synchronized int d() {
        int iDelete = -1;
        synchronized (this) {
            try {
                if (b() != null) {
                    iDelete = b().delete("settingCampaign", null, null);
                }
            } catch (Exception e) {
            }
        }
        return iDelete;
    }

    public final synchronized int a(String str) {
        int iDelete = -1;
        synchronized (this) {
            try {
                String[] strArr = {str};
                if (b() != null) {
                    iDelete = b().delete("settingCampaign", "id=?", strArr);
                }
            } catch (Exception e) {
            }
        }
        return iDelete;
    }

    public final synchronized int b(String str) {
        int iDelete = -1;
        synchronized (this) {
            try {
                String[] strArr = {str};
                if (b() != null) {
                    iDelete = b().delete("settingCampaign", "iex=?", strArr);
                }
            } catch (Exception e) {
            }
        }
        return iDelete;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[Catch: all -> 0x0071, TRY_ENTER, TryCatch #0 {all -> 0x0071, blocks: (B:22:0x006d, B:17:0x0065, B:30:0x0078, B:31:0x007b), top: B:41:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    public final synchronized List<com.mintegral.msdk.base.entity.l> e() {
        Cursor cursorRawQuery;
        ArrayList arrayList;
        Cursor cursor;
        try {
            try {
                cursorRawQuery = a().rawQuery("select * from settingCampaign ORDER BY iex LIMIT 3", null);
                if (cursorRawQuery != null) {
                    try {
                        try {
                            if (cursorRawQuery.getCount() > 0) {
                                ArrayList arrayList2 = new ArrayList();
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        arrayList2.add(new com.mintegral.msdk.base.entity.l(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("url")), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("method")), cursorRawQuery.getString(cursorRawQuery.getColumnIndex("data")), cursorRawQuery.getString(cursorRawQuery.getColumnIndex(CampaignEx.JSON_KEY_ST_IEX)), cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("id"))));
                                    } catch (Exception e) {
                                        e = e;
                                        arrayList = arrayList2;
                                        cursor = cursorRawQuery;
                                        try {
                                            e.printStackTrace();
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            cursorRawQuery = cursor;
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                arrayList = arrayList2;
                            } else {
                                arrayList = null;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            arrayList = null;
                            cursor = cursorRawQuery;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                } else {
                    arrayList = null;
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = null;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
            cursorRawQuery = null;
        }
        return arrayList;
    }

    public final synchronized long a(com.mintegral.msdk.base.entity.l lVar) {
        long jInsert = -1;
        synchronized (this) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("url", lVar.b());
                contentValues.put("method", lVar.c());
                contentValues.put("data", lVar.d());
                contentValues.put(CampaignEx.JSON_KEY_ST_IEX, lVar.a());
                if (b() != null) {
                    jInsert = b().insert("settingCampaign", null, contentValues);
                }
            } catch (Exception e) {
            }
        }
        return jInsert;
    }
}
