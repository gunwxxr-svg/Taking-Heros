package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import com.outfit7.funnetworks.grid.GridManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@VisibleForTesting
final class zzeb implements zzcb {
    private static final String zzxf = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' INTEGER NOT NULL, '%s' TEXT NOT NULL,'%s' INTEGER NOT NULL);", "gtm_hits", "hit_id", "hit_time", "hit_url", "hit_first_send_time");
    private final zzed zzbdf;
    private volatile zzbe zzbdg;
    private final zzcc zzbdh;
    private final String zzbdi;
    private long zzbdj;
    private final int zzbdk;
    private final Context zzri;
    private Clock zzrz;

    zzeb(zzcc zzccVar, Context context) {
        this(zzccVar, context, "gtm_urls.db", 2000);
    }

    @VisibleForTesting
    private zzeb(zzcc zzccVar, Context context, String str, int i) {
        this.zzri = context.getApplicationContext();
        this.zzbdi = str;
        this.zzbdh = zzccVar;
        this.zzrz = DefaultClock.getInstance();
        this.zzbdf = new zzed(this, this.zzri, this.zzbdi);
        this.zzbdg = new zzfu(this.zzri, new zzec(this));
        this.zzbdj = 0L;
        this.zzbdk = 2000;
    }

    @Override // com.google.android.gms.tagmanager.zzcb
    public final void zzb(long j, String str) throws Throwable {
        long jCurrentTimeMillis = this.zzrz.currentTimeMillis();
        if (jCurrentTimeMillis > this.zzbdj + GridManager.GRID_CHECK_INTERVAL_MILLIS) {
            this.zzbdj = jCurrentTimeMillis;
            SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for deleteStaleHits.");
            if (sQLiteDatabaseZzdh != null) {
                sQLiteDatabaseZzdh.delete("gtm_hits", "HIT_TIME < ?", new String[]{Long.toString(this.zzrz.currentTimeMillis() - 2592000000L)});
                this.zzbdh.zzq(zzoz() == 0);
            }
        }
        int iZzoz = (zzoz() - this.zzbdk) + 1;
        if (iZzoz > 0) {
            List<String> listZzaa = zzaa(iZzoz);
            zzdi.v(new StringBuilder(51).append("Store full, deleting ").append(listZzaa.size()).append(" hits to make room.").toString());
            zza((String[]) listZzaa.toArray(new String[0]));
        }
        SQLiteDatabase sQLiteDatabaseZzdh2 = zzdh("Error opening database for putHit");
        if (sQLiteDatabaseZzdh2 != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_time", Long.valueOf(j));
            contentValues.put("hit_url", str);
            contentValues.put("hit_first_send_time", (Integer) 0);
            try {
                sQLiteDatabaseZzdh2.insert("gtm_hits", null, contentValues);
                this.zzbdh.zzq(false);
            } catch (SQLiteException e) {
                zzdi.zzab("Error storing hit");
            }
        }
    }

    private final List<String> zzaa(int i) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzdi.zzab("Invalid maxHits specified. Skipping");
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for peekHitIds.");
        try {
            if (sQLiteDatabaseZzdh == null) {
                return arrayList;
            }
            try {
                cursorQuery = sQLiteDatabaseZzdh.query("gtm_hits", new String[]{"hit_id"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(i));
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            arrayList.add(String.valueOf(cursorQuery.getLong(0)));
                        } while (cursorQuery.moveToNext());
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (SQLiteException e) {
                    e = e;
                    String strValueOf = String.valueOf(e.getMessage());
                    zzdi.zzab(strValueOf.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf) : new String("Error in peekHits fetching hitIds: "));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                }
            } catch (SQLiteException e2) {
                e = e2;
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00f8  */
    private final List<zzbw> zzab(int i) throws Throwable {
        Cursor cursor;
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for peekHits");
        if (sQLiteDatabaseZzdh == null) {
            return arrayList2;
        }
        Cursor cursor2 = null;
        try {
            try {
                Cursor cursorQuery = sQLiteDatabaseZzdh.query("gtm_hits", new String[]{"hit_id", "hit_time", "hit_first_send_time"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(40));
                try {
                    arrayList = new ArrayList();
                    try {
                        if (cursorQuery.moveToFirst()) {
                            do {
                                arrayList.add(new zzbw(cursorQuery.getLong(0), cursorQuery.getLong(1), cursorQuery.getLong(2)));
                            } while (cursorQuery.moveToNext());
                        }
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        try {
                            try {
                                Cursor cursorQuery2 = sQLiteDatabaseZzdh.query("gtm_hits", new String[]{"hit_id", "hit_url"}, null, null, null, null, String.format("%s ASC", "hit_id"), Integer.toString(40));
                                try {
                                    if (cursorQuery2.moveToFirst()) {
                                        int i2 = 0;
                                        while (true) {
                                            if (((SQLiteCursor) cursorQuery2).getWindow().getNumRows() > 0) {
                                                ((zzbw) arrayList.get(i2)).zzdo(cursorQuery2.getString(1));
                                            } else {
                                                zzdi.zzab(String.format("HitString for hitId %d too large.  Hit will be deleted.", Long.valueOf(((zzbw) arrayList.get(i2)).zzom())));
                                            }
                                            int i3 = i2 + 1;
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                            }
                                            i2 = i3;
                                        }
                                    }
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                        return arrayList;
                                    }
                                    return arrayList;
                                } catch (SQLiteException e) {
                                    e = e;
                                    cursorQuery = cursorQuery2;
                                    String strValueOf = String.valueOf(e.getMessage());
                                    zzdi.zzab(strValueOf.length() != 0 ? "Error in peekHits fetching hit url: ".concat(strValueOf) : new String("Error in peekHits fetching hit url: "));
                                    ArrayList arrayList3 = new ArrayList();
                                    boolean z = false;
                                    ArrayList arrayList4 = arrayList;
                                    int size = arrayList4.size();
                                    int i4 = 0;
                                    while (i4 < size) {
                                        Object obj = arrayList4.get(i4);
                                        i4++;
                                        zzbw zzbwVar = (zzbw) obj;
                                        if (TextUtils.isEmpty(zzbwVar.zzoo())) {
                                            if (z) {
                                                break;
                                            }
                                            z = true;
                                        }
                                        arrayList3.add(zzbwVar);
                                    }
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return arrayList3;
                                } catch (Throwable th) {
                                    th = th;
                                    cursorQuery = cursorQuery2;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    throw th;
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        cursor = cursorQuery;
                        try {
                            String strValueOf2 = String.valueOf(e.getMessage());
                            zzdi.zzab(strValueOf2.length() != 0 ? "Error in peekHits fetching hitIds: ".concat(strValueOf2) : new String("Error in peekHits fetching hitIds: "));
                            if (cursor != null) {
                                cursor.close();
                                return arrayList;
                            }
                            return arrayList;
                        } catch (Throwable th3) {
                            th = th3;
                            cursor2 = cursor;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            throw th;
                        }
                    }
                } catch (SQLiteException e4) {
                    e = e4;
                    cursor = cursorQuery;
                    arrayList = arrayList2;
                }
            } catch (Throwable th4) {
                th = th4;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e5) {
            e = e5;
            cursor = null;
            arrayList = arrayList2;
        }
    }

    private final void zza(String[] strArr) {
        SQLiteDatabase sQLiteDatabaseZzdh;
        if (strArr != null && strArr.length != 0 && (sQLiteDatabaseZzdh = zzdh("Error opening database for deleteHits.")) != null) {
            try {
                sQLiteDatabaseZzdh.delete("gtm_hits", String.format("HIT_ID in (%s)", TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
                this.zzbdh.zzq(zzoz() == 0);
            } catch (SQLiteException e) {
                zzdi.zzab("Error deleting hits");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(long j) {
        zza(new String[]{String.valueOf(j)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zze(long j, long j2) {
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzdh != null) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("hit_first_send_time", Long.valueOf(j2));
            try {
                sQLiteDatabaseZzdh.update("gtm_hits", contentValues, "hit_id=?", new String[]{String.valueOf(j)});
            } catch (SQLiteException e) {
                zzdi.zzab(new StringBuilder(69).append("Error setting HIT_FIRST_DISPATCH_TIME for hitId: ").append(j).toString());
                zze(j);
            }
        }
    }

    private final int zzoz() {
        Cursor cursorRawQuery = null;
        int i = 0;
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for getNumStoredHits.");
        try {
            if (sQLiteDatabaseZzdh != null) {
                try {
                    cursorRawQuery = sQLiteDatabaseZzdh.rawQuery("SELECT COUNT(*) from gtm_hits", null);
                    i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                } catch (SQLiteException e) {
                    zzdi.zzab("Error getting numStoredHits");
                }
            }
            return i;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:34:? A[SYNTHETIC] */
    private final int zzpa() throws Throwable {
        Throwable th;
        Cursor cursor;
        int count;
        Cursor cursor2 = null;
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for getNumStoredHits.");
        if (sQLiteDatabaseZzdh == null) {
            return 0;
        }
        try {
            Cursor cursorQuery = sQLiteDatabaseZzdh.query("gtm_hits", new String[]{"hit_id", "hit_first_send_time"}, "hit_first_send_time=0", null, null, null, null);
            try {
                count = cursorQuery.getCount();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e) {
                cursor = cursorQuery;
                try {
                    zzdi.zzab("Error getting num untried hits");
                    if (cursor != null) {
                        cursor.close();
                        count = 0;
                    } else {
                        count = 0;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        throw th;
                    }
                    cursor2.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        return count;
    }

    @Override // com.google.android.gms.tagmanager.zzcb
    public final void dispatch() throws Throwable {
        zzdi.v("GTM Dispatch running...");
        if (this.zzbdg.zzod()) {
            List<zzbw> listZzab = zzab(40);
            if (listZzab.isEmpty()) {
                zzdi.v("...nothing to dispatch");
                this.zzbdh.zzq(true);
            } else {
                this.zzbdg.zze(listZzab);
                if (zzpa() > 0) {
                    zzfn.zzpu().dispatch();
                }
            }
        }
    }

    private final SQLiteDatabase zzdh(String str) {
        try {
            return this.zzbdf.getWritableDatabase();
        } catch (SQLiteException e) {
            zzdi.zzab(str);
            return null;
        }
    }
}
