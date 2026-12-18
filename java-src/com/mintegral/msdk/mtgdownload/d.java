package com.mintegral.msdk.mtgdownload;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: compiled from: DownloadTaskList.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {
    private static final String a = null;
    private static Context b;
    private a c;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/d;-><clinit>()V");
            safedk_d_clinit_d55c7cb25945c14e8a3798b3b4039552();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/d;-><clinit>()V");
        }
    }

    /* synthetic */ d(byte b2) {
        this();
    }

    static void safedk_d_clinit_d55c7cb25945c14e8a3798b3b4039552() {
        a = d.class.getName();
    }

    private d() {
        this.c = new a(b);
    }

    /* JADX INFO: compiled from: DownloadTaskList.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class b {
        public static final d a = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgdownload/d$b;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgdownload/d$b;-><clinit>()V");
                safedk_d$b_clinit_ddbc88f3e20fdfa1d3f85709cbb87e25();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgdownload/d$b;-><clinit>()V");
            }
        }

        static void safedk_d$b_clinit_ddbc88f3e20fdfa1d3f85709cbb87e25() {
            a = new d((byte) 0);
        }
    }

    public static d a(Context context) {
        if (b == null && context == null) {
            throw new NullPointerException();
        }
        if (b == null) {
            b = context;
        }
        return b.a;
    }

    public final boolean a(String str, String str2) {
        boolean z;
        ContentValues contentValues = new ContentValues();
        contentValues.put("cp", str);
        contentValues.put("progress", (Integer) 0);
        contentValues.put("last_modified", e.a());
        try {
            Cursor cursorQuery = this.c.getReadableDatabase().query("mtg_download_task_list", new String[]{"progress"}, "cp=? and url=?", new String[]{str, str2}, null, null, null, "1");
            if (cursorQuery.getCount() > 0) {
                com.mintegral.msdk.base.utils.h.a(a, "insert(" + str + ", " + str2 + "):  already exists in the db. Insert is cancelled.");
                z = false;
            } else {
                long jInsert = this.c.getWritableDatabase().insert("mtg_download_task_list", null, contentValues);
                z = jInsert != -1;
                try {
                    com.mintegral.msdk.base.utils.h.a(a, "insert(" + str + ", " + str2 + "): rowid=" + jInsert);
                } catch (Exception e) {
                    e = e;
                    com.mintegral.msdk.base.utils.h.c(a, "insert(" + str + ", " + str2 + "): " + e.getMessage(), e);
                }
            }
            cursorQuery.close();
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
        return z;
    }

    public final void a(String str, String str2, int i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("progress", Integer.valueOf(i));
        contentValues.put("last_modified", e.a());
        this.c.getWritableDatabase().update("mtg_download_task_list", contentValues, "cp=? and url=?", new String[]{str, str2});
        com.mintegral.msdk.base.utils.h.a(a, "updateProgress(" + str + ", " + str2 + ", " + i + ")");
    }

    public final void a() {
        try {
            Date date = new Date(new Date().getTime() - 259200000);
            this.c.getWritableDatabase().execSQL(" DELETE FROM mtg_download_task_list WHERE strftime('yyyy-MM-dd HH:mm:ss', last_modified)<=strftime('yyyy-MM-dd HH:mm:ss', '" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date) + "')");
            com.mintegral.msdk.base.utils.h.a(a, "clearOverdueTasks(259200) remove all tasks before " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(date));
        } catch (Exception e) {
            com.mintegral.msdk.base.utils.h.d(a, e.getMessage());
        }
    }

    public void finalize() {
        this.c.close();
    }

    /* JADX INFO: compiled from: DownloadTaskList.java */
    /* JADX INFO: loaded from: classes2.dex */
    class a extends SQLiteOpenHelper {
        a(Context context) {
            super(context, "MTG_DATA", (SQLiteDatabase.CursorFactory) null, 2);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            com.mintegral.msdk.base.utils.h.a(d.a, "CREATE TABLE mtg_download_task_list (cp TEXT, url TEXT, progress INTEGER, extra TEXT, last_modified TEXT, UNIQUE (cp,url) ON CONFLICT ABORT);");
            sQLiteDatabase.execSQL("CREATE TABLE mtg_download_task_list (cp TEXT, url TEXT, progress INTEGER, extra TEXT, last_modified TEXT, UNIQUE (cp,url) ON CONFLICT ABORT);");
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        }
    }
}
