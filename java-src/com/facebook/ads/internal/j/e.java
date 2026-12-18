package com.facebook.ads.internal.j;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public class e extends SQLiteOpenHelper {
    public static final String a = null;
    private final d b;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/j/e;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/j/e;-><clinit>()V");
            safedk_e_clinit_141dc0d8074cc028469670a66b05a0a1();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/j/e;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Context context, d dVar) {
        String str = String.format(Locale.US, "ads%s.db", "");
        if (com.facebook.ads.internal.r.a.Q(context)) {
            String packageName = context.getPackageName();
            String strA = com.facebook.ads.internal.w.f.a.a(context);
            if (!packageName.equals(strA) && !TextUtils.isEmpty(strA)) {
                str = String.format(Locale.US, "ads%s.db", '_' + strA);
            }
        }
        super(context, str, (SQLiteDatabase.CursorFactory) null, 4);
        if (dVar == null) {
            throw new IllegalArgumentException("AdDatabaseHelper can not be null");
        }
        this.b = dVar;
    }

    static void safedk_e_clinit_141dc0d8074cc028469670a66b05a0a1() {
        a = e.class.getSimpleName();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        for (g gVar : this.b.c()) {
            gVar.a(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        for (g gVar : this.b.c()) {
            gVar.b(sQLiteDatabase);
            gVar.a(sQLiteDatabase);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        if (sQLiteDatabase.isReadOnly()) {
            return;
        }
        sQLiteDatabase.execSQL("PRAGMA foreign_keys = ON;");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i == 2 && i2 >= 3) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS crashes");
        }
        if (i > 3 || i2 < 4) {
            return;
        }
        b bVar = c.i;
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN " + bVar.b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + bVar.c + " DEFAULT 0");
    }
}
