package com.google.android.gms.tagmanager;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;

/* JADX INFO: loaded from: classes2.dex */
final class zzat implements DataLayer.zzc {
    private static final String zzbaz = String.format("CREATE TABLE IF NOT EXISTS %s ( '%s' INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, '%s' STRING NOT NULL, '%s' BLOB NOT NULL, '%s' INTEGER NOT NULL);", "datalayer", SchemaSymbols.ATTVAL_ID, "key", "value", "expires");
    private final Executor zzbba;
    private zzax zzbbb;
    private int zzbbc;
    private final Context zzri;
    private Clock zzrz;

    public zzat(Context context) {
        this(context, DefaultClock.getInstance(), "google_tagmanager.db", 2000, Executors.newSingleThreadExecutor());
    }

    @VisibleForTesting
    private zzat(Context context, Clock clock, String str, int i, Executor executor) {
        this.zzri = context;
        this.zzrz = clock;
        this.zzbbc = 2000;
        this.zzbba = executor;
        this.zzbbb = new zzax(this, this.zzri, str);
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zza(List<DataLayer.zza> list, long j) {
        ArrayList arrayList = new ArrayList();
        for (DataLayer.zza zzaVar : list) {
            arrayList.add(new zzay(zzaVar.mKey, zzg(zzaVar.mValue)));
        }
        this.zzbba.execute(new zzau(this, arrayList, j));
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zza(zzaq zzaqVar) {
        this.zzbba.execute(new zzav(this, zzaqVar));
    }

    @Override // com.google.android.gms.tagmanager.DataLayer.zzc
    public final void zzdf(String str) {
        this.zzbba.execute(new zzaw(this, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<DataLayer.zza> zzny() {
        try {
            zzaq(this.zzrz.currentTimeMillis());
            List<zzay> listZznz = zznz();
            ArrayList arrayList = new ArrayList();
            for (zzay zzayVar : listZznz) {
                arrayList.add(new DataLayer.zza(zzayVar.zzoj, zzd(zzayVar.zzbbi)));
            }
            zzob();
            return arrayList;
        } catch (Throwable th) {
            zzob();
            throw th;
        }
    }

    private static Object zzd(byte[] bArr) throws Throwable {
        Throwable th;
        ObjectInputStream objectInputStream;
        ObjectInputStream objectInputStream2;
        Object object = null;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            objectInputStream2 = new ObjectInputStream(byteArrayInputStream);
            try {
                object = objectInputStream2.readObject();
                try {
                    objectInputStream2.close();
                    byteArrayInputStream.close();
                } catch (IOException e) {
                }
            } catch (IOException e2) {
                if (objectInputStream2 != null) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException e3) {
                    }
                }
                byteArrayInputStream.close();
            } catch (ClassNotFoundException e4) {
                if (objectInputStream2 != null) {
                    try {
                        objectInputStream2.close();
                    } catch (IOException e5) {
                    }
                }
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th = th2;
                objectInputStream = objectInputStream2;
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                    } catch (IOException e6) {
                        throw th;
                    }
                }
                byteArrayInputStream.close();
                throw th;
            }
        } catch (IOException e7) {
            objectInputStream2 = null;
        } catch (ClassNotFoundException e8) {
            objectInputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            objectInputStream = null;
        }
        return object;
    }

    private static byte[] zzg(Object obj) throws Throwable {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2;
        byte[] byteArray = null;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream2.writeObject(obj);
                byteArray = byteArrayOutputStream.toByteArray();
                try {
                    objectOutputStream2.close();
                    byteArrayOutputStream.close();
                } catch (IOException e) {
                }
            } catch (IOException e2) {
                if (objectOutputStream2 != null) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e3) {
                    }
                }
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th = th2;
                objectOutputStream = objectOutputStream2;
                if (objectOutputStream != null) {
                    try {
                        objectOutputStream.close();
                    } catch (IOException e4) {
                        throw th;
                    }
                }
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException e5) {
            objectOutputStream2 = null;
        } catch (Throwable th3) {
            th = th3;
            objectOutputStream = null;
        }
        return byteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:11:0x0055 A[Catch: all -> 0x0089, TryCatch #0 {all -> 0x0089, blocks: (B:3:0x0001, B:5:0x0018, B:7:0x0049, B:22:0x0091, B:24:0x0099, B:25:0x00b7, B:28:0x00be, B:30:0x00ce, B:31:0x00d2, B:32:0x00d7, B:9:0x004c, B:11:0x0055, B:12:0x0059, B:14:0x005f), top: B:37:0x0001, outer: #1, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x005f A[Catch: all -> 0x0089, LOOP:0: B:12:0x0059->B:14:0x005f, LOOP_END, TRY_LEAVE, TryCatch #0 {all -> 0x0089, blocks: (B:3:0x0001, B:5:0x0018, B:7:0x0049, B:22:0x0091, B:24:0x0099, B:25:0x00b7, B:28:0x00be, B:30:0x00ce, B:31:0x00d2, B:32:0x00d7, B:9:0x004c, B:11:0x0055, B:12:0x0059, B:14:0x005f), top: B:37:0x0001, outer: #1, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:9:0x004c A[Catch: all -> 0x0089, TryCatch #0 {all -> 0x0089, blocks: (B:3:0x0001, B:5:0x0018, B:7:0x0049, B:22:0x0091, B:24:0x0099, B:25:0x00b7, B:28:0x00be, B:30:0x00ce, B:31:0x00d2, B:32:0x00d7, B:9:0x004c, B:11:0x0055, B:12:0x0059, B:14:0x005f), top: B:37:0x0001, outer: #1, inners: #2 }] */
    public final synchronized void zzb(List<zzay> list, long j) {
        long j2;
        SQLiteDatabase sQLiteDatabaseZzdh;
        SQLiteDatabase sQLiteDatabaseZzdh2;
        try {
            long jCurrentTimeMillis = this.zzrz.currentTimeMillis();
            zzaq(jCurrentTimeMillis);
            int size = list.size() + (zzoa() - this.zzbbc);
            if (size > 0) {
                List<String> listZzv = zzv(size);
                zzdi.zzdi(new StringBuilder(64).append("DataLayer store full, deleting ").append(listZzv.size()).append(" entries to make room.").toString());
                String[] strArr = (String[]) listZzv.toArray(new String[0]);
                if (strArr != null && strArr.length != 0 && (sQLiteDatabaseZzdh2 = zzdh("Error opening database for deleteEntries.")) != null) {
                    try {
                        sQLiteDatabaseZzdh2.delete("datalayer", String.format("%s in (%s)", SchemaSymbols.ATTVAL_ID, TextUtils.join(",", Collections.nCopies(strArr.length, "?"))), strArr);
                    } catch (SQLiteException e) {
                        String strValueOf = String.valueOf(Arrays.toString(strArr));
                        zzdi.zzab(strValueOf.length() != 0 ? "Error deleting entries ".concat(strValueOf) : new String("Error deleting entries "));
                    }
                    j2 = jCurrentTimeMillis + j;
                    sQLiteDatabaseZzdh = zzdh("Error opening database for writeEntryToDatabase.");
                    if (sQLiteDatabaseZzdh != null) {
                        for (zzay zzayVar : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("expires", Long.valueOf(j2));
                            contentValues.put("key", zzayVar.zzoj);
                            contentValues.put("value", zzayVar.zzbbi);
                            sQLiteDatabaseZzdh.insert("datalayer", null, contentValues);
                        }
                    }
                    zzob();
                } else {
                    j2 = jCurrentTimeMillis + j;
                    sQLiteDatabaseZzdh = zzdh("Error opening database for writeEntryToDatabase.");
                    if (sQLiteDatabaseZzdh != null) {
                        while (r4.hasNext()) {
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("expires", Long.valueOf(j2));
                            contentValues2.put("key", zzayVar.zzoj);
                            contentValues2.put("value", zzayVar.zzbbi);
                            sQLiteDatabaseZzdh.insert("datalayer", null, contentValues2);
                        }
                    }
                    zzob();
                }
            } else {
                j2 = jCurrentTimeMillis + j;
                sQLiteDatabaseZzdh = zzdh("Error opening database for writeEntryToDatabase.");
                if (sQLiteDatabaseZzdh != null) {
                    while (r4.hasNext()) {
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("expires", Long.valueOf(j2));
                        contentValues3.put("key", zzayVar.zzoj);
                        contentValues3.put("value", zzayVar.zzbbi);
                        sQLiteDatabaseZzdh.insert("datalayer", null, contentValues3);
                    }
                }
                zzob();
            }
        } catch (Throwable th) {
            zzob();
            throw th;
        }
        throw th;
    }

    private final List<zzay> zznz() {
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for loadSerialized.");
        ArrayList arrayList = new ArrayList();
        if (sQLiteDatabaseZzdh == null) {
            return arrayList;
        }
        Cursor cursorQuery = sQLiteDatabaseZzdh.query("datalayer", new String[]{"key", "value"}, null, null, null, null, SchemaSymbols.ATTVAL_ID, null);
        while (cursorQuery.moveToNext()) {
            try {
                arrayList.add(new zzay(cursorQuery.getString(0), cursorQuery.getBlob(1)));
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzdg(String str) {
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for clearKeysWithPrefix.");
        if (sQLiteDatabaseZzdh != null) {
            try {
                zzdi.v(new StringBuilder(25).append("Cleared ").append(sQLiteDatabaseZzdh.delete("datalayer", "key = ? OR key LIKE ?", new String[]{str, String.valueOf(str).concat(".%")})).append(" items").toString());
            } catch (SQLiteException e) {
                String strValueOf = String.valueOf(e);
                zzdi.zzab(new StringBuilder(String.valueOf(str).length() + 44 + String.valueOf(strValueOf).length()).append("Error deleting entries with key prefix: ").append(str).append(" (").append(strValueOf).append(").").toString());
            } finally {
                zzob();
            }
        }
    }

    private final void zzaq(long j) {
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for deleteOlderThan.");
        if (sQLiteDatabaseZzdh != null) {
            try {
                zzdi.v(new StringBuilder(33).append("Deleted ").append(sQLiteDatabaseZzdh.delete("datalayer", "expires <= ?", new String[]{Long.toString(j)})).append(" expired items").toString());
            } catch (SQLiteException e) {
                zzdi.zzab("Error deleting old entries.");
            }
        }
    }

    private final List<String> zzv(int i) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        ArrayList arrayList = new ArrayList();
        if (i <= 0) {
            zzdi.zzab("Invalid maxEntries specified. Skipping.");
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for peekEntryIds.");
        try {
            if (sQLiteDatabaseZzdh == null) {
                return arrayList;
            }
            try {
                cursorQuery = sQLiteDatabaseZzdh.query("datalayer", new String[]{SchemaSymbols.ATTVAL_ID}, null, null, null, null, String.format("%s ASC", SchemaSymbols.ATTVAL_ID), Integer.toString(i));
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
                    zzdi.zzab(strValueOf.length() != 0 ? "Error in peekEntries fetching entryIds: ".concat(strValueOf) : new String("Error in peekEntries fetching entryIds: "));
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

    private final int zzoa() {
        Cursor cursorRawQuery = null;
        int i = 0;
        SQLiteDatabase sQLiteDatabaseZzdh = zzdh("Error opening database for getNumStoredEntries.");
        try {
            if (sQLiteDatabaseZzdh != null) {
                try {
                    cursorRawQuery = sQLiteDatabaseZzdh.rawQuery("SELECT COUNT(*) from datalayer", null);
                    i = cursorRawQuery.moveToFirst() ? (int) cursorRawQuery.getLong(0) : 0;
                } catch (SQLiteException e) {
                    zzdi.zzab("Error getting numStoredEntries");
                }
            }
            return i;
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    private final SQLiteDatabase zzdh(String str) {
        try {
            return this.zzbbb.getWritableDatabase();
        } catch (SQLiteException e) {
            zzdi.zzab(str);
            return null;
        }
    }

    private final void zzob() {
        try {
            this.zzbbb.close();
        } catch (SQLiteException e) {
        }
    }
}
